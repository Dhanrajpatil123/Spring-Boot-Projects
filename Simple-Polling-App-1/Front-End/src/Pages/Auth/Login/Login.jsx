import React, { useEffect, useState } from "react";
import {
  Avatar,
  Backdrop,
  Button,
  CircularProgress,
  CssBaseline,
  TextField,
  Typography,
  Link,
  createTheme,
  ThemeProvider,
  Box,
  Container,
  Grid,
} from "@mui/material";
import LockOutlinedIcon from "@mui/icons-material/LockOutlined";
import { useLocation, useNavigate } from "react-router-dom";

const defaultTheme = createTheme();

function Login() {
  const [formData, setFormData] = useState({
    email: "",
    password: "",
  });

  const [loading, setLoading] = useState(false);

  const location = useLocation();

  const navigate = useNavigate();

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    // console.log(formData);

    // Simulate login process delay
    setTimeout(() => setLoading(false), 1000);
  };

  // Prefill email and password if redirected from signup

  useEffect(() => {
    if (location.state) {
      setFormData({
        email: location.state.email || "",
        password: location.state.password || "",
      });
    }
  }, [location.state]);

  return (
    <ThemeProvider theme={defaultTheme}>
      <Container component="main" maxWidth="xs">
        <CssBaseline />

        <Box
          sx={{
            marginTop: 8,
            display: "flex",
            flexDirection: "column",
            alignItems: "center",
          }}
        >
          <Avatar sx={{ m: 1, bgcolor: "primary.main" }}>
            <LockOutlinedIcon />
          </Avatar>

          <Typography component="h1" variant="h5">
            Sign in
          </Typography>

          <Box
            component="form"
            onSubmit={handleSubmit}
            noValidate
            sx={{ mt: 1 }}
          >
            <TextField
              margin="normal"
              required
              fullWidth
              id="email"
              label="Email Address"
              name="email"
              type="email"
              autoComplete="email"
              autoFocus
              value={formData.email}
              onChange={handleInputChange}
            />

            <TextField
              margin="normal"
              required
              fullWidth
              id="password"
              label="Password"
              name="password"
              type="password"
              autoComplete="current-password"
              value={formData.password}
              onChange={handleInputChange}
            />

            <Button
              type="submit"
              fullWidth
              variant="contained"
              sx={{ mt: 3, mb: 2 }}
              disabled={!formData.email || !formData.password}
            >
              {loading ? (
                <CircularProgress color="inherit" size={24} />
              ) : (
                "Sign In"
              )}
            </Button>

            <Grid container justifyContent="flex-end">
              <Grid item>
                <Link
                  onClick={() => navigate("/register")}
                  variant="body2"
                  sx={{ cursor: "pointer" }}
                >
                  Don't have an account? Sign up
                </Link>
              </Grid>
            </Grid>
          </Box>
        </Box>
      </Container>

      <Backdrop
        sx={{ color: "#fff", zIndex: (theme) => theme.zIndex.drawer + 1 }}
        open={loading}
      >
        <CircularProgress color="inherit" />
      </Backdrop>
    </ThemeProvider>
  );
}

export default Login;
