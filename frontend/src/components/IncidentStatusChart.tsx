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

interface IncidentStatusChartProps {
    open: number;
    closed: number;
}

function IncidentStatusChart({
    open,
    closed
}: IncidentStatusChartProps) {

    const data = {
        labels: [
            "Open",
            "Closed"
        ],
        datasets: [
            {
                data: [
                    open,
                    closed
                ],
                backgroundColor: [
                    "#1976d2",
                    "#388e3c"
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

export default IncidentStatusChart;