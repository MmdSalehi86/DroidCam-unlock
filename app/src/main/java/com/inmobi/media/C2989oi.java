package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1456y4;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2989oi extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi d;
    public final /* synthetic */ long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2989oi(String str, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, long j, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = str;
        this.d = gestureDetectorOnGestureListenerC3222xi;
        this.e = j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2989oi c2989oi = new C2989oi(this.c, this.d, this.e, viecrqtn);
        c2989oi.b = obj;
        return c2989oi;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2989oi) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fe, code lost:
    
        if (com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(r14, r4, r13) == r1) goto L36;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM17575EcrQTnpuWeUzy;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            String str = this.c;
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            F9 f9 = (F9) Ve.c.getValue();
            Xe xe = new Xe(str, null, null, null, null, false, 62);
            this.a = 1;
            obj = f9.a.a(xe, this);
            if (obj == objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
            InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) obj;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(interfaceC2650bf.c() == 200 ? AbstractC1393wn.m21734zyhKqkFVOX(interfaceC2650bf.d().mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy), AbstractC2253ZsNJMlC.m25398RSAaYb(200)) : AbstractC1393wn.m21734zyhKqkFVOX(null, AbstractC2253ZsNJMlC.m25398RSAaYb(interfaceC2650bf.c())));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.d;
        String str2 = this.c;
        long j = this.e;
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
            if (interfaceC3213x9 != null) {
                String str3 = GestureDetectorOnGestureListenerC3222xi.i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$cp(...)");
                ((C3239y9) interfaceC3213x9).b(str3, "Error prefetching HTML content from URL: " + str2 + " " + thM17583oBRSAaY.getMessage());
            }
            Hi renderViewTelemetry = gestureDetectorOnGestureListenerC3222xi.getRenderViewTelemetry();
            if (renderViewTelemetry != null) {
                renderViewTelemetry.a(j, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 3101));
            }
            objM17575EcrQTnpuWeUzy = AbstractC1393wn.m21734zyhKqkFVOX(null, AbstractC2253ZsNJMlC.m25398RSAaYb(3101));
        }
        C0239Ib c0239Ib = (C0239Ib) objM17575EcrQTnpuWeUzy;
        String str4 = (String) c0239Ib.m17687zyhKqkFVOX();
        int iIntValue = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).intValue();
        AbstractC1456y4 abstractC1456y4M25590ixm = C2350wGPDjtfZsNJMl.m25590ixm();
        C2963ni c2963ni = new C2963ni(this.d, str4, this.e, iIntValue, null);
        this.a = 2;
    }
}
