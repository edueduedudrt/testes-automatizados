package br.com.fiap.model;

import com.google.gson.annotations.Expose;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class EntregaModel {
    @Expose
    private Integer numeroEntrega;
    @Expose
    private String nomeEntregador;
    @Expose
    private String localEntrega;
    @Expose
    private String dataEntrega;
    @Expose
    private List<MaterialEntregaModel> materiais = new ArrayList<>();
}