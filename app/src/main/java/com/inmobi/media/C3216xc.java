package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: renamed from: com.inmobi.media.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3216xc extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C3242yc b;
    public final /* synthetic */ G6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3216xc(C3242yc c3242yc, G6 g6, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c3242yc;
        this.c = g6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3216xc(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3216xc(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r1.a(r13, r12) == r0) goto L25;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC2973o2 nm;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return this.b.c;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3242yc c3242yc = this.b;
        F6 f6 = c3242yc.d;
        G6 g6 = this.c;
        f6.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g6, "experienceModel");
        if (g6 instanceof Wj) {
            nm = new Vj(f6.a, f6.b, (Wj) g6, f6.c, f6.d);
        } else {
            if (!(g6 instanceof Om)) {
                throw new C0572ea();
            }
            nm = new Nm(f6.a, f6.b, (Om) g6, f6.c, f6.d);
        }
        c3242yc.b = nm;
        AbstractC2973o2 abstractC2973o2 = this.b.b;
        if (abstractC2973o2 != null) {
            this.a = 1;
            if (abstractC2973o2.a(this) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        C3242yc c3242yc2 = this.b;
        AbstractC2973o2 abstractC2973o3 = c3242yc2.b;
        if (abstractC2973o3 != null) {
            MediaView mediaView = c3242yc2.c;
            this.a = 2;
        }
        return this.b.c;
    }
}
