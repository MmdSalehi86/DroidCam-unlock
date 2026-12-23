package com.google.android.gms.internal.play_billing;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzda implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzdd f47034hKqkFVOX;

    public zzda(zzdd zzddVar) {
        this.f47034hKqkFVOX = zzddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcy zzcyVar;
        zzdd zzddVar = this.f47034hKqkFVOX;
        if (zzddVar == null || (zzcyVar = zzddVar.f47035lCixm) == null) {
            return;
        }
        this.f47034hKqkFVOX = null;
        if (zzcyVar.isDone()) {
            zzddVar.m44018DjtfZsNJMl(zzcyVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzddVar.f47036ZsNJMlCixm;
            zzddVar.f47036ZsNJMlCixm = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + SqRlGGiSd.OoLABAXoQfmt;
                    }
                } catch (Throwable th) {
                    zzddVar.m44022OXoBRSAaYbL(new zzdb(str, null));
                    throw th;
                }
            }
            zzddVar.m44022OXoBRSAaYbL(new zzdb(str + ": " + zzcyVar.toString(), null));
            zzcyVar.cancel(true);
        } catch (Throwable th2) {
            zzcyVar.cancel(true);
            throw th2;
        }
    }
}
