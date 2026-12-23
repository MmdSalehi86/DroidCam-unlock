package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
public final class Fc extends BroadcastReceiver implements InterfaceC2931mc {
    public final String a;
    public final /* synthetic */ Jc b;

    public Fc(Jc jc, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
        this.b = jc;
        this.a = str;
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void a() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        context.unregisterReceiver(this);
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void b() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        N3.a(context, this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("android.media.RINGER_MODE_CHANGED", intent.getAction())) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            InterfaceC3213x9 interfaceC3213x9 = this.b.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("MraidMediaProcessor", "Ringer mode action changed: " + intExtra);
            }
            this.b.a(this.a, 2 != intExtra);
        }
    }
}
