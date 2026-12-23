package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3259z3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Z2 b;
    public final /* synthetic */ InterfaceC3213x9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3259z3(Z2 z2, InterfaceC3213x9 interfaceC3213x9, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = z2;
        this.c = interfaceC3213x9;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3259z3(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3259z3(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            E3 e3 = E3.a;
            SystemClock.elapsedRealtime();
            if (this.b.e) {
                InterfaceC3213x9 interfaceC3213x9 = this.c;
                if (interfaceC3213x9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x9).c("E3", "ping in web view");
                }
                new C3026q3(E3.l).a(this.b);
            } else {
                InterfaceC3213x9 interfaceC3213x10 = this.c;
                if (interfaceC3213x10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                    ((C3239y9) interfaceC3213x10).c("E3", "ping in http executor");
                }
                C3077s3 c3077s3 = new C3077s3();
                Z2 z2 = this.b;
                this.a = 1;
                obj = c3077s3.a(z2, this);
                if (obj == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        EnumC2822i6 enumC2822i6 = (EnumC2822i6) obj;
        if (enumC2822i6 != null) {
            E3.l.a(this.b, enumC2822i6);
        } else {
            E3.l.a(this.b);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
