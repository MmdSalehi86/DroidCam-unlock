package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zzfvy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzfxa f40124EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f40125RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f40126ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f40127zyhKqkFVOX;

    public zzfvy(String str) {
        m36410EcrQTnpuWeU();
        this.f40127zyhKqkFVOX = str;
        this.f40124EcrQTnpuWeUzy = new zzfxa(null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo36406EcrQTnpuWeUzy() {
        this.f40124EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m36407DjtfZs(zzfuo zzfuoVar, zzfum zzfumVar, JSONObject jSONObject) {
        String strM36324puWeUzyhK = zzfuoVar.m36324puWeUzyhK();
        JSONObject jSONObject2 = new JSONObject();
        zzfwe.m36427ixm(jSONObject2, "environment", "app");
        zzfwe.m36427ixm(jSONObject2, "adSessionType", zzfumVar.m36316lCixm());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("; ");
        sb.append(str2);
        zzfwe.m36427ixm(jSONObject3, "deviceType", sb.toString());
        zzfwe.m36427ixm(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfwe.m36427ixm(jSONObject3, "os", "Android");
        zzfwe.m36427ixm(jSONObject2, "deviceInfo", jSONObject3);
        zzfwe.m36427ixm(jSONObject2, "deviceCategory", zzfwd.m36423EcrQTnpuWeUzy().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfwe.m36427ixm(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfwe.m36427ixm(jSONObject4, "partnerName", zzfumVar.m36317ixm().m36337EcrQTnpuWeUzy());
        zzfwe.m36427ixm(jSONObject4, "partnerVersion", zzfumVar.m36317ixm().m36338ixm());
        zzfwe.m36427ixm(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfwe.m36427ixm(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfwe.m36427ixm(jSONObject5, "appId", zzfvn.m36375zyhKqkFVOX().m36376EcrQTnpuWeUzy().getApplicationContext().getPackageName());
        zzfwe.m36427ixm(jSONObject2, "app", jSONObject5);
        if (zzfumVar.m36320qkFVOXoBRSAaY() != null) {
            zzfwe.m36427ixm(jSONObject2, "contentUrl", zzfumVar.m36320qkFVOXoBRSAaY());
        }
        if (zzfumVar.m36318puWeUzyhK() != null) {
            zzfwe.m36427ixm(jSONObject2, "customReferenceData", zzfumVar.m36318puWeUzyhK());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfumVar.m36315RSAaYb().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfvp.m36378zyhKqkFVOX().m36384ixm(m36408RSAaYb(), strM36324puWeUzyhK, jSONObject2, jSONObject6, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final WebView m36408RSAaYb() {
        return (WebView) this.f40124EcrQTnpuWeUzy.get();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m36409fZsNJMl(zzful zzfulVar) {
        zzfvp.m36378zyhKqkFVOX().m36380EcrQTnpuWeUzy(m36408RSAaYb(), this.f40127zyhKqkFVOX, zzfulVar.m36312EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m36410EcrQTnpuWeU() {
        this.f40126ixm = System.nanoTime();
        this.f40125RSAaYb = 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m36411lCixm(String str, long j) {
        if (j < this.f40126ixm || this.f40125RSAaYb == 3) {
            return;
        }
        this.f40125RSAaYb = 3;
        zzfvp.m36378zyhKqkFVOX().m36388oBRSAaY(m36408RSAaYb(), this.f40127zyhKqkFVOX, str);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m36412RSAaYbLdHgwGP(float f) {
        zzfvp.m36378zyhKqkFVOX().m36385puWeUzyhK(m36408RSAaYb(), this.f40127zyhKqkFVOX, f);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m36413qkFVOXoB() {
        zzfvp.m36378zyhKqkFVOX().m36381RSAaYb(m36408RSAaYb(), this.f40127zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36414ixm(WebView webView) {
        this.f40124EcrQTnpuWeUzy = new zzfxa(webView);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m36415puWeUzyhK(String str, long j) {
        if (j >= this.f40126ixm) {
            this.f40125RSAaYb = 2;
            zzfvp.m36378zyhKqkFVOX().m36388oBRSAaY(m36408RSAaYb(), this.f40127zyhKqkFVOX, str);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo36416zyhKqkFVOX() {
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo36417YbLdHgwGPDjtfZsN(zzfuo zzfuoVar, zzfum zzfumVar) {
        m36407DjtfZs(zzfuoVar, zzfumVar, null);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m36418zyhKq(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfwe.m36427ixm(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfvp.m36378zyhKqkFVOX().m36383lCixm(m36408RSAaYb(), jSONObject);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m36419jtfZsNJMlC(boolean z) {
        if (m36421oBRSAaY()) {
            zzfvp.m36378zyhKqkFVOX().m36386jtfZsNJMlC(m36408RSAaYb(), this.f40127zyhKqkFVOX, true != z ? "backgrounded" : "foregrounded");
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m36420qkFVOXoBRSAaY(boolean z) {
        if (m36421oBRSAaY()) {
            zzfvp.m36378zyhKqkFVOX().m36387qkFVOXoBRSAaY(m36408RSAaYb(), this.f40127zyhKqkFVOX, true != z ? "unlocked" : "locked");
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m36421oBRSAaY() {
        return this.f40124EcrQTnpuWeUzy.get() != 0;
    }
}
