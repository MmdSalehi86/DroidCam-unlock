package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxu implements MediationInterstitialAdapter {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Uri f31047VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public MediationInterstitialListener f31048EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Activity f31049hKqkFVOX;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public final void onDestroy() {
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public final void onPause() {
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationAdapter
    public final void onResume() {
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.f31048EcrQTnpuWeUz = mediationInterstitialListener;
        if (mediationInterstitialListener == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("AdMobCustomTabs can only work with Activity context. Bailing out.");
            this.f31048EcrQTnpuWeUz.mo27461oBRSAaY(this, 0);
            return;
        }
        if (!zzbjr.m31429zyhKqkFVOX(context)) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Default browser does not support custom tabs. Bailing out.");
            this.f31048EcrQTnpuWeUz.mo27461oBRSAaY(this, 0);
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            this.f31048EcrQTnpuWeUz.mo27461oBRSAaY(this, 0);
        } else {
            this.f31049hKqkFVOX = (Activity) context;
            this.f31047VOXoBRSAa = Uri.parse(string);
            this.f31048EcrQTnpuWeUz.mo27460zyhKqkFVOX(this);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ MediationInterstitialListener m31964EcrQTnpuWeUzy() {
        return this.f31048EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Activity m31965zyhKqkFVOX() {
        return this.f31049hKqkFVOX;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        CustomTabsIntent customTabsIntentM1716zyhKqkFVOX = new CustomTabsIntent.Builder().m1716zyhKqkFVOX();
        customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX.setData(this.f31047VOXoBRSAa);
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzbxt(this, new AdOverlayInfoParcel(new com.google.android.gms.ads.internal.overlay.zzc(customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX, null), null, new zzbxs(this), null, new VersionInfoParcel(0, 0, false), null, null, NIUmUeJA.baKVOolFvbgSVdo)));
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32286qkFVOXoBRSAaY();
    }
}
