package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqp extends zziee implements zzifq {
    private static final zzfqp zzc;
    private static volatile zzifx zzd;
    private int zza;
    private zzfqm zzb;

    static {
        zzfqp zzfqpVar = new zzfqp();
        zzc = zzfqpVar;
        zziee.m39611ixm(zzfqp.class, zzfqpVar);
    }

    private zzfqp() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzfqo m36059SAaYbLdH() {
        return (zzfqo) zzc.m39634VOXoBRSAaYb();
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
            return zziee.m39615Cixm(zzc, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzfqp();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfqo(bArr);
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
        synchronized (zzfqp.class) {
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
    public final /* synthetic */ void m36060zyhK(zzfqm zzfqmVar) {
        zzfqmVar.getClass();
        this.zzb = zzfqmVar;
        this.zza |= 1;
    }
}
