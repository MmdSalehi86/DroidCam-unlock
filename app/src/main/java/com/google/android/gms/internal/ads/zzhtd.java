package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhtd extends zziee implements zzifq {
    private static final zzhtd zzc;
    private static volatile zzifx zzd;
    private int zza;
    private zzieq zzb = zziee.m39616hKqkFVOX();

    static {
        zzhtd zzhtdVar = new zzhtd();
        zzc = zzhtdVar;
        zziee.m39611ixm(zzhtd.class, zzhtdVar);
    }

    private zzhtd() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzhta m38731SAaYbLdH() {
        return (zzhta) zzc.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m38732Cixm(zzhtc zzhtcVar) {
        zzhtcVar.getClass();
        zzieq zzieqVar = this.zzb;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzb = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzb.add(zzhtcVar);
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
            return zziee.m39615Cixm(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", zzhtc.class});
        }
        if (iOrdinal == 3) {
            return new zzhtd();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhta(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzd;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzhtd.class) {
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

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m38733zyhK(int i) {
        this.zza = i;
    }
}
