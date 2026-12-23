package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Wh extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public Object a;
    public Kb b;
    public int c;
    public final /* synthetic */ Xh d;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wh(Xh xh, long j, boolean z, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.d = xh;
        this.e = j;
        this.f = z;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Wh(this.d, this.e, this.f, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Wh) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (r2.b(r7, r17) == r1) goto L22;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Db db;
        Kb kb;
        Object objB;
        Kb kb2;
        long j;
        int i;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = this.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Xh xh = this.d;
            long j2 = this.e;
            boolean z = this.f;
            String str = xh.j;
            db = new Db(str, j2, 0, 0L, z, xh.k.get(), 12);
            kb = (Kb) Lb.a.getValue();
            this.a = db;
            this.b = kb;
            this.c = 1;
            objB = kb.b(str, this);
            if (objB != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            kb = this.b;
            db = (Db) this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            objB = obj;
        } else if (i2 == 2) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Kb kb3 = (Kb) this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            kb2 = kb3;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            long j3 = this.e;
            Xh xh2 = this.d;
            j = j3 - xh2.b;
            i = xh2.c;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(kb2, "dao");
            if (!AbstractC2750fc.c.getAndSet(true)) {
                C2699dc c2699dc = new C2699dc(kb2, j, i, null);
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2699dc, "runnable");
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(Hl.a, null, null, new El(10000L, null, c2699dc), 3, null);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        if (((Boolean) objB).booleanValue()) {
            this.a = null;
            this.b = null;
            this.c = 2;
        } else {
            this.a = kb;
            this.b = null;
            this.c = 3;
            if (kb.a(db, this) != objM18390jtfZsNJMlC) {
                kb2 = kb;
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM3 = AbstractC2750fc.a;
                long j4 = this.e;
                Xh xh3 = this.d;
                j = j4 - xh3.b;
                i = xh3.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(kb2, "dao");
                if (!AbstractC2750fc.c.getAndSet(true)) {
                    C2699dc c2699dc2 = new C2699dc(kb2, j, i, null);
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM4 = Hl.a;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2699dc2, "runnable");
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(Hl.a, null, null, new El(10000L, null, c2699dc2), 3, null);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return objM18390jtfZsNJMlC;
    }
}
