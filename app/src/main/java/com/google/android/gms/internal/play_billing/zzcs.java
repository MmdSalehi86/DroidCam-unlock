package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
final class zzcs implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcr f47027EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Future f47028hKqkFVOX;

    public zzcs(Future future, zzcr zzcrVar) {
        this.f47028hKqkFVOX = future;
        this.f47027EcrQTnpuWeUz = zzcrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thM44054zyhKqkFVOX;
        Future future = this.f47028hKqkFVOX;
        if ((future instanceof zzde) && (thM44054zyhKqkFVOX = zzdf.m44054zyhKqkFVOX((zzde) future)) != null) {
            this.f47027EcrQTnpuWeUz.mo17554zyhKqkFVOX(thM44054zyhKqkFVOX);
            return;
        }
        try {
            boolean zIsDone = future.isDone();
            boolean z = false;
            Future future2 = future;
            if (!zIsDone) {
                throw new IllegalStateException(zzbi.m43954EcrQTnpuWeUzy("Future was expected to be done: %s", future));
            }
            while (true) {
                try {
                    obj = future2.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    future2 = future2;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            this.f47027EcrQTnpuWeUz.mo17553EcrQTnpuWeUzy(obj);
        } catch (ExecutionException e) {
            this.f47027EcrQTnpuWeUz.mo17554zyhKqkFVOX(e.getCause());
        } catch (Throwable th2) {
            this.f47027EcrQTnpuWeUz.mo17554zyhKqkFVOX(th2);
        }
    }

    public final String toString() {
        zzbb zzbbVarM43938zyhKqkFVOX = zzbd.m43938zyhKqkFVOX(this);
        zzbbVarM43938zyhKqkFVOX.m43937zyhKqkFVOX(this.f47027EcrQTnpuWeUz);
        return zzbbVarM43938zyhKqkFVOX.toString();
    }
}
