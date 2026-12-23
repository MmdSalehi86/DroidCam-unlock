package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    private SafeParcelReader() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static BigDecimal[] m28514EcrQTnpuWeUzy(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i3] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return bigDecimalArr;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static long[] m28515DjtfZs(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return jArrCreateLongArray;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static Integer m28516lCixm(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        m28520OXoBRS(parcel, i, iM28525XoBRSAaYbLdHgw, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static BigInteger[] m28517RSAaYb(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bigIntegerArr[i3] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return bigIntegerArr;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int[] m28518fZsNJMl(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static String m28519EcrQTnpuWeU(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return string;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m28520OXoBRS(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static float[] m28521lCixm(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return fArrCreateFloatArray;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static Long m28522EcrQTnpuWeU(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        m28520OXoBRS(parcel, i, iM28525XoBRSAaYbLdHgw, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static float m28523VOXoBRSAa(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 4);
        return parcel.readFloat();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static Float m28524RSAaY(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        m28520OXoBRS(parcel, i, iM28525XoBRSAaYbLdHgw, 4);
        return Float.valueOf(parcel.readFloat());
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static int m28525XoBRSAaYbLdHgw(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m28526zyhKqkFVO(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m28527lCixm(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static void m28528eUzyhK(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m28525XoBRSAaYbLdHgw(parcel, i));
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static long m28529ZsNJMlCixm(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static boolean m28530sNJMlCixm(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static Object[] m28531DjtfZsNJMl(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static int m28532OXoBRSAa(Parcel parcel) {
        int iM28543LdHgwGPDjtfZsNJM = m28543LdHgwGPDjtfZsNJM(parcel);
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, iM28543LdHgwGPDjtfZsNJM);
        int iM28547xm = m28547xm(iM28543LdHgwGPDjtfZsNJM);
        int iDataPosition = parcel.dataPosition();
        if (iM28547xm != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iM28543LdHgwGPDjtfZsNJM))), parcel);
        }
        int i = iM28525XoBRSAaYbLdHgw + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Parcelable m28533RSAaYbLdHgwGP(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return parcelable;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Parcel m28534qkFVOXoB(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iM28525XoBRSAaYbLdHgw);
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static short m28535Cixm(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 4);
        return (short) parcel.readInt();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static ArrayList m28536ixm(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static BigInteger m28537ixm(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return new BigInteger(bArrCreateByteArray);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static Double m28538EcrQTnpuWeUz(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        m28520OXoBRS(parcel, i, iM28525XoBRSAaYbLdHgw, 8);
        return Double.valueOf(parcel.readDouble());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static double[] m28540puWeUzyhK(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return dArrCreateDoubleArray;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static BigDecimal m28541zyhKqkFVOX(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static ArrayList m28542YbLdHgwGPDjtfZsN(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = parcel.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return arrayList;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m28543LdHgwGPDjtfZsNJM(Parcel parcel) {
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Parcel[] m28544zyhKq(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = parcel.readInt();
            if (i4 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i4);
                parcelArr[i3] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i4);
            } else {
                parcelArr[i3] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return parcelArr;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static Boolean m28545AaYbLdHgwGPDjtfZ(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        m28520OXoBRS(parcel, i, iM28525XoBRSAaYbLdHgw, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Bundle m28546jtfZsNJMlC(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return bundle;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m28547xm(int i) {
        return (char) i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static byte[] m28548qkFVOXoBRSAaY(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static ArrayList m28549OXoBRSAaYbL(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static String[] m28550zyhKqkFVOX(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return strArrCreateStringArray;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean[] m28551oBRSAaY(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return zArrCreateBooleanArray;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static IBinder m28552jtfZsNJMlC(Parcel parcel, int i) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM28525XoBRSAaYbLdHgw == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM28525XoBRSAaYbLdHgw);
        return strongBinder;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static double m28553hKqkFVOX(Parcel parcel, int i) {
        m28539YbLdHgw(parcel, i, 8);
        return parcel.readDouble();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m28539YbLdHgw(Parcel parcel, int i, int i2) {
        int iM28525XoBRSAaYbLdHgw = m28525XoBRSAaYbLdHgw(parcel, i);
        if (iM28525XoBRSAaYbLdHgw == i2) {
            return;
        }
        String hexString = Integer.toHexString(iM28525XoBRSAaYbLdHgw);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(iM28525XoBRSAaYbLdHgw).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iM28525XoBRSAaYbLdHgw);
        sb.append(NucPvexsjct.DkHXdFxC);
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }
}
