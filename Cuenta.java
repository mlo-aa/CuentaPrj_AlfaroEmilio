
/**
 * Write a description of class Cuenta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta
{
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;
    
    
    /// Constructor
    public Cuenta(String nombreCuentaHabienteP, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabienteP;
        this.saldo = pSaldo;
        cantCuentasCreadas ++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
    
        fechaCreacion = determinarFechaHoraActual();
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
    }
    
    public Cuenta(double pSaldo){
        this("", pSaldo);
    }
    
    private String determinarFechaHoraActual() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }
    
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente){
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }
    
    public String getCodCuenta() {
        return codCuenta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public double depositar(double monto) {
        saldo += monto;
        cantDepositosRealizados++;
        return saldo;
    }
    
    public double retirar(double monto) {
        if (!validarRetiro(monto)) {
            return saldo;
        }
        saldo -= monto;
        cantRetirosExitososRealizados++;
        return saldo;
    }
    
    public boolean validarRetiro(double monto) {
        return monto <= saldo;
    }
    
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }
    
    public String toString() {
        String msg = "";
    
        msg += "========== Estado de cuenta ==========\n";
        msg += "Código: " + codCuenta + "\n";
        msg += "Nombre: " + nombreCuentaHabiente + "\n";
        msg += "Saldo Actual: " + saldo + "\n";
        msg += "Fecha de Creacion:" + fechaCreacion + "\n";
        msg += "Cantidad de Depositos Realizados: " + cantDepositosRealizados + "\n";
        msg += "Cantidad de Retiros Exitosos Realizados: " + cantRetirosExitososRealizados + "\n";
        msg += "=====================================\n\n";
        
        return msg;
    }
}


  
    