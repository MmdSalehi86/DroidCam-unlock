package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgen implements zzgel {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Queue f40654EcrQTnpuWeUzy = new PriorityQueue();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f40655zyhKqkFVOX;

    public zzgen(Executor executor, zzgcn zzgcnVar) {
        this.f40655zyhKqkFVOX = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzgel
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo36917EcrQTnpuWeUzy() {
        Queue queue = this.f40654EcrQTnpuWeUzy;
        synchronized (queue) {
            try {
                if (queue.isEmpty()) {
                    return;
                }
                PriorityQueue priorityQueue = new PriorityQueue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (zzgep zzgepVar = (zzgep) queue.peek(); zzgepVar != null && zzgepVar.f40658EcrQTnpuWeUz <= jCurrentTimeMillis; zzgepVar = (zzgep) queue.peek()) {
                    priorityQueue.add(zzgepVar);
                }
                Iterator it = priorityQueue.iterator();
                while (it.hasNext()) {
                    try {
                        this.f40655zyhKqkFVOX.execute(((zzgep) it.next()).f40659hKqkFVOX);
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgel
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo36918zyhKqkFVOX(Runnable runnable, long j) {
        if (j <= 0) {
            this.f40655zyhKqkFVOX.execute(runnable);
            return;
        }
        zzgep zzgepVar = new zzgep(runnable, System.currentTimeMillis() + j);
        Queue queue = this.f40654EcrQTnpuWeUzy;
        synchronized (queue) {
            queue.add(zzgepVar);
        }
    }
}
