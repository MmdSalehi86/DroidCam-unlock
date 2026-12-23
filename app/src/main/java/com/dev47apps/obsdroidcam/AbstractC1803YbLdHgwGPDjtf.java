package com.dev47apps.obsdroidcam;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲢãふæᶂYᖪÐ㼆b㽩Ó㯲Lⴠd㷠Hᡂì㞒gᗯwᶳá㑒G㭿P㜼D㿻jᨴÇ〳tጢâợÛ㚲f㥝Á, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1803YbLdHgwGPDjtf extends AbstractC2188Cixm {
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static Object m23609lCixm(Object[] objArr, int i) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static /* synthetic */ String m23610xb13f1487(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            interfaceC1907DjtfZs = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = interfaceC1907DjtfZs;
        return m23611OXoBRS(objArr, charSequence, charSequence2, charSequence3, i, charSequence5, interfaceC1907DjtfZs2);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final String m23611OXoBRS(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        return ((StringBuilder) m23628YbLdHgw(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC1907DjtfZs)).toString();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final Collection m23612zyhKq(Object[] objArr, Collection collection) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final int m23613EcrQTnpuWeU(char[] cArr, char c) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static boolean m23614VOXoBRSAa(short[] sArr, short s) {
        N.m18278jtfZsNJMlC(sArr, "<this>");
        return m23623OXoBRSAa(sArr, s) >= 0;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static List m23615RSAaY(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return (List) m23629LdHgwGPDjtfZsNJM(objArr, new ArrayList());
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final int m23616XoBRSAaYbLdHgw(long[] jArr, long j) {
        N.m18278jtfZsNJMlC(jArr, "<this>");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m23617zyhKqkFVO(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return objArr.length - 1;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static int m23619eUzyhK(Object[] objArr, Object obj) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (N.m18265EcrQTnpuWeUzy(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final int m23620ZsNJMlCixm(byte[] bArr, byte b) {
        N.m18278jtfZsNJMlC(bArr, "<this>");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static boolean m23621sNJMlCixm(char[] cArr, char c) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        return m23613EcrQTnpuWeU(cArr, c) >= 0;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final Set m23622x6428a58a(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m23612zyhKq(objArr, new LinkedHashSet(U4.m18932EcrQTnpuWeUzy(objArr.length))) : AbstractC0625fi.m20303zyhKqkFVOX(objArr[0]);
        }
        return AbstractC0670gi.m20364EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final int m23623OXoBRSAa(short[] sArr, short s) {
        N.m18278jtfZsNJMlC(sArr, "<this>");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static List m23624YbLdHgwGPDjtfZsN(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m23634Cixm(objArr) : AbstractC1959MlCi.m24248RSAaYb(objArr[0]);
        }
        return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static Object m23625sNJMlCixm(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final int m23626Cixm(int[] iArr, int i) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static boolean m23627EcrQTnpuWeUz(Object[] objArr, Object obj) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return m23619eUzyhK(objArr, obj) >= 0;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final Appendable m23628YbLdHgw(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) throws IOException {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(appendable, "buffer");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Ck.m17203zyhKqkFVOX(appendable, obj, interfaceC1907DjtfZs);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Collection m23629LdHgwGPDjtfZsNJM(Object[] objArr, Collection collection) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static Iterable m23630ixm(final Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return new C1558lCixm(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㜡z㨍û㳋y㔳ÅᙃÃᢥÄᑇïṷÝ㙗hᵝô㢷KᰗÏ㱧Â㫈q㬰Íⱨk㼓F㒦Vဗç㘕O㝡ÕỴØ㦅XᴸÞⵤöḖÒ㐖ä㠶o㧛Bᢠí
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC1803YbLdHgwGPDjtf.m23636Cixm(objArr);
            }
        });
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m23631AaYbLdHgwGPDjtfZ(int[] iArr, int i) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        return m23626Cixm(iArr, i) >= 0;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static char m23633VOXoBRSAaYb(char[] cArr) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static List m23634Cixm(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return new ArrayList(AbstractC2104HgwGPDjtfZsNJMl.m24811qkFVOXoBRSAaY(objArr));
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static int m23635jtfZsNJMlC(long[] jArr) {
        N.m18278jtfZsNJMlC(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final Iterator m23636Cixm(Object[] objArr) {
        return AbstractC2298HgwGPDjtfZsNJMl.m25470zyhKqkFVOX(objArr);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static boolean m23637hKqkFVOX(long[] jArr, long j) {
        N.m18278jtfZsNJMlC(jArr, "<this>");
        return m23616XoBRSAaYbLdHgw(jArr, j) >= 0;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static boolean m23632xm(byte[] bArr, byte b) {
        N.m18278jtfZsNJMlC(bArr, FVRkcAUBdBL.VWCwrGxWHVC);
        return m23620ZsNJMlCixm(bArr, b) >= 0;
    }
}
