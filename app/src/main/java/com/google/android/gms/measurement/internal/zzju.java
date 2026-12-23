package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzju implements Executor {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzli f48386hKqkFVOX;

    public zzju(zzli zzliVar) {
        Objects.requireNonNull(zzliVar);
        this.f48386hKqkFVOX = zzliVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f48386hKqkFVOX.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(runnable);
    }
}
