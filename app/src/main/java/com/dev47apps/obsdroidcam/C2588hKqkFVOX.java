package com.dev47apps.obsdroidcam;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾭ÅᒦÃᭌÄᘴï㣐ÝⶵhቺôႫKᙷÏⴙÂ〧q㱪Í㷡kᧃFᏦVᨖç㿘O㖺Õ㪝ØゃXᐙÞℋö㚣Òⶹä, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2588hKqkFVOX {

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final float[] f23630OXoBRSAaYbL = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f23631EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final float[] f23632DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f23633RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public SurfaceTexture f23635EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f23636lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public SurfaceTexture f23637RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final FloatBuffer f23638qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f23639ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f23640puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final float[] f23642YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final C1957MlCixm f23643zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f23644jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f23645qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public SurfaceTexture f23646zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f23647oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f23641zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int[] f23634fZsNJMl = null;

    public C2588hKqkFVOX(C1957MlCixm c1957MlCixm) {
        float[] fArr = new float[16];
        this.f23642YbLdHgwGPDjtfZsN = fArr;
        float[] fArr2 = new float[16];
        this.f23632DjtfZs = fArr2;
        this.f23643zyhKq = c1957MlCixm;
        float[] fArr3 = f23630OXoBRSAaYbL;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr3.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f23638qkFVOXoB = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr3).position(0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr, 0);
        this.f23644jtfZsNJMlC = 0;
        this.f23645qkFVOXoBRSAaY = -1;
        this.f23640puWeUzyhK = -1;
        this.f23636lCixm = -1;
        this.f23637RSAaYbLdHgwGP = null;
        this.f23635EcrQTnpuWeU = null;
        this.f23646zyhKqkFVOX = null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m26076EcrQTnpuWeUzy(SurfaceTexture surfaceTexture) {
        surfaceTexture.getTransformMatrix(this.f23632DjtfZs);
        this.f23638qkFVOXoB.position(0);
        GLES20.glVertexAttribPointer(this.f23633RSAaYb, 3, 5126, false, 20, (Buffer) this.f23638qkFVOXoB);
        GLES20.glEnableVertexAttribArray(this.f23633RSAaYb);
        this.f23638qkFVOXoB.position(3);
        GLES20.glVertexAttribPointer(this.f23647oBRSAaY, 2, 5126, false, 20, (Buffer) this.f23638qkFVOXoB);
        GLES20.glEnableVertexAttribArray(this.f23647oBRSAaY);
        GLES20.glUniformMatrix4fv(this.f23631EcrQTnpuWeUzy, 1, false, this.f23642YbLdHgwGPDjtfZsN, 0);
        GLES20.glUniformMatrix4fv(this.f23639ixm, 1, false, this.f23632DjtfZs, 0);
        GLES20.glDrawArrays(5, 0, 4);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m26077RSAaYb(int i) {
        GLES20.glBindTexture(36197, i);
        C1957MlCixm.m24228EcrQTnpuWeUzy("glBindTexture " + i);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        C1957MlCixm.m24228EcrQTnpuWeUzy("glTexParameters " + i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SurfaceTexture m26078ixm() {
        return this.f23637RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m26079puWeUzyhK(boolean z, boolean z2, boolean z3) {
        SurfaceTexture surfaceTexture;
        this.f23637RSAaYbLdHgwGP.updateTexImage();
        if (!(z && this.f23641zyhKqkFVOX) && this.f23643zyhKq.m24232fZsNJMl()) {
            if (z) {
                GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
                this.f23641zyhKqkFVOX = true;
            } else {
                if (this.f23641zyhKqkFVOX) {
                    this.f23641zyhKqkFVOX = false;
                }
                C1957MlCixm c1957MlCixm = this.f23643zyhKq;
                if (c1957MlCixm.f22047fZsNJMl) {
                    Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, c1957MlCixm.f22056YbLdHgwGPDjtfZsN, c1957MlCixm.f22045DjtfZs, 1.0f);
                }
                if (z2) {
                    Matrix.rotateM(this.f23642YbLdHgwGPDjtfZsN, 0, 90.0f, 0.0f, 0.0f, 1.0f);
                }
                GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
                m26076EcrQTnpuWeUzy(this.f23637RSAaYbLdHgwGP);
                Matrix.setIdentityM(this.f23642YbLdHgwGPDjtfZsN, 0);
                if (z3 && (surfaceTexture = this.f23635EcrQTnpuWeU) != null) {
                    surfaceTexture.updateTexImage();
                    GLES20.glBindTexture(36197, this.f23640puWeUzyhK);
                    m26076EcrQTnpuWeUzy(this.f23635EcrQTnpuWeU);
                    GLES20.glBindTexture(36197, this.f23645qkFVOXoBRSAaY);
                }
            }
            this.f23643zyhKq.m24240zyhKq();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m26080zyhKqkFVOX(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, String str, String str2, boolean z, int i, int i2, int i3, int i4) throws Exception {
        int iM24245oBRSAaY = this.f23643zyhKq.m24245oBRSAaY();
        this.f23644jtfZsNJMlC = iM24245oBRSAaY;
        if (iM24245oBRSAaY == 0) {
            throw new Exception();
        }
        this.f23633RSAaYb = GLES20.glGetAttribLocation(iM24245oBRSAaY, "aPosition");
        this.f23647oBRSAaY = GLES20.glGetAttribLocation(this.f23644jtfZsNJMlC, "aTextureCoord");
        this.f23631EcrQTnpuWeUzy = GLES20.glGetUniformLocation(this.f23644jtfZsNJMlC, "uMVPMatrix");
        this.f23639ixm = GLES20.glGetUniformLocation(this.f23644jtfZsNJMlC, "uSTMatrix");
        int i5 = z ? 3 : 2;
        int[] iArr = new int[i5];
        this.f23634fZsNJMl = iArr;
        GLES20.glGenTextures(iArr.length, iArr, 0);
        int[] iArr2 = this.f23634fZsNJMl;
        if (iArr2 == null) {
            throw new Exception();
        }
        int i6 = iArr2[0];
        this.f23645qkFVOXoBRSAaY = i6;
        m26077RSAaYb(i6);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f23645qkFVOXoBRSAaY);
        this.f23637RSAaYbLdHgwGP = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i3, i4);
        this.f23637RSAaYbLdHgwGP.setOnFrameAvailableListener(onFrameAvailableListener);
        int[] iArr3 = this.f23634fZsNJMl;
        if (iArr3 == null) {
            throw new Exception();
        }
        int i7 = iArr3[1];
        this.f23640puWeUzyhK = i7;
        m26077RSAaYb(i7);
        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.f23640puWeUzyhK);
        this.f23635EcrQTnpuWeU = surfaceTexture2;
        surfaceTexture2.setDefaultBufferSize(i3, i4);
        Surface surface = new Surface(this.f23635EcrQTnpuWeU);
        Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
        Paint paint = new Paint();
        paint.setStrokeWidth(2.0f);
        paint.setColor(-805306369);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvasLockHardwareCanvas.drawColor(0, mode);
        float f = i4 / 3;
        float f2 = i3;
        canvasLockHardwareCanvas.drawLine(0.0f, f, f2, f, paint);
        float f3 = (i4 * 2) / 3;
        canvasLockHardwareCanvas.drawLine(0.0f, f3, f2, f3, paint);
        float f4 = i3 / 3;
        float f5 = i4;
        canvasLockHardwareCanvas.drawLine(f4, 0.0f, f4, f5, paint);
        float f6 = (i3 * 2) / 3;
        canvasLockHardwareCanvas.drawLine(f6, 0.0f, f6, f5, paint);
        surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        this.f23635EcrQTnpuWeU.updateTexImage();
        surface.release();
        if (i5 == 2) {
            return;
        }
        int[] iArr4 = this.f23634fZsNJMl;
        if (iArr4 == null) {
            throw new Exception();
        }
        int i8 = iArr4[2];
        this.f23636lCixm = i8;
        m26077RSAaYb(i8);
        SurfaceTexture surfaceTexture3 = new SurfaceTexture(this.f23636lCixm);
        this.f23646zyhKqkFVOX = surfaceTexture3;
        surfaceTexture3.setDefaultBufferSize(i3, i4);
        Surface surface2 = new Surface(this.f23646zyhKqkFVOX);
        Canvas canvasLockHardwareCanvas2 = surface2.lockHardwareCanvas();
        Paint paint2 = new Paint();
        paint2.setColor(-269488145);
        paint2.setLetterSpacing(0.3f);
        canvasLockHardwareCanvas2.drawColor(0, mode);
        paint2.setTextSize(i4 > 1084 ? 56.0f : 32.0f);
        if (str2 == null || str2.length() < 16 || !str2.trim().equals(str2)) {
            canvasLockHardwareCanvas2.drawText(str, i, i2, paint2);
            this.f23637RSAaYbLdHgwGP.setOnFrameAvailableListener(null);
        } else {
            canvasLockHardwareCanvas2.drawText(str2, i, i2, paint2);
        }
        surface2.unlockCanvasAndPost(canvasLockHardwareCanvas2);
        this.f23646zyhKqkFVOX.updateTexImage();
        surface2.release();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m26081jtfZsNJMlC() {
        this.f23641zyhKqkFVOX = false;
        SurfaceTexture surfaceTexture = this.f23646zyhKqkFVOX;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f23646zyhKqkFVOX = null;
        }
        SurfaceTexture surfaceTexture2 = this.f23635EcrQTnpuWeU;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
            this.f23635EcrQTnpuWeU = null;
        }
        SurfaceTexture surfaceTexture3 = this.f23637RSAaYbLdHgwGP;
        if (surfaceTexture3 != null) {
            surfaceTexture3.release();
            this.f23637RSAaYbLdHgwGP = null;
        }
        int i = this.f23644jtfZsNJMlC;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.f23644jtfZsNJMlC = 0;
        }
        int[] iArr = this.f23634fZsNJMl;
        if (iArr != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            this.f23645qkFVOXoBRSAaY = -1;
            this.f23640puWeUzyhK = -1;
            this.f23636lCixm = -1;
            this.f23634fZsNJMl = null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m26082qkFVOXoBRSAaY(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        SurfaceTexture surfaceTexture;
        SurfaceTexture surfaceTexture2 = this.f23637RSAaYbLdHgwGP;
        if (surfaceTexture2 == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        boolean z7 = true;
        if ((!z || !this.f23641zyhKqkFVOX) && this.f23643zyhKq.m24232fZsNJMl()) {
            if (z) {
                GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
                this.f23641zyhKqkFVOX = true;
            } else {
                if (this.f23641zyhKqkFVOX) {
                    this.f23641zyhKqkFVOX = false;
                }
                if (z2) {
                    Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, -1.0f, 1.0f, 1.0f);
                }
                if (z3) {
                    Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, 1.0f, -1.0f, 1.0f);
                }
                C1957MlCixm c1957MlCixm = this.f23643zyhKq;
                if (c1957MlCixm.f22047fZsNJMl) {
                    Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, c1957MlCixm.f22056YbLdHgwGPDjtfZsN, c1957MlCixm.f22045DjtfZs, 1.0f);
                }
                if (z4) {
                    Matrix.rotateM(this.f23642YbLdHgwGPDjtfZsN, 0, 90.0f, 0.0f, 0.0f, 1.0f);
                }
                this.f23643zyhKq.m24244zyhKqkFVOX();
                GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
                m26076EcrQTnpuWeUzy(this.f23637RSAaYbLdHgwGP);
                if (z5 && this.f23635EcrQTnpuWeU != null) {
                    if (this.f23643zyhKq.f22047fZsNJMl) {
                        Matrix.setIdentityM(this.f23642YbLdHgwGPDjtfZsN, 0);
                    }
                    this.f23635EcrQTnpuWeU.updateTexImage();
                    GLES20.glBindTexture(36197, this.f23640puWeUzyhK);
                    m26076EcrQTnpuWeUzy(this.f23635EcrQTnpuWeU);
                    GLES20.glBindTexture(36197, this.f23645qkFVOXoBRSAaY);
                }
                z7 = false;
            }
            this.f23643zyhKq.m24240zyhKq();
            this.f23643zyhKq.m24234lCixm();
            this.f23643zyhKq.m24243OXoBRSAaYbL();
        }
        if (z7 || this.f23643zyhKq.f22047fZsNJMl) {
            Matrix.setIdentityM(this.f23642YbLdHgwGPDjtfZsN, 0);
            if (z2) {
                Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, -1.0f, 1.0f, 1.0f);
            }
            if (z3) {
                Matrix.scaleM(this.f23642YbLdHgwGPDjtfZsN, 0, 1.0f, -1.0f, 1.0f);
            }
            if (z4) {
                Matrix.rotateM(this.f23642YbLdHgwGPDjtfZsN, 0, 90.0f, 0.0f, 0.0f, 1.0f);
            }
        }
        m26076EcrQTnpuWeUzy(this.f23637RSAaYbLdHgwGP);
        Matrix.setIdentityM(this.f23642YbLdHgwGPDjtfZsN, 0);
        if (z6 && (surfaceTexture = this.f23646zyhKqkFVOX) != null) {
            surfaceTexture.updateTexImage();
            GLES20.glBindTexture(36197, this.f23636lCixm);
            m26076EcrQTnpuWeUzy(this.f23646zyhKqkFVOX);
            GLES20.glBindTexture(36197, this.f23645qkFVOXoBRSAaY);
        }
        this.f23643zyhKq.m24236qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m26083oBRSAaY() {
        GLES20.glClearColor(0.105882354f, 0.105882354f, 0.105882354f, 1.0f);
        if (this.f23646zyhKqkFVOX == null && this.f23635EcrQTnpuWeU == null) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
        }
        GLES20.glUseProgram(this.f23644jtfZsNJMlC);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f23645qkFVOXoBRSAaY);
    }
}
