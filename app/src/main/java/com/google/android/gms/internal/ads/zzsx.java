package com.google.android.gms.internal.ads;

import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzsx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AudioTrack$StreamEventCallback f44545EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzsy f44546ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Handler f44547zyhKqkFVOX;

    public /* synthetic */ zzsx(zzsy zzsyVar, byte[] bArr) {
        Objects.requireNonNull(zzsyVar);
        this.f44546ixm = zzsyVar;
        final Handler handlerM35705LdHgwGPDjtfZsNJM = zzfl.m35705LdHgwGPDjtfZsNJM(null);
        this.f44547zyhKqkFVOX = handlerM35705LdHgwGPDjtfZsNJM;
        zzsv zzsvVar = new zzsv(this);
        this.f44545EcrQTnpuWeUzy = zzsvVar;
        Objects.requireNonNull(handlerM35705LdHgwGPDjtfZsNJM);
        zzsyVar.m40817DjtfZsNJMl().registerStreamEventCallback(new Executor() { // from class: com.google.android.gms.internal.ads.zzsw
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handlerM35705LdHgwGPDjtfZsNJM.post(runnable);
            }
        }, zzsvVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m40811zyhKqkFVOX() {
        this.f44546ixm.m40817DjtfZsNJMl().unregisterStreamEventCallback(this.f44545EcrQTnpuWeUzy);
        this.f44547zyhKqkFVOX.removeCallbacksAndMessages(null);
    }
}
