package com.dev47apps.obsdroidcam;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㅸÍ㬟kₙFቘVḸçᅉOከÕⴽØ㣕X㠠Þ㵆öሁÒᖣäᲱoᥢBᚗí㡋üⷓÎ㥫Ô㕬ý㻻R㺗SくAᇮÑとa㣤ê㞄ã㟵æⱀYᮉÐ㑩b㞍Ó, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2056kFVOXoBRSAaYb implements InterfaceC2068oBRSA {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Future f22416zyhKqkFVOX;

    public C2056kFVOXoBRSAaYb(Future future) {
        this.f22416zyhKqkFVOX = future;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f22416zyhKqkFVOX + ']';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2068oBRSA
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo24029zyhKqkFVOX(Throwable th) {
        this.f22416zyhKqkFVOX.cancel(false);
    }
}
