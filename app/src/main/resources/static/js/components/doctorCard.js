import { deleteDoctor } from "../services/doctorServices.js";
import { getPatientData } from "../services/patientServices.js";

function textElement(tag, text, className) {
  const element = document.createElement(tag);
  element.textContent = text;
  if (className) {
    element.className = className;
  }
  return element;
}

export function createDoctorCard(doctor) {
  const card = document.createElement("div");
  card.classList.add("doctor-card");

  const role = localStorage.getItem("userRole");

  const infoDiv = document.createElement("div");
  infoDiv.classList.add("doctor-info");
  infoDiv.appendChild(textElement("h3", doctor.name));
  infoDiv.appendChild(textElement("p", `Specialty: ${doctor.specialty}`));
  infoDiv.appendChild(textElement("p", `Email: ${doctor.email}`));
  const times = (doctor.availableTimes || []).join(", ") || "Not available";
  infoDiv.appendChild(textElement("p", `Available: ${times}`));

  const actionsDiv = document.createElement("div");
  actionsDiv.classList.add("card-actions");

  if (role === "admin") {
    const removeBtn = textElement("button", "Delete", "delete-btn");
    removeBtn.addEventListener("click", async () => {
      if (!confirm(`Delete ${doctor.name}?`)) {
        return;
      }
      const token = localStorage.getItem("token");
      if (!token) {
        alert("Session expired. Please log in again.");
        return;
      }
      const { success, message } = await deleteDoctor(doctor.id, token);
      alert(message);
      if (success) {
        card.remove();
      }
    });
    actionsDiv.appendChild(removeBtn);
  } else if (role === "patient") {
    const bookNow = textElement("button", "Book Now", "book-btn");
    bookNow.addEventListener("click", () => {
      alert("Please log in to book an appointment.");
    });
    actionsDiv.appendChild(bookNow);
  } else if (role === "loggedPatient") {
    const bookNow = textElement("button", "Book Now", "book-btn");
    bookNow.addEventListener("click", async (e) => {
      const token = localStorage.getItem("token");
      if (!token) {
        window.location.href = "/pages/patientDashboard.html";
        return;
      }
      const patient = await getPatientData(token);
      if (!patient) {
        alert("Could not load your details. Please log in again.");
        return;
      }
      const { showBookingOverlay } = await import("../loggedPatient.js");
      showBookingOverlay(e, doctor, patient);
    });
    actionsDiv.appendChild(bookNow);
  }

  card.appendChild(infoDiv);
  card.appendChild(actionsDiv);
  return card;
}
