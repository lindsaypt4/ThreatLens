import Table from "@mui/material/Table";
import TableBody from "@mui/material/TableBody";
import TableCell from "@mui/material/TableCell";
import TableContainer from "@mui/material/TableContainer";
import TableHead from "@mui/material/TableHead";
import TableRow from "@mui/material/TableRow";
import Paper from "@mui/material/Paper";
import StatusBadge from "./StatusBadge";

interface SecurityLog {
    id: number;
    timestamp: string;
    sourceIp: string;
    destinationIp: string;
    username: string;
    action: string;
    status: string;
}

interface LogsTableProps {
    logs: SecurityLog[];
}

function LogsTable({ logs }: LogsTableProps) {

    return (
        <TableContainer component={Paper}>

            <Table>

                <TableHead>
                    <TableRow>
                        <TableCell>Timestamp</TableCell>
                        <TableCell>Source IP</TableCell>
                        <TableCell>Destination IP</TableCell>
                        <TableCell>Username</TableCell>
                        <TableCell>Action</TableCell>
                        <TableCell>Status</TableCell>
                    </TableRow>
                </TableHead>


                <TableBody>

                    {logs.map((log) => (

                        <TableRow key={log.id}>

                            <TableCell>
                                {log.timestamp}
                            </TableCell>

                            <TableCell>
                                {log.sourceIp}
                            </TableCell>

                            <TableCell>
                                {log.destinationIp}
                            </TableCell>

                            <TableCell>
                                {log.username}
                            </TableCell>

                            <TableCell>
                                {log.action}
                            </TableCell>

                            <TableCell>
                                <StatusBadge
                                    status={log.status}
                                />
                            </TableCell>

                        </TableRow>

                    ))}

                </TableBody>

            </Table>

        </TableContainer>
    );
}

export default LogsTable;