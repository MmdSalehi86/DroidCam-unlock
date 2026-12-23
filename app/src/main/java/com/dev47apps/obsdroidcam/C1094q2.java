package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1094q2 implements InterfaceC0364Yd {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f19852ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile InterfaceC0364Yd f19853EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile Object f19854zyhKqkFVOX = f19852ixm;

    public C1094q2(InterfaceC0364Yd interfaceC0364Yd) {
        this.f19853EcrQTnpuWeUzy = interfaceC0364Yd;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
    public Object get() {
        Object obj;
        Object obj2 = this.f19854zyhKqkFVOX;
        Object obj3 = f19852ixm;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f19854zyhKqkFVOX;
                if (obj == obj3) {
                    obj = this.f19853EcrQTnpuWeUzy.get();
                    this.f19854zyhKqkFVOX = obj;
                    this.f19853EcrQTnpuWeUzy = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
