package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdtc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdsi f36261EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzdvd f36262DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f36263RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzdwi f36264fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzekr f36265EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzdtu f36266lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzeao f36267DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzekg f36268RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzdzl f36269qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbap f36270ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzblt f36271puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f36272zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ScheduledExecutorService f36273YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzfsc f36274zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbhp f36275jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Executor f36276qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzdzg f36277OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzflc f36278zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.zza f36279oBRSAaY;

    public zzdtc(Context context, zzdsi zzdsiVar, zzbap zzbapVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbhp zzbhpVar, Executor executor, zzfky zzfkyVar, zzdtu zzdtuVar, zzdwi zzdwiVar, ScheduledExecutorService scheduledExecutorService, zzdzl zzdzlVar, zzfsc zzfscVar, zzekg zzekgVar, zzdvd zzdvdVar, zzekr zzekrVar, zzflc zzflcVar, zzdzg zzdzgVar, zzeao zzeaoVar) {
        this.f36272zyhKqkFVOX = context;
        this.f36261EcrQTnpuWeUzy = zzdsiVar;
        this.f36270ixm = zzbapVar;
        this.f36263RSAaYb = versionInfoParcel;
        this.f36279oBRSAaY = zzaVar;
        this.f36275jtfZsNJMlC = zzbhpVar;
        this.f36276qkFVOXoBRSAaY = executor;
        this.f36271puWeUzyhK = zzfkyVar.f39442fZsNJMl;
        this.f36266lCixm = zzdtuVar;
        this.f36264fZsNJMl = zzdwiVar;
        this.f36273YbLdHgwGPDjtfZsN = scheduledExecutorService;
        this.f36269qkFVOXoB = zzdzlVar;
        this.f36274zyhKq = zzfscVar;
        this.f36268RSAaYbLdHgwGP = zzekgVar;
        this.f36262DjtfZs = zzdvdVar;
        this.f36265EcrQTnpuWeU = zzekrVar;
        this.f36278zyhKqkFVOX = zzflcVar;
        this.f36277OXoBRSAaYbL = zzdzgVar;
        this.f36267DjtfZsNJMl = zzeaoVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final List m34199DjtfZs(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject == null) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            com.google.android.gms.ads.internal.client.zzew zzewVarM34200DjtfZsNJMl = m34200DjtfZsNJMl(jSONArrayOptJSONArray.optJSONObject(i));
            if (zzewVarM34200DjtfZsNJMl != null) {
                arrayList.add(zzewVarM34200DjtfZsNJMl);
            }
        }
        return zzgwm.m37560AaYbLdHgwGPDjtfZ(arrayList);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final com.google.android.gms.ads.internal.client.zzew m34200DjtfZsNJMl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new com.google.android.gms.ads.internal.client.zzew(strOptString, strOptString2);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Integer m34201RSAaYbLdHgwGP(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final com.google.android.gms.ads.internal.client.zzew m34202YbLdHgwGPDjtfZsN(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return m34200DjtfZsNJMl(jSONObjectOptJSONObject);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34203EcrQTnpuWeUzy(JSONObject jSONObject, String str, zzdyu zzdyuVar) {
        zzblt zzbltVar = this.f36271puWeUzyhK;
        return m34208qkFVOXoB(jSONObject.optJSONArray("images"), zzbltVar.f30671EcrQTnpuWeUz, zzbltVar.f30667RSAaY, zzdyuVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34204RSAaYb(JSONObject jSONObject, String str, zzdyu zzdyuVar) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return m34216zyhKqkFVOX("NativeAssetsLoader.loadAttributionInfo", jSONObjectOptJSONObject.optBoolean("require"), zzhbw.m37808YbLdHgwGPDjtfZsN(m34208qkFVOXoB(jSONArrayOptJSONArray, false, true, zzdyuVar), new zzgta() { // from class: com.google.android.gms.internal.ads.zzdsu
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f36251zyhKqkFVOX.m34207lCixm(jSONObjectOptJSONObject, (List) obj);
            }
        }, this.f36276qkFVOXoBRSAaY), null);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34205fZsNJMl(String str, zzcdn zzcdnVar, com.google.android.gms.ads.internal.zzb zzbVar, Object obj) throws zzclj {
        com.google.android.gms.ads.internal.zzt.m27408puWeUzyhK();
        Context context = this.f36272zyhKqkFVOX;
        zzekr zzekrVar = this.f36265EcrQTnpuWeU;
        zzcku zzckuVarM32791zyhKqkFVOX = zzclk.m32791zyhKqkFVOX(context, zzcne.m32848EcrQTnpuWeUzy(), "native-omid", false, false, this.f36270ixm, null, this.f36263RSAaYb, null, null, this.f36279oBRSAaY, this.f36275jtfZsNJMlC, null, null, zzekrVar, this.f36278zyhKqkFVOX, this.f36269qkFVOXoB);
        final zzcfv zzcfvVarM32321oBRSAaY = zzcfv.m32321oBRSAaY(zzckuVarM32791zyhKqkFVOX);
        zzckuVarM32791zyhKqkFVOX.mo32722tfZsNJMlCixm().mo32787x9b5a29ab(new zzcmq() { // from class: com.google.android.gms.internal.ads.zzdsz
            @Override // com.google.android.gms.internal.ads.zzcmq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo26928zyhKqkFVOX(boolean z, int i, String str2, String str3) {
                zzcfvVarM32321oBRSAaY.m32322jtfZsNJMlC();
            }
        });
        zzckuVarM32791zyhKqkFVOX.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29921hKqkFVOX)).booleanValue()) {
            if (zzcdnVar != null) {
                zzckuVarM32791zyhKqkFVOX.mo32722tfZsNJMlCixm().mo32768npuWeUzy(zzcdnVar);
            }
            zzckuVarM32791zyhKqkFVOX.mo32722tfZsNJMlCixm().mo32750npuWeUzy(zzbVar);
        }
        return zzcfvVarM32321oBRSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34206EcrQTnpuWeU(JSONObject jSONObject, zzfkf zzfkfVar, zzfki zzfkiVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcdn zzcdnVar) {
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34227EcrQTnpuWeUzy = this.f36266lCixm.m34227EcrQTnpuWeUzy(jSONObject.optString("base_url"), jSONObject.optString("html"), zzfkfVar, zzfkiVar, m34215OXoBRSAaYbL(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)), zzbVar, zzcdnVar);
        return zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M34227EcrQTnpuWeUzy, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzdsw
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) throws zzeph {
                zzcku zzckuVar = (zzcku) obj;
                if (zzckuVar == null || zzckuVar.mo32498jtfZsNJMlC() == null) {
                    throw new zzeph(1, "Retrieve video view in html5 ad response failed.");
                }
                return interfaceFutureC0647g3M34227EcrQTnpuWeUzy;
            }
        }, zzcfr.f31540puWeUzyhK);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzblm m34207lCixm(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString("text");
        Integer numM34201RSAaYbLdHgwGP = m34201RSAaYbLdHgwGP(jSONObject, "bg_color");
        Integer numM34201RSAaYbLdHgwGP2 = m34201RSAaYbLdHgwGP(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzblm(strOptString, list, numM34201RSAaYbLdHgwGP, numM34201RSAaYbLdHgwGP2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE) + iOptInt2, this.f36271puWeUzyhK.f30672LdHgwGPDjtfZsNJM, zOptBoolean);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34208qkFVOXoB(JSONArray jSONArray, boolean z, boolean z2, zzdyu zzdyuVar) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzhbw.m37807zyhKqkFVOX(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36277OXoBRSAaYbL.m34422jtfZsNJMlC(zzdyuVar.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        for (int i = 0; i < length; i++) {
            arrayList.add(m34212zyhKq(jSONArray.optJSONObject(i), z, null));
        }
        return zzhbw.m37808YbLdHgwGPDjtfZsN(zzhbw.m37803qkFVOXoB(arrayList), new zzgta() { // from class: com.google.android.gms.internal.ads.zzdtb
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzblp zzblpVar : (List) obj) {
                    if (zzblpVar != null) {
                        arrayList2.add(zzblpVar);
                    }
                }
                return arrayList2;
            }
        }, this.f36276qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34209ixm(JSONObject jSONObject, String str, final zzfkf zzfkfVar, final zzfki zzfkiVar, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcdn zzcdnVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29610Cixm)).booleanValue()) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30162puWeUzyhKqkFV)).booleanValue()) {
            if (jSONObjectOptJSONObject.has((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29659kFVOXo))) {
                return zzhbw.m37807zyhKqkFVOX(null);
            }
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString("html");
        final com.google.android.gms.ads.internal.client.zzr zzrVarM34215OXoBRSAaYbL = m34215OXoBRSAaYbL(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36277OXoBRSAaYbL.m34422jtfZsNJMlC(zzdyu.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzdss
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f36245zyhKqkFVOX.m34210puWeUzyhK(zzrVarM34215OXoBRSAaYbL, zzfkfVar, zzfkiVar, zzbVar, zzcdnVar, strOptString, strOptString2, obj);
            }
        }, zzcfr.f31542jtfZsNJMlC);
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl2 = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M37798fZsNJMl, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzdst
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) throws zzeph {
                if (((zzcku) obj) != null) {
                    return interfaceFutureC0647g3M37798fZsNJMl;
                }
                throw new zzeph(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzcfr.f31540puWeUzyhK);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29593Cixm)).booleanValue()) {
            zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3M37798fZsNJMl2, "NativeAssetsLoader.loadImageHtml", this.f36276qkFVOXoBRSAaY);
        }
        return interfaceFutureC0647g3M37798fZsNJMl2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34210puWeUzyhK(com.google.android.gms.ads.internal.client.zzr zzrVar, zzfkf zzfkfVar, zzfki zzfkiVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcdn zzcdnVar, String str, String str2, Object obj) throws zzclj {
        zzeao zzeaoVar;
        zzcku zzckuVarM34313zyhKqkFVOX = this.f36264fZsNJMl.m34313zyhKqkFVOX(zzrVar, zzfkfVar, zzfkiVar);
        final zzcfv zzcfvVarM32321oBRSAaY = zzcfv.m32321oBRSAaY(zzckuVarM34313zyhKqkFVOX);
        zzdva zzdvaVarM34282zyhKqkFVOX = this.f36262DjtfZs.m34282zyhKqkFVOX();
        zzcms zzcmsVarMo32722tfZsNJMlCixm = zzckuVarM34313zyhKqkFVOX.mo32722tfZsNJMlCixm();
        zzbih zzbihVar = zzbiq.f29921hKqkFVOX;
        zzcmsVarMo32722tfZsNJMlCixm.mo32765EcrQTnpuWeUzyhK(zzdvaVarM34282zyhKqkFVOX, zzdvaVarM34282zyhKqkFVOX, zzdvaVarM34282zyhKqkFVOX, zzdvaVarM34282zyhKqkFVOX, zzdvaVarM34282zyhKqkFVOX, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(this.f36272zyhKqkFVOX, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() ? null : zzcdnVar, this.f36268RSAaYbLdHgwGP, this.f36274zyhKq, this.f36269qkFVOXoB, null, zzdvaVarM34282zyhKqkFVOX, null, null, null, null, null, null, null);
        zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/getNativeAdViewSignals", zzbpp.f30734DjtfZsNJMl);
        zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/getNativeClickMeta", zzbpp.f30737ixm);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29677lCixm)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29842Cixm)).booleanValue() && (zzeaoVar = this.f36267DjtfZsNJMl) != null) {
                zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/onDeviceStorageEvent", new zzbpy(zzeaoVar));
            }
        }
        zzckuVarM34313zyhKqkFVOX.mo32722tfZsNJMlCixm().mo32746zyhKqkFVO(true);
        zzckuVarM34313zyhKqkFVOX.mo32722tfZsNJMlCixm().mo32787x9b5a29ab(new zzcmq() { // from class: com.google.android.gms.internal.ads.zzdta
            @Override // com.google.android.gms.internal.ads.zzcmq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo26928zyhKqkFVOX(boolean z, int i, String str3, String str4) {
                zzcfv zzcfvVar = zzcfvVarM32321oBRSAaY;
                if (z) {
                    zzcfvVar.m32322jtfZsNJMlC();
                    return;
                }
                int length = String.valueOf(i).length();
                StringBuilder sb = new StringBuilder(length + 58 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                sb.append(SpZuYIVeht.tBwGv);
                sb.append(i);
                sb.append(", Description: ");
                sb.append(str3);
                sb.append(", Failing URL: ");
                sb.append(str4);
                zzcfvVar.m32325ixm(new zzeph(1, sb.toString()));
            }
        });
        zzckuVarM34313zyhKqkFVOX.mo32691tfZsNJ(str, str2, null);
        return zzcfvVarM32321oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34211zyhKqkFVOX(JSONObject jSONObject, String str, zzdyu zzdyuVar) {
        return m34212zyhKq(jSONObject.optJSONObject(str), this.f36271puWeUzyhK.f30671EcrQTnpuWeUz, zzdyuVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34212zyhKq(JSONObject jSONObject, boolean z, zzdyu zzdyuVar) {
        HashMap map;
        if (jSONObject == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30162puWeUzyhKqkFV)).booleanValue()) {
            if (jSONObject.has((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29659kFVOXo))) {
                HashMap map2 = new HashMap();
                for (String str : ((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29760kFVOXoBRSA)).split(",")) {
                    try {
                        map2.put(str, jSONObject.getString(str));
                    } catch (JSONException unused) {
                    }
                }
                map = map2;
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) && map == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue() && zzdyuVar != null) {
            this.f36277OXoBRSAaYbL.m34422jtfZsNJMlC(zzdyuVar.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z || map != null) {
            return zzhbw.m37807zyhKqkFVOX(new zzblp(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, map));
        }
        return m34216zyhKqkFVOX("NativeAssetsLoader.loadImage", jSONObject.optBoolean("require"), zzhbw.m37808YbLdHgwGPDjtfZsN(this.f36261EcrQTnpuWeUzy.m34188zyhKqkFVOX(strOptString, dOptDouble, zOptBoolean), new zzgta() { // from class: com.google.android.gms.internal.ads.zzdsr
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return new zzblp(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, null);
            }
        }, this.f36276qkFVOXoBRSAaY), null);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34213jtfZsNJMlC(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36277OXoBRSAaYbL.m34422jtfZsNJMlC(zzdyu.NATIVE_ASSETS_LOADING_MEDIA_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        zzcfw zzcfwVar = new zzcfw();
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3, new zzdsq(this, zzcfwVar), zzcfr.f31542jtfZsNJMlC);
        return zzcfwVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34214qkFVOXoBRSAaY(JSONObject jSONObject, zzfkf zzfkfVar, zzfki zzfkiVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcdn zzcdnVar) {
        zzdtc zzdtcVar;
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34232zyhKqkFVOX;
        JSONObject jSONObjectM27149lCixm = com.google.android.gms.ads.internal.util.zzbp.m27149lCixm(jSONObject, "html_containers", "instream");
        if (jSONObjectM27149lCixm != null) {
            return m34206EcrQTnpuWeU(jSONObjectM27149lCixm, zzfkfVar, zzfkiVar, zzbVar, zzcdnVar);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29997xd68f2968)).booleanValue() && jSONObjectOptJSONObject.has("html");
        if (TextUtils.isEmpty(strOptString) && !z) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Required field 'vast_xml' or 'html' is missing");
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (z) {
            zzdtcVar = this;
            interfaceFutureC0647g3M34232zyhKqkFVOX = zzdtcVar.m34206EcrQTnpuWeU(jSONObjectOptJSONObject, zzfkfVar, zzfkiVar, zzbVar, zzcdnVar);
        } else {
            zzdtcVar = this;
            interfaceFutureC0647g3M34232zyhKqkFVOX = zzdtcVar.f36266lCixm.m34232zyhKqkFVOX(jSONObjectOptJSONObject, zzbVar, zzcdnVar);
        }
        return m34216zyhKqkFVOX(true != z ? "NativeAssetsLoader.loadVideoView" : "NativeAssetsLoader.loadVideoHtml", false, zzhbw.m37800lCixm(interfaceFutureC0647g3M34232zyhKqkFVOX, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30173x35754268)).intValue(), TimeUnit.SECONDS, zzdtcVar.f36273YbLdHgwGPDjtfZsN), null);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzr m34215OXoBRSAaYbL(int i, int i2) {
        if (i == 0) {
            if (i2 == 0) {
                return com.google.android.gms.ads.internal.client.zzr.m26888AaYbLdH();
            }
            i = 0;
        }
        return new com.google.android.gms.ads.internal.client.zzr(this.f36272zyhKqkFVOX, new AdSize(i, i2));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34216zyhKqkFVOX(String str, boolean z, final InterfaceFutureC0647g3 interfaceFutureC0647g3, Object obj) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29593Cixm)).booleanValue()) {
            zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3, str, this.f36276qkFVOXoBRSAaY);
        }
        if (z) {
            return zzhbw.m37798fZsNJMl(interfaceFutureC0647g3, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzdsy
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj2) {
                    return obj2 != null ? interfaceFutureC0647g3 : zzhbw.m37805ixm(new zzeph(1, "Retrieve required value in native ad response failed."));
                }
            }, zzcfr.f31540puWeUzyhK);
        }
        final Object obj2 = null;
        return zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3, Exception.class, new zzhbe(obj2) { // from class: com.google.android.gms.internal.ads.zzdsx
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj3) {
                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Error during loading assets.", (Exception) obj3);
                return zzhbw.m37807zyhKqkFVOX(null);
            }
        }, zzcfr.f31540puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34217oBRSAaY(JSONObject jSONObject, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcdn zzcdnVar) {
        if (!jSONObject.optBoolean("enable_omid")) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        if (jSONObjectOptJSONObject == null) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
        if (TextUtils.isEmpty(strOptString)) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36277OXoBRSAaYbL.m34422jtfZsNJMlC(zzdyu.NATIVE_ASSETS_LOADING_OMID_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzdsv
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f36255zyhKqkFVOX.m34205fZsNJMl(strOptString, zzcdnVar, zzbVar, obj);
            }
        }, zzcfr.f31542jtfZsNJMlC);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29593Cixm)).booleanValue()) {
            zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3M37798fZsNJMl, "NativeAssetsLoader.omidWebView", this.f36276qkFVOXoBRSAaY);
        }
        return interfaceFutureC0647g3M37798fZsNJMl;
    }
}
