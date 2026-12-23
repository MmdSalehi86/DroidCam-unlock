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
import com.google.ads.mediation.inmobi.renderers.InMobiRewardedAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiWaterfallRewardedAd extends InMobiRewardedAd {
    public InMobiWaterfallRewardedAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiRewardedAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26259RSAaYb(InMobiInterstitialWrapper inMobiInterstitialWrapper, MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy(), mediationRewardedAdConfiguration.m27435ixm(), "c_admob");
        inMobiInterstitialWrapper.m26201RSAaYb(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiInterstitialWrapper.m26206oBRSAaY(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiInterstitialWrapper.m26200EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m26284qkFVOXoB(final MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        final Context contextM27433EcrQTnpuWeUzy = mediationRewardedAdConfiguration.m27433EcrQTnpuWeUzy();
        Bundle bundleM27434RSAaYb = mediationRewardedAdConfiguration.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString("accountid");
        AdError adErrorM26172fZsNJMl = InMobiAdapterUtils.m26172fZsNJMl(string, InMobiAdapterUtils.m26178qkFVOXoBRSAaY(bundleM27434RSAaYb));
        if (adErrorM26172fZsNJMl != null) {
            this.f23755EcrQTnpuWeUz.mo27438zyhKqkFVOX(adErrorM26172fZsNJMl);
        } else {
            this.f23753VOXoBRSAa.m26198EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new InMobiInitializer.Listener() { // from class: com.google.ads.mediation.inmobi.waterfall.InMobiWaterfallRewardedAd.1
                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeSuccess() {
                    InMobiWaterfallRewardedAd.this.m26261ixm(contextM27433EcrQTnpuWeUzy, mediationRewardedAdConfiguration);
                }

                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26199zyhKqkFVOX(AdError adError) {
                    Log.w(InMobiMediationAdapter.TAG, adError.toString());
                    if (InMobiWaterfallRewardedAd.this.f23755EcrQTnpuWeUz != null) {
                        InMobiWaterfallRewardedAd.this.f23755EcrQTnpuWeUz.mo27438zyhKqkFVOX(adError);
                    }
                }
            });
        }
    }
}
