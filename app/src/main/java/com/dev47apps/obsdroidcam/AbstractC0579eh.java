package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0579eh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Class f18931zyhKqkFVOX = m20189RSAaY();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Ko f18929EcrQTnpuWeUzy = m20213LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Ko f18930ixm = new Mo();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m20174EcrQTnpuWeUzy(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static void m20175vIEcrQTnpuWeU(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20532LdHgwGPDjtfZsNJM(i, list, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m20176DjtfZs(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1136r)) {
            int iM23508xm = 0;
            while (i < size) {
                iM23508xm += AbstractC1792zyhKqkFVOX.m23508xm(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM23508xm;
        }
        C1136r c1136r = (C1136r) list;
        int iM23508xm2 = 0;
        while (i < size) {
            iM23508xm2 += AbstractC1792zyhKqkFVOX.m23508xm(c1136r.m21285EcrQTnpuWeU(i));
            i++;
        }
        return iM23508xm2;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static void m20177lCixm(L4 l4, Object obj, Object obj2, long j) {
        Uo.m19126ixm(obj, j, l4.mo18003zyhKqkFVOX(Uo.m19108ZsNJMlCixm(obj, j), Uo.m19108ZsNJMlCixm(obj2, j)));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m20178RSAaYb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20223oBRSAaY = m20223oBRSAaY(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20223oBRSAaY) : iM20223oBRSAaY + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static void m20179(int i, List list, InterfaceC0769is interfaceC0769is) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20503DjtfZs(i, list);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m20180fZsNJMl(int i, List list, InterfaceC0346Vg interfaceC0346Vg) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM23490DjtfZsNJMl = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iM23490DjtfZsNJMl += AbstractC1792zyhKqkFVOX.m23490DjtfZsNJMl(i, (InterfaceC0830k8) list.get(i2), interfaceC0346Vg);
        }
        return iM23490DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static void m20181xb13f1487(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20528YbLdHgw(i, list, z);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m20182EcrQTnpuWeU(int i, List list, InterfaceC0346Vg interfaceC0346Vg) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            iM23477OXoBRS += AbstractC1792zyhKqkFVOX.m23481VOXoBRSAa((InterfaceC0830k8) list.get(i2), interfaceC0346Vg);
        }
        return iM23477OXoBRS;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m20183OXoBRS(int i, List list, InterfaceC0769is interfaceC0769is) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20507xb13f1487(i, list);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m20184lCixm(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static void m20185zyhKq(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20519sNJMlCixm(i, list, z);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static void m20186EcrQTnpuWeU(Class cls) {
        Class cls2;
        if (!BRSAaYbLdHgw.class.isAssignableFrom(cls) && (cls2 = f18931zyhKqkFVOX) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static Object m20187VOXoBRSAa(Object obj, int i, List list, J.oBRSAaY obrsaay, Object obj2, Ko ko) {
        if (obrsaay == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!obrsaay.isInRange(iIntValue)) {
                    obj2 = m20190XoBRSAaYbLdHgw(obj, i, iIntValue, obj2, ko);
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
            if (obrsaay.isInRange(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m20190XoBRSAaYbLdHgw(obj, i, iIntValue2, obj2, ko);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static void m20188LdHgwGPDjtfZ(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20534AaYbLdHgwGPDjtfZ(i, list, z);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static Class m20189RSAaY() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static Object m20190XoBRSAaYbLdHgw(Object obj, int i, int i2, Object obj2, Ko ko) {
        if (obj2 == null) {
            obj2 = ko.mo17969jtfZsNJMlC(obj);
        }
        ko.mo17973oBRSAaY(obj2, i, i2);
        return obj2;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m20191zyhKqkFVO(AaYbLdHgwGPDjt aaYbLdHgwGPDjt, Object obj, Object obj2) {
        AbstractC2504fZsNJMlCix abstractC2504fZsNJMlCixMo24840ixm = aaYbLdHgwGPDjt.mo24840ixm(obj2);
        if (abstractC2504fZsNJMlCixMo24840ixm.m25923jtfZsNJMlC()) {
            return;
        }
        aaYbLdHgwGPDjt.mo24837RSAaYb(obj).m25917fZsNJMl(abstractC2504fZsNJMlCixMo24840ixm);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int m20192lCixm(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) * size;
        if (!(list instanceof InterfaceC1499z2)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iM23477OXoBRS += obj instanceof EcrQTnpuWeUzyhK ? AbstractC1792zyhKqkFVOX.m23502puWeUzyhK((EcrQTnpuWeUzyhK) obj) : AbstractC1792zyhKqkFVOX.m23501YbLdHgw((String) obj);
                i2++;
            }
            return iM23477OXoBRS;
        }
        InterfaceC1499z2 interfaceC1499z2 = (InterfaceC1499z2) list;
        while (i2 < size) {
            Object objMo18576vIEcrQTnpuWeU = interfaceC1499z2.mo18576vIEcrQTnpuWeU(i2);
            iM23477OXoBRS += objMo18576vIEcrQTnpuWeU instanceof EcrQTnpuWeUzyhK ? AbstractC1792zyhKqkFVOX.m23502puWeUzyhK((EcrQTnpuWeUzyhK) objMo18576vIEcrQTnpuWeU) : AbstractC1792zyhKqkFVOX.m23501YbLdHgw((String) objMo18576vIEcrQTnpuWeU);
            i2++;
        }
        return iM23477OXoBRS;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static Ko m20193eUzyhK() {
        return f18929EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static void m20194ZsNJMlCixm(Ko ko, Object obj, Object obj2) {
        ko.mo17958EcrQTnpuWeU(obj, ko.mo17967YbLdHgwGPDjtfZsN(ko.mo17970qkFVOXoBRSAaY(obj), ko.mo17970qkFVOXoBRSAaY(obj2)));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static int m20195sNJMlCixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1136r)) {
            int iM23513VOXoBRSAaYb = 0;
            while (i < size) {
                iM23513VOXoBRSAaYb += AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM23513VOXoBRSAaYb;
        }
        C1136r c1136r = (C1136r) list;
        int iM23513VOXoBRSAaYb2 = 0;
        while (i < size) {
            iM23513VOXoBRSAaYb2 += AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(c1136r.m21285EcrQTnpuWeU(i));
            i++;
        }
        return iM23513VOXoBRSAaYb2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m20196DjtfZsNJMl(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20205ixm = m20205ixm(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20205ixm) : iM20205ixm + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static void m20197x6428a58a(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20508EcrQTnpuWeU(i, list, z);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static Ko m20198OXoBRSAa() {
        return f18930ixm;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static void m20199YbLdHgwGPDjtfZsN(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20530zyhKqkFVOX(i, list, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m20200RSAaYbLdHgwGP(int i, Object obj, InterfaceC0346Vg interfaceC0346Vg) {
        return AbstractC1792zyhKqkFVOX.m23499EcrQTnpuWeUz(i, (InterfaceC0830k8) obj, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static void m20201Cixm(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20513RSAaY(i, list, z);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m20202qkFVOXoB(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iM20216zyhKq = m20216zyhKq(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20216zyhKq) : iM20216zyhKq + (list.size() * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static void m20203sNJMlCixm(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20527EcrQTnpuWeUz(i, list, z);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static boolean m20204Cixm(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m20205ixm(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof P3)) {
            int iM23487eUzyhK = 0;
            while (i < size) {
                iM23487eUzyhK += AbstractC1792zyhKqkFVOX.m23487eUzyhK(((Long) list.get(i)).longValue());
                i++;
            }
            return iM23487eUzyhK;
        }
        P3 p3 = (P3) list;
        int iM23487eUzyhK2 = 0;
        while (i < size) {
            iM23487eUzyhK2 += AbstractC1792zyhKqkFVOX.m23487eUzyhK(p3.m18411EcrQTnpuWeU(i));
            i++;
        }
        return iM23487eUzyhK2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m20206ixm(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM23477OXoBRS = size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iM23477OXoBRS += AbstractC1792zyhKqkFVOX.m23502puWeUzyhK((EcrQTnpuWeUzyhK) list.get(i2));
        }
        return iM23477OXoBRS;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static Object m20207EcrQTnpuWeUz(Object obj, int i, List list, J.RSAaYb rSAaYb, Object obj2, Ko ko) {
        if (rSAaYb == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (rSAaYb.findValueByNumber(iIntValue) == null) {
                    obj2 = m20190XoBRSAaYbLdHgw(obj, i, iIntValue, obj2, ko);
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
            if (rSAaYb.findValueByNumber(iIntValue2) != null) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m20190XoBRSAaYbLdHgw(obj, i, iIntValue2, obj2, ko);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static void m20208YbLdHgwG(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20511EcrQTnpuWeU(i, list, z);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m20209YbLdHgw(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20512VOXoBRSAa(i, list, z);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m20210puWeUzyhK(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(size * 8) : size * AbstractC1792zyhKqkFVOX.m23493RSAaYbLdHgwGP(i, 0L);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m20211zyhKqkFVOX(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(size) : size * AbstractC1792zyhKqkFVOX.m23512oBRSAaY(i, true);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m20212YbLdHgwGPDjtfZsN(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20176DjtfZs = m20176DjtfZs(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20176DjtfZs) : iM20176DjtfZs + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static Ko m20213LdHgwGPDjtfZsNJM() {
        try {
            Class clsM20226jtfZsNJMlC = m20226jtfZsNJMlC();
            if (clsM20226jtfZsNJMlC == null) {
                return null;
            }
            return (Ko) clsM20226jtfZsNJMlC.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static void m20214MlCixm(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20529puWeUzyhK(i, list, z);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static void m20215ixm(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20514XoBRSAaYbLdHgw(i, list, z);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m20216zyhKq(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof P3)) {
            int iM23506AaYbLdHgwGPDjtfZ = 0;
            while (i < size) {
                iM23506AaYbLdHgwGPDjtfZ += AbstractC1792zyhKqkFVOX.m23506AaYbLdHgwGPDjtfZ(((Long) list.get(i)).longValue());
                i++;
            }
            return iM23506AaYbLdHgwGPDjtfZ;
        }
        P3 p3 = (P3) list;
        int iM23506AaYbLdHgwGPDjtfZ2 = 0;
        while (i < size) {
            iM23506AaYbLdHgwGPDjtfZ2 += AbstractC1792zyhKqkFVOX.m23506AaYbLdHgwGPDjtfZ(p3.m18411EcrQTnpuWeU(i));
            i++;
        }
        return iM23506AaYbLdHgwGPDjtfZ2;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static int m20217AaYbLdHgwGPDjtfZ(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20229hKqkFVOX = m20229hKqkFVOX(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20229hKqkFVOX) : iM20229hKqkFVOX + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m20218jtfZsNJMlC(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(size * 4) : size * AbstractC1792zyhKqkFVOX.m23494qkFVOXoB(i, 0);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m20219xm(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20195sNJMlCixm = m20195sNJMlCixm(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20195sNJMlCixm) : iM20195sNJMlCixm + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m20220qkFVOXoBRSAaY(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m20221OXoBRSAaYbL(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1136r)) {
            int iM23496Cixm = 0;
            while (i < size) {
                iM23496Cixm += AbstractC1792zyhKqkFVOX.m23496Cixm(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM23496Cixm;
        }
        C1136r c1136r = (C1136r) list;
        int iM23496Cixm2 = 0;
        while (i < size) {
            iM23496Cixm2 += AbstractC1792zyhKqkFVOX.m23496Cixm(c1136r.m21285EcrQTnpuWeU(i));
            i++;
        }
        return iM23496Cixm2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m20222zyhKqkFVOX(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM20221OXoBRSAaYbL = m20221OXoBRSAaYbL(list);
        return z ? AbstractC1792zyhKqkFVOX.m23477OXoBRS(i) + AbstractC1792zyhKqkFVOX.m23517hKqkFVOX(iM20221OXoBRSAaYbL) : iM20221OXoBRSAaYbL + (size * AbstractC1792zyhKqkFVOX.m23477OXoBRS(i));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m20223oBRSAaY(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1136r)) {
            int iM23472DjtfZs = 0;
            while (i < size) {
                iM23472DjtfZs += AbstractC1792zyhKqkFVOX.m23472DjtfZs(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM23472DjtfZs;
        }
        C1136r c1136r = (C1136r) list;
        int iM23472DjtfZs2 = 0;
        while (i < size) {
            iM23472DjtfZs2 += AbstractC1792zyhKqkFVOX.m23472DjtfZs(c1136r.m21285EcrQTnpuWeU(i));
            i++;
        }
        return iM23472DjtfZs2;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static void m20224VOXoBRSAaYb(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20517eUzyhK(i, list, z);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static void m20225Cixm(int i, List list, InterfaceC0769is interfaceC0769is, InterfaceC0346Vg interfaceC0346Vg) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20506fZsNJMl(i, list, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static Class m20226jtfZsNJMlC() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static void m20227Cixm(int i, List list, InterfaceC0769is interfaceC0769is, InterfaceC0346Vg interfaceC0346Vg) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20504lCixm(i, list, interfaceC0346Vg);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static void m20228tfZsNJMlCixm(int i, List list, InterfaceC0769is interfaceC0769is, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0769is.mo20535jtfZsNJMlC(i, list, z);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m20229hKqkFVOX(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof P3)) {
            int iM23479zyhKq = 0;
            while (i < size) {
                iM23479zyhKq += AbstractC1792zyhKqkFVOX.m23479zyhKq(((Long) list.get(i)).longValue());
                i++;
            }
            return iM23479zyhKq;
        }
        P3 p3 = (P3) list;
        int iM23479zyhKq2 = 0;
        while (i < size) {
            iM23479zyhKq2 += AbstractC1792zyhKqkFVOX.m23479zyhKq(p3.m18411EcrQTnpuWeU(i));
            i++;
        }
        return iM23479zyhKq2;
    }
}
