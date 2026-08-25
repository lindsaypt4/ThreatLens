import Chip from "@mui/material/Chip";

interface StatusBadgeProps {
    status: string;
}

function StatusBadge({ status }: StatusBadgeProps) {

    const color =
        status === "SUCCESS"
            ? "success"
            : "error";

    return (
        <Chip
            label={status}
            color={color}
            size="small"
        />
    );
}

export default StatusBadge;