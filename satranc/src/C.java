
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.image.ImageProducer;
import java.net.URL;

import javax.swing.Icon;
import javax.swing.ImageIcon;


public class C extends java.lang.Object{
static SatrancKare[][] tAHTA= new SatrancKare[8][8]; // satran� tahtas� kareleri
    
static SatrancKare[][] kUTU= new SatrancKare[8][4];
	
static public Integer kd = 50;
static public Integer ki = 48;
static public Integer frk = (kd-ki)/2;
static public Integer solN = 50;
static public Integer ustN = 50;
static public Integer solKutuN = solN;
static public Integer ustKutuN = ustN+9*kd+kd/2;
static public java.awt.Color kareKoyuRenk = new java.awt.Color(183,154,53);
static public java.awt.Color kareAcikRenk= new java.awt.Color(252,227,109);
static public java.awt.Color fonRenkOyun= new java.awt.Color(255,230,255);
static public java.awt.Color fonRenkSatranc= new java.awt.Color(255,250,205);

static public int BEYAZ=0;
static public int SIYAH=1;
static public int BOS=2;

static public Rectangle rSATRANCCERCEVESI = new Rectangle(kd ,kd/2 ,22*kd+kd/2 ,14*kd+kd/2);

static public Rectangle rSATRANCPANELI = new Rectangle(solN ,ustN ,9*kd ,14*kd+kd/2);

static public Rectangle rTUSPANELI = new Rectangle(solN+1*kd+kd/2 ,ustN+10*kd+kd/2 ,12*kd ,3*kd/4);

static public Rectangle rOYUNPANELI = new Rectangle(solN+9*kd ,ustN ,16*kd+kd/2 ,14*kd+kd/2);

static public Rectangle rBASLIKETIKETI = new Rectangle(kd, kd/4, 10*kd, kd/2);
static public Rectangle rOYUNPANOSU = new Rectangle(5*kd ,kd ,10*kd ,9*kd+kd/2);
static public Rectangle rHAMLEPANOSU = new Rectangle(kd/2 ,kd ,4*kd ,9*kd+kd/2);
static public Rectangle rPGNYUKLE = new Rectangle(8*kd+kd/2 ,10*kd+kd/2 ,2*kd ,kd/2);
static public Rectangle rPGNSAKLA = new Rectangle(11*kd ,10*kd+kd/2 ,2*kd ,kd/2);

static public Rectangle rPGNTUSU = new Rectangle(10*kd ,kd/8 ,2*kd ,kd/2);
static public Rectangle rILERITUSU = new Rectangle(2*kd+kd/4 ,kd/8 ,2*kd ,kd/2);
static public Rectangle rGERITUSU = new Rectangle(4*kd+kd/4 ,kd/8 ,2*kd ,kd/2);
static public Rectangle rBASAGITTUSU = new Rectangle(0 ,kd/8 ,2*kd ,kd/2);
static public Rectangle rSONAGITTUSU = new Rectangle(6*kd+kd/2 ,kd/8 ,2*kd ,kd/2);
static public Rectangle rTEXT = new Rectangle(0 ,ustN+11*kd+kd/2 ,15*kd+kd/2 ,2*kd);
static public String cont="1.Satranç taşını fare sol tuşu ile tıklayıp gideceği kareye kadar sürükleyip sol tuşu bırakın.\n"+
		"2.Rok  yaparken şahı rok yapıldıktan sonra gideceği kareye kadar sürükleyip bırakın.\n"+
		"3.En Passant durumunda geçerken taşı almak isterseniz taşınızı rakip taşın bir ötesine oynatın.\n"+
		"4.Piyonunuzla son haneye ulaşmadan önceki hamlede, ekrana gidip seçeceğiniz taşı tıklayıp piyonu ileriye kaydırın.\n"+
		"5.PGN YÜKLE tuşuna basarak bilgisayarınızda ilgili klasörden bir satranç dosyası yükleyebilir, ileri geri komut\n"+
		"   tuşlar ile oyunu izleyebilirsiniz\n";


static boolean SOO  = false; //siyah kısa rok
static boolean SOOO = false; //siyah uzun rok
static boolean SUP  = false; //siyah üstün piyon
static boolean SENP  = false; //siyah Enpass geçerken piyon al
static boolean BOO  = false; // beyaz açık renk
static boolean BOOO = false;
static boolean BUP  = false;
static boolean BENP  = false;
static Point onceIlk;
static Point onceSon;
static Icon ustunIkon;
static int ustunYer;


static public int hamleNo=0;
static public int hmlSat=0;
static public int hmlSut=0;
static public int oySat=0;
static public int oySut=0;


public static  Icon tasResmi[][] = new ImageIcon[2][7];
public static final String resimDosyaIsmi[][] = {
    {
       "SP.gif", "SA.gif", "SF.gif", "SK.gif", "SV.gif", "SS.gif", "BOS.gif"
    }, {
       "BP.gif", "BA.gif", "BF.gif", "BK.gif", "BV.gif", "BS.gif", "BOS.gif"
    } 
};
public ImageIcon ikBASAGIT=new ImageIcon(getClass().getResource("res/pics/ilk.gif"));   	
public ImageIcon ikGERI=new ImageIcon(getClass().getResource("res/pics/once.gif"));   	
public ImageIcon ikILERI=new ImageIcon(getClass().getResource("res/pics/sonra.gif"));   	
public ImageIcon ikSONAGIT=new ImageIcon(getClass().getResource("res/pics/son.gif"));   	
public ImageIcon ikBOS=new ImageIcon(getClass().getResource("res/pics/BOS.gif"));   	

public void tasResimleriniDosyadanYukle()
{
    for(int i = 0; i < 2; i++)
    {
        for(int j = 0; j < 7; j++)
            tasResmi[i][j] = new ImageIcon(getImage(resimDosyaIsmi[i][j]));
    }
}

private Image getImage(String path)
{
    Toolkit tool = Toolkit.getDefaultToolkit();
    URL imURL = getClass().getResource("res/pics/"+path);
    if(imURL == null)
        throw new RuntimeException("Dosya Yok");
    ImageProducer ip = null;
    try
    {
        ip = (ImageProducer)imURL.getContent();
    }
    catch(Exception ex)
    {
        ex.printStackTrace();
    }
    return tool.createImage(ip);
}



C(){
	tasResimleriniDosyadanYukle();	
}



}
