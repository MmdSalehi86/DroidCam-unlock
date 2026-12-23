package com.dev47apps.obsdroidcam;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class B4 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ AbstractC1415x8 m16980EcrQTnpuWeUzy(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return m16983zyhKqkFVOX(th, str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Void m16981RSAaYb() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean m16982ixm(AbstractC1456y4 abstractC1456y4) {
        return abstractC1456y4.mo21949qkFVOXoB() instanceof AbstractC1415x8;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final AbstractC1415x8 m16983zyhKqkFVOX(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        m16981RSAaYb();
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final AbstractC1456y4 m16984oBRSAaY(InterfaceC1501z4 interfaceC1501z4, List list) {
        try {
            return interfaceC1501z4.mo22002EcrQTnpuWeUzy(list);
        } catch (Throwable th) {
            return m16983zyhKqkFVOX(th, interfaceC1501z4.mo22004zyhKqkFVOX());
        }
    }
}
