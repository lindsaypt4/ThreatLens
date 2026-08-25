import { useEffect, useState } from "react";
import Grid from "@mui/material/Grid";
import StatCard from "../components/StatCard";
import DashboardSection from "../components/DashboardSection";
import AlertSeverityChart from "../components/AlertSeverityChart";
import AlertSeverityBarChart from "../components/AlertSeverityBarChart";
import IncidentStatusChart from "../components/IncidentStatusChart";
import api from "../services/api";
import type { DashboardStats } from "../types/DashboardStats";

function Dashboard() {

    const [stats, setStats] = useState<DashboardStats | null>(null);

    useEffect(() => {
        api.get("/dashboard")
            .then((response) => {
                setStats(response.data);
            })
            .catch((error) => {
                console.error("Error fetching dashboard data:", error);
            });
    }, []);

    return (
        <div style={{ padding: "20px" }}>
            <h1>Dashboard</h1>

            {stats && (
                <>

                    <Grid container spacing={3}>

                        <Grid size={{ xs: 12, sm: 6, md: 3 }}>
                            <StatCard
                                title="Total Logs"
                                value={stats.totalLogs}
                            />
                        </Grid>

                        <Grid size={{ xs: 12, sm: 6, md: 3 }}>
                            <StatCard
                                title="Total Alerts"
                                value={stats.totalAlerts}
                            />
                        </Grid>

                        <Grid size={{ xs: 12, sm: 6, md: 3 }}>
                            <StatCard
                                title="Critical Alerts"
                                value={stats.criticalAlerts}
                            />
                        </Grid>

                        <Grid size={{ xs: 12, sm: 6, md: 3 }}>
                            <StatCard
                                title="Open Incidents"
                                value={stats.openIncidents}
                            />
                        </Grid>

                    </Grid>


                    <Grid container spacing={3}>

                        <Grid size={{ xs: 12, md: 6 }}>
                            <DashboardSection>
                                <h2>Alert Severity</h2>

                                <AlertSeverityChart
                                    critical={stats.criticalAlerts}
                                    high={stats.highAlerts}
                                    medium={stats.mediumAlerts}
                                />
                            </DashboardSection>
                        </Grid>


                        <Grid size={{ xs: 12, md: 6 }}>
                            <DashboardSection>
                                <h2>Incident Status</h2>

                                <IncidentStatusChart
                                    open={stats.openIncidents}
                                    closed={stats.closedIncidents}
                                />
                            </DashboardSection>
                        </Grid>

                    </Grid>


                    <DashboardSection>
                        <h2>Alert Count by Severity</h2>

                        <AlertSeverityBarChart
                            critical={stats.criticalAlerts}
                            high={stats.highAlerts}
                            medium={stats.mediumAlerts}
                        />
                    </DashboardSection>

                </>
            )}
        </div>
    );
}

export default Dashboard;