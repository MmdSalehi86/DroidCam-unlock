package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: renamed from: com.inmobi.media.v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3160v8 implements InterfaceC2784gk {
    public final /* synthetic */ C3186w8 a;

    public C3160v8(C3186w8 c3186w8) {
        this.a = c3186w8;
    }

    @Override // com.inmobi.media.InterfaceC2784gk
    public final void a(SurfaceTexture surfaceTexture) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
        Surface surface = new Surface(surfaceTexture);
        C3186w8 c3186w8 = this.a;
        Surface surface2 = c3186w8.e;
        if (surface2 != null) {
            surface2.release();
        }
        c3186w8.e = surface;
        InterfaceC2810hk interfaceC2810hk = this.a.f;
        if (interfaceC2810hk != null) {
            interfaceC2810hk.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC2784gk
    public final void a() {
        this.a.b.mo7489ixm();
        this.a.b.mo7490puWeUzyhK(null);
        Surface surface = this.a.e;
        if (surface != null) {
            surface.release();
        }
        this.a.e = null;
    }
}
