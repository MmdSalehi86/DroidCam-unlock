package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedu extends zzgap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Sensor f37113VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f37114RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f37115zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public SensorManager f37116EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f37117LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzedt f37118jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f37119hKqkFVOX;

    public zzedu(Context context) {
        super("ShakeDetector", "ads");
        this.f37119hKqkFVOX = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34660EcrQTnpuWeUzy(zzedt zzedtVar) {
        this.f37118jtfZsNJMlC = zzedtVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34661RSAaYb() {
        synchronized (this) {
            try {
                if (this.f37115zyhKqkFVO) {
                    SensorManager sensorManager = this.f37116EcrQTnpuWeUz;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(this, this.f37113VOXoBRSAa);
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Stopped listening for shake gestures.");
                    }
                    this.f37115zyhKqkFVO = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34662ixm() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29618yhKqkFVOX)).booleanValue()) {
                    if (this.f37116EcrQTnpuWeUz == null) {
                        SensorManager sensorManager2 = (SensorManager) this.f37119hKqkFVOX.getSystemService("sensor");
                        this.f37116EcrQTnpuWeUz = sensorManager2;
                        if (sensorManager2 == null) {
                            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Shake detection failed to initialize. Failed to obtain accelerometer.");
                            return;
                        }
                        this.f37113VOXoBRSAa = sensorManager2.getDefaultSensor(1);
                    }
                    if (!this.f37115zyhKqkFVO && (sensorManager = this.f37116EcrQTnpuWeUz) != null && (sensor = this.f37113VOXoBRSAa) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.f37114RSAaY = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29973hKqkFV)).intValue());
                        this.f37115zyhKqkFVO = true;
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Listening for shake gestures.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgap
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo32465zyhKqkFVOX(SensorEvent sensorEvent) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29618yhKqkFVOX)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0] / 9.80665f;
            float f2 = fArr[1] / 9.80665f;
            float f3 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3))) >= ((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29499Cixm)).floatValue()) {
                long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
                if (this.f37114RSAaY + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29973hKqkFV)).intValue()) <= jMo28736zyhKqkFVOX) {
                    if (this.f37114RSAaY + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29665Cixm)).intValue()) < jMo28736zyhKqkFVOX) {
                        this.f37117LdHgwGPDjtfZsNJM = 0;
                    }
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Shake detected.");
                    this.f37114RSAaY = jMo28736zyhKqkFVOX;
                    int i = this.f37117LdHgwGPDjtfZsNJM + 1;
                    this.f37117LdHgwGPDjtfZsNJM = i;
                    zzedt zzedtVar = this.f37118jtfZsNJMlC;
                    if (zzedtVar != null) {
                        if (i == ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30358vIEcrQTnpuWeUz)).intValue()) {
                            zzecr zzecrVar = (zzecr) zzedtVar;
                            zzecrVar.m34590EcrQTnpuWeU(new zzeco(zzecrVar), zzecq.GESTURE);
                        }
                    }
                }
            }
        }
    }
}
