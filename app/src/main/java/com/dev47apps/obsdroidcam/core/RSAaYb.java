package com.dev47apps.obsdroidcam.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.preference.PreferenceManager;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import com.inmobi.ads.core.JI.hMPwF;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class RSAaYb extends oBRSAaY {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int f18608lCixm = 2;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Camera f18609DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Camera.CameraInfo f18610ixm;

    public RSAaYb(Context context) {
        super(context);
        this.f18609DjtfZsNJMl = null;
        this.f18610ixm = new Camera.CameraInfo();
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static String m19802(int i) {
        if (i == 1) {
            return "off";
        }
        if (i != 2) {
            return i != 3 ? hMPwF.RtdPoXVEYI : "60hz";
        }
        return "50hz";
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static String m19804SAaYbLdH(int i) {
        if (i == 1) {
            return "macro";
        }
        if (i != 2) {
            return i != 3 ? "auto" : "infinity";
        }
        return "continuous-video";
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    private void m19805Cixm(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        float f = zyhkqkfvox.f18760sNJMlCixm;
        if (f > 0.0f) {
            parameters.setZoom((int) f);
        }
        int i = zyhkqkfvox.f18761DjtfZsNJMl;
        if (i >= 0) {
            parameters.setFocusMode(m19804SAaYbLdH(i));
        }
        int i2 = zyhkqkfvox.f18756zyhKqkFVO;
        if (i2 >= 0) {
            parameters.setAntibanding(m19802(i2));
        }
        int i3 = zyhkqkfvox.f18773jtfZsNJMlC;
        if (i3 >= 0) {
            parameters.setWhiteBalance(m19803Cixm(i3));
        }
        int i4 = zyhkqkfvox.f18766EcrQTnpuWeUz;
        if (i4 != 0) {
            parameters.setExposureCompensation(i4);
        }
        if (zyhkqkfvox.f18750OXoBRS != 0) {
            parameters.setFlashMode("torch");
        }
        if (zyhkqkfvox.f21876zyhKq >= 0) {
            int[] iArr = parameters.getSupportedPreviewFpsRange().get(zyhkqkfvox.f21876zyhKq);
            this.f18743jtfZsNJMlC = iArr[0] / 1000;
            this.f18744qkFVOXoBRSAaY = iArr[1] / 1000;
            UB.m18943fZsNJMl("-> fps: " + iArr[0] + "-" + iArr[1]);
            parameters.setPreviewFpsRange(iArr[0], iArr[1]);
        }
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m19806vIEcrQTnpuWeU(Camera.PreviewCallback previewCallback) {
        this.f18609DjtfZsNJMl.setPreviewCallbackWithBuffer(previewCallback);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void mo19807xb13f1487(int i, float f) throws Exception {
        String strM19804SAaYbLdH = m19804SAaYbLdH(i);
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes != null && supportedFocusModes.contains(strM19804SAaYbLdH)) {
            parameters.setFocusMode(strM19804SAaYbLdH);
            this.f18609DjtfZsNJMl.setParameters(parameters);
        } else {
            throw new Exception("unexpected focus mode " + strM19804SAaYbLdH);
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void mo19808OXoBRS(boolean z) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        parameters.setAutoExposureLock(z);
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean mo19809EcrQTnpuWeU() {
        mo19826qkFVOXoBRSAaY();
        if (this.f18738ixm >= Camera.getNumberOfCameras()) {
            this.f18738ixm = 0;
        }
        UB.m18949jtfZsNJMlC("opening camera " + this.f18738ixm);
        try {
            this.f18609DjtfZsNJMl = Camera.open(this.f18738ixm);
        } catch (Exception e) {
            this.f18609DjtfZsNJMl = null;
            UB.m18950qkFVOXoBRSAaY("Camera.open( " + this.f18738ixm + " ) error: " + e.toString());
        }
        if (this.f18609DjtfZsNJMl == null) {
            UB.m18949jtfZsNJMlC("trying default camera");
            try {
                this.f18609DjtfZsNJMl = Camera.open();
            } catch (Exception e2) {
                this.f18609DjtfZsNJMl = null;
                UB.m18950qkFVOXoBRSAaY("opening default camera failed" + e2.toString());
            }
        }
        return this.f18609DjtfZsNJMl != null;
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void mo19810RSAaY(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        if (zyhkqkfvox.f18762OXoBRSAa != 0) {
            parameters.setAutoExposureLock(true);
        }
        this.f18609DjtfZsNJMl.setParameters(parameters);
        if (oBRSAaY.m19918VOXoBRSAa(zyhkqkfvox.f18761DjtfZsNJMl)) {
            this.f18609DjtfZsNJMl.autoFocus(null);
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int mo19811lCixm(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        int i;
        if (this.f18730EcrQTnpuWeUzy) {
            UB.m18950qkFVOXoBRSAaY("error: trying to start camera while its running");
            return R.string.e_camera_open;
        }
        if (this.f18609DjtfZsNJMl == null) {
            mo19809EcrQTnpuWeU();
        }
        if (this.f18609DjtfZsNJMl == null) {
            UB.m18950qkFVOXoBRSAaY("error: trying to start with no camera");
            return R.string.e_camera_open;
        }
        try {
            m19821zyhK(ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb);
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("warn: setting preview size on camera failed:");
            UB.m18950qkFVOXoBRSAaY(e.toString());
        }
        int i2 = this.f18732RSAaYb;
        if (i2 != ecrQTnpuWeUzy.f18709ixm || (i = this.f18747oBRSAaY) != ecrQTnpuWeUzy.f18692RSAaYb) {
            UB.m18950qkFVOXoBRSAaY("error: camera does not support exact stream resolution");
            return R.string.e_camera_size;
        }
        if (ecrQTnpuWeUzy.f18693fZsNJMl == 2) {
            int i3 = ((i2 * i) * 3) / 2;
            for (int i4 = 0; i4 < f18608lCixm; i4++) {
                this.f18609DjtfZsNJMl.addCallbackBuffer(new byte[i3]);
            }
        }
        if (ecrQTnpuWeUzy.f18701lCixm) {
            try {
                Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
                parameters.setRecordingHint(true);
                this.f18609DjtfZsNJMl.setParameters(parameters);
            } catch (Exception unused) {
            }
        }
        oBRSAaY.zyhKqkFVOX[] zyhkqkfvoxArr = ecrQTnpuWeUzy.f18699XoBRSAaYbLdHgw;
        int i5 = this.f18738ixm;
        oBRSAaY.zyhKqkFVOX zyhkqkfvox = zyhkqkfvoxArr[i5];
        if (zyhkqkfvox.f18771OXoBRSAaYbL != i5) {
            String str = "camera1_" + this.f18738ixm;
            if (ecrQTnpuWeUzy.f18712zyhKqkFVOX == 0 || !ecrQTnpuWeUzy.f18703sNJMlCixm) {
                str = str + "_options";
            }
            mo19828jtfZsNJMlC(zyhkqkfvox, str, PreferenceManager.getDefaultSharedPreferences(this.f18734EcrQTnpuWeU));
        }
        UB.m18943fZsNJMl("EV: " + zyhkqkfvox.f18754RSAaY + ", " + zyhkqkfvox.f18768LdHgwGPDjtfZsNJM);
        UB.m18943fZsNJMl("Zoom: " + zyhkqkfvox.f18774hKqkFVOX + ", " + zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ + " @" + zyhkqkfvox.f18760sNJMlCixm + " ratio:" + zyhkqkfvox.f18751zyhKq);
        if (zyhkqkfvox.f18753VOXoBRSAa == 0) {
            this.f18737qkFVOXoB = null;
        } else {
            this.f18737qkFVOXoB = new String[(zyhkqkfvox.f18768LdHgwGPDjtfZsNJM - zyhkqkfvox.f18754RSAaY) + 1];
            for (int i6 = 0; i6 < this.f18737qkFVOXoB.length; i6++) {
                int i7 = zyhkqkfvox.f18754RSAaY + i6;
                StringBuilder sb = new StringBuilder();
                if (i7 > 0) {
                    sb.append('+');
                }
                sb.append(i7);
                this.f18737qkFVOXoB[i6] = sb.toString();
            }
        }
        if (zyhkqkfvox.f18770xm > 0.0f) {
            this.f18739puWeUzyhK = true;
            this.f18741YbLdHgwGPDjtfZsN = new String[2];
            Float[] fArr = new Float[2];
            this.f18731DjtfZs = fArr;
            fArr[0] = Float.valueOf(0.0f);
            this.f18741YbLdHgwGPDjtfZsN[0] = "0.0";
            this.f18731DjtfZs[1] = Float.valueOf(Math.round(zyhkqkfvox.f18770xm / 8.0f));
            this.f18741YbLdHgwGPDjtfZsN[1] = String.valueOf(this.f18731DjtfZs[1]);
        } else {
            this.f18739puWeUzyhK = false;
            this.f18741YbLdHgwGPDjtfZsN = null;
            this.f18731DjtfZs = null;
        }
        this.f18735lCixm = zyhkqkfvox.f18772VOXoBRSAaYb;
        this.f18733fZsNJMl = zyhkqkfvox.f18763sNJMlCixm;
        boolean z = zyhkqkfvox.f18761DjtfZsNJMl >= 0;
        boolean z2 = zyhkqkfvox.f18773jtfZsNJMlC >= 0;
        boolean z3 = zyhkqkfvox.f18756zyhKqkFVO >= 0;
        UB.m18949jtfZsNJMlC("Flash: " + this.f18733fZsNJMl + " Focus: " + z + " WB: " + z2 + " AB: " + z3);
        if (z3) {
            zyhkqkfvox.f18756zyhKqkFVO = ecrQTnpuWeUzy.f18706qkFVOXoB;
        }
        this.f18744qkFVOXoBRSAaY = 0;
        this.f18743jtfZsNJMlC = 0;
        Camera.Parameters parameters2 = this.f18609DjtfZsNJMl.getParameters();
        boolean z4 = ecrQTnpuWeUzy.f18711puWeUzyhK != 0;
        try {
            int iM19823MlCixm = m19823MlCixm(parameters2, ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY, z4);
            if (iM19823MlCixm < 0 && z4) {
                iM19823MlCixm = m19823MlCixm(parameters2, ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY, false);
            }
            zyhkqkfvox.f21876zyhKq = iM19823MlCixm;
        } catch (Exception e2) {
            zyhkqkfvox.f21876zyhKq = -1;
            UB.m18950qkFVOXoBRSAaY("warn: setting camera fps failed:");
            UB.m18950qkFVOXoBRSAaY(e2.toString());
        }
        try {
            this.f18609DjtfZsNJMl.setPreviewTexture(null);
            this.f18609DjtfZsNJMl.startPreview();
            this.f18730EcrQTnpuWeUzy = true;
            this.f18740zyhKqkFVOX = false;
            try {
                m19805Cixm(zyhkqkfvox);
            } catch (Exception e3) {
                UB.m18950qkFVOXoBRSAaY(e3.toString());
            }
            return 0;
        } catch (Exception e4) {
            UB.m18950qkFVOXoBRSAaY("camera start failed: " + e4.toString());
            return R.string.e_camera_start;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void mo19812eUzyhK(int i, int i2, int i3, long j) {
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void mo19813ZsNJMlCixm() {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            numberOfCameras = 1;
        }
        this.f18742zyhKq = new String[numberOfCameras];
        for (int i = 0; i < numberOfCameras; i++) {
            try {
                Camera.getCameraInfo(i, this.f18610ixm);
            } catch (Exception e) {
                UB.m18950qkFVOXoBRSAaY("Camera1 error");
                UB.m18950qkFVOXoBRSAaY(e.toString());
                this.f18610ixm.facing = 0;
            }
            String[] strArr = this.f18742zyhKq;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(" - ");
            sb.append(this.f18734EcrQTnpuWeU.getString(this.f18610ixm.facing == 0 ? R.string.back : R.string.front));
            strArr[i] = sb.toString();
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void mo19814x6428a58a(boolean z) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        parameters.setFlashMode(z ? "torch" : "off");
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void mo19815OXoBRSAa(boolean z) {
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void mo19816YbLdHgwGPDjtfZsN(long j) {
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo19817qkFVOXoB(SurfaceTexture surfaceTexture, long j) throws IOException {
        this.f18609DjtfZsNJMl.setPreviewTexture(surfaceTexture);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void mo19818sNJMlCixm(int i) {
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m19819YbLdHgwG(byte[] bArr) {
        Camera camera;
        if (!this.f18730EcrQTnpuWeUzy || (camera = this.f18609DjtfZsNJMl) == null) {
            return;
        }
        camera.addCallbackBuffer(bArr);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void mo19820YbLdHgw(int i) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        parameters.setExposureCompensation(i);
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m19821zyhK(int i, int i2) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        int i3 = i;
        int i4 = i2;
        if (i3 < i4) {
            i4 = i3;
            i3 = i4;
        }
        float f = i3 / i4;
        int i5 = 9999;
        int i6 = 9999;
        int i7 = 9999;
        int i8 = 9999;
        for (int i9 = 0; i9 < supportedPreviewSizes.size(); i9++) {
            Camera.Size size = supportedPreviewSizes.get(i9);
            UB.m18943fZsNJMl(size.width + "x" + size.height);
            if (Math.abs((size.width / size.height) - f) <= 0.001f) {
                int iM18941EcrQTnpuWeUzy = UB.m18941EcrQTnpuWeUzy(size.width, i3);
                int iM18941EcrQTnpuWeUzy2 = UB.m18941EcrQTnpuWeUzy(size.height, i4);
                if (iM18941EcrQTnpuWeUzy < i7 || (iM18941EcrQTnpuWeUzy == i7 && iM18941EcrQTnpuWeUzy2 < i8)) {
                    i7 = iM18941EcrQTnpuWeUzy;
                    i6 = i9;
                    i8 = iM18941EcrQTnpuWeUzy2;
                }
            }
        }
        if (i6 < supportedPreviewSizes.size()) {
            UB.m18943fZsNJMl("try1: camera preview = " + supportedPreviewSizes.get(i6).width + "x" + supportedPreviewSizes.get(i6).height);
            parameters.setPreviewSize(supportedPreviewSizes.get(i6).width, supportedPreviewSizes.get(i6).height);
            this.f18609DjtfZsNJMl.setParameters(parameters);
            this.f18732RSAaYb = parameters.getPreviewSize().width;
            this.f18747oBRSAaY = parameters.getPreviewSize().height;
            return;
        }
        int i10 = 9999;
        int i11 = 9999;
        for (int i12 = 0; i12 < supportedPreviewSizes.size(); i12++) {
            Camera.Size size2 = supportedPreviewSizes.get(i12);
            int iM18941EcrQTnpuWeUzy3 = UB.m18941EcrQTnpuWeUzy(size2.width, i3);
            int iM18941EcrQTnpuWeUzy4 = UB.m18941EcrQTnpuWeUzy(size2.height, i4);
            if (iM18941EcrQTnpuWeUzy3 < i10 || (iM18941EcrQTnpuWeUzy3 == i10 && iM18941EcrQTnpuWeUzy4 < i11)) {
                i5 = i12;
                i11 = iM18941EcrQTnpuWeUzy4;
                i10 = iM18941EcrQTnpuWeUzy3;
            }
        }
        if (i5 < supportedPreviewSizes.size()) {
            UB.m18943fZsNJMl("try2: camera preview = " + supportedPreviewSizes.get(i5).width + "x" + supportedPreviewSizes.get(i5).height);
            parameters.setPreviewSize(supportedPreviewSizes.get(i5).width, supportedPreviewSizes.get(i5).height);
            this.f18609DjtfZsNJMl.setParameters(parameters);
            this.f18732RSAaYb = parameters.getPreviewSize().width;
            this.f18747oBRSAaY = parameters.getPreviewSize().height;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void mo19822LdHgwGPDjtfZsNJM(oBRSAaY.zyhKqkFVOX zyhkqkfvox, int i) {
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final int m19823MlCixm(Camera.Parameters parameters, int i, boolean z) throws Exception {
        int iM18941EcrQTnpuWeUzy;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.size() == 0) {
            throw new Exception("SupportedPreviewFpsRange is Empty");
        }
        int i2 = -1;
        int i3 = 100000;
        int i4 = 0;
        for (int i5 = 0; i5 < supportedPreviewFpsRange.size(); i5++) {
            int[] iArr = supportedPreviewFpsRange.get(i5);
            UB.m18943fZsNJMl("fps: " + iArr[0] + " - " + iArr[1]);
            int iMax = Math.max(iArr[0], iArr[1]);
            if (iMax > 5000 && iMax <= 99000 && ((!z || iArr[0] == iArr[1]) && ((iM18941EcrQTnpuWeUzy = UB.m18941EcrQTnpuWeUzy(iMax, i * 1000)) < i3 || (iM18941EcrQTnpuWeUzy == i3 && iMax > i4)))) {
                i2 = i5;
                i3 = iM18941EcrQTnpuWeUzy;
                i4 = iMax;
            }
        }
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void mo19824ixm(int i, int i2, int i3) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        String strM19803Cixm = m19803Cixm(i);
        List<String> supportedWhiteBalance = parameters.getSupportedWhiteBalance();
        if (supportedWhiteBalance == null || !supportedWhiteBalance.contains(strM19803Cixm)) {
            return;
        }
        parameters.setWhiteBalance(strM19803Cixm);
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo19825xm() {
        if (this.f18730EcrQTnpuWeUzy) {
            this.f18609DjtfZsNJMl.stopPreview();
            this.f18730EcrQTnpuWeUzy = false;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo19826qkFVOXoBRSAaY() {
        if (this.f18609DjtfZsNJMl != null) {
            mo19825xm();
            this.f18609DjtfZsNJMl.release();
            this.f18609DjtfZsNJMl = null;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void mo19827VOXoBRSAaYb(float f) {
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void mo19828jtfZsNJMlC(oBRSAaY.zyhKqkFVOX zyhkqkfvox, String str, SharedPreferences sharedPreferences) {
        List<String> supportedFlashModes;
        List<String> supportedWhiteBalance;
        int i;
        List<String> supportedAntibanding;
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        zyhkqkfvox.f18771OXoBRSAaYbL = this.f18738ixm;
        super.mo19828jtfZsNJMlC(zyhkqkfvox, str, sharedPreferences);
        zyhkqkfvox.f18762OXoBRSAa = sharedPreferences.getInt(str + "_el", 0);
        zyhkqkfvox.f18772VOXoBRSAaYb = parameters.isAutoExposureLockSupported();
        zyhkqkfvox.f18760sNJMlCixm = sharedPreferences.getInt(str + "_zoom", 0);
        float maxZoom = parameters.isZoomSupported() ? parameters.getMaxZoom() : 0.0f;
        zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ = maxZoom;
        zyhkqkfvox.f18774hKqkFVOX = 0.0f;
        zyhkqkfvox.f18770xm = maxZoom - 0.0f;
        zyhkqkfvox.f18751zyhKq = false;
        zyhkqkfvox.f18766EcrQTnpuWeUz = sharedPreferences.getInt(str + "_ev", 0);
        zyhkqkfvox.f18754RSAaY = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        zyhkqkfvox.f18768LdHgwGPDjtfZsNJM = maxExposureCompensation;
        zyhkqkfvox.f18753VOXoBRSAa = maxExposureCompensation - zyhkqkfvox.f18754RSAaY;
        List<String> supportedFocusModes = null;
        try {
            supportedFlashModes = parameters.getSupportedFlashModes();
        } catch (Exception unused) {
            supportedFlashModes = null;
        }
        zyhkqkfvox.f18750OXoBRS = sharedPreferences.getInt(str + "_torch", 0);
        zyhkqkfvox.f18763sNJMlCixm = supportedFlashModes != null && supportedFlashModes.contains("torch");
        try {
            supportedWhiteBalance = parameters.getSupportedWhiteBalance();
        } catch (Exception unused2) {
            supportedWhiteBalance = null;
        }
        int i2 = -1;
        if (supportedWhiteBalance == null || supportedWhiteBalance.isEmpty() || (supportedWhiteBalance.size() == 1 && supportedWhiteBalance.get(0).equals("auto"))) {
            i = -1;
        } else {
            i = sharedPreferences.getInt(str + "_wb", 0);
        }
        zyhkqkfvox.f18773jtfZsNJMlC = i;
        if (i == 8) {
            zyhkqkfvox.f18773jtfZsNJMlC = 0;
        }
        try {
            supportedAntibanding = parameters.getSupportedAntibanding();
        } catch (Exception unused3) {
            supportedAntibanding = null;
        }
        zyhkqkfvox.f18756zyhKqkFVO = (supportedAntibanding == null || supportedAntibanding.size() < 4) ? -1 : 0;
        zyhkqkfvox.f18748lCixm = -1;
        try {
            supportedFocusModes = parameters.getSupportedFocusModes();
        } catch (Exception unused4) {
        }
        zyhkqkfvox.f18765ixm = 0.0f;
        zyhkqkfvox.f18757lCixm = 0.0f;
        if (supportedFocusModes != null && !supportedFocusModes.isEmpty() && (supportedFocusModes.size() != 1 || !supportedFocusModes.get(0).equals("fixed"))) {
            i2 = sharedPreferences.getInt(str + "_focusMode", 2);
        }
        zyhkqkfvox.f18761DjtfZsNJMl = i2;
        if (i2 == 4) {
            zyhkqkfvox.f18761DjtfZsNJMl = 0;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void mo19829Cixm(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        Camera.Parameters parameters = this.f18609DjtfZsNJMl.getParameters();
        parameters.setZoom((int) zyhkqkfvox.f18760sNJMlCixm);
        this.f18609DjtfZsNJMl.setParameters(parameters);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void mo19830tfZsNJMlCixm() {
        try {
            this.f18609DjtfZsNJMl.cancelAutoFocus();
            this.f18609DjtfZsNJMl.autoFocus(null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static String m19803Cixm(int i) {
        switch (i) {
            case 1:
                return "incandescent";
            case 2:
                return "warm-fluorescent";
            case 3:
                return "twilight";
            case 4:
                return "fluorescent";
            case 5:
                return "daylight";
            case 6:
                return "cloudy-daylight";
            case 7:
                return xcsxTCsNzokgj.PUuIxnduB;
            default:
                return "auto";
        }
    }
}
