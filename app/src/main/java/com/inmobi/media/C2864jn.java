package com.inmobi.media;

import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;

/* JADX INFO: renamed from: com.inmobi.media.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2864jn implements InterfaceC1907DjtfZs {
    public final /* synthetic */ ExoPlayer a;
    public final /* synthetic */ C2890kn b;

    public C2864jn(ExoPlayer exoPlayer, C2890kn c2890kn) {
        this.a = exoPlayer;
        this.b = c2890kn;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        this.a.mo7667zyhKqkFVO(this.b);
        this.a.stop();
        this.a.mo7331DjtfZs();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
