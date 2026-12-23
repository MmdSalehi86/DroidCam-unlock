package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;

/* JADX INFO: loaded from: classes3.dex */
public final class Hc extends ContentObserver implements InterfaceC2931mc {
    public final String a;
    public final Context b;
    public int c;
    public final /* synthetic */ Jc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hc(Jc jc, String str, Context context, Handler handler) {
        super(handler);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mJsCallbackNamespace");
        this.d = jc;
        this.a = str;
        this.b = context;
        this.c = -1;
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void a() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        context.getContentResolver().unregisterContentObserver(this);
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void b() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new Gc(this, this.d, z, null), 3, null);
    }
}
