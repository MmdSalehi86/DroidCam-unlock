package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Im extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Nm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Im(Nm nm, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = nm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Im im = new Im(this.c, viecrqtn);
        im.b = obj;
        return im;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Im im = new Im(this.c, (vIEcrQTn) obj2);
        im.b = (AbstractC3045qm) obj;
        return im.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC3045qm abstractC3045qm;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                abstractC3045qm = (AbstractC3045qm) this.b;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AbstractC3045qm abstractC3045qm2 = (AbstractC3045qm) this.b;
            com.dev47apps.obsdroidcam.S8 s8 = this.c.d;
            this.b = abstractC3045qm2;
            this.a = 1;
            if (s8.emit(abstractC3045qm2, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            abstractC3045qm = abstractC3045qm2;
        }
        Pn pn = this.c.c.g;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "mediaEvent");
        if (abstractC3045qm instanceof C2632an) {
            Map mapA = Hk.a(pn.a);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("VideoLoadStarted", mapA, EnumC3276zk.SDK);
        } else if (abstractC3045qm instanceof C2710dn) {
            Map mapA2 = Hk.a(pn.a);
            C3172vk c3172vk2 = C3172vk.a;
            C3172vk.b(KLiisXuGtUW.anwvNSPPNCK, mapA2, EnumC3276zk.SDK);
        } else if (abstractC3045qm instanceof Jn) {
            boolean[] zArr = pn.b;
            if (!zArr[0]) {
                zArr[0] = true;
                Map mapA3 = Hk.a(pn.a);
                C3172vk c3172vk3 = C3172vk.a;
                C3172vk.b("VideoStart", mapA3, EnumC3276zk.SDK);
            }
        } else if (abstractC3045qm instanceof Wm) {
            boolean[] zArr2 = pn.b;
            if (!zArr2[1]) {
                zArr2[1] = true;
                Map mapA4 = Hk.a(pn.a);
                C3172vk c3172vk4 = C3172vk.a;
                C3172vk.b("VideoFirstQuartile", mapA4, EnumC3276zk.SDK);
            }
        } else if (abstractC3045qm instanceof Hn) {
            boolean[] zArr3 = pn.b;
            if (!zArr3[2]) {
                zArr3[2] = true;
                Map mapA5 = Hk.a(pn.a);
                C3172vk c3172vk5 = C3172vk.a;
                C3172vk.b("VideoSecondQuartile", mapA5, EnumC3276zk.SDK);
            }
        } else if (abstractC3045qm instanceof Qn) {
            boolean[] zArr4 = pn.b;
            if (!zArr4[3]) {
                zArr4[3] = true;
                Map mapA6 = Hk.a(pn.a);
                C3172vk c3172vk6 = C3172vk.a;
                C3172vk.b("VideoThirdQuartile", mapA6, EnumC3276zk.SDK);
            }
        } else if (abstractC3045qm instanceof C2993om) {
            boolean[] zArr5 = pn.b;
            if (!zArr5[4]) {
                zArr5[4] = true;
                Map mapA7 = Hk.a(pn.a);
                C3172vk c3172vk7 = C3172vk.a;
                C3172vk.b("VideoComplete", mapA7, EnumC3276zk.SDK);
            }
        } else if (abstractC3045qm instanceof C3019pm) {
            Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(Hk.a(pn.a));
            mapM19186OXoBRSAaYbL.put("errorCode", (short) 66);
            C3172vk c3172vk8 = C3172vk.a;
            C3172vk.b("VideoLoadFailure", mapM19186OXoBRSAaYbL, EnumC3276zk.SDK);
        }
        C2915lm c2915lm = this.c.c.f;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "mediaEvent");
        if (abstractC3045qm instanceof C2710dn) {
            c2915lm.b.d = Gl.a(((C2710dn) abstractC3045qm).a);
            c2915lm.c.f.a(C2805hf.a);
        } else if (abstractC3045qm instanceof C3019pm) {
            c2915lm.c.m.a(new ep(com.dev47apps.obsdroidcam.U4.m18934ixm(AbstractC1393wn.m21734zyhKqkFVOX("[ERRORCODE]", String.valueOf(405))), null, 2));
        } else if (abstractC3045qm instanceof Jn) {
            String str = ((Jn) abstractC3045qm).b;
            if (c2915lm.a.incrementAndGet() > 1) {
                Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", str));
                C3172vk c3172vk9 = C3172vk.a;
                C3172vk.b("MultipleVideoReadyFired", mapM19178lCixm, EnumC3276zk.SDK);
            }
            Lc lc = c2915lm.c.g;
            C2805hf c2805hf = C2805hf.a;
            lc.a(c2805hf);
            c2915lm.c.h.a(c2805hf);
        } else if (abstractC3045qm instanceof Gn) {
            c2915lm.c.l.a(C2805hf.a);
        } else if (abstractC3045qm instanceof C2968nn) {
            c2915lm.c.k.a(C2805hf.a);
        } else if (abstractC3045qm instanceof Wm) {
            c2915lm.c.b.a(C2805hf.a);
        } else if (abstractC3045qm instanceof Hn) {
            c2915lm.c.c.a(C2805hf.a);
        } else if (abstractC3045qm instanceof Qn) {
            c2915lm.c.d.a(C2805hf.a);
        } else if (abstractC3045qm instanceof C2993om) {
            c2915lm.c.e.a(C2805hf.a);
        } else if (abstractC3045qm instanceof C3201wn) {
            c2915lm.b.e = ((C3201wn) abstractC3045qm).a;
            c2915lm.c.n.a(C2805hf.a);
        } else if (abstractC3045qm instanceof W1) {
            if (((W1) abstractC3045qm).a) {
                c2915lm.c.i.a(C2805hf.a);
            } else {
                c2915lm.c.j.a(C2805hf.a);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
