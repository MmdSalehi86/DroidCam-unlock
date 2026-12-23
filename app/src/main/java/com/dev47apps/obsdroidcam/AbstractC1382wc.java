package com.dev47apps.obsdroidcam;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1382wc {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int m21720zyhKqkFVOX(InterfaceC0213Eh interfaceC0213Eh, InterfaceC0213Eh[] interfaceC0213EhArr) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        N.m18278jtfZsNJMlC(interfaceC0213EhArr, "typeParams");
        int iHashCode = (interfaceC0213Eh.mo17156zyhKqkFVOX().hashCode() * 31) + Arrays.hashCode(interfaceC0213EhArr);
        Iterable iterableM17639zyhKqkFVOX = AbstractC0237Hh.m17639zyhKqkFVOX(interfaceC0213Eh);
        Iterator it = iterableM17639zyhKqkFVOX.iterator();
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strMo17156zyhKqkFVOX = ((InterfaceC0213Eh) it.next()).mo17156zyhKqkFVOX();
            if (strMo17156zyhKqkFVOX != null) {
                iHashCode3 = strMo17156zyhKqkFVOX.hashCode();
            }
            i = i2 + iHashCode3;
        }
        Iterator it2 = iterableM17639zyhKqkFVOX.iterator();
        while (it2.hasNext()) {
            int i3 = iHashCode2 * 31;
            AbstractC0261Kh abstractC0261KhMo17159oBRSAaY = ((InterfaceC0213Eh) it2.next()).mo17159oBRSAaY();
            iHashCode2 = i3 + (abstractC0261KhMo17159oBRSAaY != null ? abstractC0261KhMo17159oBRSAaY.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }
}
