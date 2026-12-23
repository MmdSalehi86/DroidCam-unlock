package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzils extends zziee implements zzifq {
    private static final zzils zzj;
    private static volatile zzifx zzk;
    private int zza;
    private zzilb zzh;
    private String zzb = "";
    private String zzc = "";
    private zzieq zzd = zziee.m39616hKqkFVOX();
    private zzieq zze = zziee.m39616hKqkFVOX();
    private zzieq zzf = zziee.m39616hKqkFVOX();
    private int zzg = -1;
    private String zzi = "";

    static {
        zzils zzilsVar = new zzils();
        zzj = zzilsVar;
        zziee.m39611ixm(zzils.class, zzilsVar);
    }

    private zzils() {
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
            return zziee.m39615Cixm(zzj, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003\u001b\u0004င\u0002\u0005ဈ\u0000\b\u001b\tဈ\u0004\nဉ\u0003", new Object[]{"zza", "zzc", "zzd", zzilf.class, "zze", zzilm.class, "zzg", "zzb", "zzf", zzilz.class, "zzi", "zzh"});
        }
        if (iOrdinal == 3) {
            return new zzils();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzilr(bArr);
        }
        if (iOrdinal == 5) {
            return zzj;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzk;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzils.class) {
            try {
                zzidzVar = zzk;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zzj);
                    zzk = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }
}
