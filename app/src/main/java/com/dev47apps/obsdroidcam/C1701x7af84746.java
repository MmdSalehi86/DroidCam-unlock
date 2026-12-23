package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛈßᤂv㵪IᐡóᶖÊᛞÜ㷔Æㆎªⱌº㮭E㮙c㶥r㰔î㰲Q㘞øᔸT㕃nᲙÌ㴌pኟuⲘW㡢õ㴯eᾹUẪÈᨐÉャÚᲚzᗏûㆊy㤇ÅⰯÃㅰÄ〸ïᲁÝ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1701x7af84746 extends AbstractC1549xa5e45888 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f21181EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AbstractC1549xa5e45888.zyhKqkFVOX f21182zyhKqkFVOX;

    public C1701x7af84746(AbstractC1549xa5e45888.zyhKqkFVOX zyhkqkfvox, long j) {
        if (zyhkqkfvox == null) {
            throw new NullPointerException("Null status");
        }
        this.f21182zyhKqkFVOX = zyhkqkfvox;
        this.f21181EcrQTnpuWeUzy = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1549xa5e45888) {
            AbstractC1549xa5e45888 abstractC1549xa5e45888 = (AbstractC1549xa5e45888) obj;
            if (this.f21182zyhKqkFVOX.equals(abstractC1549xa5e45888.mo22137ixm()) && this.f21181EcrQTnpuWeUzy == abstractC1549xa5e45888.mo22136EcrQTnpuWeUzy()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f21182zyhKqkFVOX.hashCode() ^ 1000003) * 1000003;
        long j = this.f21181EcrQTnpuWeUzy;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f21182zyhKqkFVOX + ", nextRequestWaitMillis=" + this.f21181EcrQTnpuWeUzy + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1549xa5e45888
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo22136EcrQTnpuWeUzy() {
        return this.f21181EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1549xa5e45888
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public AbstractC1549xa5e45888.zyhKqkFVOX mo22137ixm() {
        return this.f21182zyhKqkFVOX;
    }
}
