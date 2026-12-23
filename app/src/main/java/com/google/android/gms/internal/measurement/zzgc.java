package com.google.android.gms.internal.measurement;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgc extends zzme implements zznm {
    private static final zzgc zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        zzgc zzgcVar = new zzgc();
        zzf = zzgcVar;
        zzme.m43403ixm(zzgc.class, zzgcVar);
    }

    private zzgc() {
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final String m42498lCixm() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final Object mo42404zyhKqkFVO(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzme.m43400lCixm(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", RUOsaeAVubb.xCdrxrzU});
        }
        if (i2 == 3) {
            return new zzgc();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzgb(bArr);
        }
        if (i2 == 5) {
            return zzf;
        }
        throw null;
    }
}
