package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2842j1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ AbstractC2920m1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ K2 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2842j1(AbstractC2920m1 abstractC2920m1, String str, K2 k2, String str2, String str3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = abstractC2920m1;
        this.b = str;
        this.c = k2;
        this.d = str2;
        this.e = str3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2842j1(this.a, this.b, this.c, this.d, this.e, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2842j1) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            com.inmobi.media.ads.network.common.model.Ad adB = this.a.b(0);
            if (adB == null || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adB.getImpressionId(), this.b)) {
                C3239y9 c3239y9 = this.a.i;
                if (c3239y9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y9.c("m1", "Returning blob as empty string");
                }
                ((GestureDetectorOnGestureListenerC3222xi) this.c).c(this.d, this.e, "");
            } else {
                String webVast = adB.getWebVast();
                ((GestureDetectorOnGestureListenerC3222xi) this.c).c(this.d, this.e, webVast);
                C3239y9 c3239y10 = this.a.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                    c3239y10.c("m1", "Returning blob " + webVast);
                }
            }
        } catch (Exception e) {
            C3239y9 c3239y11 = this.a.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y11.a("m1", "Exception while getBlob", e);
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
