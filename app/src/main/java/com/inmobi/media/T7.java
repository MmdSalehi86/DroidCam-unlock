package com.inmobi.media;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class T7 implements InterfaceC2810hk {
    public final /* synthetic */ V7 a;

    public T7(V7 v7) {
        this.a = v7;
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void a() {
        this.a.d();
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void b() {
        this.a.c();
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void c() {
        Surface surface;
        V7 v7 = this.a;
        if (v7.q != null) {
            C3186w8 c3186w8 = v7.z;
            if (c3186w8.g || (surface = c3186w8.e) == null) {
                return;
            }
            c3186w8.g = true;
            c3186w8.b.mo7490puWeUzyhK(surface);
        }
    }
}
