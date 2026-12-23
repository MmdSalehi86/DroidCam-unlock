package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhzq implements zzhek {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhek m39137EcrQTnpuWeUzy(zzhvl zzhvlVar) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        try {
            return zzhyc.m39082EcrQTnpuWeUzy(zzhvlVar);
        } catch (GeneralSecurityException unused) {
            return new zzhzp(zzhvlVar.m38974oBRSAaY().m39183ixm(), zzhvlVar.mo38958ixm().m39183ixm(), zzhvlVar.m38973jtfZsNJMlC().m38966ixm().equals(zzhvd.f42845RSAaYb) ? new byte[]{0} : new byte[0], null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) {
        throw null;
    }
}
