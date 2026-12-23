package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeu {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzeu f38304ixm = new zzeu(-1, -1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f38305EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f38306zyhKqkFVOX;

    static {
        new zzeu(0, 0);
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzeu(int i, int i2) {
        boolean z = false;
        if ((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0)) {
            z = true;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        this.f38306zyhKqkFVOX = i;
        this.f38305EcrQTnpuWeUzy = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzeu) {
            zzeu zzeuVar = (zzeu) obj;
            if (this.f38306zyhKqkFVOX == zzeuVar.f38306zyhKqkFVOX && this.f38305EcrQTnpuWeUzy == zzeuVar.f38305EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f38306zyhKqkFVOX;
        return ((i >>> 16) | (i << 16)) ^ this.f38305EcrQTnpuWeUzy;
    }

    public final String toString() {
        int i = this.f38306zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f38305EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(i2).length());
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m35221EcrQTnpuWeUzy() {
        return this.f38305EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m35222zyhKqkFVOX() {
        return this.f38306zyhKqkFVOX;
    }
}
