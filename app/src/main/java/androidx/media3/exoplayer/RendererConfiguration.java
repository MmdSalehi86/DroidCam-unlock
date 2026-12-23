package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final class RendererConfiguration {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final RendererConfiguration f9168ixm = new RendererConfiguration(0, false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f9169EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f9170zyhKqkFVOX;

    public RendererConfiguration(int i, boolean z) {
        this.f9170zyhKqkFVOX = i;
        this.f9169EcrQTnpuWeUzy = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RendererConfiguration.class == obj.getClass()) {
            RendererConfiguration rendererConfiguration = (RendererConfiguration) obj;
            if (this.f9170zyhKqkFVOX == rendererConfiguration.f9170zyhKqkFVOX && this.f9169EcrQTnpuWeUzy == rendererConfiguration.f9169EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f9170zyhKqkFVOX << 1) + (this.f9169EcrQTnpuWeUzy ? 1 : 0);
    }
}
