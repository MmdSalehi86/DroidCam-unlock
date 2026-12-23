package com.inmobi.media;

import android.widget.ProgressBar;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3227xn implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ An a;

    public C3227xn(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, An an) {
        this.a = an;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        ProgressBar progressBar;
        AbstractC3045qm abstractC3045qm = (AbstractC3045qm) obj;
        An an = this.a;
        an.getClass();
        if (abstractC3045qm instanceof Jn) {
            ProgressBar progressBar2 = an.e;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
        } else if (abstractC3045qm instanceof C3201wn) {
            int i = ((C3201wn) abstractC3045qm).b;
            ProgressBar progressBar3 = an.e;
            if (progressBar3 != null) {
                P6.a(an.f);
                an.f = X4.a(an.a, new C3279zn(progressBar3, an, i, null));
            }
        } else if ((abstractC3045qm instanceof C2993om) && an.c.b && (progressBar = an.e) != null) {
            progressBar.setVisibility(8);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
