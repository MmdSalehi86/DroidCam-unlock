package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3106t6 {
    public final String a;
    public final AbstractC2899l6 b;
    public final Zf c;
    public final C3172vk d;
    public final String e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final InterfaceC2206gwGPDjtfZsNJM h;
    public C2873k6 i;
    public InterfaceC0912m0 j;

    public C3106t6(String str, AbstractC2899l6 abstractC2899l6, Zf zf, C2873k6 c2873k6, C3172vk c3172vk) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2899l6, "mEventDao");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zf, "mPayloadProvider");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2873k6, "eventConfig");
        this.a = str;
        this.b = abstractC2899l6;
        this.c = zf;
        this.d = c3172vk;
        this.e = C3106t6.class.getSimpleName();
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = L9.c;
        this.i = c2873k6;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:59:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0181  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final Object a(C3106t6 c3106t6, boolean z, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2951n6 c2951n6;
        C2873k6 c2873k6;
        boolean z2;
        Zk zk;
        C2873k6 c2873k7;
        boolean z3;
        Zk zk2;
        int iIntValue;
        int iN;
        C2873k6 c2873k8;
        int i;
        long j;
        Object objA;
        int i2;
        boolean zBooleanValue;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        Zk zk3;
        long j2;
        C2925m6 c2925m6;
        c3106t6.getClass();
        if (abstractC1771ixm instanceof C2951n6) {
            c2951n6 = (C2951n6) abstractC1771ixm;
            int i4 = c2951n6.j;
            if ((i4 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2951n6.j = i4 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2951n6 = new C2951n6(c3106t6, abstractC1771ixm);
            }
        } else {
            c2951n6 = new C2951n6(c3106t6, abstractC1771ixm);
        }
        C2951n6 c2951n7 = c2951n6;
        Object objA2 = c2951n7.h;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i5 = c2951n7.j;
        if (i5 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            c2873k6 = c3106t6.i;
            if (c3106t6.g.get() || c3106t6.f.get() || c2873k6 == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c3106t6.e, "TAG");
            long jCurrentTimeMillis = System.currentTimeMillis() - (c2873k6.b * ((long) 1000));
            AbstractC2899l6 abstractC2899l6 = c3106t6.b;
            c2951n7.a = null;
            c2951n7.b = c2873k6;
            z2 = z;
            c2951n7.c = z2;
            c2951n7.j = 1;
            if (abstractC2899l6.a(jCurrentTimeMillis, c2951n7) != objM18390jtfZsNJMlC) {
                zk = null;
            }
            return objM18390jtfZsNJMlC;
        }
        if (i5 == 1) {
            boolean z7 = c2951n7.c;
            c2873k6 = c2951n7.b;
            zk = c2951n7.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            z2 = z7;
        } else {
            if (i5 == 2) {
                boolean z8 = c2951n7.c;
                C2873k6 c2873k9 = c2951n7.b;
                Zk zk4 = c2951n7.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
                c2873k7 = c2873k9;
                zk2 = zk4;
                z3 = z8;
                iIntValue = ((Number) objA2).intValue();
                F5.a.getClass();
                iN = F5.n();
                c2873k8 = c3106t6.i;
                if (c2873k8 == null) {
                    i = 0;
                } else {
                    i = (iN == 0 || iN != 1) ? c2873k8.g : c2873k8.e;
                }
                if (c2873k8 == null) {
                    j = 0;
                } else {
                    j = (iN == 0 || iN != 1) ? c2873k8.j : c2873k8.i;
                }
                long j3 = c2873k7.d;
                c2951n7.a = zk2;
                c2951n7.b = c2873k7;
                c2951n7.c = z3;
                c2951n7.e = iIntValue;
                c2951n7.f = i;
                c2951n7.g = j;
                c2951n7.j = 3;
                objA = c3106t6.a(j3, c2951n7);
                if (objA != objM18390jtfZsNJMlC) {
                    i2 = iIntValue;
                    objA2 = objA;
                    zBooleanValue = ((Boolean) objA2).booleanValue();
                    long j4 = c2873k7.c;
                    long j5 = c2873k7.d;
                    c2951n7.a = zk2;
                    c2951n7.b = c2873k7;
                    c2951n7.c = z3;
                    c2951n7.e = i2;
                    c2951n7.f = i;
                    c2951n7.g = j;
                    c2951n7.d = zBooleanValue;
                    c2951n7.j = 4;
                    objA2 = c3106t6.a(j4, j5, c2951n7);
                    if (objA2 != objM18390jtfZsNJMlC) {
                        z4 = z3;
                        z5 = zBooleanValue;
                        i3 = i;
                        boolean zBooleanValue2 = ((Boolean) objA2).booleanValue();
                        if (i3 > i2) {
                        }
                        Zf zf = c3106t6.c;
                        c2951n7.a = zk2;
                        c2951n7.b = c2873k7;
                        c2951n7.c = z4;
                        c2951n7.g = j;
                        c2951n7.j = 5;
                        objA2 = zf.a(c2951n7);
                        if (objA2 != objM18390jtfZsNJMlC) {
                            z6 = z4;
                            zk3 = zk2;
                            j2 = j;
                        }
                    }
                }
                return objM18390jtfZsNJMlC;
            }
            if (i5 == 3) {
                long j6 = c2951n7.g;
                int i6 = c2951n7.f;
                int i7 = c2951n7.e;
                z3 = c2951n7.c;
                c2873k7 = c2951n7.b;
                zk2 = c2951n7.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
                j = j6;
                i = i6;
                i2 = i7;
                zBooleanValue = ((Boolean) objA2).booleanValue();
                long j7 = c2873k7.c;
                long j8 = c2873k7.d;
                c2951n7.a = zk2;
                c2951n7.b = c2873k7;
                c2951n7.c = z3;
                c2951n7.e = i2;
                c2951n7.f = i;
                c2951n7.g = j;
                c2951n7.d = zBooleanValue;
                c2951n7.j = 4;
                objA2 = c3106t6.a(j7, j8, c2951n7);
                if (objA2 != objM18390jtfZsNJMlC) {
                    z4 = z3;
                    z5 = zBooleanValue;
                    i3 = i;
                    boolean zBooleanValue3 = ((Boolean) objA2).booleanValue();
                    if (i3 > i2) {
                    }
                    Zf zf2 = c3106t6.c;
                    c2951n7.a = zk2;
                    c2951n7.b = c2873k7;
                    c2951n7.c = z4;
                    c2951n7.g = j;
                    c2951n7.j = 5;
                    objA2 = zf2.a(c2951n7);
                    if (objA2 != objM18390jtfZsNJMlC) {
                        z6 = z4;
                        zk3 = zk2;
                        j2 = j;
                    }
                }
                return objM18390jtfZsNJMlC;
            }
            if (i5 == 4) {
                z5 = c2951n7.d;
                long j9 = c2951n7.g;
                i3 = c2951n7.f;
                i2 = c2951n7.e;
                boolean z9 = c2951n7.c;
                c2873k7 = c2951n7.b;
                zk2 = c2951n7.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
                j = j9;
                z4 = z9;
                boolean zBooleanValue4 = ((Boolean) objA2).booleanValue();
                if (i3 > i2 || z5 || zBooleanValue4) {
                    Zf zf3 = c3106t6.c;
                    c2951n7.a = zk2;
                    c2951n7.b = c2873k7;
                    c2951n7.c = z4;
                    c2951n7.g = j;
                    c2951n7.j = 5;
                    objA2 = zf3.a(c2951n7);
                    if (objA2 != objM18390jtfZsNJMlC) {
                        z6 = z4;
                        zk3 = zk2;
                        j2 = j;
                    }
                    return objM18390jtfZsNJMlC;
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i5 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j10 = c2951n7.g;
            boolean z10 = c2951n7.c;
            C2873k6 c2873k10 = c2951n7.b;
            Zk zk5 = c2951n7.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            z6 = z10;
            c2873k7 = c2873k10;
            zk3 = zk5;
            j2 = j10;
        }
        c2925m6 = (C2925m6) objA2;
        if (c2925m6 != null) {
            c3106t6.f.set(true);
            InterfaceC1049p2 interfaceC1049p2 = AbstractC3158v6.a;
            String str = c2873k7.k;
            int i8 = c2873k7.a + 1;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2925m6, "payload");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3106t6, "listener");
            AbstractC3158v6.a(c2925m6, str, i8, i8, j2, zk3, c3106t6, z6);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        AbstractC2899l6 abstractC2899l7 = c3106t6.b;
        c2951n7.a = zk;
        c2951n7.b = c2873k6;
        c2951n7.c = z2;
        c2951n7.j = 2;
        objA2 = abstractC2899l7.a(c2951n7);
        if (objA2 != objM18390jtfZsNJMlC) {
            c2873k7 = c2873k6;
            z3 = z2;
            zk2 = zk;
            iIntValue = ((Number) objA2).intValue();
            F5.a.getClass();
            iN = F5.n();
            c2873k8 = c3106t6.i;
            if (c2873k8 == null) {
                i = 0;
            } else if (iN == 0) {
                i = c2873k8.g;
            }
            if (c2873k8 == null) {
                j = 0;
            } else if (iN == 0) {
                j = c2873k8.j;
            }
            long j11 = c2873k7.d;
            c2951n7.a = zk2;
            c2951n7.b = c2873k7;
            c2951n7.c = z3;
            c2951n7.e = iIntValue;
            c2951n7.f = i;
            c2951n7.g = j;
            c2951n7.j = 3;
            objA = c3106t6.a(j11, c2951n7);
            if (objA != objM18390jtfZsNJMlC) {
                i2 = iIntValue;
                objA2 = objA;
                zBooleanValue = ((Boolean) objA2).booleanValue();
                long j12 = c2873k7.c;
                long j13 = c2873k7.d;
                c2951n7.a = zk2;
                c2951n7.b = c2873k7;
                c2951n7.c = z3;
                c2951n7.e = i2;
                c2951n7.f = i;
                c2951n7.g = j;
                c2951n7.d = zBooleanValue;
                c2951n7.j = 4;
                objA2 = c3106t6.a(j12, j13, c2951n7);
                if (objA2 != objM18390jtfZsNJMlC) {
                    z4 = z3;
                    z5 = zBooleanValue;
                    i3 = i;
                    boolean zBooleanValue5 = ((Boolean) objA2).booleanValue();
                    if (i3 > i2) {
                    }
                    Zf zf4 = c3106t6.c;
                    c2951n7.a = zk2;
                    c2951n7.b = c2873k7;
                    c2951n7.c = z4;
                    c2951n7.g = j;
                    c2951n7.j = 5;
                    objA2 = zf4.a(c2951n7);
                    if (objA2 != objM18390jtfZsNJMlC) {
                        z6 = z4;
                        zk3 = zk2;
                        j2 = j;
                        c2925m6 = (C2925m6) objA2;
                        if (c2925m6 != null) {
                            c3106t6.f.set(true);
                            InterfaceC1049p2 interfaceC1049p3 = AbstractC3158v6.a;
                            String str2 = c2873k7.k;
                            int i9 = c2873k7.a + 1;
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2925m6, "payload");
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3106t6, "listener");
                            AbstractC3158v6.a(c2925m6, str2, i9, i9, j2, zk3, c3106t6, z6);
                        }
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            }
        }
        return objM18390jtfZsNJMlC;
    }

    public final long a() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return -1L;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "batch_processing_info");
        String str = this.a + "_last_batch_process";
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        return qaA.a.getLong(str, -1L);
    }

    public final void a(long j) {
        Context context = AbstractC2757fj.a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Pa.a(context, "batch_processing_info").a(this.a + "_last_batch_process", j, false);
        }
    }

    public final void a(boolean z) {
        C2873k6 c2873k6 = this.i;
        if (this.g.get() || c2873k6 == null) {
            return;
        }
        long j = c2873k6.c;
        InterfaceC0912m0 interfaceC0912m0 = this.j;
        if (interfaceC0912m0 == null || !interfaceC0912m0.mo20345ixm()) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.e, "TAG");
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = this.h;
            C2873k6 c2873k7 = this.i;
            long jA = a();
            if (jA == -1) {
                a(System.currentTimeMillis());
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.j = N3.a(interfaceC2206gwGPDjtfZsNJM, Math.max(0L, (timeUnit.toSeconds(jA) + (c2873k7 != null ? c2873k7.c : 0L)) - timeUnit.toSeconds(System.currentTimeMillis())) * 1000, j * 1000, new C3054r6(this, z, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2977o6 c2977o6;
        if (abstractC1771ixm instanceof C2977o6) {
            c2977o6 = (C2977o6) abstractC1771ixm;
            int i = c2977o6.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2977o6.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2977o6 = new C2977o6(this, abstractC1771ixm);
            }
        } else {
            c2977o6 = new C2977o6(this, abstractC1771ixm);
        }
        Object objB = c2977o6.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2977o6.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            AbstractC2899l6 abstractC2899l6 = this.b;
            c2977o6.a = j;
            c2977o6.d = 1;
            objB = abstractC2899l6.b(1, c2977o6);
            if (objB == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c2977o6.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
        }
        List list = (List) objB;
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(!list.isEmpty() && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - ((AbstractC2947n2) list.get(0)).c) > j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, long j2, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3080s6 c3080s6;
        long seconds;
        if (abstractC1771ixm instanceof C3080s6) {
            c3080s6 = (C3080s6) abstractC1771ixm;
            int i = c3080s6.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3080s6.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3080s6 = new C3080s6(this, abstractC1771ixm);
            }
        } else {
            c3080s6 = new C3080s6(this, abstractC1771ixm);
        }
        Object objB = c3080s6.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3080s6.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            seconds = j + TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            AbstractC2899l6 abstractC2899l6 = this.b;
            c3080s6.a = j2;
            c3080s6.b = seconds;
            c3080s6.e = 1;
            objB = abstractC2899l6.b(1, c3080s6);
            if (objB == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            seconds = c3080s6.b;
            j2 = c3080s6.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
        }
        List list = (List) objB;
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(!list.isEmpty() && seconds - TimeUnit.MILLISECONDS.toSeconds(((AbstractC2947n2) list.get(0)).c) >= j2);
    }
}
