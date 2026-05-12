package br.com.fiap.model;

import com.google.gson.annotations.Expose;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MaterialEntregaModel {
    @Expose
    private String nomeMaterial;
    @Expose
    private Integer quantidade;
}