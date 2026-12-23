package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzilq extends zziee implements zzifq {
    private static final zzilq zzl;
    private static volatile zzifx zzm;
    private int zza;
    private long zzd;
    private zzils zzi;
    private zzilu zzj;
    private zzibd zzk;
    private zzida zzb = zzida.f43338EcrQTnpuWeUz;
    private zziem zzc = zziee.m39602lCixm();
    private zziem zze = zziee.m39602lCixm();
    private zzieq zzf = zziee.m39616hKqkFVOX();
    private String zzg = "";
    private zzieq zzh = zziee.m39616hKqkFVOX();

    static {
        zzilq zzilqVar = new zzilq();
        zzl = zzilqVar;
        zziee.m39611ixm(zzilq.class, zzilqVar);
    }

    private zzilq() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzilq m40023SAaYbLdH(byte[] bArr, zzido zzidoVar) {
        return (zzilq) zziee.m39601zyhKqkFVO(zzl, bArr, zzidoVar);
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
            return zziee.m39615Cixm(zzl, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"zza", "zzc", "zzd", "zze", "zzh", zzilf.class, "zzi", "zzg", "zzj", "zzf", "zzb", "zzk"});
        }
        if (iOrdinal == 3) {
            return new zzilq();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzilp(bArr);
        }
        if (iOrdinal == 5) {
            return zzl;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzm;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzilq.class) {
            try {
                zzidzVar = zzm;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zzl);
                    zzm = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }
}
