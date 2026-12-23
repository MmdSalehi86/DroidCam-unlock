package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjm extends zzfg implements zzgk {
    private static final zzjm zzb;
    private int zzd;
    private zzie zze;
    private long zzf;

    static {
        zzjm zzjmVar = new zzjm();
        zzb = zzjmVar;
        zzfg.m44235jtfZsNJMlC(zzjm.class, zzjmVar);
    }

    private zzjm() {
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static /* synthetic */ void m44556EcrQTnpuWeU(zzjm zzjmVar, long j) {
        zzjmVar.zzd |= 2;
        zzjmVar.zzf = j;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static zzjk m44557zyhKqkFVO() {
        return (zzjk) zzb.m44247OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static /* synthetic */ void m44558ZsNJMlCixm(zzjm zzjmVar, zzie zzieVar) {
        zzieVar.getClass();
        zzjmVar.zze = zzieVar;
        zzjmVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.m44227VOXoBRSAa(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzjm();
        }
        zzjl zzjlVar = null;
        if (i2 == 4) {
            return new zzjk(zzjlVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
