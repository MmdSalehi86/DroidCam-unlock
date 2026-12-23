package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhzn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f43150EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f43151zyhKqkFVOX;

    public zzhzn(byte[] bArr, byte[] bArr2) {
        this.f43151zyhKqkFVOX = bArr;
        this.f43150EcrQTnpuWeUzy = bArr2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzhzn m39132ixm() {
        byte[] bArrM38313zyhKqkFVOX = zzhnp.m38313zyhKqkFVOX(32);
        if (bArrM38313zyhKqkFVOX.length == 32) {
            return new zzhzn(zzhlc.m38179zyhKqkFVOX(zzhlc.m38170EcrQTnpuWeUzy(bArrM38313zyhKqkFVOX)), bArrM38313zyhKqkFVOX);
        }
        throw new IllegalArgumentException(String.format("Given secret seed length is not %s", 32));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] m39133EcrQTnpuWeUzy() {
        byte[] bArr = this.f43150EcrQTnpuWeUzy;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] m39134zyhKqkFVOX() {
        return Arrays.copyOf(this.f43151zyhKqkFVOX, 32);
    }
}
