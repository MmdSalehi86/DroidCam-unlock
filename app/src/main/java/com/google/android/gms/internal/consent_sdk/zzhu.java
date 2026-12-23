package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhu extends zzqm implements zzrr {
    private static final zzhu zzb;
    private int zzd;
    private zzht zze;

    static {
        zzhu zzhuVar = new zzhu();
        zzb = zzhuVar;
        zzqm.m41941hKqkFVOX(zzhu.class, zzhuVar);
    }

    private zzhu() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Object mo41637puWeUzyhK(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.m41938xm(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzhu();
        }
        zzib zzibVar = null;
        if (i2 == 4) {
            return new zzhr(zzibVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
