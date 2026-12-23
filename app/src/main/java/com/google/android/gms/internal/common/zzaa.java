package com.google.android.gms.internal.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class zzaa extends zzab {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f45382ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object[] f45383zyhKqkFVOX = new Object[4];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f45381EcrQTnpuWeUzy = 0;

    public zzaa(int i) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaa m41438zyhKqkFVOX(Object obj) {
        int i;
        obj.getClass();
        int length = this.f45383zyhKqkFVOX.length;
        int i2 = this.f45381EcrQTnpuWeUzy;
        int i3 = i2 + 1;
        if (i3 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i3 <= length) {
            i = length;
        } else {
            i = (length >> 1) + length + 1;
            if (i < i3) {
                int iHighestOneBit = Integer.highestOneBit(i2);
                i = iHighestOneBit + iHighestOneBit;
            }
            if (i < 0) {
                i = Integer.MAX_VALUE;
            }
        }
        if (i > length || this.f45382ixm) {
            this.f45383zyhKqkFVOX = Arrays.copyOf(this.f45383zyhKqkFVOX, i);
            this.f45382ixm = false;
        }
        Object[] objArr = this.f45383zyhKqkFVOX;
        int i4 = this.f45381EcrQTnpuWeUzy;
        this.f45381EcrQTnpuWeUzy = i4 + 1;
        objArr[i4] = obj;
        return this;
    }
}
