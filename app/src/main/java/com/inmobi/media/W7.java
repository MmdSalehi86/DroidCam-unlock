package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: loaded from: classes3.dex */
public final class W7 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ X7 a;

    public W7(X7 x7) {
        this.a = x7;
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
