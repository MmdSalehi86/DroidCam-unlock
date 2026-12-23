package com.inmobi.media;

import android.content.ContentValues;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.media.C3172vk;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3172vk implements Zf {
    public static final C3172vk a = new C3172vk();
    public static final com.dev47apps.obsdroidcam.U8 b = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    public static final String c;
    public static final List d;
    public static final InterfaceC1049p2 e;
    public static final AtomicBoolean f;
    public static C3106t6 g;
    public static volatile Ik h;
    public static final InterfaceC1907DjtfZs i;
    public static Ek j;

    static {
        String simpleName = C3172vk.class.getSimpleName();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, "getSimpleName(...)");
        c = simpleName;
        List listM24805RSAaYbLdHgwGP = AbstractC2104HgwGPDjtfZsNJMl.m24805RSAaYbLdHgwGP("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "BannerSetBannerSizeUsed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdRequestPayloadCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "BillingClientNotCompatible", "PingFailed", "PingStarted", "PingSuccess", "CompanionWebViewLoadCalled", "CompanionWebViewLoadFailed", "CompanionFireAdReady", "CompanionFireAdFailed", "CompanionWebViewPageStarted", "CompanionWebViewLoadFinished", "AttachedToWindow", "VideoLoadStarted", "VideoLoadSuccess", "VideoLoadFailure", "VideoStart", "VideoFirstQuartile", "VideoSecondQuartile", "VideoThirdQuartile", "VideoComplete", "VideoDestroyed", "HtmlUrlPrefetchStarted", "HtmlUrlPrefetchCompleted", "InAppBrowserLoaderShown", "InAppBrowserLoaderHidden");
        d = listM24805RSAaYbLdHgwGP;
        e = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.XC
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3172vk.c();
            }
        });
        f = new AtomicBoolean(false);
        C3146uk c3146uk = new C3146uk();
        i = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.YC
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3172vk.a((com.inmobi.media.N2) obj);
            }
        };
        TelemetryConfig telemetryConfigB = b();
        h = new Ik(new C3224xk(telemetryConfigB.getEnabled(), telemetryConfigB.getAssetReporting().isImageEnabled(), telemetryConfigB.getAssetReporting().isGifEnabled(), telemetryConfigB.getAssetReporting().isVideoEnabled(), telemetryConfigB.getDisableAllGeneralEvents(), telemetryConfigB.getPriorityEventsList(), telemetryConfigB.getSamplingFactor()), AbstractC2183aYbLdHgw.m25145EcrQTnpuW(listM24805RSAaYbLdHgwGP));
        AbstractC2768g4.a("telemetry", c3146uk);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final com.dev47apps.obsdroidcam.Ho a(N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "it");
        int i2 = n2.a;
        if (i2 != 1 && i2 != 2) {
            switch (i2) {
                case 150:
                    Ek ek = j;
                    if (ek != null) {
                        Map map = n2.c;
                        Object obj = map != null ? map.get("data") : null;
                        ek.a("CrashEventOccurred", obj instanceof C2640b5 ? (C2640b5) obj : null);
                    }
                    break;
                case 151:
                    Ek ek2 = j;
                    if (ek2 != null) {
                        Map map2 = n2.c;
                        Object obj2 = map2 != null ? map2.get("data") : null;
                        C3202wo c3202wo = obj2 instanceof C3202wo ? (C3202wo) obj2 : null;
                        if (c3202wo != null && Hl.a(c3202wo)) {
                            F5.a.getClass();
                            if (!F5.t()) {
                                ek2.a("MainThreadBlockedEvent", c3202wo);
                            }
                        }
                    }
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 152 */:
                    Ek ek3 = j;
                    if (ek3 != null) {
                        Map map3 = n2.c;
                        Object obj3 = map3 != null ? map3.get("data") : null;
                        ek3.a(obj3 instanceof D1 ? (D1) obj3 : null);
                    }
                    break;
            }
        } else {
            f.set(false);
            C3106t6 c3106t6 = g;
            if (c3106t6 != null) {
                c3106t6.f.set(false);
                c3106t6.g.set(true);
                InterfaceC0912m0 interfaceC0912m0 = c3106t6.j;
                if (interfaceC0912m0 != null) {
                    InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
                }
                c3106t6.j = null;
                c3106t6.i = null;
            }
            g = null;
            j = null;
            ((Kc) AbstractC2757fj.e.getValue()).a(i);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void b(String str, Map map, EnumC3276zk enumC3276zk) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "keyValueMap");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3276zk, "telemetryEventType");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3120tk(str, map, enumC3276zk, null), 3, null);
    }

    public static final Ck c() {
        return new Ck(AbstractC3083s9.b());
    }

    public static TelemetryConfig b() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        return (TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3094sk c3094sk;
        if (abstractC1771ixm instanceof C3094sk) {
            c3094sk = (C3094sk) abstractC1771ixm;
            int i2 = c3094sk.b;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3094sk.b = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3094sk = new C3094sk(abstractC1771ixm);
            }
        } else {
            c3094sk = new C3094sk(abstractC1771ixm);
        }
        Object obj = c3094sk.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3094sk.b;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            if (!f.getAndSet(true)) {
                C3172vk c3172vk = a;
                c3094sk.b = 1;
                if (c3172vk.a((AbstractC1771ixm) c3094sk) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{2, 1, 150, ModuleDescriptor.MODULE_VERSION, 151}, i);
        j = new Ek(b());
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static boolean a(String str, Map map, EnumC3276zk enumC3276zk) {
        boolean zA;
        Ik ik = h;
        if (ik == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mTelemetryValidator");
            ik = null;
        }
        ik.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3276zk, "telemetryEventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "keyValueMap");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        if (ik.a.a) {
            int iOrdinal = enumC3276zk.ordinal();
            if (iOrdinal == 0) {
                zA = ik.b.a(str, map);
            } else {
                if (iOrdinal != 1) {
                    throw new C0572ea();
                }
                zA = true;
            }
        } else {
            zA = false;
        }
        return !zA;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
    
        if (r9.a(r8, (com.dev47apps.obsdroidcam.AbstractC1771ixm) r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ee, code lost:
    
        if (r8 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Dk dk, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3068rk c3068rk;
        Dk dk2;
        int i2;
        int iIntValue;
        String str;
        Object objA;
        if (abstractC1771ixm instanceof C3068rk) {
            c3068rk = (C3068rk) abstractC1771ixm;
            int i3 = c3068rk.e;
            if ((i3 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3068rk.e = i3 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3068rk = new C3068rk(this, abstractC1771ixm);
            }
        } else {
            c3068rk = new C3068rk(this, abstractC1771ixm);
        }
        Object obj = c3068rk.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i4 = c3068rk.e;
        if (i4 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            int maxEventsToPersist = b().getMaxEventsToPersist();
            Ck ck = (Ck) e.getValue();
            c3068rk.a = dk;
            c3068rk.b = maxEventsToPersist;
            c3068rk.e = 1;
            Object objA2 = ck.a(c3068rk);
            if (objA2 != objM18390jtfZsNJMlC) {
                dk2 = dk;
                i2 = maxEventsToPersist;
                obj = objA2;
            }
            return objM18390jtfZsNJMlC;
        }
        if (i4 == 1) {
            i2 = c3068rk.b;
            dk2 = c3068rk.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else if (i4 == 2) {
            iIntValue = c3068rk.b;
            dk2 = c3068rk.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            int iA = Ak.a() + iIntValue;
            if (iA != -1) {
                Ak.b = iA;
                Qa qa = Ak.a;
                if (qa != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    qa.a("count", iA, false);
                }
            }
            Ck ck2 = (Ck) e.getValue();
            c3068rk.a = null;
            c3068rk.e = 3;
            C3057r9 c3057r9 = ck2.b;
            String str2 = ck2.a;
            dk2.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("eventType", dk2.a);
            str = dk2.b;
            if (str == null) {
                str = "";
            }
            contentValues.put("payload", str);
            contentValues.put("eventSource", dk2.e);
            contentValues.put("ts", String.valueOf(dk2.c));
            objA = c3057r9.a(str2, contentValues, 4, c3068rk);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        iIntValue = (((Number) obj).intValue() + 1) - i2;
        if (iIntValue > 0) {
            Ck ck3 = (Ck) e.getValue();
            c3068rk.a = dk2;
            c3068rk.b = iIntValue;
            c3068rk.e = 2;
        } else {
            Ck ck4 = (Ck) e.getValue();
            c3068rk.a = null;
            c3068rk.e = 3;
            C3057r9 c3057r10 = ck4.b;
            String str3 = ck4.a;
            dk2.getClass();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("eventType", dk2.a);
            str = dk2.b;
            if (str == null) {
                str = "";
            }
            contentValues2.put("payload", str);
            contentValues2.put("eventSource", dk2.e);
            contentValues2.put("ts", String.valueOf(dk2.c));
            objA = c3057r10.a(str3, contentValues2, 4, c3068rk);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return objM18390jtfZsNJMlC;
    }

    public final void a() {
        if (f.get()) {
            C2873k6 eventConfig = b().getEventConfig();
            eventConfig.k = b().getTelemetryUrl();
            C3106t6 c3106t6 = g;
            if (c3106t6 == null) {
                g = new C3106t6("telemetry", (Ck) e.getValue(), this, eventConfig, this);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eventConfig, "eventConfig");
                c3106t6.i = eventConfig;
            }
            C3106t6 c3106t7 = g;
            if (c3106t7 != null) {
                c3106t7.a(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3017pk c3017pk;
        if (abstractC1771ixm instanceof C3017pk) {
            c3017pk = (C3017pk) abstractC1771ixm;
            int i2 = c3017pk.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3017pk.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3017pk = new C3017pk(this, abstractC1771ixm);
            }
        } else {
            c3017pk = new C3017pk(this, abstractC1771ixm);
        }
        Object objA = c3017pk.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3017pk.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            Ck ck = (Ck) e.getValue();
            c3017pk.c = 1;
            objA = ck.a(c3017pk);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        if (((Number) objA).intValue() > 0) {
            a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.inmobi.media.Zf
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3043qk c3043qk;
        int iA;
        char c2;
        char c3;
        char c4;
        String string;
        if (viecrqtn instanceof C3043qk) {
            c3043qk = (C3043qk) viecrqtn;
            int i2 = c3043qk.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3043qk.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3043qk = new C3043qk(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            c3043qk = new C3043qk(this, (AbstractC1771ixm) viecrqtn);
        }
        Object objB = c3043qk.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3043qk.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            F5.a.getClass();
            if (F5.n() == 1) {
                iA = b().getWifiConfig().a();
            } else {
                iA = b().getMobileConfig().a();
            }
            Ck ck = (Ck) e.getValue();
            c3043qk.c = 1;
            objB = ck.b(iA, c3043qk);
            if (objB == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
        }
        List<Dk> listM25178jtfZsNJMl = AbstractC2183aYbLdHgw.m25178jtfZsNJMl((Collection) objB);
        if (a("DatabaseMaxLimitReachedV2", com.dev47apps.obsdroidcam.V4.m19188oBRSAaY(), EnumC3276zk.SDK) || Ak.a() <= 0) {
            c2 = 1;
            c3 = 4;
            c4 = 3;
        } else {
            Ak.a();
            int iA2 = Ak.a();
            Dk dk = new Dk("DatabaseMaxLimitReachedV2", null, "sdk");
            String string2 = UUID.randomUUID().toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            c3 = 4;
            c2 = 1;
            c4 = 3;
            HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("eventId", string2), AbstractC1393wn.m21734zyhKqkFVOX("eventType", "DatabaseMaxLimitReachedV2"), AbstractC1393wn.m21734zyhKqkFVOX("samplingRate", 100), AbstractC1393wn.m21734zyhKqkFVOX("isTemplateEvent", Boolean.FALSE), AbstractC1393wn.m21734zyhKqkFVOX("eventLostCount", Integer.valueOf(iA2)));
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(mapM19185qkFVOXoBRSAaY, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String string3 = new JSONObject(mapM19185qkFVOXoBRSAaY).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string3, "toString(...)");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string3, "payload");
            dk.b = string3;
            Ak.c = AbstractC2253ZsNJMlC.m25398RSAaYb(dk.d);
            listM25178jtfZsNJMl.add(dk);
        }
        if (listM25178jtfZsNJMl.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listM25178jtfZsNJMl.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC2253ZsNJMlC.m25398RSAaYb(((Dk) it.next()).d));
        }
        try {
            String str = AbstractC2757fj.c;
            if (str == null) {
                str = "";
            }
            C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("im-accid", str);
            C0239Ib c0239IbM21734zyhKqkFVOX2 = AbstractC1393wn.m21734zyhKqkFVOX("version", "4.0.0");
            C0239Ib c0239IbM21734zyhKqkFVOX3 = AbstractC1393wn.m21734zyhKqkFVOX("mk-version", AbstractC2783gj.a());
            C0239Ib c0239IbM21734zyhKqkFVOX4 = AbstractC1393wn.m21734zyhKqkFVOX("u-appbid", E1.a);
            C0239Ib c0239IbM21734zyhKqkFVOX5 = AbstractC1393wn.m21734zyhKqkFVOX(GTuSOo.fxLOizQivKvmZE, AbstractC2783gj.b);
            C0239Ib[] c0239IbArr = new C0239Ib[5];
            c0239IbArr[0] = c0239IbM21734zyhKqkFVOX;
            c0239IbArr[c2] = c0239IbM21734zyhKqkFVOX2;
            c0239IbArr[2] = c0239IbM21734zyhKqkFVOX3;
            c0239IbArr[c4] = c0239IbM21734zyhKqkFVOX4;
            c0239IbArr[c3] = c0239IbM21734zyhKqkFVOX5;
            Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(c0239IbArr);
            String str2 = AbstractC2783gj.a;
            if (str2 != null) {
                mapM19178lCixm.put("tp-v", str2);
            }
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(mapM19178lCixm, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObject = new JSONObject(mapM19178lCixm);
            JSONArray jSONArray = new JSONArray();
            for (Dk dk2 : listM25178jtfZsNJMl) {
                String str3 = dk2.b;
                if (str3 == null) {
                    str3 = "";
                }
                if (com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(str3).toString().length() > 0) {
                    String str4 = dk2.b;
                    if (str4 == null) {
                        str4 = "";
                    }
                    JSONObject jSONObject2 = new JSONObject(str4);
                    jSONObject2.put("dts", dk2.c);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("payload", jSONArray);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            return new C2925m6(string, arrayList);
        }
        return null;
    }
}
