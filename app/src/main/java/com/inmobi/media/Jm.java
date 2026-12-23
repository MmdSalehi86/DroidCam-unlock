package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Jm extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Nm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jm(Nm nm, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = nm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Jm jm = new Jm(this.c, viecrqtn);
        jm.b = obj;
        return jm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Jm jm = new Jm(this.c, (vIEcrQTn) obj2);
        jm.b = (AbstractC3045qm) obj;
        return jm.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM23873qkFVOXoBRSAaY;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AbstractC3045qm abstractC3045qm = (AbstractC3045qm) this.b;
            Nm nm = this.c;
            this.a = 1;
            if (nm.c.b.isEmpty()) {
                C3239y9 c3239y9 = nm.e;
                if (c3239y9 != null) {
                    c3239y9.a("VideoExperienceManager", "Companion Ads are Empty");
                }
                objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } else {
                if (nm.i == null) {
                    nm.i = new S3(nm.a, nm.b, nm.c.h, nm.e);
                    nm.c();
                }
                S3 s3 = nm.i;
                if ((s3 == null || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(s3.i, U3.a)) ? false : abstractC3045qm instanceof Hn) {
                    S3 s4 = nm.i;
                    if (s4 != null) {
                        s4.a(nm.c.b);
                    }
                } else if (abstractC3045qm instanceof C2993om) {
                    S3 s5 = nm.i;
                    if (s5 == null) {
                        objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(s5.i, T3.a)) {
                        objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new Lm(nm, s5, null), this);
                        if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                            objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    } else {
                        C3239y9 c3239y10 = nm.e;
                        if (c3239y10 != null) {
                            c3239y10.a("VideoExperienceManager", "Companion Ad is not Available");
                        }
                        Map mapA = Hk.a(nm.c.h.a);
                        C3172vk c3172vk = C3172vk.a;
                        C3172vk.b("CompanionAdDropped", mapA, EnumC3276zk.SDK);
                        objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new Km(s5, null), this);
                        if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                            objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                    }
                    if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
                objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objM23873qkFVOXoBRSAaY == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
