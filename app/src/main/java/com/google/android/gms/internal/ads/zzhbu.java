package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbu implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzhbt f42075EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Future f42076hKqkFVOX;

    public zzhbu(Future future, zzhbt zzhbtVar) {
        this.f42076hKqkFVOX = future;
        this.f42075EcrQTnpuWeUz = zzhbtVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thM37838zyhKqkFVOX;
        Future future = this.f42076hKqkFVOX;
        if ((future instanceof zzhcy) && (thM37838zyhKqkFVOX = zzhcz.m37838zyhKqkFVOX((zzhcy) future)) != null) {
            this.f42075EcrQTnpuWeUz.mo27619zyhKqkFVOX(thM37838zyhKqkFVOX);
            return;
        }
        try {
            this.f42075EcrQTnpuWeUz.mo27618EcrQTnpuWeUzy(zzhbw.m37801DjtfZsNJMl(future));
        } catch (ExecutionException e) {
            this.f42075EcrQTnpuWeUz.mo27619zyhKqkFVOX(e.getCause());
        } catch (Throwable th) {
            this.f42075EcrQTnpuWeUz.mo27619zyhKqkFVOX(th);
        }
    }

    public final String toString() {
        zzgtf zzgtfVarM37372EcrQTnpuWeUzy = zzgtg.m37372EcrQTnpuWeUzy(this);
        zzgtfVarM37372EcrQTnpuWeUzy.m37371zyhKqkFVOX(this.f42075EcrQTnpuWeUz);
        return zzgtfVarM37372EcrQTnpuWeUzy.toString();
    }
}
