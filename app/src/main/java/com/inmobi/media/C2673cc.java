package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2673cc extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public Kb a;
    public Iterator b;
    public int c;
    public final /* synthetic */ Kb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2673cc(Kb kb, long j, int i, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.d = kb;
        this.e = j;
        this.f = i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2673cc(this.d, this.e, this.f, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2673cc) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:20:0x003f, B:22:0x0045, B:13:0x0021, B:19:0x0037, B:16:0x0028), top: B:29:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:20:0x003f->B:34:?, LOOP_END, SYNTHETIC] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Kb kb;
        Iterator it;
        String str;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.c;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                Kb kb2 = this.d;
                long j = this.e;
                int i2 = this.f;
                this.c = 1;
                obj = kb2.a(j, i2, this);
                if (obj == objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.b;
                kb = this.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            while (it.hasNext()) {
                Db db = (Db) it.next();
                AbstractC2776gc.a(db.a);
                str = db.a;
                this.a = kb;
                this.b = it;
                this.c = 2;
                if (kb.a(str, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            AbstractC2750fc.c.set(false);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            kb = this.d;
            it = ((List) obj).iterator();
            while (it.hasNext()) {
                Db db2 = (Db) it.next();
                AbstractC2776gc.a(db2.a);
                str = db2.a;
                this.a = kb;
                this.b = it;
                this.c = 2;
                if (kb.a(str, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            AbstractC2750fc.c.set(false);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            AbstractC2750fc.c.set(false);
            throw th;
        }
    }
}
