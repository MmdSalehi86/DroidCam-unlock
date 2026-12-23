package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxp extends zziee implements zzifq {
    private static final zzaxp zzc;
    private static volatile zzifx zzd;
    private int zza;
    private int zzb;

    static {
        zzaxp zzaxpVar = new zzaxp();
        zzc = zzaxpVar;
        zziee.m39611ixm(zzaxp.class, zzaxpVar);
    }

    private zzaxp() {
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
            return zziee.m39615Cixm(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", zzaxs.f28663zyhKqkFVOX});
        }
        if (iOrdinal == 3) {
            return new zzaxp();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzaxo(bArr);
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
        synchronized (zzaxp.class) {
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
}
