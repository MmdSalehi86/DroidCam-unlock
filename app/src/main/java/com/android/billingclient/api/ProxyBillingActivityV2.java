package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.p000activity.ComponentActivity;
import androidx.p000activity.result.ActivityResult;
import androidx.p000activity.result.ActivityResultCallback;
import androidx.p000activity.result.ActivityResultLauncher;
import androidx.p000activity.result.IntentSenderRequest;
import androidx.p000activity.result.contract.ActivityResultContracts;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzic;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public ResultReceiver f16206LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public ActivityResultLauncher f16207x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ActivityResultLauncher f16208YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ResultReceiver f16209YbLdHgwG;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public ActivityResultLauncher f16210ixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ActivityResultLauncher f16211Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public ResultReceiver f16212Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ResultReceiver f16213tfZsNJMlCixm;

    @Override // androidx.p000activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f16208YbLdHgwGPDjtfZsN = m24OXoBRSAa(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.dev47apps.obsdroidcam.aG
            @Override // androidx.p000activity.result.ActivityResultCallback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo125zyhKqkFVOX(Object obj) {
                this.f18423zyhKqkFVOX.m16157OXoBRS((ActivityResult) obj);
            }
        });
        this.f16211Cixm = m24OXoBRSAa(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.dev47apps.obsdroidcam.bG
            @Override // androidx.p000activity.result.ActivityResultCallback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo125zyhKqkFVOX(Object obj) {
                this.f18469zyhKqkFVOX.m16156xb13f1487((ActivityResult) obj);
            }
        });
        this.f16207x6428a58a = m24OXoBRSAa(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.dev47apps.obsdroidcam.cG
            @Override // androidx.p000activity.result.ActivityResultCallback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo125zyhKqkFVOX(Object obj) {
                this.f18528zyhKqkFVOX.m16159VOXoBRSAaYb((ActivityResult) obj);
            }
        });
        this.f16210ixm = m24OXoBRSAa(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.dev47apps.obsdroidcam.dG
            @Override // androidx.p000activity.result.ActivityResultCallback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo125zyhKqkFVOX(Object obj) {
                this.f18815zyhKqkFVOX.m16158sNJMlCixm((ActivityResult) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f16212Cixm = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f16206LdHgwGPDjtfZ = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f16213tfZsNJMlCixm = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f16209YbLdHgwG = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
                return;
            }
            return;
        }
        zzc.m43989DjtfZs("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f16212Cixm = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f16208YbLdHgwGPDjtfZsN.m128zyhKqkFVOX(new IntentSenderRequest.Builder(pendingIntent).m148zyhKqkFVOX());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f16206LdHgwGPDjtfZ = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f16211Cixm.m128zyhKqkFVOX(new IntentSenderRequest.Builder(pendingIntent2).m148zyhKqkFVOX());
        } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f16213tfZsNJMlCixm = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f16207x6428a58a.m128zyhKqkFVOX(new IntentSenderRequest.Builder(pendingIntent3).m148zyhKqkFVOX());
        } else if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f16209YbLdHgwG = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            this.f16210ixm.m128zyhKqkFVOX(new IntentSenderRequest.Builder(pendingIntent4).m148zyhKqkFVOX());
        }
    }

    @Override // androidx.p000activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f16212Cixm;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f16206LdHgwGPDjtfZ;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f16213tfZsNJMlCixm;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f16209YbLdHgwG;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m16156xb13f1487(ActivityResult activityResult) {
        Intent intentM122zyhKqkFVOX = activityResult.m122zyhKqkFVOX();
        int iM16222ixm = zzc.m43997puWeUzyhK(intentM122zyhKqkFVOX, "ProxyBillingActivityV2").m16222ixm();
        ResultReceiver resultReceiver = this.f16206LdHgwGPDjtfZ;
        if (resultReceiver != null) {
            resultReceiver.send(iM16222ixm, intentM122zyhKqkFVOX == null ? null : intentM122zyhKqkFVOX.getExtras());
        }
        if (activityResult.m121EcrQTnpuWeUzy() != -1 || iM16222ixm != 0) {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(activityResult.m121EcrQTnpuWeUzy()), Integer.valueOf(iM16222ixm)));
        }
        finish();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m16157OXoBRS(ActivityResult activityResult) {
        Intent intentM122zyhKqkFVOX = activityResult.m122zyhKqkFVOX();
        int iM16222ixm = zzc.m43997puWeUzyhK(intentM122zyhKqkFVOX, "ProxyBillingActivityV2").m16222ixm();
        ResultReceiver resultReceiver = this.f16212Cixm;
        if (resultReceiver != null) {
            resultReceiver.send(iM16222ixm, intentM122zyhKqkFVOX == null ? null : intentM122zyhKqkFVOX.getExtras());
        }
        if (activityResult.m121EcrQTnpuWeUzy() != -1 || iM16222ixm != 0) {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + activityResult.m121EcrQTnpuWeUzy() + " and billing's responseCode: " + iM16222ixm);
        }
        finish();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m16158sNJMlCixm(ActivityResult activityResult) {
        Intent intentM122zyhKqkFVOX = activityResult.m122zyhKqkFVOX();
        Bundle extras = intentM122zyhKqkFVOX == null ? null : intentM122zyhKqkFVOX.getExtras();
        if (activityResult.m121EcrQTnpuWeUzy() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", String.format("Launch external link flow finished with resultCode: %s", Integer.valueOf(activityResult.m121EcrQTnpuWeUzy())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", zzic.ERROR_IN_ACTIVITY_RESULT.mo44257zyhKqkFVOX());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("Launch external link flow finished with error resultCode: %s", Integer.valueOf(activityResult.m121EcrQTnpuWeUzy())));
        }
        int iM16222ixm = zzc.m43997puWeUzyhK(intentM122zyhKqkFVOX, "ProxyBillingActivityV2").m16222ixm();
        ResultReceiver resultReceiver = this.f16209YbLdHgwG;
        if (resultReceiver != null) {
            resultReceiver.send(iM16222ixm, extras);
        } else {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
        }
        if (iM16222ixm != 0) {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", String.format("Launch external link flow finished with billing responseCode: %s", Integer.valueOf(iM16222ixm)));
        }
        finish();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m16159VOXoBRSAaYb(ActivityResult activityResult) {
        Intent intentM122zyhKqkFVOX = activityResult.m122zyhKqkFVOX();
        Bundle extras = intentM122zyhKqkFVOX == null ? null : intentM122zyhKqkFVOX.getExtras();
        if (activityResult.m121EcrQTnpuWeUzy() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(activityResult.m121EcrQTnpuWeUzy())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", zzic.ERROR_IN_ACTIVITY_RESULT.mo44257zyhKqkFVOX());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(activityResult.m121EcrQTnpuWeUzy())));
        }
        int iM16222ixm = zzc.m43997puWeUzyhK(intentM122zyhKqkFVOX, "ProxyBillingActivityV2").m16222ixm();
        ResultReceiver resultReceiver = this.f16213tfZsNJMlCixm;
        if (resultReceiver != null) {
            resultReceiver.send(iM16222ixm, extras);
        } else {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (iM16222ixm != 0) {
            zzc.m43995qkFVOXoB("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(iM16222ixm)));
        }
        finish();
    }
}
