package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public abstract class D2 extends WebView {
    public final InterfaceC1049p2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D2(Context context) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᐧÙ㳤s㪖NᡮJ㐞Àせð㾼Mⷈéᬐú㓙l㯡þᯑù㲒òーÿᴃCᥟµ
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.D2.a(this.f20824hKqkFVOX);
            }
        });
    }

    public static final C2801hb a(D2 d2) {
        return d2.d();
    }

    public abstract C2801hb d();

    public final C2801hb getLandingPageHandler() {
        return (C2801hb) this.a.getValue();
    }
}
