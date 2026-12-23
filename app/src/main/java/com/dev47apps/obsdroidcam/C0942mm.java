package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0942mm {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0942mm f19545zyhKqkFVOX = new C0942mm();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final ThreadLocal f19544EcrQTnpuWeUzy = AbstractC0987nm.m20910zyhKqkFVOX(new C0673gl("ThreadLocalEventLoop"));

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AbstractC1954hKqkFVOX m20803EcrQTnpuWeUzy() {
        ThreadLocal threadLocal = f19544EcrQTnpuWeUzy;
        AbstractC1954hKqkFVOX abstractC1954hKqkFVOX = (AbstractC1954hKqkFVOX) threadLocal.get();
        if (abstractC1954hKqkFVOX != null) {
            return abstractC1954hKqkFVOX;
        }
        AbstractC1954hKqkFVOX abstractC1954hKqkFVOXM22147zyhKqkFVOX = crQTnpuWeU.m22147zyhKqkFVOX();
        threadLocal.set(abstractC1954hKqkFVOXM22147zyhKqkFVOX);
        return abstractC1954hKqkFVOXM22147zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m20804RSAaYb(AbstractC1954hKqkFVOX abstractC1954hKqkFVOX) {
        f19544EcrQTnpuWeUzy.set(abstractC1954hKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m20805ixm() {
        f19544EcrQTnpuWeUzy.set(null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AbstractC1954hKqkFVOX m20806zyhKqkFVOX() {
        return (AbstractC1954hKqkFVOX) f19544EcrQTnpuWeUzy.get();
    }
}
