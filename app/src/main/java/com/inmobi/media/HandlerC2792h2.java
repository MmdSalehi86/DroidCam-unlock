package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.ads.InMobiBanner;

/* JADX INFO: renamed from: com.inmobi.media.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC2792h2 extends Handler {
    public final InMobiBanner a;

    /* JADX WARN: Illegal instructions before constructor call */
    public HandlerC2792h2(InMobiBanner inMobiBanner) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "mInmobiBanner");
        Looper mainLooper = Looper.getMainLooper();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(mainLooper, "getMainLooper(...)");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "mInmobiBanner");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mainLooper, "looper");
        super(mainLooper);
        this.a = inMobiBanner;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(message, "msg");
        if (message.what == 1) {
            this.a.refreshBanner$media_release();
        } else {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("h2", "TAG");
        }
    }
}
