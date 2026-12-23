package com.vungle.ads.internal.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC1004o2 implements InterfaceC1907DjtfZs {
    public final /* synthetic */ View a;
    public final /* synthetic */ j b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WebView webView, j jVar, int i) {
        super(1);
        this.a = webView;
        this.b = jVar;
        this.c = i;
    }

    public final void a(final Bitmap bitmap) {
        Context context = this.a.getContext();
        N.m18281oBRSAaY(context, "view.context");
        com.vungle.ads.internal.executor.j jVarD = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new h(context)).getValue())).d();
        final j jVar = this.b;
        final int i = this.c;
        jVarD.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.gx
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.util.i.a(jVar, bitmap, i);
            }
        });
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Bitmap) obj);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[DONT_GENERATE] */
    public static final void a(j jVar, Bitmap bitmap, int i) {
        N.m18278jtfZsNJMlC(jVar, "this$0");
        try {
            jVar.getClass();
            C0239Ib c0239IbA = j.a(bitmap, i);
            int iIntValue = ((Number) c0239IbA.m17687zyhKqkFVOX()).intValue();
            String str = (String) c0239IbA.m17684EcrQTnpuWeUzy();
            InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = jVar.a;
            if (interfaceC1999vIEcrQ != null) {
                interfaceC1999vIEcrQ.invoke(Integer.valueOf(iIntValue), str);
            }
            if (bitmap != null) {
            }
        } catch (Throwable th) {
            try {
                boolean z = u.a;
                t.a("BlackScreenDetector", "Black screen detection failed", th);
                InterfaceC1999vIEcrQ interfaceC1999vIEcrQ2 = jVar.a;
                if (interfaceC1999vIEcrQ2 != null) {
                    interfaceC1999vIEcrQ2.invoke(-1, "Internal calculation error: " + th.getMessage());
                }
            } finally {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                jVar.a = null;
            }
        }
    }
}
