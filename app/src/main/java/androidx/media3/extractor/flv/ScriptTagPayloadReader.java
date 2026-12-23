package androidx.media3.extractor.flv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DiscardingTrackOutput;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f12030EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long[] f12031RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long[] f12032ixm;

    public ScriptTagPayloadReader() {
        super(new DiscardingTrackOutput());
        this.f12030EcrQTnpuWeUzy = -9223372036854775807L;
        this.f12032ixm = new long[0];
        this.f12031RSAaYb = new long[0];
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static HashMap m12297DjtfZs(ParsableByteArray parsableByteArray) {
        HashMap map = new HashMap();
        while (true) {
            String strM12304zyhKq = m12304zyhKq(parsableByteArray);
            int iM12300RSAaYbLdHgwGP = m12300RSAaYbLdHgwGP(parsableByteArray);
            if (iM12300RSAaYbLdHgwGP == 9) {
                return map;
            }
            Object objM12302puWeUzyhK = m12302puWeUzyhK(parsableByteArray, iM12300RSAaYbLdHgwGP);
            if (objM12302puWeUzyhK != null) {
                map.put(strM12304zyhKq, objM12302puWeUzyhK);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Double m12298fZsNJMl(ParsableByteArray parsableByteArray) {
        return Double.valueOf(Double.longBitsToDouble(parsableByteArray.m8237VOXoBRSAa()));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Date m12299lCixm(ParsableByteArray parsableByteArray) {
        Date date = new Date((long) m12298fZsNJMl(parsableByteArray).doubleValue());
        parsableByteArray.m8261ixm(2);
        return date;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m12300RSAaYbLdHgwGP(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m8236EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static ArrayList m12301qkFVOXoB(ParsableByteArray parsableByteArray) {
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        ArrayList arrayList = new ArrayList(iM8247OXoBRSAa);
        for (int i = 0; i < iM8247OXoBRSAa; i++) {
            Object objM12302puWeUzyhK = m12302puWeUzyhK(parsableByteArray, m12300RSAaYbLdHgwGP(parsableByteArray));
            if (objM12302puWeUzyhK != null) {
                arrayList.add(objM12302puWeUzyhK);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Object m12302puWeUzyhK(ParsableByteArray parsableByteArray, int i) {
        if (i == 0) {
            return m12298fZsNJMl(parsableByteArray);
        }
        if (i == 1) {
            return m12305qkFVOXoBRSAaY(parsableByteArray);
        }
        if (i == 2) {
            return m12304zyhKq(parsableByteArray);
        }
        if (i == 3) {
            return m12297DjtfZs(parsableByteArray);
        }
        if (i == 8) {
            return m12303YbLdHgwGPDjtfZsN(parsableByteArray);
        }
        if (i == 10) {
            return m12301qkFVOXoB(parsableByteArray);
        }
        if (i != 11) {
            return null;
        }
        return m12299lCixm(parsableByteArray);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static HashMap m12303YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray) {
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        HashMap map = new HashMap(iM8247OXoBRSAa);
        for (int i = 0; i < iM8247OXoBRSAa; i++) {
            String strM12304zyhKq = m12304zyhKq(parsableByteArray);
            Object objM12302puWeUzyhK = m12302puWeUzyhK(parsableByteArray, m12300RSAaYbLdHgwGP(parsableByteArray));
            if (objM12302puWeUzyhK != null) {
                map.put(strM12304zyhKq, objM12302puWeUzyhK);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static String m12304zyhKq(ParsableByteArray parsableByteArray) {
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        parsableByteArray.m8261ixm(iM8233OXoBRS);
        return new String(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM8233OXoBRS);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Boolean m12305qkFVOXoBRSAaY(ParsableByteArray parsableByteArray) {
        return Boolean.valueOf(parsableByteArray.m8236EcrQTnpuWeU() == 1);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo12287EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long m12306RSAaYb() {
        return this.f12030EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo12288ixm(ParsableByteArray parsableByteArray, long j) {
        if (m12300RSAaYbLdHgwGP(parsableByteArray) != 2 || !"onMetaData".equals(m12304zyhKq(parsableByteArray)) || parsableByteArray.m8258zyhKqkFVOX() == 0 || m12300RSAaYbLdHgwGP(parsableByteArray) != 8) {
            return false;
        }
        HashMap mapM12303YbLdHgwGPDjtfZsN = m12303YbLdHgwGPDjtfZsN(parsableByteArray);
        Object obj = mapM12303YbLdHgwGPDjtfZsN.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f12030EcrQTnpuWeUzy = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM12303YbLdHgwGPDjtfZsN.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f12032ixm = new long[size];
                this.f12031RSAaYb = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f12032ixm = new long[0];
                        this.f12031RSAaYb = new long[0];
                        break;
                    }
                    this.f12032ixm[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f12031RSAaYb[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long[] m12307jtfZsNJMlC() {
        return this.f12032ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long[] m12308oBRSAaY() {
        return this.f12031RSAaYb;
    }
}
