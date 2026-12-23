package com.inmobi.media;

import android.content.Context;
import android.webkit.URLUtil;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3177w {
    public final Context a;
    public final Image b;
    public final AdConfig.AdChoiceConfig c;
    public final C3239y9 d;
    public final String e;

    public C3177w(Context context, Image image, AdConfig.AdChoiceConfig adChoiceConfig, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adChoiceConfig, "adChoiceConfig");
        this.a = context;
        this.b = image;
        this.c = adChoiceConfig;
        this.d = c3239y9;
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.e = "AdChoice-Image-" + string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(C3177w c3177w, C2655bk c2655bk, String str, int i, AbstractC1771ixm abstractC1771ixm) {
        C3073s c3073s;
        c3177w.getClass();
        if (abstractC1771ixm instanceof C3073s) {
            c3073s = (C3073s) abstractC1771ixm;
            int i2 = c3073s.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3073s.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3073s = new C3073s(c3177w, abstractC1771ixm);
            }
        } else {
            c3073s = new C3073s(c3177w, abstractC1771ixm);
        }
        Object objM17259RSAaYb = c3073s.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3073s.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM17259RSAaYb);
            C3151v c3151v = new C3151v(c3177w, str, c2655bk, null);
            c3073s.c = 1;
            objM17259RSAaYb = com.dev47apps.obsdroidcam.Dm.m17259RSAaYb(i, c3151v, c3073s);
            if (objM17259RSAaYb == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM17259RSAaYb);
        }
        Boolean bool = (Boolean) objM17259RSAaYb;
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    public final Object a(Ld ld) {
        String url;
        int width;
        int height;
        Image image = this.b;
        if (image == null || (url = image.getUrl()) == null) {
            url = this.c.getUrl();
        } else {
            if (!URLUtil.isNetworkUrl(url)) {
                url = null;
            }
            if (url == null) {
                url = this.c.getUrl();
            }
        }
        String str = url;
        Image image2 = this.b;
        if (image2 != null) {
            int width2 = image2.getWidth();
            Integer numValueOf = Integer.valueOf(width2);
            if (width2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                width = numValueOf.intValue();
            } else {
                width = this.c.getWidth();
            }
        } else {
            width = this.c.getWidth();
        }
        int i = width;
        Image image3 = this.b;
        if (image3 != null) {
            int height2 = image3.getHeight();
            Integer numValueOf2 = height2 > 0 ? Integer.valueOf(height2) : null;
            if (numValueOf2 != null) {
                height = numValueOf2.intValue();
            } else {
                height = this.c.getHeight();
            }
        } else {
            height = this.c.getHeight();
        }
        int i2 = height;
        int loadTimeout = this.c.getLoadTimeout();
        if (!URLUtil.isNetworkUrl(str)) {
            C3239y9 c3239y9 = this.d;
            if (c3239y9 != null) {
                c3239y9.b("AdChoiceViewManager", "Invalid URL: " + str);
            }
            throw new C3035qc();
        }
        return AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new r(this, str, loadTimeout, i, i2, null), ld);
    }
}
