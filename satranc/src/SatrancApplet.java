package Satranc;
import java.awt.BorderLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JApplet;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;


@SuppressWarnings("serial")
public class SatrancApplet extends JApplet {
  
    public JPanel tUSpaneli = new JPanel();
    private JButton iLERItusu = new JButton();
    private JButton gERItusu = new JButton();
    private JButton bASAGITtusu = new JButton();
    private JButton sONAGITtusu = new JButton();
    private String cont="1.Satranç taþýný fare sol tuþu ile týklayýp gideceði kareye kadar sürükleyip sol tuþu býrakýn.\n"+
    		"2.Rok  yaparken þahý rok yapýldýktan sonra gideceði kareye kadar sürükleyip býrakýn.\n"+
    		"3.En Passant durumunda geçerken taþý almak isterseniz taþýnýzý rakip taþýn bir ötesine oynatýn.\n"+
    		"4.Piyonunuzla son haneye ulaþmadan önceki hamlede, ekrana gidip seçeceðiniz taþý týklayýp piyonu ileriye kaydýrýn.\n"+
    		"5.PGN YÜKLE tuþuna basarak bilgisayarýnýzda ilgili klasörden bir satranç dosyasý yükleyebilir, ileri geri komut\n"+
			"   tuþlar ile oyunu izleyebilirsiniz\n";
    
    
    private  JTextArea aCIKLAMAtexti = new JTextArea(cont);

    C c = new C();
    Oyun oy=new Oyun();
    Satranc sat=new Satranc();
	KuralaUygunHamle kuh=new KuralaUygunHamle();
  	
	public void satranciKur(){

		setBounds(C.rSATRANCCERCEVESI);
	    tUSpaneli.setLayout(null);
	    tUSpaneli.setAlignmentX(CENTER_ALIGNMENT);
	    tUSpaneli.setBounds(C.rTUSPANELI);
	    tUSpaneli.setBackground(C.fonRenkOyun);
	    aCIKLAMAtexti.setBounds(C.rTEXT);
	    aCIKLAMAtexti.setBackground(C.kareAcikRenk);
	    tusPaneliKur();   
	}
   
    private void tusPaneliKur() {    

        iLERItusu = new JButton(c.ikILERI);
        iLERItusu.setBounds(C.rILERITUSU);
        iLERItusu.setContentAreaFilled(true);
        iLERItusu.setBackground(C.kareKoyuRenk);       
        iLERItusu.setMargin(new Insets(10, 10, 10, 10));
        iLERItusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
             	oy.ileriGit();
            }
        });
           	 
        tUSpaneli.add(iLERItusu);

        gERItusu = new JButton(c.ikGERI);
        gERItusu.setBounds(C.rGERITUSU);
        gERItusu.setContentAreaFilled(true);
        gERItusu.setBackground(C.kareKoyuRenk);       
        gERItusu.setMargin(new Insets(10, 10, 10, 10));
        gERItusu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
             	oy.geriGit();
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
            	oy.ilkHamleyeGit();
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
            	oy.sonHamleyeGit();
            }
        });
           	 
        tUSpaneli.add(sONAGITtusu);
        tUSpaneli.add(oy.pGNYukleTusu);
    }
    
    public void init() {
    //Execute a job on the event-dispatching thread; creating this applet's GUI.
    try {
        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() {
            	satranciKur();
                JPanel content=new JPanel();
                content.setLayout(null);
      		    content.add(tUSpaneli);
      		    content.add(aCIKLAMAtexti);
       		    content.add(oy.oYUNpaneli);
      		    content.add(sat.sATRANCpaneli);
         		getContentPane().add(content, BorderLayout.CENTER);
            }
        });
    } catch (Exception e) {
        System.err.println("createGUI didn't complete successfully");
    }
}


}




