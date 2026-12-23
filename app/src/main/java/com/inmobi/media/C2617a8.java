package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.inmobi.media.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2617a8 {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final ExoPlayer b;
    public final com.dev47apps.obsdroidcam.S8 c;
    public final U1 d;
    public boolean e;

    public C2617a8(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, ExoPlayer exoPlayer, boolean z, com.dev47apps.obsdroidcam.S8 s8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exoPlayer, "exoPlayer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "playerEventsFlow");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = exoPlayer;
        this.c = s8;
        U1 u1 = new U1(context);
        this.d = u1;
        this.e = z;
        Y7 y7 = new Y7(this);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(y7, "listener");
        u1.c = new WeakReference(y7);
    }

    public final void a() {
        this.b.mo7494jtfZsNJMlC(0.0f);
        X4.a(this.c, this.a, new W1(0.0f, true));
        this.e = true;
    }
}
