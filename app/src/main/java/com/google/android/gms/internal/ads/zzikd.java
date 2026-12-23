package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;

/* JADX INFO: loaded from: classes2.dex */
public final class zzikd extends zziee implements zzifq {
    private static final zzikd zzf;
    private static volatile zzifx zzg;
    private int zza;
    private String zzb = "";
    private zzieq zzc = zziee.m39616hKqkFVOX();
    private zzieq zzd = zziee.m39616hKqkFVOX();
    private String zze = "";

    static {
        zzikd zzikdVar = new zzikd();
        zzf = zzikdVar;
        zziee.m39611ixm(zzikd.class, zzikdVar);
    }

    private zzikd() {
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
                                zzifx zzifxVar = zzg;
                                if (zzifxVar == null) {
                                    synchronized (zzikd.class) {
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
                                return zzifxVar;
                            }
                            throw null;
                        }
                        return zzf;
                    }
                    return new zzikc(bArr);
                }
                return new zzikd();
            }
            return zziee.m39615Cixm(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{heJnkK.XeVeUN, "zzb", "zzc", "zzd", "zze"});
        }
        return (byte) 1;
    }
}
