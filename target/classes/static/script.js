const API = ""; // A interface será servida pelo próprio Spring Boot na mesma origem.
const cache = { marcas: [], veiculos: [], clientes: [], funcionarios: [], vendas: [] };

const $ = (selector) => document.querySelector(selector);
const money = (value) => Number(value || 0).toLocaleString("pt-BR", { style: "currency", currency: "BRL" });
const dateBR = (value) => value ? new Date(`${value}T00:00:00`).toLocaleDateString("pt-BR") : "—";

function toast(message, error = false) {
  const el = $("#toast");
  el.textContent = message;
  el.className = `toast show${error ? " error" : ""}`;
  clearTimeout(toast.timer);
  toast.timer = setTimeout(() => el.className = "toast", 3500);
}

async function request(path, options = {}) {
  const response = await fetch(`${API}${path}`, {
    ...options,
    headers: { "Content-Type": "application/json", ...(options.headers || {}) }
  });
  const text = await response.text();
  let data = null;
  try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if (!response.ok) {
    const message = typeof data === "string" ? data : (data?.message || data?.error || `Erro HTTP ${response.status}`);
    throw new Error(message);
  }
  return data;
}

function showView(name) {
  document.querySelectorAll(".view").forEach(v => v.classList.toggle("active", v.id === name));
  document.querySelectorAll(".nav-item").forEach(b => b.classList.toggle("active", b.dataset.view === name));
  const labels = { dashboard: "Visão geral", veiculos: "Veículos", marcas: "Marcas", clientes: "Clientes", funcionarios: "Funcionários", vendas: "Vendas" };
  $("#page-title").textContent = labels[name] || "Visão geral";
  if (name !== "dashboard") loadSection(name);
}

async function loadSection(name) {
  try {
    if (name === "marcas") await loadMarcas();
    if (name === "veiculos") { await loadMarcas(); await loadVeiculos(); }
    if (name === "clientes") await loadClientes();
    if (name === "funcionarios") await loadFuncionarios();
    if (name === "vendas") {
      await Promise.all([loadClientes(), loadFuncionarios(), loadVeiculos(), loadVendas()]);
    }
  } catch (e) { toast(e.message, true); }
}

async function loadMarcas() {
  cache.marcas = await request("/marcas");
  $("#table-marcas").innerHTML = cache.marcas.length ? cache.marcas.map(m => `<tr><td>${m.id}</td><td>${escapeHTML(m.nome)}</td></tr>`).join("") : emptyRow(2);
  $("#veiculo-marca").innerHTML = `<option value="">Selecione</option>` + cache.marcas.map(m => `<option value="${m.id}">${escapeHTML(m.nome)}</option>`).join("");
}
async function loadVeiculos() {
  cache.veiculos = await request("/veiculos");
  $("#table-veiculos").innerHTML = cache.veiculos.length ? cache.veiculos.map(v => `<tr><td><b>${escapeHTML(v.marca?.nome || "Marca")} ${escapeHTML(v.modelo || "")}</b><br><small>${escapeHTML(v.cor || "")}</small></td><td>${escapeHTML(v.chassi || "—")}</td><td>${v.anoModelo || v.anoFabricacao || "—"}</td><td>${money(v.preco)}</td><td><span class="pill ${v.disponivel ? "yes" : "no"}">${v.disponivel ? "Disponível" : "Indisponível"}</span></td></tr>`).join("") : emptyRow(5);
  $("#venda-veiculo").innerHTML = `<option value="">Selecione</option>` + cache.veiculos.filter(v => v.disponivel).map(v => `<option value="${v.id}">${escapeHTML(v.marca?.nome || "")} ${escapeHTML(v.modelo || "")} — ${money(v.preco)}</option>`).join("");
}
async function loadClientes() {
  cache.clientes = await request("/clientes");
  $("#table-clientes").innerHTML = cache.clientes.length ? cache.clientes.map(c => `<tr><td>${escapeHTML(c.nome || "—")}</td><td>${escapeHTML(c.cpf || "—")}</td><td>${escapeHTML(c.cnpj || "—")}</td><td>${dateBR(c.nascimento)}</td></tr>`).join("") : emptyRow(4);
  $("#venda-cliente").innerHTML = `<option value="">Selecione</option>` + cache.clientes.map(c => `<option value="${c.id}">${escapeHTML(c.nome)}</option>`).join("");
}
async function loadFuncionarios() {
  cache.funcionarios = await request("/funcionarios");
  $("#table-funcionarios").innerHTML = cache.funcionarios.length ? cache.funcionarios.map(f => `<tr><td>${escapeHTML(f.nome || "—")}</td><td>${escapeHTML(f.matricula || "—")}</td></tr>`).join("") : emptyRow(2);
  $("#venda-funcionario").innerHTML = `<option value="">Selecione</option>` + cache.funcionarios.map(f => `<option value="${f.id}">${escapeHTML(f.nome)}</option>`).join("");
}
async function loadVendas() {
  cache.vendas = await request("/vendas");
  $("#table-vendas").innerHTML = cache.vendas.length ? cache.vendas.map(v => `<tr><td>${dateBR(v.dataVenda)}</td><td>${escapeHTML(v.cliente?.nome || "—")}</td><td>${escapeHTML((v.veiculo?.marca?.nome || "") + " " + (v.veiculo?.modelo || "—"))}</td><td>${money(v.valorVenda)}</td></tr>`).join("") : emptyRow(4);
}
function emptyRow(cols) { return `<tr><td class="empty" colspan="${cols}">Nenhum registro encontrado.</td></tr>`; }
function escapeHTML(value) {
  return String(value ?? "").replace(/[&<>"']/g, ch => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[ch]));
}

async function loadDashboard() {
  try {
    const [veiculos, clientes, vendas] = await Promise.all([request("/veiculos"), request("/clientes"), request("/vendas")]);
    $("#stat-veiculos").textContent = veiculos.length;
    $("#stat-disponiveis").textContent = veiculos.filter(v => v.disponivel).length;
    $("#stat-clientes").textContent = clientes.length;
    $("#stat-vendas").textContent = vendas.length;
    $("#api-status").textContent = "Conectada";
  } catch (e) {
    $("#api-status").textContent = "Sem conexão com a API";
    toast("Não foi possível conectar à API. Verifique se o Spring Boot está iniciado.", true);
  }
}

function formData(form) { return Object.fromEntries(new FormData(form).entries()); }
function numberOrNull(value) { return value === "" ? null : Number(value); }

$("#form-marcas").addEventListener("submit", async e => {
  e.preventDefault();
  try { await request("/marcas", { method: "POST", body: JSON.stringify(formData(e.target)) }); e.target.reset(); toast("Marca cadastrada com sucesso!"); await loadMarcas(); }
  catch (err) { toast(err.message, true); }
});

$("#form-veiculos").addEventListener("submit", async e => {
  e.preventDefault();
  const d = formData(e.target);
  const payload = {
    chassi: d.chassi, cor: d.cor, modelo: d.modelo,
    anoFabricacao: Number(d.anoFabricacao), anoModelo: Number(d.anoModelo),
    preco: Number(d.preco), cambio: d.cambio,
    marca: { id: Number(d.marcaId) }
  };
  try { await request("/veiculos", { method: "POST", body: JSON.stringify(payload) }); e.target.reset(); toast("Veículo cadastrado com sucesso!"); await loadVeiculos(); }
  catch (err) { toast(err.message, true); }
});

$("#form-clientes").addEventListener("submit", async e => {
  e.preventDefault();
  const d = formData(e.target);
  const payload = { nome: d.nome, cpf: d.cpf.trim() || null, cnpj: d.cnpj.trim() || null, nascimento: d.nascimento || null };
  try { await request("/clientes", { method: "POST", body: JSON.stringify(payload) }); e.target.reset(); toast("Cliente cadastrado com sucesso!"); await loadClientes(); }
  catch (err) { toast(err.message, true); }
});

$("#form-funcionarios").addEventListener("submit", async e => {
  e.preventDefault();
  const payload = formData(e.target);
  try { await request("/funcionarios", { method: "POST", body: JSON.stringify(payload) }); e.target.reset(); toast("Funcionário cadastrado com sucesso!"); await loadFuncionarios(); }
  catch (err) { toast(err.message, true); }
});

$("#form-vendas").addEventListener("submit", async e => {
  e.preventDefault();
  const d = formData(e.target);
  // Enviamos os objetos completos que vieram da API, não apenas os IDs.
  // Isso evita que o service receba um Veiculo parcial ao atualizar sua disponibilidade.
  const clienteSelecionado = cache.clientes.find(c => c.id === Number(d.clienteId));
  const funcionarioSelecionado = cache.funcionarios.find(f => f.id === Number(d.funcionarioId));
  const veiculoSelecionado = cache.veiculos.find(v => v.id === Number(d.veiculoId));
  const payload = {
    cliente: clienteSelecionado,
    funcionario: funcionarioSelecionado,
    veiculo: veiculoSelecionado,
    dataVenda: new Date().toISOString().slice(0, 10),
    valorVenda: Number(d.valorVenda)
  };
  try {
    await request("/vendas", { method: "POST", body: JSON.stringify(payload) });
    e.target.reset(); toast("Venda registrada! O veículo foi marcado como indisponível.");
    await Promise.all([loadVendas(), loadVeiculos(), loadDashboard()]);
  } catch (err) { toast(err.message, true); }
});

document.querySelectorAll(".nav-item").forEach(b => b.addEventListener("click", () => showView(b.dataset.view)));
document.querySelectorAll("[data-go]").forEach(b => b.addEventListener("click", () => showView(b.dataset.go)));
document.querySelectorAll("[data-refresh]").forEach(b => b.addEventListener("click", () => loadSection(b.dataset.refresh)));
$("#today").textContent = new Date().toLocaleDateString("pt-BR", { weekday: "short", day: "2-digit", month: "short", year: "numeric" });

loadDashboard();
