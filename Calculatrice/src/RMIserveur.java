import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi. RemoteException;
import java.rmi.registry.LocateRegistry;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PCSTAR
 */
public class RMIserveur {
      public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
             CalcServeurImpl cal =new CalcServeurImpl();
           
            Naming.rebind("rmi://localhost:1099/refcalc", (Remote) cal);
            System.out.println("✅ Serveur RMI lancé ...");
        } catch (Exception e) {
            e.printStackTrace();
        }
 
    }
     
}
