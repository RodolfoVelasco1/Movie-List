import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom";
import SeriesPage from "../components/screens/SeriesPage";
import MoviesPage from "../components/screens/MoviesPage";
import Home from "../components/screens/Home";



export const AppRoutes = () => {
    return (
      <BrowserRouter>
          <Routes>
          <Route path="/" element={<Navigate to="/home" replace />} />
          <Route path="*" element={<Navigate to="/home" replace />} />
          <Route path="/home" element={<Home />} />
          <Route path="/movies" element={<MoviesPage />} />
          <Route path="/series" element={<SeriesPage />} />
          </Routes>
      </BrowserRouter>
  
    );
  }