package model;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.annotations.Expose;
import lombok.Data;



@Data
public class EntregaModel {
    @Expose(serialize = false)
    private int numeroEntrega;
    @Expose
    private String nomeEntregador;
    @Expose
    private String localEntrega;
    @Expose
    private List<MaterialEntregaModel> materiais = new ArrayList<>();
    @Expose
    private String dataEntrega;
}