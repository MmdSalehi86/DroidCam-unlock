package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcey {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f31464RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f31465fZsNJMl;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f31468puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f31470jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public JSONObject f31471qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f31472oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f31469zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f31463EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f31467ixm = new HashMap();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final List f31466lCixm = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m32248EcrQTnpuWeUzy() {
        return this.f31470jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m32249DjtfZs() {
        if (!TextUtils.isEmpty(this.f31472oBRSAaY) && this.f31471qkFVOXoBRSAaY != null) {
            long jM32253qkFVOXoB = m32253qkFVOXoB();
            long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            if (jM32253qkFVOXoB >= 0) {
                long j = this.f31470jtfZsNJMlC;
                if (j > jMo28736zyhKqkFVOX || TimeUnit.MILLISECONDS.toSeconds(jMo28736zyhKqkFVOX - j) > jM32253qkFVOXoB) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m32250RSAaYb() {
        return this.f31472oBRSAaY;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m32251fZsNJMl() {
        zzdzl zzdzlVarM32290hKqkFVOX;
        if (m32249DjtfZs()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29664ZsNJMlCixm)).booleanValue() && (zzdzlVarM32290hKqkFVOX = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32290hKqkFVOX()) != null) {
            zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVarM32290hKqkFVOX.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "cld_reset");
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("cld_lut_ms", String.valueOf(this.f31470jtfZsNJMlC));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("cld_ttl_sec", String.valueOf(m32253qkFVOXoB()));
            zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
        }
        this.f31469zyhKqkFVOX.clear();
        this.f31463EcrQTnpuWeUzy.clear();
        this.f31467ixm.clear();
        this.f31464RSAaYb = "";
        this.f31472oBRSAaY = "";
        this.f31471qkFVOXoBRSAaY = null;
        this.f31468puWeUzyhK = false;
        this.f31466lCixm.clear();
        this.f31465fZsNJMl = false;
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m32252lCixm() {
        return this.f31465fZsNJMl;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m32253qkFVOXoB() {
        zzbih zzbihVar = zzbiq.f30249EcrQTnpuWeUzy;
        return (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30328RSAaYbLdHgw)).booleanValue() || TextUtils.isEmpty(this.f31472oBRSAaY)) ? ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).longValue() : this.f31471qkFVOXoBRSAaY.optLong("cache_ttl_sec", ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).longValue());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m32254ixm() {
        return this.f31468puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final List m32255puWeUzyhK() {
        return this.f31466lCixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32256zyhKqkFVOX(long j) {
        this.f31470jtfZsNJMlC = j;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m32257YbLdHgwGPDjtfZsN() {
        if (TextUtils.isEmpty(this.f31472oBRSAaY) || this.f31471qkFVOXoBRSAaY == null) {
            return 3;
        }
        return m32249DjtfZs() ? 1 : 2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map m32258jtfZsNJMlC() {
        return this.f31467ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final JSONObject m32259qkFVOXoBRSAaY() {
        return this.f31471qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m32260oBRSAaY() {
        return this.f31464RSAaYb;
    }

    public zzcey(String str, long j) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        this.f31464RSAaYb = "";
        this.f31468puWeUzyhK = false;
        this.f31465fZsNJMl = false;
        this.f31472oBRSAaY = str;
        this.f31470jtfZsNJMlC = j;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.f31471qkFVOXoBRSAaY = new JSONObject(str);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30150fZsNJMlCixm)).booleanValue() && m32251fZsNJMl()) {
                    return;
                }
                if (this.f31471qkFVOXoBRSAaY.optInt("status", -1) != 1) {
                    this.f31468puWeUzyhK = false;
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("App settings could not be fetched successfully.");
                    return;
                }
                this.f31468puWeUzyhK = true;
                this.f31464RSAaYb = this.f31471qkFVOXoBRSAaY.optString(Rmgpdv.tKKfsAdRzTZbYbR);
                JSONArray jSONArrayOptJSONArray2 = this.f31471qkFVOXoBRSAaY.optJSONArray("ad_unit_id_settings");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString = jSONObject.optString("format");
                        String strOptString2 = jSONObject.optString(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID);
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            if ("interstitial".equalsIgnoreCase(strOptString)) {
                                this.f31463EcrQTnpuWeUzy.add(strOptString2);
                            } else if (("rewarded".equalsIgnoreCase(strOptString) || "rewarded_interstitial".equals(strOptString)) && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("mediation_config")) != null) {
                                this.f31467ixm.put(strOptString2, new zzbuw(jSONObjectOptJSONObject3));
                            }
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray3 = this.f31471qkFVOXoBRSAaY.optJSONArray("persistable_banner_ad_unit_ids");
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        this.f31469zyhKqkFVOX.add(jSONArrayOptJSONArray3.optString(i3));
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29894RSAaY)).booleanValue() && (jSONObjectOptJSONObject2 = this.f31471qkFVOXoBRSAaY.optJSONObject("common_settings")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("loeid")) != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                        this.f31466lCixm.add(jSONArrayOptJSONArray.get(i4).toString());
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30298qkFVOXoBRSA)).booleanValue() && (jSONObjectOptJSONObject = this.f31471qkFVOXoBRSAaY.optJSONObject("common_settings")) != null) {
                    this.f31465fZsNJMl = jSONObjectOptJSONObject.optBoolean("is_prefetching_enabled", false);
                }
            } catch (JSONException e) {
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Exception occurred while processing app setting json", e);
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AppSettings.parseAppSettingsJson");
            }
        }
    }
}
