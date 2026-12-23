package com.inmobi.media;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.squareup.picasso.Picasso;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Sj extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Vj c;
    public final /* synthetic */ C0344Ve d;
    public final /* synthetic */ ImageView e;
    public final /* synthetic */ Bitmap.Config f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sj(List list, Vj vj, C0344Ve c0344Ve, ImageView imageView, Bitmap.Config config, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = list;
        this.c = vj;
        this.d = c0344Ve;
        this.e = imageView;
        this.f = config;
    }

    public static final void a(Vj vj, ImageView imageView, C0239Ib c0239Ib) {
        C3239y9 c3239y9 = vj.e;
        if (c3239y9 != null) {
            c3239y9.a("StaticExperienceManager", "loadImagesIntoImageView - setting bitmap to ImageView");
        }
        vj.a(imageView, (Image) c0239Ib.m17685RSAaYb());
        imageView.setImageBitmap((Bitmap) c0239Ib.m17686ixm());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Sj sj = new Sj(this.b, this.c, this.d, this.e, this.f, viecrqtn);
        sj.a = obj;
        return sj;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Sj) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        final C0239Ib c0239Ib;
        Object objM17575EcrQTnpuWeUzy;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        List list = this.b;
        Vj vj = this.c;
        Bitmap.Config config = this.f;
        C0344Ve c0344Ve = this.d;
        Iterator it = list.iterator();
        do {
            c0239Ib = null;
            if (!it.hasNext()) {
                break;
            }
            Image image = (Image) it.next();
            C3239y9 c3239y9 = vj.e;
            if (c3239y9 != null) {
                c3239y9.a("StaticExperienceManager", "loadImagesIntoImageView - trying to load image from URL: " + image.getUrl());
            }
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                Picasso picasso = C2780gg.a;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(C2780gg.b(vj.a).load(image.getUrl()).tag(vj.f).transform(new C2651bg(config)).get());
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
            if (thM17583oBRSAaY != null) {
                C3239y9 c3239y10 = vj.e;
                if (c3239y10 != null) {
                    c3239y10.a("StaticExperienceManager", "Bitmap Failure " + image.getUrl() + " " + thM17583oBRSAaY.getMessage());
                }
                if (thM17583oBRSAaY instanceof C2956nb) {
                    c0344Ve.f18051hKqkFVOX = true;
                }
            }
            if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
                objM17575EcrQTnpuWeUzy = null;
            }
            Bitmap bitmap = (Bitmap) objM17575EcrQTnpuWeUzy;
            if (bitmap != null) {
                c0239Ib = new C0239Ib(bitmap, image);
            }
        } while (c0239Ib == null);
        if (c0239Ib != null) {
            final ImageView imageView = this.e;
            final Vj vj2 = this.c;
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(imageView.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Aj
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Sj.a(vj2, imageView, c0239Ib);
                }
            }));
        }
        C3239y9 c3239y11 = this.c.e;
        if (c3239y11 != null) {
            c3239y11.b("StaticExperienceManager", "Bitmap Load Failure - no images could be loaded");
        }
        Vj vj3 = this.c;
        boolean z = this.d.f18051hKqkFVOX;
        vj3.getClass();
        short s = z ? (short) 81 : (short) 82;
        Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(Hk.a(vj3.c.b.a));
        mapM19186OXoBRSAaYbL.put("errorCode", Short.valueOf(s));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("MainImageLoadFailure", mapM19186OXoBRSAaYbL, EnumC3276zk.SDK);
        throw new C3035qc();
    }
}
