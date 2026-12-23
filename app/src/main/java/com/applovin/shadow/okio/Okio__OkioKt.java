package com.applovin.shadow.okio;

import com.dev47apps.obsdroidcam.AbstractC0776j;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.N;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aC\u0010\u0010\u001a\u00028\u0001\"\u0010\b\u0000\u0010\f*\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\"\u0004\b\u0001\u0010\r*\u00028\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/applovin/shadow/okio/Source;", "Lcom/applovin/shadow/okio/BufferedSource;", "buffer", "(Lcom/applovin/shadow/okio/Source;)Lcom/applovin/shadow/okio/BufferedSource;", "Lcom/applovin/shadow/okio/Sink;", "Lcom/applovin/shadow/okio/BufferedSink;", "(Lcom/applovin/shadow/okio/Sink;)Lcom/applovin/shadow/okio/BufferedSink;", "blackhole", "()Lcom/applovin/shadow/okio/Sink;", "blackholeSink", "Ljava/io/Closeable;", "Lcom/applovin/shadow/okio/Closeable;", "T", "R", "Lkotlin/Function1;", "block", "use", "(Ljava/io/Closeable;Lcom/dev47apps/obsdroidcam/ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs;)Ljava/lang/Object;", "com.applovin.shadow.okio"}, k = 5, mv = {1, 9, 0}, xi = 48, xs = "com/applovin/shadow/okio/Okio")
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source source) {
        N.m18278jtfZsNJMlC(source, "<this>");
        return new buffer(source);
    }

    public static final <T extends Closeable, R> R use(T t, InterfaceC1907DjtfZs interfaceC1907DjtfZs) throws Throwable {
        R r;
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "block");
        Throwable th = null;
        try {
            r = (R) interfaceC1907DjtfZs.invoke(t);
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            AbstractC0776j.m20547zyhKqkFVOX(1);
        } catch (Throwable th3) {
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th4) {
                    AbstractC2015x88314b18.m24459zyhKqkFVOX(th3, th4);
                }
            }
            AbstractC0776j.m20547zyhKqkFVOX(1);
            th = th3;
            r = null;
        }
        if (th != null) {
            throw th;
        }
        N.m18273ixm(r);
        return r;
    }

    public static final BufferedSink buffer(Sink sink) {
        N.m18278jtfZsNJMlC(sink, "<this>");
        return new buffer(sink);
    }
}
