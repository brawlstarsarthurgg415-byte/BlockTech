package com.blocktech.client.screen;

import java.util.List;

public final class DevicePartCatalog {
    public record Part(String id, String name, String description) {}

    private static Part p(String id, String name, String description) {
        return new Part(id, name, description);
    }

    public static List<Part> forDevice(String device) {
        return switch (device) {
            case "computer" -> List.of(
                p("processor", "Processador", "Unidade principal de processamento."),
                p("memory", "Memória RAM", "Capacidade de executar aplicativos."),
                p("storage", "Armazenamento", "Espaço para arquivos e programas."),
                p("display", "Tela", "Componente visual do computador."),
                p("cooling", "Refrigeração", "Mantém a temperatura do sistema."),
                p("network", "Rede", "Conexão de rede do computador.")
            );
            case "television" -> List.of(
                p("panel", "Painel", "Tela principal da televisão."),
                p("backlight", "Iluminação", "Iluminação do painel."),
                p("speakers", "Alto-falantes", "Saída de áudio da TV."),
                p("controller", "Controladora", "Gerencia as funções da televisão."),
                p("ports", "Conexões", "Entradas e saídas de mídia."),
                p("remote", "Controle remoto", "Vinculação do controle da televisão.")
            );
            case "printer" -> List.of(
                p("black_ink", "Cartucho preto", "Reservatório substituível de tinta preta."),
                p("color_ink", "Cartucho colorido", "Reservatório substituível de tinta colorida."),
                p("printhead", "Cabeçote", "Distribui a tinta durante a impressão."),
                p("nozzle", "Bocal", "Ajusta a precisão e a qualidade da impressão."),
                p("waste_sponge", "Espuma absorvente", "Armazena o excesso de tinta e precisa ser substituída."),
                p("paper_roller", "Rolo de papel", "Conduz as folhas pelo mecanismo."),
                p("feed_motor", "Motor de alimentação", "Move o papel durante a impressão.")
            );
            case "smart_fridge" -> List.of(
                p("compressor", "Compressor", "Sistema de refrigeração da geladeira."),
                p("thermostat", "Termostato", "Regula a temperatura interna."),
                p("door_seal", "Vedação", "Ajuda a manter o ar frio dentro da geladeira."),
                p("water_filter", "Filtro de água", "Filtra a água do dispensador."),
                p("cooling_sensor", "Sensor térmico", "Monitora a temperatura interna.")
            );
            case "smart_stove" -> List.of(
                p("heating", "Aquecimento", "Módulo de aquecimento do fogão."),
                p("thermostat", "Termostato", "Regula a temperatura de preparo."),
                p("control_board", "Controladora", "Gerencia os modos do aparelho."),
                p("safety_sensor", "Sensor de segurança", "Monitora o funcionamento do aparelho.")
            );
            case "smart_washer" -> List.of(
                p("motor", "Motor", "Move o tambor da lavadora."),
                p("drum", "Tambor", "Compartimento das roupas."),
                p("water_pump", "Bomba de água", "Move a água durante os ciclos."),
                p("inlet_valve", "Válvula de entrada", "Controla a entrada de água."),
                p("filter", "Filtro", "Retém resíduos do processo de lavagem."),
                p("controller", "Controladora", "Gerencia os ciclos de lavagem.")
            );
            case "farm_robot" -> List.of(
                p("battery", "Bateria", "Reserva de energia do robô."),
                p("drive", "Locomoção", "Módulo de movimentação."),
                p("sensor", "Sensor", "Detecta o ambiente de trabalho."),
                p("tool_mount", "Ferramenta", "Define a tarefa agrícola equipada."),
                p("cargo", "Compartimento", "Armazena os itens coletados."),
                p("controller", "Controladora", "Executa a rotina configurada.")
            );
            case "house_mapper" -> List.of(
                p("scanner", "Scanner", "Captura os blocos dentro da área selecionada."),
                p("range", "Alcance", "Define a distância máxima de mapeamento."),
                p("calibration", "Calibração", "Melhora a precisão das medidas."),
                p("storage", "Memória do mapa", "Guarda os dados do levantamento.")
            );
            case "smart_home_panel", "house_linker" -> List.of(
                p("controller", "Controladora", "Gerencia os dispositivos vinculados."),
                p("wireless", "Conexão sem fio", "Comunicação com aparelhos compatíveis."),
                p("room_map", "Mapa dos cômodos", "Organiza aparelhos por cômodo."),
                p("automation", "Automações", "Regras e rotinas da casa."),
                p("power", "Alimentação", "Energia do sistema.")
            );
            case "motion_sensor", "security_camera", "floodlight_camera", "smart_smoke_alarm" -> List.of(
                p("sensor", "Sensor principal", "Componente responsável pela detecção."),
                p("range", "Alcance", "Distância de detecção configurável."),
                p("controller", "Controladora", "Processa os dados do sensor."),
                p("wireless", "Comunicação", "Envia alertas ao painel da casa."),
                p("power", "Alimentação", "Energia do aparelho.")
            );
            case "smart_bulb" -> List.of(
                p("led_array", "Matriz de LEDs", "Conjunto de emissores de luz."),
                p("controller", "Controladora", "Gerencia brilho e modos."),
                p("wireless", "Módulo sem fio", "Recebe comandos do painel."),
                p("power", "Alimentação", "Energia da lâmpada.")
            );
            default -> List.of(
                p("controller", "Controladora", "Gerencia as funções do dispositivo."),
                p("power", "Alimentação", "Fornece energia ao dispositivo."),
                p("wireless", "Comunicação", "Conecta o dispositivo ao painel."),
                p("sensor", "Sensores", "Monitora o funcionamento do dispositivo.")
            );
        };
    }

    private DevicePartCatalog() {}
}
