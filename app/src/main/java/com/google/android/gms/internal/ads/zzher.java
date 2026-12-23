package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
final class zzher implements zzhdn {
    @Override // com.google.android.gms.internal.ads.zzhdn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo37864zyhKqkFVOX(zzhec zzhecVar, Class cls) throws GeneralSecurityException {
        if (cls == zzhdi.class) {
            return cls.cast(zzhjy.m38135zyhKqkFVOX(zzhecVar, new zzhnk() { // from class: com.google.android.gms.internal.ads.zzheq
                @Override // com.google.android.gms.internal.ads.zzhnk
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final /* synthetic */ Object mo37928zyhKqkFVOX(zzhdz zzhdzVar) throws GeneralSecurityException {
                    zzhdq zzhdqVarM37898zyhKqkFVOX = zzhdzVar.m37898zyhKqkFVOX();
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhey) {
                        return zzhzu.m39141EcrQTnpuWeUzy((zzhey) zzhdqVarM37898zyhKqkFVOX);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhfq) {
                        return zzhzh.m39124EcrQTnpuWeUzy((zzhfq) zzhdqVarM37898zyhKqkFVOX);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhfz) {
                        return zzhkn.m38153EcrQTnpuWeUzy((zzhfz) zzhdqVarM37898zyhKqkFVOX);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhfi) {
                        return zzhzg.m39122EcrQTnpuWeUzy((zzhfi) zzhdqVarM37898zyhKqkFVOX);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhgh) {
                        zzhgh zzhghVar = (zzhgh) zzhdqVarM37898zyhKqkFVOX;
                        return zzhjh.m38108RSAaYb() ? zzhjh.m38107EcrQTnpuWeUzy(zzhghVar) : zzhzm.m39130EcrQTnpuWeUzy(zzhghVar);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhic) {
                        zzhic zzhicVar = (zzhic) zzhdqVarM37898zyhKqkFVOX;
                        return zzhjh.m38108RSAaYb() ? zzhkf.m38144EcrQTnpuWeUzy(zzhicVar) : zziay.m39178EcrQTnpuWeUzy(zzhicVar);
                    }
                    if (zzhdqVarM37898zyhKqkFVOX instanceof zzhhw) {
                        return zzhjz.m38136EcrQTnpuWeUzy((zzhhw) zzhdqVarM37898zyhKqkFVOX);
                    }
                    throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(zzhdqVarM37898zyhKqkFVOX.getClass())));
                }
            }));
        }
        throw new GeneralSecurityException("AeadConfigurationV1 can only create AEADs");
    }
}
