package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.inmobi.media.core.config.models.Config;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class Sh {
    public final F9 a;
    public final String b;
    public final C3182w4 c;

    public Sh(F9 f9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(f9, "configClient");
        this.a = f9;
        this.b = Sh.class.getSimpleName();
        this.c = new C3182w4();
    }

    public static final boolean a(Set set, C3130u4 c3130u4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3130u4, "it");
        return set.contains(c3130u4.b.getType());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public final AbstractC3208x4 a(C3156v4 c3156v4, C3130u4 c3130u4) {
        C2895l2 c2895l2B;
        String type = c3130u4.b.getType();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3156v4, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(type, "configType");
        switch (type) {
            case "crashReporting":
                c2895l2B = c3156v4.b();
                break;
            case "ads":
                c2895l2B = c3156v4.a();
                break;
            case "root":
                c2895l2B = c3156v4.c();
                break;
            case "telemetry":
                c2895l2B = c3156v4.e();
                break;
            case "signals":
                c2895l2B = c3156v4.d();
                break;
            default:
                c2895l2B = null;
                break;
        }
        if (c2895l2B == null) {
            return new C2845j4(5, c3130u4.b.getLastUpdateTimeStamp(), c3130u4.b.getType());
        }
        Il ilA = this.c.a(c2895l2B, c3130u4);
        int i = ilA.a;
        if (i == 200) {
            Config config = ilA.b;
            config.setLastUpdateTimeStamp(System.currentTimeMillis());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "tag");
            c3130u4.b.getType();
            return new C3234y4(200, config);
        }
        if (i != 304) {
            return new C2845j4(ilA.a, c3130u4.b.getLastUpdateTimeStamp(), c3130u4.b.getType());
        }
        Config config2 = ilA.b;
        config2.setLastUpdateTimeStamp(System.currentTimeMillis());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "tag");
        c3130u4.b.getType();
        return new C3234y4(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, config2);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x033a  */
    /* JADX WARN: Code duplicated, block: B:115:0x036b A[LOOP:3: B:110:0x0334->B:115:0x036b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0379  */
    /* JADX WARN: Code duplicated, block: B:119:0x0381  */
    /* JADX WARN: Code duplicated, block: B:122:0x0396 A[LOOP:5: B:120:0x0390->B:122:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x03bd A[LOOP:6: B:124:0x03b7->B:126:0x03bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x03ff A[LOOP:4: B:129:0x03f9->B:131:0x03ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x042d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0444  */
    /* JADX WARN: Code duplicated, block: B:139:0x0450  */
    /* JADX WARN: Code duplicated, block: B:141:0x046d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x0471  */
    /* JADX WARN: Code duplicated, block: B:145:0x0475  */
    /* JADX WARN: Code duplicated, block: B:147:0x047d  */
    /* JADX WARN: Code duplicated, block: B:154:0x04da  */
    /* JADX WARN: Code duplicated, block: B:156:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    /* JADX WARN: Code duplicated, block: B:76:0x0259 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x025c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0269  */
    /* JADX WARN: Code duplicated, block: B:86:0x027b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0283  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x04af -> B:150:0x04b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:152:0x04c7
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object a(java.lang.String r26, java.lang.String r27, com.inmobi.media.core.config.models.RootConfig r28, java.util.List r29, com.dev47apps.obsdroidcam.InterfaceC1203sd r30, com.dev47apps.obsdroidcam.AbstractC1771ixm r31) {
        /*
            Method dump skipped, instruction units count: 1251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Sh.a(java.lang.String, java.lang.String, com.inmobi.media.core.config.models.RootConfig, java.util.List, com.dev47apps.obsdroidcam.sd, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[Catch: ClassCastException -> 0x0074, JSONException -> 0x0079, TryCatch #3 {ClassCastException -> 0x0074, JSONException -> 0x0079, blocks: (B:12:0x002a, B:21:0x004e, B:23:0x0052, B:24:0x0056, B:26:0x005c, B:28:0x006b, B:29:0x0072), top: B:39:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[Catch: ClassCastException -> 0x0074, JSONException -> 0x0079, LOOP:0: B:24:0x0056->B:26:0x005c, LOOP_END, TryCatch #3 {ClassCastException -> 0x0074, JSONException -> 0x0079, blocks: (B:12:0x002a, B:21:0x004e, B:23:0x0052, B:24:0x0056, B:26:0x005c, B:28:0x006b, B:29:0x0072), top: B:39:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[Catch: ClassCastException -> 0x0074, JSONException -> 0x0079, TryCatch #3 {ClassCastException -> 0x0074, JSONException -> 0x0079, blocks: (B:12:0x002a, B:21:0x004e, B:23:0x0052, B:24:0x0056, B:26:0x005c, B:28:0x006b, B:29:0x0072), top: B:39:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC2650bf interfaceC2650bf, List list, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Rh rh;
        ArrayList arrayList;
        C3156v4 c3156v4;
        Iterator it;
        if (abstractC1771ixm instanceof Rh) {
            rh = (Rh) abstractC1771ixm;
            int i = rh.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                rh.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                rh = new Rh(this, abstractC1771ixm);
            }
        } else {
            rh = new Rh(this, abstractC1771ixm);
        }
        Object obj = rh.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = rh.e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = rh.b;
            list = rh.a;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                c3156v4 = (C3156v4) obj;
                if (c3156v4 != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(a(c3156v4, (C3130u4) it.next()));
                    }
                    return arrayList;
                }
                throw new JSONException("Error parsing config response");
            } catch (ClassCastException unused) {
                a(list, 2);
                return arrayList;
            } catch (JSONException unused2) {
                a(list, 2);
                return arrayList;
            }
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        ArrayList arrayList2 = new ArrayList();
        try {
            rh.a = list;
            rh.b = arrayList2;
            rh.e = 1;
            Object objA = interfaceC2650bf.a();
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            obj = objA;
            arrayList = arrayList2;
            c3156v4 = (C3156v4) obj;
            if (c3156v4 != null) {
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(a(c3156v4, (C3130u4) it.next()));
                }
                return arrayList;
            }
            throw new JSONException("Error parsing config response");
        } catch (ClassCastException unused3) {
            arrayList = arrayList2;
            a(list, 2);
            return arrayList;
        } catch (JSONException unused4) {
            arrayList = arrayList2;
            a(list, 2);
            return arrayList;
        }
        return arrayList;
    }

    public static void a(int i, List list, List list2) {
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Integer.valueOf(i)), AbstractC1393wn.m21734zyhKqkFVOX("name", list), AbstractC1393wn.m21734zyhKqkFVOX("lts", list2), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.o()));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("InvalidConfig", mapM19178lCixm, EnumC3276zk.SDK);
    }

    public static void a(List list, int i) {
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C3130u4) it.next()).b.getType());
        }
        ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((C3130u4) it2.next()).b.getLastUpdateTimeStamp()));
        }
        a(i, arrayList, arrayList2);
    }
}
