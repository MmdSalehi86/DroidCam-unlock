package com.dev47apps.obsdroidcam;

import java.io.IOException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᾓøᚚT㤠n㷗ÌᘝpⵙuᑌWᘻõἫe㾆UᵮÈ㝜ÉṽÚᏌzㅆûⵗy㦓Å㺆Ã㧠Äლï㣺ÝᖍhᆵôⱃK㐦ÏᨒÂᘫq㼥Í, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1908TnpuWeUzyhKq implements Rj {
    public final Rj delegate;

    public AbstractC1908TnpuWeUzyhKq(Rj rj) {
        N.m18278jtfZsNJMlC(rj, "delegate");
        this.delegate = rj;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final Rj m24049deprecated_delegate() {
        return this.delegate;
    }

    @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        this.delegate.close();
    }

    public final Rj delegate() {
        return this.delegate;
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public long read(oBRSAaYbLdH obrsaaybldh, long j) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        return this.delegate.read(obrsaaybldh, j);
    }

    @Override // com.dev47apps.obsdroidcam.Rj
    public C1482ym timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
