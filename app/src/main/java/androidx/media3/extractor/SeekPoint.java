package androidx.media3.extractor;

/* JADX INFO: loaded from: classes.dex */
public final class SeekPoint {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final SeekPoint f11876ixm = new SeekPoint(0, 0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f11877EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f11878zyhKqkFVOX;

    public SeekPoint(long j, long j2) {
        this.f11878zyhKqkFVOX = j;
        this.f11877EcrQTnpuWeUzy = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SeekPoint.class == obj.getClass()) {
            SeekPoint seekPoint = (SeekPoint) obj;
            if (this.f11878zyhKqkFVOX == seekPoint.f11878zyhKqkFVOX && this.f11877EcrQTnpuWeUzy == seekPoint.f11877EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f11878zyhKqkFVOX) * 31) + ((int) this.f11877EcrQTnpuWeUzy);
    }

    public String toString() {
        return "[timeUs=" + this.f11878zyhKqkFVOX + ", position=" + this.f11877EcrQTnpuWeUzy + "]";
    }
}
