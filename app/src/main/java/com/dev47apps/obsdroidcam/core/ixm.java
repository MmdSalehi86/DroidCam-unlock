package com.dev47apps.obsdroidcam.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.RggbChannelVector;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import android.widget.Toast;
import com.dev47apps.obsdroidcam.AbstractC1961EcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.AbstractC2258Cixm;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class ixm extends oBRSAaY {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int f18621EcrQTnpuWeU = 409;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static int f18622ZsNJMlCixm = 408;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Rect f18623lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Rational f18624VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Rational f18625RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final CameraCaptureSession.StateCallback f18626zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public CameraCharacteristics f18627lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public CaptureRequest.Builder f18628sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final CameraManager f18629DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public CameraDevice f18630ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f18631EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ColorSpaceTransform f18632LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final LinkedList f18633AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public CameraCaptureSession f18634xm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final CameraDevice.StateCallback f18635jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f18636hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends CameraCaptureSession.StateCallback {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            ixm.m19857jtfZsNJMl("camera session closed " + cameraCaptureSession.getDevice().getId());
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            ixm.m19848x30d4d93a("camera session failed " + cameraCaptureSession.getDevice().getId());
            ixm.this.f18746zyhKqkFVOX.sendEmptyMessage(4);
            Toast.makeText(ixm.this.f18734EcrQTnpuWeU, R.string.e_camera_start, 0).show();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            if (ixm.this.f18630ixm == null) {
                ixm.m19848x30d4d93a("camera missing for session!");
                ixm.this.f18746zyhKqkFVOX.sendEmptyMessage(4);
                return;
            }
            ixm.m19857jtfZsNJMl("starting session " + cameraCaptureSession.getDevice().getId());
            ixm.this.f18634xm = cameraCaptureSession;
            try {
                ixm.this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_MODE, 1);
                ixm.this.f18634xm.setRepeatingRequest(ixm.this.f18628sNJMlCixm.build(), null, ixm.this.f18745OXoBRSAaYbL);
                ixm ixmVar = ixm.this;
                ixmVar.f18730EcrQTnpuWeUzy = true;
                ixmVar.f18740zyhKqkFVOX = false;
                ixm.m19857jtfZsNJMl("preview started");
            } catch (Exception e) {
                ixm.m19848x30d4d93a("error starting capture session");
                ixm.m19848x30d4d93a(e.toString());
                ixm.this.f18746zyhKqkFVOX.sendEmptyMessage(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends CameraCaptureSession.CaptureCallback {
        public RSAaYb() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            m19867zyhKqkFVOX();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            m19867zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m19867zyhKqkFVOX() {
            try {
                ixm.this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                ixm.this.f18634xm.setRepeatingRequest(ixm.this.f18628sNJMlCixm.build(), null, ixm.this.f18745OXoBRSAaYbL);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name and collision with other inner class name */
    public class C0044ixm extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ int f18639EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ oBRSAaY.zyhKqkFVOX f18641zyhKqkFVOX;

        public C0044ixm(oBRSAaY.zyhKqkFVOX zyhkqkfvox, int i) {
            this.f18641zyhKqkFVOX = zyhkqkfvox;
            this.f18639EcrQTnpuWeUzy = i;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
            if (num != null) {
                this.f18641zyhKqkFVOX.f21875YbLdHgwGPDjtfZsN = num.intValue();
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
            if (l != null) {
                this.f18641zyhKqkFVOX.f21877jtfZsNJMlC = l.longValue();
            }
            int i = this.f18639EcrQTnpuWeUzy;
            if (i != 0) {
                ixm.this.f18746zyhKqkFVOX.sendEmptyMessage(i);
            }
            ixm.m19857jtfZsNJMl("captureAE_Params: ISO=" + num + " SS=" + l);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends CameraDevice.StateCallback {
        public zyhKqkFVOX() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            ixm.m19857jtfZsNJMl("closed camera " + cameraDevice.getId());
            synchronized (ixm.this.f18636hKqkFVOX) {
                ixm.this.f18636hKqkFVOX.notifyAll();
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            ixm.m19857jtfZsNJMl("camera " + cameraDevice.getId() + " disconnected");
            ixm.this.f18746zyhKqkFVOX.sendEmptyMessage(4);
            Toast.makeText(ixm.this.f18734EcrQTnpuWeU, R.string.e_camera_open, 0).show();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            ixm.m19848x30d4d93a("camera " + cameraDevice.getId() + " error " + i + ": " + m19868zyhKqkFVOX(i));
            onDisconnected(cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            ixm.m19857jtfZsNJMl("opened camera " + cameraDevice.getId());
            ixm.this.f18630ixm = cameraDevice;
            synchronized (ixm.this.f18636hKqkFVOX) {
                ixm.this.f18636hKqkFVOX.notifyAll();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m19868zyhKqkFVOX(int i) {
            if (i == 1) {
                return "Camera in use";
            }
            if (i == 2) {
                return "Maximum cameras in use";
            }
            if (i == 3) {
                return "Device policy / Camera disabled";
            }
            if (i != 4) {
                return i != 5 ? "Unknown error" : "Service failure";
            }
            return "Device failure";
        }
    }

    public ixm(Context context) {
        super(context);
        this.f18630ixm = null;
        this.f18627lCixm = null;
        this.f18634xm = null;
        this.f18628sNJMlCixm = null;
        this.f18633AaYbLdHgwGPDjtfZ = new LinkedList();
        this.f18636hKqkFVOX = new Object();
        this.f18631EcrQTnpuWeUz = false;
        Rational rational = new Rational(0, 1);
        this.f18624VOXoBRSAa = rational;
        Rational rational2 = new Rational(1, 1);
        this.f18625RSAaY = rational2;
        this.f18632LdHgwGPDjtfZsNJM = new ColorSpaceTransform(new Rational[]{rational2, rational, rational, rational, rational2, rational, rational, rational, rational2});
        this.f18635jtfZsNJMlC = new zyhKqkFVOX();
        this.f18626zyhKqkFVO = new EcrQTnpuWeUzy();
        this.f18623lCixm = new Rect();
        this.f18629DjtfZsNJMl = (CameraManager) context.getSystemService("camera");
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static int m19846RSAaYbLdHg(int i) {
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 3 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static void m19848x30d4d93a(String str) {
        Log.e("DOBS-CAMERA2", str);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static int m19850AaYbLdH(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return f18621EcrQTnpuWeU;
        }
        if (i != 4) {
            return 1;
        }
        return f18622ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static int m19854sNJMlC(int i) {
        switch (i) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 7;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 8;
            default:
                return 1;
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static int m19856oBRSAaYb(int i) {
        if (i != 1) {
            return i != 3 ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static void m19857jtfZsNJMl(String str) {
        Log.i("DOBS-CAMERA2", str);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m19858vIEcrQTnpuWeU() {
        CameraCaptureSession cameraCaptureSession = this.f18634xm;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
                this.f18730EcrQTnpuWeUzy = false;
                this.f18740zyhKqkFVOX = true;
            } catch (Exception e) {
                m19848x30d4d93a("pause failed: " + e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final int m19859hKqkFVOXoB(Size[] sizeArr, int i, int i2) {
        int length = sizeArr.length + 1;
        int i3 = 524288;
        int i4 = 524288;
        for (int i5 = 0; i5 < sizeArr.length; i5++) {
            Size size = sizeArr[i5];
            if (size.getWidth() == (size.getHeight() * i) / i2) {
                int iM18941EcrQTnpuWeUzy = UB.m18941EcrQTnpuWeUzy(size.getWidth(), i);
                int iM18941EcrQTnpuWeUzy2 = UB.m18941EcrQTnpuWeUzy(size.getHeight(), i2);
                if (iM18941EcrQTnpuWeUzy < i3 || (iM18941EcrQTnpuWeUzy == i3 && iM18941EcrQTnpuWeUzy2 < i4)) {
                    length = i5;
                    i4 = iM18941EcrQTnpuWeUzy2;
                    i3 = iM18941EcrQTnpuWeUzy;
                }
            }
        }
        if (length < sizeArr.length) {
            return length;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m19860fZsNJMlCixm(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        float f = zyhkqkfvox.f18760sNJMlCixm;
        int iWidth = zyhkqkfvox.f21874zyhKqkFVOX.width() / 2;
        int iHeight = zyhkqkfvox.f21874zyhKqkFVOX.height() / 2;
        int iWidth2 = (int) ((zyhkqkfvox.f21874zyhKqkFVOX.width() * 0.5f) / f);
        int iHeight2 = (int) ((zyhkqkfvox.f21874zyhKqkFVOX.height() * 0.5f) / f);
        this.f18623lCixm.set(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final int m19861EcrQTnpuW(Range[] rangeArr, int i, boolean z) {
        int iM18941EcrQTnpuWeUzy;
        int i2 = -1;
        int i3 = 100000;
        int i4 = 0;
        for (int i5 = 0; i5 < rangeArr.length; i5++) {
            Range range = rangeArr[i5];
            m19857jtfZsNJMl("AE FPS: " + range.getLower() + " - " + range.getUpper());
            int iIntValue = ((Integer) range.getUpper()).intValue();
            if ((!z || ((Integer) range.getLower()).intValue() == iIntValue) && ((iM18941EcrQTnpuWeUzy = UB.m18941EcrQTnpuWeUzy(iIntValue, i)) < i3 || (iM18941EcrQTnpuWeUzy == i3 && iIntValue > i4))) {
                i2 = i5;
                i3 = iM18941EcrQTnpuWeUzy;
                i4 = iIntValue;
            }
        }
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public void mo19807xb13f1487(int i, float f) throws CameraAccessException {
        int iM19850AaYbLdH = m19850AaYbLdH(i);
        if (iM19850AaYbLdH == f18621EcrQTnpuWeU) {
            mo19827VOXoBRSAaYb(0.0f);
        } else {
            if (iM19850AaYbLdH == f18622ZsNJMlCixm) {
                mo19827VOXoBRSAaYb(f);
                return;
            }
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(iM19850AaYbLdH));
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo19808OXoBRS(boolean z) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.valueOf(z));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public boolean mo19809EcrQTnpuWeU() {
        m19857jtfZsNJMl("openCamera()...");
        mo19826qkFVOXoBRSAaY();
        try {
            String[] cameraIdList = this.f18629DjtfZsNJMl.getCameraIdList();
            if (this.f18738ixm >= cameraIdList.length) {
                this.f18738ixm = 0;
            }
            this.f18627lCixm = this.f18629DjtfZsNJMl.getCameraCharacteristics(cameraIdList[this.f18738ixm]);
            m19857jtfZsNJMl("opening camera " + this.f18738ixm);
            this.f18629DjtfZsNJMl.openCamera(cameraIdList[this.f18738ixm], this.f18635jtfZsNJMlC, this.f18745OXoBRSAaYbL);
            synchronized (this.f18636hKqkFVOX) {
                try {
                    this.f18636hKqkFVOX.wait(320L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return this.f18630ixm != null;
        } catch (Exception e) {
            m19848x30d4d93a("Error opening camera: " + this.f18738ixm);
            m19848x30d4d93a(e.toString());
            mo19826qkFVOXoBRSAaY();
            return false;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public void mo19810RSAaY(oBRSAaY.zyhKqkFVOX zyhkqkfvox) throws CameraAccessException {
        if (zyhkqkfvox.f18762OXoBRSAa != 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE);
        }
        if (zyhkqkfvox.f18767YbLdHgw != 0 && zyhkqkfvox.f18773jtfZsNJMlC == 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_LOCK, Boolean.TRUE);
        }
        if (oBRSAaY.m19918VOXoBRSAa(zyhkqkfvox.f18761DjtfZsNJMl)) {
            mo19830tfZsNJMlCixm();
        } else {
            this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m19862kFVOXoBRSAaY(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        int i;
        int i2;
        int i3;
        if (zyhkqkfvox.f18760sNJMlCixm > 0.0f) {
            m19866JMlC(zyhkqkfvox);
        }
        int i4 = zyhkqkfvox.f18748lCixm;
        if (i4 > 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(m19856oBRSAaYb(i4)));
        }
        int i5 = zyhkqkfvox.f18756zyhKqkFVO;
        if (i5 >= 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, Integer.valueOf(m19846RSAaYbLdHg(i5)));
        }
        int i6 = zyhkqkfvox.f18773jtfZsNJMlC;
        if (i6 >= 0) {
            if (i6 == 8 && ((i2 = zyhkqkfvox.f18759ZsNJMlCixm) < (i3 = zyhkqkfvox.f18764Cixm) || i2 > zyhkqkfvox.f18755XoBRSAaYbLdHgw)) {
                zyhkqkfvox.f18773jtfZsNJMlC = 0;
                zyhkqkfvox.f18759ZsNJMlCixm = i3 + ((zyhkqkfvox.f18755XoBRSAaYbLdHgw - i3) >> 1);
            }
            int i7 = zyhkqkfvox.f18773jtfZsNJMlC;
            if (i7 == 8) {
                m19863xm(zyhkqkfvox.f18759ZsNJMlCixm, zyhkqkfvox.f18752EcrQTnpuWeU);
            } else {
                this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(m19854sNJMlC(i7)));
            }
        }
        if (zyhkqkfvox.f18761DjtfZsNJMl >= 0) {
            CaptureRequest.Builder builder = this.f18628sNJMlCixm;
            CaptureRequest.Key key = CaptureRequest.LENS_FOCUS_DISTANCE;
            builder.set(key, Float.valueOf(0.0f));
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            int iM19850AaYbLdH = m19850AaYbLdH(zyhkqkfvox.f18761DjtfZsNJMl);
            if (iM19850AaYbLdH == f18621EcrQTnpuWeU) {
                this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_MODE, 0);
            } else if (iM19850AaYbLdH == f18622ZsNJMlCixm) {
                this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_MODE, 0);
                this.f18628sNJMlCixm.set(key, Float.valueOf(zyhkqkfvox.f18765ixm));
            } else {
                this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(iM19850AaYbLdH));
            }
        }
        int i8 = zyhkqkfvox.f18766EcrQTnpuWeUz;
        if (i8 != 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i8));
        }
        if (zyhkqkfvox.f21873puWeUzyhK != 0) {
            long j = zyhkqkfvox.f21877jtfZsNJMlC;
            if (j > 0) {
                this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j));
            } else {
                zyhkqkfvox.f21873puWeUzyhK = 0;
            }
        } else {
            zyhkqkfvox.f21873puWeUzyhK = 0;
        }
        if (zyhkqkfvox.f21869lCixm == 0 || (i = zyhkqkfvox.f21875YbLdHgwGPDjtfZsN) <= 0) {
            zyhkqkfvox.f21869lCixm = 0;
        } else {
            this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i));
        }
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(!zyhkqkfvox.m19948EcrQTnpuWeU() ? 1 : 0));
        if (zyhkqkfvox.f18750OXoBRS == 0 || !this.f18733fZsNJMl) {
            this.f18628sNJMlCixm.set(CaptureRequest.FLASH_MODE, 0);
        } else {
            this.f18628sNJMlCixm.set(CaptureRequest.FLASH_MODE, 2);
        }
        if (zyhkqkfvox.f21876zyhKq >= 0) {
            Range range = ((Range[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES))[zyhkqkfvox.f21876zyhKq];
            this.f18743jtfZsNJMlC = ((Integer) range.getLower()).intValue();
            this.f18744qkFVOXoBRSAaY = ((Integer) range.getUpper()).intValue();
            m19857jtfZsNJMl("AE FPS -> " + this.f18743jtfZsNJMlC + " - " + this.f18744qkFVOXoBRSAaY);
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
        int i9 = zyhkqkfvox.f21870RSAaYbLdHgwGP;
        if (i9 <= 0 || i9 >= 128) {
            return;
        }
        long j2 = 1000000000 / ((long) i9);
        m19857jtfZsNJMl("Frame Duration -> " + j2 + " (" + zyhkqkfvox.f21870RSAaYbLdHgwGP + " FPS)");
        this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_FRAME_DURATION, Long.valueOf(j2));
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public int mo19811lCixm(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        if (this.f18730EcrQTnpuWeUzy || this.f18634xm != null) {
            m19848x30d4d93a("error: trying to start camera while session exists. running:" + this.f18730EcrQTnpuWeUzy);
            return R.string.e_camera_open;
        }
        if (this.f18628sNJMlCixm != null) {
            m19848x30d4d93a("error: trying to start camera with existing capture request");
            return R.string.e_camera_open;
        }
        if (this.f18630ixm == null) {
            mo19809EcrQTnpuWeU();
        }
        if (this.f18630ixm == null) {
            m19848x30d4d93a("error: trying to start with no camera");
            return R.string.e_camera_open;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f18627lCixm.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            m19848x30d4d93a("error getting camera configuration info");
            return R.string.e_camera_config;
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        if (outputSizes == null) {
            m19848x30d4d93a("error getting camera output sizes");
            return R.string.e_camera_config;
        }
        for (Size size : outputSizes) {
            m19857jtfZsNJMl(size.getWidth() + "x" + size.getHeight());
        }
        int iM19859hKqkFVOXoB = m19859hKqkFVOXoB(outputSizes, ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb);
        if (iM19859hKqkFVOXoB >= 0) {
            this.f18732RSAaYb = outputSizes[iM19859hKqkFVOXoB].getWidth();
            this.f18747oBRSAaY = outputSizes[iM19859hKqkFVOXoB].getHeight();
        } else {
            this.f18732RSAaYb = 0;
            this.f18747oBRSAaY = 0;
        }
        m19857jtfZsNJMl("-> " + this.f18732RSAaYb + "x" + this.f18747oBRSAaY);
        if (this.f18732RSAaYb != ecrQTnpuWeUzy.f18709ixm || this.f18747oBRSAaY != ecrQTnpuWeUzy.f18692RSAaYb) {
            m19848x30d4d93a("error: camera does not support exact stream resolution");
            return R.string.e_camera_size;
        }
        oBRSAaY.zyhKqkFVOX[] zyhkqkfvoxArr = ecrQTnpuWeUzy.f18699XoBRSAaYbLdHgw;
        int i = this.f18738ixm;
        oBRSAaY.zyhKqkFVOX zyhkqkfvox = zyhkqkfvoxArr[i];
        if (zyhkqkfvox.f18771OXoBRSAaYbL != i) {
            String str = "camera1_" + this.f18738ixm;
            if (ecrQTnpuWeUzy.f18712zyhKqkFVOX == 0 || !ecrQTnpuWeUzy.f18703sNJMlCixm) {
                str = str + "_options";
            }
            mo19828jtfZsNJMlC(zyhkqkfvox, str, PreferenceManager.getDefaultSharedPreferences(this.f18734EcrQTnpuWeU));
        }
        m19857jtfZsNJMl("EV: " + zyhkqkfvox.f18754RSAaY + ", " + zyhkqkfvox.f18768LdHgwGPDjtfZsNJM + " Locked=" + zyhkqkfvox.f18762OXoBRSAa);
        m19857jtfZsNJMl("SS: " + zyhkqkfvox.f21867RSAaYb + ", " + zyhkqkfvox.f21879oBRSAaY + " Locked=" + zyhkqkfvox.f21873puWeUzyhK);
        m19857jtfZsNJMl("ISO: " + zyhkqkfvox.f21866DjtfZs + ", " + zyhkqkfvox.f21871qkFVOXoB + " Locked=" + zyhkqkfvox.f21869lCixm);
        m19857jtfZsNJMl("Zoom: " + zyhkqkfvox.f18774hKqkFVOX + ", " + zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ + " @" + zyhkqkfvox.f18760sNJMlCixm + " ratio:" + zyhkqkfvox.f18751zyhKq);
        if (zyhkqkfvox.f18753VOXoBRSAa == 0) {
            this.f18737qkFVOXoB = null;
        } else {
            this.f18737qkFVOXoB = new String[(zyhkqkfvox.f18768LdHgwGPDjtfZsNJM - zyhkqkfvox.f18754RSAaY) + 1];
            for (int i2 = 0; i2 < this.f18737qkFVOXoB.length; i2++) {
                int i3 = zyhkqkfvox.f18754RSAaY + i2;
                StringBuilder sb = new StringBuilder();
                if (i3 > 0) {
                    sb.append('+');
                }
                sb.append(i3);
                this.f18737qkFVOXoB[i2] = sb.toString();
            }
        }
        if (zyhkqkfvox.f18770xm > 0.0f) {
            this.f18739puWeUzyhK = true;
            int i4 = zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ >= 2.0f ? 2 : 1;
            this.f18741YbLdHgwGPDjtfZsN = new String[i4];
            this.f18731DjtfZs = new Float[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                this.f18741YbLdHgwGPDjtfZsN[i5] = i6 + ".0";
                this.f18731DjtfZs[i5] = Float.valueOf((float) i6);
                i5 = i6;
            }
        } else {
            this.f18739puWeUzyhK = false;
            this.f18741YbLdHgwGPDjtfZsN = null;
            this.f18731DjtfZs = null;
        }
        this.f18631EcrQTnpuWeUz = zyhkqkfvox.f18749xb13f1487;
        this.f18735lCixm = zyhkqkfvox.f18772VOXoBRSAaYb;
        this.f18733fZsNJMl = zyhkqkfvox.f18763sNJMlCixm;
        boolean z = zyhkqkfvox.f18761DjtfZsNJMl >= 0;
        boolean z2 = zyhkqkfvox.f18773jtfZsNJMlC >= 0;
        boolean z3 = zyhkqkfvox.f18756zyhKqkFVO >= 0;
        m19857jtfZsNJMl("WB: " + zyhkqkfvox.f18764Cixm + ", " + zyhkqkfvox.f18755XoBRSAaYbLdHgw + " CCT:" + this.f18631EcrQTnpuWeUz);
        m19857jtfZsNJMl("Flash: " + this.f18733fZsNJMl + " Focus: " + z + " WB: " + z2 + " AB: " + z3);
        if (z3) {
            zyhkqkfvox.f18756zyhKqkFVO = ecrQTnpuWeUzy.f18706qkFVOXoB;
        }
        if (zyhkqkfvox.f18748lCixm >= 0) {
            zyhkqkfvox.f18748lCixm = ecrQTnpuWeUzy.f18715zyhKq;
        }
        this.f18744qkFVOXoBRSAaY = 0;
        this.f18743jtfZsNJMlC = 0;
        Range[] rangeArr = (Range[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        boolean z4 = ecrQTnpuWeUzy.f18711puWeUzyhK != 0;
        if (rangeArr == null || rangeArr.length == 0) {
            zyhkqkfvox.f21876zyhKq = -1;
            zyhkqkfvox.f21870RSAaYbLdHgwGP = -1;
        } else {
            int iM19861EcrQTnpuW = m19861EcrQTnpuW(rangeArr, ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY, z4);
            if (iM19861EcrQTnpuW < 0 && z4) {
                iM19861EcrQTnpuW = m19861EcrQTnpuW(rangeArr, ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY, false);
            }
            zyhkqkfvox.f21876zyhKq = iM19861EcrQTnpuW;
            zyhkqkfvox.f21870RSAaYbLdHgwGP = ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY;
        }
        this.f18633AaYbLdHgwGPDjtfZ.clear();
        try {
            this.f18628sNJMlCixm = this.f18630ixm.createCaptureRequest(3);
            try {
                m19862kFVOXoBRSAaY(zyhkqkfvox);
            } catch (Exception e) {
                m19848x30d4d93a(e.toString());
            }
            if (ecrQTnpuWeUzy.f18718xm) {
                try {
                    this.f18628sNJMlCixm.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                    this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                } catch (Exception e2) {
                    m19848x30d4d93a("eis/ois failed");
                    m19848x30d4d93a(e2.toString());
                }
            }
            return 0;
        } catch (Exception e3) {
            m19848x30d4d93a("camera start failed");
            m19848x30d4d93a(e3.toString());
            return R.string.e_camera_start;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public void mo19812eUzyhK(int i, int i2, int i3, long j) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
        if (i3 == 0 && i == 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
            return;
        }
        if (i != 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i2));
        }
        if (i3 != 0) {
            this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j));
        }
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_MODE, 0);
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public void mo19813ZsNJMlCixm() {
        try {
            String[] cameraIdList = this.f18629DjtfZsNJMl.getCameraIdList();
            int length = cameraIdList.length;
            this.f18742zyhKq = new String[length];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = R.string.other;
                try {
                    CameraCharacteristics cameraCharacteristics = this.f18629DjtfZsNJMl.getCameraCharacteristics(cameraIdList[i2]);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                    if (iArr != null && iArr.length != 0) {
                        if (num != null && num.intValue() == 0) {
                            i3 = R.string.front;
                        }
                        if (num != null && num.intValue() == 1) {
                            i3 = R.string.back;
                        }
                        for (int i4 : iArr) {
                            if (Build.VERSION.SDK_INT >= 33 && i4 == 18) {
                                DynamicRangeProfiles dynamicRangeProfilesM25412zyhKqkFVOX = AbstractC2258Cixm.m25412zyhKqkFVOX(cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
                                if (dynamicRangeProfilesM25412zyhKqkFVOX != null && dynamicRangeProfilesM25412zyhKqkFVOX.getSupportedProfiles().contains(2L)) {
                                    UB.m18949jtfZsNJMlC("found HDR support on camera", Integer.valueOf(i2));
                                    i++;
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                            }
                        }
                        this.f18742zyhKq[i2] = i2 + " - " + this.f18734EcrQTnpuWeU.getString(i3);
                    }
                } catch (Exception e) {
                    m19848x30d4d93a("camera lens query failed");
                    m19848x30d4d93a(e.toString());
                }
            }
            if (i == length) {
                this.f18736RSAaYbLdHgwGP = true;
            }
        } catch (Exception e2) {
            m19848x30d4d93a("getCameraIdList failed");
            m19848x30d4d93a(e2.toString());
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo19814x6428a58a(boolean z) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.FLASH_MODE, Integer.valueOf(z ? 2 : 0));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public void mo19815OXoBRSAa(boolean z) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_LOCK, Boolean.valueOf(z));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo19816YbLdHgwGPDjtfZsN(long j) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo19817qkFVOXoB(SurfaceTexture surfaceTexture, long j) throws CameraAccessException {
        m19857jtfZsNJMl("got capture surface - create session");
        m19864YbLdHgwG(new Surface(surfaceTexture));
        if (Build.VERSION.SDK_INT < 33 || j == 1) {
            this.f18630ixm.createCaptureSession(this.f18633AaYbLdHgwGPDjtfZ, this.f18626zyhKqkFVO, this.f18745OXoBRSAaYbL);
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f18633AaYbLdHgwGPDjtfZ.iterator();
        while (it.hasNext()) {
            OutputConfiguration outputConfigurationM24252zyhKqkFVOX = AbstractC1961EcrQTnpuWeUzy.m24252zyhKqkFVOX((Surface) it.next());
            outputConfigurationM24252zyhKqkFVOX.setDynamicRangeProfile(j);
            linkedList.add(outputConfigurationM24252zyhKqkFVOX);
        }
        this.f18630ixm.createCaptureSessionByOutputConfigurations(linkedList, this.f18626zyhKqkFVO, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public void mo19818sNJMlCixm(int i) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public void m19863xm(int i, int i2) {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_MODE, 0);
        if (Build.VERSION.SDK_INT >= 36 && this.f18631EcrQTnpuWeUz) {
            this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_MODE, 3);
            this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_COLOR_TEMPERATURE, Integer.valueOf(i));
            return;
        }
        float f = ((i - 2000) * 100) / 6000;
        RggbChannelVector rggbChannelVector = new RggbChannelVector((0.0208333f * f) + 0.635f, 1.0f, 1.0f, (f * (-0.0287829f)) + 3.7420394f);
        this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_MODE, 0);
        this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_TRANSFORM, this.f18632LdHgwGPDjtfZsNJM);
        this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_GAINS, rggbChannelVector);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m19864YbLdHgwG(Surface surface) {
        if (this.f18628sNJMlCixm == null || this.f18730EcrQTnpuWeUzy) {
            return;
        }
        this.f18633AaYbLdHgwGPDjtfZ.add(surface);
        this.f18628sNJMlCixm.addTarget(surface);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final int m19865qkFVOXoB(int i) {
        int[] iArr = (int[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 1;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return 1;
            }
        }
        m19848x30d4d93a("Requested WB mode is not supported");
        return 0;
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public void mo19820YbLdHgw(int i) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public void mo19822LdHgwGPDjtfZsNJM(oBRSAaY.zyhKqkFVOX zyhkqkfvox, int i) throws CameraAccessException {
        this.f18634xm.capture(this.f18628sNJMlCixm.build(), new C0044ixm(zyhkqkfvox, i), this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public void mo19824ixm(int i, int i2, int i3) throws CameraAccessException {
        if (i != 8) {
            int iM19854sNJMlC = m19854sNJMlC(i);
            if (m19865qkFVOXoB(iM19854sNJMlC) == 0) {
                return;
            }
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_LOCK, Boolean.FALSE);
            this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_MODE, 1);
            this.f18628sNJMlCixm.set(CaptureRequest.COLOR_CORRECTION_ABERRATION_MODE, 1);
            this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(iM19854sNJMlC));
        } else if (m19865qkFVOXoB(0) == 0) {
            return;
        } else {
            m19863xm(i2, i3);
        }
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo19825xm() {
        m19858vIEcrQTnpuWeU();
        this.f18634xm = null;
        this.f18628sNJMlCixm = null;
        this.f18730EcrQTnpuWeUzy = false;
        this.f18633AaYbLdHgwGPDjtfZ.clear();
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo19826qkFVOXoBRSAaY() {
        mo19825xm();
        final CameraDevice cameraDevice = this.f18630ixm;
        if (cameraDevice != null) {
            try {
                Handler handler = this.f18745OXoBRSAaYbL;
                Objects.requireNonNull(cameraDevice);
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㷀Ëⶔë㩅ᬍዡዊᚙᑒ㳌ዿⰇὮᐪ㡫ᐷ㛤㼃Ⅶ㨤ᶴ㖿ἱὟ㪸ⅱⱪク㯯ẵ
                    @Override // java.lang.Runnable
                    public final void run() {
                        cameraDevice.close();
                    }
                });
                synchronized (this.f18636hKqkFVOX) {
                    try {
                        this.f18636hKqkFVOX.wait(320L);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                m19848x30d4d93a("close failed");
                m19848x30d4d93a(e.toString());
            }
            this.f18630ixm = null;
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m19866JMlC(oBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        if (Build.VERSION.SDK_INT < 30 || !zyhkqkfvox.f18751zyhKq) {
            m19860fZsNJMlCixm(zyhkqkfvox);
            this.f18628sNJMlCixm.set(CaptureRequest.SCALER_CROP_REGION, this.f18623lCixm);
            return;
        }
        float f = zyhkqkfvox.f18760sNJMlCixm;
        if (f > 0.95f && f < 1.05f) {
            f = 1.0f;
        }
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f));
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public void mo19827VOXoBRSAaYb(float f) throws CameraAccessException {
        this.f18628sNJMlCixm.set(CaptureRequest.CONTROL_AF_MODE, 0);
        this.f18628sNJMlCixm.set(CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(f));
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public void mo19829Cixm(oBRSAaY.zyhKqkFVOX zyhkqkfvox) throws CameraAccessException {
        m19866JMlC(zyhkqkfvox);
        this.f18634xm.setRepeatingRequest(this.f18628sNJMlCixm.build(), null, this.f18745OXoBRSAaYbL);
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo19830tfZsNJMlCixm() {
        try {
            CaptureRequest.Builder builder = this.f18628sNJMlCixm;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
            Integer num = (Integer) builder.get(key);
            if (num == null || num.intValue() != 0) {
                return;
            }
            this.f18634xm.stopRepeating();
            this.f18628sNJMlCixm.set(key, 1);
            this.f18634xm.capture(this.f18628sNJMlCixm.build(), new RSAaYb(), this.f18745OXoBRSAaYbL);
        } catch (Exception unused) {
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.oBRSAaY
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo19828jtfZsNJMlC(oBRSAaY.zyhKqkFVOX zyhkqkfvox, String str, SharedPreferences sharedPreferences) {
        Boolean bool;
        Float f;
        int[] iArr;
        Boolean bool2;
        int[] iArr2;
        int i;
        int[] iArr3;
        int[] iArr4;
        Float f2;
        zyhkqkfvox.f18771OXoBRSAaYbL = this.f18738ixm;
        super.mo19828jtfZsNJMlC(zyhkqkfvox, str, sharedPreferences);
        int[] iArr5 = null;
        try {
            bool = (Boolean) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
        } catch (Exception unused) {
            bool = null;
        }
        zyhkqkfvox.f18772VOXoBRSAaYb = bool != null && bool.booleanValue();
        zyhkqkfvox.f18762OXoBRSAa = sharedPreferences.getInt(str + "_el", 0);
        zyhkqkfvox.f18760sNJMlCixm = sharedPreferences.getFloat(str + "_zoomF", 1.0f);
        zyhkqkfvox.f18774hKqkFVOX = 1.0f;
        try {
            Range range = Build.VERSION.SDK_INT >= 30 ? (Range) this.f18627lCixm.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE) : null;
            if (range == null) {
                f = (Float) this.f18627lCixm.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                zyhkqkfvox.f18751zyhKq = false;
            } else {
                Float f3 = (Float) range.getUpper();
                zyhkqkfvox.f18774hKqkFVOX = ((float) Math.ceil(((Float) range.getLower()).floatValue() * 10.0f)) / 10.0f;
                zyhkqkfvox.f18751zyhKq = true;
                f = f3;
            }
            zyhkqkfvox.f21874zyhKqkFVOX = (Rect) this.f18627lCixm.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        } catch (Exception unused2) {
            zyhkqkfvox.f21874zyhKqkFVOX = null;
            f = null;
        }
        if (zyhkqkfvox.f21874zyhKqkFVOX == null || f == null || f.floatValue() <= zyhkqkfvox.f18774hKqkFVOX) {
            zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ = 0.0f;
            zyhkqkfvox.f18770xm = 0.0f;
        } else {
            float fFloor = ((float) Math.floor(f.floatValue() * 10.0f)) / 10.0f;
            zyhkqkfvox.f18769AaYbLdHgwGPDjtfZ = fFloor;
            zyhkqkfvox.f18770xm = fFloor - zyhkqkfvox.f18774hKqkFVOX;
        }
        zyhkqkfvox.f18766EcrQTnpuWeUz = sharedPreferences.getInt(str + "_ev", 0);
        Range range2 = (Range) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        if (range2 == null) {
            zyhkqkfvox.f18754RSAaY = 0;
            zyhkqkfvox.f18768LdHgwGPDjtfZsNJM = 0;
            zyhkqkfvox.f18753VOXoBRSAa = 0;
        } else {
            zyhkqkfvox.f18754RSAaY = ((Integer) range2.getLower()).intValue();
            int iIntValue = ((Integer) range2.getUpper()).intValue();
            zyhkqkfvox.f18768LdHgwGPDjtfZsNJM = iIntValue;
            zyhkqkfvox.f18753VOXoBRSAa = iIntValue - zyhkqkfvox.f18754RSAaY;
        }
        Range range3 = (Range) this.f18627lCixm.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
        Range range4 = (Range) this.f18627lCixm.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
        try {
            iArr = (int[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        } catch (Exception unused3) {
            iArr = null;
        }
        if (iArr != null && iArr.length > 1 && range3 != null && range4 != null && sharedPreferences.getBoolean(MQgzfL.PVRbVsjemG, false)) {
            zyhkqkfvox.f21867RSAaYb = ((Long) range4.getLower()).longValue();
            long jLongValue = ((Long) range4.getUpper()).longValue();
            zyhkqkfvox.f21879oBRSAaY = jLongValue;
            zyhkqkfvox.f21878qkFVOXoBRSAaY = jLongValue - zyhkqkfvox.f21867RSAaYb;
            zyhkqkfvox.f21877jtfZsNJMlC = sharedPreferences.getLong(str + "_ss_ns", 0L);
            zyhkqkfvox.f21873puWeUzyhK = sharedPreferences.getInt(str + "_ss_lock", 0);
            zyhkqkfvox.f21866DjtfZs = ((Integer) range3.getLower()).intValue();
            int iIntValue2 = ((Integer) range3.getUpper()).intValue();
            zyhkqkfvox.f21871qkFVOXoB = iIntValue2;
            zyhkqkfvox.f21868fZsNJMl = iIntValue2 - zyhkqkfvox.f21866DjtfZs;
            zyhkqkfvox.f21875YbLdHgwGPDjtfZsN = sharedPreferences.getInt(str + "_iso", 0);
            zyhkqkfvox.f21869lCixm = sharedPreferences.getInt(str + "_iso_lock", 0);
        }
        try {
            bool2 = (Boolean) this.f18627lCixm.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (Exception unused4) {
            bool2 = null;
        }
        zyhkqkfvox.f18763sNJMlCixm = bool2 != null && bool2.booleanValue();
        zyhkqkfvox.f18750OXoBRS = sharedPreferences.getInt(str + "_torch", 0);
        try {
            iArr2 = (int[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        } catch (Exception unused5) {
            iArr2 = null;
        }
        if (iArr2 == null || iArr2.length == 0 || ((iArr2.length == 1 && iArr2[0] == 1) || (iArr2.length == 1 && iArr2[0] == 0))) {
            i = -1;
        } else {
            i = sharedPreferences.getInt(str + "_wb", 0);
        }
        zyhkqkfvox.f18773jtfZsNJMlC = i;
        if (zyhkqkfvox.f18759ZsNJMlCixm == 0) {
            int i2 = zyhkqkfvox.f18764Cixm;
            zyhkqkfvox.f18759ZsNJMlCixm = i2 + ((zyhkqkfvox.f18755XoBRSAaYbLdHgw - i2) >> 1);
        }
        try {
            iArr3 = (int[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES);
        } catch (Exception unused6) {
            iArr3 = null;
        }
        zyhkqkfvox.f18756zyhKqkFVO = (iArr3 == null || iArr3.length < 4) ? -1 : 0;
        try {
            iArr4 = (int[]) this.f18627lCixm.get(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES);
        } catch (Exception unused7) {
            iArr4 = null;
        }
        zyhkqkfvox.f18748lCixm = (iArr4 == null || iArr4.length < 3) ? -1 : 0;
        try {
            int[] iArr6 = (int[]) this.f18627lCixm.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            f2 = (Float) this.f18627lCixm.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            iArr5 = iArr6;
        } catch (Exception unused8) {
            f2 = null;
        }
        if (iArr5 == null || iArr5.length == 0 || f2 == null || f2.floatValue() == 0.0f) {
            zyhkqkfvox.f18761DjtfZsNJMl = -1;
            zyhkqkfvox.f18765ixm = 0.0f;
            zyhkqkfvox.f18757lCixm = 0.0f;
            return;
        }
        zyhkqkfvox.f18761DjtfZsNJMl = sharedPreferences.getInt(str + "_focusMode", 2);
        zyhkqkfvox.f18765ixm = sharedPreferences.getFloat(str + "_focusDist", f2.floatValue() / 2.0f);
        zyhkqkfvox.f18757lCixm = ((float) Math.floor((double) (f2.floatValue() * 10.0f))) / 10.0f;
    }
}
