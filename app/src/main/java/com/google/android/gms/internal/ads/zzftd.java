package com.google.android.gms.internal.ads;

import android.content.Context;
import com.applovin.mediation.AppLovinUtils;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzftd {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdzl f39910zyhKqkFVOX;

    public zzftd(zzdzl zzdzlVar, Context context) {
        this.f39910zyhKqkFVOX = zzdzlVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36191EcrQTnpuWeUzy(Map map, long j, String str) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "start_preload");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("sp_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", "1");
        for (AdFormat adFormat : map.keySet()) {
            String strValueOf = String.valueOf(adFormat.name().toLowerCase(Locale.ENGLISH));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm(strValueOf.concat("_count"), Integer.toString(((Integer) map.get(adFormat)).intValue()));
        }
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m36192DjtfZs(long j, AdFormat adFormat, int i) {
        m36210xm("pda", j, null, null, adFormat, -1, -1, i, "2");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36193RSAaYb(int i, int i2, long j, Long l, String str, zzftk zzftkVar, String str2) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("plaac_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "is_ad_available");
        if (zzftkVar != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
        }
        if (l != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("plaay_ts", Long.toString(l.longValue()));
        }
        if (str != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", str);
        }
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", str2);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m36194fZsNJMl(long j, zzftk zzftkVar, int i, String str) {
        m36198sNJMlCixm("pae", "paeo_ts", j, i, 0, null, zzftkVar, str);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m36195EcrQTnpuWeU(int i, long j, String str, String str2, AdFormat adFormat, int i2) {
        m36210xm("pnav", j, str, str2, adFormat, i2, i, 1, "2");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m36196lCixm(long j, String str, zzftk zzftkVar, int i, int i2, String str2) {
        m36198sNJMlCixm("paa", "pano_ts", j, i, i2, str, zzftkVar, str2);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m36197lCixm(long j, AdFormat adFormat, String str, String str2) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "poac");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, str2);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", str);
        if (adFormat != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        }
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m36198sNJMlCixm(String str, String str2, long j, int i, int i2, String str3, zzftk zzftkVar, String str4) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(str2, Long.toString(j));
        if (zzftkVar != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
        }
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", str);
        if (str3 != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", str3);
        }
        if (i >= 0) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        }
        if (i2 >= 0) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        }
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", str4);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m36199DjtfZsNJMl(long j, int i, int i2) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "acmlr");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pat", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("mpl", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pas", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m36200RSAaYbLdHgwGP(long j, String str, String str2, AdFormat adFormat, int i, int i2) {
        m36210xm("pgc", j, str, str2, adFormat, i, i2, 1, "2");
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m36201qkFVOXoB(long j, String str, String str2, AdFormat adFormat, int i, int i2) {
        m36210xm("pd", j, str, str2, adFormat, i, i2, 1, "2");
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m36202ixm(long j, AdFormat adFormat, String str, String str2) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "poact");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, str2);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", str);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("poact_ts", Long.toString(j));
        if (adFormat != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        }
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m36204puWeUzyhK(long j, int i, int i2, String str, zzftk zzftkVar, String str2) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ppla_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "poll_ad");
        if (str != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", str);
        }
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", str2);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m36206YbLdHgwGPDjtfZsN(long j, zzftk zzftkVar, com.google.android.gms.ads.internal.client.zze zzeVar, int i, int i2, String str) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "pftla");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pftlat_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pftlaec", Integer.toString(zzeVar.f24039hKqkFVOX));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", str);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m36207zyhKq(AdFormat adFormat, long j, int i) {
        m36210xm("pgcs", j, null, null, adFormat, -1, -1, i, "2");
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m36208AaYbLdHgwGPDjtfZ(String str, long j, String str2, String str3, AdFormat adFormat, int i, int i2, int i3, int i4, int i5) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", str);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pat", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", str2);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, str3);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("tpcnt", Integer.toString(i4));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("mpl", Integer.toString(i5));
        if (adFormat != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        }
        if (i3 > 0) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("nptr", Integer.toString(i3));
        }
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m36209jtfZsNJMlC(long j, zzftk zzftkVar, int i, int i2, String str) {
        m36198sNJMlCixm("poll_ad", "ppac_ts", j, i, i2, null, zzftkVar, str);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m36210xm(String str, long j, String str2, String str3, AdFormat adFormat, int i, int i2, int i3, String str4) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", str);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pat", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cache_size", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pas", Integer.toString(i3));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", "2");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, str3);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", str2);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m36211qkFVOXoBRSAaY(long j, int i, int i2, String str, zzftk zzftkVar, String str2) {
        m36198sNJMlCixm("poll_ad", "psvroc_ts", j, i, i2, str, zzftkVar, str2);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m36212OXoBRSAaYbL(long j, String str, String str2, AdFormat adFormat, int i, int i2, int i3, int i4, int i5) {
        m36208AaYbLdHgwGPDjtfZ("acmpr", j, str, str2, adFormat, i, i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m36213zyhKqkFVOX(long j, String str, String str2, AdFormat adFormat, int i, int i2, int i3, int i4) {
        m36208AaYbLdHgwGPDjtfZ("acmpa", j, str, str2, adFormat, i, i2, 0, i3, i4);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m36214oBRSAaY(long j, String str) {
        m36198sNJMlCixm("poll_ad", "ppacwe_ts", j, -1, -1, null, null, "2");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36203ixm(int i, int i2, long j, zzftk zzftkVar) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", hMPwF.blErzbdPrdkg);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cs_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("orig_ma", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i2));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", "1");
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m36205zyhKqkFVOX(int i, long j, zzftk zzftkVar, String str) {
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39910zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(NucPvexsjct.orZxSmZHzk, "start_preload");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("sp_ts", Long.toString(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", zzftkVar.m36239EcrQTnpuWeUzy());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzftkVar.m36241zyhKqkFVOX());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pid", zzftkVar.m36240ixm());
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("max_ads", Integer.toString(i));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("pv", str);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }
}
