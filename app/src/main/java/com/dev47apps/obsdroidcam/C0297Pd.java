package com.dev47apps.obsdroidcam;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0297Pd {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final C0297Pd f17495ixm = new C0297Pd();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentMap f17496EcrQTnpuWeUzy = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC0353Wg f17497zyhKqkFVOX = new G4();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static C0297Pd m18448zyhKqkFVOX() {
        return f17495ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InterfaceC0346Vg m18449EcrQTnpuWeUzy(Class cls, InterfaceC0346Vg interfaceC0346Vg) {
        J.m17735EcrQTnpuWeUzy(cls, "messageType");
        J.m17735EcrQTnpuWeUzy(interfaceC0346Vg, "schema");
        return (InterfaceC0346Vg) this.f17496EcrQTnpuWeUzy.putIfAbsent(cls, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC0346Vg m18450RSAaYb(Object obj) {
        return m18451ixm(obj.getClass());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public InterfaceC0346Vg m18451ixm(Class cls) {
        InterfaceC0346Vg interfaceC0346VgM18449EcrQTnpuWeUzy;
        J.m17735EcrQTnpuWeUzy(cls, "messageType");
        InterfaceC0346Vg interfaceC0346VgMo17546zyhKqkFVOX = (InterfaceC0346Vg) this.f17496EcrQTnpuWeUzy.get(cls);
        return (interfaceC0346VgMo17546zyhKqkFVOX != null || (interfaceC0346VgM18449EcrQTnpuWeUzy = m18449EcrQTnpuWeUzy(cls, (interfaceC0346VgMo17546zyhKqkFVOX = this.f17497zyhKqkFVOX.mo17546zyhKqkFVOX(cls)))) == null) ? interfaceC0346VgMo17546zyhKqkFVOX : interfaceC0346VgM18449EcrQTnpuWeUzy;
    }
}
