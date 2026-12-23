package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.inmobi.media.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3074s0 {
    public static final C3074s0 a = new C3074s0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Ze ze, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3023q0 c3023q0;
        InMobiAdRequestStatus.StatusCode statusCode;
        if (abstractC1771ixm instanceof C3023q0) {
            c3023q0 = (C3023q0) abstractC1771ixm;
            int i = c3023q0.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3023q0.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3023q0 = new C3023q0(this, abstractC1771ixm);
            }
        } else {
            c3023q0 = new C3023q0(this, abstractC1771ixm);
        }
        Object objB = c3023q0.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3023q0.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            c3023q0.c = 1;
            objB = b(ze, c3023q0);
            if (objB == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objB;
        if (interfaceC2650bf.c() == 204) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), new S6(interfaceC2650bf.c()));
        }
        int iC = interfaceC2650bf.c();
        C2770g6 c2770g6 = EnumC2822i6.b;
        if (iC == 176) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), new R6((short) 2369));
        }
        if (interfaceC2650bf.c() == 200) {
            return interfaceC2650bf;
        }
        int iC2 = interfaceC2650bf.c();
        if (iC2 == 192) {
            statusCode = InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED;
        } else if (iC2 == 0) {
            statusCode = InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE;
        } else if (iC2 == 504 || iC2 == 176) {
            statusCode = InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT;
        } else if (400 > iC2 || iC2 >= 500) {
            statusCode = (500 > iC2 || iC2 > 599) ? InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR : InMobiAdRequestStatus.StatusCode.SERVER_ERROR;
        } else {
            statusCode = InMobiAdRequestStatus.StatusCode.REQUEST_INVALID;
        }
        throw new Y(new InMobiAdRequestStatus(statusCode), new S6(interfaceC2650bf.c()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Ze ze, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3048r0 c3048r0;
        if (abstractC1771ixm instanceof C3048r0) {
            c3048r0 = (C3048r0) abstractC1771ixm;
            int i = c3048r0.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3048r0.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3048r0 = new C3048r0(this, abstractC1771ixm);
            }
        } else {
            c3048r0 = new C3048r0(this, abstractC1771ixm);
        }
        Object obj = c3048r0.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3048r0.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                return obj;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            F9 f9 = (F9) Ve.a.getValue();
            c3048r0.c = 1;
            Object objA = f9.a.a(ze, c3048r0);
            return objA == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objA;
        } catch (CancellationException unused) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new R6((short) 2206));
        }
    }
}
