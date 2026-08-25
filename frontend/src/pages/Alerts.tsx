import { useEffect, useState } from "react";
import TextField from "@mui/material/TextField";
import api from "../services/api";
import AlertsTable from "../components/AlertsTable";

interface Alert {
    id: number;
    logId: number;
    ruleName: string;
    severity: string;
    description: string;
    status: string;
}

function Alerts() {

    const [alerts, setAlerts] = useState<Alert[]>([]);
    const [search, setSearch] = useState("");


    useEffect(() => {

        api.get("/alerts")
            .then((response) => {
                setAlerts(response.data);
            })
            .catch((error) => {
                console.error("Error fetching alerts:", error);
            });

    }, []);


    const filteredAlerts = alerts.filter((alert) => {

        const value = search.toLowerCase();

        return (
            (alert.ruleName ?? "").toLowerCase().includes(value) ||
            (alert.severity ?? "").toLowerCase().includes(value) ||
            (alert.status ?? "").toLowerCase().includes(value) ||
            (alert.description ?? "").toLowerCase().includes(value)
        );

    });


    return (
        <div style={{ padding: "20px" }}>

            <h1>Alerts</h1>

            <TextField
                label="Search alerts"
                variant="outlined"
                fullWidth
                margin="normal"
                value={search}
                onChange={(event) =>
                    setSearch(event.target.value)
                }
            />

            <AlertsTable
                alerts={filteredAlerts}
            />

        </div>
    );
}

export default Alerts;