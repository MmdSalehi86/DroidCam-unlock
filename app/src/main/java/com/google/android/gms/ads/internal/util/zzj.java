package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.internal.ads.zzbfq;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkh;
import com.google.android.gms.internal.ads.zzbki;
import com.google.android.gms.internal.ads.zzcey;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzhcg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj implements zzg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f24521EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f24524RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public String f24525fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String f24527lCixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SharedPreferences f24546jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public SharedPreferences.Editor f24548qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f24541zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f24538ixm = new ArrayList();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzbfq f24551oBRSAaY = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f24540puWeUzyhK = true;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f24542YbLdHgwGPDjtfZsN = true;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String f24522DjtfZs = "-1";

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f24536qkFVOXoB = -1;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zzcey f24544zyhKq = new zzcey("", 0);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f24535RSAaYbLdHgwGP = 0;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f24526EcrQTnpuWeU = 0;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f24550zyhKqkFVOX = -1;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f24549OXoBRSAaYbL = 0;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Set f24534DjtfZsNJMl = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public JSONObject f24537ixm = new JSONObject();

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f24531lCixm = true;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f24547xm = true;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public String f24533sNJMlCixm = null;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public String f24545AaYbLdHgwGPDjtfZ = "";

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f24553hKqkFVOX = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f24539EcrQTnpuWeUz = "";

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f24528VOXoBRSAa = JsonUtils.EMPTY_JSON;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f24529RSAaY = -1;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f24543LdHgwGPDjtfZsNJM = -1;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f24552jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f24530zyhKqkFVO = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f24523lCixm = 0;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f24532ZsNJMlCixm = 0;

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzc() {
        boolean z;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            z = this.f24531lCixm;
        }
        return z;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final void mo27211GPDjtfZsNJMl(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24543LdHgwGPDjtfZsNJM == i) {
                    return;
                }
                this.f24543LdHgwGPDjtfZsNJM = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putInt("sd_app_measure_npa", i);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m27257EcrQTnpuWeUzy(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(AppLovinMediationProvider.ADMOB, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        try {
            synchronized (this.f24541zyhKqkFVOX) {
                try {
                    this.f24546jtfZsNJMlC = sharedPreferences;
                    this.f24548qkFVOXoBRSAaY = editorEdit;
                    NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                    this.f24540puWeUzyhK = this.f24546jtfZsNJMlC.getBoolean("use_https", this.f24540puWeUzyhK);
                    this.f24531lCixm = this.f24546jtfZsNJMlC.getBoolean("content_url_opted_out", this.f24531lCixm);
                    this.f24527lCixm = this.f24546jtfZsNJMlC.getString("content_url_hashes", this.f24527lCixm);
                    this.f24542YbLdHgwGPDjtfZsN = this.f24546jtfZsNJMlC.getBoolean("gad_idless", this.f24542YbLdHgwGPDjtfZsN);
                    this.f24547xm = this.f24546jtfZsNJMlC.getBoolean("content_vertical_opted_out", this.f24547xm);
                    this.f24525fZsNJMl = this.f24546jtfZsNJMlC.getString("content_vertical_hashes", this.f24525fZsNJMl);
                    this.f24549OXoBRSAaYbL = this.f24546jtfZsNJMlC.getInt("version_code", this.f24549OXoBRSAaYbL);
                    if (((Boolean) zzbki.f30498qkFVOXoBRSAaY.m31482oBRSAaY()).booleanValue() && com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31378ixm()) {
                        this.f24544zyhKq = new zzcey("", 0L);
                    } else {
                        this.f24544zyhKq = new zzcey(this.f24546jtfZsNJMlC.getString("app_settings_json", this.f24544zyhKq.m32250RSAaYb()), this.f24546jtfZsNJMlC.getLong("app_settings_last_update_ms", this.f24544zyhKq.m32248EcrQTnpuWeUzy()));
                    }
                    this.f24535RSAaYbLdHgwGP = this.f24546jtfZsNJMlC.getLong("app_last_background_time_ms", this.f24535RSAaYbLdHgwGP);
                    this.f24550zyhKqkFVOX = this.f24546jtfZsNJMlC.getInt("request_in_session_count", this.f24550zyhKqkFVOX);
                    this.f24526EcrQTnpuWeU = this.f24546jtfZsNJMlC.getLong("first_ad_req_time_ms", this.f24526EcrQTnpuWeU);
                    this.f24534DjtfZsNJMl = this.f24546jtfZsNJMlC.getStringSet("never_pool_slots", this.f24534DjtfZsNJMl);
                    this.f24533sNJMlCixm = this.f24546jtfZsNJMlC.getString("display_cutout", this.f24533sNJMlCixm);
                    this.f24529RSAaY = this.f24546jtfZsNJMlC.getInt("app_measurement_npa", this.f24529RSAaY);
                    this.f24543LdHgwGPDjtfZsNJM = this.f24546jtfZsNJMlC.getInt("sd_app_measure_npa", this.f24543LdHgwGPDjtfZsNJM);
                    this.f24552jtfZsNJMlC = this.f24546jtfZsNJMlC.getLong("sd_app_measure_npa_ts", this.f24552jtfZsNJMlC);
                    this.f24545AaYbLdHgwGPDjtfZ = this.f24546jtfZsNJMlC.getString("inspector_info", this.f24545AaYbLdHgwGPDjtfZ);
                    this.f24553hKqkFVOX = this.f24546jtfZsNJMlC.getBoolean("linked_device", this.f24553hKqkFVOX);
                    this.f24539EcrQTnpuWeUz = this.f24546jtfZsNJMlC.getString("linked_ad_unit", this.f24539EcrQTnpuWeUz);
                    this.f24528VOXoBRSAa = this.f24546jtfZsNJMlC.getString("inspector_ui_storage", this.f24528VOXoBRSAa);
                    this.f24522DjtfZs = this.f24546jtfZsNJMlC.getString("IABTCF_TCString", this.f24522DjtfZs);
                    this.f24536qkFVOXoB = this.f24546jtfZsNJMlC.getInt("gad_has_consent_for_cookies", this.f24536qkFVOXoB);
                    this.f24530zyhKqkFVO = this.f24546jtfZsNJMlC.getBoolean("is_install_referrer_reported", this.f24530zyhKqkFVO);
                    this.f24523lCixm = this.f24546jtfZsNJMlC.getInt("total_inflight_ad_limit", this.f24523lCixm);
                    this.f24532ZsNJMlCixm = this.f24546jtfZsNJMlC.getInt("default_queue_capacity", this.f24532ZsNJMlCixm);
                    try {
                        this.f24537ixm = new JSONObject(this.f24546jtfZsNJMlC.getString("native_advanced_settings", JsonUtils.EMPTY_JSON));
                    } catch (JSONException e) {
                        int i = zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not convert native advanced settings to json object", e);
                    }
                    m27260jtfZsNJMlC();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th2, "AdSharedPreferenceManagerImpl.initializeOnBackgroundThread");
            zze.m27207DjtfZs("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread, errorMessage = ", th2);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public final void mo27212vIEcrQTnpuWeU(boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24547xm == z) {
                    return;
                }
                this.f24547xm = z;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putBoolean("content_vertical_opted_out", z);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final long mo27213DjtfZs() {
        long j;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            j = this.f24526EcrQTnpuWeU;
        }
        return j;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public final void mo27214sNJMl(Runnable runnable) {
        this.f24538ixm.add(runnable);
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public final int mo27215fZsNJMlCixm() {
        int i;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            i = this.f24523lCixm;
        }
        return i;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final boolean mo27216lCixm() {
        boolean z;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29922hKqkFVOXoB)).booleanValue()) {
            return false;
        }
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            z = this.f24542YbLdHgwGPDjtfZsN;
        }
        return z;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m27258RSAaYb() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f24524RSAaYb;
        if (interfaceFutureC0647g3 == null || interfaceFutureC0647g3.isDone()) {
            return;
        }
        try {
            this.f24524RSAaYb.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Interrupted while waiting for preferences loaded.", e);
        } catch (CancellationException e2) {
            e = e2;
            int i2 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e3) {
            e = e3;
            int i3 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e4) {
            e = e4;
            int i4 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final void mo27217lCixm(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                this.f24536qkFVOXoB = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    if (i == -1) {
                        editor.remove("gad_has_consent_for_cookies");
                    } else {
                        editor.putInt("gad_has_consent_for_cookies", i);
                    }
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final int mo27218EcrQTnpuWeU() {
        int i;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            i = this.f24550zyhKqkFVOX;
        }
        return i;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public final void mo27219LdHgwGPDj(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
            m27258RSAaYb();
            synchronized (this.f24541zyhKqkFVOX) {
                try {
                    if (this.f24553hKqkFVOX == z) {
                        return;
                    }
                    this.f24553hKqkFVOX = z;
                    SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                    if (editor != null) {
                        editor.putBoolean("linked_device", z);
                        this.f24548qkFVOXoBRSAaY.apply();
                    }
                    m27260jtfZsNJMlC();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public final void mo27220Cixm(String str) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (TextUtils.equals(this.f24533sNJMlCixm, str)) {
                    return;
                }
                this.f24533sNJMlCixm = str;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putString("display_cutout", str);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public final void mo27221kFVOXoB(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue()) {
            m27258RSAaYb();
            synchronized (this.f24541zyhKqkFVOX) {
                try {
                    if (this.f24545AaYbLdHgwGPDjtfZ.equals(str)) {
                        return;
                    }
                    this.f24545AaYbLdHgwGPDjtfZ = str;
                    SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                    if (editor != null) {
                        editor.putString("inspector_info", str);
                        this.f24548qkFVOXoBRSAaY.apply();
                    }
                    m27260jtfZsNJMlC();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public final void mo27222JMlC(long j) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24535RSAaYbLdHgwGP == j) {
                    return;
                }
                this.f24535RSAaYbLdHgwGP = j;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putLong("app_last_background_time_ms", j);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final String mo27223XoBRSAaYbLdHgw() {
        m27258RSAaYb();
        return this.f24522DjtfZs;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public final void mo27224NJMlC(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30321Cixm)).booleanValue()) {
            m27258RSAaYb();
            synchronized (this.f24541zyhKqkFVOX) {
                try {
                    if (this.f24528VOXoBRSAa.equals(str)) {
                        return;
                    }
                    this.f24528VOXoBRSAa = str;
                    SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                    if (editor != null) {
                        editor.putString("inspector_ui_storage", str);
                        this.f24548qkFVOXoBRSAaY.apply();
                    }
                    m27260jtfZsNJMlC();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
    public final void mo27225tfZsNJ(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24523lCixm == i) {
                    return;
                }
                this.f24523lCixm = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putInt("total_inflight_ad_limit", i);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK */
    public final void mo27226TnpuWeUzyhK(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24532ZsNJMlCixm == i) {
                    return;
                }
                this.f24532ZsNJMlCixm = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putInt("default_queue_capacity", i);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final String mo27228DjtfZsNJMl() {
        String str;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            str = this.f24533sNJMlCixm;
        }
        return str;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final boolean mo27229x6428a58a() {
        boolean z;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            z = this.f24553hKqkFVOX;
        }
        return z;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final String mo27230OXoBRSAa() {
        String str;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            str = this.f24545AaYbLdHgwGPDjtfZ;
        }
        return str;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final void mo27231RSAaYbLdHgwGPDjt(long j) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24552jtfZsNJMlC == j) {
                    return;
                }
                this.f24552jtfZsNJMlC = j;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putLong("sd_app_measure_npa_ts", j);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final JSONObject mo27232RSAaYbLdHgwGP() {
        JSONObject jSONObject;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            jSONObject = this.f24537ixm;
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public final void mo27233Cixm(final Context context) {
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24546jtfZsNJMlC != null) {
                    return;
                }
                zzhcg zzhcgVar = zzcfr.f31541zyhKqkFVOX;
                final String str = AppLovinMediationProvider.ADMOB;
                this.f24524RSAaYb = zzhcgVar.mo37762JMlC(new Runnable(context, str) { // from class: com.google.android.gms.ads.internal.util.zzi

                    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
                    public final /* synthetic */ String f24518VOXoBRSAa = AppLovinMediationProvider.ADMOB;

                    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
                    public final /* synthetic */ Context f24519EcrQTnpuWeUz;

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24520hKqkFVOX.m27257EcrQTnpuWeUzy(this.f24519EcrQTnpuWeUz, this.f24518VOXoBRSAa);
                    }
                });
                this.f24521EcrQTnpuWeUzy = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final long mo27234qkFVOXoB() {
        long j;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            j = this.f24535RSAaYbLdHgwGP;
        }
        return j;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final int mo27235Cixm() {
        m27258RSAaYb();
        return this.f24536qkFVOXoB;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ */
    public final void mo27236qkFVOXoBRSAaY(boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30261qkFVOXoB)).longValue();
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putBoolean("is_topics_ad_personalization_allowed", z);
                    this.f24548qkFVOXoBRSAaY.putLong("topics_consent_expiry_time_ms", jCurrentTimeMillis);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo27237ixm() {
        boolean z;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            z = this.f24547xm;
        }
        return z;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo27238EcrQTnpuWeUz(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24549OXoBRSAaYbL == i) {
                    return;
                }
                this.f24549OXoBRSAaYbL = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putInt("version_code", i);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public final void mo27239qkFVOXoB(boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (z == this.f24542YbLdHgwGPDjtfZsN) {
                    return;
                }
                this.f24542YbLdHgwGPDjtfZsN = z;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putBoolean("gad_idless", z);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final String mo27240YbLdHgw() {
        String str;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            str = this.f24528VOXoBRSAa;
        }
        return str;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final zzcey mo27241puWeUzyhK() {
        zzcey zzceyVar;
        synchronized (this.f24541zyhKqkFVOX) {
            zzceyVar = this.f24544zyhKq;
        }
        return zzceyVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbfq m27259zyhKqkFVOX() {
        if (!this.f24521EcrQTnpuWeUzy) {
            return null;
        }
        if ((zzc() && mo27237ixm()) || !((Boolean) zzbkh.f30484EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
            return null;
        }
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (Looper.getMainLooper() == null) {
                    return null;
                }
                if (this.f24551oBRSAaY == null) {
                    this.f24551oBRSAaY = new zzbfq();
                }
                this.f24551oBRSAaY.m30994zyhKqkFVOX();
                int i = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("start fetching content...");
                return this.f24551oBRSAaY;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public final void mo27242EcrQTnpuWeUzy(String str, String str2, boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                JSONArray jSONArrayOptJSONArray = this.f24537ixm.optJSONArray(str);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    if (str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                        if (!z || !jSONObjectOptJSONObject.optBoolean("uses_media_view", false)) {
                            length = i;
                            break;
                        }
                        return;
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("template_id", str2);
                    jSONObject.put("uses_media_view", z);
                    jSONObject.put("timestamp_ms", com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
                    jSONArrayOptJSONArray.put(length, jSONObject);
                    this.f24537ixm.put(str, jSONArrayOptJSONArray);
                } catch (JSONException e) {
                    int i2 = zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not update native advanced settings", e);
                }
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putString("native_advanced_settings", this.f24537ixm.toString());
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public final void mo27243npuWeUzy(boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24531lCixm == z) {
                    return;
                }
                this.f24531lCixm = z;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putBoolean("content_url_opted_out", z);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcey mo27244YbLdHgwGPDjtfZsN() {
        zzcey zzceyVar;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29585puWeUzyh)).booleanValue() && this.f24544zyhKq.m32251fZsNJMl()) {
                    Iterator it = this.f24538ixm.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
                zzceyVar = this.f24544zyhKq;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzceyVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public final int mo27246MlCixm() {
        int i;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            i = this.f24532ZsNJMlCixm;
        }
        return i;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public final void mo27247(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
            m27258RSAaYb();
            synchronized (this.f24541zyhKqkFVOX) {
                try {
                    if (this.f24539EcrQTnpuWeUz.equals(str)) {
                        return;
                    }
                    this.f24539EcrQTnpuWeUz = str;
                    SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                    if (editor != null) {
                        editor.putString("linked_ad_unit", str);
                        this.f24548qkFVOXoBRSAaY.apply();
                    }
                    m27260jtfZsNJMlC();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public final void mo27248sNJMlCixm(long j) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24526EcrQTnpuWeU == j) {
                    return;
                }
                this.f24526EcrQTnpuWeU = j;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putLong("first_ad_req_time_ms", j);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m27260jtfZsNJMlC() {
        zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzh
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f24517hKqkFVOX.m27259zyhKqkFVOX();
            }
        });
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo27249zyhKqkFVOX() {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                this.f24537ixm = new JSONObject();
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.remove("native_advanced_settings");
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo27250oBRSAaY() {
        int i;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            i = this.f24549OXoBRSAaYbL;
        }
        return i;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final String mo27251Cixm() {
        String str;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            str = this.f24539EcrQTnpuWeUz;
        }
        return str;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final long mo27252jtfZsNJMlC() {
        long j;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            j = this.f24552jtfZsNJMlC;
        }
        return j;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo27253Cixm(String str) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
                if (str != null && !str.equals(this.f24544zyhKq.m32250RSAaYb())) {
                    this.f24544zyhKq = new zzcey(str, jMo28736zyhKqkFVOX);
                    SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                    if (editor != null) {
                        editor.putString("app_settings_json", str);
                        this.f24548qkFVOXoBRSAaY.putLong("app_settings_last_update_ms", jMo28736zyhKqkFVOX);
                        this.f24548qkFVOXoBRSAaY.apply();
                    }
                    m27260jtfZsNJMlC();
                    Iterator it = this.f24538ixm.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                this.f24544zyhKq.m32256zyhKqkFVOX(jMo28736zyhKqkFVOX);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public final boolean mo27254tfZsNJMlCixm() {
        boolean z;
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            z = this.f24530zyhKqkFVO;
        }
        return z;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final void mo27255fZsNJMl(int i) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24550zyhKqkFVOX == i) {
                    return;
                }
                this.f24550zyhKqkFVOX = i;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putInt("request_in_session_count", i);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final boolean mo27256hKqkFVOX() {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                SharedPreferences sharedPreferences = this.f24546jtfZsNJMlC;
                boolean z = false;
                if (sharedPreferences == null) {
                    return false;
                }
                if (sharedPreferences.getLong("topics_consent_expiry_time_ms", 0L) < System.currentTimeMillis()) {
                    return false;
                }
                if (this.f24546jtfZsNJMlC.getBoolean("is_topics_ad_personalization_allowed", false) && !this.f24542YbLdHgwGPDjtfZsN) {
                    z = true;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo27227XoBRSAaYbLdH(boolean z) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                if (this.f24530zyhKqkFVO) {
                    return;
                }
                this.f24530zyhKqkFVO = true;
                SharedPreferences.Editor editor = this.f24548qkFVOXoBRSAaY;
                if (editor != null) {
                    editor.putBoolean(RUOsaeAVubb.Rkq, true);
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo27245qkFVOXoBRSAaY(String str) {
        m27258RSAaYb();
        synchronized (this.f24541zyhKqkFVOX) {
            try {
                this.f24522DjtfZs = str;
                if (this.f24548qkFVOXoBRSAaY != null) {
                    if (str.equals(IlwauBJaofeFM.WzXMUsDuMdKwf)) {
                        this.f24548qkFVOXoBRSAaY.remove("IABTCF_TCString");
                    } else {
                        this.f24548qkFVOXoBRSAaY.putString("IABTCF_TCString", str);
                    }
                    this.f24548qkFVOXoBRSAaY.apply();
                }
                m27260jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
