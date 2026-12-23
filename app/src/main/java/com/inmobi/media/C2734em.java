package com.inmobi.media;

import android.text.TextUtils;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.C0351We;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.C2734em;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.inmobi.media.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2734em {
    public final AdConfig.VastVideoConfig a;
    public final Ml b;
    public final C3239y9 c;
    public int d;
    public boolean e;
    public String f;
    public String g;
    public final ArrayList h;
    public final ArrayList i;
    public String j;
    public String k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;

    public C2734em(AdConfig.VastVideoConfig vastVideoConfig, Ml ml, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vastVideoConfig, "vastVideoConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ml, "vastEventProcessor");
        this.a = vastVideoConfig;
        this.b = ml;
        this.c = c3239y9;
        this.f = "";
        this.g = "";
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = "";
        this.k = "";
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object a(C2734em c2734em, XmlPullParser xmlPullParser, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Vl vl;
        String string;
        C0344Ve c0344Ve;
        c2734em.getClass();
        if (abstractC1771ixm instanceof Vl) {
            vl = (Vl) abstractC1771ixm;
            int i = vl.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                vl.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                vl = new Vl(c2734em, abstractC1771ixm);
            }
        } else {
            vl = new Vl(c2734em, abstractC1771ixm);
        }
        Object obj = vl.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = vl.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C0344Ve c0344Ve2 = new C0344Ve();
            try {
                string = xmlPullParser.getAttributeValue(null, "adType").toString();
            } catch (Exception unused) {
                string = "video";
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(string, "video")) {
                throw new Sl((short) 1125);
            }
            InterfaceC1907DjtfZs wl = new Wl(c2734em, null, c0344Ve2, xmlPullParser);
            vl.a = c0344Ve2;
            vl.d = 1;
            if (c2734em.a(xmlPullParser, "Ad", wl, vl) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c0344Ve = c0344Ve2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0344Ve = vl.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (c0344Ve.f18051hKqkFVOX) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        throw new Sl((short) 1101);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(C2734em c2734em, XmlPullParser xmlPullParser, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Zl zl;
        C0344Ve c0344Ve;
        C0344Ve c0344Ve2;
        c2734em.getClass();
        if (abstractC1771ixm instanceof Zl) {
            zl = (Zl) abstractC1771ixm;
            int i = zl.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                zl.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                zl = new Zl(c2734em, abstractC1771ixm);
            }
        } else {
            zl = new Zl(c2734em, abstractC1771ixm);
        }
        Object obj = zl.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = zl.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C0344Ve c0344Ve3 = new C0344Ve();
            C0344Ve c0344Ve4 = new C0344Ve();
            InterfaceC1907DjtfZs c2631am = new C2631am(xmlPullParser, c2734em, c0344Ve4, c0344Ve3, null);
            zl.a = c0344Ve3;
            zl.b = c0344Ve4;
            zl.e = 1;
            if (c2734em.a(xmlPullParser, "VAST", c2631am, zl) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c0344Ve = c0344Ve4;
            c0344Ve2 = c0344Ve3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException(hMPwF.wPwdwTdhPKV);
            }
            c0344Ve = zl.b;
            c0344Ve2 = zl.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (c0344Ve2.f18051hKqkFVOX) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (c0344Ve.f18051hKqkFVOX) {
            throw new Sl((short) 1124);
        }
        throw new Sl((short) 1102);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(C2734em c2734em, XmlPullParser xmlPullParser, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2683cm c2683cm;
        C0344Ve c0344Ve;
        c2734em.getClass();
        if (abstractC1771ixm instanceof C2683cm) {
            c2683cm = (C2683cm) abstractC1771ixm;
            int i = c2683cm.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2683cm.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2683cm = new C2683cm(c2734em, abstractC1771ixm);
            }
        } else {
            c2683cm = new C2683cm(c2734em, abstractC1771ixm);
        }
        Object obj = c2683cm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2683cm.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            int i3 = c2734em.d + 1;
            c2734em.d = i3;
            if (i3 > c2734em.a.getMaxWrapperLimit()) {
                throw new Sl((short) 1107);
            }
            C0344Ve c0344Ve2 = new C0344Ve();
            InterfaceC1907DjtfZs c2709dm = new C2709dm(c2734em, null, c0344Ve2, xmlPullParser);
            c2683cm.a = c0344Ve2;
            c2683cm.d = 1;
            if (c2734em.a(xmlPullParser, "Wrapper", c2709dm, c2683cm) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c0344Ve = c0344Ve2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0344Ve = c2683cm.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (c0344Ve.f18051hKqkFVOX) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        throw new Sl((short) 1121);
    }

    public static final com.dev47apps.obsdroidcam.Ho d(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "CompanionClickTracking")) {
            String strB = Nl.b(c2734em.v(xmlPullParser));
            if (!Nl.a(strB)) {
                strB = null;
            }
            Je je = strB != null ? new Je(strB, "click") : null;
            if (je != null) {
                c2734em.m.add(je);
            }
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "TrackingEvents")) {
            c2734em.m.addAll(c2734em.o(xmlPullParser));
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho e(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Companion")) {
            c2734em.q(xmlPullParser);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho h(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "TrackingEvents")) {
            c2734em.i.addAll(c2734em.o(xmlPullParser));
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "VideoClicks")) {
            c2734em.a(xmlPullParser, false);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            return;
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public final void f(XmlPullParser xmlPullParser) {
        String strB = Nl.b(v(xmlPullParser));
        if (strB.length() != 0) {
            if (!Nl.a(strB)) {
                strB = null;
            }
            if (strB == null) {
                return;
            }
            this.i.add(new Je(strB, "Impression"));
            return;
        }
        C3239y9 c3239y9 = this.c;
        if (c3239y9 != null) {
            c3239y9.b("VastParser", "Vast Tracker Error: Impression");
        }
    }

    public final void g(final XmlPullParser xmlPullParser) throws Sl {
        final C0344Ve c0344Ve = new C0344Ve();
        a(xmlPullParser, "InLine", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Fv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, c0344Ve);
            }
        });
        if (!c0344Ve.f18051hKqkFVOX) {
            throw new Sl((short) 1122);
        }
    }

    public final void i(final XmlPullParser xmlPullParser) {
        final C0351We c0351We = new C0351We();
        a(xmlPullParser, "CompanionAds", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Pv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, c0351We);
            }
        });
        if (this.n.size() != 0) {
            if (this.e) {
                C3239y9 c3239y9 = this.c;
                if (c3239y9 != null) {
                    c3239y9.a("VastParser", "VAST Companion Error: Format not supported");
                }
                Map mapA = Hk.a(this.b.a);
                mapA.put("errorCode", (short) 1152);
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("VastParseEvent", mapA, EnumC3276zk.SDK);
                return;
            }
            return;
        }
        if (this.e) {
            HashMap map = new HashMap();
            map.put("[ERRORCODE]", String.valueOf(604));
            map.put("[ADSERVINGID]", this.g);
            map.put("[UNIVERSALADID]", this.f);
            Ml.a(map, this.i, this.c);
            Map mapA2 = Hk.a(this.b.a);
            mapA2.put("errorCode", (short) 1150);
            C3172vk c3172vk2 = C3172vk.a;
            C3172vk.b("VastParseEvent", mapA2, EnumC3276zk.SDK);
            return;
        }
        if (c0351We.f18110hKqkFVOX > 0) {
            HashMap map2 = new HashMap();
            map2.put("[ERRORCODE]", String.valueOf(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE));
            map2.put("[ADSERVINGID]", this.g);
            map2.put("[UNIVERSALADID]", this.f);
            Ml.a(map2, this.i, this.c);
            Map mapA3 = Hk.a(this.b.a);
            mapA3.put("errorCode", (short) 1151);
            C3172vk c3172vk3 = C3172vk.a;
            C3172vk.b("VastParseEvent", mapA3, EnumC3276zk.SDK);
        }
    }

    public final boolean j(final XmlPullParser xmlPullParser) {
        final C0344Ve c0344Ve = new C0344Ve();
        a(xmlPullParser, "Creative", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Rv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.b(xmlPullParser, this, c0344Ve);
            }
        });
        return c0344Ve.f18051hKqkFVOX;
    }

    public final void k(final XmlPullParser xmlPullParser) throws Sl {
        final C0344Ve c0344Ve = new C0344Ve();
        final C0344Ve c0344Ve2 = new C0344Ve();
        a(xmlPullParser, "Creatives", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Kv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, c0344Ve, this, c0344Ve2);
            }
        });
        if (!c0344Ve.f18051hKqkFVOX) {
            throw new Sl((short) 1112);
        }
        if (!c0344Ve2.f18051hKqkFVOX) {
            throw new Sl((short) 1111);
        }
    }

    public final void l(final XmlPullParser xmlPullParser) throws Sl {
        final C0344Ve c0344Ve = new C0344Ve();
        final C0344Ve c0344Ve2 = new C0344Ve();
        a(xmlPullParser, "Linear", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Gv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, c0344Ve, c0344Ve2);
            }
        });
        if (!c0344Ve.f18051hKqkFVOX) {
            throw new Sl((short) 1116);
        }
        if (!c0344Ve2.f18051hKqkFVOX) {
            throw new Sl((short) 1117);
        }
    }

    public final ArrayList m(final XmlPullParser xmlPullParser) throws Sl {
        final ArrayList arrayList = new ArrayList();
        final C0344Ve c0344Ve = new C0344Ve();
        final C0344Ve c0344Ve2 = new C0344Ve();
        a(xmlPullParser, "MediaFiles", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Ov
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, c0344Ve2, c0344Ve, arrayList);
            }
        });
        if (!c0344Ve2.f18051hKqkFVOX) {
            throw new Sl((short) 1118);
        }
        if (arrayList.isEmpty()) {
            throw new Sl((short) 1119);
        }
        if (c0344Ve.f18051hKqkFVOX) {
            Map mapA = Hk.a(this.b.a);
            mapA.put("errorCode", (short) 1153);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("VastParseEvent", mapA, EnumC3276zk.SDK);
        }
        return arrayList;
    }

    public final int n(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 == null) {
                return -1;
            }
            c3239y9.b("VastParser", "Parsing failed.");
            return -1;
        } catch (XmlPullParserException unused2) {
            C3239y9 c3239y10 = this.c;
            if (c3239y10 == null) {
                return -1;
            }
            c3239y10.b("VastParser", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
            return -1;
        }
    }

    public final ArrayList o(final XmlPullParser xmlPullParser) {
        final ArrayList arrayList = new ArrayList();
        a(xmlPullParser, "TrackingEvents", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Sv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, arrayList);
            }
        });
        return arrayList;
    }

    public final void p(final XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "vendor");
        if (attributeValue == null) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 != null) {
                c3239y9.b("VastParser", "VAST Schema Validation Error: Vendor not found");
                return;
            }
            return;
        }
        final C0344Ve c0344Ve = new C0344Ve();
        final C0365Ye c0365Ye = new C0365Ye();
        c0365Ye.f18220hKqkFVOX = "";
        final C0365Ye c0365Ye2 = new C0365Ye();
        final ArrayList arrayList = new ArrayList();
        a(xmlPullParser, "Verification", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Qv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, c0344Ve, this, c0365Ye, c0365Ye2, arrayList);
            }
        });
        if (!c0344Ve.f18051hKqkFVOX) {
            HashMap map = new HashMap();
            map.put("[REASON]", String.valueOf(2));
            map.put("[ADSERVINGID]", this.g);
            map.put("[UNIVERSALADID]", this.f);
            Ml.a(map, arrayList, this.c);
            return;
        }
        if (!Nl.a((String) c0365Ye.f18220hKqkFVOX)) {
            HashMap map2 = new HashMap();
            map2.put("[REASON]", String.valueOf(3));
            map2.put("[ADSERVINGID]", this.g);
            map2.put("[UNIVERSALADID]", this.f);
            Ml.a(map2, arrayList, this.c);
            return;
        }
        this.i.add(new Nf(attributeValue, (String) c0365Ye2.f18220hKqkFVOX, (String) c0365Ye.f18220hKqkFVOX));
        C3239y9 c3239y10 = this.c;
        if (c3239y10 != null) {
            c3239y10.a("VastParser", "OMID ADVerification URL : " + c0365Ye.f18220hKqkFVOX);
        }
    }

    public final void q(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Companion", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Ev
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.d(xmlPullParser, this);
            }
        });
    }

    public final void r(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "CompanionAds", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Iv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.e(xmlPullParser, this);
            }
        });
    }

    public final void s(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Creative", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Mv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.f(xmlPullParser, this);
            }
        });
    }

    public final void t(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Creatives", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Dv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.g(xmlPullParser, this);
            }
        });
    }

    public final void u(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Linear", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Uv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.h(xmlPullParser, this);
            }
        });
    }

    public final String v(XmlPullParser xmlPullParser) {
        String text;
        int iN = n(xmlPullParser);
        if ((iN == 4 || iN == 5) && (text = xmlPullParser.getText()) != null && N3.a(text)) {
            return text;
        }
        return null;
    }

    public static final com.dev47apps.obsdroidcam.Ho g(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Creative")) {
            c2734em.s(xmlPullParser);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho f(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "Linear")) {
            c2734em.u(xmlPullParser);
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "CompanionAds")) {
            c2734em.r(xmlPullParser);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void e(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Extensions", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Jv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.c(xmlPullParser, this);
            }
        });
    }

    public final void h(final XmlPullParser xmlPullParser) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final C0365Ye c0365Ye = new C0365Ye();
        a(xmlPullParser, "Companion", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Hv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this, arrayList, c0365Ye, arrayList2);
            }
        });
        if (arrayList.isEmpty()) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 != null) {
                c3239y9.b("VastParser", "VAST Companion Error: No Companion resources found");
                return;
            }
            return;
        }
        this.n.add(new Ll(arrayList, arrayList2, this.m));
    }

    public final void d(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Extension", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Nv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.b(xmlPullParser, this);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    public static final com.dev47apps.obsdroidcam.Ho b(XmlPullParser xmlPullParser, C2734em c2734em, C0344Ve c0344Ve) throws XmlPullParserException, Sl, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            c2734em.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -2018804923) {
                if (iHashCode != 1150879268) {
                    if (iHashCode == 1539775849 && name.equals("UniversalAdId")) {
                        String strV = c2734em.v(xmlPullParser);
                        if (strV == null) {
                            strV = "";
                        }
                        c2734em.f = strV;
                    } else {
                        c2734em.getClass();
                        w(xmlPullParser);
                    }
                } else if (name.equals("CompanionAds")) {
                    c2734em.i(xmlPullParser);
                } else {
                    c2734em.getClass();
                    w(xmlPullParser);
                }
            } else if (name.equals("Linear")) {
                c0344Ve.f18051hKqkFVOX = true;
                c2734em.l(xmlPullParser);
            } else {
                c2734em.getClass();
                w(xmlPullParser);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.inmobi.media.em] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    public final Object a(String str, ArrayList arrayList, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Ul ul;
        int i;
        if (abstractC1771ixm instanceof Ul) {
            ul = (Ul) abstractC1771ixm;
            int i2 = ul.d;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                ul.d = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                ul = new Ul(this, abstractC1771ixm);
            }
        } else {
            ul = new Ul(this, abstractC1771ixm);
        }
        Object obj = ul.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = ul.d;
        ?? r3 = 1;
        try {
            if (i3 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                ul.a = arrayList;
                ul.d = 1;
                arrayList = arrayList;
                if (a(str, ul) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = ul.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                arrayList = list;
            }
            r3 = this.f;
            return new Pl(r3, this.g, this.i, this.j, this.k, this.n, this.l);
        } catch (Sl e) {
            short s = e.a;
            int i4 = 0;
            if (s == 1100 || s == 1102) {
                i = 303;
            } else if (s == 1101 || s == 1124 || s == 1125 || s == 1103 || s == 1120 || s == 1121 || s == 1123 || s == 1122 || s == 1112 || s == 1109 || s == 1115 || s == 1116 || s == 1117) {
                i = 101;
            } else if (s == 1104) {
                i = 100;
            } else if (s == 1105 || s == 1106) {
                i = 900;
            } else if (s == 1107) {
                i = Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE;
            } else if (s == 1108 || s == 1114) {
                i = 300;
            } else if (s == 1111) {
                i = 201;
            } else if (s == 1113) {
                i = Sdk.SDKError.Reason.MRAID_ERROR_VALUE;
            } else if (s == 1118) {
                i = 401;
            } else {
                i = s == 1119 ? 403 : 0;
            }
            C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("[ERRORCODE]", String.valueOf(i));
            C0239Ib c0239IbM21734zyhKqkFVOX2 = AbstractC1393wn.m21734zyhKqkFVOX("[ADSERVINGID]", this.g);
            C0239Ib c0239IbM21734zyhKqkFVOX3 = AbstractC1393wn.m21734zyhKqkFVOX("[UNIVERSALADID]", this.f);
            C0239Ib[] c0239IbArr = new C0239Ib[3];
            c0239IbArr[0] = c0239IbM21734zyhKqkFVOX;
            c0239IbArr[r3] = c0239IbM21734zyhKqkFVOX2;
            c0239IbArr[2] = c0239IbM21734zyhKqkFVOX3;
            HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(c0239IbArr);
            short s2 = e.a;
            if (s2 != 1102 && s2 != 1124) {
                Ml.a(mapM19185qkFVOXoBRSAaY, this.i, this.c);
            } else {
                Ml.a(mapM19185qkFVOXoBRSAaY, AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(this.h, this.i), this.c);
            }
            C3239y9 c3239y9 = this.c;
            String str2 = hMPwF.sdTVK;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mapM19185qkFVOXoBRSAaY, str2);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "urls");
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            for (String str3 : arrayList) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "<this>");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mapM19185qkFVOXoBRSAaY, str2);
                String strM18194EcrQTnpuWeU = str3;
                for (Map.Entry entry : mapM19185qkFVOXoBRSAaY.entrySet()) {
                    strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
                }
                arrayList2.add(strM18194EcrQTnpuWeU);
            }
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                String str4 = (String) obj2;
                E3 e3 = E3.a;
                Rg rg = Rg.REGULAR;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "url");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rg, "priority");
                Ug.a(rg, new C3155v3(str4, c3239y9, null));
            }
            throw e;
        }
    }

    public final void c(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, JmghxPSwNM.kqbU, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Lv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, this);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho c(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        String attributeValue;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Extension")) {
            try {
                attributeValue = xmlPullParser.getAttributeValue(null, "type");
            } catch (Exception unused) {
                attributeValue = "";
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(attributeValue, "AdVerifications")) {
                c2734em.d(xmlPullParser);
            }
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final Je b(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "event");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "offset");
        String strB = Nl.b(v(xmlPullParser));
        if (!Nl.a(strB)) {
            return null;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(attributeValue, "progress")) {
            if (attributeValue2 == null || attributeValue2.length() == 0) {
                return null;
            }
            if (!new C0488cf("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$").m19754EcrQTnpuWeUzy(attributeValue2) && !new C0488cf("^0?[0-9]%$|^100%$|^[1-9][0-9]%$").m19754EcrQTnpuWeUzy(attributeValue2)) {
                C3239y9 c3239y9 = this.c;
                if (c3239y9 != null) {
                    c3239y9.b("VastParser", "VAST Schema Validation Error: " + attributeValue2 + " is not a valid offset");
                }
            } else {
                return new W5(strB, attributeValue2);
            }
        } else {
            if (AbstractC2760fm.a.contains(attributeValue)) {
                com.dev47apps.obsdroidcam.N.m18273ixm(attributeValue);
                return new Je(strB, attributeValue);
            }
            C3239y9 c3239y10 = this.c;
            if (c3239y10 != null) {
                c3239y10.a("VastParser", "VAST Schema Validation Error: UnKnown Event: " + attributeValue);
            }
        }
        return null;
    }

    public static final com.dev47apps.obsdroidcam.Ho b(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "AdVerifications")) {
            c2734em.c(xmlPullParser);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2657bm c2657bm;
        if (abstractC1771ixm instanceof C2657bm) {
            c2657bm = (C2657bm) abstractC1771ixm;
            int i = c2657bm.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2657bm.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2657bm = new C2657bm(this, abstractC1771ixm);
            }
        } else {
            c2657bm = new C2657bm(this, abstractC1771ixm);
        }
        Object obj = c2657bm.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2657bm.c;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                if (TextUtils.isEmpty(str)) {
                    C3239y9 c3239y9 = this.c;
                    if (c3239y9 != null) {
                        c3239y9.b("VastParser", "VAST Schema validation error: Empty VastXML");
                    }
                    throw new Sl((short) 1100);
                }
                try {
                    XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                    F5.a.getClass();
                    if (!F5.s()) {
                        xmlPullParserFactoryNewInstance.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                    }
                    XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                    xmlPullParserNewPullParser.setInput(new StringReader(str));
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(xmlPullParserNewPullParser, "apply(...)");
                    c2657bm.c = 1;
                    if (a(xmlPullParserNewPullParser, c2657bm) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                } catch (XmlPullParserException unused) {
                    C3239y9 c3239y10 = this.c;
                    if (c3239y10 != null) {
                        c3239y10.b("VastParser", "VAST Schema validation error: (XmlPullParserException)");
                    }
                    throw new Sl((short) 1104);
                } catch (Exception unused2) {
                    C3239y9 c3239y11 = this.c;
                    if (c3239y11 != null) {
                        c3239y11.b("VastParser", "VAST Schema validation error: (Exception)");
                    }
                    throw new Sl((short) 1105);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Sl e) {
            C3239y9 c3239y12 = this.c;
            if (c3239y12 != null) {
                c3239y12.b("VastParser", "VAST Schema validation error: " + ((int) e.a));
            }
            throw e;
        } catch (Exception e2) {
            C3239y9 c3239y13 = this.c;
            if (c3239y13 != null) {
                String string = Arrays.toString(e2.getStackTrace());
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                c3239y13.b("VastParser", "VAST Schema validation error: (Exception) " + string);
            }
            throw new Sl((short) 1106);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(XmlPullParser xmlPullParser, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Xl xl;
        C0344Ve c0344Ve;
        if (abstractC1771ixm instanceof Xl) {
            xl = (Xl) abstractC1771ixm;
            int i = xl.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                xl.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                xl = new Xl(this, abstractC1771ixm);
            }
        } else {
            xl = new Xl(this, abstractC1771ixm);
        }
        Object obj = xl.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = xl.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C0344Ve c0344Ve2 = new C0344Ve();
            InterfaceC1907DjtfZs yl = new Yl(this, null, c0344Ve2, xmlPullParser);
            xl.a = c0344Ve2;
            xl.d = 1;
            if (a(xmlPullParser, "VAST", yl, xl) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c0344Ve = c0344Ve2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0344Ve = xl.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (c0344Ve.f18051hKqkFVOX) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        throw new Sl((short) 1103);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, C0344Ve c0344Ve) throws XmlPullParserException, Sl, IOException {
        String name = xmlPullParser.getName();
        if (name != null) {
            switch (name) {
                case "AdVerifications":
                    c2734em.c(xmlPullParser);
                    break;
                case "Creatives":
                    c0344Ve.f18051hKqkFVOX = true;
                    c2734em.k(xmlPullParser);
                    break;
                case "AdServingId":
                    String strV = c2734em.v(xmlPullParser);
                    if (strV == null) {
                        strV = "";
                    }
                    c2734em.g = strV;
                    break;
                case "Error":
                    Je jeA = c2734em.a("error", xmlPullParser);
                    if (jeA != null) {
                        c2734em.i.add(jeA);
                    }
                    break;
                case "Extensions":
                    c2734em.e(xmlPullParser);
                    break;
                case "Impression":
                    c2734em.f(xmlPullParser);
                    break;
                default:
                    c2734em.getClass();
                    w(xmlPullParser);
                    break;
            }
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C0344Ve c0344Ve, C2734em c2734em, C0344Ve c0344Ve2) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Creative")) {
            c0344Ve.f18051hKqkFVOX = true;
            if (c2734em.j(xmlPullParser)) {
                c0344Ve2.f18051hKqkFVOX = true;
            }
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, C0344Ve c0344Ve, C0344Ve c0344Ve2) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            c2734em.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -2049897434) {
                if (iHashCode != -1927368268) {
                    if (iHashCode != -385055469) {
                        if (iHashCode == 611554000 && name.equals("TrackingEvents")) {
                            c2734em.i.addAll(c2734em.o(xmlPullParser));
                        } else {
                            c2734em.getClass();
                            w(xmlPullParser);
                        }
                    } else if (name.equals("MediaFiles")) {
                        c0344Ve2.f18051hKqkFVOX = true;
                        c2734em.l.addAll(c2734em.m(xmlPullParser));
                    } else {
                        c2734em.getClass();
                        w(xmlPullParser);
                    }
                } else if (name.equals("Duration")) {
                    c2734em.k = c2734em.a(xmlPullParser);
                    c0344Ve.f18051hKqkFVOX = true;
                } else {
                    c2734em.getClass();
                    w(xmlPullParser);
                }
            } else if (name.equals("VideoClicks")) {
                c2734em.a(xmlPullParser, true);
            } else {
                c2734em.getClass();
                w(xmlPullParser);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final String a(XmlPullParser xmlPullParser) throws XmlPullParserException, Sl {
        String strV = v(xmlPullParser);
        if (strV != null) {
            if (TextUtils.isEmpty(strV) ? false : new C0488cf(Rmgpdv.jsZjWLmykJ).m19754EcrQTnpuWeUzy(strV)) {
                return strV;
            }
        }
        C3239y9 c3239y9 = this.c;
        if (c3239y9 != null) {
            c3239y9.b("VastParser", "VAST Schema Validation Error: Invalid Duration " + xmlPullParser.getEventType());
        }
        throw new Sl((short) 1115);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, C0351We c0351We) throws XmlPullParserException, IOException {
        int i;
        String str = DkmxfR.pcCtHnYsNQDk;
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Companion")) {
            c2734em.getClass();
            w(xmlPullParser);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c0351We.f18110hKqkFVOX++;
        int i2 = 0;
        try {
            String attributeValue = xmlPullParser.getAttributeValue(null, "width");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(attributeValue, str);
            i = Integer.parseInt(attributeValue);
        } catch (Exception unused) {
            C3239y9 c3239y9 = c2734em.c;
            if (c3239y9 != null) {
                c3239y9.b("VastParser", "Invalid width encountered for a companion and ignoring that.");
            }
            i = 0;
        }
        try {
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "height");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(attributeValue2, str);
            i2 = Integer.parseInt(attributeValue2);
        } catch (Exception unused2) {
            C3239y9 c3239y10 = c2734em.c;
            if (c3239y10 != null) {
                c3239y10.b("VastParser", "Invalid height encountered for a companion and ignoring that.");
            }
        }
        if (i > 0 && i2 > 0) {
            c2734em.h(xmlPullParser);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, List list, C0365Ye c0365Ye, List list2) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            c2734em.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -348198615) {
                if (iHashCode != 611554000) {
                    if (iHashCode != 676623548) {
                        if (iHashCode == 1877773523 && name.equals("CompanionClickTracking")) {
                            String strB = Nl.b(c2734em.v(xmlPullParser));
                            if (!Nl.a(strB)) {
                                strB = null;
                            }
                            Je je = strB != null ? new Je(strB, "click") : null;
                            if (je != null) {
                                list2.add(je);
                            }
                        } else {
                            c2734em.getClass();
                            w(xmlPullParser);
                        }
                    } else if (name.equals("StaticResource")) {
                        c2734em.a(xmlPullParser, list);
                    } else {
                        c2734em.getClass();
                        w(xmlPullParser);
                    }
                } else if (name.equals("TrackingEvents")) {
                    list2.addAll(c2734em.o(xmlPullParser));
                } else {
                    c2734em.getClass();
                    w(xmlPullParser);
                }
            } else if (name.equals("CompanionClickThrough")) {
                String strB2 = Nl.b(c2734em.v(xmlPullParser));
                if (Nl.a(strB2)) {
                    c0365Ye.f18220hKqkFVOX = strB2;
                } else {
                    C3239y9 c3239y9 = c2734em.c;
                    if (c3239y9 != null) {
                        c3239y9.b("VastParser", "Invalid ClickThrough URL: " + xmlPullParser.getText());
                    }
                }
            } else {
                c2734em.getClass();
                w(xmlPullParser);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(XmlPullParser xmlPullParser, List list) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "creativeType");
        String strB = Nl.b(v(xmlPullParser));
        if (!Nl.a(strB)) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 != null) {
                c3239y9.a("VastParser", "VAST Companion Error: StaticResource URL is null or empty");
                return;
            }
            return;
        }
        if (attributeValue == null || com.dev47apps.obsdroidcam.Pk.m18528zyhK(attributeValue)) {
            return;
        }
        List<String> allowedCompanionType = this.a.getAllowedCompanionType();
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(allowedCompanionType) || !allowedCompanionType.isEmpty()) {
            Iterator<T> it = allowedCompanionType.iterator();
            while (it.hasNext()) {
                if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz((String) it.next(), attributeValue, true)) {
                    list.add(new Qi(strB));
                    return;
                }
            }
        }
        C3239y9 c3239y10 = this.c;
        if (c3239y10 != null) {
            c3239y10.a("VastParser", "VAST Companion Error: Format not supported - " + attributeValue);
        }
        this.e = true;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, List list) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Tracking")) {
            Je jeB = c2734em.b(xmlPullParser);
            if (jeB != null) {
                list.add(jeB);
            }
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(final XmlPullParser xmlPullParser, final boolean z) {
        a(xmlPullParser, "VideoClicks", new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Tv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2734em.a(xmlPullParser, z, this);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, boolean z, C2734em c2734em) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "ClickThrough")) {
            if (z) {
                String strB = Nl.b(c2734em.v(xmlPullParser));
                if (Nl.a(strB)) {
                    c2734em.j = strB;
                }
            }
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "ClickTracking")) {
            Je jeA = c2734em.a("click", xmlPullParser);
            if (jeA != null) {
                c2734em.i.add(jeA);
            }
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final boolean a(int i, int i2, String str, String str2, int i3) {
        if (Nl.a(str) && i > 0 && i2 > 0) {
            if (this.a.getBitRate().getBitrate_mandatory() && i3 <= 0) {
                C3239y9 c3239y9 = this.c;
                if (c3239y9 != null) {
                    c3239y9.b("VastParser", "VAST Schema Validation Error: Bitrate not found or invalid - " + i3);
                }
                return false;
            }
            if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(str2, "Progressive", true)) {
                return true;
            }
            C3239y9 c3239y10 = this.c;
            if (c3239y10 != null) {
                c3239y10.b("VastParser", "VAST Schema Validation Error: Delivery type NULL or invalid - " + str2);
            }
            return false;
        }
        C3239y9 c3239y11 = this.c;
        if (c3239y11 != null) {
            c3239y11.b("VastParser", "VAST Schema Validation Error: Invalid Media - " + str + " " + i + ", " + i2);
        }
        return false;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em, C0344Ve c0344Ve, C0344Ve c0344Ve2, List list) throws XmlPullParserException, IOException {
        int i;
        int i2;
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "MediaFile")) {
            c2734em.getClass();
            w(xmlPullParser);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c0344Ve.f18051hKqkFVOX = true;
        String attributeValue = xmlPullParser.getAttributeValue(null, "delivery");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "type");
        int i3 = 0;
        try {
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "bitrate");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(attributeValue3, "getAttributeValue(...)");
            i = Integer.parseInt(attributeValue3);
        } catch (Exception unused) {
            C3239y9 c3239y9 = c2734em.c;
            if (c3239y9 != null) {
                c3239y9.b("VastParser", "Invalid Value for BitRate.");
            }
            i = 0;
        }
        try {
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "width");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(attributeValue4, "getAttributeValue(...)");
            i2 = Integer.parseInt(attributeValue4);
        } catch (Exception unused2) {
            C3239y9 c3239y10 = c2734em.c;
            if (c3239y10 != null) {
                c3239y10.b("VastParser", "Invalid Value for Media Width.");
            }
            i2 = 0;
        }
        try {
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "height");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(attributeValue5, "getAttributeValue(...)");
            i3 = Integer.parseInt(attributeValue5);
        } catch (Exception unused3) {
            C3239y9 c3239y11 = c2734em.c;
            if (c3239y11 != null) {
                c3239y11.b("VastParser", "Invalid Value for Media Height.");
            }
        }
        int i4 = i3;
        String strB = Nl.b(c2734em.v(xmlPullParser));
        if (!c2734em.a(i2, i4, strB, attributeValue, i)) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (attributeValue2 != null) {
            List<String> allowedContentType = c2734em.a.getAllowedContentType();
            if (!AbstractC0361Ya.m19411zyhKqkFVOX(allowedContentType) || !allowedContentType.isEmpty()) {
                Iterator<T> it = allowedContentType.iterator();
                while (it.hasNext()) {
                    if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz((String) it.next(), attributeValue2, true)) {
                        com.dev47apps.obsdroidcam.N.m18273ixm(attributeValue);
                        com.dev47apps.obsdroidcam.N.m18273ixm(attributeValue2);
                        list.add(new Ol(i2, i4, strB, attributeValue, attributeValue2, i));
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            }
        }
        C3239y9 c3239y12 = c2734em.c;
        if (c3239y12 != null) {
            c3239y12.b("VastParser", "VAST Schema Validation Error: Media type Invalid - " + attributeValue2);
        }
        if (N3.a(attributeValue2)) {
            c0344Ve2.f18051hKqkFVOX = true;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C2734em c2734em) throws XmlPullParserException, IOException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), "Verification")) {
            c2734em.p(xmlPullParser);
        } else {
            c2734em.getClass();
            w(xmlPullParser);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    public static final com.dev47apps.obsdroidcam.Ho a(XmlPullParser xmlPullParser, C0344Ve c0344Ve, C2734em c2734em, C0365Ye c0365Ye, C0365Ye c0365Ye2, List list) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            c2734em.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != 611554000) {
                if (iHashCode != 1561251035) {
                    if (iHashCode == 1749252741 && name.equals("VerificationParameters")) {
                        c0365Ye2.f18220hKqkFVOX = Nl.b(c2734em.v(xmlPullParser));
                    } else {
                        c2734em.getClass();
                        w(xmlPullParser);
                    }
                } else if (name.equals("JavaScriptResource")) {
                    if (c0344Ve.f18051hKqkFVOX) {
                        c2734em.getClass();
                        w(xmlPullParser);
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                    String attributeValue = xmlPullParser.getAttributeValue(null, "apiFramework");
                    if (attributeValue != null && com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(attributeValue, "omid", false, 2, null)) {
                        c0344Ve.f18051hKqkFVOX = true;
                        c0365Ye.f18220hKqkFVOX = Nl.b(c2734em.v(xmlPullParser));
                    }
                } else {
                    c2734em.getClass();
                    w(xmlPullParser);
                }
            } else if (name.equals("TrackingEvents")) {
                list.addAll(c2734em.o(xmlPullParser));
            } else {
                c2734em.getClass();
                w(xmlPullParser);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final Je a(String str, XmlPullParser xmlPullParser) {
        String strB = Nl.b(v(xmlPullParser));
        if (!Nl.a(strB)) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 == null) {
                return null;
            }
            c3239y9.b(RUOsaeAVubb.JDVUWdTSfklkCLz, "Vast Tracker Error: " + str + " " + strB);
            return null;
        }
        return new Je(strB, str);
    }

    public final void a(XmlPullParser xmlPullParser, String str, gwGPDjtfZ gwgpdjtfz) {
        n(xmlPullParser);
        while (xmlPullParser.getEventType() != 1) {
            if (xmlPullParser.getName() != null && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xmlPullParser.getName(), str) && xmlPullParser.getEventType() == 3) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                gwgpdjtfz.invoke();
            }
            n(xmlPullParser);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0066 -> B:31:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0074 -> B:31:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(org.xmlpull.v1.XmlPullParser r6, java.lang.String r7, com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs r8, com.dev47apps.obsdroidcam.AbstractC1771ixm r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.inmobi.media.Tl
            if (r0 == 0) goto L13
            r0 = r9
            com.inmobi.media.Tl r0 = (com.inmobi.media.Tl) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            com.inmobi.media.Tl r0 = new com.inmobi.media.Tl
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.d
            java.lang.Object r1 = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs r6 = r0.c
            java.lang.String r7 = r0.b
            org.xmlpull.v1.XmlPullParser r8 = r0.a
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r9)
            r4 = r8
            r8 = r6
            r6 = r4
            goto L77
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r9)
            r5.n(r6)
        L40:
            int r9 = r6.getEventType()
            if (r9 != r3) goto L47
            goto L5e
        L47:
            java.lang.String r9 = r6.getName()
            if (r9 == 0) goto L61
            java.lang.String r9 = r6.getName()
            boolean r9 = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(r9, r7)
            if (r9 == 0) goto L61
            int r9 = r6.getEventType()
            r2 = 3
            if (r9 != r2) goto L61
        L5e:
            com.dev47apps.obsdroidcam.Ho r6 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX
            return r6
        L61:
            int r9 = r6.getEventType()
            r2 = 2
            if (r9 != r2) goto L77
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r3
            java.lang.Object r9 = r8.invoke(r0)
            if (r9 != r1) goto L77
            return r1
        L77:
            r5.n(r6)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2734em.a(org.xmlpull.v1.XmlPullParser, java.lang.String, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }
}
