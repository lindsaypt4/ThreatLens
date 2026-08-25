import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/Navbar";

import Dashboard from "./pages/Dashboard";
import Logs from "./pages/Logs";
import Alerts from "./pages/Alerts";
import Incidents from "./pages/Incidents";

function App() {

    return (
        <BrowserRouter>

            <Navbar />

            <Routes>

                <Route
                    path="/"
                    element={<Dashboard />}
                />

                <Route
                    path="/logs"
                    element={<Logs />}
                />

                <Route
                    path="/alerts"
                    element={<Alerts />}
                />

                <Route
                    path="/incidents"
                    element={<Incidents />}
                />

            </Routes>

        </BrowserRouter>
    );
}

export default App;