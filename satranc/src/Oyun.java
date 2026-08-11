import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.BorderLayout;
@SuppressWarnings("serial")
public class Oyun {

	PGNGame oyn= new PGNGame(); 
	PGNMove hm=new PGNMove();; 

    public Integer iSonOyun=300;
    public Integer iSonHamle=100;
	
	Iterator<PGNMove> iHamle=null;  
	Iterator<PGNGame> iOyun = null;
	String[] kolOy1 = new String[iSonOyun];
	String[] kolHm1 = new String[iSonHamle];
	String[] kolHm2 = new String[iSonHamle];
	String[] kolHm3 = new String[iSonHamle];

    String[] oyunKolonIsimleri = {"Oyunlar" };
	Object[][] dataOyun = new Object[iSonOyun][1];
	JTable tableOyun = new JTable(dataOyun, oyunKolonIsimleri);

	String[] hamleKolonIsimleri = {"Num.","Beyaz","Siyah"};
	Object[][] dataHamle = new Object[iSonHamle][3];
	JTable tableHamle = new JTable(dataHamle, hamleKolonIsimleri);
	
    public JScrollPane oYUNPANOSU = new JScrollPane(tableOyun);
    public JScrollPane hAMLEPANOSU = new JScrollPane(tableHamle);
 
    public JPanel oYUNpaneli = new JPanel();
    
    public JButton pGNYukleTusu=new JButton("PGN YÜKLE");
    public JButton pGNSaklaTusu=new JButton("PGN SAKLA");
    public File dosya ;
    public JLabel bASLIKEtiketi;

    
    Oyun(){
    	
    	oYUNpaneli.setLayout( null);
    	
        oYUNpaneli.setBounds(C.rOYUNPANELI);
	    oYUNpaneli.setBackground(C.fonRenkOyun);	    
   	
        oyunPanosunuKur(); 
        hamlePanosunuKur(); 
        pgnYukleTusunuKur();
        pgnSaklaTusunuKur();
        baslikKur(new File(""));
        tusKur();

    }
    void oyunPanosunuSil(){
    	for (int i = 0; i < iSonOyun; i++)  {
        	dataOyun[i][0]=" ";
        	kolOy1[i]=" ";
        }
   	
    }

    void hamlePanosunuSil(){
        for (int i = 0; i < iSonHamle; i++)  {
        	dataHamle[i][0]=" ";
        	kolHm1[i]=" ";
        	kolHm2[i]=" ";
        	kolHm3[i]=" ";
        }
    }
    
    
    void oyunPanosunuKur(){
    	oyunPanosunuSil();
    	oYUNPANOSU.setBounds(C.rOYUNPANOSU );
        oYUNPANOSU.setBackground(C.kareAcikRenk);
		oyunTablosunuKur();
	   	oYUNpaneli.add(oYUNPANOSU);
    }
     
     void hamlePanosunuKur(){
    	 hamlePanosunuSil();    	 
         hAMLEPANOSU.setBounds(C.rHAMLEPANOSU );
         hAMLEPANOSU.setBackground(C.kareKoyuRenk);
 		 hamleTablosunuKur();
 		 oYUNpaneli.add(hAMLEPANOSU);
     }
     
     
	 boolean ACIKRENKOYNUYOR=false;
  
     public void ileriGit(){
         System.out.println("ileri2");       	
    	    ACIKRENKOYNUYOR=!ACIKRENKOYNUYOR;
    	    hm = iHamle.next();
    	System.out.print("[" + hm.getFromSquare() + "]->[" + hm.getToSquare() + "] ");
    		 if (hm.isCastle()){
    			if ((ACIKRENKOYNUYOR) && (hm.isKingSideCastle())){
    				Oynat.oynatStr("e1","g1");
    				Oynat.oynatStr("h1","f1");
    			}
    			if ((!ACIKRENKOYNUYOR) && (hm.isKingSideCastle())){
    				Oynat.oynatStr("e8","g8");
    				Oynat.oynatStr("h8","f8");
    			}
    			if ((ACIKRENKOYNUYOR) && (hm.isQueenSideCastle())){
    				Oynat.oynatStr("e1","c1");
    				Oynat.oynatStr("a1","d1");
    			}
    			if ((!ACIKRENKOYNUYOR) && (hm.isQueenSideCastle())){
    				Oynat.oynatStr("e8","c8");
    				Oynat.oynatStr("a8","d8");
    			}
    		 }else
    			 Oynat.oynatStr(hm.getFromSquare(), hm.getToSquare());

    	     C.hamleNo=C.hamleNo+1;
    	     if (C.hamleNo%2==0){
    	    	 C.hmlSut=2;
    	    	 C.hmlSat=C.hamleNo/2;
    	     }else{
    	    	 C.hmlSut=1;
    	    	 C.hmlSat=1+C.hamleNo/2;
    	     }
    		hamleHucresiniBoya(C.hmlSat,C.hmlSut, C.fonRenkOyun);		
    	     
    }
     public void geriGit(){
    	 
	     C.hamleNo=C.hamleNo-1;
	     secilenHamleyiGoster(C.hamleNo);
	     if (C.hamleNo%2==0){
	    	 C.hmlSut=2;
	    	 C.hmlSat=C.hamleNo/2;
	     }else{
	    	 C.hmlSut=1;
	    	 C.hmlSat=1+C.hamleNo/2;
	     }
		hamleHucresiniBoya(C.hmlSat,C.hmlSut, C.fonRenkOyun);		

     }

     private class TablePaintHamleRenderer extends DefaultTableCellRenderer {

    	        @Override
    	        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
    	            setBackground(null);
    	            Component tableCellRendererComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
    	            if (row == C.hmlSat && column==C.hmlSut ) {
    	                             setBackground(C.fonRenkOyun);
    	            }
    	            return tableCellRendererComponent;
    	        }
    }
     private class TablePaintOyunRenderer extends DefaultTableCellRenderer {

	        @Override
	        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
	            setBackground(null);
	            Component tableCellRendererComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
	            if (row == C.oySat && column==C.oySut ) {
	                             setBackground(C.fonRenkOyun);
	            }
	            return tableCellRendererComponent;
	        }
}
     void hamleHucresiniBoya(int r, int c, java.awt.Color renk){
         TablePaintHamleRenderer rendererHamle = new TablePaintHamleRenderer();
         tableHamle.setDefaultRenderer(Object.class, rendererHamle);
         tableHamle.repaint();
         C.hmlSat=r;
         C.hmlSut=c;
         C.fonRenkOyun=renk;
     }
     void oyunHucresiniBoya(int r, int c, java.awt.Color renk){
         TablePaintOyunRenderer rendererOyun = new TablePaintOyunRenderer();
         tableOyun.setDefaultRenderer(Object.class, rendererOyun);
         tableOyun.repaint();
         C.oySat=r;
         C.oySut=c;
         C.fonRenkOyun=renk;
     	
     }
    
    public void ilkHamleyeGit(){
         C.hamleNo=0;
         C.hmlSat=0;
         C.hmlSut=0;
         hamlePanosunuYarat();
		 hamleHucresiniBoya(0,0, C.fonRenkOyun);		
         
     }
    public void sonHamleyeGit(){
    	hm=oyn.moves.getLast();
      	 int i =(int)(oyn.moves.size()/2);
 System.out.println(i);     	 
     	secilenHamleyiGoster(i*2);
         C.hmlSat=i;
         C.hmlSut=2;
		 hamleHucresiniBoya(i,2, C.fonRenkOyun);		
    }

    public void ilkOyunaGit(){
         C.hmlSat=0;
         C.hmlSut=0;
         System.out.println(dosya.getName());
         oyunDosyasiniAc(dosya);
      	 for (int i = 0; i < 1; i++){
      		 if (iOyun.hasNext()) 
      			 oyn = iOyun.next();
      	 }
 		 oyunHucresiniBoya(0,0, Color.magenta);		
 
    
    }
    

    private void oyunSec() {
   	 String str=" ";
   	 int idx=0;
     int selRows = tableOyun.getSelectedRow();
     int selCols = tableOyun.getSelectedColumn();
     tableOyun.clearSelection();
     oyunHucresiniBoya(selRows, selCols, Color.magenta);		
     javax.swing.table.TableModel model = tableOyun.getModel();
     str=model.getValueAt(selRows, selCols)+" ";
     idx = Integer.parseInt(str.substring(0,3))-100;
    	 
   	 oyunDosyasiniAc(dosya);
      	 for (int i = 0; i < idx+1; i++){
      		 if (iOyun.hasNext()) 
      			 oyn = iOyun.next();
      	 }
 
      	 ilkHamleyeGit();
    }
 
    void oyunTablosunuKur(){ 
   	 tableOyun.setPreferredScrollableViewportSize(new Dimension(C.rOYUNPANOSU.width,C.rOYUNPANOSU.height));
   	 tableOyun.setFillsViewportHeight(true);

   	 tableOyun.addMouseListener(new MouseAdapter() {
   		 public void mouseClicked(MouseEvent e) {
   			 oyunSec();
   		 }
   	 });
    }

    void oyunPanosunuYarat(){
    	oyunPanosunuSil();
    	int i=-1;
		String key = null ;
//		kolOy1[0]="100 ";
son:
		while (iOyun.hasNext()) {
			i++;
			kolOy1[i]=i+100+" ";
			oyn = iOyun.next();
			Iterator<String> tagsIterator = oyn.getTagKeysIterator();
			while (tagsIterator.hasNext()) {
				key = tagsIterator.next();
//System.out.println(iSonOyun+"*** "+key);
				if ( ((key.length()==5 ) || (key.length()==6 )) && ((key.startsWith("W")) || (key.startsWith("B")) || (key.startsWith("Res"))) )
				    kolOy1[i]=kolOy1[i]+key + " {" + oyn.getTag(key)+ "} ";
//System.out.println(kolOy1[i]);
				if (i>iSonOyun) break son;
     	
			}
		}
	   int numRows = tableOyun.getRowCount();
       int numCols = tableOyun.getColumnCount();
       javax.swing.table.TableModel model = tableOyun.getModel();
       
       for (int y=0; y < numRows; y++) {
           for (int x=0; x < numCols; x++) {
               model.setValueAt(kolOy1[y], y, 0);
//System.out.println(" *** " +y+" "+kolOy1[y]);
           }
       }
       ilkOyunaGit();
	   oYUNpaneli.add(oYUNPANOSU);
	
    }
    
    private void hamleSec() {
		Satranc.satrancTahtasiIlkDurumu();
        int selRows = tableHamle.getSelectedRow();
      	iHamle=oyn.getMovesIterator();
      	secilenHamleyiGoster(2*selRows);
	 
    }

    void hamleTablosunuKur(){ 
   	 tableHamle.setPreferredScrollableViewportSize(new Dimension(C.rHAMLEPANOSU.width,C.rHAMLEPANOSU.height));
   	 tableHamle.setFillsViewportHeight(true);
   	 tableHamle.setBackground(C.kareAcikRenk);
   	 tableHamle.setSelectionBackground(Color.MAGENTA); 
	 tableHamle.addMouseListener(new MouseAdapter() {
   		 public void mouseClicked(MouseEvent e) {
      		  	hamleSec();
      	  	}
      	 });
    }
    void printFullMove(){
  System.out.println(" fullmove      "); 
   	 int i=0;
   	 iHamle=oyn.getMovesIterator();
			while (iHamle.hasNext()) {
					i++;
					hm = iHamle.next();
				if	(i % 2 == 1)
	System.out.print((int)(i/2)+1+"***" + hm.getFullMove() + " ");
				else
	System.out.println(hm.getFullMove() + "");
				
			}
   	 
    }
    static int c=0;
    void printTahtaIleri(){
  System.out.println(" tahtamove      "); 
   	
   	 
			if(iHamle.hasNext()) {
					c++;
					hm = iHamle.next();
					Oynat.oynatStr(hm.getFromSquare(), hm.getToSquare());
	System.out.println(c+". "+hm.getFromSquare()+" -> "+ hm.getToSquare());
				
			}
   	 
    }
    
   
   
    void printFullMoveReverse(){
   System.out.println("       ");   	 
   	 int i=0;
     iHamle=oyn.moves.descendingIterator();
  	 
			while (iHamle.hasNext()) {
					i++;
					hm = iHamle.next();
				if	(i % 2 == 1)
	System.out.print((int)(i/2)+1+"***" + hm.getFullMove() + " ");
				else
	System.out.println(hm.getFullMove() + "");
				
			}
   	 
    }
    void setRow(int selRows){
      selRows=selRows+1;
      System.out.println(selRows);
      javax.swing.table.TableModel model = tableHamle.getModel();
      model.setValueAt(kolHm1[selRows]+"neco", selRows, 0);
      
    	
  }

    void hamlePanosunuYarat(){
     hamlePanosunuSil();
     Satranc.satrancTahtasiIlkDurumu();
     iHamle=oyn.getMovesIterator();
   	 int i = 0;
	 				
				while (iHamle.hasNext()) {
					i++;
					hm = iHamle.next();
					
					if (i % 2 == 1 ) {
 							kolHm1[(int)(i/2)+1]=(int)(i/2)+1+ " .";	 
 							kolHm2[(int)(i/2)+1]=hm.getFullMove() + " ";	 
					}
					else
							kolHm3[(int)(i/2)]=hm.getFullMove() + " ";	 
				}			
       int numRows = tableHamle.getRowCount();
       int numCols = tableHamle.getColumnCount();
       javax.swing.table.TableModel model = tableHamle.getModel();

       for (int y=0; y < numRows; y++) {
           for (int x=0; x < numCols; x++) {
               model.setValueAt(kolHm1[y], y, 0);
               model.setValueAt(kolHm2[y], y, 1);
               model.setValueAt(kolHm3[y], y, 2);
//System.out.println(" *** " +sx[y]);
           }
       }
       iHamle=oyn.getMovesIterator();
       oYUNpaneli.add(hAMLEPANOSU);
	
    }  
   
    void secilenHamleyiGoster(int selection){
    	ilkHamleyeGit();
    	for (int i=0; i<selection; i++ ) {
   		 	ileriGit();
   	 }
    }
    private void pgnSaklaTusunuKur() {    
    pGNSaklaTusu.setContentAreaFilled(true);
    pGNSaklaTusu.setBackground(C.kareKoyuRenk);       
    pGNSaklaTusu.setMargin(new Insets(2, 2, 2, 2));
    pGNSaklaTusu.setBounds(C.rPGNSAKLA);
    iHamle=oyn.getMovesIterator();
    pGNSaklaTusu.addActionListener(new ActionListener() {
    	
    		public void actionPerformed(ActionEvent e) {
       		 	printTahtaIleri();
    				
            }
        });
    	oYUNpaneli.add(pGNSaklaTusu);	
    }
    
    private void pgnYukleTusunuKur() {    
    final String choosertitle="";
    pGNYukleTusu.setContentAreaFilled(true);
    pGNYukleTusu.setBackground(C.kareKoyuRenk);       
    pGNYukleTusu.setMargin(new Insets(2, 2, 2, 2));
    pGNYukleTusu.setBounds(C.rPGNYUKLE);
    pGNYukleTusu.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
     		    JFileChooser chooser= new JFileChooser();
    		    chooser.setCurrentDirectory(new java.io.File("."));
    		    chooser.setDialogTitle(choosertitle);
    		    chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
    		    //
    		    // disable the "All files" option.
    		    //
    		    chooser.setAcceptAllFileFilterUsed(false);
    		    //   
    		    if (chooser.showOpenDialog(chooser) == JFileChooser.APPROVE_OPTION) {
    		      System.out.println("getCurrentDirectory(): "
    		         +  chooser.getCurrentDirectory());
    		      System.out.println("getSelectedFile() : "
    		         +  chooser.getSelectedFile());
    		      dosya= chooser.getSelectedFile();
    		      oyunAc(dosya);
    		  	  bASLIKEtiketi.setText(" "+dosya);
   		      }
    		    else {
    		      System.out.println("No Selection ");
    		      }
    		    
            }
        });
    	oYUNpaneli.add(pGNYukleTusu);	
    }
    public boolean oyunDosyasiniAc(File fl){
		dosya=  fl;//("d:/London1851.pgn");
		
		if (!dosya.exists()) {
			System.out.println("Dosya bulunmuyor!");
			return false;
		}
		
		PGNSource source = null;
		try {
			source = new PGNSource(dosya);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			iOyun = source.listGames().iterator();
		} catch (NullPointerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (PGNParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (MalformedMoveException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
    }

    private void oyunAc(File fl) {    
    
    if   ( oyunDosyasiniAc(fl)){
        oYUNpaneli.remove(bASLIKEtiketi);	
    	baslikKur(fl);
    }
	oyunPanosunuYarat();
	hamlePanosunuYarat();
//	tahta.satrancTahtasiIlkDurumu();
//	tahta.tAHTApaneli.repaint();
    }
    
    private void baslikKur(File fl) {    
    
    bASLIKEtiketi=new JLabel("Başlık");
	bASLIKEtiketi.setBounds(C.rBASLIKETIKETI);
	bASLIKEtiketi.setBackground(C.kareAcikRenk);
    oYUNpaneli.add(bASLIKEtiketi);	
	
    }
    
    
    public JPanel tUSpaneli; 
    public JButton iLERItusu; 
    public JButton gERItusu;
    public JButton bASAGITtusu;
    public JButton sONAGITtusu;
    
    public static  JTextArea aCIKLAMAtexti = new JTextArea(C.cont);
   
	public void tusKur(){
		tUSpaneli=new JPanel();
//		setBounds(C.rSATRANCCERCEVESI);
	    tUSpaneli.setLayout(null);
//	    tUSpaneli.setAlignmentX(CENTER_ALIGNMENT);
	    tUSpaneli.setBounds(C.rTUSPANELI);
	    tUSpaneli.setBackground(C.fonRenkOyun);
	    aCIKLAMAtexti.setBounds(C.rTEXT);
	    aCIKLAMAtexti.setBackground(C.kareAcikRenk);
	    tusPaneliKur(); 
	    oYUNpaneli.add(tUSpaneli);
	    oYUNpaneli.add(aCIKLAMAtexti);
	    
	}
   
    private void tusPaneliKur() {    
    	C c=new C();
        iLERItusu = new JButton(c.ikILERI);
        iLERItusu.setBounds(C.rILERITUSU);
        iLERItusu.setContentAreaFilled(true);
        iLERItusu.setBackground(C.kareKoyuRenk);       
        iLERItusu.setMargin(new Insets(10, 10, 10, 10));
        iHamle=oyn.moves.iterator();
        iLERItusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ileriGit();
            }
        });
           	 
        tUSpaneli.add(iLERItusu);

        gERItusu = new JButton(c.ikGERI);
        gERItusu.setBounds(C.rGERITUSU);
        gERItusu.setContentAreaFilled(true);
        gERItusu.setBackground(C.kareKoyuRenk);       
        gERItusu.setMargin(new Insets(10, 10, 10, 10));
        iHamle=oyn.moves.descendingIterator();
        gERItusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	geriGit();
            }
        });
           	 
        tUSpaneli.add(gERItusu);

        bASAGITtusu = new JButton(c.ikBASAGIT);
        bASAGITtusu.setBounds(C.rBASAGITTUSU);
        bASAGITtusu.setContentAreaFilled(true);
        bASAGITtusu.setBackground(C.kareKoyuRenk);       
        bASAGITtusu.setMargin(new Insets(10, 10, 10, 10));
        bASAGITtusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ilkHamleyeGit();
            }
        });
           	 
        tUSpaneli.add(bASAGITtusu);

        sONAGITtusu = new JButton(c.ikSONAGIT);
        sONAGITtusu.setBounds(C.rSONAGITTUSU);
        sONAGITtusu.setContentAreaFilled(true);
        sONAGITtusu.setBackground(C.kareKoyuRenk);       
        sONAGITtusu.setMargin(new Insets(10, 10, 10, 10));
        sONAGITtusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	sonHamleyeGit();
            }
        });
           	 
        tUSpaneli.add(sONAGITtusu);
//        tUSpaneli.add(pGNYukleTusu);
    }
   
    
    
    
    
    @SuppressWarnings("unused")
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
    
 