package com.vungle.ads.internal.model;

import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1738EcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.C0690h1;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.C2119PDjtfZsNJMlC;
import com.dev47apps.obsdroidcam.F1;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O0;
import com.dev47apps.obsdroidcam.Pk;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.U3;
import com.dev47apps.obsdroidcam.X2;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.vungle.ads.AdConfig;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {
    public static final p Companion = new p();
    public final List a;
    public final v2 b;
    public Long c;
    public ConcurrentHashMap d;
    public Map e;
    public boolean f;
    public AdConfig g;
    public com.vungle.ads.internal.util.s h;
    public String i;
    public final LinkedHashMap j;

    public /* synthetic */ h0(int i, List list, v2 v2Var, Long l, ConcurrentHashMap concurrentHashMap, Map map, boolean z, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = v2Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = new ConcurrentHashMap();
        } else {
            this.d = concurrentHashMap;
        }
        if ((i & 16) == 0) {
            this.e = new HashMap();
        } else {
            this.e = map;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        this.g = null;
        this.h = null;
        if ((i & 64) == 0) {
            this.i = null;
        } else {
            this.i = str;
        }
        this.j = new LinkedHashMap();
    }

    public static final void a(h0 h0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(h0Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, NIUmUeJA.tIkvQxbafNdIxO);
        N.m18278jtfZsNJMlC(c1337vc, NucPvexsjct.duREsc);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || h0Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, new C1805ixm(q.a), h0Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || h0Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, u1.a, h0Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || h0Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, U3.f17845zyhKqkFVOX, h0Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || !N.m18265EcrQTnpuWeUzy(h0Var.d, new ConcurrentHashMap())) {
            F1 f1M19654EcrQTnpuWeUzy = AbstractC0399af.m19654EcrQTnpuWeUzy(ConcurrentHashMap.class);
            Ak ak = Ak.f16505zyhKqkFVOX;
            interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 3, new C2119PDjtfZsNJMlC(f1M19654EcrQTnpuWeUzy, null, new S1[]{ak, ak}), h0Var.d);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) || !N.m18265EcrQTnpuWeUzy(h0Var.e, new HashMap())) {
            Ak ak2 = Ak.f16505zyhKqkFVOX;
            interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 4, new X2(ak2, ak2), h0Var.e);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 5) || h0Var.f) {
            interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 5, h0Var.f);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 6) && h0Var.i == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 6, Ak.f16505zyhKqkFVOX, h0Var.i);
    }

    public final boolean A() {
        return N.m18265EcrQTnpuWeUzy(F(), "native");
    }

    public final boolean B() {
        Boolean bool;
        i iVarK = k();
        return ((iVarK == null || (bool = iVarK.C) == null) ? false : bool.booleanValue()) && !A();
    }

    public final boolean C() {
        z zVar;
        c0 c0Var;
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (zVar = iVarK.s) == null || (c0Var = zVar.a) == null || (bool = c0Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String D() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.a;
        }
        return null;
    }

    public final void E() {
        this.c = Long.valueOf(System.currentTimeMillis());
    }

    public final String F() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.t;
        }
        return null;
    }

    public final boolean G() {
        i iVarK = k();
        return (iVarK != null ? N.m18265EcrQTnpuWeUzy(iVarK.l(), Boolean.TRUE) : false) && !A();
    }

    public final boolean b() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.h) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final i c() {
        return k();
    }

    public final int d() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.a) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final String e() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.w;
        }
        return null;
    }

    public final v2 f() {
        return this.b;
    }

    public final C0645g1 g() {
        LinkedHashMap linkedHashMapS = s();
        C0690h1 c0690h1 = new C0690h1();
        for (Map.Entry entry : linkedHashMapS.entrySet()) {
            O0.m18341ixm(c0690h1, (String) entry.getKey(), (String) entry.getValue());
        }
        return c0690h1.m20403zyhKqkFVOX();
    }

    public final String h() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.a;
        }
        return null;
    }

    public final s i() {
        List list = this.a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (s) list.get(0);
    }

    public final AdConfig j() {
        return this.g;
    }

    public final i k() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.b;
        }
        return null;
    }

    public final String l() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.c;
        }
        return null;
    }

    public final l m() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.c;
        }
        return null;
    }

    public final String n() {
        String str;
        i iVarK = k();
        return (iVarK == null || (str = iVarK.v) == null) ? AppLovinMediationProvider.UNKNOWN : str;
    }

    public final String o() {
        v vVar;
        Map map;
        i iVarK = k();
        if (iVarK == null || (vVar = iVarK.u) == null || (map = vVar.a) == null) {
            return null;
        }
        return (String) map.get("OBSERVED_EXPERIMENTS");
    }

    public final String p() {
        return this.i;
    }

    public final com.vungle.ads.internal.util.s q() {
        return this.h;
    }

    public final List r() {
        l lVar;
        s sVarI = i();
        if (sVarI == null || (lVar = sVarI.c) == null) {
            return null;
        }
        return lVar.c;
    }

    public final LinkedHashMap s() {
        v vVar;
        Map map;
        v vVar2;
        Map map2;
        i iVarK = k();
        if ((iVarK != null ? iVarK.u : null) == null) {
            throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        i iVarK2 = k();
        if (iVarK2 != null && (vVar2 = iVarK2.u) != null && (map2 = vVar2.a) != null) {
            linkedHashMap.putAll(map2);
        }
        i iVarK3 = k();
        if (iVarK3 != null && (vVar = iVarK3.u) != null && (map = vVar.b) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = ((o) entry.getValue()).a;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        if (!this.d.isEmpty()) {
            linkedHashMap.putAll(this.d);
        }
        if (!this.e.isEmpty()) {
            linkedHashMap.putAll(this.e);
        }
        return linkedHashMap;
    }

    public final String t() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.i;
        }
        return null;
    }

    public final String u() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.o;
        }
        return null;
    }

    public final f0 v() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.A;
        }
        return null;
    }

    public final List w() {
        l lVar;
        s sVarI = i();
        if (sVarI == null || (lVar = sVarI.c) == null) {
            return null;
        }
        return lVar.b;
    }

    public final boolean x() {
        i iVarK = k();
        if (iVarK == null) {
            return false;
        }
        Long l = this.c;
        if (iVarK.e != null && l != null) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - l.longValue()) / 1000;
            Integer num = iVarK.e;
            if (jCurrentTimeMillis > (num != null ? Long.valueOf(num.intValue()) : null).longValue()) {
                return true;
            }
        } else if (iVarK.d != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
            Integer num2 = iVarK.d;
            if (jCurrentTimeMillis2 > (num2 != null ? Long.valueOf(num2.intValue()) : null).longValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        v vVarJ;
        Map mapB;
        String str;
        i iVarK = k();
        return (iVarK == null || (vVarJ = iVarK.j()) == null || (mapB = vVarJ.b()) == null || (str = (String) mapB.get("AD_PODDING")) == null || !Mk.m18205EcrQTnpuWeUz(str, "true", true)) ? false : true;
    }

    public final boolean z() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.g) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean b(String str) {
        v vVarJ;
        Map mapA;
        N.m18278jtfZsNJMlC(str, "failingUrl");
        if (!A()) {
            i iVarK = k();
            if (N.m18265EcrQTnpuWeUzy(iVarK != null ? iVarK.m() : null, str)) {
                return true;
            }
        }
        i iVarK2 = k();
        if (iVarK2 == null || (vVarJ = iVarK2.j()) == null || (mapA = vVarJ.a()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA.entrySet()) {
            if (N.m18265EcrQTnpuWeUzy(((o) entry.getValue()).c(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final int a() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.b) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void a(AdConfig adConfig) {
        this.g = adConfig;
    }

    public final void a(com.vungle.ads.internal.util.s sVar) {
        this.h = sVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final List b(String str, String str2, String str3) {
        Map mapK;
        Map mapK2;
        N.m18278jtfZsNJMlC(str, "event");
        i iVarK = k();
        if (iVarK != null && (mapK2 = iVarK.k()) != null && !mapK2.containsKey(str)) {
            new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, com.iab.omid.library.vungle.d.a("Arbitrary tpat key: ", str)).setLogEntry$vungle_ads_release(this.h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        i iVarK2 = k();
        List list = (iVarK2 == null || (mapK = iVarK2.k()) == null) ? null : (List) mapK.get(str);
        if (list != null && !list.isEmpty()) {
            switch (str) {
                case "checkpoint.0":
                    ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(a(a(a((String) it.next(), "{{{remote_play}}}", String.valueOf(!this.f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                    }
                    return arrayList;
                case "video.length":
                    ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(a((String) it2.next(), "{{{vlen}}}", str2));
                    }
                    return arrayList2;
                case "ad.loadDuration":
                    ArrayList arrayList3 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(a((String) it3.next(), "{{{time_dl}}}", str2));
                    }
                    return arrayList3;
                case "ad.close":
                    ArrayList arrayList4 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(a(a((String) it4.next(), "{{{dur}}}", str2), "{{{vol}}}", str3));
                    }
                    return arrayList4;
                case "deeplink.click":
                    ArrayList arrayList5 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(a((String) it5.next(), "{{{is_success}}}", str2));
                    }
                    return arrayList5;
                default:
                    if (str.equals("checkpoint.0")) {
                        ArrayList arrayList6 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
                        Iterator it6 = list.iterator();
                        while (it6.hasNext()) {
                            arrayList6.add(a(a(a((String) it6.next(), "{{{remote_play}}}", String.valueOf(!this.f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                        }
                        return arrayList6;
                    }
                    return list;
            }
        }
        new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, com.iab.omid.library.vungle.d.a("Empty tpat key: ", str)).setLogEntry$vungle_ads_release(this.h).logErrorNoReturnValue$vungle_ads_release();
        return null;
    }

    public final b a(String str) {
        N.m18278jtfZsNJMlC(str, "remoteUrl");
        return (b) this.j.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    public final ArrayList a(File file) {
        C0239Ib c0239Ib;
        v vVarJ;
        Map mapA;
        C0239Ib c0239IbM21734zyhKqkFVOX;
        i iVarK;
        String strM;
        Object objM17575EcrQTnpuWeUzy;
        File parentFile;
        N.m18278jtfZsNJMlC(file, "dir");
        ArrayList arrayList = new ArrayList();
        if (A() || (iVarK = k()) == null || (strM = iVarK.m()) == null) {
            c0239Ib = null;
        } else {
            String str = com.vungle.ads.internal.util.n.a(strM) ? strM : null;
            if (str == null) {
                c0239Ib = null;
            } else {
                try {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                    String path = new URI(str).getPath();
                    N.m18281oBRSAaY(path, "URI(url).path");
                    List listM18506fZsNJMlCix = Pk.m18506fZsNJMlCix(Pk.m18523qkFVOXoBRSAaY(path, '/'), new char[]{'/'}, false, 0, 6, null);
                    objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(listM18506fZsNJMlCix.size() >= 2 ? AbstractC2183aYbLdHgw.m25161x6428a58a(AbstractC2183aYbLdHgw.m25169zyhK(listM18506fZsNJMlCix, 2), "_", null, null, 0, null, null, 62, null) : "index.html");
                } catch (Throwable th) {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                    objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                }
                if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
                    objM17575EcrQTnpuWeUzy = null;
                }
                String str2 = (String) objM17575EcrQTnpuWeUzy;
                if (str2 == null || (parentFile = file.getParentFile()) == null) {
                    c0239Ib = null;
                } else {
                    c0239Ib = new C0239Ib(str, new File(parentFile, str2));
                }
            }
        }
        if (c0239Ib != null) {
            String str3 = (String) c0239Ib.m17687zyhKqkFVOX();
            File file2 = (File) c0239Ib.m17684EcrQTnpuWeUzy();
            this.i = file2.getAbsolutePath();
            if (!file2.exists()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdPayload", "No cacheable index file found, creating new one: " + file2);
                String absolutePath = file2.getAbsolutePath();
                N.m18281oBRSAaY(absolutePath, "indexFile.absolutePath");
                arrayList.add(new b(str3, absolutePath));
            }
        }
        i iVarK2 = k();
        if (iVarK2 != null && (vVarJ = iVarK2.j()) != null && (mapA = vVarJ.a()) != null) {
            for (Map.Entry entry : mapA.entrySet()) {
                String str4 = (String) entry.getKey();
                o oVar = (o) entry.getValue();
                String strC = oVar.c();
                if (strC != null && com.vungle.ads.internal.util.n.a(strC)) {
                    String absolutePath2 = new File(file, com.vungle.ads.internal.util.n.a(strC, oVar.b())).getAbsolutePath();
                    Integer numA = oVar.a();
                    if (!A() && b()) {
                        if (B()) {
                            c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(Boolean.TRUE, Integer.valueOf(Math.max(0, numA != null ? numA.intValue() : 0)));
                        } else {
                            c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(Boolean.FALSE, null);
                        }
                    } else {
                        c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX(Boolean.TRUE, null);
                    }
                    boolean zBooleanValue = ((Boolean) c0239IbM21734zyhKqkFVOX.m17687zyhKqkFVOX()).booleanValue();
                    Integer num = (Integer) c0239IbM21734zyhKqkFVOX.m17684EcrQTnpuWeUzy();
                    N.m18281oBRSAaY(absolutePath2, "filePath");
                    b bVar = new b(str4, strC, absolutePath2, zBooleanValue, num);
                    String strB = oVar.b();
                    if (strB != null) {
                        bVar.a(strB);
                    }
                    arrayList.add(bVar);
                    if (zBooleanValue && num != null) {
                        this.j.put(strC, bVar);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            AbstractC1738EcrQTnpuWeUzy.m23274sNJMlCixm(arrayList, new g0());
        }
        return arrayList;
    }

    public static /* synthetic */ List a(h0 h0Var, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return h0Var.b(str, str2, null);
    }

    public final void a(String str, String str2, String str3, String str4) {
        N.m18278jtfZsNJMlC(str, "title");
        N.m18278jtfZsNJMlC(str2, "body");
        N.m18278jtfZsNJMlC(str3, "keepWatching");
        N.m18278jtfZsNJMlC(str4, "close");
        if (str.length() > 0) {
            this.e.put("INCENTIVIZED_TITLE_TEXT", str);
        }
        if (str2.length() > 0) {
            this.e.put("INCENTIVIZED_BODY_TEXT", str2);
        }
        if (str3.length() > 0) {
            this.e.put("INCENTIVIZED_CONTINUE_TEXT", str3);
        }
        if (str4.length() > 0) {
            this.e.put("INCENTIVIZED_CLOSE_TEXT", str4);
        }
    }

    public final int a(Boolean bool) {
        Integer numG;
        int iIntValue;
        Integer numH;
        if (N.m18265EcrQTnpuWeUzy(bool, Boolean.TRUE)) {
            i iVarK = k();
            if (iVarK == null || (numH = iVarK.h()) == null) {
                return 0;
            }
            iIntValue = numH.intValue();
        } else {
            i iVarK2 = k();
            if (iVarK2 == null || (numG = iVarK2.g()) == null) {
                return 0;
            }
            iIntValue = numG.intValue();
        }
        return iIntValue * 1000;
    }

    public static String a(String str, String str2, String str3) {
        String strQuote = Pattern.quote(str2);
        N.m18281oBRSAaY(strQuote, "quote(oldValue)");
        C0488cf c0488cf = new C0488cf(strQuote);
        if (str3 == null) {
            str3 = "";
        }
        return c0488cf.m19756ixm(str, str3);
    }

    public final synchronized void a(File file, String str) {
        N.m18278jtfZsNJMlC(str, "adIdentifier");
        N.m18278jtfZsNJMlC(file, "localFile");
        if (file.exists()) {
            ConcurrentHashMap concurrentHashMap = this.d;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("file://");
            sbA.append(file.getAbsolutePath());
            concurrentHashMap.put(str, sbA.toString());
        }
    }
}
