import Chip from "@mui/material/Chip";

interface SeverityBadgeProps {
    severity: string;
}

function SeverityBadge({ severity }: SeverityBadgeProps) {

    let color: "error" | "warning" | "info" | "success";

    if (severity === "CRITICAL") {
        color = "error";
    } else if (severity === "HIGH") {
        color = "warning";
    } else if (severity === "MEDIUM") {
        color = "info";
    } else {
        color = "success";
    }

    return (
        <Chip
            label={severity}
            color={color}
            size="small"
        />
    );
}

export default SeverityBadge;