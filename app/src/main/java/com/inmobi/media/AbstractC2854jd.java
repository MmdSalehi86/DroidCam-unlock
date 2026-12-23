package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0239Ib;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2854jd {
    public static final List a(C2858jh c2858jh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "<this>");
        return AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.b, (short) 0), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getTitleView(), (short) 3), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getDescriptionView(), (short) 4), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getIconView(), (short) 5), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getCtaView(), (short) 6), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.c, (short) 7), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getRatingView(), (short) 8), AbstractC1393wn.m21734zyhKqkFVOX(c2858jh.a.getAdvertiserView(), (short) 9));
    }

    public static final void a(C2858jh c2858jh, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("NativeRenderedState", "tag");
        if (interfaceC3213x9 == null) {
            return;
        }
        List<C0239Ib> listA = a(c2858jh);
        ViewGroup parentView = c2858jh.a.getParentView();
        JSONArray jSONArray = new JSONArray();
        for (C0239Ib c0239Ib : listA) {
            View view = (View) c0239Ib.m17687zyhKqkFVOX();
            short sShortValue = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).shortValue();
            if (view != null) {
                boolean z = view.getVisibility() == 0;
                jSONArray.put(((int) sShortValue) + " - " + z + " " + Un.a(view, parentView));
            }
        }
        String string = jSONArray.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        ((C3239y9) interfaceC3213x9).a("NativeRenderedState", string);
    }
}
