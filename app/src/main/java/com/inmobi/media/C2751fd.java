package com.inmobi.media;

import android.webkit.URLUtil;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.inmobi.media.ads.network.inmobiJson.model.MainLink;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2751fd {
    public final C3191wd a;
    public final InterfaceC2715e3 b;
    public final L4 c;
    public final C2622ad d;
    public final C2725ed e;
    public final InterfaceC3213x9 f;

    public C2751fd(C3191wd c3191wd, InterfaceC2715e3 interfaceC2715e3, L4 l4, C2622ad c2622ad, C2725ed c2725ed, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3191wd, "nativeLandingPageHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2715e3, "clickSession");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(l4, "contextualDataHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2622ad, "nativeBeaconProcessor");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed, "nativeClickModel");
        this.a = c3191wd;
        this.b = interfaceC2715e3;
        this.c = l4;
        this.d = c2622ad;
        this.e = c2725ed;
        this.f = interfaceC3213x9;
    }

    public final void a(short s) {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "onAssetClickEvent: assetType=" + ((int) s));
        }
        if (s == 7) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("NativeClickProcessor", "Processing AD_CHOICE asset click");
            }
            a();
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.f;
        if (interfaceC3213x11 != null) {
            ((C3239y9) interfaceC3213x11).a("NativeClickProcessor", "Processing native asset click, tracking user interaction");
        }
        this.c.f();
        ((AbstractC2739f1) this.b).a(InteractionType.CLICK);
        b(s);
    }

    public final void b(short s) {
        List list;
        C2725ed c2725ed = this.e;
        Kl kl = c2725ed.a;
        ArrayList arrayListA = null;
        String str = kl != null ? kl.a : null;
        List listA = AbstractC2700dd.a(c2725ed);
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "processNativeAssetClick: assetId=" + ((int) s) + ", VAST clickThroughUrl=" + str + ", VAST trackers count=" + listA.size());
        }
        if (!O3.a(str)) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("NativeClickProcessor", "VAST URL is not a network URL, using response asset click URL");
            }
            C2725ed c2725ed2 = this.e;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed2, "<this>");
            Xc xc = (Xc) c2725ed2.b.a.get(Short.valueOf(s));
            String str2 = xc != null ? xc.a : null;
            C2725ed c2725ed3 = this.e;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed3, "<this>");
            Xc xc2 = (Xc) c2725ed3.b.a.get(Short.valueOf(s));
            if (xc2 != null && (list = xc2.b) != null) {
                arrayListA = H4.a("click", list);
            }
            List listM24801fZsNJMl = arrayListA == null ? AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl() : arrayListA;
            InterfaceC3213x9 interfaceC3213x11 = this.f;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a("NativeClickProcessor", "Response asset URL=" + str2 + ", trackers count=" + listM24801fZsNJMl.size());
            }
            str = str2;
            listA = listM24801fZsNJMl;
        }
        a((short) 0, str, listA);
    }

    public final void a(AbstractC2983oc abstractC2983oc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "mediaEvent");
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            String strMo17399RSAaYb = AbstractC0399af.m19654EcrQTnpuWeUzy(abstractC2983oc.getClass()).mo17399RSAaYb();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "<this>");
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", FVRkcAUBdBL.IURwpUJnjSMbo + strMo17399RSAaYb + ", isClickEvent=" + ((abstractC2983oc instanceof Hj) || (abstractC2983oc instanceof C2967nm) || (abstractC2983oc instanceof Y3)));
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2983oc, "<this>");
        boolean z = abstractC2983oc instanceof Hj;
        if (z || (abstractC2983oc instanceof C2967nm) || (abstractC2983oc instanceof Y3)) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("NativeClickProcessor", "Media click event detected, tracking user interaction");
            }
            this.c.f();
            ((AbstractC2739f1) this.b).a(InteractionType.CLICK);
            if (z) {
                InterfaceC3213x9 interfaceC3213x11 = this.f;
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).a("NativeClickProcessor", "Processing StaticClick event");
                }
                a((Hj) abstractC2983oc);
                return;
            }
            if (abstractC2983oc instanceof C2967nm) {
                InterfaceC3213x9 interfaceC3213x12 = this.f;
                if (interfaceC3213x12 != null) {
                    ((C3239y9) interfaceC3213x12).a("NativeClickProcessor", "Processing VideoClick event");
                }
                b();
                return;
            }
            if (abstractC2983oc instanceof Y3) {
                InterfaceC3213x9 interfaceC3213x13 = this.f;
                if (interfaceC3213x13 != null) {
                    ((C3239y9) interfaceC3213x13).a("NativeClickProcessor", "Processing CompanionClick event");
                }
                a((Y3) abstractC2983oc);
                return;
            }
            InterfaceC3213x9 interfaceC3213x14 = this.f;
            if (interfaceC3213x14 != null) {
                ((C3239y9) interfaceC3213x14).a("NativeClickProcessor", "Unknown media event type, ignoring");
            }
        }
    }

    public final void b() {
        C2725ed c2725ed = this.e;
        Kl kl = c2725ed.a;
        String str = kl != null ? kl.a : null;
        List listA = AbstractC2700dd.a(c2725ed);
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "processVideoClickEvent: VAST clickThroughUrl=" + str + ", trackers count=" + listA.size());
        }
        a((short) 0, str, listA);
    }

    public final void a() {
        C2725ed c2725ed = this.e;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed, "<this>");
        Xc xc = (Xc) c2725ed.b.a.get((short) 7);
        String str = xc != null ? xc.a : null;
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "processAdChoiceAssetClick: url=" + str + ", isNetworkUrl=" + (str != null ? Boolean.valueOf(URLUtil.isNetworkUrl(str)) : null));
        }
        if (str != null && URLUtil.isNetworkUrl(str)) {
            this.a.b(str, null);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.f;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("NativeClickProcessor", "AdChoice URL is null or not a network URL, skipping");
        }
    }

    public final void a(Hj hj) {
        C2725ed c2725ed = this.e;
        Kl kl = c2725ed.a;
        String str = kl != null ? kl.a : null;
        List listA = AbstractC2700dd.a(c2725ed);
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        String str2 = xcsxTCsNzokgj.RdZiUL;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a(str2, "processStaticClickEvent: VAST clickThroughUrl=" + str);
        }
        List list = listA;
        if (!O3.a(str)) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a(str2, RUOsaeAVubb.oHqYEJIgVPEY);
            }
            str = hj.a;
            ArrayList arrayList = hj.b;
            InterfaceC3213x9 interfaceC3213x11 = this.f;
            list = arrayList;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a(str2, "Static click URL=" + str + ", trackers count=" + arrayList.size());
                list = arrayList;
            }
        }
        a((short) 0, str, list);
    }

    public final void a(Y3 y3) {
        Kl kl = this.e.a;
        String str = kl != null ? kl.a : null;
        ArrayList arrayList = y3.a;
        boolean zIsEmpty = arrayList.isEmpty();
        List listA = arrayList;
        if (zIsEmpty) {
            listA = AbstractC2700dd.a(this.e);
        }
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "processCompanionClick: VAST clickThroughUrl=" + str + ", companion trackers count=" + y3.a.size() + ", using VAST trackers=" + y3.a.isEmpty());
        }
        a((short) 1, str, listA);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(short s, String str, List list) {
        List list2;
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("NativeClickProcessor", "processAssetData: assetType=" + ((int) s) + ", url=" + str + ", assetTrackers count=" + list.size());
        }
        C2725ed c2725ed = this.e;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed, "<this>");
        ArrayList arrayListA = H4.a("click", c2725ed.b.c);
        List listM25176tfZsNJMlCixm = AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(list, arrayListA);
        InterfaceC3213x9 interfaceC3213x10 = this.f;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("NativeClickProcessor", "Response click trackers count=" + arrayListA.size() + ", combined trackers count=" + listM25176tfZsNJMlCixm.size());
        }
        String fallbackUrl = null;
        if (O3.a(str)) {
            list2 = listM25176tfZsNJMlCixm;
        } else {
            InterfaceC3213x9 interfaceC3213x11 = this.f;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a("NativeClickProcessor", "URL is not a network URL, using main link from response");
            }
            MainLink mainLink = this.e.b.b;
            str = mainLink != null ? mainLink.getUrl() : null;
            MainLink mainLink2 = this.e.b.b;
            fallbackUrl = mainLink2 != null ? mainLink2.getFallbackUrl() : null;
            InterfaceC3213x9 interfaceC3213x12 = this.f;
            list2 = arrayListA;
            if (interfaceC3213x12 != null) {
                ((C3239y9) interfaceC3213x12).a("NativeClickProcessor", "Main link URL=" + str + ", fallbackUrl=" + fallbackUrl);
                list2 = arrayListA;
            }
        }
        if (str == null) {
            InterfaceC3213x9 interfaceC3213x13 = this.f;
            if (interfaceC3213x13 != null) {
                ((C3239y9) interfaceC3213x13).a("NativeClickProcessor", "Final URL is null, skipping click processing");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x14 = this.f;
        if (interfaceC3213x14 != null) {
            ((C3239y9) interfaceC3213x14).a("NativeClickProcessor", "Handling click: finalUrl=" + str + ", fallbackUrl=" + fallbackUrl + ", firing " + list2.size() + " beacons");
        }
        this.a.b(str, fallbackUrl);
        this.d.a(s, list2);
    }
}
