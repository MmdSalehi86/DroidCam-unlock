package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfrd extends zziee implements zzifq {
    private static final zzfrd zzc;
    private static volatile zzifx zzd;
    private zzieq zza = zziee.m39616hKqkFVOX();
    private long zzb;

    static {
        zzfrd zzfrdVar = new zzfrd();
        zzc = zzfrdVar;
        zziee.m39611ixm(zzfrd.class, zzfrdVar);
    }

    private zzfrd() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzfrc m36099SAaYbLdH() {
        return (zzfrc) zzc.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m36100Cixm(long j) {
        this.zzb = j;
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
            return zziee.m39615Cixm(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"zza", zzfpv.class, "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzfrd();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfrc(bArr);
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
        synchronized (zzfrd.class) {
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
    public final /* synthetic */ void m36101zyhK(zzfpv zzfpvVar) {
        zzfpvVar.getClass();
        zzieq zzieqVar = this.zza;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zza = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zza.add(zzfpvVar);
    }
}
