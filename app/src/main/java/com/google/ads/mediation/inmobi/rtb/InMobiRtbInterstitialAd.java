package com.google.ads.mediation.inmobi.rtb;

import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiInterstitialWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiInterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiRtbInterstitialAd extends InMobiInterstitialAd {
    public InMobiRtbInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiInterstitialAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26247RSAaYb(InMobiInterstitialWrapper inMobiInterstitialWrapper, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy(), mediationInterstitialAdConfiguration.m27435ixm(), "c_google");
        inMobiInterstitialWrapper.m26201RSAaYb(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiInterstitialWrapper.m26206oBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiInterstitialWrapper.m26202ixm(mediationInterstitialAdConfiguration.m27436zyhKqkFVOX().getBytes());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m26267fZsNJMl(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        m26249ixm(mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy(), mediationInterstitialAdConfiguration);
    }
}
