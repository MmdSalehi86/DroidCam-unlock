package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdm extends zzfg implements zzgk {
    private static final zzdm zzb;
    private int zzd;
    private String zze = "";

    static {
        zzdm zzdmVar = new zzdm();
        zzb = zzdmVar;
        zzfg.m44235jtfZsNJMlC(zzdm.class, zzdmVar);
    }

    private zzdm() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.m44227VOXoBRSAa(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzdm();
        }
        zzdn zzdnVar = null;
        if (i2 == 4) {
            return new zzdl(zzdnVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
