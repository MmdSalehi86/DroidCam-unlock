package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: renamed from: com.inmobi.media.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class TextureViewSurfaceTextureListenerC2804he implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C2830ie a;

    public TextureViewSurfaceTextureListenerC2804he(C2830ie c2830ie) {
        this.a = c2830ie;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
        InterfaceC2784gk interfaceC2784gk = this.a.e;
        if (interfaceC2784gk != null) {
            interfaceC2784gk.a(surfaceTexture);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
        InterfaceC2784gk interfaceC2784gk = this.a.e;
        if (interfaceC2784gk == null) {
            return true;
        }
        interfaceC2784gk.a();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
    }
}
