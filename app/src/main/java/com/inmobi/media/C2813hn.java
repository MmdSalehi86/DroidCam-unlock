package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;

/* JADX INFO: renamed from: com.inmobi.media.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2813hn implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ InterfaceC3213x9 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C2502rQTnpuWeU c;

    public C2813hn(InterfaceC3213x9 interfaceC3213x9, String str, C2502rQTnpuWeU c2502rQTnpuWeU) {
        this.a = interfaceC3213x9;
        this.b = str;
        this.c = c2502rQTnpuWeU;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("VideoLoaderHelper", "Video Load Success for URL: " + this.b);
        }
        X4.a(this.c, Boolean.TRUE);
    }
}
