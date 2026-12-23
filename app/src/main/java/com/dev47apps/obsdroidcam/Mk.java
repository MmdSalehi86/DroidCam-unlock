package com.dev47apps.obsdroidcam;

import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Mk extends Lk {
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static /* synthetic */ String m18194EcrQTnpuWeU(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m18193lCixm(str, str2, str3, z);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static Comparator m18195VOXoBRSAa(C1345vk c1345vk) {
        N.m18278jtfZsNJMlC(c1345vk, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        N.m18281oBRSAaY(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m18196RSAaY(String str, int i, String str2, int i2, int i3, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static boolean m18197XoBRSAaYbLdHgw(String str, String str2, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "prefix");
        return !z ? str.startsWith(str2) : m18196RSAaY(str, 0, str2, 0, str2.length(), z);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String m18198zyhKqkFVO(String str, char c, char c2, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            N.m18281oBRSAaY(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (AbstractC2004RSAaYbLdHgwGPDjtf.m24443RSAaYb(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static String m18199lCixm(char[] cArr) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static /* synthetic */ boolean m18200eUzyhK(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m18204Cixm(str, str2, i, z);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static /* synthetic */ String m18201ZsNJMlCixm(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m18198zyhKqkFVO(str, c, c2, z);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m18202sNJMlCixm(byte[] bArr) {
        N.m18278jtfZsNJMlC(bArr, "<this>");
        return new String(bArr, EcrQTnpu.f22756EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static /* synthetic */ boolean m18203OXoBRSAa(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m18197XoBRSAaYbLdHgw(str, str2, z);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static boolean m18204Cixm(String str, String str2, int i, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "prefix");
        return !z ? str.startsWith(str2, i) : m18196RSAaY(str, i, str2, 0, str2.length(), z);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static boolean m18205EcrQTnpuWeUz(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static /* synthetic */ boolean m18206LdHgwGPDjtfZsNJM(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        return m18196RSAaY(str, i, str2, i2, i3, z);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m18207AaYbLdHgwGPDjtfZ(String str, String str2, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "suffix");
        return !z ? str.endsWith(str2) : m18196RSAaY(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static String m18208xm(char[] cArr, int i, int i2) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        AbstractC1745zyhKqkFVO.Companion.m23301zyhKqkFVOX(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static String m18209jtfZsNJMlC(CharSequence charSequence, int i) {
        N.m18278jtfZsNJMlC(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append(charSequence);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        N.m18273ixm(string);
        return string;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* synthetic */ boolean m18210hKqkFVOX(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m18207AaYbLdHgwGPDjtfZ(str, str2, z);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final String m18193lCixm(String str, String str2, String str3, boolean z) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, GbCuehJmsKna.AFtHpCSuNDXJ);
        N.m18278jtfZsNJMlC(str3, "newValue");
        int i = 0;
        int iM18524YbLdHgwG = Pk.m18524YbLdHgwG(str, str2, 0, z);
        if (iM18524YbLdHgwG < 0) {
            return str;
        }
        int length = str2.length();
        int iM17451EcrQTnpuWeUzy = AbstractC0218Fe.m17451EcrQTnpuWeUzy(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iM18524YbLdHgwG);
            sb.append(str3);
            i = iM18524YbLdHgwG + length;
            if (iM18524YbLdHgwG >= str.length()) {
                break;
            }
            iM18524YbLdHgwG = Pk.m18524YbLdHgwG(str, str2, iM18524YbLdHgwG + iM17451EcrQTnpuWeUzy, z);
        } while (iM18524YbLdHgwG > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }
}
