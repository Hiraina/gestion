const postes = document.getElementById("poste");
const departement = document.getElementById("departement");
const centreCout = document.getElementById("centre_cout");

const centresCout = {};

fetch("/carriere/api/centres-cout")
  .then(r => r.json())
  .then(list => {
    list.forEach(c => { centresCout[c.idDepartement] = c.code; });
  });

postes.addEventListener("change", function () {
  const option = this.options[this.selectedIndex];
  const idDepartement = option.dataset.departement;
  departement.value = idDepartement || "";
  centreCout.value = centresCout[idDepartement] || "";
});

const form = document.getElementById("demande-materiel-form");
form.addEventListener("submit", function (e) {
  e.preventDefault();
  const data = new FormData(form);
  const params = new URLSearchParams();
  for (const [k, v] of data.entries()) params.append(k, v);
  fetch("/carriere/employe/demandes/soumettre", { method: "POST", body: params })
    .then(r => r.json())
    .then(res => {
      alert(res.message || "Demande envoyée.");
      form.reset();
      centreCout.value = "";
    })
    .catch(() => alert("Erreur lors de l'envoi."));
});
