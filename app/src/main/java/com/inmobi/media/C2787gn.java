package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;

/* JADX INFO: renamed from: com.inmobi.media.gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2787gn implements InterfaceC1907DjtfZs {
    public final /* synthetic */ MediaPlayer a;

    public C2787gn(MediaPlayer mediaPlayer) {
        this.a = mediaPlayer;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        this.a.release();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
