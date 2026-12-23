package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzbpq f30741zyhKqkFVOX = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpo
        @Override // com.google.android.gms.internal.ads.zzbpq
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
            zzcmg zzcmgVar = (zzcmg) obj;
            zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzcmgVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                boolean z = true;
                if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                map2.put(str2, boolValueOf);
                StringBuilder sb = new StringBuilder(str2.length() + 14 + boolValueOf.toString().length());
                sb.append("/canOpenURLs;");
                sb.append(str2);
                sb.append(";");
                sb.append(boolValueOf);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
            }
            ((zzbsm) zzcmgVar).mo31706XoBRSAaYbLdH("openableURLs", map2);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzbpq f30724EcrQTnpuWeUzy = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpf
        @Override // com.google.android.gms.internal.ads.zzbpq
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
            zzcmg zzcmgVar = (zzcmg) obj;
            zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30292EcrQTnpuWeUz)).booleanValue()) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("canOpenAppGmsgHandler disabled.");
                return;
            }
            String str = (String) map.get("package_name");
            if (TextUtils.isEmpty(str)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Package name missing in canOpenApp GMSG.");
                return;
            }
            HashMap map2 = new HashMap();
            Boolean boolValueOf = Boolean.valueOf(zzcmgVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
            map2.put(str, boolValueOf);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13 + boolValueOf.toString().length());
            sb.append("/canOpenApp;");
            sb.append(str);
            sb.append(";");
            sb.append(boolValueOf);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
            ((zzbsm) zzcmgVar).mo31706XoBRSAaYbLdH("openableApp", map2);
        }
    };

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzbpq f30738ixm = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpg
        @Override // com.google.android.gms.internal.ads.zzbpq
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
            zzbpp.m31643oBRSAaY((zzcmg) obj, map);
        }
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzbpq f30726RSAaYb = new zzbox();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzbpq f30751oBRSAaY = new zzboy();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzbpq f30746jtfZsNJMlC = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpl
        @Override // com.google.android.gms.internal.ads.zzbpq
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
            zzcmg zzcmgVar = (zzcmg) obj;
            zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
            String str = (String) map.get("u");
            if (str == null) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL missing from httpTrack GMSG.");
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30188qkFVOXoBRSAaY)).booleanValue() && str.isEmpty()) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL is empty from httpTrack GMSG.");
            } else {
                zzckl zzcklVar = (zzckl) zzcmgVar;
                new com.google.android.gms.ads.internal.util.zzbt(zzcmgVar.getContext(), ((zzcmo) zzcmgVar).mo32491RSAaYbLdHgwGP().f24340hKqkFVOX, str, null, zzcklVar.mo32669eUzyhK() != null ? zzcklVar.mo32669eUzyhK().f39357Cixm : null).mo27124EcrQTnpuWeUzy();
            }
        }
    };

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final zzbpq f30748qkFVOXoBRSAaY = new zzboz();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzbpq f30740puWeUzyhK = new zzbpa();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zzbpq f30729lCixm = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpm
        @Override // com.google.android.gms.internal.ads.zzbpq
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
            zzcmn zzcmnVar = (zzcmn) obj;
            zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i = Integer.parseInt(str);
                int i2 = Integer.parseInt(str2);
                int i3 = Integer.parseInt(str3);
                zzbap zzbapVarMo32696sNJMlCixm = zzcmnVar.mo32696sNJMlCixm();
                if (zzbapVarMo32696sNJMlCixm != null) {
                    zzbapVarMo32696sNJMlCixm.m30683EcrQTnpuWeUzy().mo27361RSAaYb(i, i2, i3);
                }
            } catch (NumberFormatException unused) {
                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse touch parameters from gmsg.");
            }
        }
    };

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final zzbpq f30727fZsNJMl = new zzbpb();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final zzbpq f30742YbLdHgwGPDjtfZsN = new zzbpc();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final zzbpq f30725DjtfZs = new zzcio();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final zzbpq f30736qkFVOXoB = new zzcip();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final zzbpq f30744zyhKq = new zzboj();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final zzbqh f30735RSAaYbLdHgwGP = new zzbqh();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final zzbpq f30728EcrQTnpuWeU = new zzbpd();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final zzbpq f30750zyhKqkFVOX = new zzbpe();

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final zzbpq f30749OXoBRSAaYbL = new zzbok();

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final zzbpq f30734DjtfZsNJMl = new zzbol();

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final zzbpq f30737ixm = new zzbom();

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final zzbpq f30732lCixm = new zzbon();

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final zzbpq f30747xm = new zzboo();

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final zzbpq f30733sNJMlCixm = new zzbop();

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static final zzbpq f30745AaYbLdHgwGPDjtfZ = new zzboq();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final zzbpq f30752hKqkFVOX = new zzbor();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zzbpq f30739EcrQTnpuWeUz = new zzbos();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final zzbpq f30730VOXoBRSAa = new zzbot();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zzbpq f30731RSAaY = new zzbov();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzbpq f30743LdHgwGPDjtfZsNJM = new zzbow();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzbpq m31639EcrQTnpuWeUzy(final zzdky zzdkyVar, final zzctj zzctjVar) {
        return new zzbpq() { // from class: com.google.android.gms.internal.ads.zzbpk
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                zzcku zzckuVar = (zzcku) obj;
                zzbpp.m31641ixm(map, zzdkyVar);
                final String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL missing from click GMSG.");
                    return;
                }
                final zzctj zzctjVar2 = zzctjVar;
                zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(zzbpp.m31642zyhKqkFVOX(zzckuVar, str));
                zzhbe zzhbeVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzbpn
                    @Override // com.google.android.gms.internal.ads.zzhbe
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj2) {
                        zzctj zzctjVar3;
                        String str2 = (String) obj2;
                        zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
                        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29546kFVOXoB)).booleanValue() && (zzctjVar3 = zzctjVar2) != null && zzctj.m33200ixm(str)) ? zzctjVar3.m33201EcrQTnpuWeUzy(str2, com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK()) : zzhbw.m37807zyhKqkFVOX(str2);
                    }
                };
                zzhcg zzhcgVar = zzcfr.f31541zyhKqkFVOX;
                zzhbw.m37812OXoBRSAaYbL((zzhbo) zzhbw.m37798fZsNJMl(zzhboVarM37791LdHgwGPDjtfZsNJM, zzhbeVar, zzhcgVar), new zzbou(zzckuVar), zzhcgVar);
            }
        };
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m31641ixm(Map map, zzdky zzdkyVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30347vIEcrQTnpuWeU)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzdkyVar != null) {
            zzdkyVar.mo32737lCixm();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m31642zyhKqkFVOX(zzcku zzckuVar, String str) {
        Uri uriM30684RSAaYb = Uri.parse(str);
        try {
            zzbap zzbapVarMo32696sNJMlCixm = zzckuVar.mo32696sNJMlCixm();
            zzflc zzflcVarMo32710MlCixm = zzckuVar.mo32710MlCixm();
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30362ixm)).booleanValue() || zzflcVarMo32710MlCixm == null) {
                if (zzbapVarMo32696sNJMlCixm != null && zzbapVarMo32696sNJMlCixm.m30686zyhKqkFVOX(uriM30684RSAaYb)) {
                    uriM30684RSAaYb = zzbapVarMo32696sNJMlCixm.m30684RSAaYb(uriM30684RSAaYb, zzckuVar.getContext(), zzckuVar.mo32711ixm(), zzckuVar.mo32494puWeUzyhK());
                }
            } else if (zzbapVarMo32696sNJMlCixm != null && zzbapVarMo32696sNJMlCixm.m30686zyhKqkFVOX(uriM30684RSAaYb)) {
                uriM30684RSAaYb = zzflcVarMo32710MlCixm.m35726zyhKqkFVOX(uriM30684RSAaYb, zzckuVar.getContext(), zzckuVar.mo32711ixm(), zzckuVar.mo32494puWeUzyhK());
            }
        } catch (zzbaq unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
        }
        Map map = new HashMap();
        if (zzckuVar.mo32669eUzyhK() != null) {
            map = zzckuVar.mo32669eUzyhK().f39288yhKqkFVOXoB;
        }
        final String strM32219EcrQTnpuWeUzy = zzceb.m32219EcrQTnpuWeUzy(uriM30684RSAaYb, zzckuVar.getContext(), map);
        long jLongValue = ((Long) zzbkp.f30551oBRSAaY.m31482oBRSAaY()).longValue();
        if (jLongValue <= 0 || jLongValue > 261210000) {
            return zzhbw.m37807zyhKqkFVOX(strM32219EcrQTnpuWeUzy);
        }
        zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(zzckuVar.mo32703xm());
        zzbph zzbphVar = new zzgta() { // from class: com.google.android.gms.internal.ads.zzbph
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
                if (!((Boolean) zzbkp.f30545lCixm.m31482oBRSAaY()).booleanValue()) {
                    return "failure_click_attok";
                }
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "prepareClickUrl.attestation1");
                return "failure_click_attok";
            }
        };
        zzhcg zzhcgVar = zzcfr.f31540puWeUzyhK;
        return (zzhbo) zzhbw.m37811qkFVOXoBRSAaY((zzhbo) zzhbw.m37808YbLdHgwGPDjtfZsN((zzhbo) zzhbw.m37811qkFVOXoBRSAaY(zzhboVarM37791LdHgwGPDjtfZsNJM, Throwable.class, zzbphVar, zzhcgVar), new zzgta() { // from class: com.google.android.gms.internal.ads.zzbpi
            /* JADX WARN: Code duplicated, block: B:16:0x004f  */
            /* JADX WARN: Code duplicated, block: B:19:0x0059  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                String str2;
                String str3;
                Uri uri;
                String str4 = (String) obj;
                zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
                String strReplace = strM32219EcrQTnpuWeUzy;
                if (str4 != null) {
                    if (((Boolean) zzbkp.f30549jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(strReplace).getHost();
                        for (int i2 = 0; i2 < 3; i2++) {
                            if (host.endsWith(strArr[i2])) {
                                str2 = (String) zzbkp.f30548zyhKqkFVOX.m31482oBRSAaY();
                                str3 = (String) zzbkp.f30543EcrQTnpuWeUzy.m31482oBRSAaY();
                                if (!TextUtils.isEmpty(str2)) {
                                    strReplace = strReplace.replace(str2, str4);
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    uri = Uri.parse(strReplace);
                                    if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                        break;
                                    }
                                    return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                                }
                                break;
                            }
                        }
                    } else {
                        str2 = (String) zzbkp.f30548zyhKqkFVOX.m31482oBRSAaY();
                        str3 = (String) zzbkp.f30543EcrQTnpuWeUzy.m31482oBRSAaY();
                        if (!TextUtils.isEmpty(str2)) {
                            strReplace = strReplace.replace(str2, str4);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            uri = Uri.parse(strReplace);
                            if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                            }
                        }
                    }
                }
                return strReplace;
            }
        }, zzhcgVar), Throwable.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzbpj
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
                if (((Boolean) zzbkp.f30545lCixm.m31482oBRSAaY()).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "prepareClickUrl.attestation2");
                }
                return strM32219EcrQTnpuWeUzy;
            }
        }, zzhcgVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ void m31643oBRSAaY(zzcmg zzcmgVar, Map map) {
        Intent uri;
        PackageManager packageManager = zzcmgVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString("m");
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString("c");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        ResolveInfo resolveInfoResolveActivity = null;
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e) {
                                String strValueOf = String.valueOf(strOptString7);
                                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error parsing the url: ".concat(strValueOf), e);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        Intent intent = uri;
                        try {
                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                        } catch (NullPointerException e2) {
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e2, intent.toString());
                        }
                        try {
                            jSONObject.put(strOptString, resolveInfoResolveActivity != null);
                        } catch (JSONException e3) {
                            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error constructing openable urls response.", e3);
                        }
                    } catch (JSONException e4) {
                        int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error parsing the intent data.", e4);
                    }
                }
                ((zzbsm) zzcmgVar).mo31707zyhKqkFVOX("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzbsm) zzcmgVar).mo31707zyhKqkFVOX("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzbsm) zzcmgVar).mo31707zyhKqkFVOX("openableIntents", new JSONObject());
        }
    }
}
