import { getAllAppointments } from "./services/appointmentRecordService.js";
import { createPatientRow } from "./components/patientRows.js";

const tableBody = document.getElementById("patientTableBody");
const datePicker = document.getElementById("datePicker");
const todayButton = document.getElementById("todayButton");
const searchBar = document.getElementById("searchBar");

function today() {
  const now = new Date();
  const offset = now.getTimezoneOffset() * 60000;
  return new Date(now - offset).toISOString().split("T")[0];
}

let selectedDate = today();
let patientName = "null";
const token = localStorage.getItem("token");

datePicker.value = selectedDate;

searchBar.addEventListener("input", () => {
  const value = searchBar.value.trim();
  patientName = value.length > 0 ? value : "null";
  loadAppointments();
});

todayButton.addEventListener("click", () => {
  selectedDate = today();
  datePicker.value = selectedDate;
  loadAppointments();
});

datePicker.addEventListener("change", () => {
  selectedDate = datePicker.value || today();
  loadAppointments();
});

function messageRow(text) {
  tableBody.innerHTML = `<tr><td colspan="6" class="noPatientRecord">${text}</td></tr>`;
}

let loadRequestId = 0;

async function loadAppointments() {
  const requestId = ++loadRequestId;
  try {
    const data = await getAllAppointments(selectedDate, encodeURIComponent(patientName), token);
    if (requestId !== loadRequestId) {
      return;
    }
    const appointments = (data && data.appointments) || [];
    tableBody.innerHTML = "";

    if (appointments.length === 0) {
      messageRow(`No Appointments found for ${selectedDate === today() ? "today" : selectedDate}.`);
      return;
    }

    appointments.forEach(appointment => {
      const patient = {
        id: appointment.patientId ?? appointment.patient?.id,
        name: appointment.patientName ?? appointment.patient?.name,
        phone: appointment.patientPhone ?? appointment.patient?.phone,
        email: appointment.patientEmail ?? appointment.patient?.email
      };
      const doctorId = appointment.doctorId ?? appointment.doctor?.id;
      tableBody.appendChild(createPatientRow(patient, appointment.id, doctorId, appointment.appointmentTime));
    });
  } catch (error) {
    console.error("Error loading appointments:", error);
    messageRow("Error loading appointments. Try again later.");
  }
}

document.addEventListener("DOMContentLoaded", () => {
  renderContent();
  loadAppointments();
});
