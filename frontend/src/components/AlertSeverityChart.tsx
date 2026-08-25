import {
    Chart as ChartJS,
    ArcElement,
    Tooltip,
    Legend
} from "chart.js";

import { Pie } from "react-chartjs-2";

ChartJS.register(
    ArcElement,
    Tooltip,
    Legend
);

interface AlertSeverityChartProps {
    critical: number;
    high: number;
    medium: number;
}

function AlertSeverityChart({
    critical,
    high,
    medium
}: AlertSeverityChartProps) {

    const data = {
        labels: [
            "Critical",
            "High",
            "Medium"
        ],
        datasets: [
            {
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
        <Pie
            data={data}
            options={{
                responsive: true,
                maintainAspectRatio: true
            }}
        />
    );
}

export default AlertSeverityChart;