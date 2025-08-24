/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pets_shop;

/**
 *
 * @author dkawy
 */
public class Pet_Shop {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ProgressBar pb =new ProgressBar();
        pb.setVisible(true);
        try{
            for(int x=0;x<=100;x++)
            {
                Thread.sleep(50);
                pb.jLabel3.setText(Integer.toString(x)+"%");
                pb.jProgressBar1.setValue(x);
            }
            Home lf =new Home();
            lf.setVisible(true);
            pb.setVisible(false);
            
        }catch(Exception ex)
        {
        
    }
    
}
}
