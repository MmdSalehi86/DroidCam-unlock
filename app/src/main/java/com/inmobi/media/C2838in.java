package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;

/* JADX INFO: renamed from: com.inmobi.media.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2838in implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ InterfaceC3213x9 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C2502rQTnpuWeU c;

    public C2838in(InterfaceC3213x9 interfaceC3213x9, String str, C2502rQTnpuWeU c2502rQTnpuWeU) {
        this.a = interfaceC3213x9;
        this.b = str;
        this.c = c2502rQTnpuWeU;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("VideoLoaderHelper", "Video Load Error URL: " + this.b);
        }
        X4.a(this.c, Boolean.FALSE);
        return true;
    }
}
