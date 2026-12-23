package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
public final class zzig extends zzme implements zznm {
    private static final zzig zzf;
    private int zzb;
    private int zzd = 1;
    private zzmn zze = zzme.m43404EcrQTnpuWeUz();

    static {
        zzig zzigVar = new zzig();
        zzf = zzigVar;
        zzme.m43403ixm(zzig.class, zzigVar);
    }

    private zzig() {
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static zzie m43070lCixm() {
        return (zzie) zzf.m43412EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ void m43072EcrQTnpuWeU(zzhu zzhuVar) {
        zzhuVar.getClass();
        zzmn zzmnVar = this.zze;
        if (!zzmnVar.mo43233zyhKqkFVOX()) {
            this.zze = zzme.m43399VOXoBRSAa(zzmnVar);
        }
        this.zze.add(zzhuVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final Object mo42404zyhKqkFVO(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzme.m43400lCixm(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", zzif.f46407zyhKqkFVOX, "zze", zzhu.class});
        }
        if (i2 == 3) {
            return new zzig();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzie(bArr);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
