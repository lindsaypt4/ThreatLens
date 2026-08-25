import { useEffect, useState } from "react";
import api from "../services/api";

interface Incident {
    id: number;
    title: string;
    severity: string;
    status: string;
    alertIds: number[];
}

function Incidents() {

    const [incidents, setIncidents] = useState<Incident[]>([]);

    useEffect(() => {

        api.get("/incidents")
            .then((response) => {
                setIncidents(response.data);
            })
            .catch((error) => {
                console.error("Error fetching incidents:", error);
            });

    }, []);


    return (
        <div style={{ padding: "20px" }}>

            <h1>Incidents</h1>

            {incidents.map((incident) => (

                <div key={incident.id}>

                    <p>
                        ID: {incident.id}
                    </p>

                    <p>
                        Title: {incident.title}
                    </p>

                    <p>
                        Severity: {incident.severity}
                    </p>

                    <p>
                        Status: {incident.status}
                    </p>

                    <p>
                        Alert IDs: {incident.alertIds.join(", ")}
                    </p>

                    <hr />

                </div>

            ))}

        </div>
    );
}

export default Incidents;