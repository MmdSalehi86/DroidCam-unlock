package com.dev47apps.obsdroidcam.core;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.dev47apps.obsdroidcam.C1818ZsNJM;
import com.dev47apps.obsdroidcam.C1957MlCixm;
import com.dev47apps.obsdroidcam.C2144sNJMlCixm;
import com.dev47apps.obsdroidcam.C2588hKqkFVOX;
import com.dev47apps.obsdroidcam.SAaYbLdHg;
import com.dev47apps.obsdroidcam.UB;
import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class VideoEncoder extends jtfZsNJMlC {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final String[] f18583jtfZsNJMlC = {"???", "avc".toUpperCase(), "jpg".toUpperCase(), "hevc".toUpperCase()};

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final C1957MlCixm f18584EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f18585VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f18586RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f18587lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public volatile int f18588sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f18589DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f18592ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f18593EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f18594LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public oBRSAaY f18595zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public volatile int f18596AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f18597xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public qkFVOXoBRSAaY.EcrQTnpuWeUzy f18598OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final C2588hKqkFVOX f18599zyhKqkFVOX;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f18600hKqkFVOX;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public SurfaceView f18591qkFVOXoB = null;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zyhKqkFVOX f18590RSAaYbLdHgwGP = null;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.VideoEncoder$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends Thread implements SurfaceTexture.OnFrameAvailableListener, SurfaceHolder.Callback {
        public zyhKqkFVOX() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            VideoEncoder.this.m19789DjtfZs(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VideoEncoder.this.mo19791qkFVOXoB();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            UB.m18949jtfZsNJMlC("preview changed: format", Integer.valueOf(i), "width", Integer.valueOf(i2), "height", Integer.valueOf(i3));
            if (VideoEncoder.this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                VideoEncoder.this.f18588sNJMlCixm = 3;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            UB.m18949jtfZsNJMlC("preview available");
            if (VideoEncoder.this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                VideoEncoder videoEncoder = VideoEncoder.this;
                C1957MlCixm c1957MlCixm = videoEncoder.f18584EcrQTnpuWeU;
                oBRSAaY obrsaay = videoEncoder.f18595zyhKq;
                c1957MlCixm.m24235RSAaYbLdHgwGP(obrsaay.f18732RSAaYb, obrsaay.f18747oBRSAaY, videoEncoder.f18591qkFVOXoB.getWidth(), VideoEncoder.this.f18591qkFVOXoB.getHeight());
                if (VideoEncoder.this.m19792puWeUzyhK()) {
                    VideoEncoder.this.f18591qkFVOXoB.setDesiredHdrHeadroom(2.0f);
                }
                VideoEncoder videoEncoder2 = VideoEncoder.this;
                videoEncoder2.f18584EcrQTnpuWeU.m24230DjtfZs(surfaceHolder, videoEncoder2.f18589DjtfZsNJMl == 2 ? C1957MlCixm.f22042lCixm : C1957MlCixm.f22043ixm);
                VideoEncoder.this.f18588sNJMlCixm = 3;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            UB.m18949jtfZsNJMlC("preview destroyed");
            if (VideoEncoder.this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                VideoEncoder.this.f18588sNJMlCixm = 4;
            } else {
                VideoEncoder.this.f18584EcrQTnpuWeU.m24242qkFVOXoBRSAaY();
            }
            surfaceHolder.removeCallback(this);
            VideoEncoder.this.f18591qkFVOXoB = null;
        }
    }

    static {
        System.loadLibrary("mjpg");
    }

    public VideoEncoder() {
        C1957MlCixm c1957MlCixm = new C1957MlCixm();
        this.f18584EcrQTnpuWeU = c1957MlCixm;
        this.f18599zyhKqkFVOX = new C2588hKqkFVOX(c1957MlCixm);
        this.f18598OXoBRSAaYbL = null;
        this.f18589DjtfZsNJMl = 1L;
        this.f18600hKqkFVOX = false;
        this.f18593EcrQTnpuWeUz = false;
        this.f18585VOXoBRSAa = false;
        this.f18586RSAaY = false;
        this.f18594LdHgwGPDjtfZsNJM = false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m19786RSAaYb(int i) {
        if (i == 1) {
            return "avc";
        }
        if (i != 2) {
            return i != 3 ? "???" : "hevc";
        }
        return "jpg";
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m19787fZsNJMl(C2588hKqkFVOX c2588hKqkFVOX, C1957MlCixm c1957MlCixm) {
        UB.m18949jtfZsNJMlC("glRelease");
        try {
            c2588hKqkFVOX.m26081jtfZsNJMlC();
            c1957MlCixm.m24239YbLdHgwGPDjtfZsN();
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("glRelease:", e.toString());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m19788ixm(String str) {
        if (str.contains("avc")) {
            return 1;
        }
        if (str.contains("jpg")) {
            return 2;
        }
        return str.contains("hevc") ? 3 : -1;
    }

    public native int EncoderInit(int i, int i2);

    public native void EncoderRelease();

    public native int EncoderRun(byte[] bArr, ByteBuffer byteBuffer, int i, int i2);

    public native int EncoderRunBB(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2);

    public native int JPGBufLen(int i, int i2);

    public native void SetOverlayText(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public synchronized void m19789DjtfZs(boolean z) {
        try {
            if (z) {
                this.f18596AaYbLdHgwGPDjtfZ++;
            } else {
                this.f18596AaYbLdHgwGPDjtfZ--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m19790lCixm() {
        return this.f18677qkFVOXoBRSAaY && this.f18674puWeUzyhK;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public abstract void mo19791qkFVOXoB();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m19792puWeUzyhK() {
        return this.f18589DjtfZsNJMl != 1;
    }

    @Override // com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo19793zyhKqkFVOX() {
        EncoderRelease();
        super.mo19793zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo19794YbLdHgwGPDjtfZsN(oBRSAaY obrsaay, Handler handler, Handler handler2, Socket socket) {
        this.f18675zyhKqkFVOX = handler;
        this.f18595zyhKq = obrsaay;
        this.f18671EcrQTnpuWeUzy = socket;
        this.f18596AaYbLdHgwGPDjtfZ = 0;
        this.f18592ixm = 0L;
        this.f18587lCixm = 0L;
        this.f18588sNJMlCixm = 0;
        this.f18600hKqkFVOX = this.f18595zyhKq instanceof ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m19795jtfZsNJMlC() {
        if (this.f18676jtfZsNJMlC != jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
            return false;
        }
        C1957MlCixm c1957MlCixm = this.f18584EcrQTnpuWeU;
        c1957MlCixm.f22049lCixm = c1957MlCixm.f22049lCixm == 0 ? 1 : 0;
        this.f18588sNJMlCixm = 3;
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo19796qkFVOXoBRSAaY(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        this.f18598OXoBRSAaYbL = ecrQTnpuWeUzy;
        this.f18593EcrQTnpuWeUz = ecrQTnpuWeUzy.f18694EcrQTnpuWeU;
        this.f18585VOXoBRSAa = ecrQTnpuWeUzy.f18721zyhKqkFVOX;
        this.f18594LdHgwGPDjtfZsNJM = ecrQTnpuWeUzy.f18720OXoBRSAaYbL;
        this.f18586RSAaY = ecrQTnpuWeUzy.f18704DjtfZsNJMl;
        this.f18584EcrQTnpuWeU.f22049lCixm = ecrQTnpuWeUzy.f18705RSAaYbLdHgwGP;
        this.f18589DjtfZsNJMl = 1L;
        this.f18671EcrQTnpuWeUzy = null;
        int i = ecrQTnpuWeUzy.f18723jtfZsNJMlC;
        if (i == 1 && ecrQTnpuWeUzy.f18693fZsNJMl == 2) {
            this.f18672RSAaYb = new C2144sNJMlCixm();
        } else if (i == 600) {
            this.f18672RSAaYb = new SAaYbLdHg(ecrQTnpuWeUzy.f18693fZsNJMl == 1 ? 3 : 2, ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb);
        } else {
            this.f18672RSAaYb = new C1818ZsNJM(f18583jtfZsNJMlC[ecrQTnpuWeUzy.f18693fZsNJMl]);
        }
        this.f18590RSAaYbLdHgwGP = new zyhKqkFVOX();
        String[] strArr = f18583jtfZsNJMlC;
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18598OXoBRSAaYbL;
        UB.m18943fZsNJMl(String.format("Video: %s | %dx%d | %d kbps | %d fps | %d ifs | %d maxq", strArr[ecrQTnpuWeUzy2.f18693fZsNJMl], Integer.valueOf(ecrQTnpuWeUzy2.f18709ixm), Integer.valueOf(this.f18598OXoBRSAaYbL.f18692RSAaYb), Integer.valueOf(this.f18598OXoBRSAaYbL.f18722oBRSAaY), Integer.valueOf(this.f18598OXoBRSAaYbL.f18719qkFVOXoBRSAaY), Integer.valueOf(this.f18598OXoBRSAaYbL.f18695lCixm), Integer.valueOf(this.f18598OXoBRSAaYbL.f18713YbLdHgwGPDjtfZsN)));
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy3 = this.f18598OXoBRSAaYbL;
        int iEncoderInit = EncoderInit(ecrQTnpuWeUzy3.f18709ixm, ecrQTnpuWeUzy3.f18692RSAaYb);
        this.f18597xm = iEncoderInit;
        if (iEncoderInit < 0) {
            throw new IOException("encoder init failed");
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m19797oBRSAaY(SurfaceView surfaceView) {
        StringBuilder sb = new StringBuilder();
        sb.append("set preview: have_preview? ");
        sb.append(this.f18584EcrQTnpuWeU.m24237puWeUzyhK());
        sb.append(" srf? ");
        sb.append(this.f18591qkFVOXoB != null);
        UB.m18949jtfZsNJMlC(sb.toString());
        if (this.f18584EcrQTnpuWeU.m24237puWeUzyhK() || this.f18590RSAaYbLdHgwGP == null || this.f18595zyhKq == null) {
            return;
        }
        if (this.f18591qkFVOXoB != null) {
            UB.m18949jtfZsNJMlC("srf true -- should never happen!");
            this.f18591qkFVOXoB.getHolder().removeCallback(this.f18590RSAaYbLdHgwGP);
        }
        this.f18591qkFVOXoB = surfaceView;
        if (surfaceView.getHolder().getSurface().isValid()) {
            UB.m18949jtfZsNJMlC("set preview: surface exists");
            this.f18590RSAaYbLdHgwGP.surfaceCreated(surfaceView.getHolder());
        }
        this.f18591qkFVOXoB.getHolder().addCallback(this.f18590RSAaYbLdHgwGP);
    }
}
