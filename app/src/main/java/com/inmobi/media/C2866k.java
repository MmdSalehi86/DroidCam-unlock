package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;

/* JADX INFO: renamed from: com.inmobi.media.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2866k extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(intent != null ? intent.getAction() : null, "android.media.VOLUME_CHANGED_ACTION")) {
            C3022q c3022q = C3022q.a;
            F5.a.getClass();
            if (F5.y()) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(C3022q.g, null, null, new C2918m(null), 3, null);
            } else {
                C3022q.a((Float) null);
            }
        }
    }
}
