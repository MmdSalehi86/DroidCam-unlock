package com.inmobi.unifiedId;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.U8;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2768g4;
import com.inmobi.media.AbstractC2884kh;
import com.inmobi.media.AbstractC2966nl;
import com.inmobi.media.AbstractC3223xj;
import com.inmobi.media.C2811hl;
import com.inmobi.media.C2823i7;
import com.inmobi.media.C2836il;
import com.inmobi.media.C3027q4;
import com.inmobi.media.C3172vk;
import com.inmobi.media.EnumC3276zk;
import com.inmobi.media.Hh;
import com.inmobi.media.L9;
import com.inmobi.media.N3;
import com.inmobi.media.Pa;
import com.inmobi.media.Q9;
import com.inmobi.media.Qa;
import com.inmobi.media.R9;
import com.inmobi.media.S9;
import com.inmobi.media.T9;
import com.inmobi.media.U9;
import com.inmobi.media.V9;
import com.inmobi.media.W9;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0081@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/inmobi/unifiedId/InMobiUnifiedIdService;", "", "Lcom/inmobi/unifiedId/InMobiUserDataModel;", "inMobiUserDataModel", "Lcom/dev47apps/obsdroidcam/Ho;", "push", "(Lcom/inmobi/unifiedId/InMobiUserDataModel;)V", "Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;", "inMobiUnifiedIdInterface", "fetchUnifiedIds", "(Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;)V", "fetchUnifiedIdsInternal$media_release", "(Lcom/inmobi/unifiedId/InMobiUnifiedIdInterface;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "fetchUnifiedIdsInternal", "reset", "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isPushCalled$annotations", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiUnifiedIdService {
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();
    public static final AtomicBoolean a = new AtomicBoolean();
    public static final U8 b = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);

    public static final Object a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, vIEcrQTn viecrqtn) {
        N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
        JSONObject jSONObjectB = Q9.b();
        if (!AbstractC2966nl.b(jSONObjectB) && jSONObjectB != null && AbstractC2966nl.c(jSONObjectB)) {
            Object objA = C2836il.a(inMobiUnifiedIdInterface, viecrqtn);
            return objA == P.m18390jtfZsNJMlC() ? objA : Ho.f16996zyhKqkFVOX;
        }
        if (inMobiUnifiedIdInterface != null) {
            if (!AbstractC2966nl.b(jSONObjectB)) {
                AbstractC2966nl.a(inMobiUnifiedIdInterface, jSONObjectB, null);
            } else {
                if (a.get()) {
                    Object objA2 = C2836il.a(inMobiUnifiedIdInterface, viecrqtn);
                    return objA2 == P.m18390jtfZsNJMlC() ? objA2 : Ho.f16996zyhKqkFVOX;
                }
                AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.PUSH_NEEDS_TO_BE_CALLED_FIRST));
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r7 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$resetInternal(vIEcrQTn viecrqtn) throws Throwable {
        W9 w9;
        if (viecrqtn instanceof W9) {
            w9 = (W9) viecrqtn;
            int i = w9.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                w9.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                w9 = new W9(viecrqtn);
            }
        } else {
            w9 = new W9(viecrqtn);
        }
        Object obj = w9.a;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = w9.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
            a.set(false);
            w9.b = 1;
            if (C2823i7.a(null, w9) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        Q9.b(null);
        Q9.a(null);
        Q9.d = false;
        Q9.c = false;
        return Ho.f16996zyhKqkFVOX;
        C2836il c2836il = C2836il.a;
        w9.b = 2;
        Object objA = N3.a(C2836il.b, new C2811hl(null), w9);
        if (objA != P.m18390jtfZsNJMlC()) {
            objA = Ho.f16996zyhKqkFVOX;
        }
    }

    public static final void fetchUnifiedIds(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
        if (AbstractC2757fj.d()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new R9(inMobiUnifiedIdInterface, null), 3, null);
        } else {
            N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012c, code lost:
    
        if (a(r12, r0) == r1) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fetchUnifiedIdsInternal$media_release(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, vIEcrQTn viecrqtn) throws Throwable {
        S9 s9;
        boolean zBooleanValue;
        U8 u8;
        Throwable th;
        U8 u9;
        if (viecrqtn instanceof S9) {
            s9 = (S9) viecrqtn;
            int i = s9.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                s9.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                s9 = new S9(viecrqtn);
            }
        } else {
            s9 = new S9(viecrqtn);
        }
        Object obj = s9.c;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = s9.d;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                HashMap map = new HashMap();
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("FetchApiInvoked", map, EnumC3276zk.SDK);
                Hh hh = AbstractC3223xj.a;
                C3027q4 c3027q4 = AbstractC2768g4.a;
                N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
                boolean enabled = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getUnifiedIdServiceConfig().getEnabled();
                if (!enabled) {
                    reset();
                }
                if (!enabled) {
                    N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                    AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
                    return Ho.f16996zyhKqkFVOX;
                }
                if (AbstractC2966nl.c()) {
                    N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                    AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
                    return Ho.f16996zyhKqkFVOX;
                }
                Boolean bool = AbstractC2884kh.b;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    Context context = AbstractC2757fj.a;
                    if (context != null) {
                        ConcurrentHashMap concurrentHashMap = Qa.b;
                        Qa qaA = Pa.a(context, "user_info_store");
                        N.m18278jtfZsNJMlC("user_age_restricted", "key");
                        AbstractC2884kh.b = Boolean.valueOf(qaA.a.getBoolean("user_age_restricted", false));
                    }
                    Boolean bool2 = AbstractC2884kh.b;
                    zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                }
                if (zBooleanValue) {
                    N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                    AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_AGE_RESTRICTION));
                    return Ho.f16996zyhKqkFVOX;
                }
                u8 = b;
                s9.a = inMobiUnifiedIdInterface;
                s9.b = u8;
                s9.d = 1;
                if (u8.mo18936EcrQTnpuWeUzy(null, s9) != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u9 = (U8) s9.a;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    u9.mo18937zyhKqkFVOX(null);
                    return ho;
                } catch (Throwable th2) {
                    th = th2;
                    u9.mo18937zyhKqkFVOX(null);
                    throw th;
                }
            }
            U8 u10 = s9.b;
            InMobiUnifiedIdInterface inMobiUnifiedIdInterface2 = (InMobiUnifiedIdInterface) s9.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u10;
            inMobiUnifiedIdInterface = inMobiUnifiedIdInterface2;
            if (C2836il.b.b.get() != null) {
                s9.a = u8;
                s9.b = null;
                s9.d = 2;
                if (C2836il.a(inMobiUnifiedIdInterface, s9) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                u9 = u8;
                Ho ho2 = Ho.f16996zyhKqkFVOX;
                u9.mo18937zyhKqkFVOX(null);
                return ho2;
            }
            s9.a = u8;
            s9.b = null;
            s9.d = 3;
        } catch (Throwable th3) {
            U8 u11 = u8;
            th = th3;
            u9 = u11;
            u9.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }

    public static /* synthetic */ void isPushCalled$annotations() {
    }

    public static final void push(InMobiUserDataModel inMobiUserDataModel) {
        N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        if (AbstractC2757fj.d()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new T9(inMobiUserDataModel, null), 3, null);
        } else {
            N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public static final void reset() {
        N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
        if (AbstractC2757fj.d()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new V9(null), 3, null);
        } else {
            N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public final AtomicBoolean isPushCalled() {
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f3, code lost:
    
        if (r9.a((com.dev47apps.obsdroidcam.AbstractC1771ixm) r0) == r1) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InMobiUserDataModel inMobiUserDataModel, vIEcrQTn viecrqtn) throws Throwable {
        U9 u9;
        boolean zBooleanValue;
        InMobiUserDataModel inMobiUserDataModel2;
        if (viecrqtn instanceof U9) {
            u9 = (U9) viecrqtn;
            int i = u9.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                u9.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                u9 = new U9(viecrqtn);
            }
        } else {
            u9 = new U9(viecrqtn);
        }
        Object obj = u9.a;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = u9.b;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
            Objects.toString(inMobiUserDataModel);
            Hh hh = AbstractC3223xj.a;
            C3027q4 c3027q4 = AbstractC2768g4.a;
            N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
            boolean enabled = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getUnifiedIdServiceConfig().getEnabled();
            if (!enabled) {
                reset();
            }
            if (!enabled) {
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                return Ho.f16996zyhKqkFVOX;
            }
            if (AbstractC2966nl.c()) {
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                return Ho.f16996zyhKqkFVOX;
            }
            Boolean bool = AbstractC2884kh.b;
            boolean zM18265EcrQTnpuWeUzy = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    Qa qaA = Pa.a(context, "user_info_store");
                    N.m18278jtfZsNJMlC("user_age_restricted", "key");
                    AbstractC2884kh.b = Boolean.valueOf(qaA.a.getBoolean("user_age_restricted", false));
                }
                Boolean bool2 = AbstractC2884kh.b;
                zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
            }
            if (zBooleanValue) {
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                return Ho.f16996zyhKqkFVOX;
            }
            C2823i7 c2823i7 = C2823i7.a;
            if (inMobiUserDataModel == null && C2823i7.b == null) {
                zM18265EcrQTnpuWeUzy = true;
            } else if (inMobiUserDataModel != null && (inMobiUserDataModel2 = C2823i7.b) != null) {
                zM18265EcrQTnpuWeUzy = N.m18265EcrQTnpuWeUzy(inMobiUserDataModel, inMobiUserDataModel2);
            }
            if (zM18265EcrQTnpuWeUzy && a.get()) {
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                N.m18281oBRSAaY("InMobiUnifiedIdService", "TAG");
                return Ho.f16996zyhKqkFVOX;
            }
            u9.b = 1;
            if (C2823i7.a(inMobiUserDataModel, u9) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return Ho.f16996zyhKqkFVOX;
        a.set(true);
        C2836il c2836il = C2836il.a;
        u9.b = 2;
    }
}
