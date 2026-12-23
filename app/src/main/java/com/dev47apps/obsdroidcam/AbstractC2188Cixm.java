package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛈þὤù㩁òⱁÿ㣳C㙼µ㾵ñ㽥åᨥiᝆx㺅m㫒Ëትë㕻ᨨ㢇ᨄᐐℲᴱᶡᖺᤞ㺇㒃, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2188Cixm extends AbstractC1680Cixm {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static byte[] m25226RSAaYb(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(bArr, "<this>");
        N.m18278jtfZsNJMlC(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static /* synthetic */ int[] m25227fZsNJMl(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        return m25238jtfZsNJMlC(iArr, iArr2, i, i2, i3);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m25228EcrQTnpuWeU(Object[] objArr, Object obj, int i, int i2) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static /* synthetic */ byte[] m25229lCixm(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return m25226RSAaYb(bArr, bArr2, i, i2, i3);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static /* synthetic */ void m25230DjtfZsNJMl(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        m25228EcrQTnpuWeU(objArr, obj, i, i2);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final void m25231RSAaYbLdHgwGP(long[] jArr, long j, int i, int i2) {
        N.m18278jtfZsNJMlC(jArr, "<this>");
        Arrays.fill(jArr, i, i2, j);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Object[] m25232qkFVOXoB(Object[] objArr, int i, int i2) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        AbstractC1971ZsNJMlC.m24305EcrQTnpuWeUzy(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        N.m18281oBRSAaY(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final void m25233ixm(Object[] objArr, Comparator comparator) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m25234ixm(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        List listM23975zyhKqkFVOX = FVOXoBR.m23975zyhKqkFVOX(objArr);
        N.m18281oBRSAaY(listM23975zyhKqkFVOX, "asList(...)");
        return listM23975zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Object[] m25235puWeUzyhK(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        N.m18278jtfZsNJMlC(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        return objArr2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static /* synthetic */ Object[] m25236YbLdHgwGPDjtfZsN(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return m25235puWeUzyhK(objArr, objArr2, i, i2, i3);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final void m25237zyhKq(int[] iArr, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int[] m25238jtfZsNJMlC(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        N.m18278jtfZsNJMlC(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static long[] m25239qkFVOXoBRSAaY(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(jArr, "<this>");
        N.m18278jtfZsNJMlC(jArr2, "destination");
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static /* synthetic */ void m25240OXoBRSAaYbL(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        m25231RSAaYbLdHgwGP(jArr, j, i, i2);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ void m25241zyhKqkFVOX(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = iArr.length;
        }
        m25237zyhKq(iArr, i, i2, i3);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static char[] m25242oBRSAaY(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(cArr, "<this>");
        N.m18278jtfZsNJMlC(cArr2, "destination");
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
        return cArr2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static byte[] m25225DjtfZs(byte[] bArr, int i, int i2) {
        N.m18278jtfZsNJMlC(bArr, SqRlGGiSd.FdRAOKvYyNfW);
        AbstractC1971ZsNJMlC.m24305EcrQTnpuWeUzy(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        N.m18281oBRSAaY(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }
}
