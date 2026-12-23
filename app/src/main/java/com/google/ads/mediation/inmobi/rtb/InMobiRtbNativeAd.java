package com.google.ads.mediation.inmobi.rtb;

import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiExtras;
import com.google.ads.mediation.inmobi.InMobiExtrasBuilder;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiNativeWrapper;
import com.google.ads.mediation.inmobi.renderers.InMobiNativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class InMobiRtbNativeAd extends InMobiNativeAd {
    public InMobiRtbNativeAd(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        super(mediationNativeAdConfiguration, mediationAdLoadCallback, inMobiInitializer, inMobiAdFactory);
    }

    @Override // com.google.ads.mediation.inmobi.renderers.InMobiNativeAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo26254RSAaYb(InMobiNativeWrapper inMobiNativeWrapper) {
        InMobiExtras inMobiExtrasM26196zyhKqkFVOX = InMobiExtrasBuilder.m26196zyhKqkFVOX(this.f23751hKqkFVOX.m27433EcrQTnpuWeUzy(), this.f23751hKqkFVOX.m27435ixm(), "c_google");
        inMobiNativeWrapper.m26216DjtfZs(inMobiExtrasM26196zyhKqkFVOX.m26194EcrQTnpuWeUzy());
        inMobiNativeWrapper.m26221qkFVOXoB(inMobiExtrasM26196zyhKqkFVOX.m26195zyhKqkFVOX());
        inMobiNativeWrapper.m26218fZsNJMl(this.f23751hKqkFVOX.m27436zyhKqkFVOX().getBytes());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m26268puWeUzyhK() {
        m26255ixm(this.f23751hKqkFVOX.m27433EcrQTnpuWeUzy(), InMobiAdapterUtils.m26178qkFVOXoBRSAaY(this.f23751hKqkFVOX.m27434RSAaYb()));
    }
}
