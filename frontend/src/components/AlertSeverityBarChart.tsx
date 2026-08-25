import {
    Chart as ChartJS,
    CategoryScale,
    LinearScale,
    BarElement,
    Tooltip,
    Legend
} from "chart.js";

import { Bar } from "react-chartjs-2";

ChartJS.register(
    CategoryScale,
    LinearScale,
    BarElement,
    Tooltip,
    Legend
);

interface AlertSeverityBarChartProps {
    critical: number;
    high: number;
    medium: number;
}

function AlertSeverityBarChart({
    critical,
    high,
    medium
}: AlertSeverityBarChartProps) {

    const data = {
        labels: [
            "Critical",
            "High",
            "Medium"
        ],
        datasets: [
            {
                label: "Alerts",
                data: [
                    critical,
                    high,
                    medium
                ],
                backgroundColor: [
                    "#d32f2f",
                    "#f57c00",
                    "#fbc02d"
                ]
            }
        ]
    };

    return (
        <Bar
            data={data}
            options={{
                responsive: true,
                maintainAspectRatio: true
            }}
        />
    );
}

export default AlertSeverityBarChart;