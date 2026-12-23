package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecr implements zzedt, zzecc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzedu f37024EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzecm f37026RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Context f37027fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public JSONObject f37028EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String f37029lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f37030lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f37032DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f37035ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzecd f37036ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzecy f37037puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzedc f37038zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String f37039YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzedo f37042jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzecy f37044qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzecb f37047oBRSAaY;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Map f37025DjtfZs = new HashMap();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Map f37034qkFVOXoB = new HashMap();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Map f37040zyhKq = new HashMap();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public String f37033RSAaYbLdHgwGP = JsonUtils.EMPTY_JSON;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f37046zyhKqkFVOX = Long.MAX_VALUE;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public zzecn f37045OXoBRSAaYbL = zzecn.NONE;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public zzecq f37043xm = zzecq.UNKNOWN;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public long f37031sNJMlCixm = 0;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public String f37041AaYbLdHgwGPDjtfZ = "";

    public zzecr(zzedc zzedcVar, zzedu zzeduVar, zzecd zzecdVar, Context context, VersionInfoParcel versionInfoParcel, zzecm zzecmVar, zzedo zzedoVar, zzecy zzecyVar, zzecy zzecyVar2, String str) {
        this.f37038zyhKqkFVOX = zzedcVar;
        this.f37024EcrQTnpuWeUzy = zzeduVar;
        this.f37036ixm = zzecdVar;
        this.f37047oBRSAaY = new zzecb(context);
        this.f37029lCixm = versionInfoParcel.f24340hKqkFVOX;
        this.f37039YbLdHgwGPDjtfZsN = str;
        this.f37026RSAaYb = zzecmVar;
        this.f37042jtfZsNJMlC = zzedoVar;
        this.f37044qkFVOXoBRSAaY = zzecyVar;
        this.f37037puWeUzyhK = zzecyVar2;
        this.f37027fZsNJMl = context;
        com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27115zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34586EcrQTnpuWeUzy() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue() && com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27229x6428a58a()) {
                m34605AaYbLdHgwGPDjtfZ();
                return;
            }
            String strMo27230OXoBRSAa = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27230OXoBRSAa();
            if (TextUtils.isEmpty(strMo27230OXoBRSAa)) {
                return;
            }
            try {
                if (new JSONObject(strMo27230OXoBRSAa).optBoolean("isTestMode", false)) {
                    m34605AaYbLdHgwGPDjtfZ();
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized void m34587DjtfZs(String str, zzecf zzecfVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue() && m34598ixm()) {
            if (this.f37035ixm >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29658Cixm)).intValue()) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            Map map = this.f37025DjtfZs;
            if (!map.containsKey(str)) {
                map.put(str, new ArrayList());
            }
            this.f37035ixm++;
            ((List) map.get(str)).add(zzecfVar);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue()) {
                String strM34570EcrQTnpuWeUzy = zzecfVar.m34570EcrQTnpuWeUzy();
                this.f37034qkFVOXoB.put(strM34570EcrQTnpuWeUzy, zzecfVar);
                Map map2 = this.f37040zyhKq;
                if (map2.containsKey(strM34570EcrQTnpuWeUzy)) {
                    List list = (List) map2.get(strM34570EcrQTnpuWeUzy);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((zzcfw) it.next()).m32324EcrQTnpuWeUzy(zzecfVar);
                    }
                    list.clear();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34588RSAaYb(boolean z) {
        if (!this.f37030lCixm && z) {
            m34605AaYbLdHgwGPDjtfZ();
        }
        m34593lCixm(z, true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized void m34589fZsNJMl(String str, long j) {
        this.f37033RSAaYbLdHgwGP = str;
        this.f37046zyhKqkFVOX = j;
        m34592VOXoBRSAa();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final synchronized void m34590EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zzdk zzdkVar, zzecq zzecqVar) {
        if (!m34598ixm()) {
            try {
                zzdkVar.mo26702zyhKq(zzfma.m35795RSAaYb(18, null, null));
                return;
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue()) {
            this.f37043xm = zzecqVar;
            this.f37038zyhKqkFVOX.m34624ixm(zzdkVar, new zzbql(this), new zzbqe(this.f37042jtfZsNJMlC), new zzbpr(this));
            return;
        } else {
            try {
                zzdkVar.mo26702zyhKq(zzfma.m35795RSAaYb(1, null, null));
                return;
            } catch (RemoteException unused2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized String m34591lCixm() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isTestMode", this.f37032DjtfZsNJMl);
            jSONObject.put("gesture", this.f37045OXoBRSAaYbL);
            if (this.f37046zyhKqkFVOX > com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() / 1000) {
                jSONObject.put("networkExtras", this.f37033RSAaYbLdHgwGP);
                jSONObject.put("networkExtrasExpirationSecs", this.f37046zyhKqkFVOX);
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m34592VOXoBRSAa() {
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27221kFVOXoB(m34591lCixm());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final synchronized void m34593lCixm(boolean z, boolean z2) {
        try {
            if (this.f37032DjtfZsNJMl != z) {
                this.f37032DjtfZsNJMl = z;
                if (z) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue() || !com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27116YbLdHgwGPDjtfZsN()) {
                        m34612hKqkFVOX();
                    } else if (!m34598ixm()) {
                        m34600EcrQTnpuWeUz();
                    }
                } else if (!m34598ixm()) {
                    m34600EcrQTnpuWeUz();
                }
                if (z2) {
                    m34592VOXoBRSAa();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final synchronized JSONObject m34594sNJMlCixm() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.f37025DjtfZs.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (zzecf zzecfVar : (List) entry.getValue()) {
                    if (zzecfVar.m34573zyhKqkFVOX()) {
                        jSONArray.put(zzecfVar.m34575oBRSAaY());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final synchronized JSONObject m34595DjtfZsNJMl() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("platform", "ANDROID");
                String str = this.f37039YbLdHgwGPDjtfZsN;
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                    sb.append("afma-sdk-a-v");
                    sb.append(str);
                    jSONObject.put("sdkVersion", sb.toString());
                }
                jSONObject.put("internalSdkVersion", this.f37029lCixm);
                jSONObject.put("osVersion", Build.VERSION.RELEASE);
                jSONObject.put("adapters", this.f37026RSAaYb.m34582EcrQTnpuWeUzy());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29674KqkFVOX)).booleanValue()) {
                    String strM32283AaYbLdHgwGPDjtfZ = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32283AaYbLdHgwGPDjtfZ();
                    if (!TextUtils.isEmpty(strM32283AaYbLdHgwGPDjtfZ)) {
                        jSONObject.put("plugin", strM32283AaYbLdHgwGPDjtfZ);
                    }
                }
                if (this.f37046zyhKqkFVOX < com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() / 1000) {
                    this.f37033RSAaYbLdHgwGP = JsonUtils.EMPTY_JSON;
                }
                jSONObject.put("networkExtras", this.f37033RSAaYbLdHgwGP);
                jSONObject.put("adSlots", m34594sNJMlCixm());
                jSONObject.put("appInfo", this.f37047oBRSAaY.m34565zyhKqkFVOX());
                String strM32250RSAaYb = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32250RSAaYb();
                if (!TextUtils.isEmpty(strM32250RSAaYb)) {
                    jSONObject.put("cld", new JSONObject(strM32250RSAaYb));
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29743)).booleanValue() && (jSONObject2 = this.f37028EcrQTnpuWeU) != null) {
                    String string = jSONObject2.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 13);
                    sb2.append("Server data: ");
                    sb2.append(string);
                    String string2 = sb2.toString();
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string2);
                    jSONObject.put("serverData", this.f37028EcrQTnpuWeU);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
                    jSONObject.put("openAction", this.f37043xm);
                    jSONObject.put("gesture", this.f37045OXoBRSAaYbL);
                }
                jSONObject.put("isGamRegisteredTestDevice", com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27116YbLdHgwGPDjtfZsN());
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                jSONObject.put("isSimulator", com.google.android.gms.ads.internal.util.client.zzf.m26993lCixm());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30321Cixm)).booleanValue()) {
                    jSONObject.put("uiStorage", new JSONObject(this.f37041AaYbLdHgwGPDjtfZ));
                }
                if (!TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29732KqkFVOXoBR))) {
                    jSONObject.put("gmaDisk", this.f37037puWeUzyhK.m34619EcrQTnpuWeUzy());
                }
                if (!TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30324fZsNJMlCixm))) {
                    jSONObject.put("userDisk", this.f37044qkFVOXoBRSAaY.m34619EcrQTnpuWeUzy());
                }
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "Inspector.toJson");
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Ad inspector encountered an error", e);
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m34596RSAaYbLdHgwGP(String str) {
        zzcfw zzcfwVar;
        try {
            zzcfwVar = new zzcfw();
            Map map = this.f37034qkFVOXoB;
            if (map.containsKey(str)) {
                zzcfwVar.m32324EcrQTnpuWeUzy((zzecf) map.get(str));
            } else {
                Map map2 = this.f37040zyhKq;
                if (!map2.containsKey(str)) {
                    map2.put(str, new ArrayList());
                }
                ((List) map2.get(str)).add(zzcfwVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzcfwVar;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized void m34597qkFVOXoB(long j) {
        this.f37031sNJMlCixm += j;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final synchronized boolean m34598ixm() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
            return this.f37032DjtfZsNJMl || com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27116YbLdHgwGPDjtfZsN();
        }
        return this.f37032DjtfZsNJMl;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34599ixm(boolean z) {
        if (this.f37030lCixm) {
            if (z) {
                if (!this.f37032DjtfZsNJMl) {
                    m34612hKqkFVOX();
                    return;
                }
            }
        } else if (z) {
            m34605AaYbLdHgwGPDjtfZ();
            if (!this.f37032DjtfZsNJMl) {
                m34612hKqkFVOX();
                return;
            }
        }
        if (m34598ixm()) {
            return;
        }
        m34600EcrQTnpuWeUz();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final synchronized void m34600EcrQTnpuWeUz() {
        int iOrdinal = this.f37045OXoBRSAaYbL.ordinal();
        if (iOrdinal == 1) {
            this.f37024EcrQTnpuWeUzy.m34661RSAaYb();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f37036ixm.m34567RSAaYb();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized String m34601puWeUzyhK() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue() && m34598ixm()) {
            if (this.f37046zyhKqkFVOX < com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() / 1000) {
                this.f37033RSAaYbLdHgwGP = JsonUtils.EMPTY_JSON;
                this.f37046zyhKqkFVOX = Long.MAX_VALUE;
                return "";
            }
            if (!this.f37033RSAaYbLdHgwGP.equals(JsonUtils.EMPTY_JSON)) {
                return this.f37033RSAaYbLdHgwGP;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m34602zyhKqkFVOX(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m34593lCixm(jSONObject.optBoolean("isTestMode", false), false);
            m34607xm((zzecn) Enum.valueOf(zzecn.class, jSONObject.optString("gesture", "NONE")), false);
            this.f37033RSAaYbLdHgwGP = jSONObject.optString("networkExtras", JsonUtils.EMPTY_JSON);
            this.f37046zyhKqkFVOX = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized void m34603YbLdHgwGPDjtfZsN(String str) {
        this.f37041AaYbLdHgwGPDjtfZ = str;
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27224NJMlC(this.f37041AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m34604zyhKq() {
        return this.f37031sNJMlCixm < ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30058ixm)).longValue();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m34605AaYbLdHgwGPDjtfZ() {
        this.f37030lCixm = true;
        this.f37026RSAaYb.m34585zyhKqkFVOX();
        this.f37038zyhKqkFVOX.m34622EcrQTnpuWeUzy(this);
        this.f37024EcrQTnpuWeUzy.m34660EcrQTnpuWeUzy(this);
        this.f37036ixm.m34566EcrQTnpuWeUzy(this);
        this.f37042jtfZsNJMlC.m34633hKqkFVOXoBRS(this);
        zzbih zzbihVar = zzbiq.f30324fZsNJMlCixm;
        if (!TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar))) {
            this.f37044qkFVOXoBRSAaY.m34620zyhKqkFVOX(PreferenceManager.getDefaultSharedPreferences(this.f37027fZsNJMl), Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).split(",")));
        }
        zzbih zzbihVar2 = zzbiq.f29732KqkFVOXoBR;
        if (!TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar2))) {
            this.f37037puWeUzyhK.m34620zyhKqkFVOX(this.f37027fZsNJMl.getSharedPreferences(AppLovinMediationProvider.ADMOB, 0), Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar2)).split(",")));
        }
        m34602zyhKqkFVOX(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27230OXoBRSAa());
        this.f37041AaYbLdHgwGPDjtfZ = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27240YbLdHgw();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34606jtfZsNJMlC(zzecn zzecnVar) {
        m34607xm(zzecnVar, true);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final synchronized void m34607xm(zzecn zzecnVar, boolean z) {
        try {
            if (this.f37045OXoBRSAaYbL != zzecnVar) {
                if (m34598ixm()) {
                    m34600EcrQTnpuWeUz();
                }
                this.f37045OXoBRSAaYbL = zzecnVar;
                if (m34598ixm()) {
                    m34612hKqkFVOX();
                }
                if (z) {
                    m34592VOXoBRSAa();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzecn m34608qkFVOXoBRSAaY() {
        return this.f37045OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m34609OXoBRSAaYbL() {
        return this.f37028EcrQTnpuWeU != null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final synchronized void m34610zyhKqkFVOX(JSONObject jSONObject) {
        this.f37028EcrQTnpuWeU = jSONObject;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized boolean m34611oBRSAaY() {
        return this.f37032DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final synchronized void m34612hKqkFVOX() {
        int iOrdinal = this.f37045OXoBRSAaYbL.ordinal();
        if (iOrdinal == 1) {
            this.f37024EcrQTnpuWeUzy.m34662ixm();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f37036ixm.m34568ixm();
        }
    }
}
