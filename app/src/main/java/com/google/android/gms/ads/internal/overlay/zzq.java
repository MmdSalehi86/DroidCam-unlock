package com.google.android.gms.ads.internal.overlay;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzq implements Callable {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f24318zyhKqkFVOX;

    public zzq(long j) {
        this.f24318zyhKqkFVOX = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (AdOverlayInfoParcel.f24226LdHgwGPDjtfZ.remove(Long.valueOf(this.f24318zyhKqkFVOX)) == null) {
            return null;
        }
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(new Exception("Key was non-null in AdOverlayObjectsCleanupTask"), "AdOverlayObjectsCleanupTask");
        return null;
    }
}
