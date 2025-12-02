import java.rmi.Remote;
import java.rmi.RemoteException;
import java.math.BigDecimal;
import java.rmi.Naming;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author PCSTAR
 */
public interface CalcServeurRemote extends Remote {
    
    BigDecimal calcul(BigDecimal a, BigDecimal b, String op) throws RemoteException;

    
}
