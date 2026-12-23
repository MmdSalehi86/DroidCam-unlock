package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class S3 implements Iterator, K1 {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return Long.valueOf(nextLong());
    }

    public abstract long nextLong();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
