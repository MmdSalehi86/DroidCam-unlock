package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Pc extends AbstractC2739f1 {
    public static final /* synthetic */ int h = 0;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pc(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C3239y9 c3239y9) {
        super(interfaceC2206gwGPDjtfZsNJM, c3239y9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.g = Pc.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC2739f1
    public final void a(String str, List list, Map map, String str2, String str3, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "omsdkScript");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "omidTrackers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "customReferenceData");
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeAdSessionManager", "initializeAdSession");
        }
        X4.a(this.a, new Oc(this, AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.VIEWABLE, Owner.NATIVE, Owner.NONE, z), X0.a(str, list, map, str2, str3), null));
    }

    @Override // com.inmobi.media.AbstractC2739f1
    public final void a() {
        if (this.e == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
        } else {
            X4.a(this.a, new C2921m2(this, null));
        }
    }
}
