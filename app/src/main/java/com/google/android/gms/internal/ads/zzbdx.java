package com.google.android.gms.internal.ads;

import androidx.media3.extractor.flv.ME.GTuSOo;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdx extends zziee implements zzifq {
    private static final zzbdx zzd;
    private static volatile zzifx zze;
    private int zza;
    private zzbdz zzb;
    private zzida zzc = zzida.f43338EcrQTnpuWeUz;

    static {
        zzbdx zzbdxVar = new zzbdx();
        zzd = zzbdxVar;
        zziee.m39611ixm(zzbdx.class, zzbdxVar);
    }

    private zzbdx() {
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static zzbdx m30865kFVOXoBRSAaY() {
        return zzd;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final zzida m30867RSAaYbLdHg() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final boolean m30868Cixm() {
        return (this.zza & 2) != 0;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean m30869SAaYbLdH() {
        return (this.zza & 1) != 0;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final zzbdz m30870zyhK() {
        zzbdz zzbdzVar = this.zzb;
        return zzbdzVar == null ? zzbdz.m30871RSAaYbLdHg() : zzbdzVar;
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
                                    synchronized (zzbdx.class) {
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
                    return new zzbdw(bArr);
                }
                return new zzbdx();
            }
            return zziee.m39615Cixm(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{GTuSOo.UDEZLaaaoqxHzQF, "zzb", "zzc"});
        }
        return (byte) 1;
    }
}
