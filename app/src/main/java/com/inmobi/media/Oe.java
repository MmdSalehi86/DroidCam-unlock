package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Oe extends C2 {
    public static final /* synthetic */ int i = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oe(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC3213x9 interfaceC3213x9) {
        super(interfaceC2206gwGPDjtfZsNJM, interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
    }

    @Override // com.inmobi.media.AbstractC2739f1
    public final void a(String str, List list, Map map, String str2, String str3, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "omsdkScript");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "omidTrackers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "customReferenceData");
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeVideoAdSessionManager", "initializeAdSession");
        }
        CreativeType creativeType = CreativeType.VIDEO;
        ImpressionType impressionType = ImpressionType.VIEWABLE;
        Owner owner = Owner.NATIVE;
        X4.a(this.a, new Ne(this, AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, z), X0.a(str, list, map, str2, str3), null));
    }
}
