package com.inmobi.media;

import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.squareup.picasso.Callback;

/* JADX INFO: renamed from: com.inmobi.media.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3125u implements Callback {
    public final /* synthetic */ C3177w a;
    public final /* synthetic */ C2502rQTnpuWeU b;

    public C3125u(C3177w c3177w, C2502rQTnpuWeU c2502rQTnpuWeU) {
        this.a = c3177w;
        this.b = c2502rQTnpuWeU;
    }

    @Override // com.squareup.picasso.Callback
    public final void onError(Exception exc) {
        C3239y9 c3239y9 = this.a.d;
        if (c3239y9 != null) {
            c3239y9.a("AdChoiceViewManager", "onError Called " + exc);
        }
        X4.a(this.b, Boolean.FALSE);
    }

    @Override // com.squareup.picasso.Callback
    public final void onSuccess() {
        C3239y9 c3239y9 = this.a.d;
        if (c3239y9 != null) {
            c3239y9.a("AdChoiceViewManager", "onSuccess Called");
        }
        X4.a(this.b, Boolean.TRUE);
    }
}
