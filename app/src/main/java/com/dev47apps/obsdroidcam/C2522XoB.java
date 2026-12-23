package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸻ØㅫX㹿ÞᓙöᱝÒ㘁äⷎo㠎B㟆í㲴ü㰹Î㠤Ô㑸ý, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2522XoB implements InterfaceC0785j8 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C2522XoB f23512zyhKqkFVOX = new C2522XoB();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static C2522XoB m25970ixm() {
        return f23512zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0785j8
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo17547EcrQTnpuWeUzy(Class cls) {
        return BRSAaYbLdHgw.class.isAssignableFrom(cls);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0785j8
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceC0742i8 mo17548zyhKqkFVOX(Class cls) {
        if (!BRSAaYbLdHgw.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC0742i8) BRSAaYbLdHgw.getDefaultInstance(cls.asSubclass(BRSAaYbLdHgw.class)).buildMessageInfo();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }
}
