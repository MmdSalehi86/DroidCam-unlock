package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgv {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhf f47209zyhKqkFVOX;

    static {
        int i = zzdt.f47039zyhKqkFVOX;
        f47209zyhKqkFVOX = new zzhh();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m44342EcrQTnpuWeUzy(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44145RSAaYb(i, list, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m44343DjtfZs(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static void m44344lCixm(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44166zyhKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m44345RSAaYb(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44146fZsNJMl(i, list, z);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m44346fZsNJMl(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m44347EcrQTnpuWeU(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfh)) {
            int iM44135EcrQTnpuWeUz = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iM44135EcrQTnpuWeUz += zzen.m44135EcrQTnpuWeUz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iM44135EcrQTnpuWeUz;
        }
        zzfh zzfhVar = (zzfh) list;
        int iM44135EcrQTnpuWeUz2 = 0;
        while (i < size) {
            int iM44253RSAaYb = zzfhVar.m44253RSAaYb(i);
            iM44135EcrQTnpuWeUz2 += zzen.m44135EcrQTnpuWeUz((iM44253RSAaYb >> 31) ^ (iM44253RSAaYb + iM44253RSAaYb));
            i++;
        }
        return iM44135EcrQTnpuWeUz2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m44348lCixm(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzen.m44135EcrQTnpuWeUz(i << 3) + 4);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static void m44349VOXoBRSAa(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44156sNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m44350RSAaY(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44150VOXoBRSAa(i, list, z);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m44351zyhKqkFVO(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44168LdHgwGPDjtfZsNJM(i, list, z);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Object m44352lCixm(Object obj, int i, int i2, Object obj2, zzhf zzhfVar) {
        if (obj2 == null) {
            obj2 = zzhfVar.mo44395zyhKqkFVOX(obj);
        }
        ((zzhg) obj2).m44402fZsNJMl(i << 3, Long.valueOf(i2));
        return obj2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m44353sNJMlCixm(zzhf zzhfVar, Object obj, Object obj2) {
        zzfg zzfgVar = (zzfg) obj;
        zzhg zzhgVarM44398oBRSAaY = zzfgVar.zzc;
        zzhg zzhgVar = ((zzfg) obj2).zzc;
        if (!zzhg.m44396ixm().equals(zzhgVar)) {
            if (zzhg.m44396ixm().equals(zzhgVarM44398oBRSAaY)) {
                zzhgVarM44398oBRSAaY = zzhg.m44398oBRSAaY(zzhgVarM44398oBRSAaY, zzhgVar);
            } else {
                zzhgVarM44398oBRSAaY.m44401RSAaYb(zzhgVar);
            }
        }
        zzfgVar.zzc = zzhgVarM44398oBRSAaY;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m44354DjtfZsNJMl(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfy)) {
            int iM44136zyhKqkFVOX = 0;
            while (i < size) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Long) list.get(i)).longValue());
                i++;
            }
            return iM44136zyhKqkFVOX;
        }
        zzfy zzfyVar = (zzfy) list;
        int iM44136zyhKqkFVOX2 = 0;
        while (i < size) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfyVar.m44271RSAaYb(i));
            i++;
        }
        return iM44136zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m44355RSAaYbLdHgwGP(int i, Object obj, zzgt zzgtVar) {
        int iM44135EcrQTnpuWeUz;
        int iMo44067ixm;
        int iM44135EcrQTnpuWeUz2;
        int i2 = i << 3;
        if (obj instanceof zzfu) {
            iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(i2);
            iMo44067ixm = ((zzfu) obj).m44265zyhKqkFVOX();
            iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(iMo44067ixm);
        } else {
            iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(i2);
            iMo44067ixm = ((zzdr) obj).mo44067ixm(zzgtVar);
            iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(iMo44067ixm);
        }
        return iM44135EcrQTnpuWeUz + iM44135EcrQTnpuWeUz2 + iMo44067ixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m44356qkFVOXoB(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfh)) {
            int iM44136zyhKqkFVOX = 0;
            while (i < size) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM44136zyhKqkFVOX;
        }
        zzfh zzfhVar = (zzfh) list;
        int iM44136zyhKqkFVOX2 = 0;
        while (i < size) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfhVar.m44253RSAaYb(i));
            i++;
        }
        return iM44136zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static zzhf m44357ixm() {
        return f47209zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m44358ixm(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44171jtfZsNJMlC(i, list, z);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m44359EcrQTnpuWeUz(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44178hKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m44360puWeUzyhK(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfh)) {
            int iM44136zyhKqkFVOX = 0;
            while (i < size) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM44136zyhKqkFVOX;
        }
        zzfh zzfhVar = (zzfh) list;
        int iM44136zyhKqkFVOX2 = 0;
        while (i < size) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfhVar.m44253RSAaYb(i));
            i++;
        }
        return iM44136zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m44361zyhKqkFVOX(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44142EcrQTnpuWeUzy(i, list, z);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m44362YbLdHgwGPDjtfZsN(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzen.m44135EcrQTnpuWeUz(i << 3) + 8);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m44363LdHgwGPDjtfZsNJM(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44153zyhKqkFVO(i, list, z);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m44364zyhKq(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfy)) {
            int iM44136zyhKqkFVOX = 0;
            while (i < size) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Long) list.get(i)).longValue());
                i++;
            }
            return iM44136zyhKqkFVOX;
        }
        zzfy zzfyVar = (zzfy) list;
        int iM44136zyhKqkFVOX2 = 0;
        while (i < size) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfyVar.m44271RSAaYb(i));
            i++;
        }
        return iM44136zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m44365AaYbLdHgwGPDjtfZ(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44143DjtfZs(i, list, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m44366jtfZsNJMlC(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m44367xm(zzet zzetVar, Object obj, Object obj2) {
        if (((zzfd) obj2).zzb.f47084zyhKqkFVOX.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m44368qkFVOXoBRSAaY(int i, zzgj zzgjVar, zzgt zzgtVar) {
        int iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(i << 3);
        return iM44135EcrQTnpuWeUz + iM44135EcrQTnpuWeUz + ((zzdr) zzgjVar).mo44067ixm(zzgtVar);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m44369OXoBRSAaYbL(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfh)) {
            int iM44135EcrQTnpuWeUz = 0;
            while (i < size) {
                iM44135EcrQTnpuWeUz += zzen.m44135EcrQTnpuWeUz(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM44135EcrQTnpuWeUz;
        }
        zzfh zzfhVar = (zzfh) list;
        int iM44135EcrQTnpuWeUz2 = 0;
        while (i < size) {
            iM44135EcrQTnpuWeUz2 += zzen.m44135EcrQTnpuWeUz(zzfhVar.m44253RSAaYb(i));
            i++;
        }
        return iM44135EcrQTnpuWeUz2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m44370zyhKqkFVOX(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfy)) {
            int iM44136zyhKqkFVOX = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iM44136zyhKqkFVOX;
        }
        zzfy zzfyVar = (zzfy) list;
        int iM44136zyhKqkFVOX2 = 0;
        while (i < size) {
            long jM44271RSAaYb = zzfyVar.m44271RSAaYb(i);
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX((jM44271RSAaYb >> 63) ^ (jM44271RSAaYb + jM44271RSAaYb));
            i++;
        }
        return iM44136zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m44371oBRSAaY(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44169zyhKq(i, list, z);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m44372jtfZsNJMlC(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44170AaYbLdHgwGPDjtfZ(i, list, z);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m44373hKqkFVOX(int i, List list, zzhs zzhsVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.mo44161ixm(i, list, z);
    }
}
