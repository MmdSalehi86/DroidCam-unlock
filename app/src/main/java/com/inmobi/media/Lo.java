package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Lo {
    public final Xe a;
    public final C3000p3 b;
    public final long c;
    public gwGPDjtfZ d;
    public Ko e;
    public final Handler f;
    public Runnable g;

    public Lo(Xe xe, C3000p3 c3000p3, long j, gwGPDjtfZ gwgpdjtfz) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(xe, "mNetworkRequest");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3000p3, "mWebViewClient");
        this.a = xe;
        this.b = c3000p3;
        this.c = j;
        this.d = gwgpdjtfz;
        this.f = new Handler(Looper.getMainLooper());
    }

    public static final void a(Lo lo) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Lo", "TAG");
        String str = lo.a.a;
        lo.a();
        gwGPDjtfZ gwgpdjtfz = lo.d;
        if (gwgpdjtfz != null) {
            gwgpdjtfz.invoke();
        }
        lo.d = null;
    }

    public final void b() {
        try {
            Context context = AbstractC2757fj.a;
            if (context != null) {
                Ko ko = new Ko(context);
                ko.setWebViewClient(this.b);
                ko.getSettings().setJavaScriptEnabled(true);
                ko.getSettings().setCacheMode(2);
                this.e = ko;
            }
            Ko ko2 = this.e;
            if (ko2 != null) {
                Xe xe = this.a;
                String strA = AbstractC2779gf.a(xe.a, xe.d);
                Map<String, String> mapM19188oBRSAaY = this.a.b;
                if (mapM19188oBRSAaY == null) {
                    mapM19188oBRSAaY = com.dev47apps.obsdroidcam.V4.m19188oBRSAaY();
                }
                ko2.loadUrl(strA, mapM19188oBRSAaY);
            }
            if (this.c > 0) {
                Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.m3
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.inmobi.media.Lo.a(this.f19515hKqkFVOX);
                    }
                };
                this.f.postDelayed(runnable, this.c);
                this.g = runnable;
            }
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Lo", "TAG");
            e.getMessage();
        }
    }

    public final void a() {
        Runnable runnable = this.g;
        if (runnable != null) {
            this.f.removeCallbacks(runnable);
        }
        this.g = null;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Ko ko = this.e;
            if (ko != null && !ko.a) {
                ko.stopLoading();
                ko.removeAllViews();
                ko.destroy();
            }
            C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        this.e = null;
    }
}
