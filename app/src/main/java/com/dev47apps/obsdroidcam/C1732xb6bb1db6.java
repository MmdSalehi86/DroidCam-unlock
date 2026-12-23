package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᡌoⵀBၐí㬻üⶼÎ㸃Ôᰓý㥵R㐟SᵜAሟÑ㢨aᾋê㓡ãὨæ㑙Y㒘Ð㕩b㫺Ó㑲Lデd㔆Hᰛìឣgᢆw㪒á㲼GᜯP㱌Dᒛj㻘Ç㭕t㚓â㾝Û, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1732xb6bb1db6 extends G2 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f21347EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f21348zyhKqkFVOX;

    public C1732xb6bb1db6(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f21348zyhKqkFVOX = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f21347EcrQTnpuWeUzy = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G2) {
            G2 g2 = (G2) obj;
            if (this.f21348zyhKqkFVOX.equals(g2.mo17535EcrQTnpuWeUzy()) && this.f21347EcrQTnpuWeUzy.equals(g2.mo17536ixm())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f21348zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ this.f21347EcrQTnpuWeUzy.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f21348zyhKqkFVOX + ", version=" + this.f21347EcrQTnpuWeUzy + "}";
    }

    @Override // com.dev47apps.obsdroidcam.G2
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public String mo17535EcrQTnpuWeUzy() {
        return this.f21348zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.G2
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public String mo17536ixm() {
        return this.f21347EcrQTnpuWeUzy;
    }
}
