package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecd extends zzgap {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f36967lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f36968EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float f36969VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Float f36970RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f36971zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzecc f36972ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Sensor f36973EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f36974LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f36975jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SensorManager f36976hKqkFVOX;

    public zzecd(Context context) {
        super("FlickDetector", "ads");
        this.f36969VOXoBRSAa = 0.0f;
        this.f36970RSAaY = Float.valueOf(0.0f);
        this.f36974LdHgwGPDjtfZsNJM = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        this.f36975jtfZsNJMlC = 0;
        this.f36971zyhKqkFVO = false;
        this.f36967lCixm = false;
        this.f36972ZsNJMlCixm = null;
        this.f36968EcrQTnpuWeU = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f36976hKqkFVOX = sensorManager;
        if (sensorManager != null) {
            this.f36973EcrQTnpuWeUz = sensorManager.getDefaultSensor(4);
        } else {
            this.f36973EcrQTnpuWeUz = null;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34566EcrQTnpuWeUzy(zzecc zzeccVar) {
        this.f36972ZsNJMlCixm = zzeccVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34567RSAaYb() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (this.f36968EcrQTnpuWeU && (sensorManager = this.f36976hKqkFVOX) != null && (sensor = this.f36973EcrQTnpuWeUz) != null) {
                    sensorManager.unregisterListener(this, sensor);
                    this.f36968EcrQTnpuWeU = false;
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Stopped listening for flick gestures.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34568ixm() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30002xf50ede5)).booleanValue()) {
                    if (!this.f36968EcrQTnpuWeU && (sensorManager = this.f36976hKqkFVOX) != null && (sensor = this.f36973EcrQTnpuWeUz) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        this.f36968EcrQTnpuWeU = true;
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Listening for flick gestures.");
                    }
                    if (this.f36976hKqkFVOX == null || this.f36973EcrQTnpuWeUz == null) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Flick detection failed to initialize. Failed to obtain gyroscope.");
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
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30002xf50ede5)).booleanValue()) {
            long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            if (this.f36974LdHgwGPDjtfZsNJM + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29909XoBRSAaYbLd)).intValue()) < jMo28736zyhKqkFVOX) {
                this.f36975jtfZsNJMlC = 0;
                this.f36974LdHgwGPDjtfZsNJM = jMo28736zyhKqkFVOX;
                this.f36971zyhKqkFVO = false;
                this.f36967lCixm = false;
                this.f36969VOXoBRSAa = this.f36970RSAaY.floatValue();
            }
            Float fValueOf = Float.valueOf(this.f36970RSAaY.floatValue() + (sensorEvent.values[1] * 4.0f));
            this.f36970RSAaY = fValueOf;
            float fFloatValue = fValueOf.floatValue();
            float f = this.f36969VOXoBRSAa;
            zzbih zzbihVar = zzbiq.f30363BRSAa;
            if (fFloatValue > f + ((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).floatValue()) {
                this.f36969VOXoBRSAa = this.f36970RSAaY.floatValue();
                this.f36967lCixm = true;
            } else if (this.f36970RSAaY.floatValue() < this.f36969VOXoBRSAa - ((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).floatValue()) {
                this.f36969VOXoBRSAa = this.f36970RSAaY.floatValue();
                this.f36971zyhKqkFVO = true;
            }
            if (this.f36970RSAaY.isInfinite()) {
                this.f36970RSAaY = Float.valueOf(0.0f);
                this.f36969VOXoBRSAa = 0.0f;
            }
            if (this.f36971zyhKqkFVO && this.f36967lCixm) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Flick detected.");
                this.f36974LdHgwGPDjtfZsNJM = jMo28736zyhKqkFVOX;
                int i = this.f36975jtfZsNJMlC + 1;
                this.f36975jtfZsNJMlC = i;
                this.f36971zyhKqkFVO = false;
                this.f36967lCixm = false;
                zzecc zzeccVar = this.f36972ZsNJMlCixm;
                if (zzeccVar != null) {
                    if (i == ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30263zyhK)).intValue()) {
                        zzecr zzecrVar = (zzecr) zzeccVar;
                        zzecrVar.m34590EcrQTnpuWeU(new zzecp(zzecrVar), zzecq.GESTURE);
                    }
                }
            }
        }
    }
}
