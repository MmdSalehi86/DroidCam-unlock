package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zabd extends zabw {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f25420zyhKqkFVOX;

    public zabd(zabe zabeVar) {
        this.f25420zyhKqkFVOX = new WeakReference(zabeVar);
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28191zyhKqkFVOX() {
        zabe zabeVar = (zabe) this.f25420zyhKqkFVOX.get();
        if (zabeVar == null) {
            return;
        }
        zabe.m28196ixm(zabeVar);
    }
}
