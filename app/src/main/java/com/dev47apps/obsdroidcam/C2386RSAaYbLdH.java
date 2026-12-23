package com.dev47apps.obsdroidcam;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㮔R㺜S㘴A㖅Ñ㧚a㹏ê㶿ã㘓æቄYᥒÐ㔭b㴔Ó㲿LジdㄉHᩉì, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2386RSAaYbLdH {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C0314Re f23287zyhKqkFVOX;

    public C2386RSAaYbLdH(C0314Re c0314Re) {
        N.m18278jtfZsNJMlC(c0314Re, "delegate");
        this.f23287zyhKqkFVOX = c0314Re;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C0314Re m25705zyhKqkFVOX() {
        return this.f23287zyhKqkFVOX;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2386RSAaYbLdH(int i, long j, TimeUnit timeUnit) {
        this(new C0314Re(Ml.f17324lCixm, i, j, timeUnit));
        N.m18278jtfZsNJMlC(timeUnit, "timeUnit");
    }

    public C2386RSAaYbLdH() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
