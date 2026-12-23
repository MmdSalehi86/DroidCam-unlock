package com.google.ads.mediation.inmobi.waterfall;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiBannerWrapper;
import com.google.ads.mediation.inmobi.InMobiConstants;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.MediationUtilsWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiBannerAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiWaterfallBannerAd extends InMobiBannerAd {
    public InMobiWaterfallBannerAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiBannerAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26241RSAaYb(InMobiBannerWrapper inMobiBannerWrapper, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy(), mediationBannerAdConfiguration.m27435ixm(), "c_admob");
        inMobiBannerWrapper.m26187jtfZsNJMlC(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiBannerWrapper.m26188qkFVOXoBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiBannerWrapper.m26180EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m26272YbLdHgwGPDjtfZsN(final MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationUtilsWrapper mediationUtilsWrapper) {
        final Context contextM27433EcrQTnpuWeUzy = mediationBannerAdConfiguration.m27433EcrQTnpuWeUzy();
        final AdSize adSizeM26170EcrQTnpuWeUzy = InMobiAdapterUtils.m26170EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, mediationBannerAdConfiguration.m27444jtfZsNJMlC(), mediationUtilsWrapper);
        if (adSizeM26170EcrQTnpuWeUzy == null) {
            AdError adErrorM26193zyhKqkFVOX = InMobiConstants.m26193zyhKqkFVOX(102, String.format("The requested banner size: %s is not supported by InMobi SDK.", mediationBannerAdConfiguration.m27444jtfZsNJMlC()));
            Log.e(InMobiMediationAdapter.TAG, adErrorM26193zyhKqkFVOX.toString());
            this.f23739hKqkFVOX.mo27438zyhKqkFVOX(adErrorM26193zyhKqkFVOX);
            return;
        }
        Bundle bundleM27434RSAaYb = mediationBannerAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString("accountid");
        AdError adErrorM26172fZsNJMl = InMobiAdapterUtils.m26172fZsNJMl(string, InMobiAdapterUtils.m26178qkFVOXoBRSAaY(bundleM27434RSAaYb));
        if (adErrorM26172fZsNJMl != null) {
            this.f23739hKqkFVOX.mo27438zyhKqkFVOX(adErrorM26172fZsNJMl);
        } else {
            this.f23737EcrQTnpuWeUz.m26198EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new InMobiInitializer.Listener() { // from class: com.google.ads.mediation.inmobi.waterfall.InMobiWaterfallBannerAd.1
                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeSuccess() {
                    InMobiWaterfallBannerAd.this.m26242ixm(contextM27433EcrQTnpuWeUzy, adSizeM26170EcrQTnpuWeUzy, mediationBannerAdConfiguration);
                }

                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26199zyhKqkFVOX(AdError adError) {
                    Log.w(InMobiMediationAdapter.TAG, adError.toString());
                    InMobiWaterfallBannerAd.this.f23739hKqkFVOX.mo27438zyhKqkFVOX(adError);
                }
            });
        }
    }
}
