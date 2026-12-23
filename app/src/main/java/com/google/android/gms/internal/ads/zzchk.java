package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.WindowManager;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes2.dex */
final class zzchk extends zzgap {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzchj f31637lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Display f31638VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final float[] f31639RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Handler f31640zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object f31641EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final float[] f31642LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float[] f31643jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SensorManager f31644hKqkFVOX;

    public zzchk(Context context) {
        super("OrientationMonitor", "ads");
        this.f31644hKqkFVOX = (SensorManager) context.getSystemService("sensor");
        this.f31638VOXoBRSAa = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        this.f31639RSAaY = new float[9];
        this.f31642LdHgwGPDjtfZsNJM = new float[9];
        this.f31641EcrQTnpuWeUz = new Object();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32462EcrQTnpuWeUzy() {
        if (this.f31640zyhKqkFVO != null) {
            return;
        }
        SensorManager sensorManager = this.f31644hKqkFVOX;
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        if (defaultSensor == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("No Sensor of TYPE_ROTATION_VECTOR");
            return;
        }
        HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
        handlerThread.start();
        zzgam zzgamVar = new zzgam(handlerThread.getLooper());
        this.f31640zyhKqkFVO = zzgamVar;
        if (sensorManager.registerListener(this, defaultSensor, 0, zzgamVar)) {
            return;
        }
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("SensorManager.registerListener failed.");
        m32464ixm();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32463RSAaYb(zzchj zzchjVar) {
        this.f31637lCixm = zzchjVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32464ixm() {
        if (this.f31640zyhKqkFVO == null) {
            return;
        }
        this.f31644hKqkFVOX.unregisterListener(this);
        this.f31640zyhKqkFVO.post(new zzchi(this));
        this.f31640zyhKqkFVO = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgap
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo32465zyhKqkFVOX(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == 0.0f && fArr[1] == 0.0f && fArr[2] == 0.0f) {
            return;
        }
        synchronized (this.f31641EcrQTnpuWeUz) {
            try {
                if (this.f31643jtfZsNJMlC == null) {
                    this.f31643jtfZsNJMlC = new float[9];
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        float[] fArr2 = this.f31639RSAaY;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f31638VOXoBRSAa.getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(fArr2, 2, Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE, this.f31642LdHgwGPDjtfZsNJM);
        } else if (rotation == 2) {
            SensorManager.remapCoordinateSystem(fArr2, Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, this.f31642LdHgwGPDjtfZsNJM);
        } else if (rotation != 3) {
            System.arraycopy(fArr2, 0, this.f31642LdHgwGPDjtfZsNJM, 0, 9);
        } else {
            SensorManager.remapCoordinateSystem(fArr2, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, 1, this.f31642LdHgwGPDjtfZsNJM);
        }
        float[] fArr3 = this.f31642LdHgwGPDjtfZsNJM;
        float f = fArr3[1];
        fArr3[1] = fArr3[3];
        fArr3[3] = f;
        float f2 = fArr3[2];
        fArr3[2] = fArr3[6];
        fArr3[6] = f2;
        float f3 = fArr3[5];
        fArr3[5] = fArr3[7];
        fArr3[7] = f3;
        synchronized (this.f31641EcrQTnpuWeUz) {
            System.arraycopy(fArr3, 0, this.f31643jtfZsNJMlC, 0, 9);
        }
        zzchj zzchjVar = this.f31637lCixm;
        if (zzchjVar != null) {
            zzchjVar.mo32461zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m32466oBRSAaY(float[] fArr) {
        synchronized (this.f31641EcrQTnpuWeUz) {
            try {
                float[] fArr2 = this.f31643jtfZsNJMlC;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
