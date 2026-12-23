package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefs {

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final Pattern f37231zyhKqkFVOX = Pattern.compile("\\?");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f37232EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Object f37233DjtfZs = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfky f37234RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzfsc f37235fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzcbl f37236EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzdzg f37237lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Bundle f37238RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public String f37239qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VersionInfoParcel f37240ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzfqg f37241puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcnj f37242zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzdfv f37243YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public List f37244zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ScheduledExecutorService f37245jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f37246qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Executor f37247oBRSAaY;

    public zzefs(zzcnj zzcnjVar, Context context, VersionInfoParcel versionInfoParcel, zzfky zzfkyVar, Executor executor, String str, zzfqg zzfqgVar, zzdzg zzdzgVar, zzcbl zzcblVar, zzein zzeinVar, ScheduledExecutorService scheduledExecutorService, zzfsc zzfscVar, zzdfv zzdfvVar) {
        this.f37242zyhKqkFVOX = zzcnjVar;
        this.f37232EcrQTnpuWeUzy = context;
        this.f37240ixm = versionInfoParcel;
        this.f37234RSAaYb = zzfkyVar;
        this.f37247oBRSAaY = executor;
        this.f37246qkFVOXoBRSAaY = str;
        this.f37241puWeUzyhK = zzfqgVar;
        zzcnjVar.mo32885ixm();
        this.f37237lCixm = zzdzgVar;
        this.f37236EcrQTnpuWeU = zzcblVar;
        this.f37245jtfZsNJMlC = scheduledExecutorService;
        this.f37235fZsNJMl = zzfscVar;
        this.f37243YbLdHgwGPDjtfZsN = zzdfvVar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String m34719fZsNJMl(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34720EcrQTnpuWeUzy(zzbty zzbtyVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29862x1804d471)).booleanValue()) {
            this.f37237lCixm.m34422jtfZsNJMlC(zzdyu.SCAR_PRELOADER_PROCESSING_DONE.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        return zzbtyVar.mo31749EcrQTnpuWeUzy(jSONObject);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String m34722lCixm(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && AppLovinMediationProvider.UNKNOWN.equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.f37246qkFVOXoBRSAaY));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
            return str;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34723ixm(JSONObject jSONObject) {
        zzfkn zzfknVar = new zzfkn(this.f37234RSAaYb);
        String string = jSONObject.toString();
        return zzhbw.m37807zyhKqkFVOX(new zzfkq(zzfknVar, zzfkp.m35611zyhKqkFVOX(new StringReader(string), this.f37238RSAaYbLdHgwGP)));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m34724puWeUzyhK(zzdyu zzdyuVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29649PDjtfZsNJM)).booleanValue()) {
            this.f37237lCixm.m34422jtfZsNJMlC(zzdyuVar.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x022e A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:21:0x007c, B:23:0x009a, B:25:0x00a2, B:27:0x00af, B:29:0x00c9, B:33:0x00f9, B:36:0x0105, B:38:0x010d, B:40:0x0113, B:44:0x011c, B:53:0x0154, B:47:0x0130, B:52:0x013f, B:55:0x0159, B:32:0x00e3, B:56:0x016d, B:63:0x018a, B:66:0x0192, B:70:0x01b4, B:72:0x01c9, B:76:0x01ea, B:78:0x01ff, B:81:0x0213, B:83:0x0219, B:84:0x0226, B:86:0x0228, B:89:0x0231, B:88:0x022e, B:77:0x01f4, B:73:0x01dc, B:69:0x01a0, B:60:0x017a, B:61:0x017f), top: B:112:0x007c, inners: #1, #3 }] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34725zyhKqkFVOX() {
        String strOptString;
        int i;
        List listAsList;
        String string;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29862x1804d471)).booleanValue()) {
            this.f37238RSAaYbLdHgwGP = this.f37234RSAaYb.f39450ixm;
            this.f37237lCixm.m34422jtfZsNJMlC(zzdyu.SCAR_PRELOADER_READY.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        String strM35744EcrQTnpuWeUzy = this.f37234RSAaYb.f39441RSAaYb.f24168ixm;
        if (!TextUtils.isEmpty(strM35744EcrQTnpuWeUzy)) {
            String strM34719fZsNJMl = m34719fZsNJMl(strM35744EcrQTnpuWeUzy);
            zzbih zzbihVar = zzbiq.f29502BRSAaYbL;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && strM34719fZsNJMl.isEmpty()) {
                int iLastIndexOf = strM35744EcrQTnpuWeUzy.lastIndexOf("&request_id=");
                strM34719fZsNJMl = iLastIndexOf != -1 ? strM35744EcrQTnpuWeUzy.substring(iLastIndexOf + 12) : "";
            }
            if (TextUtils.isEmpty(strM34719fZsNJMl)) {
                return zzhbw.m37805ixm(new zzeph(15, "Invalid ad string."));
            }
            synchronized (this.f37233DjtfZs) {
                try {
                    com.google.android.gms.ads.nonagon.signalgeneration.zzq zzqVarMo32876RSAaY = this.f37242zyhKqkFVOX.mo32876RSAaY();
                    zzdzg zzdzgVar = this.f37237lCixm;
                    String strM27712EcrQTnpuWeUzy = zzqVarMo32876RSAaY.m27712EcrQTnpuWeUzy(strM34719fZsNJMl, zzdzgVar);
                    String str = null;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && !TextUtils.isEmpty(strM27712EcrQTnpuWeUzy)) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strM27712EcrQTnpuWeUzy).optJSONObject("extras");
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("query_info_type", "");
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29694m)).booleanValue()) {
                                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30236RSAaY)).split(","));
                                } else {
                                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30284ixm)).split(","));
                                }
                                if (listAsList.contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27727EcrQTnpuWeUzy(strOptString2))) {
                                    int iLastIndexOf2 = strM35744EcrQTnpuWeUzy.lastIndexOf("&");
                                    String strSubstring = iLastIndexOf2 != -1 ? strM35744EcrQTnpuWeUzy.substring(0, iLastIndexOf2) : null;
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        try {
                                            byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                            byte[] bytes = strM34719fZsNJMl.getBytes(StandardCharsets.UTF_8);
                                            if (TextUtils.isEmpty(strM27712EcrQTnpuWeUzy)) {
                                                string = null;
                                            } else {
                                                try {
                                                    string = new JSONObject(strM27712EcrQTnpuWeUzy).getString("arek");
                                                } catch (JSONException e) {
                                                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to get key from QueryJSONMap".concat(e.toString()));
                                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CryptoUtils.getKeyFromQueryJsonMap");
                                                    string = null;
                                                }
                                            }
                                            strM35744EcrQTnpuWeUzy = zzflo.m35744EcrQTnpuWeUzy(bArrDecode, bytes, string, zzdzgVar);
                                        } catch (IllegalArgumentException e2) {
                                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to decode the adResponse. ".concat(e2.toString()));
                                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e2, "PreloadedLoader.decryptAdResponseIfNecessary");
                                        }
                                    }
                                }
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    if (TextUtils.isEmpty(strM35744EcrQTnpuWeUzy)) {
                        strOptString = "";
                    } else {
                        try {
                            strOptString = new JSONObject(strM35744EcrQTnpuWeUzy).optString("render_id", "");
                        } catch (JSONException unused2) {
                            strOptString = "";
                        }
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        i = 0;
                    } else {
                        String str2 = "";
                        try {
                            str2 = new String(Base64.decode(strOptString, 0), StandardCharsets.UTF_8);
                        } catch (IllegalArgumentException e3) {
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(strOptString)));
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e3, "PreloadedLoader.decodeRenderId");
                        }
                        List listM37404oBRSAaY = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy(':')).m37404oBRSAaY(str2);
                        if (listM37404oBRSAaY.size() == 2) {
                            str = (String) listM37404oBRSAaY.get(0);
                            i = Integer.parseInt((String) listM37404oBRSAaY.get(1));
                        } else {
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(strOptString)));
                            i = 0;
                        }
                    }
                    Pair pair = str != null ? new Pair(str, Integer.valueOf(i)) : new Pair("", 0);
                    String str3 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (TextUtils.isEmpty(str3) || iIntValue <= 0) {
                        zzqVarMo32876RSAaY.m27716ixm(strM34719fZsNJMl);
                    } else {
                        if (zzqVarMo32876RSAaY.m27713RSAaYb(strM34719fZsNJMl, str3)) {
                            return zzhbw.m37805ixm(new zzeph(10, "The ad has already been shown."));
                        }
                        if (!zzqVarMo32876RSAaY.m27722oBRSAaY(strM34719fZsNJMl, str3, iIntValue)) {
                            zzqVarMo32876RSAaY.m27716ixm(strM34719fZsNJMl);
                        }
                    }
                    if (!TextUtils.isEmpty(strM27712EcrQTnpuWeUzy)) {
                        return m34727qkFVOXoBRSAaY(strM35744EcrQTnpuWeUzy, m34722lCixm(strM27712EcrQTnpuWeUzy));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.google.android.gms.ads.internal.client.zzc zzcVar = this.f37234RSAaYb.f39441RSAaYb.f24162sNJMlCixm;
        if (zzcVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30014XoBRSAaYbLdHgw)).booleanValue()) {
                String str4 = zzcVar.f24031hKqkFVOX;
                String str5 = zzcVar.f24030EcrQTnpuWeUz;
                String strM34719fZsNJMl2 = m34719fZsNJMl(str4);
                String strM34719fZsNJMl3 = m34719fZsNJMl(str5);
                if (TextUtils.isEmpty(strM34719fZsNJMl3) || !strM34719fZsNJMl2.equals(strM34719fZsNJMl3)) {
                    this.f37237lCixm.m34419ixm().put("ridmm", "true");
                } else {
                    this.f37242zyhKqkFVOX.mo32876RSAaY().m27716ixm(strM34719fZsNJMl2);
                    this.f37237lCixm.m34419ixm().put("request_id", strM34719fZsNJMl2);
                }
            }
            return m34727qkFVOXoBRSAaY(zzcVar.f24031hKqkFVOX, m34722lCixm(zzcVar.f24030EcrQTnpuWeUz));
        }
        return zzhbw.m37805ixm(new zzeph(14, "Mismatch request IDs."));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ zzdfv m34726jtfZsNJMlC() {
        return this.f37243YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34727qkFVOXoBRSAaY(String str, final String str2) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX;
        String str3;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return zzhbw.m37805ixm(new zzeph(15, "Invalid ad string."));
        }
        Context context = this.f37232EcrQTnpuWeUzy;
        zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(context, 11);
        zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
        zzbui zzbuiVarM31752EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27415xm().m31752EcrQTnpuWeUzy(context, this.f37240ixm, this.f37242zyhKqkFVOX.mo32879ZsNJMlCixm());
        zzbuc zzbucVar = zzbuf.f30922zyhKqkFVOX;
        final zzbty zzbtyVarM31759zyhKqkFVOX = zzbuiVarM31752EcrQTnpuWeUzy.m31759zyhKqkFVOX("google.afma.response.normalize", zzbucVar, zzbucVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30154Cixm)).booleanValue()) {
            try {
                str3 = str;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    this.f37239qkFVOXoB = jSONObject.optString("fetch_url", "");
                    this.f37244zyhKq = com.google.android.gms.ads.internal.util.zzbp.m27154zyhKqkFVOX(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Invalid ad response.");
                }
            } catch (JSONException unused2) {
                str3 = str;
            }
            String string = this.f37239qkFVOXoB;
            final List list = this.f37244zyhKq;
            if (TextUtils.isEmpty(string)) {
                interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(str3);
                this.f37237lCixm.m34417RSAaYb("sst", "1");
            } else {
                this.f37237lCixm.m34417RSAaYb("sst", "2");
                String str5 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30000kFVOXoB);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30300kFVOXoBRSAa)).booleanValue()) {
                    List listM37404oBRSAaY = zzgty.m37398EcrQTnpuWeUzy(f37231zyhKqkFVOX).m37404oBRSAaY(string);
                    if (listM37404oBRSAaY.size() < 2) {
                        interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37805ixm(new zzeph(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listM37404oBRSAaY.get(1);
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final zzeik zzeikVar = new zzeik(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                        interfaceFutureC0647g3M37807zyhKqkFVOX = (zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37800lCixm(zzhbo.m37791LdHgwGPDjtfZsNJM(zzcfr.f31541zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzefp
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.f37227zyhKqkFVOX.m34721RSAaYb(zzeikVar);
                            }
                        })), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30335sNJMlCixm)).intValue(), TimeUnit.MILLISECONDS, this.f37245jtfZsNJMlC), Exception.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefq
                            @Override // com.google.android.gms.internal.ads.zzhbe
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                return this.f37229zyhKqkFVOX.m34728oBRSAaY(list, (Exception) obj);
                            }
                        }, this.f37247oBRSAaY);
                    }
                } else {
                    final zzeik zzeikVar2 = new zzeik(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                    interfaceFutureC0647g3M37807zyhKqkFVOX = (zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37800lCixm(zzhbo.m37791LdHgwGPDjtfZsNJM(zzcfr.f31541zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzefp
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.f37227zyhKqkFVOX.m34721RSAaYb(zzeikVar2);
                        }
                    })), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30335sNJMlCixm)).intValue(), TimeUnit.MILLISECONDS, this.f37245jtfZsNJMlC), Exception.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefq
                        @Override // com.google.android.gms.internal.ads.zzhbe
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                        public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                            return this.f37229zyhKqkFVOX.m34728oBRSAaY(list, (Exception) obj);
                        }
                    }, this.f37247oBRSAaY);
                }
            }
        } else {
            interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(str);
            this.f37237lCixm.m34417RSAaYb("sst", "1");
        }
        zzhbe zzhbeVar = new zzhbe(this) { // from class: com.google.android.gms.internal.ads.zzefr
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) throws JSONException {
                String str6 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str7 = str2;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put("body", str6);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str7));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return zzhbw.m37807zyhKqkFVOX(jSONObject2);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            }
        };
        Executor executor = this.f37247oBRSAaY;
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(zzhbw.m37798fZsNJMl(zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M37807zyhKqkFVOX, zzhbeVar, executor), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefn
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37224zyhKqkFVOX.m34720EcrQTnpuWeUzy(zzbtyVarM31759zyhKqkFVOX, (JSONObject) obj);
            }
        }, executor), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefo
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37225zyhKqkFVOX.m34723ixm((JSONObject) obj);
            }
        }, executor);
        zzfqf.m35982RSAaYb(interfaceFutureC0647g3M37798fZsNJMl, this.f37241puWeUzyhK, zzfpwVarM21584zyhKqkFVOX);
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M37798fZsNJMl, new zzefm(this), zzcfr.f31540puWeUzyhK);
        return interfaceFutureC0647g3M37798fZsNJMl;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ String m34721RSAaYb(zzeik zzeikVar) throws zzeph {
        m34724puWeUzyhK(zzdyu.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i = 0;
        int i2 = -1;
        while (true) {
            try {
                if (i >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29789AaYbLdHgw)).intValue()) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 40);
                    sb.append("Received HTTP error code from ad server:");
                    sb.append(i2);
                    throw new zzeph(1, sb.toString());
                }
                zzeil zzeilVarM34800zyhKqkFVOX = new zzeim(this.f37232EcrQTnpuWeUzy, this.f37240ixm.f24340hKqkFVOX, this.f37236EcrQTnpuWeU, Binder.getCallingUid(), null).mo33448RSAaYb(zzeikVar);
                int i3 = zzeilVarM34800zyhKqkFVOX.f37390zyhKqkFVOX;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29649PDjtfZsNJM)).booleanValue()) {
                    this.f37237lCixm.m34417RSAaYb(GbCuehJmsKna.QIKkFXkg, String.valueOf(i));
                }
                if (i3 == 200) {
                    m34724puWeUzyhK(zzdyu.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return zzeilVarM34800zyhKqkFVOX.f37389ixm;
                }
                i++;
                i2 = i3;
            } catch (Exception e) {
                throw new zzeph(1, e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34728oBRSAaY(List list, Exception exc) {
        zzeph zzephVar;
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(exc, GTuSOo.YWtZdHDMj);
        if (exc instanceof TimeoutException) {
            zzephVar = new zzeph(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzeph) {
            zzephVar = (zzeph) exc;
        } else {
            zzephVar = new zzeph(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = zzephVar.getMessage() == null ? "" : zzephVar.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List listM37404oBRSAaY = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy(':')).m37404oBRSAaY(message);
                    if (listM37404oBRSAaY.size() == 2) {
                        message = (String) listM37404oBRSAaY.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzfry.m36116RSAaYb(zzfry.m36116RSAaYb((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            this.f37235fZsNJMl.m36128zyhKqkFVOX(arrayList, null);
        }
        return zzhbw.m37805ixm(zzephVar);
    }
}
