package com.dev47apps.obsdroidcam;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0440bb {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C1484yo m19705EcrQTnpuWeUzy(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Object obj, C1484yo c1484yo) throws IllegalAccessException, InvocationTargetException {
        try {
            interfaceC1907DjtfZs.invoke(obj);
            return c1484yo;
        } catch (Throwable th) {
            if (c1484yo != null && c1484yo.getCause() != th) {
                AbstractC2015x88314b18.m24459zyhKqkFVOX(c1484yo, th);
                return c1484yo;
            }
            return new C1484yo("Exception in undelivered element handler for " + obj, th);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ C1484yo m19706ixm(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Object obj, C1484yo c1484yo, int i, Object obj2) {
        if ((i & 2) != 0) {
            c1484yo = null;
        }
        return m19705EcrQTnpuWeUzy(interfaceC1907DjtfZs, obj, c1484yo);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m19707zyhKqkFVOX(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Object obj, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws IllegalAccessException, InvocationTargetException {
        C1484yo c1484yoM19705EcrQTnpuWeUzy = m19705EcrQTnpuWeUzy(interfaceC1907DjtfZs, obj, null);
        if (c1484yoM19705EcrQTnpuWeUzy != null) {
            AbstractC1982Cixm.m24360zyhKqkFVOX(interfaceC2263LdHgwGPDjt, c1484yoM19705EcrQTnpuWeUzy);
        }
    }
}
