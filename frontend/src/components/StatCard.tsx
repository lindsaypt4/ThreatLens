import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import Typography from "@mui/material/Typography";

interface StatCardProps {
    title: string;
    value: number;
}

function StatCard({ title, value }: StatCardProps) {
    return (
        <Card
            sx={{
                height: "100%",
                boxShadow: 3
            }}
        >
            <CardContent
                sx={{
                    textAlign: "center"
                }}
            >
                <Typography
                    variant="h6"
                    color="text.secondary"
                    gutterBottom
                >
                    {title}
                </Typography>

                <Typography
                    variant="h3"
                    sx={{
                        fontWeight: "bold"
                    }}
                >
                    {value}
                </Typography>
            </CardContent>
        </Card>
    );
}

export default StatCard;