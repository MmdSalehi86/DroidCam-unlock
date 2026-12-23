package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.ads.core.JI.hMPwF;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzchl extends Thread implements SurfaceTexture.OnFrameAvailableListener, zzchj {

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final float[] f31645YbLdHgwG = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final float[] f31646lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f31647xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f31648OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final CountDownLatch f31649zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f31650EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final float[] f31651VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public volatile boolean f31652LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final float[] f31653RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f31654XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final float[] f31655zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f31656eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float f31657ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public EGLDisplay f31658x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public SurfaceTexture f31659OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final Object f31660YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final FloatBuffer f31661sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float f31662Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final float[] f31663EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public SurfaceTexture f31664YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final float[] f31665LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public EGLContext f31666ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f31667VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public EGL10 f31668Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final float[] f31669jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public EGLSurface f31670Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public volatile boolean f31671tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzchk f31672hKqkFVOX;

    public zzchl(Context context) {
        super("SphericalVideoProcessor");
        float[] fArr = f31645YbLdHgwG;
        int length = fArr.length;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f31661sNJMlCixm = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        this.f31663EcrQTnpuWeUz = new float[9];
        this.f31651VOXoBRSAa = new float[9];
        this.f31653RSAaY = new float[9];
        this.f31665LdHgwGPDjtfZsNJM = new float[9];
        this.f31669jtfZsNJMlC = new float[9];
        this.f31655zyhKqkFVO = new float[9];
        this.f31646lCixm = new float[9];
        this.f31657ZsNJMlCixm = Float.NaN;
        zzchk zzchkVar = new zzchk(context);
        this.f31672hKqkFVOX = zzchkVar;
        zzchkVar.m32463RSAaYb(this);
        this.f31649zyhKq = new CountDownLatch(1);
        this.f31660YbLdHgwGPDjtfZsN = new Object();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final int m32467DjtfZs(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        m32470puWeUzyhK("createShader");
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            m32470puWeUzyhK("shaderSource");
            GLES20.glCompileShader(iGlCreateShader);
            m32470puWeUzyhK("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            m32470puWeUzyhK("getShaderiv");
            if (iArr[0] == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
                sb.append("Could not compile shader ");
                sb.append(i);
                sb.append(":");
                Log.e("SphericalVideoRenderer", sb.toString());
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                m32470puWeUzyhK("deleteShader");
                return 0;
            }
        }
        return iGlCreateShader;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final void m32468fZsNJMl(float[] fArr, float f) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d = f;
        fArr[4] = (float) Math.cos(d);
        fArr[5] = (float) (-Math.sin(d));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d);
        fArr[8] = (float) Math.cos(d);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final void m32469lCixm(float[] fArr, float[] fArr2, float[] fArr3) {
        float f = fArr2[0] * fArr3[0];
        float f2 = fArr2[1];
        float f3 = fArr3[3];
        float f4 = fArr2[2];
        float f5 = fArr3[6];
        fArr[0] = f + (f2 * f3) + (f4 * f5);
        float f6 = fArr2[0];
        float f7 = fArr3[1] * f6;
        float f8 = fArr3[4];
        float f9 = fArr3[7];
        fArr[1] = f7 + (f2 * f8) + (f4 * f9);
        float f10 = f6 * fArr3[2];
        float f11 = fArr2[1];
        float f12 = fArr3[5];
        float f13 = fArr3[8];
        fArr[2] = f10 + (f11 * f12) + (f4 * f13);
        float f14 = fArr2[3];
        float f15 = fArr3[0];
        float f16 = fArr2[4];
        float f17 = fArr2[5];
        fArr[3] = (f14 * f15) + (f3 * f16) + (f17 * f5);
        float f18 = fArr2[3];
        float f19 = fArr3[1];
        fArr[4] = (f18 * f19) + (f16 * f8) + (f17 * f9);
        float f20 = fArr3[2];
        fArr[5] = (f18 * f20) + (fArr2[4] * f12) + (f17 * f13);
        float f21 = fArr2[6] * f15;
        float f22 = fArr2[7];
        float f23 = fArr3[3] * f22;
        float f24 = fArr2[8];
        fArr[6] = f21 + f23 + (f5 * f24);
        float f25 = fArr2[6];
        fArr[7] = (f19 * f25) + (f22 * fArr3[4]) + (f9 * f24);
        fArr[8] = (f25 * f20) + (fArr2[7] * fArr3[5]) + (f24 * f13);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final void m32470puWeUzyhK(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = new StringBuilder(str.length() + 10 + String.valueOf(iGlGetError).length());
            sb.append(str);
            sb.append(": glError ");
            sb.append(iGlGetError);
            Log.e("SphericalVideoRenderer", sb.toString());
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final void m32471YbLdHgwGPDjtfZsN(float[] fArr, float f) {
        double d = f;
        fArr[0] = (float) Math.cos(d);
        fArr[1] = (float) (-Math.sin(d));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d);
        fArr[4] = (float) Math.cos(d);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f31667VOXoBRSAaYb++;
        Object obj = this.f31660YbLdHgwGPDjtfZsN;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32472EcrQTnpuWeUzy(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f31656eUzyhK = i;
        this.f31654XoBRSAaYbLdHgw = i2;
        this.f31664YbLdHgw = surfaceTexture;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32473RSAaYb() {
        Object obj = this.f31660YbLdHgwGPDjtfZsN;
        synchronized (obj) {
            this.f31671tfZsNJMlCixm = true;
            this.f31664YbLdHgw = null;
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32474ixm(int i, int i2) {
        Object obj = this.f31660YbLdHgwGPDjtfZsN;
        synchronized (obj) {
            this.f31656eUzyhK = i;
            this.f31654XoBRSAaYbLdHgw = i2;
            this.f31652LdHgwGPDjtfZ = true;
            obj.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo32461zyhKqkFVOX() {
        Object obj = this.f31660YbLdHgwGPDjtfZsN;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32475jtfZsNJMlC(float f, float f2) {
        int i = this.f31656eUzyhK;
        int i2 = this.f31654XoBRSAaYbLdHgw;
        if (i <= i2) {
            i = i2;
        }
        float f3 = i;
        this.f31650EcrQTnpuWeU -= (f * 1.7453293f) / f3;
        float f4 = this.f31662Cixm - ((f2 * 1.7453293f) / f3);
        this.f31662Cixm = f4;
        if (f4 < -1.5707964f) {
            this.f31662Cixm = -1.5707964f;
            f4 = -1.5707964f;
        }
        if (f4 > 1.5707964f) {
            this.f31662Cixm = 1.5707964f;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m32476qkFVOXoBRSAaY() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f31670Cixm;
        boolean zEglDestroyContext = false;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            zEglDestroyContext = this.f31668Cixm.eglDestroySurface(this.f31658x6428a58a, this.f31670Cixm) | this.f31668Cixm.eglMakeCurrent(this.f31658x6428a58a, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.f31670Cixm = null;
        }
        EGLContext eGLContext = this.f31666ixm;
        if (eGLContext != null) {
            zEglDestroyContext |= this.f31668Cixm.eglDestroyContext(this.f31658x6428a58a, eGLContext);
            this.f31666ixm = null;
        }
        EGLDisplay eGLDisplay = this.f31658x6428a58a;
        if (eGLDisplay == null) {
            return zEglDestroyContext;
        }
        boolean zEglTerminate = this.f31668Cixm.eglTerminate(eGLDisplay) | zEglDestroyContext;
        this.f31658x6428a58a = null;
        return zEglTerminate;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SurfaceTexture m32477oBRSAaY() {
        if (this.f31664YbLdHgw == null) {
            return null;
        }
        try {
            this.f31649zyhKq.await();
        } catch (InterruptedException unused) {
        }
        return this.f31659OXoBRSAa;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        int iGlCreateProgram;
        if (this.f31664YbLdHgw == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("SphericalVideoProcessor started with no output texture.");
            this.f31649zyhKq.countDown();
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f31668Cixm = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f31658x6428a58a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && this.f31668Cixm.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGLConfig eGLConfig = (this.f31668Cixm.eglChooseConfig(this.f31658x6428a58a, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) ? eGLConfigArr[0] : null;
            if (eGLConfig == null) {
                z = false;
            } else {
                EGL10 egl11 = this.f31668Cixm;
                EGLDisplay eGLDisplay = this.f31658x6428a58a;
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                this.f31666ixm = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == eGLContext) {
                    z = false;
                } else {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = this.f31668Cixm.eglCreateWindowSurface(this.f31658x6428a58a, eGLConfig, this.f31664YbLdHgw, null);
                    this.f31670Cixm = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE || !this.f31668Cixm.eglMakeCurrent(this.f31658x6428a58a, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.f31666ixm)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        zzbih zzbihVar = zzbiq.f29775Cixm;
        int iM32467DjtfZs = m32467DjtfZs(35633, !((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).equals(zzbihVar.m31361jtfZsNJMlC()) ? (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar) : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}");
        if (iM32467DjtfZs == 0) {
            iGlCreateProgram = 0;
        } else {
            zzbih zzbihVar2 = zzbiq.f29553oBRSAaYbL;
            int iM32467DjtfZs2 = m32467DjtfZs(35632, !((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar2)).equals(zzbihVar2.m31361jtfZsNJMlC()) ? (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar2) : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}");
            if (iM32467DjtfZs2 == 0) {
                iGlCreateProgram = 0;
            } else {
                iGlCreateProgram = GLES20.glCreateProgram();
                m32470puWeUzyhK("createProgram");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, iM32467DjtfZs);
                    m32470puWeUzyhK("attachShader");
                    GLES20.glAttachShader(iGlCreateProgram, iM32467DjtfZs2);
                    m32470puWeUzyhK("attachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    m32470puWeUzyhK("linkProgram");
                    int[] iArr2 = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                    m32470puWeUzyhK("getProgramiv");
                    if (iArr2[0] != 1) {
                        Log.e("SphericalVideoRenderer", "Could not link program: ");
                        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        m32470puWeUzyhK("deleteProgram");
                        iGlCreateProgram = 0;
                    } else {
                        GLES20.glValidateProgram(iGlCreateProgram);
                        m32470puWeUzyhK("validateProgram");
                    }
                }
            }
        }
        this.f31648OXoBRS = iGlCreateProgram;
        GLES20.glUseProgram(iGlCreateProgram);
        m32470puWeUzyhK(hMPwF.khhUObg);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f31648OXoBRS, "aPosition");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.f31661sNJMlCixm);
        m32470puWeUzyhK("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        m32470puWeUzyhK("enableVertexAttribArray");
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        m32470puWeUzyhK("genTextures");
        int i2 = iArr3[0];
        GLES20.glBindTexture(36197, i2);
        m32470puWeUzyhK("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        m32470puWeUzyhK("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        m32470puWeUzyhK("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        m32470puWeUzyhK(UnvuQm.kfFARfUFM);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m32470puWeUzyhK("texParameteri");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f31648OXoBRS, "uVMat");
        this.f31647xb13f1487 = iGlGetUniformLocation;
        GLES20.glUniformMatrix3fv(iGlGetUniformLocation, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
        int i3 = this.f31648OXoBRS;
        if (!z || i3 == 0) {
            String strValueOf = String.valueOf(GLUtils.getEGLErrorString(this.f31668Cixm.eglGetError()));
            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            String strConcat = "EGL initialization failed: ".concat(strValueOf);
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(strConcat);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(new Throwable(strConcat), "SphericalVideoProcessor.run.1");
            m32476qkFVOXoBRSAaY();
            this.f31649zyhKq.countDown();
            return;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i2);
        this.f31659OXoBRSAa = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f31649zyhKq.countDown();
        zzchk zzchkVar = this.f31672hKqkFVOX;
        zzchkVar.m32462EcrQTnpuWeUzy();
        try {
            try {
                this.f31652LdHgwGPDjtfZ = true;
                while (!this.f31671tfZsNJMlCixm) {
                    while (this.f31667VOXoBRSAaYb > 0) {
                        this.f31659OXoBRSAa.updateTexImage();
                        this.f31667VOXoBRSAaYb--;
                    }
                    float[] fArr = this.f31663EcrQTnpuWeUz;
                    if (zzchkVar.m32466oBRSAaY(fArr)) {
                        if (Float.isNaN(this.f31657ZsNJMlCixm)) {
                            float[] fArr2 = {0.0f, 1.0f, 0.0f};
                            float f = fArr[0];
                            float f2 = fArr2[0];
                            float f3 = fArr[1];
                            float f4 = fArr2[1];
                            float[] fArr3 = {(f * f2) + (f3 * f4) + (fArr[2] * 0.0f), (fArr[3] * f2) + (fArr[4] * f4) + (fArr[5] * 0.0f), (fArr[6] * f2) + (fArr[7] * f4) + (fArr[8] * 0.0f)};
                            this.f31657ZsNJMlCixm = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                        }
                        m32471YbLdHgwGPDjtfZsN(this.f31655zyhKqkFVO, this.f31657ZsNJMlCixm + this.f31650EcrQTnpuWeU);
                    } else {
                        m32468fZsNJMl(fArr, -1.5707964f);
                        m32471YbLdHgwGPDjtfZsN(this.f31655zyhKqkFVO, this.f31650EcrQTnpuWeU);
                    }
                    float[] fArr4 = this.f31651VOXoBRSAa;
                    m32468fZsNJMl(fArr4, 1.5707964f);
                    float[] fArr5 = this.f31653RSAaY;
                    m32469lCixm(fArr5, this.f31655zyhKqkFVO, fArr4);
                    float[] fArr6 = this.f31665LdHgwGPDjtfZsNJM;
                    m32469lCixm(fArr6, fArr, fArr5);
                    float[] fArr7 = this.f31669jtfZsNJMlC;
                    m32468fZsNJMl(fArr7, this.f31662Cixm);
                    float[] fArr8 = this.f31646lCixm;
                    m32469lCixm(fArr8, fArr7, fArr6);
                    GLES20.glUniformMatrix3fv(this.f31647xb13f1487, 1, false, fArr8, 0);
                    GLES20.glDrawArrays(5, 0, 4);
                    m32470puWeUzyhK("drawArrays");
                    GLES20.glFinish();
                    this.f31668Cixm.eglSwapBuffers(this.f31658x6428a58a, this.f31670Cixm);
                    if (this.f31652LdHgwGPDjtfZ) {
                        GLES20.glViewport(0, 0, this.f31656eUzyhK, this.f31654XoBRSAaYbLdHgw);
                        m32470puWeUzyhK("viewport");
                        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f31648OXoBRS, "uFOVx");
                        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.f31648OXoBRS, "uFOVy");
                        int i5 = this.f31656eUzyhK;
                        int i6 = this.f31654XoBRSAaYbLdHgw;
                        if (i5 > i6) {
                            GLES20.glUniform1f(iGlGetUniformLocation2, 0.87266463f);
                            GLES20.glUniform1f(iGlGetUniformLocation3, (this.f31654XoBRSAaYbLdHgw * 0.87266463f) / this.f31656eUzyhK);
                        } else {
                            GLES20.glUniform1f(iGlGetUniformLocation2, (i5 * 0.87266463f) / i6);
                            GLES20.glUniform1f(iGlGetUniformLocation3, 0.87266463f);
                        }
                        this.f31652LdHgwGPDjtfZ = false;
                    }
                    try {
                        Object obj = this.f31660YbLdHgwGPDjtfZsN;
                        synchronized (obj) {
                            try {
                                if (!this.f31671tfZsNJMlCixm && !this.f31652LdHgwGPDjtfZ && this.f31667VOXoBRSAaYb == 0) {
                                    obj.wait();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (Throwable th2) {
                this.f31672hKqkFVOX.m32464ixm();
                this.f31659OXoBRSAa.setOnFrameAvailableListener(null);
                this.f31659OXoBRSAa = null;
                m32476qkFVOXoBRSAaY();
                throw th2;
            }
        } catch (IllegalStateException unused2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("SphericalVideoProcessor halted unexpectedly.");
        } catch (Throwable th3) {
            int i8 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("SphericalVideoProcessor died.", th3);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th3, "SphericalVideoProcessor.run.2");
        }
        this.f31672hKqkFVOX.m32464ixm();
        this.f31659OXoBRSAa.setOnFrameAvailableListener(null);
        this.f31659OXoBRSAa = null;
        m32476qkFVOXoBRSAaY();
    }
}
