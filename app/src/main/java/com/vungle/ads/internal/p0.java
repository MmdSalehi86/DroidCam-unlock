package com.vungle.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 {
    public static final String d = Pattern.quote("{{{req_width}}}");
    public static final String e = Pattern.quote("{{{req_height}}}");
    public static final String f = Pattern.quote("{{{width}}}");
    public static final String g = Pattern.quote("{{{height}}}");
    public static final String h = Pattern.quote("{{{down_x}}}");
    public static final String i = Pattern.quote("{{{down_y}}}");
    public static final String j = Pattern.quote("{{{up_x}}}");
    public static final String k = Pattern.quote("{{{up_y}}}");
    public final Context a;
    public final com.vungle.ads.internal.model.h0 b;
    public final l0 c;

    public p0(Context context, com.vungle.ads.internal.model.h0 h0Var) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        this.a = context;
        this.b = h0Var;
        this.c = new l0(new m0(BRSAaYbLdHgw.MUTABLE_FLAG_MASK, BRSAaYbLdHgw.MUTABLE_FLAG_MASK), new m0(BRSAaYbLdHgw.MUTABLE_FLAG_MASK, BRSAaYbLdHgw.MUTABLE_FLAG_MASK));
    }

    public final void a(MotionEvent motionEvent) {
        N.m18278jtfZsNJMlC(motionEvent, "event");
        if (this.b.z()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c.a(new m0((int) motionEvent.getX(), (int) motionEvent.getY()));
                return;
            }
            if (action != 1) {
                return;
            }
            this.c.b(new m0((int) motionEvent.getX(), (int) motionEvent.getY()));
            if (this.c.c()) {
                List<String> listA = com.vungle.ads.internal.model.h0.a(this.b, "video.clickCoordinates", (String) null, 6);
                if (listA == null || listA.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.b.q()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                int iD = this.b.d();
                int iA = iD == 0 ? new n0(this.a).b.widthPixels : com.vungle.ads.internal.util.a0.a(this.a, iD);
                int iA2 = this.b.a();
                int iA3 = iA2 == 0 ? new n0(this.a).b.heightPixels : com.vungle.ads.internal.util.a0.a(this.a, iA2);
                int iD2 = this.b.d();
                int iA4 = iD2 == 0 ? new n0(this.a).b.widthPixels : com.vungle.ads.internal.util.a0.a(this.a, iD2);
                int iA5 = this.b.a();
                int iA6 = iA5 == 0 ? new n0(this.a).b.heightPixels : com.vungle.ads.internal.util.a0.a(this.a, iA5);
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new o0(this.a));
                for (String str : listA) {
                    String str2 = d;
                    N.m18281oBRSAaY(str2, "MACRO_REQ_WIDTH");
                    String strM19756ixm = new C0488cf(str2).m19756ixm(str, String.valueOf(iA));
                    String str3 = e;
                    N.m18281oBRSAaY(str3, "MACRO_REQ_HEIGHT");
                    String strM19756ixm2 = new C0488cf(str3).m19756ixm(strM19756ixm, String.valueOf(iA3));
                    String str4 = f;
                    N.m18281oBRSAaY(str4, "MACRO_WIDTH");
                    String strM19756ixm3 = new C0488cf(str4).m19756ixm(strM19756ixm2, String.valueOf(iA4));
                    String str5 = g;
                    N.m18281oBRSAaY(str5, "MACRO_HEIGHT");
                    String strM19756ixm4 = new C0488cf(str5).m19756ixm(strM19756ixm3, String.valueOf(iA6));
                    String str6 = h;
                    N.m18281oBRSAaY(str6, "MACRO_DOWN_X");
                    String strM19756ixm5 = new C0488cf(str6).m19756ixm(strM19756ixm4, String.valueOf(this.c.a().a()));
                    String str7 = i;
                    N.m18281oBRSAaY(str7, "MACRO_DOWN_Y");
                    String strM19756ixm6 = new C0488cf(str7).m19756ixm(strM19756ixm5, String.valueOf(this.c.a().b()));
                    String str8 = j;
                    N.m18281oBRSAaY(str8, "MACRO_UP_X");
                    String strM19756ixm7 = new C0488cf(str8).m19756ixm(strM19756ixm6, String.valueOf(this.c.b().a()));
                    String str9 = k;
                    N.m18281oBRSAaY(str9, "MACRO_UP_Y");
                    ((com.vungle.ads.internal.network.r) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a(new com.vungle.ads.internal.network.p(new C0488cf(str9).m19756ixm(strM19756ixm7, String.valueOf(this.c.b().b()))).b("coordinate").a(), false);
                }
            }
        }
    }
}
