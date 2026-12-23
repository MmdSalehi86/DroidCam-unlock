package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3132u6 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Ze c;
    public final /* synthetic */ int d;
    public final /* synthetic */ C2925m6 e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ Zk i;
    public final /* synthetic */ C3106t6 j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3132u6(long j, Ze ze, int i, C2925m6 c2925m6, String str, int i2, long j2, Zk zk, C3106t6 c3106t6, boolean z, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = j;
        this.c = ze;
        this.d = i;
        this.e = c2925m6;
        this.f = str;
        this.g = i2;
        this.h = j2;
        this.i = zk;
        this.j = c3106t6;
        this.k = z;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3132u6(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3132u6) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r14 == r0) goto L15;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            long j = this.b * ((long) 1000);
            this.a = 1;
            if (AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(j, this) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) obj;
        InterfaceC1049p2 interfaceC1049p2 = AbstractC3158v6.a;
        if (Fl.a(interfaceC2650bf)) {
            C3106t6 c3106t6 = this.j;
            C2925m6 c2925m6 = this.e;
            c3106t6.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2925m6, "eventPayload");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c3106t6.e, "TAG");
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3029q6(c3106t6, c2925m6, null), 1, null);
            c3106t6.a(System.currentTimeMillis());
            if (c3106t6.d != null) {
                ArrayList arrayList = c2925m6.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "eventIds");
                Integer num = Ak.c;
                if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                    Ak.b = 0;
                    Qa qa = Ak.a;
                    if (qa != null) {
                        ConcurrentHashMap concurrentHashMap = Qa.b;
                        qa.a("count", 0, false);
                    }
                    Ak.c = null;
                }
            }
            c3106t6.f.set(false);
        } else if (this.d > 1) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("v6", "access$getTAG$p(...)");
            interfaceC2650bf.c();
            interfaceC2650bf.e();
            AbstractC3158v6.a(this.e, this.f, this.g, this.d - 1, this.h, this.i, this.j, this.k);
        } else {
            C3106t6 c3106t7 = this.j;
            C2925m6 c2925m7 = this.e;
            c3106t7.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2925m7, "eventPayload");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c3106t7.e, "TAG");
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3003p6(c2925m7, true, c3106t7, null), 1, null);
            c3106t7.a(System.currentTimeMillis());
            if (c3106t7.d != null) {
                ArrayList arrayList2 = c2925m7.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList2, "eventIds");
                Integer num2 = Ak.c;
                if (num2 != null && arrayList2.contains(Integer.valueOf(num2.intValue()))) {
                    Ak.c = null;
                }
            }
            c3106t7.f.set(false);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        F9 f9 = (F9) Ve.g.getValue();
        Ze ze = this.c;
        this.a = 2;
        obj = f9.a.a(ze, this);
    }
}
