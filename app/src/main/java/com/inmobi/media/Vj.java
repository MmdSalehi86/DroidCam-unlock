package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1456y4;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class Vj extends AbstractC2973o2 {
    public final InterfaceC2206gwGPDjtfZsNJM b;
    public final Wj c;
    public final com.dev47apps.obsdroidcam.S8 d;
    public final C3239y9 e;
    public final String f;
    public final C2655bk g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vj(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Wj wj, com.dev47apps.obsdroidcam.S8 s8, C3239y9 c3239y9) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wj, "staticExperienceModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "mediaEventFlow");
        this.b = interfaceC2206gwGPDjtfZsNJM;
        this.c = wj;
        this.d = s8;
        this.e = c3239y9;
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.f = "Static-Image-" + string;
        int i = C2655bk.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.g = new C2655bk(context);
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void a(com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "windowFlow");
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void b() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.inmobi.media.AbstractC2973o2
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Qj qj;
        if (abstractC1771ixm instanceof Qj) {
            qj = (Qj) abstractC1771ixm;
            int i = qj.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                qj.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                qj = new Qj(this, abstractC1771ixm);
            }
        } else {
            qj = new Qj(this, abstractC1771ixm);
        }
        Object obj = qj.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = qj.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C3239y9 c3239y9 = this.e;
            if (c3239y9 != null) {
                c3239y9.a("StaticExperienceManager", "load Called - imageAssets count: " + this.c.a.size());
            }
            Map mapA = Hk.a(this.c.b.a);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(DkmxfR.WHNLxznJHAj, mapA, EnumC3276zk.SDK);
            List list = this.c.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "images");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                Image image = (Image) obj2;
                if (URLUtil.isHttpUrl(image.getUrl()) || URLUtil.isHttpsUrl(image.getUrl())) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                C3239y9 c3239y10 = this.e;
                if (c3239y10 != null) {
                    c3239y10.a("StaticExperienceManager", "Sanitized Images Empty - no valid images to load");
                }
                Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(Hk.a(this.c.b.a));
                mapM19186OXoBRSAaYbL.put("errorCode", (short) 2351);
                C3172vk c3172vk2 = C3172vk.a;
                C3172vk.b("MainImageLoadFailure", mapM19186OXoBRSAaYbL, EnumC3276zk.SDK);
                throw new C3035qc();
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "images");
            int size = arrayList.size();
            List listM25170MlCixm = arrayList;
            if (size > 1) {
                int iA = G5.a();
                int iOrdinal = G4.a().ordinal();
                if (iOrdinal == 2) {
                    listM25170MlCixm = AbstractC2183aYbLdHgw.m25170MlCixm(arrayList, new Yj(iA));
                } else if (iOrdinal != 3) {
                    listM25170MlCixm = AbstractC2183aYbLdHgw.m25170MlCixm(arrayList, new Zj());
                } else {
                    listM25170MlCixm = iA > 720 ? AbstractC2183aYbLdHgw.m25170MlCixm(arrayList, new C2629ak()) : AbstractC2183aYbLdHgw.m25170MlCixm(arrayList, new Xj(iA));
                }
            }
            ImageView imageView = this.g;
            qj.c = 1;
            if (a(listM25170MlCixm, imageView, qj) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        C3239y9 c3239y11 = this.e;
        if (c3239y11 != null) {
            c3239y11.a("StaticExperienceManager", "Static Load Success");
        }
        Map mapA2 = Hk.a(this.c.b.a);
        C3172vk c3172vk3 = C3172vk.a;
        C3172vk.b("MainImageLoadSuccess", mapA2, EnumC3276zk.SDK);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final Object a(FrameLayout frameLayout, C3216xc c3216xc) {
        Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new Pj(this, frameLayout, null), c3216xc);
        return objM23873qkFVOXoBRSAaY == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objM23873qkFVOXoBRSAaY : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void a() {
        ViewParent parent = this.g.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        Picasso picasso = C2780gg.a;
        C2780gg.b(this.a).cancelTag(this.f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(r11, r0, r7) == r8) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, ImageView imageView, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Rj rj;
        ImageView imageView2;
        C0344Ve c0344Ve;
        List list2;
        if (abstractC1771ixm instanceof Rj) {
            rj = (Rj) abstractC1771ixm;
            int i = rj.f;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                rj.f = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                rj = new Rj(this, abstractC1771ixm);
            }
        } else {
            rj = new Rj(this, abstractC1771ixm);
        }
        Rj rj2 = rj;
        Object objM23873qkFVOXoBRSAaY = rj2.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = rj2.f;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            C3239y9 c3239y9 = this.e;
            if (c3239y9 != null) {
                c3239y9.a("StaticExperienceManager", "loadImagesIntoImageView - attempting to load " + list.size() + " images");
            }
            C0344Ve c0344Ve2 = new C0344Ve();
            AbstractC1456y4 abstractC1456y4M25590ixm = C2350wGPDjtfZsNJMl.m25590ixm();
            Tj tj = new Tj(this, null);
            rj2.a = list;
            rj2.b = imageView;
            rj2.c = c0344Ve2;
            rj2.f = 1;
            objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(abstractC1456y4M25590ixm, tj, rj2);
            if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
                imageView2 = imageView;
                c0344Ve = c0344Ve2;
                list2 = list;
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            C0344Ve c0344Ve3 = rj2.c;
            ImageView imageView3 = rj2.b;
            List list3 = rj2.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            c0344Ve = c0344Ve3;
            list2 = list3;
            imageView2 = imageView3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdHM25589EcrQTnpuWeUzy = C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy();
        Sj sj = new Sj(list2, this, c0344Ve, imageView2, (Bitmap.Config) objM23873qkFVOXoBRSAaY, null);
        rj2.a = null;
        rj2.b = null;
        rj2.c = null;
        rj2.f = 2;
    }

    public final void a(ImageView imageView, final Image image) {
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.Iq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.inmobi.media.Vj.a(this.f17050hKqkFVOX, image, view);
            }
        });
    }

    public static final void a(Vj vj, Image image, View view) {
        C3239y9 c3239y9 = vj.e;
        if (c3239y9 != null) {
            c3239y9.a("StaticExperienceManager", "Static Click Event");
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(vj.b, null, null, new Uj(image, vj, null), 3, null);
    }
}
