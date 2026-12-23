package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdq extends zziee implements zzifq {
    private static final zzbdq zzd;
    private static volatile zzifx zze;
    private int zza;
    private zzieq zzb = zziee.m39616hKqkFVOX();
    private zzihr zzc;

    static {
        zzbdq zzbdqVar = new zzbdq();
        zzd = zzbdqVar;
        zziee.m39611ixm(zzbdq.class, zzbdqVar);
    }

    private zzbdq() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzbdp m30851SAaYbLdH() {
        return (zzbdp) zzd.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m30852Cixm(zzihr zzihrVar) {
        zzihrVar.getClass();
        this.zzc = zzihrVar;
        this.zza |= 1;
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
            return zziee.m39615Cixm(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", zzbdo.class, "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzbdq();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzbdp(bArr);
        }
        if (iOrdinal == 5) {
            return zzd;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zze;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzbdq.class) {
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

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m30853zyhK(zzbdo zzbdoVar) {
        zzbdoVar.getClass();
        zzieq zzieqVar = this.zzb;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzb = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzb.add(zzbdoVar);
    }
}
