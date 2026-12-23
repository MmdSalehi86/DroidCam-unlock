package com.google.ads.mediation.inmobi.renderers;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.ads.mediation.inmobi.InMobiAdFactory;
import com.google.ads.mediation.inmobi.InMobiAdViewHolder;
import com.google.ads.mediation.inmobi.InMobiAdapterUtils;
import com.google.ads.mediation.inmobi.InMobiBannerWrapper;
import com.google.ads.mediation.inmobi.InMobiConstants;
import com.google.ads.mediation.inmobi.InMobiInitializer;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class InMobiBannerAd extends BannerAdEventListener implements MediationBannerAd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public MediationBannerAdCallback f23735VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public InMobiAdViewHolder f23736RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public InMobiInitializer f23737EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public InMobiAdFactory f23738LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediationAdLoadCallback f23739hKqkFVOX;

    public InMobiBannerAd(MediationAdLoadCallback mediationAdLoadCallback, InMobiInitializer inMobiInitializer, InMobiAdFactory inMobiAdFactory) {
        this.f23739hKqkFVOX = mediationAdLoadCallback;
        this.f23737EcrQTnpuWeUz = inMobiInitializer;
        this.f23738LdHgwGPDjtfZsNJM = inMobiAdFactory;
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDismissed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23735VOXoBRSAa;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27431qkFVOXoBRSAaY();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onAdDisplayed(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23735VOXoBRSAa;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27432oBRSAaY();
        }
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onRewardsUnlocked(InMobiBanner inMobiBanner, Map map) {
    }

    @Override // com.inmobi.ads.listeners.BannerAdEventListener
    public void onUserLeftApplication(InMobiBanner inMobiBanner) {
        this.f23735VOXoBRSAa.mo27443zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public View mo26139EcrQTnpuWeUzy() {
        return this.f23736RSAaY.m26167EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void mo26241RSAaYb(InMobiBannerWrapper inMobiBannerWrapper, MediationBannerAdConfiguration mediationBannerAdConfiguration);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m26242ixm(Context context, AdSize adSize, MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        InMobiAdapterUtils.m26175puWeUzyhK();
        InMobiAdapterUtils.m26176zyhKqkFVOX(mediationBannerAdConfiguration.m27435ixm());
        InMobiBannerWrapper inMobiBannerWrapperM26162EcrQTnpuWeUzy = this.f23738LdHgwGPDjtfZsNJM.m26162EcrQTnpuWeUzy(context, Long.valueOf(InMobiAdapterUtils.m26178qkFVOXoBRSAaY(mediationBannerAdConfiguration.m27434RSAaYb())));
        inMobiBannerWrapperM26162EcrQTnpuWeUzy.m26189oBRSAaY(Boolean.FALSE);
        inMobiBannerWrapperM26162EcrQTnpuWeUzy.m26181RSAaYb(InMobiBanner.AnimationType.ANIMATION_OFF);
        inMobiBannerWrapperM26162EcrQTnpuWeUzy.m26183lCixm(this);
        String strM27437oBRSAaY = mediationBannerAdConfiguration.m27437oBRSAaY();
        if (!TextUtils.isEmpty(strM27437oBRSAaY)) {
            inMobiBannerWrapperM26162EcrQTnpuWeUzy.m26182fZsNJMl(new WatermarkData(strM27437oBRSAaY, 0.3f));
        }
        InMobiAdViewHolder inMobiAdViewHolderM26165zyhKqkFVOX = this.f23738LdHgwGPDjtfZsNJM.m26165zyhKqkFVOX(context);
        this.f23736RSAaY = inMobiAdViewHolderM26165zyhKqkFVOX;
        inMobiAdViewHolderM26165zyhKqkFVOX.m26168ixm(new FrameLayout.LayoutParams(adSize.m26400oBRSAaY(context), adSize.m26386EcrQTnpuWeUzy(context)));
        inMobiBannerWrapperM26162EcrQTnpuWeUzy.m26185puWeUzyhK(new LinearLayout.LayoutParams(adSize.m26400oBRSAaY(context), adSize.m26386EcrQTnpuWeUzy(context)));
        this.f23736RSAaY.m26169zyhKqkFVOX(inMobiBannerWrapperM26162EcrQTnpuWeUzy);
        mo26241RSAaYb(inMobiBannerWrapperM26162EcrQTnpuWeUzy, mediationBannerAdConfiguration);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onAdLoadSucceeded(InMobiBanner inMobiBanner, AdMetaInfo adMetaInfo) {
        this.f23735VOXoBRSAa = (MediationBannerAdCallback) this.f23739hKqkFVOX.onSuccess(this);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onAdImpression(InMobiBanner inMobiBanner) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23735VOXoBRSAa;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27430puWeUzyhK();
        }
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
        AdError adErrorM26192EcrQTnpuWeUzy = InMobiConstants.m26192EcrQTnpuWeUzy(InMobiAdapterUtils.m26177jtfZsNJMlC(inMobiAdRequestStatus), inMobiAdRequestStatus.getMessage());
        Log.w(InMobiMediationAdapter.TAG, adErrorM26192EcrQTnpuWeUzy.toString());
        this.f23739hKqkFVOX.mo27438zyhKqkFVOX(adErrorM26192EcrQTnpuWeUzy);
    }

    @Override // com.inmobi.ads.listeners.AdEventListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onAdClicked(InMobiBanner inMobiBanner, Map map) {
        MediationBannerAdCallback mediationBannerAdCallback = this.f23735VOXoBRSAa;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.mo27429lCixm();
        }
    }
}
