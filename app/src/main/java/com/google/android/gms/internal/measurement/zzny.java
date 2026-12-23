package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzny {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzoh f46690zyhKqkFVOX;

    static {
        zznt zzntVar = zznt.f46679ixm;
        f46690zyhKqkFVOX = new zzoj();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m43524EcrQTnpuWeUzy(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m43525DjtfZs(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43313fZsNJMl(i, list, z);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m43526RSAaYb(zzoh zzohVar, Object obj, Object obj2) {
        zzme zzmeVar = (zzme) obj;
        zzoi zzoiVarM43578ixm = zzmeVar.zzc;
        zzoi zzoiVar = ((zzme) obj2).zzc;
        if (!zzoi.m43579zyhKqkFVOX().equals(zzoiVar)) {
            if (zzoi.m43579zyhKqkFVOX().equals(zzoiVarM43578ixm)) {
                zzoiVarM43578ixm = zzoi.m43578ixm(zzoiVarM43578ixm, zzoiVar);
            } else {
                zzoiVarM43578ixm.m43580DjtfZs(zzoiVar);
            }
        }
        zzmeVar.zzc = zzoiVarM43578ixm;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m43527fZsNJMl(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43337zyhKq(i, list, z);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m43528EcrQTnpuWeU(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43320zyhKqkFVO(i, list, z);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m43529lCixm(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43342OXoBRSAaYbL(i, list, z);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static int m43530VOXoBRSAa(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int m43531RSAaY(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzll.m43301ZsNJMlCixm(i << 3) + 4);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m43532zyhKqkFVO(int i, Object obj, zznw zznwVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzmv)) {
            return zzll.m43301ZsNJMlCixm(i2) + zzll.m43300RSAaYb((zznl) obj, zznwVar);
        }
        int iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(i2);
        int iM43437EcrQTnpuWeUzy = ((zzmv) obj).m43437EcrQTnpuWeUzy();
        return iM43301ZsNJMlCixm + zzll.m43301ZsNJMlCixm(iM43437EcrQTnpuWeUzy) + iM43437EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int m43533lCixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmz)) {
            int iM43304zyhKqkFVOX = 0;
            while (i < size) {
                iM43304zyhKqkFVOX += zzll.m43304zyhKqkFVOX(((Long) list.get(i)).longValue());
                i++;
            }
            return iM43304zyhKqkFVOX;
        }
        zzmz zzmzVar = (zzmz) list;
        int iM43304zyhKqkFVOX2 = 0;
        while (i < size) {
            iM43304zyhKqkFVOX2 += zzll.m43304zyhKqkFVOX(zzmzVar.mo43430x6428a58a(i));
            i++;
        }
        return iM43304zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static int m43534sNJMlCixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmf)) {
            int iM43304zyhKqkFVOX = 0;
            while (i < size) {
                iM43304zyhKqkFVOX += zzll.m43304zyhKqkFVOX(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM43304zyhKqkFVOX;
        }
        zzmf zzmfVar = (zzmf) list;
        int iM43304zyhKqkFVOX2 = 0;
        while (i < size) {
            iM43304zyhKqkFVOX2 += zzll.m43304zyhKqkFVOX(zzmfVar.m43427EcrQTnpuWeUz(i));
            i++;
        }
        return iM43304zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m43535DjtfZsNJMl(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43339jtfZsNJMlC(i, list, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m43536RSAaYbLdHgwGP(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43327RSAaYbLdHgwGP(i, list, z);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m43537qkFVOXoB(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43329Cixm(i, list, z);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m43538ixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmz)) {
            int iM43304zyhKqkFVOX = 0;
            while (i < size) {
                iM43304zyhKqkFVOX += zzll.m43304zyhKqkFVOX(((Long) list.get(i)).longValue());
                i++;
            }
            return iM43304zyhKqkFVOX;
        }
        zzmz zzmzVar = (zzmz) list;
        int iM43304zyhKqkFVOX2 = 0;
        while (i < size) {
            iM43304zyhKqkFVOX2 += zzll.m43304zyhKqkFVOX(zzmzVar.mo43430x6428a58a(i));
            i++;
        }
        return iM43304zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m43539ixm(zzlr zzlrVar, Object obj, Object obj2) {
        if (((zzmb) obj2).zzb.f46559zyhKqkFVOX.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static int m43540EcrQTnpuWeUz(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmf)) {
            int iM43301ZsNJMlCixm = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iM43301ZsNJMlCixm += zzll.m43301ZsNJMlCixm((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iM43301ZsNJMlCixm;
        }
        zzmf zzmfVar = (zzmf) list;
        int iM43301ZsNJMlCixm2 = 0;
        while (i < size) {
            int iM43427EcrQTnpuWeUz = zzmfVar.m43427EcrQTnpuWeUz(i);
            iM43301ZsNJMlCixm2 += zzll.m43301ZsNJMlCixm((iM43427EcrQTnpuWeUz >> 31) ^ (iM43427EcrQTnpuWeUz + iM43427EcrQTnpuWeUz));
            i++;
        }
        return iM43301ZsNJMlCixm2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m43541puWeUzyhK(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43334zyhKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzoh m43542zyhKqkFVOX() {
        return f46690zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m43543YbLdHgwGPDjtfZsN(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43309EcrQTnpuWeUzy(i, list, z);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m43544LdHgwGPDjtfZsNJM(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m43545zyhKq(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43324sNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static int m43546AaYbLdHgwGPDjtfZ(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmf)) {
            int iM43304zyhKqkFVOX = 0;
            while (i < size) {
                iM43304zyhKqkFVOX += zzll.m43304zyhKqkFVOX(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM43304zyhKqkFVOX;
        }
        zzmf zzmfVar = (zzmf) list;
        int iM43304zyhKqkFVOX2 = 0;
        while (i < size) {
            iM43304zyhKqkFVOX2 += zzll.m43304zyhKqkFVOX(zzmfVar.m43427EcrQTnpuWeUz(i));
            i++;
        }
        return iM43304zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m43547jtfZsNJMlC(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43312RSAaYb(i, list, z);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m43548xm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmz)) {
            int iM43304zyhKqkFVOX = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iM43304zyhKqkFVOX += zzll.m43304zyhKqkFVOX((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iM43304zyhKqkFVOX;
        }
        zzmz zzmzVar = (zzmz) list;
        int iM43304zyhKqkFVOX2 = 0;
        while (i < size) {
            long jMo43430x6428a58a = zzmzVar.mo43430x6428a58a(i);
            iM43304zyhKqkFVOX2 += zzll.m43304zyhKqkFVOX((jMo43430x6428a58a >> 63) ^ (jMo43430x6428a58a + jMo43430x6428a58a));
            i++;
        }
        return iM43304zyhKqkFVOX2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m43549qkFVOXoBRSAaY(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43332EcrQTnpuWeUz(i, list, z);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m43550OXoBRSAaYbL(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43316EcrQTnpuWeU(i, list, z);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m43551zyhKqkFVOX(int i, List list, zzou zzouVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzouVar.mo43315lCixm(i, list, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Object m43552oBRSAaY(Object obj, int i, int i2, Object obj2, zzoh zzohVar) {
        if (obj2 == null) {
            obj2 = zzohVar.mo43576zyhKqkFVOX(obj);
        }
        ((zzoi) obj2).m43586YbLdHgwGPDjtfZsN(i << 3, Long.valueOf(i2));
        return obj2;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static int m43553jtfZsNJMlC(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzll.m43301ZsNJMlCixm(i << 3) + 8);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m43554hKqkFVOX(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzmf)) {
            int iM43301ZsNJMlCixm = 0;
            while (i < size) {
                iM43301ZsNJMlCixm += zzll.m43301ZsNJMlCixm(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM43301ZsNJMlCixm;
        }
        zzmf zzmfVar = (zzmf) list;
        int iM43301ZsNJMlCixm2 = 0;
        while (i < size) {
            iM43301ZsNJMlCixm2 += zzll.m43301ZsNJMlCixm(zzmfVar.m43427EcrQTnpuWeUz(i));
            i++;
        }
        return iM43301ZsNJMlCixm2;
    }
}
