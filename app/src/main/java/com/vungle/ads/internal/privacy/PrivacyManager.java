package com.vungle.ads.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.model.n2;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.v;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/internal/privacy/PrivacyManager;", "", "Lcom/vungle/ads/internal/privacy/PrivacyConsent;", "consent", "Lcom/dev47apps/obsdroidcam/Ho;", "updateCcpaConsent", "(Lcom/vungle/ads/internal/privacy/PrivacyConsent;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class PrivacyManager {
    public static final PrivacyManager INSTANCE = new PrivacyManager();
    public static final AtomicReference a = new AtomicReference();
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static String d;
    public static String e;
    public static String f;
    public static Long g;
    public static PrivacyConsent h;
    public static FilePreferences i;
    public static SharedPreferences j;

    public static String b() {
        String str = d;
        return str == null ? AppLovinMediationProvider.UNKNOWN : str;
    }

    public static COPPA c() {
        AtomicReference atomicReference = b;
        if (atomicReference.get() == null) {
            return COPPA.COPPA_NOTSET;
        }
        if (N.m18265EcrQTnpuWeUzy(atomicReference.get(), Boolean.TRUE)) {
            return COPPA.COPPA_ENABLED;
        }
        return N.m18265EcrQTnpuWeUzy(atomicReference.get(), Boolean.FALSE) ? COPPA.COPPA_DISABLED : COPPA.COPPA_NOTSET;
    }

    public static Boolean d() {
        Object objM17575EcrQTnpuWeUzy;
        Integer numValueOf;
        String string;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            SharedPreferences sharedPreferences = j;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(sharedPreferences != null ? Integer.valueOf(sharedPreferences.getInt("IABTCF_gdprApplies", -1)) : null);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
            try {
                SharedPreferences sharedPreferences2 = j;
                if (sharedPreferences2 == null || (string = sharedPreferences2.getString("IABTCF_gdprApplies", "-1")) == null) {
                    numValueOf = null;
                } else {
                    N.m18281oBRSAaY(string, "getString(IABTCF_GDPR_APPLIES, \"-1\")");
                    numValueOf = Integer.valueOf(Integer.parseInt(string));
                }
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(numValueOf);
            } catch (Throwable th2) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
            }
        }
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = null;
        }
        Integer num = (Integer) objM17575EcrQTnpuWeUzy;
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static boolean e() {
        int iA = v.a(a());
        if (iA != 0) {
            if (iA == 1) {
                return false;
            }
            if (iA != 2) {
                throw new C0572ea();
            }
        }
        Boolean bool = (Boolean) a.get();
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public final synchronized void a(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            boolean z = u.a;
            t.c("PrivacyManager", "PrivacyManager already initialized");
            return;
        }
        j = PreferenceManager.getDefaultSharedPreferences(context);
        FilePreferences filePreferences = (FilePreferences) ServiceLocator.d.a(context).getService(FilePreferences.class);
        i = filePreferences;
        AtomicReference atomicReference = a;
        Boolean bool = (Boolean) atomicReference.get();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            FilePreferences filePreferences2 = i;
            if (filePreferences2 != null) {
                filePreferences2.a(zBooleanValue, "disable_ad_id").b();
            }
        } else {
            Boolean boolA = filePreferences.a("disable_ad_id");
            if (boolA != null) {
                atomicReference.set(boolA);
            }
        }
        String str = d;
        if (str != null) {
            String str2 = e;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = f;
            if (str3 == null) {
                str3 = "";
            }
            Long l = g;
            long jLongValue = l != null ? l.longValue() : 0L;
            FilePreferences filePreferences3 = i;
            if (filePreferences3 != null) {
                filePreferences3.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str3).b("gdpr_timestamp", jLongValue).b();
            }
        } else {
            String string = filePreferences.getString("gdpr_status");
            PrivacyConsent privacyConsent = PrivacyConsent.OPT_IN;
            if (N.m18265EcrQTnpuWeUzy(string, privacyConsent.getValue())) {
                string = privacyConsent.getValue();
            } else {
                PrivacyConsent privacyConsent2 = PrivacyConsent.OPT_OUT;
                if (N.m18265EcrQTnpuWeUzy(string, privacyConsent2.getValue())) {
                    string = privacyConsent2.getValue();
                }
            }
            d = string;
            e = filePreferences.getString("gdpr_source");
            f = filePreferences.getString("gdpr_message_version");
            g = Long.valueOf(filePreferences.a("gdpr_timestamp", 0L));
        }
        PrivacyConsent privacyConsent3 = h;
        if (privacyConsent3 != null) {
            FilePreferences filePreferences4 = i;
            if (filePreferences4 != null) {
                filePreferences4.a("ccpa_status", privacyConsent3.getValue()).b();
            }
        } else {
            String string2 = filePreferences.getString("ccpa_status");
            PrivacyConsent privacyConsent4 = PrivacyConsent.OPT_OUT;
            if (!N.m18265EcrQTnpuWeUzy(privacyConsent4.getValue(), string2)) {
                privacyConsent4 = PrivacyConsent.OPT_IN;
            }
            h = privacyConsent4;
        }
        AtomicReference atomicReference2 = b;
        Boolean bool2 = (Boolean) atomicReference2.get();
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            FilePreferences filePreferences5 = i;
            if (filePreferences5 != null) {
                filePreferences5.a(zBooleanValue2, "is_coppa").b();
            }
        } else {
            Boolean boolA2 = filePreferences.a("is_coppa");
            if (boolA2 != null) {
                atomicReference2.set(boolA2);
            }
        }
        atomicBoolean.set(true);
    }

    public final void updateCcpaConsent(PrivacyConsent consent) {
        N.m18278jtfZsNJMlC(consent, "consent");
        h = consent;
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a("ccpa_status", consent.getValue()).b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public static boolean f() {
        int i2;
        SharedPreferences sharedPreferences;
        String strC;
        String str;
        String string;
        FilePreferences filePreferences;
        FilePreferences filePreferences2;
        if (N.m18265EcrQTnpuWeUzy(d(), Boolean.TRUE)) {
            ConfigManager.INSTANCE.getClass();
            n2 n2VarN = ConfigManager.n();
            if (n2VarN == null) {
                i2 = -1;
            } else {
                i2 = a.a[n2VarN.ordinal()];
            }
            if (i2 != -1) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 3) {
                        throw new C0572ea();
                    }
                    sharedPreferences = j;
                    strC = null;
                    str = FVRkcAUBdBL.BNNrkQBkpb;
                    if (sharedPreferences != null) {
                        string = sharedPreferences.getString("IABTCF_TCString", str);
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        str = string;
                    }
                    filePreferences = i;
                    if (filePreferences != null) {
                        strC = filePreferences.c();
                    }
                    if (!N.m18265EcrQTnpuWeUzy(strC, str)) {
                        if (str.length() != 0) {
                            filePreferences2.a("previous_tcf_token", str).b();
                        }
                    } else {
                        return false;
                    }
                }
            } else {
                sharedPreferences = j;
                strC = null;
                str = FVRkcAUBdBL.BNNrkQBkpb;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("IABTCF_TCString", str);
                } else {
                    string = null;
                }
                if (string != null) {
                    str = string;
                }
                filePreferences = i;
                if (filePreferences != null) {
                    strC = filePreferences.c();
                }
                if (!N.m18265EcrQTnpuWeUzy(strC, str)) {
                    if (str.length() != 0 && (filePreferences2 = i) != null) {
                        filePreferences2.a("previous_tcf_token", str).b();
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static void a(String str, String str2, String str3) {
        N.m18278jtfZsNJMlC(str, "consent");
        N.m18278jtfZsNJMlC(str2, "source");
        d = str;
        e = str2;
        f = str3;
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        g = Long.valueOf(jCurrentTimeMillis);
        String str4 = f;
        if (str4 == null) {
            str4 = "";
        }
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str4).b("gdpr_timestamp", jCurrentTimeMillis).b();
        }
    }

    public static void a(boolean z) {
        a.set(Boolean.valueOf(z));
        FilePreferences filePreferences = i;
        if (filePreferences != null) {
            filePreferences.a(z, "disable_ad_id").b();
        }
    }

    public static int a() {
        Boolean boolD = d();
        if (!N.m18265EcrQTnpuWeUzy(boolD, Boolean.TRUE)) {
            return boolD == null ? 3 : 1;
        }
        ConfigManager.INSTANCE.getClass();
        n2 n2VarN = ConfigManager.n();
        int i2 = n2VarN == null ? -1 : a.a[n2VarN.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new C0572ea();
                }
            }
        }
    }
}
