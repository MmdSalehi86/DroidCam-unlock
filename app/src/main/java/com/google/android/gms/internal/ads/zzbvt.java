package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvt implements MediationBannerAdCallback, MediationInterstitialAdCallback, MediationNativeAdCallback, MediationAppOpenAdCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbvi f30962zyhKqkFVOX;

    public zzbvt(zzbvi zzbviVar) {
        this.f30962zyhKqkFVOX = zzbviVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoMute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPause() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onVideoPause.");
        try {
            this.f30962zyhKqkFVOX.mo31813DjtfZs();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPlay() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onVideoPlay.");
        try {
            this.f30962zyhKqkFVOX.mo31820DjtfZsNJMl();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoUnmute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationAppOpenAdCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27442EcrQTnpuWeUzy(AdError adError) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdFailedToShow.");
        int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
        String strM26366ixm = adError.m26366ixm();
        String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
        int length = String.valueOf(iMo26367zyhKqkFVOX).length();
        StringBuilder sb = new StringBuilder(length + 60 + String.valueOf(strM26366ixm).length() + 16 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
        sb.append("Mediation ad failed to show: Error Code = ");
        sb.append(iMo26367zyhKqkFVOX);
        sb.append(". Error Message = ");
        sb.append(strM26366ixm);
        sb.append(" Error Domain = ");
        sb.append(strM26364EcrQTnpuWeUzy);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        try {
            this.f30962zyhKqkFVOX.mo31821gwGPDjtfZsNJM(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo27429lCixm() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called reportAdClicked.");
        try {
            this.f30962zyhKqkFVOX.mo31823ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27462ixm() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onVideoComplete.");
        try {
            this.f30962zyhKqkFVOX.mo31832zyhKqkFVOX();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo27430puWeUzyhK() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called reportAdImpression.");
        try {
            this.f30962zyhKqkFVOX.mo31816fZsNJMl();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdCallback, com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationNativeAdCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27443zyhKqkFVOX() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLeftApplication.");
        try {
            this.f30962zyhKqkFVOX.mo31831jtfZsNJMlC();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo27431qkFVOXoBRSAaY() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClosed.");
        try {
            this.f30962zyhKqkFVOX.mo31815RSAaYb();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27432oBRSAaY() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdOpened.");
        try {
            this.f30962zyhKqkFVOX.mo31827YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(OinyKsWeRKQE.gculDKY, e);
        }
    }
}
