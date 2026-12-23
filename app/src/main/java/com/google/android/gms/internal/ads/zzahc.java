package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahc {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzahc f26786ixm = new zzahc(0, 0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f26787EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f26788zyhKqkFVOX;

    public zzahc(long j, long j2) {
        this.f26788zyhKqkFVOX = j;
        this.f26787EcrQTnpuWeUzy = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahc.class == obj.getClass()) {
            zzahc zzahcVar = (zzahc) obj;
            if (this.f26788zyhKqkFVOX == zzahcVar.f26788zyhKqkFVOX && this.f26787EcrQTnpuWeUzy == zzahcVar.f26787EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f26788zyhKqkFVOX) * 31) + ((int) this.f26787EcrQTnpuWeUzy);
    }

    public final String toString() {
        long j = this.f26788zyhKqkFVOX;
        int length = String.valueOf(j).length();
        long j2 = this.f26787EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(j2).length() + 1);
        sb.append("[timeUs=");
        sb.append(j);
        sb.append(", position=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
