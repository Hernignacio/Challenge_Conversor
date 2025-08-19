import java.text.DecimalFormat;

public class Cambio implements Comparable<Cambio> {
    private final Double rate;
    private final Double result;
    private final String baseCode;
    private final String targetCode;
    private final Double montoOriginal;
    private final String fecha;
    private final String estado;

    public Cambio (CambioOmdb miCambioOmdb, Double montoOriginal) {
        this.rate = Double.valueOf(miCambioOmdb.conversion_rate());
        this.result = Double.valueOf(miCambioOmdb.conversion_result());
        this.baseCode = miCambioOmdb.base_code();
        this.targetCode = miCambioOmdb.target_code();
        this.montoOriginal = montoOriginal;
        this.fecha = java.time.LocalDateTime.now().toString();
        this.estado = "exitoso";
    }

    public String getResultFormat() {
        DecimalFormat df = new DecimalFormat("#.##");
        return df.format(this.result);
    }
    public String getRate() {
        return String.format("%.2f", rate);
    }
    public double getResult() {
        return result;
    }
    public String getBaseCode() {
        return baseCode;
    }
    public String getTargetCode() {
        return targetCode;
    }
    public Double getMontoOriginal() {
        return montoOriginal;
    }
    public String getFecha() {
        return fecha;
    }
    public String getEstado() {
        return estado;
    }
    public Double getRateDouble() {
        return rate;
    }

    @Override
    public int compareTo(Cambio otroCambio) {
        return this.getRate().compareTo(otroCambio.getRate());
    }

    @Override
    public String toString() {
        return "Tipo de Cambio equivalente a $1"+ baseCode +" = $"+ rate + " " + targetCode +
                ". Monto solicitado es equivalente a = $" + getResultFormat() + " " + targetCode+
                "\n" + "***********************************************************************";
    }
}
