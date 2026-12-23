package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihx extends zziee implements zzifq {
    private static final zzihx zzd;
    private static volatile zzifx zze;
    private int zza;
    private long zzb;
    private long zzc;

    static {
        zzihx zzihxVar = new zzihx();
        zzd = zzihxVar;
        zziee.m39611ixm(zzihx.class, zzihxVar);
    }

    private zzihx() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzihw m39908SAaYbLdH() {
        return (zzihw) zzd.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final /* synthetic */ void m39909RSAaYbLdHg(long j) {
        this.zzc = j;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m39910Cixm(long j) {
        this.zzb = j;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m39911zyhK(int i) {
        this.zza = i;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        int iOrdinal = zziedVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    byte[] bArr = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzifx zzifxVar = zze;
                                if (zzifxVar == null) {
                                    synchronized (zzihx.class) {
                                        try {
                                            zzidzVar = zze;
                                            if (zzidzVar == null) {
                                                zzidzVar = new zzidz(zzd);
                                                zze = zzidzVar;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return zzidzVar;
                                }
                                return zzifxVar;
                            }
                            throw null;
                        }
                        return zzd;
                    }
                    return new zzihw(bArr);
                }
                return new zzihx();
            }
            return zziee.m39615Cixm(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zza", RUOsaeAVubb.YAzxb, "zzc"});
        }
        return (byte) 1;
    }
}
