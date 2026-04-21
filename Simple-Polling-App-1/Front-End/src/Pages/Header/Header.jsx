import React from "react";
import { AppBar, Box, Button, IconButton, Toolbar, Typography } from "@mui/material";
import { Link } from "react-router-dom";
import MenuIcon from "@mui/icons-material/Menu"

function Header() {
  return (
    <div>
      <Box sx = {{flexGrow: 1}}>
        <AppBar position="static">
          <Toolbar>
            <IconButton
              size="large"
              edge="start"
              color="inherit"
              aria-label="menu"
              sx={{mr: 2}}
            >
              
              <MenuIcon></MenuIcon>

            </IconButton>

          <Typography variant="h6" component="div" sx={{flexGrow: 1}}>
            Polling App
          </Typography>

          <Button component={Link} to = "/login" color="inherit">Login</Button>
          <Button component={Link} to = "/register" color="inherit">Register</Button>

          </Toolbar>
        </AppBar>
      </Box>
    </div>
  );
}

export default Header;
