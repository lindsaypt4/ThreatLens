import Table from "@mui/material/Table";
import TableBody from "@mui/material/TableBody";
import TableCell from "@mui/material/TableCell";
import TableContainer from "@mui/material/TableContainer";
import TableHead from "@mui/material/TableHead";
import TableRow from "@mui/material/TableRow";
import Paper from "@mui/material/Paper";
import SeverityBadge from "./SeverityBadge";

interface Alert {
    id: number;
    logId: number;
    ruleName: string;
    severity: string;
    description: string;
    status: string;
}

interface AlertsTableProps {
    alerts: Alert[];
}

function AlertsTable({ alerts }: AlertsTableProps) {

    return (
        <TableContainer component={Paper}>

            <Table>

                <TableHead>
                    <TableRow>
                        <TableCell>ID</TableCell>
                        <TableCell>Rule</TableCell>
                        <TableCell>Severity</TableCell>
                        <TableCell>Description</TableCell>
                        <TableCell>Status</TableCell>
                    </TableRow>
                </TableHead>


                <TableBody>

                    {alerts.map((alert) => (

                        <TableRow key={alert.id}>

                            <TableCell>
                                {alert.id}
                            </TableCell>

                            <TableCell>
                                {alert.ruleName}
                            </TableCell>

                            <TableCell>
                                <SeverityBadge
                                    severity={alert.severity}
                                />
                            </TableCell>

                            <TableCell>
                                {alert.description}
                            </TableCell>

                            <TableCell>
                                {alert.status}
                            </TableCell>

                        </TableRow>

                    ))}

                </TableBody>

            </Table>

        </TableContainer>
    );
}

export default AlertsTable;