import { openModal } from "./components/modals.js";
import { getDoctors, filterDoctors, saveDoctor } from "./services/doctorServices.js";
import { createDoctorCard } from "./components/doctorCard.js";

window.openModal = openModal;

const contentDiv = document.getElementById("content");

document.addEventListener("DOMContentLoaded", () => {
  loadDoctorCards();
});

document.getElementById("searchBar").addEventListener("input", filterDoctorsOnChange);
document.getElementById("filterTime").addEventListener("change", filterDoctorsOnChange);
document.getElementById("filterSpecialty").addEventListener("change", filterDoctorsOnChange);

async function loadDoctorCards() {
  try {
    const doctors = await getDoctors();
    renderDoctorCards(doctors);
  } catch (error) {
    console.error("Failed to load doctors:", error);
  }
}

let filterRequestId = 0;

async function filterDoctorsOnChange() {
  const requestId = ++filterRequestId;
  const name = document.getElementById("searchBar").value.trim() || null;
  const time = document.getElementById("filterTime").value || null;
  const specialty = document.getElementById("filterSpecialty").value || null;

  try {
    const { doctors } = await filterDoctors(name, time, specialty);
    if (requestId !== filterRequestId) {
      return;
    }
    if (doctors.length > 0) {
      renderDoctorCards(doctors);
    } else {
      contentDiv.innerHTML = `<p class="noRecord">No doctors found with the given filters.</p>`;
    }
  } catch (error) {
    console.error("Failed to filter doctors:", error);
    alert("An error occurred while filtering doctors.");
  }
}

function renderDoctorCards(doctors) {
  contentDiv.innerHTML = "";
  if (!doctors || doctors.length === 0) {
    contentDiv.innerHTML = `<p class="noRecord">No doctors registered yet.</p>`;
    return;
  }
  doctors.forEach(doctor => contentDiv.appendChild(createDoctorCard(doctor)));
}

window.adminAddDoctor = async function () {
  const name = document.getElementById("doctorName").value.trim();
  const specialty = document.getElementById("specialization").value;
  const email = document.getElementById("doctorEmail").value.trim();
  const password = document.getElementById("doctorPassword").value;
  const phone = document.getElementById("doctorPhone").value.trim();
  const availableTimes = Array.from(
    document.querySelectorAll('input[name="availability"]:checked')
  ).map(checkbox => checkbox.value);

  if (!name || !specialty || !email || !password || !phone) {
    alert("Please fill in all fields.");
    return;
  }

  const token = localStorage.getItem("token");
  if (!token) {
    alert("Session expired. Please log in again.");
    return;
  }

  const doctor = { name, specialty, email, password, phone, availableTimes };
  const { success, message } = await saveDoctor(doctor, token);

  if (success) {
    alert(message);
    document.getElementById("modal").style.display = "none";
    window.location.reload();
  } else {
    alert(message);
  }
};
