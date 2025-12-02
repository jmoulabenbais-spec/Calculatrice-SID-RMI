import java.rmi.server.UnicastRemoteObject;
import java.math.BigDecimal;
import java.math.RoundingMode;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PCSTAR
 */
public class CalcServeurImpl extends UnicastRemoteObject implements CalcServeurRemote {
  


    public CalcServeurImpl() throws java.rmi.RemoteException {
        super();
    }

   
    public BigDecimal calcul(BigDecimal a, BigDecimal b, String op) throws java.rmi.RemoteException {
        switch (op) {
            case "+": return a.add(b);
            case "-": return a.subtract(b);
            case "*": return a.multiply(b);
            case "/":
                if (b.compareTo(BigDecimal.ZERO) == 0) throw new ArithmeticException("Division par zéro");
                return a.divide(b, 10, RoundingMode.HALF_UP).stripTrailingZeros();
            default: return BigDecimal.ZERO;
        }
    }

    
}
