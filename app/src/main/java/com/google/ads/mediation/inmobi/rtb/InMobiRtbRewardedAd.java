package com.google.ads.mediation.inmobi.rtb;

import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiInterstitialWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiRewardedAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiRtbRewardedAd extends InMobiRewardedAd {
    public InMobiRtbRewardedAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiRewardedAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26259RSAaYb(InMobiInterstitialWrapper inMobiInterstitialWrapper, MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy(), mediationRewardedAdConfiguration.m27435ixm(), "c_google");
        inMobiInterstitialWrapper.m26201RSAaYb(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiInterstitialWrapper.m26206oBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiInterstitialWrapper.m26202ixm(mediationRewardedAdConfiguration.m27436zyhKqkFVOX().getBytes());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m26269fZsNJMl(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        m26261ixm(mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy(), mediationRewardedAdConfiguration);
    }
}
