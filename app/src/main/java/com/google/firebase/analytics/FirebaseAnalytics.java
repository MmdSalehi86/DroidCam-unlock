package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.C0660gG;
import com.dev47apps.obsdroidcam.aYbLdHgwGP;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzlj;
import com.google.android.gms.tasks.Tasks;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile FirebaseAnalytics f49736EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfb f49737zyhKqkFVOX;

    /* JADX INFO: renamed from: com.google.firebase.analytics.FirebaseAnalytics$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public enum EcrQTnpuWeUzy {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    /* JADX INFO: renamed from: com.google.firebase.analytics.FirebaseAnalytics$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public enum zyhKqkFVOX {
        GRANTED,
        DENIED
    }

    public FirebaseAnalytics(zzfb zzfbVar) {
        Preconditions.m28484qkFVOXoB(zzfbVar);
        this.f49737zyhKqkFVOX = zzfbVar;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f49736EcrQTnpuWeUzy == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f49736EcrQTnpuWeUzy == null) {
                        f49736EcrQTnpuWeUzy = new FirebaseAnalytics(zzfb.m42363RSAaYbLdHgwGP(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f49736EcrQTnpuWeUzy;
    }

    public static zzlj getScionFrontendApiImplementation(Context context, Bundle bundle) {
        zzfb zzfbVarM42363RSAaYbLdHgwGP = zzfb.m42363RSAaYbLdHgwGP(context, bundle);
        if (zzfbVarM42363RSAaYbLdHgwGP == null) {
            return null;
        }
        return new C0660gG(zzfbVarM42363RSAaYbLdHgwGP);
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(aYbLdHgwGP.m25821DjtfZs().m25835YbLdHgwGPDjtfZsN(), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f49737zyhKqkFVOX.m42373sNJMlCixm(zzdf.m42359x30d4d93a(activity), str, str2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m46609zyhKqkFVOX(String str, Bundle bundle) {
        this.f49737zyhKqkFVOX.m42388OXoBRSAaYbL(str, bundle);
    }
}
