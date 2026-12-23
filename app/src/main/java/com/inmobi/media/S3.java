package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.dev47apps.obsdroidcam.AbstractC1298ui;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class S3 {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final C2691d4 b;
    public final C3239y9 c;
    public final com.dev47apps.obsdroidcam.S8 d;
    public InterfaceC0912m0 e;
    public View f;
    public Ll g;
    public Mj h;
    public X3 i;
    public final C2665c4 j;

    public S3(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C2691d4 c2691d4, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2691d4, "companionTelemetryHelper");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = c2691d4;
        this.c = c3239y9;
        this.d = AbstractC1298ui.m21604EcrQTnpuWeUzy(0, 0, null, 7, null);
        this.i = U3.a;
        this.j = new C2665c4(context, c3239y9);
    }

    public final void a(ArrayList arrayList) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "companionAds");
        if (arrayList.isEmpty()) {
            return;
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.i, U3.a)) {
            Objects.toString(this.i);
            return;
        }
        Map mapA = Hk.a(this.b.a);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("CompanionAdAvailable", mapA, EnumC3276zk.SDK);
        this.e = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new R3(this, arrayList, null), 3, null);
    }

    public final void b() {
        View view = this.f;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.Yf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.inmobi.media.S3.a(this.f18221hKqkFVOX, view2);
                }
            });
        }
    }

    public static final void a(S3 s3, View view) {
        Ll ll = s3.g;
        if (ll != null) {
            List listM25176tfZsNJMlCixm = AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(ll.b, ll.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM25176tfZsNJMlCixm) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj).b, "click")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(((Je) obj2).a);
            }
            X4.a(s3.d, s3.a, new Y3(arrayList2));
        }
    }

    public final void a() {
        ViewParent parent;
        C3239y9 c3239y9 = this.c;
        if (c3239y9 != null) {
            c3239y9.a("CompanionAdManager", "destroy");
        }
        Mj mj = this.h;
        if (mj != null) {
            Picasso picasso = C2780gg.a;
            C2780gg.b(mj.a).cancelTag(mj.c);
        }
        P6.a(this.e);
        View view = this.f;
        if (view != null && (parent = view.getParent()) != null) {
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f);
            }
        }
        this.e = null;
        this.h = null;
        this.f = null;
        this.i = U3.a;
    }
}
