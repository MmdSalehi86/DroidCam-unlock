package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.nonagon.signalgeneration.zzj f30421EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Context f30422DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdzq f30423RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f30424fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f30425lCixm = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final com.google.android.gms.ads.nonagon.signalgeneration.zza f30426ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String f30427puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ScheduledExecutorService f30428zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public JSONArray f30429YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzbjs f30430jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public CustomTabsSession f30431qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Runnable f30432oBRSAaY;

    public zzbjv(ScheduledExecutorService scheduledExecutorService, com.google.android.gms.ads.nonagon.signalgeneration.zzj zzjVar, com.google.android.gms.ads.nonagon.signalgeneration.zza zzaVar, zzdzq zzdzqVar) {
        this.f30428zyhKqkFVOX = scheduledExecutorService;
        this.f30421EcrQTnpuWeUzy = zzjVar;
        this.f30426ixm = zzaVar;
        this.f30423RSAaYb = zzdzqVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CustomTabsSession m31438EcrQTnpuWeUzy() {
        return this.f30431qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m31439RSAaYb(String str) {
        try {
            CustomTabsSession customTabsSession = this.f30431qkFVOXoBRSAaY;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.f30424fZsNJMl).toString());
            m31445YbLdHgwGPDjtfZsN(jSONObject);
            if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue()) {
                jSONObject.put("as", this.f30426ixm.m27616EcrQTnpuWeUzy());
            }
            customTabsSession.m1757fZsNJMl(jSONObject.toString(), null);
            zzbjt zzbjtVar = new zzbjt(this, str);
            if (((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue()) {
                this.f30421EcrQTnpuWeUzy.m27692EcrQTnpuWeUzy(this.f30431qkFVOXoBRSAaY, zzbjtVar);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            QueryInfo.m27762zyhKqkFVOX(this.f30422DjtfZs, AdFormat.BANNER, ((AdRequest.Builder) new AdRequest.Builder().m26356ixm(AdMobAdapter.class, bundle)).m26383qkFVOXoB(), zzbjtVar);
        } catch (JSONException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error creating JSON: ", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(com.google.android.gms.internal.ads.zzbiq.f30054QTnpuWeUzy)).booleanValue() != false) goto L23;
     */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m31443puWeUzyhK() {
        ScheduledExecutorService scheduledExecutorService;
        zzbjs zzbjsVar = this.f30430jtfZsNJMlC;
        if (zzbjsVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("PACT callback is not present, please initialize the PawCustomTabsImpl.");
            return;
        }
        if (zzbjsVar.m31437zyhKqkFVOX().booleanValue()) {
            return;
        }
        if (this.f30427puWeUzyhK != null && this.f30431qkFVOXoBRSAaY != null && (scheduledExecutorService = this.f30428zyhKqkFVOX) != null) {
            if (this.f30425lCixm == 0 || com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() > this.f30425lCixm) {
            }
            this.f30431qkFVOXoBRSAaY.m1763YbLdHgwGPDjtfZsN(Uri.parse(this.f30427puWeUzyhK));
            scheduledExecutorService.schedule(this.f30432oBRSAaY, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29510hKqkFVOXoB)).longValue(), TimeUnit.MILLISECONDS);
            return;
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("PACT max retry connection duration timed out");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ CustomTabsSession m31441lCixm() {
        return this.f30431qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m31442ixm() {
        this.f30425lCixm = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29763ixm)).intValue());
        if (this.f30432oBRSAaY == null) {
            this.f30432oBRSAaY = new Runnable() { // from class: com.google.android.gms.internal.ads.zzbju
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f30420hKqkFVOX.m31443puWeUzyhK();
                }
            };
        }
        m31443puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31444zyhKqkFVOX(Context context, CustomTabsClient customTabsClient, String str, CustomTabsCallback customTabsCallback) {
        if (context == null) {
            throw new IllegalArgumentException("App Context parameter is null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Origin parameter is empty or null");
        }
        if (customTabsClient == null) {
            throw new IllegalArgumentException("CustomTabsClient parameter is null");
        }
        this.f30422DjtfZs = context;
        this.f30427puWeUzyhK = str;
        zzdzq zzdzqVar = this.f30423RSAaYb;
        zzbjs zzbjsVar = new zzbjs(this, customTabsCallback, zzdzqVar);
        this.f30430jtfZsNJMlC = zzbjsVar;
        CustomTabsSession customTabsSessionM1685oBRSAaY = customTabsClient.m1685oBRSAaY(zzbjsVar);
        this.f30431qkFVOXoBRSAaY = customTabsSessionM1685oBRSAaY;
        if (customTabsSessionM1685oBRSAaY == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("CustomTabsClient failed to create new session.");
        }
        com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27734oBRSAaY(zzdzqVar, null, "pact_action", new Pair("pe", "pact_init"));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m31445YbLdHgwGPDjtfZsN(JSONObject jSONObject) {
        try {
            if (this.f30429YbLdHgwGPDjtfZsN == null) {
                this.f30429YbLdHgwGPDjtfZsN = new JSONArray((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30280fZsNJMlC));
            }
            jSONObject.put("eids", this.f30429YbLdHgwGPDjtfZsN);
        } catch (JSONException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error fetching the PACT active eids JSON: ", e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final JSONObject m31446jtfZsNJMlC(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue() ? ((Long) zzbkv.f30578puWeUzyhK.m31482oBRSAaY()).longValue() : 0L);
        m31445YbLdHgwGPDjtfZsN(jSONObject);
        if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue()) {
            jSONObject.put("as", this.f30426ixm.m27616EcrQTnpuWeUzy());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m31447qkFVOXoBRSAaY(long j) {
        this.f30424fZsNJMl = j;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final JSONObject m31448oBRSAaY(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue() ? ((Long) zzbkv.f30578puWeUzyhK.m31482oBRSAaY()).longValue() : 0L);
        m31445YbLdHgwGPDjtfZsN(jSONObject);
        if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue()) {
            jSONObject.put("as", this.f30426ixm.m27616EcrQTnpuWeUzy());
        }
        return jSONObject;
    }
}
