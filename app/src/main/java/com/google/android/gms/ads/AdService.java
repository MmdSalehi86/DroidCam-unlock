package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.internal.ads.zzbuy;

/* JADX INFO: loaded from: classes2.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            zzay.m26556EcrQTnpuWeUzy().m26536fZsNJMl(this, new zzbuy()).mo32003sNJMl(intent);
        } catch (RemoteException e) {
            zzo.m27055ixm("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }
}
