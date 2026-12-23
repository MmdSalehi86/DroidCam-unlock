package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedo extends com.google.android.gms.ads.internal.client.zzds {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WeakReference f37099VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzedc f37100RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f37101EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzhcg f37102LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzecr f37103jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f37104hKqkFVOX = new HashMap();

    public zzedo(Context context, WeakReference weakReference, zzedc zzedcVar, zzedq zzedqVar, zzhcg zzhcgVar) {
        this.f37101EcrQTnpuWeUz = context;
        this.f37099VOXoBRSAa = weakReference;
        this.f37100RSAaY = zzedcVar;
        this.f37102LdHgwGPDjtfZsNJM = zzhcgVar;
    }

    /* JADX INFO: renamed from: ᾬÚ㶳z㢅ûᵴy㽱Å㥀ÃⳘÄ㥕ïᴣÝ㹕hᾮôḷKℍÏ㭰Â㨔q㝅Íℹk㰬F㰕V㰿çᱭO㐌Õ㝚ØᵤXቯÞᛡöₕÒ㹖äṱoヨB㢍íኺüᆧÎ, reason: contains not printable characters */
    public static String m34628xd324ba0f(Object obj) {
        ResponseInfo responseInfoMo27552ixm;
        com.google.android.gms.ads.internal.client.zzdx zzdxVarM26439qkFVOXoBRSAaY;
        if (obj instanceof LoadAdError) {
            responseInfoMo27552ixm = ((LoadAdError) obj).m26415jtfZsNJMlC();
        } else if (obj instanceof AppOpenAd) {
            responseInfoMo27552ixm = ((AppOpenAd) obj).mo26469zyhKqkFVOX();
        } else if (obj instanceof InterstitialAd) {
            responseInfoMo27552ixm = ((InterstitialAd) obj).mo27425zyhKqkFVOX();
        } else if (obj instanceof RewardedAd) {
            responseInfoMo27552ixm = ((RewardedAd) obj).mo27768zyhKqkFVOX();
        } else if (obj instanceof RewardedInterstitialAd) {
            responseInfoMo27552ixm = ((RewardedInterstitialAd) obj).mo27772zyhKqkFVOX();
        } else if (obj instanceof AdView) {
            responseInfoMo27552ixm = ((AdView) obj).getResponseInfo();
        } else {
            if (!(obj instanceof NativeAd)) {
                return "";
            }
            responseInfoMo27552ixm = ((NativeAd) obj).mo27552ixm();
        }
        if (responseInfoMo27552ixm == null || (zzdxVarM26439qkFVOXoBRSAaY = responseInfoMo27552ixm.m26439qkFVOXoBRSAaY()) == null) {
            return "";
        }
        try {
            return zzdxVarM26439qkFVOXoBRSAaY.mo26712puWeUzyhK();
        } catch (RemoteException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final /* synthetic */ zzedc m34631EcrQTnpuWeUzy() {
        return this.f37100RSAaY;
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final synchronized void m34632RSAaY(String str) {
        Map map;
        Object obj;
        try {
            Activity activityM34627oBRSAaY = this.f37100RSAaY.m34627oBRSAaY();
            if (activityM34627oBRSAaY != null && (obj = (map = this.f37104hKqkFVOX).get(str)) != null) {
                zzbih zzbihVar = zzbiq.f29928oBRSAa;
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() || (obj instanceof AppOpenAd) || (obj instanceof InterstitialAd) || (obj instanceof RewardedAd) || (obj instanceof RewardedInterstitialAd)) {
                    map.remove(str);
                }
                m34637WeUzyhKqkFVO(m34628xd324ba0f(obj));
                if (obj instanceof AppOpenAd) {
                    ((AppOpenAd) obj).mo26470oBRSAaY(activityM34627oBRSAaY);
                    return;
                }
                if (obj instanceof InterstitialAd) {
                    ((InterstitialAd) obj).mo27426oBRSAaY(activityM34627oBRSAaY);
                    return;
                }
                if (obj instanceof RewardedAd) {
                    ((RewardedAd) obj).mo27769oBRSAaY(activityM34627oBRSAaY, new OnUserEarnedRewardListener() { // from class: com.google.android.gms.internal.ads.zzedn
                        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final /* synthetic */ void mo22814zyhKqkFVOX(RewardItem rewardItem) {
                        }
                    });
                    return;
                }
                if (obj instanceof RewardedInterstitialAd) {
                    ((RewardedInterstitialAd) obj).mo27771ixm(activityM34627oBRSAaY, new OnUserEarnedRewardListener() { // from class: com.google.android.gms.internal.ads.zzedl
                        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final /* synthetic */ void mo22814zyhKqkFVOX(RewardItem rewardItem) {
                        }
                    });
                    return;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && ((obj instanceof AdView) || (obj instanceof NativeAd))) {
                    Intent intent = new Intent();
                    Context contextM34634xdf894851 = m34634xdf894851();
                    intent.setClassName(contextM34634xdf894851, "com.google.android.gms.ads.OutOfContextTestingActivity");
                    intent.putExtra("adUnit", str);
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    com.google.android.gms.ads.internal.util.zzs.m27315hKqkFVOX(contextM34634xdf894851, intent);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public final void m34633hKqkFVOXoBRS(zzecr zzecrVar) {
        this.f37103jtfZsNJMlC = zzecrVar;
    }

    /* JADX INFO: renamed from: ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: contains not printable characters */
    public final Context m34634xdf894851() {
        Context context = (Context) this.f37099VOXoBRSAa.get();
        return context == null ? this.f37101EcrQTnpuWeUz : context;
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final synchronized void m34635XoBRSAaYbLdHgw(String str, Object obj) {
        this.f37104hKqkFVOX.put(str, obj);
        m34630x30d4d93a(m34628xd324ba0f(obj));
    }

    @Override // com.google.android.gms.ads.internal.client.zzdt
    /* JADX INFO: renamed from: 㟅LኜdᗐHᰄìῪg㖆w㜨áដG㷰PᗋD㣛jῌÇ㸮tℽâ㸯ÛḑfᎊÁịàᛖZ㙱è㗁Ùᜬs㩿NₑJ㤲À㖉ð㜮Mᳳéᥰúネlኔþ */
    public final void mo26708LdHgwGPDjtfZsNJMl(String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        ViewGroup viewGroup = (ViewGroup) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper2);
        if (context == null || viewGroup == null) {
            return;
        }
        Map map = this.f37104hKqkFVOX;
        Object obj = map.get(str);
        if (obj != null) {
            map.remove(str);
        }
        if (obj instanceof AdView) {
            zzedq.m34656zyhKqkFVOX(context, viewGroup, (AdView) obj);
        } else if (obj instanceof NativeAd) {
            zzedq.m34653EcrQTnpuWeUzy(context, viewGroup, (NativeAd) obj);
        }
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m34630x30d4d93a(String str) {
        try {
            zzhbw.m37812OXoBRSAaYbL(this.f37103jtfZsNJMlC.m34596RSAaYbLdHgwGP(str), new zzedj(this), this.f37102LdHgwGPDjtfZsNJM);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "OutOfContextTester.setAdAsOutOfContext");
            this.f37100RSAaY.m34623RSAaYb();
        }
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public final synchronized void m34637WeUzyhKqkFVO(String str) {
        try {
            zzhbw.m37812OXoBRSAaYbL(this.f37103jtfZsNJMlC.m34596RSAaYbLdHgwGP(str), new zzedk(this), this.f37102LdHgwGPDjtfZsNJM);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "OutOfContextTester.setAdAsShown");
            this.f37100RSAaY.m34623RSAaYb();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final synchronized void m34638gwGPDjtfZsNJMl(zzedp zzedpVar) {
        try {
            String strM34639EcrQTnpuWeUzy = zzedpVar.m34639EcrQTnpuWeUzy();
            switch (strM34639EcrQTnpuWeUzy.hashCode()) {
                case -1999289321:
                    if (strM34639EcrQTnpuWeUzy.equals("NATIVE")) {
                        final String strM34647zyhKqkFVOX = zzedpVar.m34647zyhKqkFVOX();
                        AdLoader.Builder builder = new AdLoader.Builder(m34634xdf894851(), strM34647zyhKqkFVOX);
                        builder.m26375EcrQTnpuWeUzy(new NativeAd.OnNativeAdLoadedListener() { // from class: com.google.android.gms.internal.ads.zzedm
                            @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                            public final /* synthetic */ void mo27559zyhKqkFVOX(NativeAd nativeAd) {
                                this.f37097zyhKqkFVOX.m34635XoBRSAaYbLdHgw(strM34647zyhKqkFVOX, nativeAd);
                            }
                        });
                        builder.m26377ixm(new zzedi(this));
                        NativeAdOptions nativeAdOptionsM34652oBRSAaY = zzedpVar.m34652oBRSAaY();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30193VOXoBRSA)).booleanValue() && nativeAdOptionsM34652oBRSAaY != null) {
                            builder.m26376RSAaYb(nativeAdOptionsM34652oBRSAaY);
                        }
                        builder.m26378zyhKqkFVOX().m26374zyhKqkFVOX(zzedpVar.m34645ixm());
                        return;
                    }
                    break;
                case -1372958932:
                    if (strM34639EcrQTnpuWeUzy.equals("INTERSTITIAL")) {
                        String strM34647zyhKqkFVOX2 = zzedpVar.m34647zyhKqkFVOX();
                        InterstitialAd.m27422EcrQTnpuWeUzy(m34634xdf894851(), strM34647zyhKqkFVOX2, zzedpVar.m34645ixm(), new zzedf(this, strM34647zyhKqkFVOX2));
                        return;
                    }
                    break;
                case -428325382:
                    if (strM34639EcrQTnpuWeUzy.equals("APP_OPEN_AD")) {
                        String strM34647zyhKqkFVOX3 = zzedpVar.m34647zyhKqkFVOX();
                        AppOpenAd.m26466EcrQTnpuWeUzy(m34634xdf894851(), strM34647zyhKqkFVOX3, zzedpVar.m34645ixm(), new zzedd(this, strM34647zyhKqkFVOX3));
                        return;
                    }
                    break;
                case 543046670:
                    if (strM34639EcrQTnpuWeUzy.equals("REWARDED")) {
                        String strM34647zyhKqkFVOX4 = zzedpVar.m34647zyhKqkFVOX();
                        RewardedAd.m27765EcrQTnpuWeUzy(m34634xdf894851(), strM34647zyhKqkFVOX4, zzedpVar.m34645ixm(), new zzedg(this, strM34647zyhKqkFVOX4));
                        return;
                    }
                    break;
                case 1854800829:
                    if (strM34639EcrQTnpuWeUzy.equals("REWARDED_INTERSTITIAL")) {
                        String strM34647zyhKqkFVOX5 = zzedpVar.m34647zyhKqkFVOX();
                        RewardedInterstitialAd.m27770EcrQTnpuWeUzy(m34634xdf894851(), strM34647zyhKqkFVOX5, zzedpVar.m34645ixm(), new zzedh(this, strM34647zyhKqkFVOX5));
                        return;
                    }
                    break;
                case 1951953708:
                    if (strM34639EcrQTnpuWeUzy.equals("BANNER")) {
                        String strM34647zyhKqkFVOX6 = zzedpVar.m34647zyhKqkFVOX();
                        zzbih zzbihVar = zzbiq.f30193VOXoBRSA;
                        BaseAdView adManagerAdView = (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && zzedpVar.m34651qkFVOXoBRSAaY()) ? new AdManagerAdView(m34634xdf894851()) : new AdView(m34634xdf894851());
                        adManagerAdView.setAdSize(zzedpVar.m34641RSAaYb());
                        adManagerAdView.setAdUnitId(strM34647zyhKqkFVOX6);
                        adManagerAdView.setAdListener(new zzede(this, strM34647zyhKqkFVOX6, adManagerAdView));
                        VideoOptions videoOptionsM34650jtfZsNJMlC = zzedpVar.m34650jtfZsNJMlC();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && zzedpVar.m34651qkFVOXoBRSAaY() && videoOptionsM34650jtfZsNJMlC != null) {
                            ((AdManagerAdView) adManagerAdView).setVideoOptions(videoOptionsM34650jtfZsNJMlC);
                        }
                        adManagerAdView.m26409EcrQTnpuWeUzy(zzedpVar.m34645ixm());
                        return;
                    }
                    break;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
