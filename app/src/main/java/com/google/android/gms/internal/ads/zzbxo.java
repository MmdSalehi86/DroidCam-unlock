package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxo extends zzbxa {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public MediationRewardedAd f31035VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MediationAppOpenAd f31036RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public MediationInterstitialAd f31037EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f31038LdHgwGPDjtfZsNJM = "";

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final RtbAdapter f31039hKqkFVOX;

    public zzbxo(RtbAdapter rtbAdapter) {
        this.f31039hKqkFVOX = rtbAdapter;
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public static final Bundle m31956EcrQTnpuWeUzy(String str) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            throw new RemoteException();
        }
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public static final boolean m31957wGPDjtfZ(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        if (zzmVar.f24171jtfZsNJMlC) {
            return true;
        }
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        return com.google.android.gms.ads.internal.util.client.zzf.m26993lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: ᅺhဃôᝤK㒲Ï㓩Âᥭq㐱ÍᔧkẜFᇊV㰟ç㮡OჁÕⷘØℬX㩒Þᕩö㧭Ò */
    public final void mo31935hKqkFVOX(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwy zzbwyVar, zzbvi zzbviVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbRewardedAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM), new zzbxn(this, zzbwyVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render rewarded ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbRewardedAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzbxq mo31936RSAaYb() {
        return zzbxq.m31963x30d4d93a(this.f31039hKqkFVOX.getVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: ᐉÿ㼑C㲅µᾞñᬰåᇵiΩxᒾm㹵Ëⲗëᡚ㣷ႨႯ */
    public final void mo31937Cixm(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbws zzbwsVar, zzbvi zzbviVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbInterstitialAd(new MediationInterstitialAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM), new zzbxi(this, zzbwsVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render interstitial ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbInterstitialAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public final void mo31938kFVOXoB(String str) {
        this.f31038LdHgwGPDjtfZsNJM = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: ᡊöỌÒᢣä㢿oḃB㙫íョü㷵Î㶉ÔᖞýၛRᰌSᠥA㳒Ñ㞛a㧤êㄍãⷝæ㝳YᐴÐỀbὰÓᙠLᱱdኡH㗄ìጒg */
    public final boolean mo31939oBRSAaYbLdHg(IObjectWrapper iObjectWrapper) {
        MediationRewardedAd mediationRewardedAd = this.f31035VOXoBRSAa;
        if (mediationRewardedAd == null) {
            return false;
        }
        try {
            mediationRewardedAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.showRtbRewardedAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: ὂó㰼Ê㔙Ü㹁Æᨺª㢝ºᘾE㐸cᶅrᘿî㪓QႴøᾚTᚍnዼÌᗾpᔈuぎWნõ㗔e㾅U㗜ÈㄱÉჿÚႣz㾞ûᄸyⲥÅ㓰ÃⶳÄმï㗍Ý㕛h */
    public final void mo31940x1954e33a(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwv zzbwvVar, zzbvi zzbviVar) throws RemoteException {
        mo31942oBRSA(str, str2, zzmVar, iObjectWrapper, zzbwvVar, zzbviVar, null);
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final /* synthetic */ void m31959RSAaY(MediationRewardedAd mediationRewardedAd) {
        this.f31035VOXoBRSAa = mediationRewardedAd;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: こoᕻBᛂí㚞ü㨷ÎṇÔ㕚ý㯝R㭬SᧆA㦑Ñᭊaᓕê */
    public final void mo31941oBRSAa(IObjectWrapper iObjectWrapper, String str, Bundle bundle, Bundle bundle2, com.google.android.gms.ads.internal.client.zzr zzrVar, zzbxe zzbxeVar) throws RemoteException {
        AdFormat adFormat;
        try {
            zzbxm zzbxmVar = new zzbxm(this, zzbxeVar);
            RtbAdapter rtbAdapter = this.f31039hKqkFVOX;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        adFormat = AdFormat.BANNER;
                        MediationConfiguration mediationConfiguration = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(mediationConfiguration);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -1052618729:
                    if (str.equals("native")) {
                        adFormat = AdFormat.NATIVE;
                        MediationConfiguration mediationConfiguration2 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(mediationConfiguration2);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList2, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -239580146:
                    if (str.equals("rewarded")) {
                        adFormat = AdFormat.REWARDED;
                        MediationConfiguration mediationConfiguration3 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(mediationConfiguration3);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList3, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 604727084:
                    if (str.equals("interstitial")) {
                        adFormat = AdFormat.INTERSTITIAL;
                        MediationConfiguration mediationConfiguration4 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(mediationConfiguration4);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList4, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1167692200:
                    if (str.equals("app_open")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        MediationConfiguration mediationConfiguration5 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(mediationConfiguration5);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList5, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29795HgwGPDjtfZsNJ)).booleanValue()) {
                            adFormat = AdFormat.APP_OPEN_AD;
                            MediationConfiguration mediationConfiguration6 = new MediationConfiguration(adFormat, bundle2);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(mediationConfiguration6);
                            rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList6, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        adFormat = AdFormat.REWARDED_INTERSTITIAL;
                        MediationConfiguration mediationConfiguration7 = new MediationConfiguration(adFormat, bundle2);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(mediationConfiguration7);
                        rtbAdapter.collectSignals(new RtbSignalData((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), arrayList7, bundle, com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX)), zzbxmVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error generating signals for RTB", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.collectSignals");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㐟Òᵜäሟo㢨Bᾋí㓡üὨÎ㑙Ô㒘ý㕩R㫺S㑲A */
    public final void mo31942oBRSA(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwv zzbwvVar, zzbvi zzbviVar, zzblt zzbltVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbNativeAdMapper(new MediationNativeAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM, zzbltVar), new zzbxj(this, zzbwvVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render native ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                throw new RemoteException();
            }
            try {
                this.f31039hKqkFVOX.loadRtbNativeAd(new MediationNativeAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM, zzbltVar), new zzbxk(this, zzbwvVar, zzbviVar));
            } catch (Throwable th2) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render native ad.", th2);
                zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th2, "adapter.loadRtbNativeAd");
                throw new RemoteException();
            }
        }
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final /* synthetic */ void m31960XoBRSAaYbLdHgw(MediationAppOpenAd mediationAppOpenAd) {
        this.f31036RSAaY = mediationAppOpenAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public final boolean mo31943sNJMlC(IObjectWrapper iObjectWrapper) {
        MediationAppOpenAd mediationAppOpenAd = this.f31036RSAaY;
        if (mediationAppOpenAd == null) {
            return false;
        }
        try {
            mediationAppOpenAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.showRtbAppOpenAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ */
    public final void mo31944ixm(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwp zzbwpVar, zzbvi zzbviVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbBannerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX), this.f31038LdHgwGPDjtfZsNJM), new zzbxg(this, zzbwpVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render banner ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbBannerAd");
            throw new RemoteException();
        }
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final Bundle m31961QTnpuWeUzyhK(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.f24157eUzyhK;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.f31039hKqkFVOX.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final com.google.android.gms.ads.internal.client.zzea mo31945jtfZsNJMlC() {
        MediationExtrasReceiver mediationExtrasReceiver = this.f31039hKqkFVOX;
        if (mediationExtrasReceiver instanceof com.google.android.gms.ads.mediation.zza) {
            try {
                return ((com.google.android.gms.ads.mediation.zza) mediationExtrasReceiver).getVideoController();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final zzbxq mo31946oBRSAaY() {
        return zzbxq.m31963x30d4d93a(this.f31039hKqkFVOX.getSDKVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR */
    public final void mo31947oBR(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwp zzbwpVar, zzbvi zzbviVar, com.google.android.gms.ads.internal.client.zzr zzrVar) throws RemoteException {
        try {
            zzbxh zzbxhVar = new zzbxh(this, zzbwpVar, zzbviVar);
            RtbAdapter rtbAdapter = this.f31039hKqkFVOX;
            m31956EcrQTnpuWeUzy(str2);
            m31961QTnpuWeUzyhK(zzmVar);
            m31957wGPDjtfZ(zzmVar);
            Location location = zzmVar.f24163Cixm;
            m31958WeUzyhKqkFVO(str2, zzmVar);
            com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, zzrVar.f24205hKqkFVOX);
            zzbxhVar.mo27438zyhKqkFVOX(new AdError(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render interscroller ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbInterscrollerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㵈B㬋í㫪ü㛓ÎᾸÔገýႬRᖥS㑚A㣖Ñ㽈a㯫êᾔãᘳæᄕYᆮÐ㼎b */
    public final void mo31948BRSAaYb(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwy zzbwyVar, zzbvi zzbviVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM), new zzbxn(this, zzbwyVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render rewarded interstitial ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbRewardedInterstitialAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final boolean mo31949fZsNJMl(IObjectWrapper iObjectWrapper) {
        MediationInterstitialAd mediationInterstitialAd = this.f31037EcrQTnpuWeUz;
        if (mediationInterstitialAd == null) {
            return false;
        }
        try {
            mediationInterstitialAd.showAd((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.showRtbInterstitialAd");
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxb
    /* JADX INFO: renamed from: 㿩ÓᶰL㧥d㦎Hⱝìⴋg㞩wᒇáↆG㓝PᢃDᕞjᘧÇ㔯tᝑâᗜÛᡣfㄆÁ㔾àᦆZᢡèᾤÙᗖsぞNそJ㞐Àḫð */
    public final void mo31950LdHgwGPDjtfZsNJ(String str, String str2, com.google.android.gms.ads.internal.client.zzm zzmVar, IObjectWrapper iObjectWrapper, zzbwm zzbwmVar, zzbvi zzbviVar) throws RemoteException {
        try {
            this.f31039hKqkFVOX.loadRtbAppOpenAd(new MediationAppOpenAdConfiguration((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), str, m31956EcrQTnpuWeUzy(str2), m31961QTnpuWeUzyhK(zzmVar), m31957wGPDjtfZ(zzmVar), zzmVar.f24163Cixm, zzmVar.f24156zyhKqkFVO, zzmVar.f24150zyhKq, m31958WeUzyhKqkFVO(str2, zzmVar), this.f31038LdHgwGPDjtfZsNJM), new zzbxl(this, zzbwmVar, zzbviVar));
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Adapter failed to render app open ad.", th);
            zzbuz.m31773zyhKqkFVOX(iObjectWrapper, th, "adapter.loadRtbAppOpenAd");
            throw new RemoteException();
        }
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ void m31962gwGPDjtfZsNJMl(MediationInterstitialAd mediationInterstitialAd) {
        this.f31037EcrQTnpuWeUz = mediationInterstitialAd;
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public static final String m31958WeUzyhKqkFVO(String str, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            return new JSONObject(str).getString(UnvuQm.sILvaU);
        } catch (JSONException unused) {
            return zzmVar.f24161YbLdHgwGPDjtfZsN;
        }
    }
}
