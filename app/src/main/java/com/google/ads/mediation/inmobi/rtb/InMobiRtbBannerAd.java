package com.google.ads.mediation.inmobi.rtb;

import android.content.Context;
import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiBannerWrapper;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.MediationUtilsWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiBannerAd;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiRtbBannerAd extends InMobiBannerAd {
    public InMobiRtbBannerAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiBannerAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26241RSAaYb(InMobiBannerWrapper inMobiBannerWrapper, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy(), mediationBannerAdConfiguration.m27435ixm(), "c_google");
        inMobiBannerWrapper.m26187jtfZsNJMlC(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiBannerWrapper.m26188qkFVOXoBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiBannerWrapper.m26184ixm(mediationBannerAdConfiguration.m27436zyhKqkFVOX().getBytes());
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m26266lCixm(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationUtilsWrapper mediationUtilsWrapper) {
        Context contextM27433EcrQTnpuWeUzy = mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy();
        AdSize adSizeM26170EcrQTnpuWeUzy = InMobiAdapterUtils.m26170EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, mediationBannerAdConfiguration.m27444jtfZsNJMlC(), mediationUtilsWrapper);
        if (adSizeM26170EcrQTnpuWeUzy == null) {
            adSizeM26170EcrQTnpuWeUzy = mediationBannerAdConfiguration.m27444jtfZsNJMlC();
        }
        m26242ixm(contextM27433EcrQTnpuWeUzy, adSizeM26170EcrQTnpuWeUzy, mediationBannerAdConfiguration);
    }
}
