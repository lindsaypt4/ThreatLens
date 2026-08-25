import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";

interface DashboardSectionProps {
    children: React.ReactNode;
}

function DashboardSection({ children }: DashboardSectionProps) {
    return (
        <Card
            sx={{
                marginTop: 4,
                padding: 2,
                boxShadow: 3
            }}
        >
            <CardContent>
                {children}
            </CardContent>
        </Card>
    );
}

export default DashboardSection;