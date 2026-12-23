package com.google.android.gms.internal.consent_sdk;

import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkj extends zzqm implements zzrr {
    private static final zzkj zzb;
    private int zzd;
    private boolean zze;

    static {
        zzkj zzkjVar = new zzkj();
        zzb = zzkjVar;
        zzqm.m41941hKqkFVOX(zzkj.class, zzkjVar);
    }

    private zzkj() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Object mo41637puWeUzyhK(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzqm.m41938xm(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{UnvuQm.feqtCcDkj, "zze"});
        }
        if (i2 == 3) {
            return new zzkj();
        }
        zzkz zzkzVar = null;
        if (i2 == 4) {
            return new zzki(zzkzVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
