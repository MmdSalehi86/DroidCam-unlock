package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class d4 {
    private final PriorityBlockingQueue a = new PriorityBlockingQueue();
    private final com.applovin.impl.sdk.l b;

    public static class b extends Thread {
        private final BlockingQueue a;
        private final com.applovin.impl.sdk.l b;

        private void a() {
            b((c) this.a.take());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i, com.applovin.impl.sdk.l lVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (lVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.a = blockingQueue;
            this.b = lVar;
            setPriority(((Integer) lVar.a(z4.S)).intValue());
        }

        /* JADX WARN: Code duplicated, block: B:105:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00f4 A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:56:0x00dc, B:58:0x00f4, B:83:0x013b), top: B:90:0x00dc }] */
        /* JADX WARN: Code duplicated, block: B:85:0x016e  */
        private void b(final c cVar) {
            int i;
            HttpURLConnection httpURLConnectionA;
            byte[] bArrA;
            long j;
            Throwable th;
            long jElapsedRealtime;
            byte[] bArr;
            Throwable th2;
            byte[] bArr2;
            long jElapsedRealtime2;
            byte[] bArr3;
            InputStream errorStream;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            int responseCode = 0;
            try {
                httpURLConnectionA = a(cVar);
                try {
                    if (cVar.d != null && cVar.d.length > 0) {
                        httpURLConnectionA.setDoOutput(true);
                        httpURLConnectionA.setFixedLengthStreamingMode(cVar.d.length);
                        try {
                            OutputStream outputStream = httpURLConnectionA.getOutputStream();
                            try {
                                outputStream.write(cVar.d);
                                outputStream.close();
                            } catch (Throwable th3) {
                                if (outputStream == null) {
                                    throw th3;
                                }
                                try {
                                    outputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            HashMap map = new HashMap();
                            CollectionUtils.putStringIfValid("details", bSkeQy.fxOj, map);
                            CollectionUtils.putStringIfValid("url", cVar.a, map);
                            CollectionUtils.putStringIfValid("code", Integer.toString(0), map);
                            this.b.E().a("NetworkCommunicationThread", "processRequest", th5, map);
                            throw th5;
                        }
                    }
                    jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    responseCode = httpURLConnectionA.getResponseCode();
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (responseCode > 0) {
                        try {
                            InputStream inputStream = httpURLConnectionA.getInputStream();
                            try {
                                bArrA = s0.a(inputStream, this.b);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th6) {
                                        th = th6;
                                        try {
                                            HashMap map2 = new HashMap();
                                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map2);
                                            CollectionUtils.putStringIfValid("url", cVar.a, map2);
                                            CollectionUtils.putStringIfValid("code", Integer.toString(responseCode), map2);
                                            this.b.E().a("NetworkCommunicationThread", "processRequest", th, map2);
                                            throw th;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            i = responseCode;
                                            j = jElapsedRealtime3;
                                            th = th;
                                            try {
                                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                                this.b.Q().a("NetworkCommunicationThread", th);
                                                this.b.Q();
                                                if (com.applovin.impl.sdk.p.a()) {
                                                    this.b.Q().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                                }
                                                if (httpURLConnectionA != null) {
                                                    try {
                                                        errorStream = httpURLConnectionA.getErrorStream();
                                                        try {
                                                            byte[] bArrA2 = s0.a(errorStream, this.b);
                                                            if (errorStream != null) {
                                                                try {
                                                                    errorStream.close();
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    j = j;
                                                                    bArr = bArrA2;
                                                                    this.b.Q().a("NetworkCommunicationThread", th);
                                                                    HashMap map3 = new HashMap();
                                                                    CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map3);
                                                                    CollectionUtils.putStringIfValid("url", cVar.a, map3);
                                                                    CollectionUtils.putStringIfValid("code", Integer.toString(i), map3);
                                                                    this.b.E().a("NetworkCommunicationThread", "processRequest", th, map3);
                                                                    th2 = th;
                                                                    bArr2 = bArr;
                                                                    responseCode = i;
                                                                    httpURLConnectionA = httpURLConnectionA;
                                                                    jElapsedRealtime2 = jElapsedRealtime;
                                                                    bArr3 = bArrA;
                                                                    jElapsedRealtime3 = j;
                                                                }
                                                            }
                                                            th2 = th;
                                                            jElapsedRealtime3 = j;
                                                            responseCode = i;
                                                            httpURLConnectionA = httpURLConnectionA;
                                                            jElapsedRealtime2 = jElapsedRealtime;
                                                            bArr3 = bArrA;
                                                            bArr2 = bArrA2;
                                                        } catch (Throwable th9) {
                                                            if (errorStream == null) {
                                                                throw th9;
                                                            }
                                                            try {
                                                                try {
                                                                    errorStream.close();
                                                                    throw th9;
                                                                } catch (Throwable th10) {
                                                                    th9.addSuppressed(th10);
                                                                    throw th9;
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                bArr = null;
                                                                this.b.Q().a("NetworkCommunicationThread", th);
                                                                HashMap map4 = new HashMap();
                                                                CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map4);
                                                                CollectionUtils.putStringIfValid("url", cVar.a, map4);
                                                                CollectionUtils.putStringIfValid("code", Integer.toString(i), map4);
                                                                this.b.E().a("NetworkCommunicationThread", "processRequest", th, map4);
                                                                th2 = th;
                                                                bArr2 = bArr;
                                                                responseCode = i;
                                                                httpURLConnectionA = httpURLConnectionA;
                                                                jElapsedRealtime2 = jElapsedRealtime;
                                                                bArr3 = bArrA;
                                                                jElapsedRealtime3 = j;
                                                                q7.a(httpURLConnectionA, this.b);
                                                                final d dVarA = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime2 - jElapsedRealtime3).a(th2).a();
                                                                cVar.g.execute(new Runnable() { // from class: com.applovin.impl.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        d4.b.a(cVar, dVarA);
                                                                    }
                                                                });
                                                            }
                                                            th = th11;
                                                            bArr = null;
                                                            this.b.Q().a("NetworkCommunicationThread", th);
                                                            HashMap map5 = new HashMap();
                                                            CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map5);
                                                            CollectionUtils.putStringIfValid("url", cVar.a, map5);
                                                            CollectionUtils.putStringIfValid("code", Integer.toString(i), map5);
                                                            this.b.E().a("NetworkCommunicationThread", "processRequest", th, map5);
                                                            th2 = th;
                                                            bArr2 = bArr;
                                                            responseCode = i;
                                                            httpURLConnectionA = httpURLConnectionA;
                                                            jElapsedRealtime2 = jElapsedRealtime;
                                                            bArr3 = bArrA;
                                                            jElapsedRealtime3 = j;
                                                            q7.a(httpURLConnectionA, this.b);
                                                            final d dVarA2 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime2 - jElapsedRealtime3).a(th2).a();
                                                            cVar.g.execute(new Runnable() { // from class: com.applovin.impl.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    d4.b.a(cVar, dVarA2);
                                                                }
                                                            });
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                    }
                                                } else {
                                                    th2 = th;
                                                    responseCode = i;
                                                    httpURLConnectionA = httpURLConnectionA;
                                                    jElapsedRealtime2 = jElapsedRealtime;
                                                    bArr3 = bArrA;
                                                    jElapsedRealtime3 = j;
                                                    bArr2 = null;
                                                }
                                                q7.a(httpURLConnectionA, this.b);
                                                final d dVarA3 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime2 - jElapsedRealtime3).a(th2).a();
                                                cVar.g.execute(new Runnable() { // from class: com.applovin.impl.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        d4.b.a(cVar, dVarA3);
                                                    }
                                                });
                                            } catch (Throwable th13) {
                                                q7.a(httpURLConnectionA, this.b);
                                                throw th13;
                                            }
                                        }
                                    }
                                }
                                bArr3 = bArrA;
                                bArr2 = null;
                                th2 = null;
                            } catch (Throwable th14) {
                                if (inputStream == null) {
                                    throw th14;
                                }
                                try {
                                    inputStream.close();
                                    throw th14;
                                } catch (Throwable th15) {
                                    th14.addSuppressed(th15);
                                    throw th14;
                                }
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            bArrA = null;
                            HashMap map6 = new HashMap();
                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map6);
                            CollectionUtils.putStringIfValid("url", cVar.a, map6);
                            CollectionUtils.putStringIfValid("code", Integer.toString(responseCode), map6);
                            this.b.E().a("NetworkCommunicationThread", "processRequest", th, map6);
                            throw th;
                        }
                    } else {
                        bArr2 = null;
                        th2 = null;
                        bArr3 = null;
                    }
                } catch (Throwable th17) {
                    th = th17;
                    bArrA = null;
                    i = responseCode;
                    j = jElapsedRealtime3;
                    th = th;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.b.Q().a("NetworkCommunicationThread", th);
                    this.b.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.Q().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                    }
                    if (httpURLConnectionA != null) {
                        errorStream = httpURLConnectionA.getErrorStream();
                        byte[] bArrA3 = s0.a(errorStream, this.b);
                        if (errorStream != null) {
                            errorStream.close();
                        }
                        th2 = th;
                        jElapsedRealtime3 = j;
                        responseCode = i;
                        httpURLConnectionA = httpURLConnectionA;
                        jElapsedRealtime2 = jElapsedRealtime;
                        bArr3 = bArrA;
                        bArr2 = bArrA3;
                    } else {
                        th2 = th;
                        responseCode = i;
                        httpURLConnectionA = httpURLConnectionA;
                        jElapsedRealtime2 = jElapsedRealtime;
                        bArr3 = bArrA;
                        jElapsedRealtime3 = j;
                        bArr2 = null;
                    }
                    q7.a(httpURLConnectionA, this.b);
                    final d dVarA4 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime2 - jElapsedRealtime3).a(th2).a();
                    cVar.g.execute(new Runnable() { // from class: com.applovin.impl.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                        @Override // java.lang.Runnable
                        public final void run() {
                            d4.b.a(cVar, dVarA4);
                        }
                    });
                }
            } catch (Throwable th18) {
                th = th18;
                i = 0;
                httpURLConnectionA = null;
                bArrA = null;
            }
            q7.a(httpURLConnectionA, this.b);
            final d dVarA5 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime2 - jElapsedRealtime3).a(th2).a();
            cVar.g.execute(new Runnable() { // from class: com.applovin.impl.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    d4.b.a(cVar, dVarA5);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.a).openConnection();
            httpURLConnection.setRequestMethod(cVar.b);
            httpURLConnection.setConnectTimeout(cVar.e);
            httpURLConnection.setReadTimeout(cVar.e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.c.isEmpty()) {
                for (Map.Entry entry : cVar.c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {
        private static final AtomicInteger i = new AtomicInteger();
        private final String a;
        private final String b;
        private final Map c;
        private final byte[] d;
        private final int e;
        private final Consumer f;
        private final Executor g;
        private final int h;

        public static class a {
            private String a;
            private String b;
            private Map c = new HashMap();
            private byte[] d;
            private int e;
            private Consumer f;
            private Executor g;

            public a a(String str) {
                this.a = str;
                return this;
            }

            public a b(String str) {
                this.b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public a a(int i) {
                this.e = i;
                return this;
            }

            public a a(Consumer consumer) {
                this.f = consumer;
                return this;
            }

            public a a(Executor executor) {
                this.g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.h - cVar.h;
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c != null ? aVar.c : Collections.EMPTY_MAP;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = i.incrementAndGet();
        }
    }

    public static class d {
        private final int a;
        private final byte[] b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        public static class a {
            private int a;
            private byte[] b;
            private byte[] c;
            private long d;
            private Throwable e;

            public a a(int i) {
                this.a = i;
                return this;
            }

            public a b(byte[] bArr) {
                this.c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.e = th;
                return this;
            }

            public a a(long j) {
                this.d = j;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.a;
        }

        public int c() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.b;
            }
            throw th;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.c;
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    public d4(com.applovin.impl.sdk.l lVar) {
        this.b = lVar;
    }

    public void a() {
        for (int i = 0; i < ((Integer) this.b.a(z4.R)).intValue(); i++) {
            new b(this.a, i, this.b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
