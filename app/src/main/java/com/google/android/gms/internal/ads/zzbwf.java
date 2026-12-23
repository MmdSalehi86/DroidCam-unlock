package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwf implements MediationBannerListener, MediationInterstitialListener, MediationNativeListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public UnifiedNativeAdMapper f30999EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzbmw f31000ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbvi f31001zyhKqkFVOX;

    public zzbwf(zzbvi zzbviVar) {
        this.f31001zyhKqkFVOX = zzbviVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27464EcrQTnpuWeUzy(MediationNativeAdapter mediationNativeAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdOpened.");
        try {
            this.f31001zyhKqkFVOX.mo31827YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo27465DjtfZs(MediationNativeAdapter mediationNativeAdapter, zzbmw zzbmwVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLoaded with template id ".concat(String.valueOf(zzbmwVar.m31575EcrQTnpuWeUzy())));
        this.f31000ixm = zzbmwVar;
        try {
            this.f31001zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27455RSAaYb(MediationInterstitialAdapter mediationInterstitialAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLeftApplication.");
        try {
            this.f31001zyhKqkFVOX.mo31831jtfZsNJMlC();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo27466fZsNJMl(MediationNativeAdapter mediationNativeAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        UnifiedNativeAdMapper unifiedNativeAdMapper = this.f30999EcrQTnpuWeUzy;
        if (this.f31000ixm == null) {
            if (unifiedNativeAdMapper == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", null);
                return;
            } else if (!unifiedNativeAdMapper.m27523qkFVOXoB()) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                return;
            }
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClicked.");
        try {
            this.f31001zyhKqkFVOX.mo31823ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo27456EcrQTnpuWeU(MediationInterstitialAdapter mediationInterstitialAdapter, AdError adError) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
        String strM26366ixm = adError.m26366ixm();
        String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
        int length = String.valueOf(iMo26367zyhKqkFVOX).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(strM26366ixm).length() + 15 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(iMo26367zyhKqkFVOX);
        sb.append(". ErrorMessage: ");
        sb.append(strM26366ixm);
        sb.append(". ErrorDomain: ");
        sb.append(strM26364EcrQTnpuWeUzy);
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
        try {
            this.f31001zyhKqkFVOX.mo31833ixm(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo27445lCixm(MediationBannerAdapter mediationBannerAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLoaded.");
        try {
            this.f31001zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo27467lCixm(MediationNativeAdapter mediationNativeAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        UnifiedNativeAdMapper unifiedNativeAdMapper = this.f30999EcrQTnpuWeUzy;
        if (this.f31000ixm == null) {
            if (unifiedNativeAdMapper == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", null);
                return;
            } else if (!unifiedNativeAdMapper.m27532zyhKq()) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                return;
            }
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdImpression.");
        try {
            this.f31001zyhKqkFVOX.mo31816fZsNJMl();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final UnifiedNativeAdMapper m31917sNJMlCixm() {
        return this.f30999EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo27457DjtfZsNJMl(MediationInterstitialAdapter mediationInterstitialAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClosed.");
        try {
            this.f31001zyhKqkFVOX.mo31815RSAaYb();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo27446RSAaYbLdHgwGP(MediationBannerAdapter mediationBannerAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLeftApplication.");
        try {
            this.f31001zyhKqkFVOX.mo31831jtfZsNJMlC();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo27458qkFVOXoB(MediationInterstitialAdapter mediationInterstitialAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClicked.");
        try {
            this.f31001zyhKqkFVOX.mo31823ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo27468ixm(MediationNativeAdapter mediationNativeAdapter, UnifiedNativeAdMapper unifiedNativeAdMapper) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLoaded.");
        this.f30999EcrQTnpuWeUzy = unifiedNativeAdMapper;
        if (!(mediationNativeAdapter instanceof AdMobAdapter)) {
            VideoController videoController = new VideoController();
            videoController.m26443EcrQTnpuWeUzy(new zzbvs());
            if (unifiedNativeAdMapper != null && unifiedNativeAdMapper.m27520DjtfZsNJMl()) {
                unifiedNativeAdMapper.m27517eUzyhK(videoController);
            }
        }
        try {
            this.f31001zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27469ixm(MediationNativeAdapter mediationNativeAdapter, AdError adError) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
        String strM26366ixm = adError.m26366ixm();
        String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
        int length = String.valueOf(iMo26367zyhKqkFVOX).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(strM26366ixm).length() + 15 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(iMo26367zyhKqkFVOX);
        sb.append(". ErrorMessage: ");
        sb.append(strM26366ixm);
        sb.append(". ErrorDomain: ");
        sb.append(strM26364EcrQTnpuWeUzy);
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
        try {
            this.f31001zyhKqkFVOX.mo31833ixm(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo27470puWeUzyhK(MediationNativeAdapter mediationNativeAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClosed.");
        try {
            this.f31001zyhKqkFVOX.mo31815RSAaYb();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27447zyhKqkFVOX(MediationBannerAdapter mediationBannerAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClosed.");
        try {
            this.f31001zyhKqkFVOX.mo31815RSAaYb();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo27448YbLdHgwGPDjtfZsN(MediationBannerAdapter mediationBannerAdapter, String str, String str2) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAppEvent.");
        try {
            this.f31001zyhKqkFVOX.mo31824eUzyh(str, str2);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo27471zyhKq(MediationNativeAdapter mediationNativeAdapter, zzbmw zzbmwVar, String str) {
        try {
            this.f31001zyhKqkFVOX.mo31829yhKqkFVOXoB(zzbmwVar.m31576zyhKqkFVOX(), str);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zzbmw m31918AaYbLdHgwGPDjtfZ() {
        return this.f31000ixm;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo27449jtfZsNJMlC(MediationBannerAdapter mediationBannerAdapter, AdError adError) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        int iMo26367zyhKqkFVOX = adError.mo26367zyhKqkFVOX();
        String strM26366ixm = adError.m26366ixm();
        String strM26364EcrQTnpuWeUzy = adError.m26364EcrQTnpuWeUzy();
        int length = String.valueOf(iMo26367zyhKqkFVOX).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(strM26366ixm).length() + 15 + String.valueOf(strM26364EcrQTnpuWeUzy).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(iMo26367zyhKqkFVOX);
        sb.append(". ErrorMessage: ");
        sb.append(strM26366ixm);
        sb.append(". ErrorDomain: ");
        sb.append(strM26364EcrQTnpuWeUzy);
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
        try {
            this.f31001zyhKqkFVOX.mo31833ixm(adError.m26365RSAaYb());
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo27459xm(MediationInterstitialAdapter mediationInterstitialAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdOpened.");
        try {
            this.f31001zyhKqkFVOX.mo31827YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo27450qkFVOXoBRSAaY(MediationBannerAdapter mediationBannerAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdClicked.");
        try {
            this.f31001zyhKqkFVOX.mo31823ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo27451OXoBRSAaYbL(MediationBannerAdapter mediationBannerAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdOpened.");
        try {
            this.f31001zyhKqkFVOX.mo31827YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo27460zyhKqkFVOX(MediationInterstitialAdapter mediationInterstitialAdapter) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Adapter called onAdLoaded.");
        try {
            this.f31001zyhKqkFVOX.mo31825puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27461oBRSAaY(MediationInterstitialAdapter mediationInterstitialAdapter, int i) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 44);
        sb.append("Adapter called onAdFailedToLoad with error ");
        sb.append(i);
        sb.append(".");
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
        try {
            this.f31001zyhKqkFVOX.mo31814fZsNJMlCixm(i);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
