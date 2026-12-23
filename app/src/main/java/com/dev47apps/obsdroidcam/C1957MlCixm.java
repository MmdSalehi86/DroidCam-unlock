package com.dev47apps.obsdroidcam;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⱔÀὅðၦMㅥéᆸúᝩl㱜þᙜùၼòᄝÿᵱC㿢µᶲñ㳆å㾕i㝭xᠯmክËặëဤᑋᓹề㢼ㅗⶠṉ㖘びἵ㧋㟒, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1957MlCixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f22044EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f22045DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f22046RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public EGLSurface f22048EcrQTnpuWeU;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f22053ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f22054puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f22055zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f22056YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f22058jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f22059qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public Semaphore f22060OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public EGLSurface f22061zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f22062oBRSAaY;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final int[] f22043ixm = {12344};

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final int[] f22042lCixm = {12445, 13632, 12344};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f22049lCixm = 0;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f22047fZsNJMl = false;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f22050DjtfZsNJMl = false;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public EGLConfig f22052qkFVOXoB = null;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public EGLDisplay f22057zyhKq = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public EGLContext f22051RSAaYbLdHgwGP = EGL14.EGL_NO_CONTEXT;

    public C1957MlCixm() {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.f22048EcrQTnpuWeU = eGLSurface;
        this.f22061zyhKqkFVOX = eGLSurface;
        this.f22060OXoBRSAaYbL = new Semaphore(1);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m24228EcrQTnpuWeUzy(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return true;
        }
        UB.m18950qkFVOXoBRSAaY(str + ": GLES30 error: 0x" + Integer.toHexString(iGlGetError));
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m24229ixm(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return true;
        }
        UB.m18950qkFVOXoBRSAaY(str + ": EGL14 error: 0x" + Integer.toHexString(iEglGetError));
        return false;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m24230DjtfZs(SurfaceHolder surfaceHolder, int[] iArr) {
        EGLConfig eGLConfig;
        m24242qkFVOXoBRSAaY();
        if (this.f22061zyhKqkFVOX != EGL14.EGL_NO_SURFACE || (eGLConfig = this.f22052qkFVOXoB) == null || surfaceHolder == null) {
            return;
        }
        this.f22061zyhKqkFVOX = EGL14.eglCreateWindowSurface(this.f22057zyhKq, eGLConfig, surfaceHolder, iArr, 0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public EGLSurface m24231RSAaYb(int i, int i2) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f22057zyhKq, this.f22052qkFVOXoB, new int[]{12375, i, 12374, i2, 12344}, 0);
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new RuntimeException("bufferSurface failed");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m24232fZsNJMl() {
        boolean z = false;
        try {
            this.f22060OXoBRSAaYbL.tryAcquire(20L, TimeUnit.MILLISECONDS);
            EGLSurface eGLSurface = this.f22061zyhKqkFVOX;
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                try {
                    EGL14.eglMakeCurrent(this.f22057zyhKq, eGLSurface, eGLSurface, this.f22051RSAaYbLdHgwGP);
                    z = true;
                } catch (Exception unused) {
                }
            }
            this.f22060OXoBRSAaYbL.release();
            return z;
        } catch (Exception unused2) {
            this.f22060OXoBRSAaYbL.release();
            return false;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m24233EcrQTnpuWeU(int i, int i2, int i3, int i4) {
        if (Math.abs((i3 / i4) - (i / i2)) < 0.001f) {
            this.f22058jtfZsNJMlC = 0;
            this.f22062oBRSAaY = 0;
            this.f22059qkFVOXoBRSAaY = i;
            this.f22054puWeUzyhK = i2;
            return;
        }
        if (i4 - i2 > i3 - i) {
            this.f22054puWeUzyhK = i2;
            int i5 = (i2 * i3) / i4;
            this.f22059qkFVOXoBRSAaY = i5;
            this.f22062oBRSAaY = (i - i5) / 2;
            this.f22058jtfZsNJMlC = 0;
            return;
        }
        this.f22059qkFVOXoBRSAaY = i;
        int i6 = (i * i4) / i3;
        this.f22054puWeUzyhK = i6;
        this.f22062oBRSAaY = 0;
        this.f22058jtfZsNJMlC = (i2 - i6) / 2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m24234lCixm() {
        EGLDisplay eGLDisplay = this.f22057zyhKq;
        EGLSurface eGLSurface = this.f22048EcrQTnpuWeU;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f22051RSAaYbLdHgwGP);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m24235RSAaYbLdHgwGP(int i, int i2, int i3, int i4) {
        if (i == 0 || i2 == 0) {
            return;
        }
        float f = i / i2;
        float f2 = i3 / i4;
        if (this.f22049lCixm == 1) {
            this.f22044EcrQTnpuWeUzy = 0;
            this.f22055zyhKqkFVOX = 0;
            this.f22053ixm = i3;
            this.f22046RSAaYb = i4;
            if (Math.abs(f - f2) < 0.001f) {
                this.f22056YbLdHgwGPDjtfZsN = 1.0f;
                this.f22045DjtfZs = 1.0f;
                this.f22047fZsNJMl = false;
                return;
            } else {
                if (f2 < f) {
                    this.f22056YbLdHgwGPDjtfZsN = f / f2;
                    this.f22045DjtfZs = 1.0f;
                } else {
                    this.f22056YbLdHgwGPDjtfZsN = 1.0f;
                    this.f22045DjtfZs = f2 / f;
                }
                this.f22047fZsNJMl = true;
                return;
            }
        }
        this.f22047fZsNJMl = false;
        if (Math.abs(f - f2) < 0.001f) {
            this.f22044EcrQTnpuWeUzy = 0;
            this.f22055zyhKqkFVOX = 0;
            this.f22053ixm = i3;
            this.f22046RSAaYb = i4;
            return;
        }
        if (i2 - i4 > i - i3) {
            this.f22046RSAaYb = i4;
            int i5 = (i4 * i) / i2;
            this.f22053ixm = i5;
            this.f22055zyhKqkFVOX = (i3 - i5) / 2;
            this.f22044EcrQTnpuWeUzy = 0;
            return;
        }
        this.f22053ixm = i3;
        int i6 = (i3 * i2) / i;
        this.f22046RSAaYb = i6;
        this.f22055zyhKqkFVOX = 0;
        this.f22044EcrQTnpuWeUzy = (i4 - i6) / 2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m24236qkFVOXoB() {
        EGL14.eglSwapBuffers(this.f22057zyhKq, this.f22048EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m24237puWeUzyhK() {
        return this.f22061zyhKqkFVOX != EGL14.EGL_NO_SURFACE;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m24238zyhKqkFVOX(Surface surface, boolean z) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f22057zyhKq = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            UB.m18950qkFVOXoBRSAaY("unable to get EGL14 display");
            return false;
        }
        int[] iArr = {0, 0};
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.f22057zyhKq = EGL14.EGL_NO_DISPLAY;
            UB.m18950qkFVOXoBRSAaY("unable to initialize EGL14");
            return false;
        }
        m24229ixm("eglInitialize");
        this.f22050DjtfZsNJMl = z;
        int i = z ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(this.f22057zyhKq, new int[]{12324, i, 12323, i, 12322, i, 12321, z ? 2 : 8, 12352, z ? 64 : 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        m24229ixm("eglChooseConfig");
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.f22052qkFVOXoB = eGLConfig;
        this.f22051RSAaYbLdHgwGP = EGL14.eglCreateContext(this.f22057zyhKq, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, this.f22050DjtfZsNJMl ? 3 : 2, 12344}, 0);
        m24229ixm("eglCreateContext");
        if (this.f22051RSAaYbLdHgwGP == EGL14.EGL_NO_CONTEXT) {
            UB.m18950qkFVOXoBRSAaY("unable to create EGL context");
            return false;
        }
        try {
            if (surface != null) {
                this.f22048EcrQTnpuWeU = EGL14.eglCreateWindowSurface(this.f22057zyhKq, this.f22052qkFVOXoB, surface, f22043ixm, 0);
            } else {
                this.f22048EcrQTnpuWeU = m24231RSAaYb(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 240);
            }
            return m24229ixm("eglCreateWindowSurface");
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY(e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m24239YbLdHgwGPDjtfZsN() {
        EGLDisplay eGLDisplay = this.f22057zyhKq;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGLSurface eGLSurface2 = this.f22048EcrQTnpuWeU;
            if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.f22057zyhKq, eGLSurface2);
                this.f22048EcrQTnpuWeU = EGL14.EGL_NO_SURFACE;
            }
            m24242qkFVOXoBRSAaY();
            EGL14.eglDestroyContext(this.f22057zyhKq, this.f22051RSAaYbLdHgwGP);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f22057zyhKq);
        }
        this.f22057zyhKq = EGL14.EGL_NO_DISPLAY;
        this.f22051RSAaYbLdHgwGP = EGL14.EGL_NO_CONTEXT;
        this.f22050DjtfZsNJMl = false;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m24240zyhKq() {
        EGL14.eglSwapBuffers(this.f22057zyhKq, this.f22061zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m24241jtfZsNJMlC(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        UB.m18950qkFVOXoBRSAaY("Could not compile shader " + i);
        UB.m18950qkFVOXoBRSAaY("InfoLog: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m24242qkFVOXoBRSAaY() {
        if (m24237puWeUzyhK()) {
            try {
                this.f22060OXoBRSAaYbL.tryAcquire(20L, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
            }
            boolean zEglDestroySurface = EGL14.eglDestroySurface(this.f22057zyhKq, this.f22061zyhKqkFVOX);
            this.f22061zyhKqkFVOX = EGL14.EGL_NO_SURFACE;
            UB.m18949jtfZsNJMlC("eglDestroySurface returns", Boolean.valueOf(zEglDestroySurface));
            this.f22060OXoBRSAaYbL.release();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m24243OXoBRSAaYbL() {
        GLES20.glViewport(this.f22062oBRSAaY, this.f22058jtfZsNJMlC, this.f22059qkFVOXoBRSAaY, this.f22054puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m24244zyhKqkFVOX() {
        GLES20.glViewport(this.f22055zyhKqkFVOX, this.f22044EcrQTnpuWeUzy, this.f22053ixm, this.f22046RSAaYb);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m24245oBRSAaY() {
        int iM24241jtfZsNJMlC;
        boolean z = this.f22050DjtfZsNJMl;
        String str = z ? "#version 300 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n" : "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        String str2 = z ? "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nout vec4 outColor;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n" : "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        int iM24241jtfZsNJMlC2 = m24241jtfZsNJMlC(35633, str);
        if (iM24241jtfZsNJMlC2 == 0 || (iM24241jtfZsNJMlC = m24241jtfZsNJMlC(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram == 0) {
            UB.m18950qkFVOXoBRSAaY("Could not create program");
            return 0;
        }
        GLES20.glAttachShader(iGlCreateProgram, iM24241jtfZsNJMlC2);
        if (!m24228EcrQTnpuWeUzy("glAttachVertexShader")) {
            GLES20.glDeleteProgram(iGlCreateProgram);
            return 0;
        }
        GLES20.glAttachShader(iGlCreateProgram, iM24241jtfZsNJMlC);
        if (!m24228EcrQTnpuWeUzy("glAttachFragmentShader")) {
            GLES20.glDeleteProgram(iGlCreateProgram);
            return 0;
        }
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return iGlCreateProgram;
        }
        UB.m18950qkFVOXoBRSAaY("Could not link program:");
        UB.m18950qkFVOXoBRSAaY(GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }
}
