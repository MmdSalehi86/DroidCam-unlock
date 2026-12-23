package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhen {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzheh m37925EcrQTnpuWeUzy(byte[] bArr) throws GeneralSecurityException {
        try {
            zzhst zzhstVarM38676RSAaYbLdHg = zzhst.m38676RSAaYbLdHg(bArr, zzido.m39543zyhKqkFVOX());
            zzhmr zzhmrVarM38263zyhKqkFVOX = zzhmr.m38263zyhKqkFVOX();
            zzhnn zzhnnVarM38308EcrQTnpuWeUzy = zzhnn.m38308EcrQTnpuWeUzy(zzhstVarM38676RSAaYbLdHg);
            return !zzhmrVarM38263zyhKqkFVOX.m38267lCixm(zzhnnVarM38308EcrQTnpuWeUzy) ? new zzhma(zzhnnVarM38308EcrQTnpuWeUzy) : zzhmrVarM38263zyhKqkFVOX.m38266fZsNJMl(zzhnnVarM38308EcrQTnpuWeUzy);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m37926zyhKqkFVOX(zzheh zzhehVar) {
        return ((zzhnn) zzhmr.m38263zyhKqkFVOX().m38270YbLdHgwGPDjtfZsN(zzhehVar, zzhnn.class)).m38310ixm().m39282fZsNJMl();
    }
}
