package com.inmobi.media;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: renamed from: com.inmobi.media.xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3215xb implements GoogleApiClient.ConnectionCallbacks {
    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(C3267zb.e, "access$getTAG$p(...)");
        C3267zb.f = true;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        C3267zb.f = false;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(C3267zb.e, "access$getTAG$p(...)");
    }
}
