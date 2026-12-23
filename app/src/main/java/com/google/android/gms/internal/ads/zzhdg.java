package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhdg extends zziee implements zzifq {
    private static final zzhdg zzf;
    private static volatile zzifx zzg;
    private int zza;
    private zzhdd zzb;
    private zzigr zzc;
    private zzieq zzd = zziee.m39616hKqkFVOX();
    private zziep zze = zziee.m39604sNJMlCixm();

    static {
        zzhdg zzhdgVar = new zzhdg();
        zzf = zzhdgVar;
        zziee.m39611ixm(zzhdg.class, zzhdgVar);
    }

    private zzhdg() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzhdf m37850SAaYbLdH() {
        return (zzhdf) zzf.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m37851Cixm(Iterable iterable) {
        zziep zziepVar = this.zze;
        if (!zziepVar.mo39294zyhKqkFVOX()) {
            this.zze = zziee.m39612AaYbLdHgwGPDjtfZ(zziepVar);
        }
        zzicj.m39280RSAaYbLdHgwGP(iterable, this.zze);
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
            return zziee.m39615Cixm(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004%", new Object[]{"zza", "zzb", "zzc", "zzd", zzigr.class, "zze"});
        }
        if (iOrdinal == 3) {
            return new zzhdg();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhdf(bArr);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzg;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzhdg.class) {
            try {
                zzidzVar = zzg;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zzf);
                    zzg = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m37852zyhK(zzhdd zzhddVar) {
        zzhddVar.getClass();
        this.zzb = zzhddVar;
        this.zza |= 1;
    }
}
