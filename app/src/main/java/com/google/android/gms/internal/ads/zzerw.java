package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerw {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Executor f38165jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public JSONObject f38166qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f38164zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f38161EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f38163ixm = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f38162RSAaYb = new HashMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f38167oBRSAaY = new HashMap();

    public zzerw(Executor executor) {
        this.f38165jtfZsNJMlC = executor;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final Bundle m35089EcrQTnpuWeU(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized Map m35090EcrQTnpuWeUzy() {
        if (TextUtils.isEmpty(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32250RSAaYb())) {
            return zzgwp.m37575zyhKqkFVOX();
        }
        return zzgwp.m37574ixm(this.f38161EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized void m35091DjtfZs() {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectM32259qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32259qkFVOXoBRSAaY();
            if (jSONObjectM32259qkFVOXoBRSAaY != null) {
                try {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectM32259qkFVOXoBRSAaY.optJSONArray("ad_unit_id_settings");
                    this.f38166qkFVOXoBRSAaY = jSONObjectM32259qkFVOXoBRSAaY.optJSONObject("ad_unit_patterns");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i);
                            String lowerCase = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30270bLdHgwGPDjtf)).booleanValue() ? jSONObject.optString(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, "").toLowerCase(Locale.ROOT) : jSONObject.optString(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, "");
                            String strOptString = jSONObject.optString("format", "");
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mediation_config");
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ad_networks")) != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    arrayList.addAll(m35096qkFVOXoB(jSONArrayOptJSONArray.getJSONObject(i2), strOptString));
                                }
                            }
                            m35101zyhKq(strOptString, lowerCase, arrayList);
                        }
                    }
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Malformed config loading JSON.", e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized Map m35092RSAaYb(String str, String str2) {
        HashMap map;
        try {
            Map mapM35097ixm = m35097ixm(str, str2);
            zzgwp zzgwpVarM35095RSAaYbLdHgwGP = m35095RSAaYbLdHgwGP(str2);
            map = new HashMap();
            for (Map.Entry entry : mapM35097ixm.entrySet()) {
                String str3 = (String) entry.getKey();
                if (zzgwpVarM35095RSAaYbLdHgwGP.containsKey(str3)) {
                    zzesa zzesaVar = (zzesa) zzgwpVarM35095RSAaYbLdHgwGP.get(str3);
                    List list = (List) entry.getValue();
                    map.put(str3, new zzesa(str3, zzesaVar.f38180EcrQTnpuWeUzy, zzesaVar.f38182ixm, zzesaVar.f38181RSAaYb, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                }
            }
            zzgza it = zzgwpVarM35095RSAaYbLdHgwGP.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                String str4 = (String) entry2.getKey();
                if (!map.containsKey(str4) && ((zzesa) entry2.getValue()).f38181RSAaYb) {
                    map.put(str4, (zzesa) entry2.getValue());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return map;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized void m35093fZsNJMl() {
        JSONObject jSONObjectM32259qkFVOXoBRSAaY;
        if (!((Boolean) zzbkw.f30587jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30115xd714511d)).booleanValue() && (jSONObjectM32259qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32259qkFVOXoBRSAaY()) != null) {
                try {
                    JSONArray jSONArray = jSONObjectM32259qkFVOXoBRSAaY.getJSONArray("signal_adapters");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        Bundle bundleM35089EcrQTnpuWeU = m35089EcrQTnpuWeU(jSONObject.optJSONObject("data"));
                        String strOptString = jSONObject.optString("adapter_class_name");
                        boolean zOptBoolean = jSONObject.optBoolean("render", false);
                        boolean zOptBoolean2 = jSONObject.optBoolean("collect_signals", false);
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.f38161EcrQTnpuWeUzy.put(strOptString, new zzesa(strOptString, zOptBoolean2, zOptBoolean, true, bundleM35089EcrQTnpuWeU));
                        }
                    }
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Malformed config loading JSON.", e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized void m35103qkFVOXoBRSAaY() {
        this.f38161EcrQTnpuWeUzy.clear();
        this.f38164zyhKqkFVOX.clear();
        this.f38167oBRSAaY.clear();
        this.f38162RSAaYb.clear();
        m35091DjtfZs();
        m35093fZsNJMl();
        m35100YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final synchronized zzgwp m35095RSAaYbLdHgwGP(String str) {
        HashMap map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32250RSAaYb())) {
                boolean zMatches = Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30127PDjtfZ), str);
                boolean zMatches2 = Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30156bLdHgwGPDjtf), str);
                if (zMatches) {
                    map = new HashMap(this.f38167oBRSAaY);
                } else if (zMatches2) {
                    map = new HashMap(this.f38162RSAaYb);
                }
                return zzgwp.m37574ixm(map);
            }
            return zzgwp.m37575zyhKqkFVOX();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized List m35096qkFVOXoB(JSONObject jSONObject, String str) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle bundleM35089EcrQTnpuWeU = m35089EcrQTnpuWeU(jSONObject.optJSONObject("data"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i, "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList2.add(strOptString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str2 = (String) arrayList2.get(i2);
                        m35104oBRSAaY(str2);
                        if (((zzery) this.f38164zyhKqkFVOX.get(str2)) != null) {
                            arrayList.add(new zzery(str2, str, bundleM35089EcrQTnpuWeU));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized Map m35097ixm(String str, String str2) {
        Map map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32250RSAaYb()) && (map = (Map) this.f38163ixm.get(str)) != null) {
                List<zzery> list = (List) map.get(str2);
                if (list == null) {
                    String strM34358zyhKqkFVOX = zzdxj.m34358zyhKqkFVOX(this.f38166qkFVOXoBRSAaY, str2, str);
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30270bLdHgwGPDjtf)).booleanValue()) {
                        strM34358zyhKqkFVOX = strM34358zyhKqkFVOX.toLowerCase(Locale.ROOT);
                    }
                    list = (List) map.get(strM34358zyhKqkFVOX);
                }
                if (list != null) {
                    HashMap map2 = new HashMap();
                    for (zzery zzeryVar : list) {
                        String str3 = zzeryVar.f38169zyhKqkFVOX;
                        if (!map2.containsKey(str3)) {
                            map2.put(str3, new ArrayList());
                        }
                        ((List) map2.get(str3)).add(zzeryVar.f38168EcrQTnpuWeUzy);
                    }
                    return zzgwp.m37574ixm(map2);
                }
            }
            return zzgwp.m37575zyhKqkFVOX();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35099zyhKqkFVOX() {
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27214sNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzerv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f38160hKqkFVOX.m35102jtfZsNJMlC();
            }
        });
        this.f38165jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzert
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f38158hKqkFVOX.m35103qkFVOXoBRSAaY();
            }
        });
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized void m35100YbLdHgwGPDjtfZsN() {
        JSONObject jSONObjectM32259qkFVOXoBRSAaY;
        try {
            if (!((Boolean) zzbkw.f30583EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30037XoB)).booleanValue() && (jSONObjectM32259qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32259qkFVOXoBRSAaY()) != null) {
                    try {
                        JSONArray jSONArray = jSONObjectM32259qkFVOXoBRSAaY.getJSONArray("adapter_settings");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject.optString("adapter_class_name");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                    boolean zOptBoolean = jSONObject2.optBoolean("enable_rendering", false);
                                    boolean zOptBoolean2 = jSONObject2.optBoolean("collect_secure_signals", false);
                                    boolean zOptBoolean3 = jSONObject2.optBoolean("collect_secure_signals_on_full_app", false);
                                    String strOptString2 = jSONObject2.optString("platform");
                                    zzesa zzesaVar = new zzesa(strOptString, zOptBoolean2, zOptBoolean, zOptBoolean3, new Bundle());
                                    if (strOptString2.equals("ADMOB")) {
                                        this.f38162RSAaYb.put(strOptString, zzesaVar);
                                    } else if (strOptString2.equals("AD_MANAGER")) {
                                        this.f38167oBRSAaY.put(strOptString, zzesaVar);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Malformed config loading JSON.", e);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final synchronized void m35101zyhKq(String str, String str2, List list) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            Map map = this.f38163ixm;
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put(str, map2);
            List arrayList = (List) map2.get(str2);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.addAll(list);
            map2.put(str2, arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m35102jtfZsNJMlC() {
        this.f38165jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeru
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f38159hKqkFVOX.m35098puWeUzyhK();
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m35104oBRSAaY(String str) {
        if (!TextUtils.isEmpty(str)) {
            Map map = this.f38164zyhKqkFVOX;
            if (!map.containsKey(str)) {
                map.put(str, new zzery(str, "", new Bundle()));
            }
        }
    }
}
