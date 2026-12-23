package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbu {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzbt f46969ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object[] f46970zyhKqkFVOX = new Object[8];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f46968EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbv m43977EcrQTnpuWeUzy() {
        zzbt zzbtVar = this.f46969ixm;
        if (zzbtVar != null) {
            throw zzbtVar.m43976zyhKqkFVOX();
        }
        zzce zzceVarM44006qkFVOXoBRSAaY = zzce.m44006qkFVOXoBRSAaY(this.f46968EcrQTnpuWeUzy, this.f46970zyhKqkFVOX, this);
        zzbt zzbtVar2 = this.f46969ixm;
        if (zzbtVar2 == null) {
            return zzceVarM44006qkFVOXoBRSAaY;
        }
        throw zzbtVar2.m43976zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbu m43978zyhKqkFVOX(Object obj, Object obj2) {
        int i = this.f46968EcrQTnpuWeUzy + 1;
        Object[] objArr = this.f46970zyhKqkFVOX;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 > length) {
                length = length + (length >> 1) + 1;
                if (length < i2) {
                    int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                    length = iHighestOneBit + iHighestOneBit;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            this.f46970zyhKqkFVOX = Arrays.copyOf(objArr, length);
        }
        zzbn.m43960zyhKqkFVOX(obj, obj2);
        Object[] objArr2 = this.f46970zyhKqkFVOX;
        int i3 = this.f46968EcrQTnpuWeUzy;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.f46968EcrQTnpuWeUzy = i3 + 1;
        return this;
    }
}
