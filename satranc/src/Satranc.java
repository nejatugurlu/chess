
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;


public class Satranc {

	public JPanel	tAHTAcercevesi= new JPanel();
	JPanel	pUstSira= new JPanel(); ;
	JPanel	pAltSira= new JPanel();
	JPanel 	pSolSutun = new JPanel();
 	JPanel 	pSagSutun = new JPanel();
 
	public JPanel  sATRANCpaneli = new JPanel();
	public JPanel  tAHTApaneli = new JPanel();
    
    private static final int RENK[] = {
        1, 1, 1, 1, 1, 1, 1, 1,
        1, 1, 1, 1, 1, 1, 1, 1,
        1, 1, 1, 1, 1, 1, 1, 1,
        1, 1, 1, 1, 1, 1, 1, 1,
        1, 1, 1, 1, 1, 1, 1, 1,
        1, 1, 1, 1, 1, 1, 1, 1,
        0, 0, 0, 0, 0, 0, 0, 0,
        0, 0, 0, 0, 0, 0, 0, 0
    };
    public static final int TAS[] = {
        3, 1, 2, 4, 5, 2, 1, 3,
        0, 0, 0, 0, 0, 0, 0, 0,
        6, 6, 6, 6, 6, 6, 6, 6,
        6, 6, 6, 6, 6, 6, 6, 6,
        6, 6, 6, 6, 6, 6, 6, 6, 
        6, 6, 6, 6, 6, 6, 6, 6,
        0, 0, 0, 0, 0, 0, 0, 0,
        3, 1, 2, 4, 5, 2, 1, 3
    };
  	
	Satranc(){
		
	    sATRANCpaneli.setLayout( null);
	    sATRANCpaneli.setBounds(C.rSATRANCPANELI);
	    sATRANCpaneli.setBackground(C.fonRenkSatranc);
	    tahtayiKur();
	    tahtaCercevesiniKur();
	    tasKutusunuKur();
	    
	}
 
	void tahtaGeriPlaniBoya(int i, int j){
    	if ((i+j) % 2 == 0){
    		C.tAHTA[i][j].setBackground(C.kareKoyuRenk);
    	} else{
    		C.tAHTA[i][j].setBackground(C.kareAcikRenk);
    	}
    }

    protected void tahtayiKur(){
        for (int j = 0; j < 8; j++) 
        {
              for (int i = 0; i < 8; i++)
              {
              	int ks=j*8+i;
              	if (TAS[ks]<6){
              		C.tAHTA[i][j] = new SatrancKare((ImageIcon)C.tasResmi[RENK[ks]][TAS[ks]]);
                    C.tAHTA[i][j].setName("TAS");
              		C.tAHTA[i][j].setOpaque(true);
               		C.tAHTA[i][j].setBounds(C.kd/2+i*C.kd+C.frk, C.kd/2+(7-j)*C.kd+C.frk, C.ki, C.ki);
              		C.tAHTA[i][j].nokta.x=i;
              		C.tAHTA[i][j].nokta.y=j;
              		C.tAHTA[i][j].yerNo=10*j+i;
              		C.tAHTA[i][j].tasOYNADI=false;
              	}
              	else{
              		C.tAHTA[i][j] = new SatrancKare((ImageIcon)C.tasResmi[1][6] );
                    C.tAHTA[i][j].setName("BOS");
                    C.tAHTA[i][j].setOpaque(true);
              		C.tAHTA[i][j].setBounds(C.kd/2+i*C.kd+C.frk, C.kd/2+(7-j)*C.kd+C.frk, C.ki, C.ki);
              		C.tAHTA[i][j].nokta.x=i;
              		C.tAHTA[i][j].nokta.y=j;
              		C.tAHTA[i][j].yerNo=10*j+i;
             		C.tAHTA[i][j].tasOYNADI=false;
              	}
              	tahtaGeriPlaniBoya(i,j);
              	sATRANCpaneli.add(C.tAHTA[i][j]);
             }
         }
    }
   
    protected void tasKutusunuKur(){

        for (int j = 0; j < 4; j++)
        {
              for (int i = 0; i < 8; i++)
              {
              		C.kUTU[i][j] = new SatrancKare((ImageIcon)C.tasResmi[1][6] );
                    C.kUTU[i][j].setName("KUTU");
                    C.kUTU[i][j].setBackground(C.kareAcikRenk);
                    C.kUTU[i][j].setOpaque(true);
                    C.kUTU[i][j].setBounds(C.kd/2+i*C.kd, 10*C.kd+(3-j)*C.kd, C.ki, C.ki);
                    sATRANCpaneli.add(C.kUTU[i][j]);
              }
         }

     }
    
    static public void satrancTahtasiIlkDurumu(){
       for (int j = 0; j < 8; j++) 
        {
              for (int i = 0; i < 8; i++){
              	int ks=j*8+i;
              	if (TAS[ks]<6) {
              		C.tAHTA[i][j].setIcon(C.tasResmi[RENK[ks]][TAS[ks]]);
                    C.tAHTA[i][j].setName("TAS");
              		C.tAHTA[i][j].nokta.x=i;
              		C.tAHTA[i][j].nokta.y=j;
              		C.tAHTA[i][j].yerNo=10*j+i;
             		C.tAHTA[i][j].tasOYNADI=false;
             	}else{
              		C.tAHTA[i][j].setIcon(C.tasResmi[1][6]);                		
              		C.tAHTA[i][j].setName("BOS");
              		C.tAHTA[i][j].nokta.x=i;
              		C.tAHTA[i][j].nokta.y=j;
              		C.tAHTA[i][j].yerNo=10*j+i;
             		C.tAHTA[i][j].tasOYNADI=false;
              	}
              }
        }
       for (int j = 0; j < 4; j++) 
        {
              for (int i = 0; i < 8; i++){
          		   C.kUTU[i][j].setName("KUTU");
          		   C.kUTU[i][j].setIcon(C.tasResmi[1][6]);
                   C.kUTU[i][j].setBackground(C.kareAcikRenk);
              }
        }	
    }
 
    JPanel harfSirasiniKur(){
        JPanel rowPane = new JPanel();
        rowPane.setLayout(new GridLayout(1, 8));
        for(int i = 0; i < 8; i++){
        	JLabel bLab = new JLabel("" + (char) (((int) 'a') + i), SwingConstants.CENTER);
        	bLab.setPreferredSize(new Dimension(C.kd, C.kd/2));
        	bLab.setForeground(Color.WHITE);
        	bLab.setOpaque(true);
        	bLab.setBackground(Color.BLACK);
            rowPane.add(bLab);
        }
        return rowPane;
    }
 
    JPanel rakamSutununuKur(){
        JPanel colPane = new JPanel();
        colPane.setLayout(new GridLayout(8, 1));
        for(int i = 0; i < 8; i++){
          	JLabel bLab = new JLabel("" + (8-i), SwingConstants.CENTER);
       	bLab.setPreferredSize(new Dimension(C.kd/2, C.kd));
       	bLab.setForeground(Color.WHITE);
       	bLab.setOpaque(true);
       	bLab.setBackground(Color.BLACK);
           colPane.add(bLab);
        }
        return colPane;
   }
    
	protected void tahtaCercevesiniKur(){
	    pUstSira = harfSirasiniKur();
 	    pUstSira.setBounds(C.kd/2,0,8*C.kd,C.kd/2);    	                 
 	    sATRANCpaneli.add(pUstSira);

	    pAltSira = harfSirasiniKur();
	    pAltSira.setBounds(C.kd/2,8*C.kd+C.kd/2,8*C.kd,C.kd/2);    	                 
	    sATRANCpaneli.add(pAltSira);

	    pSolSutun = rakamSutununuKur();
	    pSolSutun.setBounds(0,C.kd/2,C.kd/2,8*C.kd);    	                 
	    sATRANCpaneli.add(pSolSutun);

	    pSagSutun = rakamSutununuKur();
	    pSagSutun.setBounds(8*C.kd+C.kd/2,C.kd/2,C.kd/2,8*C.kd);    	                 
	    sATRANCpaneli.add(pSagSutun);
	}
    
   
    
    static public SatrancKare[][] tahtayiGetir() {

        return C.tAHTA;

    }
     
     public SatrancKare[][] kutuyuGetir() {

         return C.kUTU;

     }
     public static void kutuyaKoy(SatrancKare kare) {
         
    out: for (int j = 0; j < 4; j++) 
         {
             for (int i = 0; i <8; i++){
            	 if (C.kUTU[i][j].getName()=="KUTU"){
System.out.println(C.kUTU[i][j].getName());
            		 C.kUTU[i][j].setName("DOLU");
             		 C.kUTU[i][j].setIcon(kare.getIcon());
             		 C.kUTU[i][j].yerNo=kare.yerNo;
             		 break out;
            	 }
             }
         }

     } 
     public static void main(String[] args) {
 		C c=new C();
    	Oyun oyn=new Oyun();
    	Satranc sat=new Satranc();
        JFrame frm=new JFrame();
        frm.setLayout(null);
        frm.setBounds(0, 0, 1300, 1000);
		frm.add(sat.sATRANCpaneli);
		frm.add(oyn.oYUNpaneli);
//		oyun.hamleHucresiniBoya(15,1, C.kareKoyuRenk);		
		oyn.hamleHucresiniBoya(0,0, C.kareKoyuRenk);		
		System.out.println("*"+C.hmlSat+"*"+C.hmlSut);
//		oyun.oyunHucresiniBoya(10,0, C.fonRenkOyun);		
		oyn.oyunHucresiniBoya(0,0, C.fonRenkOyun);		
		System.out.println("*"+C.oySat+"*"+C.oySut);
        frm.setVisible(true);
  	    frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     }

}
