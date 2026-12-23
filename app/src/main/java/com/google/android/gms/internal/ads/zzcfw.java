package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class zzcfw implements InterfaceFutureC0647g3 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzhcp f31548hKqkFVOX = zzhcp.m37831LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final boolean m32323zyhKqkFVOX(boolean z) {
        if (!z) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
        }
        return z;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.f31548hKqkFVOX.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f31548hKqkFVOX.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31548hKqkFVOX.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31548hKqkFVOX.isDone();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m32324EcrQTnpuWeUzy(Object obj) {
        boolean zMo36787fZsNJMl = this.f31548hKqkFVOX.mo36787fZsNJMl(obj);
        m32323zyhKqkFVOX(zMo36787fZsNJMl);
        return zMo36787fZsNJMl;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        this.f31548hKqkFVOX.mo2251qkFVOXoB(runnable, executor);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m32325ixm(Throwable th) {
        boolean zMo36788YbLdHgwGPDjtfZsN = this.f31548hKqkFVOX.mo36788YbLdHgwGPDjtfZsN(th);
        m32323zyhKqkFVOX(zMo36788YbLdHgwGPDjtfZsN);
        return zMo36788YbLdHgwGPDjtfZsN;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f31548hKqkFVOX.get(j, timeUnit);
    }
}
