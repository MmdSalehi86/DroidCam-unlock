package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhae {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f41998EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int[] f41999zyhKqkFVOX;

    public zzhae(int i) {
        this.f41999zyhKqkFVOX = new int[i];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhaf m37706EcrQTnpuWeUzy() {
        int i = this.f41998EcrQTnpuWeUzy;
        return i == 0 ? zzhaf.f42000VOXoBRSAa : new zzhaf(this.f41999zyhKqkFVOX, 0, i, null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhae m37707zyhKqkFVOX(int i) {
        int i2 = this.f41998EcrQTnpuWeUzy;
        int i3 = i2 + 1;
        int[] iArr = this.f41999zyhKqkFVOX;
        int length = iArr.length;
        if (i3 > length) {
            int i4 = length + (length >> 1) + 1;
            if (i4 < i3) {
                int iHighestOneBit = Integer.highestOneBit(i2);
                i4 = iHighestOneBit + iHighestOneBit;
            }
            if (i4 < 0) {
                i4 = Integer.MAX_VALUE;
            }
            this.f41999zyhKqkFVOX = Arrays.copyOf(iArr, i4);
        }
        int[] iArr2 = this.f41999zyhKqkFVOX;
        int i5 = this.f41998EcrQTnpuWeUzy;
        iArr2[i5] = i;
        this.f41998EcrQTnpuWeUzy = i5 + 1;
        return this;
    }
}
