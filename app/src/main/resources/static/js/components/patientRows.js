// patientRows.js
export function createPatientRow(patient, appointmentId, doctorId, appointmentTime) {
  const tr = document.createElement("tr");
  const time = appointmentTime ? String(appointmentTime).replace("T", " ").slice(0, 16) : "-";
  tr.innerHTML = `
      <td class="patient-id" title="View patient record">${patient.id}</td>
      <td>${patient.name}</td>
      <td>${time}</td>
      <td>${patient.phone}</td>
      <td>${patient.email}</td>
      <td><img src="../assets/images/addPrescriptionIcon/addPrescription.png" alt="addPrescriptionIcon" class="prescription-btn" data-id="${patient.id}"></img></td>
    `;

  // Attach event listeners
  tr.querySelector(".patient-id").addEventListener("click", () => {
    window.location.href = `/pages/patientRecord.html?id=${patient.id}&doctorId=${doctorId}`;
  });

  tr.querySelector(".prescription-btn").addEventListener("click", () => {
    window.location.href = `/pages/addPrescription.html?appointmentId=${appointmentId}&patientName=${patient.name}`;
  });

  return tr;
}
