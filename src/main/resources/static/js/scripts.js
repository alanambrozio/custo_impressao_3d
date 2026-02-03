// Ao carregar a página, busca os dados iniciais
window.onload = () => {
    atualizarDropdowns();
    listarPecas();
};

// Função para atualizar todos os selects (dropdowns) da página
async function atualizarDropdowns() {
    try {
        const [mats, imps, custos] = await Promise.all([
            fetch('/api/materiais').then(r => r.json()),
            fetch('/api/impressoras').then(r => r.json()),
            fetch('/api/custos').then(r => r.json())
        ]);

        const selMaterial = document.getElementById('selMaterial');
        const selImpressora = document.getElementById('selImpressora');
        const selCusto = document.getElementById('selCusto');

        selMaterial.innerHTML = mats.map(m => `<option value="${m.id}">${m.nome}</option>`).join('');
        selImpressora.innerHTML = imps.map(i => `<option value="${i.id}">${i.nome}</option>`).join('');
        selCusto.innerHTML = custos.map(c => `<option value="${c.id}">Config: ${c.nome || c.id} (R$ ${c.precoKWh}/kWh)</option>`).join('');
    } catch (error) {
        console.error("Erro ao carregar dropdowns:", error);
    }
}

// Funções de Cadastro (POST)
async function salvarcusto() {
    try {
        // Captura os elementos para garantir que existem
        const nome = document.getElementById('cusNome').value;
        const kwh = document.getElementById('cusKwh').value;
        const perda = document.getElementById('cusPerda').value;
        const acabamento = document.getElementById('cusAcabamento').value;

        // Monta o objeto para o backend
        const payload = {
            nome: nome,
            precoKWh: parseFloat(kwh),
            perdaMaterial: parseFloat(perda) / 100, // Converte % para decimal
            acabamentoCusto: parseFloat(acabamento) / 100
        };

        const response = await fetch('/api/custos', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            alert("Configuração de custo salva!");
            atualizarDropdowns(); // Atualiza o select do orçamento
        } else {
            console.error("Erro no servidor:", response.status);
            alert("Erro ao salvar no servidor.");
        }
    } catch (error) {
        console.error("Erro na execução do script:", error);
        alert("Erro no navegador. Verifique o console (F12).");
    }
}

async function salvarMaterial() {
    const payload = {
        nome: document.getElementById('matNome').value,
        precoPorKg: parseFloat(document.getElementById('matPreco').value)
    };
    await fetch('/api/materiais', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(payload)
    });
    alert("Material salvo!");
    atualizarDropdowns();
}

async function salvarImpressora() {
    const payload = {
        nome: document.getElementById('impNome').value,
        potencia: parseFloat(document.getElementById('impPotencia').value)
    };
    await fetch('/api/impressoras', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(payload)
    });
    alert("Impressora salva!");
    atualizarDropdowns();
}

// Função Principal: Calcular e Salvar Peça
async function calcularPeca() {
    const payload = {
        nome: document.getElementById('pecaNome').value,
        peso: parseFloat(document.getElementById('pecaPeso').value),
        tempoDeImpressao: parseFloat(document.getElementById('pecaTempo').value),
        material: { id: parseInt(document.getElementById('selMaterial').value) },
        impressora: { id: parseInt(document.getElementById('selImpressora').value) },
        custos: { id: parseInt(document.getElementById('selCusto').value) }
    };

    const response = await fetch('/api/pecas', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(payload)
    });

    if(response.ok) {
        alert("Cálculo realizado e salvo com sucesso!");
        listarPecas();
    } else {
        alert("Erro ao calcular peça. Verifique se selecionou todos os campos.");
    }
}

// Funções de Listagem e Exclusão
async function listarPecas() {
    const pecas = await fetch('/api/pecas').then(r => r.json());
    const tbody = document.querySelector("#tabelaPecas tbody");
    tbody.innerHTML = pecas.map(p => `
        <tr>
            <td>${p.nome}</td>
            <td>${p.material ? p.material.nome : 'N/A'}</td>
            <td>R$ ${p.custoTotal ? p.custoTotal.toFixed(2) : '0.00'}</td>
            <td><button class="secondary" onclick="excluirPeca(${p.id})">Apagar</button></td>
        </tr>
    `).join('');
}

async function excluirPeca(id) {
    if(confirm("Deseja realmente excluir este orçamento?")) {
        await fetch(`/api/pecas/${id}`, { method: 'DELETE' });
        listarPecas();
    }
}