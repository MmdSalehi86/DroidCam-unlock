package com.dev47apps.obsdroidcam;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0338Uf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Proxy f17952EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InetSocketAddress f17953ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1569RSAaYbLdHg f17954zyhKqkFVOX;

    public C0338Uf(C1569RSAaYbLdHg c1569RSAaYbLdHg, Proxy proxy, InetSocketAddress inetSocketAddress) {
        N.m18278jtfZsNJMlC(c1569RSAaYbLdHg, "address");
        N.m18278jtfZsNJMlC(proxy, "proxy");
        N.m18278jtfZsNJMlC(inetSocketAddress, "socketAddress");
        this.f17954zyhKqkFVOX = c1569RSAaYbLdHg;
        this.f17952EcrQTnpuWeUzy = proxy;
        this.f17953ixm = inetSocketAddress;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0338Uf)) {
            return false;
        }
        C0338Uf c0338Uf = (C0338Uf) obj;
        return N.m18265EcrQTnpuWeUzy(c0338Uf.f17954zyhKqkFVOX, this.f17954zyhKqkFVOX) && N.m18265EcrQTnpuWeUzy(c0338Uf.f17952EcrQTnpuWeUzy, this.f17952EcrQTnpuWeUzy) && N.m18265EcrQTnpuWeUzy(c0338Uf.f17953ixm, this.f17953ixm);
    }

    public int hashCode() {
        return ((((527 + this.f17954zyhKqkFVOX.hashCode()) * 31) + this.f17952EcrQTnpuWeUzy.hashCode()) * 31) + this.f17953ixm.hashCode();
    }

    public String toString() {
        return "Route{" + this.f17953ixm + '}';
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Proxy m19052EcrQTnpuWeUzy() {
        return this.f17952EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InetSocketAddress m19053RSAaYb() {
        return this.f17953ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m19054ixm() {
        return this.f17954zyhKqkFVOX.m22316YbLdHgwGPDjtfZsN() != null && this.f17952EcrQTnpuWeUzy.type() == Proxy.Type.HTTP;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1569RSAaYbLdHg m19055zyhKqkFVOX() {
        return this.f17954zyhKqkFVOX;
    }
}
