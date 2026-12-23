package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2963ni extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2963ni(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, long j, int i, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = gestureDetectorOnGestureListenerC3222xi;
        this.c = str;
        this.d = j;
        this.e = i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2963ni c2963ni = new C2963ni(this.b, this.c, this.d, this.e, viecrqtn);
        c2963ni.a = obj;
        return c2963ni;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2963ni) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.a;
        if (this.b.N.get() || !AbstractC2145VOXoBRSAa.m25060jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM)) {
            InterfaceC3213x9 interfaceC3213x9 = this.b.i;
            if (interfaceC3213x9 != null) {
                String str = GestureDetectorOnGestureListenerC3222xi.i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                ((C3239y9) interfaceC3213x9).a(str, "Skipping loadHtmlUrl, RenderView destroyed");
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        String str2 = this.c;
        if (str2 == null || str2.length() == 0) {
            InterfaceC3213x9 interfaceC3213x10 = this.b.i;
            if (interfaceC3213x10 != null) {
                String str3 = GestureDetectorOnGestureListenerC3222xi.i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$cp(...)");
                ((C3239y9) interfaceC3213x10).a(str3, "Prefetch empty/failed, signaling ad load failure");
            }
            Hi renderViewTelemetry = this.b.getRenderViewTelemetry();
            if (renderViewTelemetry != null) {
                renderViewTelemetry.a(this.d, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) this.e));
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.b;
            int i = this.e;
            gestureDetectorOnGestureListenerC3222xi.getClass();
            gestureDetectorOnGestureListenerC3222xi.d(GestureDetectorOnGestureListenerC3222xi.d(i));
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.b.i;
            if (interfaceC3213x11 != null) {
                String str4 = GestureDetectorOnGestureListenerC3222xi.i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$cp(...)");
                ((C3239y9) interfaceC3213x11).a(str4, "Prefetch succeeded, loading HTML content in WebView");
            }
            Hi renderViewTelemetry2 = this.b.getRenderViewTelemetry();
            if (renderViewTelemetry2 != null) {
                renderViewTelemetry2.a(this.d, (Short) null);
            }
            this.b.i(this.c);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
