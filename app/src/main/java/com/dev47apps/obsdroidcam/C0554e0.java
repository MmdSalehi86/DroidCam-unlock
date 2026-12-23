package com.dev47apps.obsdroidcam;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0554e0 implements InterfaceC0277Mh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InputStreamReader f18869zyhKqkFVOX;

    public C0554e0(InputStream inputStream, Charset charset) {
        N.m18278jtfZsNJMlC(inputStream, "stream");
        N.m18278jtfZsNJMlC(charset, "charset");
        this.f18869zyhKqkFVOX = new InputStreamReader(inputStream, charset);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0277Mh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo18191zyhKqkFVOX(char[] cArr, int i, int i2) {
        N.m18278jtfZsNJMlC(cArr, "buffer");
        return this.f18869zyhKqkFVOX.read(cArr, i, i2);
    }

    public /* synthetic */ C0554e0(InputStream inputStream, Charset charset, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(inputStream, (i & 2) != 0 ? EcrQTnpu.f22756EcrQTnpuWeUzy : charset);
    }
}
