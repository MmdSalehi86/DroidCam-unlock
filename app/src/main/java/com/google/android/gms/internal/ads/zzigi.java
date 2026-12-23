package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzigi {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzigt f43558zyhKqkFVOX;

    static {
        int i = zzicn.f43314zyhKqkFVOX;
        f43558zyhKqkFVOX = new zzigv();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m39761EcrQTnpuWeUzy(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m39762DjtfZs(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39500RSAaYb(i, list, z);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static int m39763lCixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzifd)) {
            int iM39491RSAaYb = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iM39491RSAaYb += zzidj.m39491RSAaYb((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iM39491RSAaYb;
        }
        zzifd zzifdVar = (zzifd) list;
        int iM39491RSAaYb2 = 0;
        while (i < size) {
            long jM39670x6428a58a = zzifdVar.m39670x6428a58a(i);
            iM39491RSAaYb2 += zzidj.m39491RSAaYb((jM39670x6428a58a >> 63) ^ (jM39670x6428a58a + jM39670x6428a58a));
            i++;
        }
        return iM39491RSAaYb2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m39764RSAaYb(int i, Object obj, zzigh zzighVar) {
        int iM39492ixm;
        int iMo39284qkFVOXoB;
        int iM39492ixm2;
        int i2 = i << 3;
        if (obj instanceof zziez) {
            iM39492ixm = zzidj.m39492ixm(i2);
            iMo39284qkFVOXoB = ((zziez) obj).m39656EcrQTnpuWeUzy();
            iM39492ixm2 = zzidj.m39492ixm(iMo39284qkFVOXoB);
        } else {
            iM39492ixm = zzidj.m39492ixm(i2);
            iMo39284qkFVOXoB = ((zzicj) obj).mo39284qkFVOXoB(zzighVar);
            iM39492ixm2 = zzidj.m39492ixm(iMo39284qkFVOXoB);
        }
        return iM39492ixm + iM39492ixm2 + iMo39284qkFVOXoB;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Object m39765fZsNJMl(Object obj, int i, List list, zziek zziekVar, Object obj2, zzigt zzigtVar) {
        if (zziekVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zziekVar.mo30322ZsNJMlCixm(iIntValue)) {
                    obj2 = m39786YbLdHgwGPDjtfZsN(obj, i, iIntValue, obj2, zzigtVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (zziekVar.mo30322ZsNJMlCixm(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m39786YbLdHgwGPDjtfZsN(obj, i, iIntValue2, obj2, zzigtVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m39766EcrQTnpuWeU(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39525zyhKq(i, list, z);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m39767lCixm(zzigt zzigtVar, Object obj, Object obj2) {
        zziee zzieeVar = (zziee) obj;
        zzigu zziguVarM39831ixm = zzieeVar.zzt;
        zzigu zziguVar = ((zziee) obj2).zzt;
        if (!zzigu.m39832zyhKqkFVOX().equals(zziguVar)) {
            if (zzigu.m39832zyhKqkFVOX().equals(zziguVarM39831ixm)) {
                zziguVarM39831ixm = zzigu.m39831ixm(zziguVarM39831ixm, zziguVar);
            } else {
                zziguVarM39831ixm.m39833DjtfZs(zziguVar);
            }
        }
        zzieeVar.zzt = zziguVarM39831ixm;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int m39768EcrQTnpuWeU(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzief)) {
            int iM39491RSAaYb = 0;
            while (i < size) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM39491RSAaYb;
        }
        zzief zziefVar = (zzief) list;
        int iM39491RSAaYb2 = 0;
        while (i < size) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zziefVar.mo39642EcrQTnpuWeUz(i));
            i++;
        }
        return iM39491RSAaYb2;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static void m39769VOXoBRSAa(int i, List list, zzihi zzihiVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39516qkFVOXoB(i, list);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m39770RSAaY(int i, List list, zzihi zzihiVar, zzigh zzighVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzidk) zzihiVar).mo39502OXoBRS(i, list.get(i2), zzighVar);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static int m39771XoBRSAaYbLdHgw(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzief)) {
            int iM39492ixm = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iM39492ixm += zzidj.m39492ixm((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iM39492ixm;
        }
        zzief zziefVar = (zzief) list;
        int iM39492ixm2 = 0;
        while (i < size) {
            int iMo39642EcrQTnpuWeUz = zziefVar.mo39642EcrQTnpuWeUz(i);
            iM39492ixm2 += zzidj.m39492ixm((iMo39642EcrQTnpuWeUz >> 31) ^ (iMo39642EcrQTnpuWeUz + iMo39642EcrQTnpuWeUz));
            i++;
        }
        return iM39492ixm2;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m39772zyhKqkFVO(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzifd)) {
            int iM39491RSAaYb = 0;
            while (i < size) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Long) list.get(i)).longValue());
                i++;
            }
            return iM39491RSAaYb;
        }
        zzifd zzifdVar = (zzifd) list;
        int iM39491RSAaYb2 = 0;
        while (i < size) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zzifdVar.m39670x6428a58a(i));
            i++;
        }
        return iM39491RSAaYb2;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m39773lCixm(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39515RSAaYbLdHgwGP(i, list, z);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static int m39774eUzyhK(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static int m39775ZsNJMlCixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzief)) {
            int iM39491RSAaYb = 0;
            while (i < size) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM39491RSAaYb;
        }
        zzief zziefVar = (zzief) list;
        int iM39491RSAaYb2 = 0;
        while (i < size) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zziefVar.mo39642EcrQTnpuWeUz(i));
            i++;
        }
        return iM39491RSAaYb2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m39776sNJMlCixm(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39503lCixm(i, list, z);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m39777DjtfZsNJMl(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39517Cixm(i, list, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m39778RSAaYbLdHgwGP(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39530OXoBRSAaYbL(i, list, z);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m39779qkFVOXoB(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39520EcrQTnpuWeUz(i, list, z);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static int m39780Cixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzief)) {
            int iM39492ixm = 0;
            while (i < size) {
                iM39492ixm += zzidj.m39492ixm(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM39492ixm;
        }
        zzief zziefVar = (zzief) list;
        int iM39492ixm2 = 0;
        while (i < size) {
            iM39492ixm2 += zzidj.m39492ixm(zziefVar.mo39642EcrQTnpuWeUz(i));
            i++;
        }
        return iM39492ixm2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m39781ixm(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39512sNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m39782ixm(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzidj.m39492ixm(i << 3) + 8);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m39783EcrQTnpuWeUz(int i, List list, zzihi zzihiVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39506RSAaY(i, list);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m39784puWeUzyhK(zzidp zzidpVar, Object obj, Object obj2) {
        if (((zziea) obj2).zza.f43388zyhKqkFVOX.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m39785zyhKqkFVOX(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzidj.m39492ixm(i << 3) + 4);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Object m39786YbLdHgwGPDjtfZsN(Object obj, int i, int i2, Object obj2, zzigt zzigtVar) {
        if (obj2 == null) {
            obj2 = zzigtVar.mo39824puWeUzyhK(obj);
        }
        zzigtVar.mo39825zyhKqkFVOX(obj2, i, i2);
        return obj2;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m39787LdHgwGPDjtfZsNJM(int i, List list, zzihi zzihiVar, zzigh zzighVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzidk) zzihiVar).mo39521YbLdHgw(i, list.get(i2), zzighVar);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m39788zyhKq(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39523zyhKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m39789AaYbLdHgwGPDjtfZ(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39504EcrQTnpuWeU(i, list, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzigt m39790jtfZsNJMlC() {
        return f43558zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m39791xm(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39508zyhKqkFVO(i, list, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m39792qkFVOXoBRSAaY(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m39793OXoBRSAaYbL(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39501fZsNJMl(i, list, z);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m39794zyhKqkFVOX(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39497EcrQTnpuWeUzy(i, list, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m39795oBRSAaY(int i, zzifp zzifpVar, zzigh zzighVar) {
        int iM39492ixm = zzidj.m39492ixm(i << 3);
        return iM39492ixm + iM39492ixm + ((zzicj) zzifpVar).mo39284qkFVOXoB(zzighVar);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static int m39796jtfZsNJMlC(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzifd)) {
            int iM39491RSAaYb = 0;
            while (i < size) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Long) list.get(i)).longValue());
                i++;
            }
            return iM39491RSAaYb;
        }
        zzifd zzifdVar = (zzifd) list;
        int iM39491RSAaYb2 = 0;
        while (i < size) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zzifdVar.m39670x6428a58a(i));
            i++;
        }
        return iM39491RSAaYb2;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m39797hKqkFVOX(int i, List list, zzihi zzihiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzihiVar.mo39527jtfZsNJMlC(i, list, z);
    }
}
