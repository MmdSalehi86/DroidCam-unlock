package com.google.android.gms.internal.ads;

import com.inmobi.ads.core.JI.hMPwF;

/* JADX INFO: loaded from: classes2.dex */
public final class zzikg extends zziee implements zzifq {
    private static final zzikg zzd;
    private static volatile zzifx zze;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzikg zzikgVar = new zzikg();
        zzd = zzikgVar;
        zziee.m39611ixm(zzikg.class, zzikgVar);
    }

    private zzikg() {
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
                                zzifx zzifxVar = zze;
                                if (zzifxVar == null) {
                                    synchronized (zzikg.class) {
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
                                return zzifxVar;
                            }
                            throw null;
                        }
                        return zzd;
                    }
                    return new zzike(bArr);
                }
                return new zzikg();
            }
            zziek zziekVar = zzikf.f43647zyhKqkFVOX;
            return zziee.m39615Cixm(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zza", hMPwF.iebCpg, zziekVar, "zzc", zziekVar});
        }
        return (byte) 1;
    }
}
