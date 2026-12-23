package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f45517EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zztm f45520zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AtomicReference f45519ixm = new AtomicReference();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicReference f45518RSAaYb = new AtomicReference();

    public zzbq(zztm zztmVar, Executor executor) {
        this.f45520zyhKqkFVOX = zztmVar;
        this.f45517EcrQTnpuWeUzy = executor;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m41543zyhKqkFVOX(zzbq zzbqVar, zzbe zzbeVar) {
        final AtomicReference atomicReference = zzbqVar.f45518RSAaYb;
        Objects.requireNonNull(atomicReference);
        zzbeVar.m41540jtfZsNJMlC(new UserMessagingPlatform.OnConsentFormLoadSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbh
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void onConsentFormLoadSuccess(ConsentForm consentForm) {
                atomicReference.set(consentForm);
            }
        }, new UserMessagingPlatform.OnConsentFormLoadFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbi
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void onConsentFormLoadFailure(FormError formError) {
                Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(formError.getMessage())));
            }
        });
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41544EcrQTnpuWeUzy(UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener, boolean z) {
        zzcz.m41597zyhKqkFVOX();
        zzbs zzbsVar = (zzbs) this.f45519ixm.get();
        if (zzbsVar == null) {
            onConsentFormLoadFailureListener.onConsentFormLoadFailure(new zzg(3, "No available form can be built.").m41655zyhKqkFVOX());
            return;
        }
        zzbe zzbeVarMo41504zyhKqkFVOX = ((zzay) this.f45520zyhKqkFVOX.mo41497EcrQTnpuWeUzy()).mo41503zyhKqkFVOX(zzbsVar).mo41502EcrQTnpuWeUzy().mo41504zyhKqkFVOX();
        zzbeVarMo41504zyhKqkFVOX.f45495zyhKq = z;
        zzbeVarMo41504zyhKqkFVOX.m41540jtfZsNJMlC(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41545RSAaYb(zzbs zzbsVar) {
        this.f45519ixm.set(zzbsVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41546ixm() {
        zzbs zzbsVar = (zzbs) this.f45519ixm.get();
        if (zzbsVar == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        final zzbe zzbeVarMo41504zyhKqkFVOX = ((zzay) this.f45520zyhKqkFVOX.mo41497EcrQTnpuWeUzy()).mo41503zyhKqkFVOX(zzbsVar).mo41502EcrQTnpuWeUzy().mo41504zyhKqkFVOX();
        zzbeVarMo41504zyhKqkFVOX.f45490qkFVOXoB = true;
        zzcz.f45633zyhKqkFVOX.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                zzbq.m41543zyhKqkFVOX(this.f45507hKqkFVOX, zzbeVarMo41504zyhKqkFVOX);
            }
        });
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m41547jtfZsNJMlC() {
        return this.f45519ixm.get() != null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m41548oBRSAaY(Activity activity, final ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        zzcz.m41597zyhKqkFVOX();
        zzj zzjVarMo41493EcrQTnpuWeUzy = zza.m41492zyhKqkFVOX(activity).mo41493EcrQTnpuWeUzy();
        if (zzjVarMo41493EcrQTnpuWeUzy == null) {
            zzcz.f45633zyhKqkFVOX.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbj
                @Override // java.lang.Runnable
                public final void run() {
                    onConsentFormDismissedListener.onConsentFormDismissed(new zzg(1, "No consentInformation.").m41655zyhKqkFVOX());
                }
            });
            return;
        }
        if (!zzjVarMo41493EcrQTnpuWeUzy.isConsentFormAvailable() && zzjVarMo41493EcrQTnpuWeUzy.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
            zzcz.f45633zyhKqkFVOX.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbk
                @Override // java.lang.Runnable
                public final void run() {
                    onConsentFormDismissedListener.onConsentFormDismissed(new zzg(3, "No valid response received yet.").m41655zyhKqkFVOX());
                }
            });
            zzjVarMo41493EcrQTnpuWeUzy.m41730zyhKqkFVOX(activity);
        } else {
            if (zzjVarMo41493EcrQTnpuWeUzy.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
                zzcz.f45633zyhKqkFVOX.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbl
                    @Override // java.lang.Runnable
                    public final void run() {
                        onConsentFormDismissedListener.onConsentFormDismissed(new zzg(3, "Privacy options form is not required.").m41655zyhKqkFVOX());
                    }
                });
                return;
            }
            ConsentForm consentForm = (ConsentForm) this.f45518RSAaYb.get();
            if (consentForm == null) {
                zzcz.f45633zyhKqkFVOX.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbm
                    @Override // java.lang.Runnable
                    public final void run() {
                        onConsentFormDismissedListener.onConsentFormDismissed(new zzg(3, "Privacy options form is being loading. Please try again later.").m41655zyhKqkFVOX());
                    }
                });
            } else {
                consentForm.show(activity, onConsentFormDismissedListener);
                this.f45517EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzbn
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f45513hKqkFVOX.m41546ixm();
                    }
                });
            }
        }
    }
}
