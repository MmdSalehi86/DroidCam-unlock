package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdj extends zzfg implements zzgk {
    private static final zzdj zzb;
    private zzfl zzd = zzfg.m44236hKqkFVOX();

    static {
        zzdj zzdjVar = new zzdj();
        zzb = zzdjVar;
        zzfg.m44235jtfZsNJMlC(zzdj.class, zzdjVar);
    }

    private zzdj() {
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static zzdi m44059zyhKqkFVO() {
        return (zzdi) zzb.m44247OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static /* synthetic */ void m44060ZsNJMlCixm(zzdj zzdjVar, Iterable iterable) {
        zzfl zzflVar = zzdjVar.zzd;
        if (!zzflVar.zzc()) {
            int size = zzflVar.size();
            zzdjVar.zzd = zzflVar.mo44090xb13f1487(size + size);
        }
        zzdr.m44065RSAaYb(iterable, zzdjVar.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.m44227VOXoBRSAa(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzdh.class});
        }
        if (i2 == 3) {
            return new zzdj();
        }
        zzdk zzdkVar = null;
        if (i2 == 4) {
            return new zzdi(zzdkVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
