package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhum extends zziee implements zzifq {
    private static final zzhum zzc;
    private static volatile zzifx zzd;
    private int zza;
    private zzida zzb = zzida.f43338EcrQTnpuWeUz;

    static {
        zzhum zzhumVar = new zzhum();
        zzc = zzhumVar;
        zziee.m39611ixm(zzhum.class, zzhumVar);
    }

    private zzhum() {
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static zzhul m38923RSAaYbLdHg() {
        return (zzhul) zzc.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static zzhum m38925Cixm(zzida zzidaVar, zzido zzidoVar) {
        return (zzhum) zziee.m39609LdHgwGPDjtfZsNJM(zzc, zzidaVar, zzidoVar);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static zzifx m38926kFVOXoBRSAaY() {
        return zzc.mo39621lCixm();
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final int m38927SAaYbLdH() {
        return this.zza;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final zzida m38928zyhK() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ void m38929JMlC(zzida zzidaVar) {
        zzidaVar.getClass();
        this.zzb = zzidaVar;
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
                                zzifx zzifxVar = zzd;
                                if (zzifxVar == null) {
                                    synchronized (zzhum.class) {
                                        try {
                                            zzidzVar = zzd;
                                            if (zzidzVar == null) {
                                                zzidzVar = new zzidz(zzc);
                                                zzd = zzidzVar;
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
                        return zzc;
                    }
                    return new zzhul(bArr);
                }
                return new zzhum();
            }
            return zziee.m39615Cixm(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zza", xcsxTCsNzokgj.SUsLPcjKBQ});
        }
        return (byte) 1;
    }
}
