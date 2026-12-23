package com.google.ads.mediation.vungle.rtb;

import android.text.TextUtils;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.renderers.VungleInterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InterstitialAdListener;

/* JADX INFO: loaded from: classes.dex */
public class VungleRtbInterstitialAd extends VungleInterstitialAd implements MediationInterstitialAd, InterstitialAdListener {
    public VungleRtbInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        super(mediationAdLoadCallback, vungleFactory);
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo26321jtfZsNJMlC(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        String strM27437oBRSAaY = mediationInterstitialAdConfiguration.m27437oBRSAaY();
        if (TextUtils.isEmpty(strM27437oBRSAaY)) {
            return;
        }
        adConfig.setWatermark(strM27437oBRSAaY);
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleInterstitialAd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public String mo26323oBRSAaY(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        return mediationInterstitialAdConfiguration.m27436zyhKqkFVOX();
    }
}
