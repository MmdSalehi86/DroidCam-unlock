package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙺiᕣx㲌mጼËṠëⲐᜈḜ㤟㥜ᬲᓲ㽮㻗ᨌἳ㥆㘷㳓ᶇᒧ㮮Ვᳺ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1689ixm implements InterfaceC0357Xd {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f21100ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Object f21101EcrQTnpuWeUzy = f21100ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile InterfaceC0357Xd f21102zyhKqkFVOX;

    public C1689ixm(InterfaceC0357Xd interfaceC0357Xd) {
        this.f21102zyhKqkFVOX = interfaceC0357Xd;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Object m22945EcrQTnpuWeUzy(Object obj, Object obj2) {
        if (obj == f21100ixm || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceC0357Xd m22946zyhKqkFVOX(InterfaceC0357Xd interfaceC0357Xd) {
        AbstractC0356Xc.m19345EcrQTnpuWeUzy(interfaceC0357Xd);
        return interfaceC0357Xd instanceof C1689ixm ? interfaceC0357Xd : new C1689ixm(interfaceC0357Xd);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0357Xd
    public Object get() {
        Object obj;
        Object obj2 = this.f21101EcrQTnpuWeUzy;
        Object obj3 = f21100ixm;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f21101EcrQTnpuWeUzy;
                if (obj == obj3) {
                    obj = this.f21102zyhKqkFVOX.get();
                    this.f21101EcrQTnpuWeUzy = m22945EcrQTnpuWeUzy(this.f21101EcrQTnpuWeUzy, obj);
                    this.f21102zyhKqkFVOX = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
