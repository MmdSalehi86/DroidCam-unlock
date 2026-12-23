package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥖Ðⱺb㵎Ó㫑Lჰd㳲Hᣓìቊg㓁w㫓áᖦGᕎP㢉D㥥j㻸Çᢹt㙧âᛎÛ㾥f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2302bLdHgwGPDjtf {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ boolean m25476zyhKqkFVOX(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
