package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0457bs {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1580xm f18489EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC0762il f18490RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0635fs f18491ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f18492zyhKqkFVOX;

    public C0457bs(Executor executor, InterfaceC1580xm interfaceC1580xm, InterfaceC0635fs interfaceC0635fs, InterfaceC0762il interfaceC0762il) {
        this.f18492zyhKqkFVOX = executor;
        this.f18489EcrQTnpuWeUzy = interfaceC1580xm;
        this.f18491ixm = interfaceC0635fs;
        this.f18490RSAaYb = interfaceC0762il;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ Object m19732zyhKqkFVOX(C0457bs c0457bs) {
        Iterator it = c0457bs.f18489EcrQTnpuWeUzy.mo17121hKqkFVOX().iterator();
        while (it.hasNext()) {
            c0457bs.f18491ixm.mo20312zyhKqkFVOX((AbstractC0585en) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m19733ixm() {
        this.f18492zyhKqkFVOX.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.Zr
            @Override // java.lang.Runnable
            public final void run() {
                C0457bs c0457bs = this.f18334hKqkFVOX;
                c0457bs.f18490RSAaYb.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.as
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                    public final Object execute() {
                        return C0457bs.m19732zyhKqkFVOX(c0457bs);
                    }
                });
            }
        });
    }
}
