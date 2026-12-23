package com.dev47apps.obsdroidcam;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface Rj extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close();

    long read(oBRSAaYbLdH obrsaaybldh, long j);

    C1482ym timeout();
}
