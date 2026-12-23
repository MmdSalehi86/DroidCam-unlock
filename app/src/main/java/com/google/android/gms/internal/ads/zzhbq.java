package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhbq extends zzgwd implements Future {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return mo37792zyhKqkFVOX().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return mo37792zyhKqkFVOX().get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return mo37792zyhKqkFVOX().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return mo37792zyhKqkFVOX().isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzgwd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* bridge */ /* synthetic */ Object mo36299RSAaYb() {
        throw null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public abstract Future mo37792zyhKqkFVOX();

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return mo37792zyhKqkFVOX().get(j, timeUnit);
    }
}
