package com.inmobi.media;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Lm extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Nm a;
    public final /* synthetic */ S3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lm(Nm nm, S3 s3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = nm;
        this.b = s3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Lm(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Lm(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3239y9 c3239y9 = this.a.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "Companion Ad Rendered");
        }
        ViewGroup viewGroup = this.a.j;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        Nm nm = this.a;
        nm.j = null;
        InterfaceC3060rc interfaceC3060rc = nm.h;
        if (interfaceC3060rc == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mediaPlayer");
            interfaceC3060rc = null;
        }
        ((C2778ge) interfaceC3060rc).a();
        if (frameLayout == null) {
            return null;
        }
        S3 s3 = this.b;
        s3.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(frameLayout, "parentView");
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(s3.i, T3.a)) {
            X3 x3 = s3.i;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(x3, U3.a)) {
                str = "Companion ad has not started loading";
            } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(x3, W3.a)) {
                str = "Companion ad is still loading";
            } else {
                str = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(x3, V3.a) ? "Companion ad failed to load" : "Companion ad view is not available";
            }
            throw new Q3(str);
        }
        C3239y9 c3239y10 = s3.c;
        if (c3239y10 != null) {
            c3239y10.a("CompanionAdManager", "renderCompanionView");
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(s3.f, layoutParams);
        s3.b();
        Ll ll = s3.g;
        if (ll != null) {
            List listM25176tfZsNJMlCixm = AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(ll.b, ll.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listM25176tfZsNJMlCixm) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj2).b, "creativeView")) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                arrayList2.add(((Je) obj3).a);
            }
            Map mapA = Hk.a(s3.b.a);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("CompanionAdRendered", mapA, EnumC3276zk.SDK);
            X4.a(s3.d, s3.a, new C2716e4(arrayList2));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
