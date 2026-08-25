import { useEffect, useState } from "react";
import TextField from "@mui/material/TextField";
import api from "../services/api";
import LogsTable from "../components/LogsTable";

interface SecurityLog {
    id: number;
    timestamp: string;
    sourceIp: string;
    destinationIp: string;
    username: string;
    action: string;
    status: string;
}

function Logs() {

    const [logs, setLogs] = useState<SecurityLog[]>([]);
    const [search, setSearch] = useState("");

    useEffect(() => {

        api.get("/logs")
            .then((response) => {
                setLogs(response.data);
            })
            .catch((error) => {
                console.error("Error fetching logs:", error);
            });

    }, []);


    const filteredLogs = logs.filter((log) => {

        const value =
            search.toLowerCase();

        return (
            log.username.toLowerCase().includes(value) ||
            log.sourceIp.includes(value) ||
            log.action.toLowerCase().includes(value) ||
            log.status.toLowerCase().includes(value)
        );
    });


    return (
        <div style={{ padding: "20px" }}>

            <h1>Security Logs</h1>


            <TextField
                label="Search logs"
                variant="outlined"
                fullWidth
                margin="normal"
                value={search}
                onChange={(event) =>
                    setSearch(event.target.value)
                }
            />


            <LogsTable logs={filteredLogs} />

        </div>
    );
}

export default Logs;