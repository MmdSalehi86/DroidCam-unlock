package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdu extends zziee implements zzifq {
    private static final zzbdu zze;
    private static volatile zzifx zzf;
    private int zza;
    private zzbeb zzb;
    private zzida zzc;
    private zzida zzd;

    static {
        zzbdu zzbduVar = new zzbdu();
        zze = zzbduVar;
        zziee.m39611ixm(zzbdu.class, zzbduVar);
    }

    private zzbdu() {
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        this.zzc = zzidaVar;
        this.zzd = zzidaVar;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static zzbdu m30857RSAaYbLdHg(zzida zzidaVar, zzido zzidoVar) {
        return (zzbdu) zziee.m39609LdHgwGPDjtfZsNJM(zze, zzidaVar, zzidoVar);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static zzbdu m30858kFVOXoBRSAaY(byte[] bArr, zzido zzidoVar) {
        return (zzbdu) zziee.m39601zyhKqkFVO(zze, bArr, zzidoVar);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final zzida m30860Cixm() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final zzbeb m30861SAaYbLdH() {
        zzbeb zzbebVar = this.zzb;
        return zzbebVar == null ? zzbeb.m30887jtfZsNJMl() : zzbebVar;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        int iOrdinal = zziedVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zziee.m39615Cixm(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzbdu();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzbdt(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzf;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzbdu.class) {
            try {
                zzidzVar = zzf;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zze);
                    zzf = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final zzida m30862zyhK() {
        return this.zzc;
    }
}
