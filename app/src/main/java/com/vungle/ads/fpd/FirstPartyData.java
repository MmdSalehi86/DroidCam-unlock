package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0293Oh;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC0285Nh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.X2;
import com.dev47apps.obsdroidcam.Z0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bo\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0002\u0010\u0014J(\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018HÇ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u0003R\u0011\u0010\"\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010%\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00108F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/vungle/ads/fpd/FirstPartyData;", "", "<init>", "()V", "", "seen1", "", "modelVersion", "Lcom/vungle/ads/fpd/SessionContext;", "_sessionContext", "Lcom/vungle/ads/fpd/Demographic;", "_demographic", "Lcom/vungle/ads/fpd/Location;", "_location", "Lcom/vungle/ads/fpd/Revenue;", "_revenue", "", "_customData", "Lcom/dev47apps/obsdroidcam/Oh;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/vungle/ads/fpd/SessionContext;Lcom/vungle/ads/fpd/Demographic;Lcom/vungle/ads/fpd/Location;Lcom/vungle/ads/fpd/Revenue;Ljava/util/Map;Lcom/dev47apps/obsdroidcam/Oh;)V", "self", "Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;", "output", "Lcom/dev47apps/obsdroidcam/Eh;", "serialDesc", "Lcom/dev47apps/obsdroidcam/Ho;", "write$Self", "(Lcom/vungle/ads/fpd/FirstPartyData;Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;Lcom/dev47apps/obsdroidcam/Eh;)V", "debug", "()Ljava/lang/String;", "clearAll", "getSessionContext", "()Lcom/vungle/ads/fpd/SessionContext;", "sessionContext", "getDemographic", "()Lcom/vungle/ads/fpd/Demographic;", "demographic", "getLocation", "()Lcom/vungle/ads/fpd/Location;", "location", "getRevenue", "()Lcom/vungle/ads/fpd/Revenue;", "revenue", "getCustomData", "()Ljava/util/Map;", "customData", "Companion", "$serializer", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@InterfaceC0285Nh
public final class FirstPartyData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final A0 g = Z0.m19447EcrQTnpuWeUzy(null, FirstPartyData$Companion$JSON$1.INSTANCE, 1, null);
    public final String a;
    public volatile SessionContext b;
    public volatile Demographic c;
    public volatile Location d;
    public volatile Revenue e;
    public Map f;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/vungle/ads/fpd/FirstPartyData$Companion;", "", "Lcom/dev47apps/obsdroidcam/S1;", "Lcom/vungle/ads/fpd/FirstPartyData;", "serializer", "()Lcom/dev47apps/obsdroidcam/S1;", "Lcom/dev47apps/obsdroidcam/A0;", "JSON", "Lcom/dev47apps/obsdroidcam/A0;", "", "MODEL_VERSION", "Ljava/lang/String;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public final S1 serializer() {
            return FirstPartyData$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public FirstPartyData() {
        this.a = "2.0";
    }

    public static final void write$Self(FirstPartyData self, InterfaceC1859YbLdHgwGPDj output, InterfaceC0213Eh serialDesc) {
        N.m18278jtfZsNJMlC(self, "self");
        N.m18278jtfZsNJMlC(output, "output");
        N.m18278jtfZsNJMlC(serialDesc, "serialDesc");
        if (output.mo21539zyhKq(serialDesc, 0) || !N.m18265EcrQTnpuWeUzy(self.a, "2.0")) {
            output.mo17510jtfZsNJMlC(serialDesc, 0, self.a);
        }
        if (output.mo21539zyhKq(serialDesc, 1) || self.b != null) {
            output.mo17502EcrQTnpuWeUz(serialDesc, 1, SessionContext$$serializer.INSTANCE, self.b);
        }
        if (output.mo21539zyhKq(serialDesc, 2) || self.c != null) {
            output.mo17502EcrQTnpuWeUz(serialDesc, 2, Demographic$$serializer.INSTANCE, self.c);
        }
        if (output.mo21539zyhKq(serialDesc, 3) || self.d != null) {
            output.mo17502EcrQTnpuWeUz(serialDesc, 3, Location$$serializer.INSTANCE, self.d);
        }
        if (output.mo21539zyhKq(serialDesc, 4) || self.e != null) {
            output.mo17502EcrQTnpuWeUz(serialDesc, 4, Revenue$$serializer.INSTANCE, self.e);
        }
        if (!output.mo21539zyhKq(serialDesc, 5) && self.f == null) {
            return;
        }
        Ak ak = Ak.f16505zyhKqkFVOX;
        output.mo17502EcrQTnpuWeUz(serialDesc, 5, new X2(ak, ak), self.f);
    }

    public final synchronized void clearAll() {
        try {
            this.b = null;
            this.c = null;
            this.e = null;
            this.d = null;
            Map map = this.f;
            if (map != null) {
                map.clear();
            }
            this.f = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String debug() {
        A0 a0 = g;
        S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(FirstPartyData.class));
        N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, this);
    }

    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> concurrentHashMap;
        concurrentHashMap = this.f;
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.f = concurrentHashMap;
        }
        return concurrentHashMap;
    }

    public final synchronized Demographic getDemographic() {
        Demographic demographic;
        demographic = this.c;
        if (demographic == null) {
            demographic = new Demographic();
            this.c = demographic;
        }
        return demographic;
    }

    public final synchronized Location getLocation() {
        Location location;
        location = this.d;
        if (location == null) {
            location = new Location();
            this.d = location;
        }
        return location;
    }

    public final synchronized Revenue getRevenue() {
        Revenue revenue;
        revenue = this.e;
        if (revenue == null) {
            revenue = new Revenue();
            this.e = revenue;
        }
        return revenue;
    }

    public final synchronized SessionContext getSessionContext() {
        SessionContext sessionContext;
        sessionContext = this.b;
        if (sessionContext == null) {
            sessionContext = new SessionContext();
            this.b = sessionContext;
        }
        return sessionContext;
    }

    public /* synthetic */ FirstPartyData(int i, String str, SessionContext sessionContext, Demographic demographic, Location location, Revenue revenue, Map map, AbstractC0293Oh abstractC0293Oh) {
        this.a = (i & 1) == 0 ? "2.0" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = sessionContext;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = demographic;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = location;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = revenue;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = map;
        }
    }
}
