import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Home from './pages/Home'
import FacilityDetails from './pages/FacilityDetails'
import Login from './pages/Login.jsx';
import Register from './pages/Register.jsx';
import Profile from './pages/Profile.jsx'
import MyBookings from "./pages/MyBookings.jsx";
import MyNotification from "./pages/MyNotification.jsx"
import MyFacilities from "./pages/MyFacilities.jsx";
import CreateFacility from "./pages/CreateFacility.jsx";
import EditFacility from "./pages/EditFacility.jsx";
import ResetPassword from "./pages/ResetPassword.jsx";

function App() {

  return (
      <BrowserRouter>

        <Routes>

            <Route path="/" element={<Home />} />

            <Route path="/facilities/:id" element={<FacilityDetails />} />

            <Route path="/login" element={<Login />} />

            <Route path="/register" element={<Register />} />

            <Route path="/profile" element={<Profile />} />

            <Route path="/my-bookings" element={<MyBookings />} />

            <Route path="/notifications" element={<MyNotification />} />

            <Route path="/my-facilities" element={<MyFacilities />} />

            <Route path="/create-facility" element={<CreateFacility />} />

            <Route path="/facilities/:id/edit" element={<EditFacility />} />

            <Route path="/reset-password" element={<ResetPassword />} />

        </Routes>

      </BrowserRouter>
  )
}

export default App