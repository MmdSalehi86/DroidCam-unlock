package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzib;
import com.google.android.gms.measurement.internal.zzjg;
import com.google.android.gms.measurement.internal.zzjo;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzlj;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile AppMeasurement f47630EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzc f47631zyhKqkFVOX;

    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            Preconditions.m28484qkFVOXoB(bundle);
            this.mAppId = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "app_id", String.class, null);
            this.mOrigin = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "origin", String.class, null);
            this.mName = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "name", String.class, null);
            this.mValue = zzjg.m45180EcrQTnpuWeUzy(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) zzjg.m45180EcrQTnpuWeUzy(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) zzjg.m45180EcrQTnpuWeUzy(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) zzjg.m45180EcrQTnpuWeUzy(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) zzjg.m45180EcrQTnpuWeUzy(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) zzjg.m45180EcrQTnpuWeUzy(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) zzjg.m45180EcrQTnpuWeUzy(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) zzjg.m45180EcrQTnpuWeUzy(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) zzjg.m45180EcrQTnpuWeUzy(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) zzjg.m45180EcrQTnpuWeUzy(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public interface EventInterceptor extends zzjo {
    }

    public interface OnEventListener extends zzjp {
    }

    public AppMeasurement(zzib zzibVar) {
        this.f47631zyhKqkFVOX = new zza(zzibVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f47630EcrQTnpuWeUzy == null) {
            synchronized (AppMeasurement.class) {
                if (f47630EcrQTnpuWeUzy == null) {
                    zzlj zzljVar = (zzlj) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (zzljVar != null) {
                        f47630EcrQTnpuWeUzy = new AppMeasurement(zzljVar);
                    } else {
                        f47630EcrQTnpuWeUzy = new AppMeasurement(zzib.m45120xb13f1487(context, new zzdd(0L, 0L, true, null, null), null));
                    }
                }
            }
        }
        return f47630EcrQTnpuWeUzy;
    }

    public void beginAdUnitExposure(String str) {
        this.f47631zyhKqkFVOX.mo20331tfZsNJ(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f47631zyhKqkFVOX.mo20327EcrQTnpuWeUzy(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.f47631zyhKqkFVOX.mo20339JMlC(str);
    }

    public long generateEventId() {
        return this.f47631zyhKqkFVOX.mo20330lCixm();
    }

    public String getAppInstanceId() {
        return this.f47631zyhKqkFVOX.mo20334puWeUzyhK();
    }

    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listMo20333ixm = this.f47631zyhKqkFVOX.mo20333ixm(str, str2);
        ArrayList arrayList = new ArrayList(listMo20333ixm == null ? 0 : listMo20333ixm.size());
        Iterator it = listMo20333ixm.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.f47631zyhKqkFVOX.mo20336YbLdHgwGPDjtfZsN();
    }

    public String getCurrentScreenName() {
        return this.f47631zyhKqkFVOX.mo20337jtfZsNJMlC();
    }

    public String getGmpAppId() {
        return this.f47631zyhKqkFVOX.mo20329fZsNJMl();
    }

    public int getMaxUserProperties(String str) {
        return this.f47631zyhKqkFVOX.mo20338xm(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.f47631zyhKqkFVOX.mo20328RSAaYb(str, str2, z);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f47631zyhKqkFVOX.mo20335zyhKqkFVOX(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        Preconditions.m28484qkFVOXoB(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            zzjg.m45181zyhKqkFVOX(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        zzc zzcVar = this.f47631zyhKqkFVOX;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        zzcVar.mo20332Cixm(bundle);
    }

    public AppMeasurement(zzlj zzljVar) {
        this.f47631zyhKqkFVOX = new zzb(zzljVar);
    }
}
