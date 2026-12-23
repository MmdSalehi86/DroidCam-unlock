package com.google.android.ump;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.consent_sdk.zzbq;
import com.google.android.gms.internal.consent_sdk.zzcz;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class UserMessagingPlatform {

    public interface OnConsentFormLoadFailureListener {
        void onConsentFormLoadFailure(FormError formError);
    }

    public interface OnConsentFormLoadSuccessListener {
        void onConsentFormLoadSuccess(ConsentForm consentForm);
    }

    public static ConsentInformation getConsentInformation(Context context) {
        return com.google.android.gms.internal.consent_sdk.zza.m41492zyhKqkFVOX(context).mo41493EcrQTnpuWeUzy();
    }

    public static void loadAndShowConsentFormIfRequired(final Activity activity, final ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        com.google.android.gms.internal.consent_sdk.zza zzaVarM41492zyhKqkFVOX = com.google.android.gms.internal.consent_sdk.zza.m41492zyhKqkFVOX(activity);
        if (zzaVarM41492zyhKqkFVOX.mo41493EcrQTnpuWeUzy().canRequestAds()) {
            onConsentFormDismissedListener.onConsentFormDismissed(null);
            return;
        }
        zzaVarM41492zyhKqkFVOX.mo41494RSAaYb().m41579ixm();
        zzbq zzbqVarMo41495ixm = zzaVarM41492zyhKqkFVOX.mo41495ixm();
        zzcz.m41597zyhKqkFVOX();
        OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener = new OnConsentFormLoadSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbo
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void onConsentFormLoadSuccess(ConsentForm consentForm) {
                consentForm.show(activity, onConsentFormDismissedListener);
            }
        };
        Objects.requireNonNull(onConsentFormDismissedListener);
        zzbqVarMo41495ixm.m41544EcrQTnpuWeUzy(onConsentFormLoadSuccessListener, new OnConsentFormLoadFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbp
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void onConsentFormLoadFailure(FormError formError) {
                onConsentFormDismissedListener.onConsentFormDismissed(formError);
            }
        }, true);
    }

    public static void loadConsentForm(Context context, OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, OnConsentFormLoadFailureListener onConsentFormLoadFailureListener) {
        com.google.android.gms.internal.consent_sdk.zza zzaVarM41492zyhKqkFVOX = com.google.android.gms.internal.consent_sdk.zza.m41492zyhKqkFVOX(context);
        ((Queue) zzaVarM41492zyhKqkFVOX.mo41494RSAaYb().f45615qkFVOXoBRSAaY.get()).add(Long.valueOf(System.currentTimeMillis()));
        zzaVarM41492zyhKqkFVOX.mo41495ixm().m41544EcrQTnpuWeUzy(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener, false);
    }

    public static void showPrivacyOptionsForm(Activity activity, ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        com.google.android.gms.internal.consent_sdk.zza.m41492zyhKqkFVOX(activity).mo41495ixm().m41548oBRSAaY(activity, onConsentFormDismissedListener);
    }
}
