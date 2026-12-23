package com.inmobi.sdk;

import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.V4;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.AbstractC2619aa;
import com.inmobi.media.AbstractC2625ag;
import com.inmobi.media.AbstractC2719e7;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2781gh;
import com.inmobi.media.AbstractC2884kh;
import com.inmobi.media.AbstractC2965nk;
import com.inmobi.media.C2678ch;
import com.inmobi.media.C2731ej;
import com.inmobi.media.C2755fh;
import com.inmobi.media.C3225xl;
import com.inmobi.media.F5;
import com.inmobi.media.F8;
import com.inmobi.media.I1;
import com.inmobi.media.J9;
import com.inmobi.media.K9;
import com.inmobi.media.L9;
import com.inmobi.media.Pa;
import com.inmobi.media.Q2;
import com.inmobi.media.Qa;
import com.inmobi.media.Sk;
import com.inmobi.media.Xb;
import com.inmobi.media.Yk;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005MNOPQJ9\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001f\u0010\u0013J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b(\u0010&J-\u0010,\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001aH\u0007¢\u0006\u0004\b/\u0010\u001dJ\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b9\u0010&J\u0019\u0010;\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b;\u0010&J\u0019\u0010>\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b>\u0010?J\u0011\u0010@\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b@\u0010\u0015J1\u0010@\u001a\u0004\u0018\u00010\u00042\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b@\u0010DJ\u0019\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bF\u0010\u000eJ\u000f\u0010G\u001a\u00020\u0010H\u0007¢\u0006\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\bK\u0010JR\u0014\u0010L\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006R"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk;", "", "Landroid/content/Context;", "context", "", "accountId", "Lorg/json/JSONObject;", "consentObject", "Lcom/inmobi/sdk/SdkInitializationListener;", "sdkInitializationListener", "Lcom/dev47apps/obsdroidcam/Ho;", "init", "(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;Lcom/inmobi/sdk/SdkInitializationListener;)V", "updateGDPRConsent", "(Lorg/json/JSONObject;)V", "setPartnerGDPRConsent", "", "muted", "setApplicationMuted", "(Z)V", "getVersion", "()Ljava/lang/String;", "Lcom/inmobi/sdk/InMobiSdk$LogLevel;", "logLevel", "setLogLevel", "(Lcom/inmobi/sdk/InMobiSdk$LogLevel;)V", "", "age", "setAge", "(I)V", "isAgeRestricted", "setIsAgeRestricted", "Lcom/inmobi/sdk/InMobiSdk$AgeGroup;", "group", "setAgeGroup", "(Lcom/inmobi/sdk/InMobiSdk$AgeGroup;)V", "areaCode", "setAreaCode", "(Ljava/lang/String;)V", "postalCode", "setPostalCode", "city", "state", "country", "setLocationWithCityStateCountry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "yearOfBirth", "setYearOfBirth", "Lcom/inmobi/sdk/InMobiSdk$Gender;", "gender", "setGender", "(Lcom/inmobi/sdk/InMobiSdk$Gender;)V", "Lcom/inmobi/sdk/InMobiSdk$Education;", "education", "setEducation", "(Lcom/inmobi/sdk/InMobiSdk$Education;)V", "language", "setLanguage", "interests", "setInterests", "Landroid/location/Location;", "location", "setLocation", "(Landroid/location/Location;)V", "getToken", "", "extras", "keywords", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "jsonObject", "setPublisherProvidedUnifiedId", "isSDKInitialized", "()Z", "IM_GDPR_CONSENT_AVAILABLE", "Ljava/lang/String;", "IM_GDPR_CONSENT_IAB", "IM_GDPR_CONSENT_GDPR_APPLIES", "LogLevel", "Education", "PublisherSignals", "Gender", "AgeGroup", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiSdk {
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    public static final String IM_GDPR_CONSENT_GDPR_APPLIES = "gdpr";
    public static final String IM_GDPR_CONSENT_IAB = "gdpr_consent";
    public static final InMobiSdk INSTANCE = new InMobiSdk();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk$AgeGroup;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "BELOW_18", "BETWEEN_18_AND_24", "BETWEEN_25_AND_29", "BETWEEN_30_AND_34", "BETWEEN_35_AND_44", "BETWEEN_45_AND_54", "BETWEEN_55_AND_65", "ABOVE_65", "toString", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AgeGroup {
        BELOW_18("below18"),
        BETWEEN_18_AND_24("between18and24"),
        BETWEEN_25_AND_29("between25and29"),
        BETWEEN_30_AND_34("between30and34"),
        BETWEEN_35_AND_44("between35and44"),
        BETWEEN_45_AND_54("between45and54"),
        BETWEEN_55_AND_65("between55and65"),
        ABOVE_65("above65");

        private static final /* synthetic */ RSAaYbLdHgwGPDjtf $ENTRIES = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(values());
        private final String value;

        AgeGroup(String str) {
            this.value = str;
        }

        public static RSAaYbLdHgwGPDjtf getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk$Education;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "HIGH_SCHOOL_OR_LESS", "COLLEGE_OR_GRADUATE", "POST_GRADUATE_OR_ABOVE", "toString", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Education {
        HIGH_SCHOOL_OR_LESS("highschoolorless"),
        COLLEGE_OR_GRADUATE("collegeorgraduate"),
        POST_GRADUATE_OR_ABOVE("postgraduateorabove");

        private static final /* synthetic */ RSAaYbLdHgwGPDjtf $ENTRIES = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(values());
        private final String value;

        Education(String str) {
            this.value = str;
        }

        public static RSAaYbLdHgwGPDjtf getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk$Gender;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FEMALE", "MALE", "toString", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Gender {
        FEMALE("f"),
        MALE("m");

        private static final /* synthetic */ RSAaYbLdHgwGPDjtf $ENTRIES = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(values());
        private final String value;

        Gender(String str) {
            this.value = str;
        }

        public static RSAaYbLdHgwGPDjtf getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk$LogLevel;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "ERROR", "DEBUG", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum LogLevel {
        NONE,
        ERROR,
        DEBUG;

        private static final /* synthetic */ RSAaYbLdHgwGPDjtf $ENTRIES = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(values());

        public static RSAaYbLdHgwGPDjtf getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobi/sdk/InMobiSdk$PublisherSignals;", "", "", "", "signals", "Lcom/dev47apps/obsdroidcam/Ho;", "putPublisherSignals", "(Ljava/util/Map;)V", "getPublisherSignals", "()Ljava/util/Map;", "resetPublisherSignals", "()V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PublisherSignals {
        public static final PublisherSignals INSTANCE = new PublisherSignals();

        public final void putPublisherSignals(Map<String, ? extends Object> signals) {
            if (!InMobiSdk.isSDKInitialized()) {
                String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
                N.m18281oBRSAaY(strAccess$getTAG$p, "access$getTAG$p(...)");
                Xb.a((byte) 1, strAccess$getTAG$p, "SDK not initialized. Cannot set publisher signals.");
            } else if (signals != null) {
                C2755fh.a.getClass();
                C2755fh.a(signals);
            }
        }

        public final void resetPublisherSignals() {
            if (!InMobiSdk.isSDKInitialized()) {
                String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
                N.m18281oBRSAaY(strAccess$getTAG$p, "access$getTAG$p(...)");
                Xb.a((byte) 1, strAccess$getTAG$p, "SDK not initialized. Cannot reset publisher signals.");
            } else {
                C2755fh.a.getClass();
                Context context = AbstractC2757fj.a;
                if (context == null || AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.e, null, null, new C2678ch(context, null), 3, null) == null) {
                    Ho ho = Ho.f16996zyhKqkFVOX;
                }
            }
        }

        public final Map<String, Object> getPublisherSignals() {
            Map mapM19188oBRSAaY;
            ArrayList arrayList;
            if (!InMobiSdk.isSDKInitialized()) {
                String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
                N.m18281oBRSAaY(strAccess$getTAG$p, "access$getTAG$p(...)");
                Xb.a((byte) 1, strAccess$getTAG$p, SnuEYR.znzKnpjrNe);
                return null;
            }
            C2755fh c2755fh = C2755fh.a;
            c2755fh.getClass();
            try {
                SignalsConfig.PublisherConfig publisherConfigC = C2755fh.c();
                Map map = AbstractC2781gh.a;
                N.m18278jtfZsNJMlC(publisherConfigC, "<this>");
                if (!publisherConfigC.getEnableMCO() && !publisherConfigC.getEnableAB()) {
                    return V4.m19188oBRSAaY();
                }
                try {
                    SignalsConfig.PublisherConfig publisherConfigC2 = C2755fh.c();
                    N.m18278jtfZsNJMlC(publisherConfigC2, "<this>");
                    mapM19188oBRSAaY = (publisherConfigC2.getEnableMCO() || publisherConfigC2.getEnableAB()) ? V4.m19182YbLdHgwGPDjtfZsN(AbstractC2781gh.a(c2755fh.b(), C2755fh.c()), c2755fh.d()) : V4.m19188oBRSAaY();
                } catch (Exception e) {
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(new Q2(e));
                    mapM19188oBRSAaY = V4.m19188oBRSAaY();
                }
                Map mapM19186OXoBRSAaYbL = V4.m19186OXoBRSAaYbL(mapM19188oBRSAaY);
                for (C0239Ib c0239Ib : AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(AbstractC1393wn.m21734zyhKqkFVOX(C2755fh.c().getObj(), "o_i_dep"), AbstractC1393wn.m21734zyhKqkFVOX(C2755fh.c().getDirect(), "d_i_dep"))) {
                    SignalsConfig.PublisherConfig.BaseInputData baseInputData = (SignalsConfig.PublisherConfig.BaseInputData) c0239Ib.m17687zyhKqkFVOX();
                    String str = (String) c0239Ib.m17684EcrQTnpuWeUzy();
                    if (baseInputData.getDepth().getEnabled()) {
                        C2755fh c2755fh2 = C2755fh.a;
                        c2755fh2.getClass();
                        JSONArray jSONArrayOptJSONArray = ((JSONObject) C2755fh.f.getValue(c2755fh2, C2755fh.b[1])).optJSONArray(str);
                        if (jSONArrayOptJSONArray != null) {
                            N.m18278jtfZsNJMlC(jSONArrayOptJSONArray, "<this>");
                            arrayList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                Object obj = jSONArrayOptJSONArray.get(i);
                                N.m18281oBRSAaY(obj, "get(...)");
                                arrayList.add(obj);
                            }
                        } else {
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(0);
                            jSONArray.put(0);
                            jSONArray.put(0);
                            jSONArray.put(0);
                            N.m18278jtfZsNJMlC(jSONArray, "<this>");
                            arrayList = new ArrayList();
                            int length2 = jSONArray.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                Object obj2 = jSONArray.get(i2);
                                N.m18281oBRSAaY(obj2, "get(...)");
                                arrayList.add(obj2);
                            }
                        }
                        mapM19186OXoBRSAaYbL.put(str, arrayList);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapM19186OXoBRSAaYbL.entrySet()) {
                    if (!Mk.m18203OXoBRSAa((String) entry.getKey(), "auto_", false, 2, null)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return linkedHashMap;
            } catch (Exception e2) {
                InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(e2));
                Xb.a((byte) 1, "PubSignals", "Publisher signals could not be retrieved.");
                return V4.m19188oBRSAaY();
            }
        }
    }

    public static void a(final Context context, final String str, final JSONObject jSONObject, final SdkInitializationListener sdkInitializationListener) {
        AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ⰎÓᯙLᐉd㼑H㲅ìᾞgᬰwᇵáΩGᒾP㹵DⲗjᡚÇ㣷t
            @Override // java.lang.Runnable
            public final void run() {
                InMobiSdk.a(context, sdkInitializationListener, str, jSONObject);
            }
        });
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return "InMobiSdk";
    }

    public static final /* synthetic */ Map access$prepareTelemetryPayload(InMobiSdk inMobiSdk, long j) {
        inMobiSdk.getClass();
        return a(j);
    }

    public static final /* synthetic */ void access$provideCallback(InMobiSdk inMobiSdk, SdkInitializationListener sdkInitializationListener, String str) {
        inMobiSdk.getClass();
        a(sdkInitializationListener, str);
    }

    public static final void b(SdkInitializationListener sdkInitializationListener, String str) {
        INSTANCE.getClass();
        sdkInitializationListener.onInitializationComplete(str == null ? null : new Error(str));
    }

    public static final String getToken() {
        return getToken(null, null);
    }

    public static final String getVersion() {
        return "11.3.0";
    }

    public static final void init(Context context, String accountId, JSONObject consentObject, SdkInitializationListener sdkInitializationListener) {
        InMobiSdk inMobiSdk = INSTANCE;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        inMobiSdk.getClass();
        a(applicationContext, accountId, consentObject, sdkInitializationListener);
    }

    public static final boolean isSDKInitialized() {
        return AbstractC2757fj.d();
    }

    public static final void setAge(int age) {
        Context context = AbstractC2757fj.a;
        if (age != Integer.MIN_VALUE) {
            AbstractC2884kh.a = age;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_age", age, false);
            }
        }
    }

    public static final void setAgeGroup(AgeGroup group) {
        N.m18278jtfZsNJMlC(group, "group");
        String string = group.toString();
        Locale locale = Locale.ENGLISH;
        N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        Context context = AbstractC2757fj.a;
        if (lowerCase != null) {
            AbstractC2884kh.c = lowerCase;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_age_group", lowerCase, false);
            }
        }
    }

    public static final void setApplicationMuted(boolean muted) {
        AbstractC2757fj.f = muted;
    }

    public static final void setAreaCode(String areaCode) {
        Context context = AbstractC2757fj.a;
        AbstractC2884kh.d = areaCode;
        if (context == null || areaCode == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Pa.a(context, "user_info_store").a("user_area_code", areaCode, false);
    }

    public static final void setGender(Gender gender) {
        N.m18278jtfZsNJMlC(gender, "gender");
        String string = gender.toString();
        Locale locale = Locale.ENGLISH;
        N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        Context context = AbstractC2757fj.a;
        if (lowerCase != null) {
            AbstractC2884kh.j = lowerCase;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_gender", lowerCase, false);
            }
        }
    }

    public static final void setInterests(String interests) {
        Context context = AbstractC2757fj.a;
        if (interests != null) {
            AbstractC2884kh.m = interests;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_interest", interests, false);
            }
        }
    }

    public static final void setIsAgeRestricted(boolean isAgeRestricted) {
        AbstractC2884kh.a(isAgeRestricted);
        Yk.a(isAgeRestricted);
        if (isAgeRestricted) {
            InMobiUnifiedIdService.reset();
            F8.a(null);
        }
    }

    public static final void setLanguage(String language) {
        Context context = AbstractC2757fj.a;
        if (language != null) {
            AbstractC2884kh.l = language;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_language", language, false);
            }
        }
    }

    public static final void setLocation(Location location) {
        Context context = AbstractC2757fj.a;
        if (location != null) {
            AbstractC2884kh.n = location;
            if (context != null) {
                String strA = AbstractC2884kh.a(location);
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_location", strA, false);
            }
        }
    }

    public static final void setLocationWithCityStateCountry(String city, String state, String country) {
        Context context = AbstractC2757fj.a;
        if (city != null) {
            AbstractC2884kh.f = city;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_city_code", city, false);
            }
        }
        Context context2 = AbstractC2757fj.a;
        if (state != null) {
            AbstractC2884kh.g = state;
            if (context2 != null) {
                ConcurrentHashMap concurrentHashMap2 = Qa.b;
                Pa.a(context2, "user_info_store").a("user_state_code", state, false);
            }
        }
        Context context3 = AbstractC2757fj.a;
        if (country != null) {
            AbstractC2884kh.h = country;
            if (context3 != null) {
                ConcurrentHashMap concurrentHashMap3 = Qa.b;
                Pa.a(context3, "user_info_store").a("user_country_code", country, false);
            }
        }
    }

    public static final void setLogLevel(LogLevel logLevel) {
        int i = logLevel == null ? -1 : a.a[logLevel.ordinal()];
        if (i == 1) {
            Xb.a = (byte) 0;
            return;
        }
        if (i == 2) {
            Xb.a = (byte) 1;
        } else if (i != 3) {
            Xb.a = (byte) 2;
        } else {
            Xb.a = (byte) 2;
        }
    }

    public static final void setPartnerGDPRConsent(JSONObject consentObject) {
        if (consentObject != null) {
            AbstractC2719e7.b = consentObject;
        }
    }

    public static final void setPublisherProvidedUnifiedId(JSONObject jsonObject) {
        N.m18281oBRSAaY("InMobiSdk", "TAG");
        Objects.toString(jsonObject);
        K9 k9 = new K9(jsonObject);
        Context context = AbstractC2757fj.a;
        N.m18278jtfZsNJMlC(k9, "runnable");
        AbstractC2757fj.g.submit(k9);
    }

    public static final void setYearOfBirth(int yearOfBirth) {
        Context context = AbstractC2757fj.a;
        if (yearOfBirth != Integer.MIN_VALUE) {
            AbstractC2884kh.i = yearOfBirth;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_yob", yearOfBirth, false);
            }
        }
    }

    public static final void updateGDPRConsent(JSONObject consentObject) {
        AbstractC2719e7.a(consentObject);
    }

    public static final void a(Context context, SdkInitializationListener sdkInitializationListener, String str, JSONObject jSONObject) {
        if (context == null) {
            INSTANCE.getClass();
            a(sdkInitializationListener, SdkInitializationListener.MISSING_CONTEXT);
            return;
        }
        if (str == null) {
            INSTANCE.getClass();
            a(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C3225xl.a()) {
            INSTANCE.getClass();
            a(sdkInitializationListener, "SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.");
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = N.m18279qkFVOXoBRSAaY(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = str.subSequence(i, length + 1).toString();
        try {
            AbstractC2719e7.a(jSONObject);
            if (string.length() == 0) {
                INSTANCE.getClass();
                a(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
                return;
            }
            if (!AbstractC2625ag.a(context, RUOsaeAVubb.SnLLXoXAsVTl) && !AbstractC2625ag.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                N.m18281oBRSAaY("InMobiSdk", "TAG");
                Xb.a((byte) 1, "InMobiSdk", "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
            }
            if (AbstractC2757fj.d()) {
                N.m18281oBRSAaY("InMobiSdk", "TAG");
                INSTANCE.getClass();
                a(sdkInitializationListener, null);
                return;
            }
            if (AbstractC2757fj.i == 1) {
                N.m18281oBRSAaY("InMobiSdk", "TAG");
                return;
            }
            N.m18278jtfZsNJMlC(context, "context");
            N.m18278jtfZsNJMlC(string, "accountId");
            AbstractC2757fj.i = 1;
            AbstractC2757fj.a = context.getApplicationContext();
            AbstractC2757fj.d.set(true);
            AbstractC2757fj.c = string;
            if (!AbstractC2757fj.c(context)) {
                N.m18281oBRSAaY("InMobiSdk", "TAG");
                AbstractC2757fj.c = null;
                AbstractC2757fj.a = null;
                AbstractC2757fj.i = 3;
                INSTANCE.getClass();
                a(sdkInitializationListener, SdkInitializationListener.MISSING_WEBVIEW_DEPENDENCY);
                return;
            }
            N.m18278jtfZsNJMlC(context, "context");
            I1.b(context);
            INSTANCE.getClass();
            a();
            J9 j9 = new J9(context, string, sdkInitializationListener, jElapsedRealtime, null);
            N.m18278jtfZsNJMlC(j9, "runnable");
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(AbstractC2757fj.h, null, null, new C2731ej(j9, null), 3, null);
        } catch (Exception e) {
            N.m18281oBRSAaY("InMobiSdk", "TAG");
            e.getMessage();
            AbstractC2757fj.c = null;
            AbstractC2757fj.a = null;
            AbstractC2757fj.i = 3;
            INSTANCE.getClass();
            a(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    public static final String getToken(Map<String, String> extras, String keywords) {
        return Sk.a(extras, keywords);
    }

    public static final void setEducation(Education education) {
        N.m18278jtfZsNJMlC(education, "education");
        String string = education.toString();
        Locale locale = Locale.ENGLISH;
        N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, SqRlGGiSd.MRUpYHCD);
        Context context = AbstractC2757fj.a;
        if (lowerCase != null) {
            AbstractC2884kh.k = lowerCase;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, "user_info_store").a("user_education", lowerCase, false);
            }
        }
    }

    public static final void setPostalCode(String postalCode) {
        Context context = AbstractC2757fj.a;
        if (postalCode != null) {
            AbstractC2884kh.e = postalCode;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context, hMPwF.WuLBr).a("user_post_code", postalCode, false);
            }
        }
    }

    public static final void b() {
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", tyUi.rEHcoeE, "android.permission.CHANGE_WIFI_STATE"};
        StringBuilder sb = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (AbstractC2625ag.a(AbstractC2757fj.a, str)) {
                sb.append("\n");
                sb.append(str);
            }
        }
        N.m18281oBRSAaY("InMobiSdk", "TAG");
        Xb.a((byte) 2, "InMobiSdk", sb.toString());
    }

    public static void a(final SdkInitializationListener sdkInitializationListener, final String str) {
        if (sdkInitializationListener != null) {
            AbstractC2965nk.a(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᓩßṟvㄑI㙽ó㱊ÊⷞÜ㡼Æ㱭ªⴃº㟰Eⳃcᾼr㼦îᡞQ㙍øᶯTᬛn㦥Ì㜘p
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiSdk.b(sdkInitializationListener, str);
                }
            });
        }
        if (str == null) {
            N.m18281oBRSAaY("InMobiSdk", "TAG");
            Xb.a((byte) 2, "InMobiSdk", "InMobi SDK initialized with account id: " + AbstractC2757fj.c);
            return;
        }
        N.m18281oBRSAaY("InMobiSdk", "TAG");
        Xb.a((byte) 1, "InMobiSdk", str);
    }

    public static LinkedHashMap a(long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        N.m18281oBRSAaY("InMobiSdk", "TAG");
        Objects.toString(linkedHashMap.get("latency"));
        linkedHashMap.put("networkType", F5.o());
        linkedHashMap.put("integrationType", "InMobi");
        return linkedHashMap;
    }

    public static void a() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㵒lቁþპùⶊò㨡ÿᑳCរµⵐñ㘏å㭌i㶼xόm㼻Ëẙëᅻ㺈Ჴል㤁Ỿᅫ
            @Override // java.lang.Runnable
            public final void run() {
                InMobiSdk.b();
            }
        };
        Context context = AbstractC2757fj.a;
        N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }
}
