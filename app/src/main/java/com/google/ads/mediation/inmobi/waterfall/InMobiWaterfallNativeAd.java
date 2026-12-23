package com.google.ads.mediation.inmobi.waterfall;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.ads.mediation.inmobi.InMobiNativeWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiNativeAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiWaterfallNativeAd extends InMobiNativeAd {
    public InMobiWaterfallNativeAd(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiNativeAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26254RSAaYb(InMobiNativeWrapper inMobiNativeWrapper) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(this.f23751hKqkFVOX.m27433EcrQTnpuWeUzy(), this.f23751hKqkFVOX.m27435ixm(), "c_admob");
        inMobiNativeWrapper.m26216DjtfZs(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiNativeWrapper.m26221qkFVOXoB(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiNativeWrapper.m26219lCixm();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m26280YbLdHgwGPDjtfZsN() {
        final Context contextM27433EcrQTnpuWeUzy = this.f23751hKqkFVOX.m27433EcrQTnpuWeUzy();
        Bundle bundleM27434RSAaYb = this.f23751hKqkFVOX.m27434RSAaYb();
        String string = bundleM27434RSAaYb.getString("accountid");
        final long jM26178qkFVOXoBRSAaY = InMobiAdapterUtils.m26178qkFVOXoBRSAaY(bundleM27434RSAaYb);
        AdError adErrorM26172fZsNJMl = InMobiAdapterUtils.m26172fZsNJMl(string, jM26178qkFVOXoBRSAaY);
        if (adErrorM26172fZsNJMl != null) {
            this.f23748EcrQTnpuWeUz.mo27438zyhKqkFVOX(adErrorM26172fZsNJMl);
        } else {
            this.f23749LdHgwGPDjtfZsNJM.m26198EcrQTnpuWeUzy(contextM27433EcrQTnpuWeUzy, string, new InMobiInitializer.Listener() { // from class: com.google.ads.mediation.inmobi.waterfall.InMobiWaterfallNativeAd.1
                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeSuccess() {
                    InMobiWaterfallNativeAd.this.m26255ixm(contextM27433EcrQTnpuWeUzy, jM26178qkFVOXoBRSAaY);
                }

                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public void mo26199zyhKqkFVOX(AdError adError) {
                    Log.w(InMobiMediationAdapter.TAG, adError.toString());
                    if (InMobiWaterfallNativeAd.this.f23748EcrQTnpuWeUz != null) {
                        InMobiWaterfallNativeAd.this.f23748EcrQTnpuWeUz.mo27438zyhKqkFVOX(adError);
                    }
                }
            });
        }
    }
}
