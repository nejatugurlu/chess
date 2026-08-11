



import java.awt.Point;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.event.MouseInputAdapter;


@SuppressWarnings("serial")
public class SatrancKare  extends JButton  {

	int yerNo ;
	Point nokta=new Point();
	boolean tasOYNADI;

	SatrancKare(){
	}

		

	SatrancKare(ImageIcon ikon) {
    	super(ikon);
		FareNeYapar fny=new FareNeYapar();
    	addMouseListener(fny);
    	addMouseMotionListener(fny);
    	yerNo=0;
    	nokta.x=0;
    	nokta.y=0;
		tasOYNADI=false;
    }

	public SatrancKare(String string) {
		// TODO Auto-generated constructor stub
	}

    	public static class FareNeYapar extends MouseInputAdapter {

       		public C c=new C();

    		private  SatrancKare ilk=new SatrancKare();
    	    private  SatrancKare son=new SatrancKare();
    	    private  SatrancKare klk=new SatrancKare();
    	    Point basilanNokta=new Point();
        	Point birakilanNokta=new Point();
        	Point karedeBasiNokta=new Point();
           	
  	    
   		
    		public FareNeYapar () {
    			     		}


    	    private SatrancKare sonKare() {
    	    	int dx=0;
    	    	int dy=0;
    	    	if (birakilanNokta.x>basilanNokta.x)
    	    		dx=(int)((+karedeBasiNokta.x+birakilanNokta.x-basilanNokta.x)/C.kd);
    	    	else
    	    		dx=(int)((-karedeBasiNokta.x+birakilanNokta.x-basilanNokta.x)/C.kd);
    	    	if (birakilanNokta.y>basilanNokta.y)
    	    		dy=(int)((+karedeBasiNokta.y+birakilanNokta.y-basilanNokta.y)/C.kd);
    	    	else
    	    		dy=(int)((-karedeBasiNokta.y+birakilanNokta.y-basilanNokta.y)/C.kd);
    	    	son.nokta.x=ilk.nokta.x+dx;
    	    	son.nokta.y=ilk.nokta.y-dy;
    	    	return son; 	
    	    }

    	    @Override
    	    public void mousePressed(MouseEvent e)  {
    	    	ilk=(SatrancKare) e.getSource();
    	    	basilanNokta=e.getLocationOnScreen();
    	    	karedeBasiNokta=e.getPoint();
    	    }

    	    @Override	    
    	    public void mouseReleased(MouseEvent e) {
    	    	birakilanNokta=e.getLocationOnScreen();
    	    	son=sonKare();	    	
    	    	Oynat.oynaDogruHamle(ilk.nokta,  son.nokta);    	    	
    	    }	
 
    	    
    	    @Override
    	    public void mouseClicked(MouseEvent e){  
    	    	klk=(SatrancKare) e.getSource();
    	    	C.ustunIkon=klk.getIcon();
    	    	C.ustunYer=klk.yerNo;
    	    }
  	    
    }
    	
}