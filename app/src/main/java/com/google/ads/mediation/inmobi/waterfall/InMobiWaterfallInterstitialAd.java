package com.google.ads.mediation.inmobi.waterfall;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiInterstitialWrapper;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.renderers.InMobiInterstitialAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiWaterfallInterstitialAd extends InMobiInterstitialAd {
    public InMobiWaterfallInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiInterstitialAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26247RSAaYb(InMobiInterstitialWrapper inMobiInterstitialWrapper, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy(), mediationInterstitialAdConfiguration.m27435ixm(), "c_admob");
        inMobiInterstitialWrapper.m26201RSAaYb(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiInterstitialWrapper.m26206oBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiInterstitialWrapper.m26200EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m26276qkFVOXoB(final MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        final Context contextM27433EcrQTnpuWeUzy = mediationInterstitialAdConfiguration.m27433EcrQTnpuWeUzy();
        Bundle bundleM27434RSAaYb = mediationInterstitialAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString("accountid");
        AdError adErrorM26172fZsNJMl = InMobiAdapterUtils.m26172fZsNJMl(string, InMobiAdapterUtils.m26178qkFVOXoBRSAaY(bundleM27434RSAaYb));
        if (adErrorM26172fZsNJMl != null) {
            this.f23742EcrQTnpuWeUz.mo27438zyhKqkFVOX(adErrorM26172fZsNJMl);
        } else {
            this.f23740VOXoBRSAa.m26198EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new InMobiInitializer.Listener() { // from class: com.google.ads.mediation.inmobi.waterfall.InMobiWaterfallInterstitialAd.1
                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeSuccess() {
                    InMobiWaterfallInterstitialAd.this.m26249ixm(contextM27433EcrQTnpuWeUzy, mediationInterstitialAdConfiguration);
                }

                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26199zyhKqkFVOX(AdError adError) {
                    Log.w(InMobiMediationAdapter.TAG, adError.toString());
                    if (InMobiWaterfallInterstitialAd.this.f23742EcrQTnpuWeUz != null) {
                        InMobiWaterfallInterstitialAd.this.f23742EcrQTnpuWeUz.mo27438zyhKqkFVOX(adError);
                    }
                }
            });
        }
    }
}
