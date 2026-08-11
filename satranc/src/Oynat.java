
import java.awt.Point;
import java.awt.Rectangle;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Oynat {

   static void yerDegistir(Point ilk, Point son){
    	SatrancKare z=new SatrancKare();
    	Point p=new Point();
    	z=C.tAHTA[son.x][son.y];
    	C.tAHTA[son.x][son.y]=C.tAHTA[ilk.x][ilk.y];
    	C.tAHTA[ilk.x][ilk.y]=z;
    	p=C.tAHTA[son.x][son.y].nokta;
    	C.tAHTA[son.x][son.y].nokta=C.tAHTA[ilk.x][ilk.y].nokta;
    	C.tAHTA[ilk.x][ilk.y].nokta=p;
    }
	    
	static void oynat(Point ilk, Point son){
		if ((C.BENP)||(C.SENP))return; 
        Icon bosKare= new ImageIcon();
        bosKare=(ImageIcon) C.tasResmi[1][6];
        java.awt.Color ilkGeriplanRengi=C.tAHTA[ilk.x][ilk.y].getBackground();
        java.awt.Color sonGeriplanRengi=C.tAHTA[son.x][son.y].getBackground();
		Rectangle boundsFrom=C.tAHTA[ilk.x][ilk.y].getBounds();
		Rectangle boundsTo=C.tAHTA[son.x][son.y].getBounds();
		yerDegistir(ilk,son);
		C.tAHTA[son.x][son.y].setBounds(boundsTo);
		C.tAHTA[ilk.x][ilk.y].setBounds(boundsFrom);
		if (C.tAHTA[ilk.x][ilk.y].getName() == "BOS"){
        }
        else{
        	Satranc.kutuyaKoy(C.tAHTA[ilk.x][ilk.y]);
        	C.tAHTA[ilk.x][ilk.y].setIcon(bosKare);
        	C.tAHTA[ilk.x][ilk.y].setName("BOS");
        	C.tAHTA[ilk.x][ilk.y].yerNo=20;
        }
		C.tAHTA[son.x][son.y].setBackground(sonGeriplanRengi);
		C.tAHTA[ilk.x][ilk.y].setBackground(ilkGeriplanRengi);
		C.tAHTA[son.x][son.y].tasOYNADI=true;
    	C.onceIlk=ilk;
    	C.onceSon=son;
	}
	
   static Point satStr2Point(String str){
   		Point po=new Point();
   		po.x = (int)str.charAt(0)-97;
   		po.y = (int)str.charAt(1)-49;
   		return po;
   }

   static void oynatDogruHamle(String fr, String t){
    	Point from=new Point();
    	Point to=new Point();
    	from= satStr2Point(fr);   	
    	to= satStr2Point(t);   	
        if (KuralaUygunHamle.hamleUygundur(from,to)){
        			oynat(from,to);     
        }
    }

public static void oynatStr(String fr, String t){
		Point from=new Point();
		Point to=new Point();
    	from= satStr2Point(fr);   	
    	to= satStr2Point(t);   	
		oynat(from,to);     
    }
public static void ustunPiyonTest(Point from){
    	Icon beyazi= new ImageIcon();
        Icon siyahi= new ImageIcon();
        int sutun = C.ustunYer%10;
        if (from.y==6)
			if (KuralaUygunHamle.takim(C.ustunYer)==C.SIYAH){
	    		C.ustunYer=C.ustunYer-70;
	    		beyazi=(ImageIcon) C.tasResmi[1][Satranc.TAS[sutun]];
	            C.ustunIkon=beyazi;
			}
		if (from.y==1)
			if (KuralaUygunHamle.takim(C.ustunYer)==C.BEYAZ){
	    		C.ustunYer=C.ustunYer+70;
	            siyahi=(ImageIcon) C.tasResmi[0][Satranc.TAS[sutun]];
	            C.ustunIkon=siyahi;
			}
	
}

static void oynaDogruHamle(Point from, Point to){
      if (KuralaUygunHamle.hamleUygundur(from,to))
					oynat(from,to);     
   	  if (C.SOO)
    	{
   					oynatStr("h8","f8");
   					C.SOO = false;  
        }              
   	  if (C.SOOO)
        {
                	oynatStr("a8","d8");
                	C.SOOO = false;  
        }
   	  if (C.BOO)
        {
                	oynatStr("h1","f1");
                	C.BOO = false; 
        }
   	  if (C.BOOO)
        {
                	oynatStr("a1","d1");
                	C.BOOO = false; 
        }
      if (C.BENP)
      {			Point p=new Point();
    			C.BENP = false; 
     			p.x=to.x;
      			p.y= to.y-1;
              	oynat(p,to);
             	oynat(from,to);
              	return;
      }
      if (C.SENP)
      {			Point p=new Point();
    			C.SENP = false; 
     			p.x=to.x;
      			p.y= to.y+1;
              	oynat(p,to);
             	oynat(from,to);
              	return;
      }
      if (C.BUP)
      {			
				ustunPiyonTest(from);
    			C.BUP = false;
    			C.tAHTA[from.x][from.y].setIcon(C.ustunIkon);
  	    		C.tAHTA[from.x][from.y].yerNo=C.ustunYer;
             	oynat(from,to);
             	return;
      } 
      if (C.SUP)
      {			
				ustunPiyonTest(from);
    			C.SUP = false; 
    	    	C.tAHTA[from.x][from.y].setIcon(C.ustunIkon);
      	    	C.tAHTA[from.x][from.y].yerNo=C.ustunYer;
             	oynat(from,to);
             	return;
      } 
 }//oynaDogruHamle
    
}