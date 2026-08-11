
import java.awt.Dimension;
import java.awt.Point;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;





public class KuralaUygunHamle {

	public static LinkedList<Integer> uygunHamleler = new LinkedList<Integer>();
    public static boolean listedeVar = false;
    public static int satirdan;
    public static int sutundan;
    public static int satira;
    public static int sutuna;
    public static int bulunulanSatir;
    public static int bulunulanSutun;
 
    KuralaUygunHamle(){
    }
    
    static boolean kareTAHTAICINDE(int satir, int sutun){
        if ((sutun > -1) && (sutun < 8) && (satir > -1) && (satir < 8))
        	return true;
        else
        	return false;
    }
    static boolean karedeTASVAR(int num){
        if ((num > 77) || (num < 0) || ((num > 17) && (num < 60)))
        	return false;
        else
        	return true;
    }
    
    static boolean sonrakiNumara(int ilk, int ek){
        int sonraNum = ilk + ek;
        int satir = sonraNum/10;
        int sutun = sonraNum%10;
        if (kareTAHTAICINDE(sutun,satir))
        	return true;
        else
            return false;
    }
    static boolean sonrakiNumaraYalnizTasAlinir(int ilk, int ek){
        int sonraNum = ilk + ek;
        int satir = sonraNum/10;
        int sutun = sonraNum%10;
        int num=0;

        try{
        	num= C.tAHTA[sutun][satir].yerNo;
        }
        catch (Exception e){return false;}

        if (!karedeTASVAR(num))
        	satir = 9;// taşı almak dışında hareket yok
        if (kareTAHTAICINDE(sutun,satir))
        	return true;
        else
            return false;
    }

    static boolean sonrakiNumaraIlerleyecekTasAlmayacak(int ilk, int ek){
        int sonraNum = ilk + ek;
        int satir = sonraNum/10;
        int sutun = sonraNum%10;
        int num=0;

        try{
        	num= C.tAHTA[sutun][satir].yerNo;
        }
        catch (Exception e){return false;}

        if (karedeTASVAR(num))
        	satir = 9;// piyon önünde taş var ise alamaz
        if (kareTAHTAICINDE(sutun,satir))
        	return true;
        else
            return false;
    }

    static void sonrakiNumaralar(int ilk, int ek){
		int sonraNum = ilk;
        int satir = sonraNum/10;
        int sutun = sonraNum%10;
        int num=0;
        while (true)
        {
           sonraNum += ek;
           satir = sonraNum/10;
           sutun = sonraNum%10;
           try
           {
              num = C.tAHTA[sutun][satir].yerNo;
           }
           catch (Exception e) {break;}
           if (kareTAHTAICINDE(sutun,satir))
              uygunHamleler.add(new Integer(sonraNum));
           else
              break;
           if (karedeTASVAR(num)) // ta� olan karede while sonlan�r 
              break;
        }
    }

    static void uygunHamleleriGoster(){   	
        	for (int i = 0; i < uygunHamleler.size(); i++)
            {
               Integer nodeVal = (Integer) uygunHamleler.get(i);
               System.out.println(i+"  "+nodeVal.intValue());
            }

    } 
     
    static void atOynat(int ilk){
    	if (sonrakiNumara(ilk,8))
    		uygunHamleler.add(new Integer(ilk+8));
    	if (sonrakiNumara(ilk,12))
    		uygunHamleler.add(new Integer(ilk+12));
    	if (sonrakiNumara(ilk,19))
    		uygunHamleler.add(new Integer(ilk+19));
    	if (sonrakiNumara(ilk,21))
    		uygunHamleler.add(new Integer(ilk+21));
    	if (sonrakiNumara(ilk,-8))
    		uygunHamleler.add(new Integer(ilk-8));
    	if (sonrakiNumara(ilk,-12))
    		uygunHamleler.add(new Integer(ilk-12));
    	if (sonrakiNumara(ilk,-19))
    		uygunHamleler.add(new Integer(ilk-19));
    	if (sonrakiNumara(ilk,-21))
    		uygunHamleler.add(new Integer(ilk-21));
//    	uygunHamleleriGoster();
   	
    }
    static void ikiYonluOynat(int ilk, int c1, int c2){
        
    	sonrakiNumaralar(ilk, +c1);
    	sonrakiNumaralar(ilk, -c1);
    	
    	sonrakiNumaralar(ilk, +c2);
    	sonrakiNumaralar(ilk, -c2);
    	
    }

    static void caprazOynat(int ilk){
    	ikiYonluOynat(ilk, 11, 9);
    }
        
    
    static void yatayOynat(int ilk){
    	ikiYonluOynat(ilk, 10, 1);
    }

   
    
    
    static int takim(int num){
    	Set<Integer> team = new HashSet<Integer>(Arrays.asList(0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17	)); 	
    	Set<Integer> other = new HashSet<Integer>(Arrays.asList(60,61,62,63,64,65,66,67,68,69,70,71,72,73,74,75,76,77 )); 	
        if (team.contains(num)) return 0;
        if (other.contains(num)) return 1;
		return 2;
    }
    
    
static boolean hamleUygundur(Point ilk, Point son) {
        C.tAHTA =Satranc.tahtayiGetir();
    	
       int ilkNo = C.tAHTA[ilk.x][ilk.y].yerNo;
       int sonNo = C.tAHTA[son.x][son.y].yerNo;
       // kendi takımından taşı alamaz
       if ((takim(ilkNo)==C.BEYAZ && takim(sonNo)==C.BEYAZ) || 
    		   (takim(ilkNo)==C.SIYAH && takim(sonNo)==C.SIYAH)) return false; 
       
       
       // �ift say�da hamleler kabul ediliyor
       if (C.BOO || C.SOO ||  C.BOOO || C.SOOO || C.BUP  || C.SUP || C.BENP || C.SENP) return true;

       uygunHamleler.clear();  //listedeki hamleleri sil
       sutundan= ilk.x;
       satirdan =ilk.y;
       sutuna= son.x;
       satira= son.y;
       int yeri = satirdan * 10 + sutundan;
       int hedef = satira * 10 + sutuna;

       int kareYerNo = C.tAHTA[sutundan][satirdan].yerNo;

       switch (kareYerNo)
       {
           //vezir
           case 3:
           case 73: yatayOynat(yeri);
           			caprazOynat(yeri);
                    break;
           //kale
           case 0:
           case 7:
           case 70:    
           case 77: yatayOynat(yeri);
           			uygunHamleleriGoster();
           			break;
           
           //fil
           case 2:
           case 5:
           case 72:
           case 75: caprazOynat(yeri);
                    break;
           //at
           case 1:
           case 6:
           case 71:
           case 76: atOynat(yeri);
                    break;
           //�ah
           case 4:
           case 74:
           			if (sonrakiNumara(yeri,1))
           				uygunHamleler.add(new Integer(yeri+1));
           			if (sonrakiNumara(yeri,9))
           				uygunHamleler.add(new Integer(yeri+9));
           			if (sonrakiNumara(yeri,10))
           				uygunHamleler.add(new Integer(yeri+10));
           			if (sonrakiNumara(yeri,11))
           				uygunHamleler.add(new Integer(yeri+11));
           			if (sonrakiNumara(yeri,-1))
           				uygunHamleler.add(new Integer(yeri-1));
           			if (sonrakiNumara(yeri,-9))
           				uygunHamleler.add(new Integer(yeri-9));
           			if (sonrakiNumara(yeri,-10))
           				uygunHamleler.add(new Integer(yeri-10));
           			if (sonrakiNumara(yeri,-11))
           				uygunHamleler.add(new Integer(yeri-11));
     
                    //rok
                    if ((C.tAHTA[sutundan][satirdan].tasOYNADI == false )&& (C.tAHTA[7][7].tasOYNADI == false))
                    {
                       if ((kareYerNo == 74) && (C.tAHTA[7][7].yerNo == 77)  && (C.tAHTA[5][7].yerNo > 17) && (C.tAHTA[6][7].yerNo > 17) && (C.tAHTA[5][7].yerNo < 60) && (C.tAHTA[6][7].yerNo < 60))
                       {
                          if (sutuna == 6)
                          {
                        	 uygunHamleler.add(new Integer(76));
                             C.SOO = true;
                          }
                       }
                    }  
                    if ((C.tAHTA[sutundan][satirdan].tasOYNADI == false)&& (C.tAHTA[0][7].tasOYNADI == false))
                    {
                       
                       if ((kareYerNo == 74) && (C.tAHTA[0][7].yerNo == 70)  && (C.tAHTA[3][7].yerNo > 17) && (C.tAHTA[2][7].yerNo > 17) && (C.tAHTA[3][7].yerNo < 60) && (C.tAHTA[2][7].yerNo < 60))
                       {
                          if (sutuna == 2)
                          {
                        	  uygunHamleler.add(new Integer(72));
                             C.SOOO = true;
                          }
                       }
                    }
                    if ((C.tAHTA[sutundan][satirdan].tasOYNADI == false)&& (C.tAHTA[7][0].tasOYNADI == false))
                    {
                       if ((kareYerNo == 4) && (C.tAHTA[7][0].yerNo == 7) &&  (C.tAHTA[5][0].yerNo > 17) && (C.tAHTA[6][0].yerNo > 17) &&  (C.tAHTA[5][0].yerNo < 60) && (C.tAHTA[6][0].yerNo < 60))
                       {
                          if (sutuna == 6)
                          {
                        	  uygunHamleler.add(new Integer(6));
                             C.BOO = true;
                          }
                       }
                    }
                    if ((C.tAHTA[sutundan][satirdan].tasOYNADI == false)&& (C.tAHTA[0][0].tasOYNADI == false))
                    {
                    
                       if ((kareYerNo == 4) && (C.tAHTA[0][0].yerNo == 0)  && (C.tAHTA[3][0].yerNo >17) && (C.tAHTA[2][0].yerNo > 17) && (C.tAHTA[3][0].yerNo <60) && (C.tAHTA[2][0].yerNo < 60))
                       {
                          if (sutuna == 2)
                          {
                        	  uygunHamleler.add(new Integer(2));
                             C.BOOO = true;
                          }
                       }
                   }
                    break;
                   
           //beyaz renk piyonlar
           case 10:
           case 11:
           case 12:
           case 13:
           case 14:
           case 15:
           case 16:
           case 17:
               //enpassant-geçerken al
        	   		if ((satirdan==4)&& (sutuna == (sutundan-1))||(satirdan==4)&& (sutuna == (sutundan+1)))
               		{
               			if (satira == 5)
               			{
							Point pt=new Point(sutuna,satirdan);
               				Point pf=new Point(sutuna,satirdan+2);
               				if  (( (C.onceIlk.x==pf.x) &&  (C.onceIlk.y==pf.y) && (C.onceSon.x==pt.x) && (C.onceSon.y==pt.y))) {
               				
               				uygunHamleler.add(new Integer(hedef));
               				C.BENP = true;
               				}
               				break;
               			}
               		}  
                //üstün piyon
        	   		if ((satirdan==6)&&(satira == 7)){
        	   			C.BUP = true;
        	   		    break;
        	   		}
        	   		
               		if (sonrakiNumaraIlerleyecekTasAlmayacak(yeri,10))
           				uygunHamleler.add(new Integer(yeri+10));

               		if (C.tAHTA[sutundan][satirdan].tasOYNADI==false)                    {
               			if (sonrakiNumaraIlerleyecekTasAlmayacak(yeri,20))
               				uygunHamleler.add(new Integer(yeri+20));
                    }

               		if (sonrakiNumaraYalnizTasAlinir(yeri,9))
           				uygunHamleler.add(new Integer(yeri+9));

               		if (sonrakiNumaraYalnizTasAlinir(yeri,11))
           				uygunHamleler.add(new Integer(yeri+11));
               		uygunHamleleriGoster();
               		break;
                    
           //siyah renk piyonlar
           case 60:
           case 61:
           case 62:
           case 63:
           case 64:
           case 65:
           case 66:
           case 67:
               //enpassant-geçerken al
               		if ((satirdan==3)&& (sutuna == (sutundan-1))||(satirdan==3)&& (sutuna == (sutundan+1)))
               		{
               			if (satira == 2)
               			{
							Point pt=new Point(sutuna,satirdan);
               				Point pf=new Point(sutuna,satirdan-2);
               				if  (( (C.onceIlk.x==pf.x) &&  (C.onceIlk.y==pf.y) && (C.onceSon.x==pt.x) && (C.onceSon.y==pt.y))) {
               				
               				uygunHamleler.add(new Integer(hedef));
               				C.SENP = true;
               				}
               				break;
               			}
               		}  
               //promotion-üstün piyon
        	   		if ((satirdan==1)&&(satira == 0)){
        	   			C.SUP = true;
        	   		    break;
        	   		}
     				if (sonrakiNumaraIlerleyecekTasAlmayacak(yeri,-10))
      					uygunHamleler.add(new Integer(yeri-10));
      				if (C.tAHTA[sutundan][satirdan].tasOYNADI==false)
      					if (sonrakiNumaraIlerleyecekTasAlmayacak(yeri,-20))
      						uygunHamleler.add(new Integer(yeri-20));
      				if (sonrakiNumaraYalnizTasAlinir(yeri,-9))
      					uygunHamleler.add(new Integer(yeri-9));
      				if (sonrakiNumaraYalnizTasAlinir(yeri,-11))
      					uygunHamleler.add(new Integer(yeri-11));
      				uygunHamleleriGoster();
      				break;
           	default: break;
       }
       //hedef kare listede ise returnVal de�eri true olacak
       listedeVar = false;
       for (int i = 0; i < uygunHamleler.size(); i++)
       {
          Integer nodeVal = (Integer) uygunHamleler.get(i);
// System.out.println(i+"  "+nodeVal.intValue());
          if (nodeVal.intValue() == hedef)
          {
             listedeVar = true;                
             break;
          }
       }

       System.out.println(listedeVar);
      
       return listedeVar;
    }
    
     
    
    public static void main(String[] args) {
        //... Set Look and Feel.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception unused) {
            // Nothing can be done, so just ignore it.
        }
        
        //... Start up GUI.
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Satranc sat = new Satranc();
                JFrame frm = new JFrame("Test");
                JPanel content=new JPanel();
                content.setLayout(null);
                content.add(sat.sATRANCpaneli);
                frm.setBounds(0, 0, 900, 900);
                frm.setMinimumSize(new Dimension(600, 600));
 				frm.setContentPane(content);
                frm.setVisible(true);
            }
        });
    }
    
}
 