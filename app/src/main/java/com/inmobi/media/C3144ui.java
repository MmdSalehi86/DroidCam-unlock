package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3144ui extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public com.dev47apps.obsdroidcam.U8 a;
    public GestureDetectorOnGestureListenerC3222xi b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3144ui(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.e = gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C3144ui c3144ui = new C3144ui(this.e, viecrqtn);
        c3144ui.d = obj;
        return c3144ui;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C3144ui c3144ui = new C3144ui(this.e, (vIEcrQTn) obj2);
        c3144ui.d = (InterfaceC2206gwGPDjtfZsNJM) obj;
        return c3144ui.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        com.dev47apps.obsdroidcam.U8 u8;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.c;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = (InterfaceC2206gwGPDjtfZsNJM) this.d;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.e;
            com.dev47apps.obsdroidcam.U8 u9 = gestureDetectorOnGestureListenerC3222xi2.y;
            this.d = interfaceC2206gwGPDjtfZsNJM2;
            this.a = u9;
            this.b = gestureDetectorOnGestureListenerC3222xi2;
            this.c = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            interfaceC2206gwGPDjtfZsNJM = interfaceC2206gwGPDjtfZsNJM2;
            gestureDetectorOnGestureListenerC3222xi = gestureDetectorOnGestureListenerC3222xi2;
            u8 = u9;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gestureDetectorOnGestureListenerC3222xi = this.b;
            u8 = this.a;
            interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.d;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Loading", gestureDetectorOnGestureListenerC3222xi.A)) {
                InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
                if (interfaceC3213x9 != null) {
                    String str = GestureDetectorOnGestureListenerC3222xi.i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                    ((C3239y9) interfaceC3213x9).a(str, "updateWebViewLoaded " + interfaceC2206gwGPDjtfZsNJM);
                }
                gestureDetectorOnGestureListenerC3222xi.getListener().g(gestureDetectorOnGestureListenerC3222xi);
                gestureDetectorOnGestureListenerC3222xi.setAndUpdateViewState("Default");
                InterfaceC3213x9 interfaceC3213x10 = gestureDetectorOnGestureListenerC3222xi.i;
                if (interfaceC3213x10 != null) {
                    String str2 = GestureDetectorOnGestureListenerC3222xi.i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$cp(...)");
                    ((C3239y9) interfaceC3213x10).a(str2, "updateWebViewLoaded state changed to " + gestureDetectorOnGestureListenerC3222xi.getViewState());
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }
}
