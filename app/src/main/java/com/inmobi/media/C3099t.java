package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.squareup.picasso.Picasso;

/* JADX INFO: renamed from: com.inmobi.media.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3099t implements InterfaceC1907DjtfZs {
    public final /* synthetic */ C3177w a;

    public C3099t(C3177w c3177w) {
        this.a = c3177w;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        C3239y9 c3239y9 = this.a.d;
        if (c3239y9 != null) {
            c3239y9.a("AdChoiceViewManager", "invokeOnCancellation Called");
        }
        C3177w c3177w = this.a;
        C3239y9 c3239y10 = c3177w.d;
        if (c3239y10 != null) {
            c3239y10.a("AdChoiceViewManager", "destroy called");
        }
        Picasso picasso = C2780gg.a;
        C2780gg.b(c3177w.a).cancelTag(c3177w.e);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
