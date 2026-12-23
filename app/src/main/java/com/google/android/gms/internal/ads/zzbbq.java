package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbbq implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbbs f29012EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ int f29013hKqkFVOX;

    public zzbbq(zzbbs zzbbsVar, int i, boolean z) {
        this.f29013hKqkFVOX = i;
        Objects.requireNonNull(zzbbsVar);
        this.f29012EcrQTnpuWeUz = zzbbsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaym zzaymVarM36518zyhKqkFVOX;
        int i = this.f29013hKqkFVOX;
        zzbbs zzbbsVar = this.f29012EcrQTnpuWeUz;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzbbsVar.f29026zyhKqkFVOX;
            zzaymVarM36518zyhKqkFVOX = zzfxn.m36518zyhKqkFVOX(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzaymVarM36518zyhKqkFVOX = null;
        }
        zzbbs zzbbsVar2 = this.f29012EcrQTnpuWeUz;
        zzbbsVar2.m30745DjtfZsNJMl(zzaymVarM36518zyhKqkFVOX);
        int i2 = this.f29013hKqkFVOX;
        if (i2 < 4) {
            if (zzaymVarM36518zyhKqkFVOX != null && zzaymVarM36518zyhKqkFVOX.m30513fZsNJMlCix() && !zzaymVarM36518zyhKqkFVOX.m30551DjtfZsNJ().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzaymVarM36518zyhKqkFVOX.m30525xad4fce11() && zzaymVarM36518zyhKqkFVOX.m30527xb182ba07().m30620SAaYbLdH() && zzaymVarM36518zyhKqkFVOX.m30527xb182ba07().m30621zyhK() != -2) {
                return;
            }
            zzbbsVar2.m30742EcrQTnpuWeU(i2 + 1, true);
        }
    }
}
