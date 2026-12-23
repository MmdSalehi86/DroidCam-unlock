package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterscrollerAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwd extends zzbve {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public NativeAdMapper f30986lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public MediationInterscrollerAd f30987EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzcca f30988VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public IObjectWrapper f30989RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final String f30990XoBRSAaYbLdHgw = "";

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public UnifiedNativeAdMapper f30991zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public MediationRewardedAd f30992ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public MediationAppOpenAd f30993Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzbwf f30994EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public View f30995LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public MediationInterstitialAd f30996jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f30997hKqkFVOX;

    public zzbwd(Adapter adapter) {
        this.f30997hKqkFVOX = adapter;
    }

    /* JADX INFO: renamed from: ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: contains not printable characters */
    public static final String m31905xdf894851(String str, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.f24161YbLdHgwGPDjtfZsN;
        }
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public static final boolean m31906WeUzyhKqkFVO(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        if (zzmVar.f24171jtfZsNJMlC) {
            return true;
        }
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        return com.google.android.gms.ads.internal.util.client.zzf.m26993lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public final zzbvn mo31775vIEcrQTnpuWeU() {
        return null;
    }

    /* JADX INFO: renamed from: ႫBᙷíⴙü〧Î㱪Ô㷡ýᧃRᏦSᨖA㿘Ñ㖺a㪝êゃãᐙæℋY㚣Ðⶹb㷉ÓḹL, reason: contains not printable characters */
    public final /* synthetic */ void m31907BRSAaYbL(MediationInterstitialAd mediationInterstitialAd) {
        this.f30996jtfZsNJMlC = mediationInterstitialAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ჿÅႣÃ㾞ÄᄸïⲥÝ㓰hⶳôმK㗍Ï㕛Âᔀq㰂Í㧩k㽠FᠡVዋçⳟOᔇÕⱣØᤏXᰕÞᵖö㻥Òἐäᄾo㞖B㭀íᖑüខÎ㓮Ôⅉý㥗R㟨S㵃A */
    public final void mo31776xa5e45888(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbvi zzbviVar) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting rewarded ad from adapter.");
            try {
                ((Adapter) obj).loadRewardedAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, null), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), ""), new zzbwb(this, zzbviVar));
                return;
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.loadRewardedAd");
                throw new RemoteException();
            }
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo31777DjtfZs() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if ((obj instanceof Adapter) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.f30988VOXoBRSAa != null;
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᇝNラJ㼉À㲻ðᓺM㝍éṞúហlᠨþ㢻ù㹒òᚲÿ㰐C㷘µℝñィå㷯iဍxㇸm */
    public final void mo31778NJMlCixm(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbvi zzbviVar) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (!(obj instanceof Adapter)) {
            String canonicalName = Adapter.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting interscroller ad from adapter.");
        try {
            Adapter adapter = (Adapter) obj;
            zzbvv zzbvvVar = new zzbvv(this, zzbviVar, adapter);
            m31909EcrQTnpuWeUzy(str, zzmVar, str2);
            m31915wGPDjtfZ(zzmVar);
            m31906WeUzyhKqkFVO(zzmVar);
            Location location = zzmVar.f24163Cixm;
            m31905xdf894851(str, zzmVar);
            com.google.android.gms.ads.zzc.m27777ixm(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz);
            zzbvvVar.mo27438zyhKqkFVOX(new AdError(7, adapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
        } catch (Exception e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.loadInterscrollerAd");
            throw new RemoteException();
        }
    }

    /* JADX INFO: renamed from: ᇬa㑀êᾐãᎺæ㦳YⶖÐ㔓bᇭÓᾱLᤅdᴕHよìỽgႽwᝌáᰒGⳲP㤗DヴjቇÇᅗtငâ㤢Û㭠fᗷÁዶàတZ, reason: contains not printable characters */
    public final /* synthetic */ void m31908aYbLdHgwGPDjtfZ(View view) {
        this.f30995LdHgwGPDjtfZsNJM = view;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final boolean mo31779lCixm() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final IObjectWrapper mo31780RSAaYb() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return ObjectWrapper.m28858xa7fb02d5(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                throw new RemoteException();
            }
        }
        if (obj instanceof Adapter) {
            return ObjectWrapper.m28858xa7fb02d5(this.f30995LdHgwGPDjtfZsNJM);
        }
        String canonicalName = MediationBannerAdapter.class.getCanonicalName();
        String canonicalName2 = Adapter.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        sb.append(canonicalName);
        sb.append(" or ");
        sb.append(canonicalName2);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName3);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᐈYᐌÐ㯪b㻞ÓᵒL㪶dၻHῐì㜤g㻌w㚽á㖟GᡖPᾙD㫙jㆦÇ㹘t〨â */
    public final void mo31781YbLdHgwGPDjt(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbvi zzbviVar) throws RemoteException {
        String str3;
        Object obj = this.f30997hKqkFVOX;
        boolean z = obj instanceof MediationBannerAdapter;
        if (!z && !(obj instanceof Adapter)) {
            String canonicalName = MediationBannerAdapter.class.getCanonicalName();
            String canonicalName2 = Adapter.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb.append(canonicalName);
            sb.append(" or ");
            sb.append(canonicalName2);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName3);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting banner ad from adapter.");
        AdSize adSizeM27774EcrQTnpuWeUzy = zzrVar.f24199OXoBRSAa ? com.google.android.gms.ads.zzc.m27774EcrQTnpuWeUzy(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz) : com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX);
        if (!z) {
            Object obj2 = this.f30997hKqkFVOX;
            if (obj2 instanceof Adapter) {
                try {
                    ((Adapter) obj2).loadBannerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, str2), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), adSizeM27774EcrQTnpuWeUzy, this.f30990XoBRSAaYbLdHgw), new zzbvx(this, zzbviVar));
                    return;
                } catch (Throwable th) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                    zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadBannerAd");
                    throw new RemoteException();
                }
            }
            return;
        }
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
            List list = zzmVar.f24167LdHgwGPDjtfZsNJM;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = zzmVar.f24164EcrQTnpuWeUz;
            zzbvu zzbvuVar = new zzbvu(j == -1 ? null : new Date(j), zzmVar.f24154RSAaY, hashSet, zzmVar.f24163Cixm, m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24156zyhKqkFVO, zzmVar.f24169VOXoBRSAaYb, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar));
            Bundle bundle = zzmVar.f24157eUzyhK;
            Bundle bundle2 = bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null;
            str3 = "";
            try {
                mediationBannerAdapter.requestBannerAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), new zzbwf(zzbviVar), m31909EcrQTnpuWeUzy(str, zzmVar, str2), adSizeM27774EcrQTnpuWeUzy, zzbvuVar, bundle2);
            } catch (Throwable th2) {
                th = th2;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb(str3, th);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.requestBannerAd");
                throw new RemoteException();
            }
        } catch (Throwable th3) {
            th = th3;
            str3 = "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᔳgፕwᇏáᇇG㚄P㱏D㱮j㒾Ç㣱tⶍâ㩘Ûមf */
    public final void mo31806gwGPDjtf(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbvi zzbviVar) throws RemoteException {
        mo31805qkFVOXoBRS(iObjectWrapper, zzmVar, str, null, zzbviVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᕕÚᆞz㳅ûↀy㫊ÅẟÃ㪵Ä㧃ï㽼Ýサh㞀ôᠮKႀÏ㒛Âύq㘩Í㩼kሊFფV㶈ç㙵O㮀Õ㱬Ø㚠X㪫Þ㯚öὔÒ㷣äᛤo㮍BⅬíヰüᔘÎጆÔ㴚ý */
    public final void mo31782x24939dd0(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbvi zzbviVar) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting app open ad from adapter.");
            try {
                ((Adapter) obj).loadAppOpenAd(new MediationAppOpenAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, null), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), ""), new zzbwc(this, zzbviVar));
                return;
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.loadAppOpenAd");
                throw new RemoteException();
            }
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo31783lCixm() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationAdapter) {
            try {
                ((MediationAdapter) obj).onPause();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                throw new RemoteException();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final com.google.android.gms.ads.internal.client.zzea mo31784XoBRSAaYbLdHgw() {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof com.google.android.gms.ads.mediation.zza) {
            try {
                return ((com.google.android.gms.ads.mediation.zza) obj).getVideoController();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final Bundle m31909EcrQTnpuWeUzy(String str, com.google.android.gms.ads.internal.client.zzm zzmVar, String str2) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.f30997hKqkFVOX instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzmVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzmVar.f24156zyhKqkFVO);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m */
    public final void mo31785NJMlCixm(boolean z) {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof OnImmersiveModeUpdatedListener) {
            try {
                ((OnImmersiveModeUpdatedListener) obj).onImmersiveModeUpdated(z);
                return;
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                return;
            }
        }
        String canonicalName = OnImmersiveModeUpdatedListener.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final zzbvr mo31786eUzyhK() {
        UnifiedNativeAdMapper unifiedNativeAdMapperM31917sNJMlCixm;
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationNativeAdapter) {
            zzbwf zzbwfVar = this.f30994EcrQTnpuWeUz;
            if (zzbwfVar == null || (unifiedNativeAdMapperM31917sNJMlCixm = zzbwfVar.m31917sNJMlCixm()) == null) {
                return null;
            }
            return new zzbwj(unifiedNativeAdMapperM31917sNJMlCixm);
        }
        if (!(obj instanceof Adapter)) {
            return null;
        }
        NativeAdMapper nativeAdMapper = this.f30986lCixm;
        if (nativeAdMapper != null) {
            return new zzbwh(nativeAdMapper);
        }
        UnifiedNativeAdMapper unifiedNativeAdMapper = this.f30991zyhKqkFVO;
        if (unifiedNativeAdMapper != null) {
            return new zzbwj(unifiedNativeAdMapper);
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ᵟy㗃Å㒈Ã㘀Ä㰸ï㷏Ý㨬hᲡôきK㲹Ï㸓ÂⰌqᓞÍ㰇kᏨFᶱV㛃ç㕈O㠥Õ㕣Ø㿙XᎯÞᒺöᣪÒ */
    public final void mo31787yhKqkFVOX(IObjectWrapper iObjectWrapper, zzbrt zzbrtVar, List list) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (!(obj instanceof Adapter)) {
            throw new RemoteException();
        }
        try {
            zzbvw zzbvwVar = new zzbvw(this, zzbrtVar);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzbrz zzbrzVar = (zzbrz) it.next();
                String str = zzbrzVar.f30831hKqkFVOX;
                AdFormat adFormat = null;
                switch (str.hashCode()) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            adFormat = AdFormat.BANNER;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            adFormat = AdFormat.NATIVE;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            adFormat = AdFormat.REWARDED;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            adFormat = AdFormat.INTERSTITIAL;
                        }
                        break;
                    case 1167692200:
                        if (str.equals("app_open")) {
                            adFormat = AdFormat.APP_OPEN_AD;
                        }
                        break;
                    case 1778294298:
                        if (str.equals("app_open_ad")) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29795HgwGPDjtfZsNJ)).booleanValue()) {
                                adFormat = AdFormat.APP_OPEN_AD;
                            }
                        }
                        break;
                    case 1911491517:
                        if (str.equals("rewarded_interstitial")) {
                            adFormat = AdFormat.REWARDED_INTERSTITIAL;
                        }
                        break;
                }
                if (adFormat != null) {
                    arrayList.add(new MediationConfiguration(adFormat, zzbrzVar.f30830EcrQTnpuWeUz));
                }
            }
            ((Adapter) obj).initialize((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), zzbvwVar, arrayList);
        } catch (Throwable th) {
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.initialize");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á */
    public final void mo31788xad4fce11(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbvi zzbviVar, zzblt zzbltVar, List list) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        boolean z = obj instanceof MediationNativeAdapter;
        if (!z && !(obj instanceof Adapter)) {
            String canonicalName = MediationNativeAdapter.class.getCanonicalName();
            String canonicalName2 = Adapter.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb.append(canonicalName);
            sb.append(" or ");
            sb.append(canonicalName2);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName3);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting native ad from adapter.");
        if (z) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list2 = zzmVar.f24167LdHgwGPDjtfZsNJM;
                HashSet hashSet = list2 != null ? new HashSet(list2) : null;
                long j = zzmVar.f24164EcrQTnpuWeUz;
                zzbwi zzbwiVar = new zzbwi(j == -1 ? null : new Date(j), zzmVar.f24154RSAaY, hashSet, zzmVar.f24163Cixm, m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24156zyhKqkFVO, zzbltVar, list, zzmVar.f24169VOXoBRSAaYb, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar));
                Bundle bundle = zzmVar.f24157eUzyhK;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.f30994EcrQTnpuWeUz = new zzbwf(zzbviVar);
                mediationNativeAdapter.requestNativeAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), this.f30994EcrQTnpuWeUz, m31909EcrQTnpuWeUzy(str, zzmVar, str2), zzbwiVar, bundle2);
                return;
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.requestNativeAd");
                throw new RemoteException();
            }
        }
        Object obj2 = this.f30997hKqkFVOX;
        if (obj2 instanceof Adapter) {
            try {
                ((Adapter) obj2).loadNativeAdMapper(new MediationNativeAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, str2), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), this.f30990XoBRSAaYbLdHgw, zzbltVar), new zzbwa(this, zzbviVar));
            } catch (Throwable th2) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th2);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th2, "adapter.loadNativeAdMapper");
                String message = th2.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                    throw new RemoteException();
                }
                try {
                    ((Adapter) this.f30997hKqkFVOX).loadNativeAd(new MediationNativeAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, str2), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), this.f30990XoBRSAaYbLdHgw, zzbltVar), new zzbvz(this, zzbviVar));
                } catch (Throwable th3) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th3);
                    zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th3, "adapter.loadNativeAd");
                    throw new RemoteException();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final Bundle mo31807DjtfZsNJMl() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final zzbxq mo31789OXoBRSAa() {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            return zzbxq.m31963x30d4d93a(((Adapter) obj).getVersionInfo());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é */
    public final void mo31790HgwGPDjtfZsNJM(IObjectWrapper iObjectWrapper) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if ((obj instanceof Adapter) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                mo31797jtfZsNJMlC();
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Show interstitial ad from adapter.");
            MediationInterstitialAd mediationInterstitialAd = this.f30996jtfZsNJMlC;
            if (mediationInterstitialAd == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Can not show null mediation interstitial ad.");
                throw new RemoteException();
            }
            try {
                mediationInterstitialAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
                return;
            } catch (RuntimeException e) {
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.interstitial.showAd");
                throw e;
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = Adapter.class.getCanonicalName();
        String canonicalName3 = obj.getClass().getCanonicalName();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
        sb.append(canonicalName);
        sb.append(" or ");
        sb.append(canonicalName2);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName3);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    /* JADX INFO: renamed from: ᾬÚ㶳z㢅ûᵴy㽱Å㥀ÃⳘÄ㥕ïᴣÝ㹕hᾮôḷKℍÏ㭰Â㨔q㝅Íℹk㰬F㰕V㰿çᱭO㐌Õ㝚ØᵤXቯÞᛡöₕÒ㹖äṱoヨB㢍íኺüᆧÎ, reason: contains not printable characters */
    public final /* synthetic */ Object m31910xd324ba0f() {
        return this.f30997hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final Bundle mo31808RSAaYbLdHgwGP() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo31791qkFVOXoB() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationAdapter) {
            try {
                ((MediationAdapter) obj).onResume();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                throw new RemoteException();
            }
        }
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final /* synthetic */ void m31911RSAaY(MediationRewardedAd mediationRewardedAd) {
        this.f30992ZsNJMlCixm = mediationRewardedAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public final zzbxq mo31792sNJMlCixm() {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            return zzbxq.m31963x30d4d93a(((Adapter) obj).getSDKVersionInfo());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ⱆñ㽙å㣻i㵑xᗺm㖔Ëⴎëᒙ㾽㦟ᮄსὭቆ㼫㚻㷢ᒡᨵ㰚ᅁ㭍㝸ⳣẳ */
    public final void mo31793ixm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (!(obj instanceof Adapter)) {
            String canonicalName = Adapter.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Show rewarded ad from adapter.");
        MediationRewardedAd mediationRewardedAd = this.f30992ZsNJMlCixm;
        if (mediationRewardedAd == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        try {
            mediationRewardedAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        } catch (RuntimeException e) {
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.rewarded.showAd");
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: ⵇaᑅêᰃãውæỊYᏸÐ㴲bⲏÓㅙL㝉dᒄH㼊ìᮕgᐇwᴯá */
    public final void mo31795aYbLdHgw(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzcca zzccaVar, String str2) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if ((obj instanceof Adapter) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.f30989RSAaY = iObjectWrapper;
            this.f30988VOXoBRSAa = zzccaVar;
            zzccaVar.mo32117YbLdHgwGPDjtfZsN(ObjectWrapper.m28858xa7fb02d5(obj));
            return;
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public final /* synthetic */ void m31912hKqkFVOXoBRS(UnifiedNativeAdMapper unifiedNativeAdMapper) {
        this.f30991zyhKqkFVO = unifiedNativeAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㐶ÀᐛðぉMፆéἡúⷋl㻇þᐥùᙈòᐨÿ㰑C㘐µኬñᚉåὕi㞨x㐯m㢣Ëㅲë㿵㓛ᄗᅿሒᑆ */
    public final void mo31809MlCixm(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzr zzrVar, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbvi zzbviVar) throws RemoteException {
        mo31781YbLdHgwGPDjt(iObjectWrapper, zzrVar, zzmVar, str, null, zzbviVar);
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final /* synthetic */ void m31913XoBRSAaYbLdHgw(MediationInterscrollerAd mediationInterscrollerAd) {
        this.f30987EcrQTnpuWeU = mediationInterscrollerAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo31796YbLdHgwGPDjtfZsN() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationAdapter) {
            try {
                ((MediationAdapter) obj).onDestroy();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                throw new RemoteException();
            }
        }
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final /* synthetic */ void m31914QTnpuWeUzyhK(MediationAppOpenAd mediationAppOpenAd) {
        this.f30993Cixm = mediationAppOpenAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓 */
    public final void mo31810fZsNJMlCixm(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            mo31776xa5e45888(this.f30989RSAaY, zzmVar, str, new zzbwg((Adapter) obj, this.f30988VOXoBRSAa));
            return;
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo31797jtfZsNJMlC() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof MediationInterstitialAdapter) {
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                throw new RemoteException();
            }
        }
        String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw */
    public final void mo31798RSAaYbLdHgw(IObjectWrapper iObjectWrapper, zzcca zzccaVar, List list) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo31799OXoBRSAaYbL() throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            MediationRewardedAd mediationRewardedAd = this.f30992ZsNJMlCixm;
            if (mediationRewardedAd == null) {
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Can not show null mediated rewarded ad.");
                throw new RemoteException();
            }
            try {
                mediationRewardedAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(this.f30989RSAaY));
                return;
            } catch (RuntimeException e) {
                zzbuz.m31773zyhKqkFVOX(this.f30989RSAaY, e, "adapter.showVideo");
                throw e;
            }
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public final Bundle m31915wGPDjtfZ(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.f24157eUzyhK;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f30997hKqkFVOX.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public final void mo31800Cixm(IObjectWrapper iObjectWrapper) {
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof OnContextChangedListener) {
            ((OnContextChangedListener) obj).m27502zyhKqkFVOX(context);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final Bundle mo31811zyhKqkFVOX() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final zzbvl mo31801VOXoBRSAaYb() {
        MediationInterscrollerAd mediationInterscrollerAd = this.f30987EcrQTnpuWeU;
        if (mediationInterscrollerAd != null) {
            return new zzbwe(mediationInterscrollerAd);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ */
    public final void mo31802bLdHgwGPDj(com.google.android.gms.ads.internal.client.zzm zzmVar, String str) throws RemoteException {
        mo31810fZsNJMlCixm(zzmVar, str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㶌ø㞚TᢼnᏧÌ㴋p㤔u㺤W㤍õ㩲eᐱUⶅÈ㜏É㰊Ú㳃zᕼû㭤y */
    public final void mo31803TnpuWeUzy(IObjectWrapper iObjectWrapper) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (!(obj instanceof Adapter)) {
            String canonicalName = Adapter.class.getCanonicalName();
            String canonicalName2 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
            sb.append(canonicalName);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName2);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Show app open ad from adapter.");
        MediationAppOpenAd mediationAppOpenAd = this.f30993Cixm;
        if (mediationAppOpenAd == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        try {
            mediationAppOpenAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        } catch (RuntimeException e) {
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.appOpen.showAd");
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public final zzbvo mo31804tfZsNJMlCixm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S */
    public final void mo31805qkFVOXoBRS(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, String str2, zzbvi zzbviVar) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        boolean z = obj instanceof MediationInterstitialAdapter;
        if (!z && !(obj instanceof Adapter)) {
            String canonicalName = MediationInterstitialAdapter.class.getCanonicalName();
            String canonicalName2 = Adapter.class.getCanonicalName();
            String canonicalName3 = obj.getClass().getCanonicalName();
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 4 + String.valueOf(canonicalName2).length() + 22 + String.valueOf(canonicalName3).length());
            sb.append(canonicalName);
            sb.append(" or ");
            sb.append(canonicalName2);
            sb.append(" #009 Class mismatch: ");
            sb.append(canonicalName3);
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
            throw new RemoteException();
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Requesting interstitial ad from adapter.");
        if (!z) {
            Object obj2 = this.f30997hKqkFVOX;
            if (obj2 instanceof Adapter) {
                try {
                    ((Adapter) obj2).loadInterstitialAd(new MediationInterstitialAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, str2), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), this.f30990XoBRSAaYbLdHgw), new zzbvy(this, zzbviVar));
                    return;
                } catch (Throwable th) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
                    zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadInterstitialAd");
                    throw new RemoteException();
                }
            }
            return;
        }
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
            List list = zzmVar.f24167LdHgwGPDjtfZsNJM;
            HashSet hashSet = list != null ? new HashSet(list) : null;
            long j = zzmVar.f24164EcrQTnpuWeUz;
            zzbvu zzbvuVar = new zzbvu(j == -1 ? null : new Date(j), zzmVar.f24154RSAaY, hashSet, zzmVar.f24163Cixm, m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24156zyhKqkFVO, zzmVar.f24169VOXoBRSAaYb, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar));
            Bundle bundle = zzmVar.f24157eUzyhK;
            mediationInterstitialAdapter.requestInterstitialAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), new zzbwf(zzbviVar), m31909EcrQTnpuWeUzy(str, zzmVar, str2), zzbvuVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th2);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th2, "adapter.requestInterstitialAd");
            throw new RemoteException();
        }
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ void m31916gwGPDjtfZsNJMl(NativeAdMapper nativeAdMapper) {
        this.f30986lCixm = nativeAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final zzbmv mo31812hKqkFVOX() {
        zzbwf zzbwfVar = this.f30994EcrQTnpuWeUz;
        if (zzbwfVar == null) {
            return null;
        }
        zzbmw zzbmwVarM31918AaYbLdHgwGPDjtfZ = zzbwfVar.m31918AaYbLdHgwGPDjtfZ();
        if (AbstractC0361Ya.m19411zyhKqkFVOX(zzbmwVarM31918AaYbLdHgwGPDjtfZ)) {
            return zzbmwVarM31918AaYbLdHgwGPDjtfZ.m31576zyhKqkFVOX();
        }
        return null;
    }

    public zzbwd(MediationAdapter mediationAdapter) {
        this.f30997hKqkFVOX = mediationAdapter;
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    /* JADX INFO: renamed from: Ⲙà㡢Z㴯èᾹÙẪsᨐNャJᲚÀᗏðㆊM㤇éⰯúㅰl〸þᲁù㔚òᖻÿ㣾CᝰµᎿñḢå */
    public final void mo31794ZsNJMlC(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzbvi zzbviVar) throws RemoteException {
        Object obj = this.f30997hKqkFVOX;
        if (obj instanceof Adapter) {
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(wpHIHuNE.xThKzyypYuv);
            try {
                ((Adapter) obj).loadRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), "", m31909EcrQTnpuWeUzy(str, zzmVar, null), m31915wGPDjtfZ(zzmVar), m31906WeUzyhKqkFVO(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31905xdf894851(str, zzmVar), ""), new zzbwb(this, zzbviVar));
                return;
            } catch (Exception e) {
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, e, "adapter.loadRewardedInterstitialAd");
                throw new RemoteException();
            }
        }
        String canonicalName = Adapter.class.getCanonicalName();
        String canonicalName2 = obj.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 22 + String.valueOf(canonicalName2).length());
        sb.append(canonicalName);
        sb.append(" #009 Class mismatch: ");
        sb.append(canonicalName2);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        throw new RemoteException();
    }
}
