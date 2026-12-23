package com.google.android.gms.internal.ads;

import com.applovin.mediation.AppLovinUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdxh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public JSONObject f36640EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f36641RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f36642ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f36643zyhKqkFVOX = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicBoolean f36644jtfZsNJMlC = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public JSONObject f36645oBRSAaY;

    public zzdxh(Executor executor) {
        this.f36642ixm = executor;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final JSONObject m34348EcrQTnpuWeUzy(String str, String str2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29692x7af84746)).booleanValue() || str == null || str2 == null) {
            return null;
        }
        if (!this.f36641RSAaYb) {
            m34353jtfZsNJMlC();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30160npuWeUzyh)).booleanValue()) {
                m34354qkFVOXoBRSAaY();
            }
        }
        Map map = (Map) this.f36643zyhKqkFVOX.get(str2);
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) map.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        String strM34358zyhKqkFVOX = zzdxj.m34358zyhKqkFVOX(this.f36645oBRSAaY, str, str2);
        if (strM34358zyhKqkFVOX != null) {
            return (JSONObject) map.get(strM34358zyhKqkFVOX);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final JSONObject m34350ixm() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30112puWeUzyhKq)).booleanValue()) {
            return this.f36640EcrQTnpuWeUzy;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized void m34353jtfZsNJMlC() {
        JSONObject jSONObjectM32259qkFVOXoBRSAaY;
        Map map;
        try {
            this.f36641RSAaYb = true;
            zzcey zzceyVarMo27244YbLdHgwGPDjtfZsN = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN();
            if (zzceyVarMo27244YbLdHgwGPDjtfZsN != null && (jSONObjectM32259qkFVOXoBRSAaY = zzceyVarMo27244YbLdHgwGPDjtfZsN.m32259qkFVOXoBRSAaY()) != null) {
                this.f36640EcrQTnpuWeUzy = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30112puWeUzyhKq)).booleanValue() ? jSONObjectM32259qkFVOXoBRSAaY.optJSONObject("common_settings") : null;
                this.f36645oBRSAaY = jSONObjectM32259qkFVOXoBRSAaY.optJSONObject("ad_unit_patterns");
                JSONArray jSONArrayOptJSONArray = jSONObjectM32259qkFVOXoBRSAaY.optJSONArray("ad_unit_id_settings");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID);
                            String strOptString2 = jSONObjectOptJSONObject.optString("format");
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("request_signals");
                            if (strOptString != null && jSONObjectOptJSONObject2 != null && strOptString2 != null) {
                                Map map2 = this.f36643zyhKqkFVOX;
                                if (map2.containsKey(strOptString2)) {
                                    map = (Map) map2.get(strOptString2);
                                } else {
                                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                    map2.put(strOptString2, concurrentHashMap);
                                    map = concurrentHashMap;
                                }
                                map.put(strOptString, jSONObjectOptJSONObject2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34352zyhKqkFVOX() {
        m34354qkFVOXoBRSAaY();
        this.f36642ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36639hKqkFVOX.m34349RSAaYb();
            }
        });
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m34354qkFVOXoBRSAaY() {
        if (this.f36644jtfZsNJMlC.getAndSet(true)) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27214sNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxe
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36637hKqkFVOX.m34355oBRSAaY();
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m34355oBRSAaY() {
        this.f36642ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36638hKqkFVOX.m34353jtfZsNJMlC();
            }
        });
    }
}
