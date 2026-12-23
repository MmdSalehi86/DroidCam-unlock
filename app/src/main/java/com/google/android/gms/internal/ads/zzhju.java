package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhju implements zzhdi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f42460EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhdi f42461zyhKqkFVOX;

    public zzhju(zzhdi zzhdiVar, byte[] bArr) {
        this.f42461zyhKqkFVOX = zzhdiVar;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f42460EcrQTnpuWeUzy = bArr;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhdi m38129EcrQTnpuWeUzy(zzhlz zzhlzVar) throws GeneralSecurityException {
        byte[] bArrM39183ixm;
        zzhnm zzhnmVarM38240ixm = zzhlzVar.m38240ixm(zzhdo.m37865zyhKqkFVOX());
        zzhdi zzhdiVar = (zzhdi) zzhlo.m38220zyhKqkFVOX().m38223ixm(zzhnmVarM38240ixm.m38306qkFVOXoBRSAaY(), zzhdi.class).mo37871ixm(zzhnmVarM38240ixm.m38302EcrQTnpuWeUzy());
        zzhtm zzhtmVarM38307oBRSAaY = zzhnmVarM38240ixm.m38307oBRSAaY();
        int iOrdinal = zzhtmVarM38307oBRSAaY.ordinal();
        if (iOrdinal == 1) {
            bArrM39183ixm = zzhms.m38274EcrQTnpuWeUzy(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else if (iOrdinal == 2) {
            bArrM39183ixm = zzhms.m38275zyhKqkFVOX(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(zzhtmVarM38307oBRSAaY)));
            }
            bArrM39183ixm = zzhms.m38275zyhKqkFVOX(zzhlzVar.mo37868EcrQTnpuWeUzy().intValue()).m39183ixm();
        } else {
            bArrM39183ixm = zzhms.f42592zyhKqkFVOX.m39183ixm();
        }
        return new zzhju(zzhdiVar, bArrM39183ixm);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzhdi m38130ixm(zzhdi zzhdiVar, zziaz zziazVar) {
        return new zzhju(zzhdiVar, zziazVar.m39183ixm());
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f42460EcrQTnpuWeUzy;
        if (bArr3.length == 0) {
            return this.f42461zyhKqkFVOX.mo37857zyhKqkFVOX(bArr, bArr2);
        }
        if (zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            return this.f42461zyhKqkFVOX.mo37857zyhKqkFVOX(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
