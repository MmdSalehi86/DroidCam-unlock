package com.google.android.gms.internal.ads;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcq implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzhcs f42095hKqkFVOX;

    public zzhcq(zzhcs zzhcsVar) {
        this.f42095hKqkFVOX = zzhcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37834zyhKqkFVO;
        String str = JmghxPSwNM.dnVQhtsjTJpF;
        zzhcs zzhcsVar = this.f42095hKqkFVOX;
        if (zzhcsVar == null || (interfaceFutureC0647g3M37834zyhKqkFVO = zzhcsVar.m37834zyhKqkFVO()) == null) {
            return;
        }
        this.f42095hKqkFVOX = null;
        if (interfaceFutureC0647g3M37834zyhKqkFVO.isDone()) {
            zzhcsVar.m37745xm(interfaceFutureC0647g3M37834zyhKqkFVO);
            return;
        }
        try {
            ScheduledFuture scheduledFutureM37833lCixm = zzhcsVar.m37833lCixm();
            zzhcsVar.m37835ZsNJMlCixm(null);
            String string = "Timed out";
            if (scheduledFutureM37833lCixm != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureM37833lCixm.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb.append("Timed out");
                        sb.append(str);
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    zzhcsVar.mo36788YbLdHgwGPDjtfZsN(new zzhcr(string, null));
                    throw th;
                }
            }
            String string2 = interfaceFutureC0647g3M37834zyhKqkFVO.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 2 + string2.length());
            sb2.append(string);
            sb2.append(": ");
            sb2.append(string2);
            zzhcsVar.mo36788YbLdHgwGPDjtfZsN(new zzhcr(sb2.toString(), null));
            interfaceFutureC0647g3M37834zyhKqkFVO.cancel(true);
        } catch (Throwable th2) {
            interfaceFutureC0647g3M37834zyhKqkFVO.cancel(true);
            throw th2;
        }
    }
}
