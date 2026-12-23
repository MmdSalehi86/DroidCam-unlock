package com.google.android.gms.internal.ads;

import android.os.Build;
import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseBooleanArray f44502zyhKqkFVOX;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f44502zyhKqkFVOX.equals(zzsVar.f44502zyhKqkFVOX);
        }
        SparseBooleanArray sparseBooleanArray = this.f44502zyhKqkFVOX;
        if (sparseBooleanArray.size() != zzsVar.f44502zyhKqkFVOX.size()) {
            return false;
        }
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            if (m40761ixm(i) != zzsVar.m40761ixm(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f44502zyhKqkFVOX.hashCode();
        }
        SparseBooleanArray sparseBooleanArray = this.f44502zyhKqkFVOX;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            size = (size * 31) + m40761ixm(i);
        }
        return size;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m40760EcrQTnpuWeUzy() {
        return this.f44502zyhKqkFVOX.size();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m40761ixm(int i) {
        SparseBooleanArray sparseBooleanArray = this.f44502zyhKqkFVOX;
        zzgtj.m37384qkFVOXoB(i, sparseBooleanArray.size(), "index");
        return sparseBooleanArray.keyAt(i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m40762zyhKqkFVOX(int i) {
        return this.f44502zyhKqkFVOX.get(i);
    }
}
