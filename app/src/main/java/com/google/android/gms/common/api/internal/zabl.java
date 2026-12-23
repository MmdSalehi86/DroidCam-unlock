package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zabl implements BackgroundDetector.BackgroundStateChangeListener {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ GoogleApiManager f25464zyhKqkFVOX;

    public zabl(GoogleApiManager googleApiManager) {
        this.f25464zyhKqkFVOX = googleApiManager;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo22363zyhKqkFVOX(boolean z) {
        GoogleApiManager googleApiManager = this.f25464zyhKqkFVOX;
        googleApiManager.f25292OXoBRSAa.sendMessage(googleApiManager.f25292OXoBRSAa.obtainMessage(1, Boolean.valueOf(z)));
    }
}
