package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes3.dex */
public final class A4 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final AbstractC1456y4 f16470EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final A4 f16471zyhKqkFVOX;

    static {
        A4 a4 = new A4();
        f16471zyhKqkFVOX = a4;
        AbstractC1526zl.m22031jtfZsNJMlC("kotlinx.coroutines.fast.service.loader", true);
        f16470EcrQTnpuWeUzy = a4.m16922zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AbstractC1456y4 m16922zyhKqkFVOX() {
        Object next;
        AbstractC1456y4 abstractC1456y4M16984oBRSAaY;
        try {
            List listM17252RSAaYbLdHgwGP = AbstractC0205Dh.m17252RSAaYbLdHgwGP(AbstractC0189Bh.m17123RSAaYb(ServiceLoader.load(InterfaceC1501z4.class, InterfaceC1501z4.class.getClassLoader()).iterator()));
            Iterator it = listM17252RSAaYbLdHgwGP.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo22003ixm = ((InterfaceC1501z4) next).mo22003ixm();
                    do {
                        Object next2 = it.next();
                        int iMo22003ixm2 = ((InterfaceC1501z4) next2).mo22003ixm();
                        if (iMo22003ixm < iMo22003ixm2) {
                            next = next2;
                            iMo22003ixm = iMo22003ixm2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC1501z4 interfaceC1501z4 = (InterfaceC1501z4) next;
            if (interfaceC1501z4 != null && (abstractC1456y4M16984oBRSAaY = B4.m16984oBRSAaY(interfaceC1501z4, listM17252RSAaYbLdHgwGP)) != null) {
                return abstractC1456y4M16984oBRSAaY;
            }
            return B4.m16980EcrQTnpuWeUzy(null, null, 3, null);
        } catch (Throwable th) {
            return B4.m16980EcrQTnpuWeUzy(th, null, 2, null);
        }
    }
}
