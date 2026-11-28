/*
 * JavaScript do AuDote. É só um reforço: sem ele o site continua funcionando,
 * porque os botões "Aplicar", "OK" e "Carregar cidades" ficam dentro de <noscript>.
 */
document.addEventListener('DOMContentLoaded', function () {

    // 1) Filtros da página inicial: ao mudar um campo, envia o formulário sozinho
    document.querySelectorAll('form[data-auto]').forEach(function (form) {
        form.addEventListener('change', function () {
            form.requestSubmit();
        });
    });

    // 2) Cadastro: ao trocar o estado, troca a lista de cidades sem recarregar a página
    //    (assim a foto já escolhida não se perde)
    var cadastro = document.querySelector('form[data-cadastro]');
    if (cadastro) {
        var estado = cadastro.elements['estado'];
        var cidade = cadastro.elements['cidade'];
        var pedido = 0;

        estado.addEventListener('change', function () {
            var numero = ++pedido;
            fetch(cadastro.dataset.cidadesUrl + '?estado=' + encodeURIComponent(estado.value))
                .then(function (resposta) { return resposta.text(); })
                .then(function (texto) {
                    if (numero !== pedido) {
                        return; // chegou uma resposta mais nova, esta fica de lado
                    }
                    cidade.length = 0;
                    cidade.add(new Option('Selecione', ''));
                    texto.split('\n').forEach(function (nome) {
                        if (nome) {
                            cidade.add(new Option(nome, nome));
                        }
                    });
                });
        });
    }

    // 3) Menu do celular: fecha ao tocar em um link
    var menu = document.getElementById('menu-check');
    document.querySelectorAll('.menu a').forEach(function (link) {
        link.addEventListener('click', function () {
            if (menu) {
                menu.checked = false;
            }
        });
    });

    // 4) "Adotar" e "Mais filtros": fecham ao clicar fora ou apertar Esc
    function fecharMenusAbertos(fora) {
        document.querySelectorAll('details[open]').forEach(function (d) {
            if (!fora || !d.contains(fora)) {
                d.removeAttribute('open');
            }
        });
    }
    document.addEventListener('click', function (e) { fecharMenusAbertos(e.target); });
    document.addEventListener('keydown', function (e) {
        if (e.key === 'Escape') {
            fecharMenusAbertos(null);
        }
    });
});
