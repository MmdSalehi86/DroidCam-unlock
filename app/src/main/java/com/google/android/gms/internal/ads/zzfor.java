package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfor implements InterfaceFutureC0647g3 {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f39627VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f39628EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f39629hKqkFVOX;

    public zzfor(Object obj, String str, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        this.f39629hKqkFVOX = obj;
        this.f39628EcrQTnpuWeUz = str;
        this.f39627VOXoBRSAa = interfaceFutureC0647g3;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f39627VOXoBRSAa.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f39627VOXoBRSAa.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f39627VOXoBRSAa.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f39627VOXoBRSAa.isDone();
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String str = this.f39628EcrQTnpuWeUz;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
        sb.append(str);
        sb.append("@");
        sb.append(iIdentityHashCode);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m35880EcrQTnpuWeUzy() {
        return this.f39628EcrQTnpuWeUz;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        this.f39627VOXoBRSAa.mo2251qkFVOXoB(runnable, executor);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object m35881zyhKqkFVOX() {
        return this.f39629hKqkFVOX;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f39627VOXoBRSAa.get(j, timeUnit);
    }
}
