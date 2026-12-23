package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
final class zzhw extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f48207VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhy f48208RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f48209EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f48210hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhw(zzhy zzhyVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        Objects.requireNonNull(zzhyVar);
        this.f48208RSAaY = zzhyVar;
        Preconditions.m28484qkFVOXoB(str);
        long andIncrement = zzhy.f48215YbLdHgwGPDjtfZsN.getAndIncrement();
        this.f48210hKqkFVOX = andIncrement;
        this.f48207VOXoBRSAa = str;
        this.f48209EcrQTnpuWeUz = z;
        if (andIncrement == Long.MAX_VALUE) {
            zzhyVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzhw zzhwVar = (zzhw) obj;
        boolean z = zzhwVar.f48209EcrQTnpuWeUz;
        boolean z2 = this.f48209EcrQTnpuWeUz;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = this.f48210hKqkFVOX;
        long j2 = zzhwVar.f48210hKqkFVOX;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f48208RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44908EcrQTnpuWeUzy("Two tasks share the same index. index", Long.valueOf(j));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.f48208RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy(this.f48207VOXoBRSAa, th);
        if ((th instanceof zzhu) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhw(zzhy zzhyVar, Callable callable, boolean z, String str) {
        super(callable);
        Objects.requireNonNull(zzhyVar);
        this.f48208RSAaY = zzhyVar;
        Preconditions.m28484qkFVOXoB("Task exception on worker thread");
        long andIncrement = zzhy.f48215YbLdHgwGPDjtfZsN.getAndIncrement();
        this.f48210hKqkFVOX = andIncrement;
        this.f48207VOXoBRSAa = "Task exception on worker thread";
        this.f48209EcrQTnpuWeUz = z;
        if (andIncrement == Long.MAX_VALUE) {
            zzhyVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Tasks index overflow");
        }
    }
}
