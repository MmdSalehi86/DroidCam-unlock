package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㑼kᙌFᇤV㿰ç㕗OὌÕᖨØᨓXニÞᾕö㓷Òᙬäᙽo㣦B㚋íỼüᲬÎ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2081kFVOXoB {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ boolean m24705zyhKqkFVOX(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
