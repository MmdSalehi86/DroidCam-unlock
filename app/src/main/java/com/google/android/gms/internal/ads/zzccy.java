package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccy implements MediationRewardedAdCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbvi f31337zyhKqkFVOX;

    public zzccy(zzbvi zzbviVar) {
        this.f31337zyhKqkFVOX = zzbviVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27472EcrQTnpuWeUzy(AdError adError) {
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
            this.f31337zyhKqkFVOX.mo31821gwGPDjtfZsNJM(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27473RSAaYb() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onUserEarnedReward.");
        try {
            this.f31337zyhKqkFVOX.mo31834hKqkFVOX();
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
            this.f31337zyhKqkFVOX.mo31823ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback, com.google.android.gms.ads.mediation.MediationNativeAdCallback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27462ixm() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onVideoComplete.");
        try {
            this.f31337zyhKqkFVOX.mo31832zyhKqkFVOX();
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
            this.f31337zyhKqkFVOX.mo31816fZsNJMl();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo27474jtfZsNJMlC() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onVideoStart.");
        try {
            this.f31337zyhKqkFVOX.mo31817EcrQTnpuWeU();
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
            this.f31337zyhKqkFVOX.mo31815RSAaYb();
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
            this.f31337zyhKqkFVOX.mo31827YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
