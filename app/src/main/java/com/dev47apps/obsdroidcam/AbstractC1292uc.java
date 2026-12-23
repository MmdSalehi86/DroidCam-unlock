package com.dev47apps.obsdroidcam;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1292uc {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m21588zyhKqkFVOX(int i, int i2, InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(interfaceC0213Eh.mo17158qkFVOXoBRSAaY(i4));
            }
            i3 >>>= 1;
        }
        throw new C1370w8(arrayList, interfaceC0213Eh.mo17156zyhKqkFVOX());
    }
}
