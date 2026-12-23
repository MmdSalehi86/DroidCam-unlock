package com.google.android.gms.internal.measurement;

import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhc extends zzme implements zznm {
    private static final zzhc zzk;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zzhc zzhcVar = new zzhc();
        zzk = zzhcVar;
        zzme.m43403ixm(zzhc.class, zzhcVar);
    }

    private zzhc() {
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final Object mo42404zyhKqkFVO(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzme.m43400lCixm(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", dlDaqGe.LeBT});
        }
        if (i2 == 3) {
            return new zzhc();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzhb(bArr);
        }
        if (i2 == 5) {
            return zzk;
        }
        throw null;
    }
}
