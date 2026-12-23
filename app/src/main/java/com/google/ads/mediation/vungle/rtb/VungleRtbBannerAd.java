package com.google.ads.mediation.vungle.rtb;

import android.text.TextUtils;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.renderers.VungleBannerAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.VungleBannerView;

/* JADX INFO: loaded from: classes.dex */
public class VungleRtbBannerAd extends VungleBannerAd implements BannerAdListener {
    public VungleRtbBannerAd(MediationAdLoadCallback mediationAdLoadCallback, VungleFactory vungleFactory) {
        super(mediationAdLoadCallback, vungleFactory);
    }

    @Override // com.google.ads.mediation.vungle.renderers.VungleBannerAd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo26314jtfZsNJMlC(VungleBannerView vungleBannerView, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        String strM27436zyhKqkFVOX = mediationBannerAdConfiguration.m27436zyhKqkFVOX();
        String strM27437oBRSAaY = mediationBannerAdConfiguration.m27437oBRSAaY();
        if (!TextUtils.isEmpty(strM27437oBRSAaY)) {
            vungleBannerView.getAdConfig().setWatermark(strM27437oBRSAaY);
        }
        vungleBannerView.load(strM27436zyhKqkFVOX);
    }
}
