package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2894l1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ AbstractC2920m1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2894l1(AbstractC2920m1 abstractC2920m1, String str, String str2, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = abstractC2920m1;
        this.b = str;
        this.c = str2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2894l1(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2894l1) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        com.inmobi.media.ads.network.common.model.Ad adB = this.a.b(0);
        if (adB == null || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(adB.getImpressionId(), this.b)) {
            C3239y9 c3239y9 = this.a.i;
            if (c3239y9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y9.b("m1", "Impression ID is null for saveBlob");
            }
        } else {
            this.a.a(adB, this.c);
            C3239y9 c3239y10 = this.a.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.c("m1", "Updated blob " + this.c);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
