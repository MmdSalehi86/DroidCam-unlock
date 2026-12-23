package com.google.android.gms.internal.consent_sdk;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzsc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzsp f45910zyhKqkFVOX;

    static {
        int i = zzpc.f45747zyhKqkFVOX;
        f45910zyhKqkFVOX = new zzsr();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m42033EcrQTnpuWeUzy(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41884jtfZsNJMlC(i, list, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m42034DjtfZs(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iM41853oBRSAaY = 0;
            while (i < size) {
                iM41853oBRSAaY += zzpv.m41853oBRSAaY(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM41853oBRSAaY;
        }
        zzqn zzqnVar = (zzqn) list;
        int iM41853oBRSAaY2 = 0;
        while (i < size) {
            iM41853oBRSAaY2 += zzpv.m41853oBRSAaY(zzqnVar.m41957RSAaYb(i));
            i++;
        }
        return iM41853oBRSAaY2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m42035RSAaYb(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41873RSAaYbLdHgwGP(i, list, z);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m42036fZsNJMl(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzpv.m41850RSAaYb(i << 3) + 8);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m42037EcrQTnpuWeU(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iM41853oBRSAaY = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iM41853oBRSAaY += zzpv.m41853oBRSAaY((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iM41853oBRSAaY;
        }
        zzre zzreVar = (zzre) list;
        int iM41853oBRSAaY2 = 0;
        while (i < size) {
            long jM41973RSAaYb = zzreVar.m41973RSAaYb(i);
            iM41853oBRSAaY2 += zzpv.m41853oBRSAaY((jM41973RSAaYb >> 63) ^ (jM41973RSAaYb + jM41973RSAaYb));
            i++;
        }
        return iM41853oBRSAaY2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m42038lCixm(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static void m42039VOXoBRSAa(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41878YbLdHgw(i, list, z);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m42040RSAaY(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41883AaYbLdHgwGPDjtfZ(i, list, z);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m42041zyhKqkFVO(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41856EcrQTnpuWeUzy(i, list, z);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m42042lCixm(zzsp zzspVar, Object obj, Object obj2) {
        zzqm zzqmVar = (zzqm) obj;
        zzsq zzsqVarM42086oBRSAaY = zzqmVar.zzc;
        zzsq zzsqVar = ((zzqm) obj2).zzc;
        if (!zzsq.m42085ixm().equals(zzsqVar)) {
            if (zzsq.m42085ixm().equals(zzsqVarM42086oBRSAaY)) {
                zzsqVarM42086oBRSAaY = zzsq.m42086oBRSAaY(zzsqVarM42086oBRSAaY, zzsqVar);
            } else {
                zzsqVarM42086oBRSAaY.m42088RSAaYb(zzsqVar);
            }
        }
        zzqmVar.zzc = zzsqVarM42086oBRSAaY;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m42043sNJMlCixm(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41876ixm(i, list, z);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static zzsp m42044DjtfZsNJMl() {
        return f45910zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m42045RSAaYbLdHgwGP(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iM41850RSAaYb = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iM41850RSAaYb += zzpv.m41850RSAaYb((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iM41850RSAaYb;
        }
        zzqn zzqnVar = (zzqn) list;
        int iM41850RSAaYb2 = 0;
        while (i < size) {
            int iM41957RSAaYb = zzqnVar.m41957RSAaYb(i);
            iM41850RSAaYb2 += zzpv.m41850RSAaYb((iM41957RSAaYb >> 31) ^ (iM41957RSAaYb + iM41957RSAaYb));
            i++;
        }
        return iM41850RSAaYb2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m42046qkFVOXoB(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iM41853oBRSAaY = 0;
            while (i < size) {
                iM41853oBRSAaY += zzpv.m41853oBRSAaY(((Long) list.get(i)).longValue());
                i++;
            }
            return iM41853oBRSAaY;
        }
        zzre zzreVar = (zzre) list;
        int iM41853oBRSAaY2 = 0;
        while (i < size) {
            iM41853oBRSAaY2 += zzpv.m41853oBRSAaY(zzreVar.m41973RSAaYb(i));
            i++;
        }
        return iM41853oBRSAaY2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m42047ixm(zzqb zzqbVar, Object obj, Object obj2) {
        if (((zzqk) obj2).zzb.f45782zyhKqkFVOX.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m42048ixm(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41861lCixm(i, list, z);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m42049EcrQTnpuWeUz(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41869ZsNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m42050puWeUzyhK(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzpv.m41850RSAaYb(i << 3) + 4);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m42051zyhKqkFVOX(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41859RSAaYb(i, list, z);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m42052YbLdHgwGPDjtfZsN(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m42053LdHgwGPDjtfZsNJM(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41863VOXoBRSAa(i, list, z);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m42054zyhKq(int i, Object obj, zzsa zzsaVar) {
        int iM41850RSAaYb;
        int iMo41797ixm;
        int iM41850RSAaYb2;
        int i2 = i << 3;
        if (obj instanceof zzra) {
            iM41850RSAaYb = zzpv.m41850RSAaYb(i2);
            iMo41797ixm = ((zzra) obj).m41967zyhKqkFVOX();
            iM41850RSAaYb2 = zzpv.m41850RSAaYb(iMo41797ixm);
        } else {
            iM41850RSAaYb = zzpv.m41850RSAaYb(i2);
            iMo41797ixm = ((zzpa) obj).mo41797ixm(zzsaVar);
            iM41850RSAaYb2 = zzpv.m41850RSAaYb(iMo41797ixm);
        }
        return iM41850RSAaYb + iM41850RSAaYb2 + iMo41797ixm;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m42055AaYbLdHgwGPDjtfZ(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41870sNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m42056jtfZsNJMlC(int i, zzrq zzrqVar, zzsa zzsaVar) {
        int iM41850RSAaYb = zzpv.m41850RSAaYb(i << 3);
        return iM41850RSAaYb + iM41850RSAaYb + ((zzpa) zzrqVar).mo41797ixm(zzsaVar);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m42057xm(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41857DjtfZs(i, list, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m42058qkFVOXoBRSAaY(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iM41853oBRSAaY = 0;
            while (i < size) {
                iM41853oBRSAaY += zzpv.m41853oBRSAaY(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM41853oBRSAaY;
        }
        zzqn zzqnVar = (zzqn) list;
        int iM41853oBRSAaY2 = 0;
        while (i < size) {
            iM41853oBRSAaY2 += zzpv.m41853oBRSAaY(zzqnVar.m41957RSAaYb(i));
            i++;
        }
        return iM41853oBRSAaY2;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m42059OXoBRSAaYbL(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iM41853oBRSAaY = 0;
            while (i < size) {
                iM41853oBRSAaY += zzpv.m41853oBRSAaY(((Long) list.get(i)).longValue());
                i++;
            }
            return iM41853oBRSAaY;
        }
        zzre zzreVar = (zzre) list;
        int iM41853oBRSAaY2 = 0;
        while (i < size) {
            iM41853oBRSAaY2 += zzpv.m41853oBRSAaY(zzreVar.m41973RSAaYb(i));
            i++;
        }
        return iM41853oBRSAaY2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m42060zyhKqkFVOX(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iM41850RSAaYb = 0;
            while (i < size) {
                iM41850RSAaYb += zzpv.m41850RSAaYb(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM41850RSAaYb;
        }
        zzqn zzqnVar = (zzqn) list;
        int iM41850RSAaYb2 = 0;
        while (i < size) {
            iM41850RSAaYb2 += zzpv.m41850RSAaYb(zzqnVar.m41957RSAaYb(i));
            i++;
        }
        return iM41850RSAaYb2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m42061oBRSAaY(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m42062jtfZsNJMlC(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41880zyhKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m42063hKqkFVOX(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.mo41866zyhKqkFVO(i, list, z);
    }
}
