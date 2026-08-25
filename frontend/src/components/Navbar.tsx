import AppBar from "@mui/material/AppBar";
import Toolbar from "@mui/material/Toolbar";
import Button from "@mui/material/Button";
import Box from "@mui/material/Box";
import { Link } from "react-router-dom";

function Navbar() {

    return (
        <AppBar position="static">

            <Toolbar>

                <Box sx={{ flexGrow: 1 }}>

                    <Button
                        color="inherit"
                        component={Link}
                        to="/"
                    >
                        Dashboard
                    </Button>


                    <Button
                        color="inherit"
                        component={Link}
                        to="/logs"
                    >
                        Logs
                    </Button>


                    <Button
                        color="inherit"
                        component={Link}
                        to="/alerts"
                    >
                        Alerts
                    </Button>


                    <Button
                        color="inherit"
                        component={Link}
                        to="/incidents"
                    >
                        Incidents
                    </Button>

                </Box>

            </Toolbar>

        </AppBar>
    );
}

export default Navbar;