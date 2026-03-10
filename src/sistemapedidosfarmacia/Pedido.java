package sistemapedidosfarmacia;

public class Pedido {

    public static final String DIRECCION_PRINCIPAL = "Calle de la Rosa n. 28";
    public static final String DIRECCION_SECUNDARIA = "Calle Alcazabilla n. 3";

    private String nombreMedicamento;
    private String tipoMedicamento;
    private int cantidad;
    private String distribuidor;
    private boolean principal;
    private boolean secundaria;

    public Pedido(String nombreMedicamento, String tipoMedicamento, int cantidad,
                  String distribuidor, boolean principal, boolean secundaria) {
        this.nombreMedicamento = nombreMedicamento;
        this.tipoMedicamento = tipoMedicamento;
        this.cantidad = cantidad;
        this.distribuidor = distribuidor;
        this.principal = principal;
        this.secundaria = secundaria;
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public String getTipoMedicamento() {
        return tipoMedicamento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getDistribuidor() {
        return distribuidor;
    }

    public boolean isPrincipal() {
        return principal;
    }

    public boolean isSecundaria() {
        return secundaria;
    }
}