package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhrq extends zziee implements zzifq {
    private static final zzhrq zza;
    private static volatile zzifx zzb;

    static {
        zzhrq zzhrqVar = new zzhrq();
        zza = zzhrqVar;
        zziee.m39611ixm(zzhrq.class, zzhrqVar);
    }

    private zzhrq() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzhrq m38550SAaYbLdH(zzida zzidaVar, zzido zzidoVar) {
        return (zzhrq) zziee.m39609LdHgwGPDjtfZsNJM(zza, zzidaVar, zzidoVar);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static zzhrq m38551zyhK() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        int iOrdinal = zziedVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        byte[] bArr = null;
        if (iOrdinal == 2) {
            return zziee.m39615Cixm(zza, "\u0000\u0000", null);
        }
        if (iOrdinal == 3) {
            return new zzhrq();
        }
        if (iOrdinal == 4) {
            return new zzhrp(bArr);
        }
        if (iOrdinal == 5) {
            return zza;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzb;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzhrq.class) {
            try {
                zzidzVar = zzb;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zza);
                    zzb = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }
}
