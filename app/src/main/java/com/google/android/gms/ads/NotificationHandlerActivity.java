package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.internal.ads.zzbuy;
import com.google.android.gms.internal.ads.zzbyu;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            zzbyu zzbyuVarM26536fZsNJMl = zzay.m26556EcrQTnpuWeUzy().m26536fZsNJMl(this, new zzbuy());
            if (zzbyuVarM26536fZsNJMl == null) {
                zzo.m27055ixm("OfflineUtils is null");
            } else {
                zzbyuVarM26536fZsNJMl.mo32003sNJMl(getIntent());
            }
        } catch (RemoteException e) {
            zzo.m27055ixm("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
