package cuentas;

/** Clase que representa una cuenta bancaria simple.
 * Permite consultar el saldo, ingresar y retirar dinero.
 */
public class CCuenta {

    /** Nombre del titular de la cuenta. */
    private String nombre;

    /** Identificador o número de cuenta. */
    private String cuenta;

    /** Saldo en la cuenta. */
    private double saldo;

    /** Tipo de interés asociado a la cuenta. */
    private double tipoInterés;

    /** Constructor vacío. */
    public CCuenta() {
    }

    /** Constructor con datos iniciales.
     * @param nom nombre del titular
     * @param cue identificador o número de cuenta
     * @param sal saldo inicial
     * @param tipo tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInterés = tipo;
    }

    /** Devuelve el saldo actual de la cuenta.
     * @return saldo actual
     */
    public double estado() {
        return saldo;
    }

    /** Ingresa una cantidad en la cuenta.
     * @param cantidad cantidad a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        saldo = saldo + cantidad;
    }

    /** Retira una cantidad de la cuenta.
     * @param cantidad cantidad a retirar
     * @throws Exception si la cantidad es negativa o cero, o si no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (estado() < cantidad) {
            throw new Exception("No se hay suficiente saldo");
        }
        saldo = saldo - cantidad;
    }

    /** Devuelve el nombre del titular.
     * @return nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /** Establece el nombre del titular.
     * @param nombre nombre del titular
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Devuelve el número o identificador de cuenta.
     * @return número de cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /** Establece el número de cuenta.
     * @param cuenta número de cuenta
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /** Devuelve el saldo actual.
     * @return saldo
     */
    public double getSaldo() {
        return saldo;
    }

    /** Establece el saldo.
     * @param saldo saldo a establecer
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /** Devuelve el tipo de interés.
     * @return tipo de interés
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /** Establece el tipo de interés.
     * @param tipoInterés tipo de interés
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}
