package androidx.profileinstaller;

import com.inmobi.ads.listeners.MDga.pMSxj;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class ProfileTranscoder {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f13813zyhKqkFVOX = {112, 114, 111, 0};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f13812EcrQTnpuWeUzy = {112, 114, 109, 0};

    private ProfileTranscoder() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m13664EcrQTnpuWeUzy(DexProfileData[] dexProfileDataArr, byte[] bArr) throws IOException {
        int i = 0;
        int iM13631YbLdHgwGPDjtfZsN = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            iM13631YbLdHgwGPDjtfZsN += Encoding.m13631YbLdHgwGPDjtfZsN(m13668fZsNJMl(dexProfileData.f13798zyhKqkFVOX, dexProfileData.f13793EcrQTnpuWeUzy, bArr)) + 16 + (dexProfileData.f13801oBRSAaY * 2) + dexProfileData.f13799jtfZsNJMlC + m13693YbLdHgwGPDjtfZsN(dexProfileData.f13800qkFVOXoBRSAaY);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM13631YbLdHgwGPDjtfZsN);
        if (Arrays.equals(bArr, ProfileVersion.f13826ixm)) {
            int length = dexProfileDataArr.length;
            while (i < length) {
                DexProfileData dexProfileData2 = dexProfileDataArr[i];
                m13680ZsNJMlCixm(byteArrayOutputStream, dexProfileData2, m13668fZsNJMl(dexProfileData2.f13798zyhKqkFVOX, dexProfileData2.f13793EcrQTnpuWeUzy, bArr));
                m13666lCixm(byteArrayOutputStream, dexProfileData2);
                i++;
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                m13680ZsNJMlCixm(byteArrayOutputStream, dexProfileData3, m13668fZsNJMl(dexProfileData3.f13798zyhKqkFVOX, dexProfileData3.f13793EcrQTnpuWeUzy, bArr));
            }
            int length2 = dexProfileDataArr.length;
            while (i < length2) {
                m13666lCixm(byteArrayOutputStream, dexProfileDataArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == iM13631YbLdHgwGPDjtfZsN) {
            return byteArrayOutputStream.toByteArray();
        }
        throw Encoding.m13628ixm("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM13631YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m13665DjtfZs(int i, int i2, int i3) {
        if (i == 1) {
            throw Encoding.m13628ixm("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        throw Encoding.m13628ixm("Unexpected flag: " + i);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static void m13666lCixm(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        m13686Cixm(outputStream, dexProfileData);
        m13694LdHgwGPDjtfZsNJM(outputStream, dexProfileData);
        m13673EcrQTnpuWeU(outputStream, dexProfileData);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static WritableFileSection m13667RSAaYb(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dexProfileDataArr.length; i2++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i2];
                int iM13692zyhKqkFVOX = m13692zyhKqkFVOX(dexProfileData);
                byte[] bArrM13702oBRSAaY = m13702oBRSAaY(dexProfileData);
                byte[] bArrM13697jtfZsNJMlC = m13697jtfZsNJMlC(dexProfileData);
                Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, i2);
                int length = bArrM13702oBRSAaY.length + 2 + bArrM13697jtfZsNJMlC.length;
                Encoding.m13636zyhKqkFVOX(byteArrayOutputStream, length);
                Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, iM13692zyhKqkFVOX);
                byteArrayOutputStream.write(bArrM13702oBRSAaY);
                byteArrayOutputStream.write(bArrM13697jtfZsNJMlC);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return writableFileSection;
        }
        throw Encoding.m13628ixm("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static String m13668fZsNJMl(String str, String str2, byte[] bArr) {
        String strM13711zyhKqkFVOX = ProfileVersion.m13711zyhKqkFVOX(bArr);
        if (str.length() <= 0) {
            return m13699qkFVOXoBRSAaY(str2, strM13711zyhKqkFVOX);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return m13699qkFVOXoBRSAaY(str2, strM13711zyhKqkFVOX);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + ProfileVersion.m13711zyhKqkFVOX(bArr) + str2;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static void m13669xb13f1487(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m13703jtfZsNJMlC(dexProfileDataArr));
        arrayList.add(m13688ixm(dexProfileDataArr));
        arrayList.add(m13667RSAaYb(dexProfileDataArr));
        long length2 = ((long) ProfileVersion.f13827zyhKqkFVOX.length) + ((long) f13813zyhKqkFVOX.length) + 4 + ((long) (arrayList.size() * 16));
        Encoding.m13636zyhKqkFVOX(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            WritableFileSection writableFileSection = (WritableFileSection) arrayList.get(i);
            Encoding.m13636zyhKqkFVOX(outputStream, writableFileSection.f13834zyhKqkFVOX.m13639oBRSAaY());
            Encoding.m13636zyhKqkFVOX(outputStream, length2);
            if (writableFileSection.f13832RSAaYb) {
                byte[] bArr = writableFileSection.f13833ixm;
                long length3 = bArr.length;
                byte[] bArrM13620EcrQTnpuWeUzy = Encoding.m13620EcrQTnpuWeUzy(bArr);
                arrayList2.add(bArrM13620EcrQTnpuWeUzy);
                Encoding.m13636zyhKqkFVOX(outputStream, bArrM13620EcrQTnpuWeUzy.length);
                Encoding.m13636zyhKqkFVOX(outputStream, length3);
                length = bArrM13620EcrQTnpuWeUzy.length;
            } else {
                arrayList2.add(writableFileSection.f13833ixm);
                Encoding.m13636zyhKqkFVOX(outputStream, writableFileSection.f13833ixm.length);
                Encoding.m13636zyhKqkFVOX(outputStream, 0L);
                length = writableFileSection.f13833ixm.length;
            }
            length2 += (long) length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m13670EcrQTnpuWeU(InputStream inputStream, DexProfileData dexProfileData) {
        int iAvailable = inputStream.available() - dexProfileData.f13799jtfZsNJMlC;
        int iM13629puWeUzyhK = 0;
        while (inputStream.available() > iAvailable) {
            iM13629puWeUzyhK += Encoding.m13629puWeUzyhK(inputStream);
            dexProfileData.f13795lCixm.put(Integer.valueOf(iM13629puWeUzyhK), 1);
            for (int iM13629puWeUzyhK2 = Encoding.m13629puWeUzyhK(inputStream); iM13629puWeUzyhK2 > 0; iM13629puWeUzyhK2--) {
                m13674VOXoBRSAa(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw Encoding.m13628ixm("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m13671OXoBRS(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        m13669xb13f1487(outputStream, dexProfileDataArr);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static DexProfileData m13672lCixm(DexProfileData[] dexProfileDataArr, String str) {
        if (dexProfileDataArr.length <= 0) {
            return null;
        }
        String strM13691puWeUzyhK = m13691puWeUzyhK(str);
        for (int i = 0; i < dexProfileDataArr.length; i++) {
            if (dexProfileDataArr[i].f13793EcrQTnpuWeUzy.equals(strM13691puWeUzyhK)) {
                return dexProfileDataArr[i];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static void m13673EcrQTnpuWeU(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        byte[] bArr = new byte[m13693YbLdHgwGPDjtfZsN(dexProfileData.f13800qkFVOXoBRSAaY)];
        for (Map.Entry entry : dexProfileData.f13795lCixm.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                m13689EcrQTnpuWeUz(bArr, 2, iIntValue, dexProfileData);
            }
            if ((iIntValue2 & 4) != 0) {
                m13689EcrQTnpuWeUz(bArr, 4, iIntValue, dexProfileData);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static void m13674VOXoBRSAa(InputStream inputStream) {
        Encoding.m13629puWeUzyhK(inputStream);
        int iM13623fZsNJMl = Encoding.m13623fZsNJMl(inputStream);
        if (iM13623fZsNJMl == 6 || iM13623fZsNJMl == 7) {
            return;
        }
        while (iM13623fZsNJMl > 0) {
            Encoding.m13623fZsNJMl(inputStream);
            for (int iM13623fZsNJMl2 = Encoding.m13623fZsNJMl(inputStream); iM13623fZsNJMl2 > 0; iM13623fZsNJMl2--) {
                Encoding.m13629puWeUzyhK(inputStream);
            }
            iM13623fZsNJMl--;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m13675RSAaY(OutputStream outputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        if (Arrays.equals(bArr, ProfileVersion.f13827zyhKqkFVOX)) {
            m13671OXoBRS(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f13824EcrQTnpuWeUzy)) {
            m13690YbLdHgw(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f13825RSAaYb)) {
            m13679eUzyhK(outputStream, dexProfileDataArr);
            return true;
        }
        if (Arrays.equals(bArr, ProfileVersion.f13826ixm)) {
            m13683OXoBRSAa(outputStream, dexProfileDataArr);
            return true;
        }
        if (!Arrays.equals(bArr, ProfileVersion.f13830oBRSAaY)) {
            return false;
        }
        m13676XoBRSAaYbLdHgw(outputStream, dexProfileDataArr);
        return true;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static void m13676XoBRSAaYbLdHgw(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        Encoding.m13624EcrQTnpuWeU(outputStream, dexProfileDataArr.length);
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            String strM13668fZsNJMl = m13668fZsNJMl(dexProfileData.f13798zyhKqkFVOX, dexProfileData.f13793EcrQTnpuWeUzy, ProfileVersion.f13830oBRSAaY);
            Encoding.m13624EcrQTnpuWeU(outputStream, Encoding.m13631YbLdHgwGPDjtfZsN(strM13668fZsNJMl));
            Encoding.m13624EcrQTnpuWeU(outputStream, dexProfileData.f13795lCixm.size());
            Encoding.m13624EcrQTnpuWeU(outputStream, dexProfileData.f13797puWeUzyhK.length);
            Encoding.m13636zyhKqkFVOX(outputStream, dexProfileData.f13796ixm);
            Encoding.m13632zyhKq(outputStream, strM13668fZsNJMl);
            Iterator it = dexProfileData.f13795lCixm.keySet().iterator();
            while (it.hasNext()) {
                Encoding.m13624EcrQTnpuWeU(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i : dexProfileData.f13797puWeUzyhK) {
                Encoding.m13624EcrQTnpuWeU(outputStream, i);
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m13677zyhKqkFVO(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f13813zyhKqkFVOX);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static DexProfileData[] m13678lCixm(InputStream inputStream, byte[] bArr, int i, DexProfileData[] dexProfileDataArr) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw Encoding.m13628ixm("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            Encoding.m13629puWeUzyhK(inputStream);
            String strM13633jtfZsNJMlC = Encoding.m13633jtfZsNJMlC(inputStream, Encoding.m13629puWeUzyhK(inputStream));
            long jM13625lCixm = Encoding.m13625lCixm(inputStream);
            int iM13629puWeUzyhK = Encoding.m13629puWeUzyhK(inputStream);
            DexProfileData dexProfileDataM13672lCixm = m13672lCixm(dexProfileDataArr, strM13633jtfZsNJMlC);
            if (dexProfileDataM13672lCixm == null) {
                throw Encoding.m13628ixm("Missing profile key: " + strM13633jtfZsNJMlC);
            }
            dexProfileDataM13672lCixm.f13794RSAaYb = jM13625lCixm;
            int[] iArrM13685qkFVOXoB = m13685qkFVOXoB(inputStream, iM13629puWeUzyhK);
            if (Arrays.equals(bArr, ProfileVersion.f13830oBRSAaY)) {
                dexProfileDataM13672lCixm.f13801oBRSAaY = iM13629puWeUzyhK;
                dexProfileDataM13672lCixm.f13797puWeUzyhK = iArrM13685qkFVOXoB;
            }
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static void m13679eUzyhK(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        Encoding.m13635OXoBRSAaYbL(outputStream, dexProfileDataArr.length);
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            int size = dexProfileData.f13795lCixm.size() * 4;
            String strM13668fZsNJMl = m13668fZsNJMl(dexProfileData.f13798zyhKqkFVOX, dexProfileData.f13793EcrQTnpuWeUzy, ProfileVersion.f13825RSAaYb);
            Encoding.m13624EcrQTnpuWeU(outputStream, Encoding.m13631YbLdHgwGPDjtfZsN(strM13668fZsNJMl));
            Encoding.m13624EcrQTnpuWeU(outputStream, dexProfileData.f13797puWeUzyhK.length);
            Encoding.m13636zyhKqkFVOX(outputStream, size);
            Encoding.m13636zyhKqkFVOX(outputStream, dexProfileData.f13796ixm);
            Encoding.m13632zyhKq(outputStream, strM13668fZsNJMl);
            Iterator it = dexProfileData.f13795lCixm.keySet().iterator();
            while (it.hasNext()) {
                Encoding.m13624EcrQTnpuWeU(outputStream, ((Integer) it.next()).intValue());
                Encoding.m13624EcrQTnpuWeU(outputStream, 0);
            }
            for (int i : dexProfileData.f13797puWeUzyhK) {
                Encoding.m13624EcrQTnpuWeU(outputStream, i);
            }
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static void m13680ZsNJMlCixm(OutputStream outputStream, DexProfileData dexProfileData, String str) throws IOException {
        Encoding.m13624EcrQTnpuWeU(outputStream, Encoding.m13631YbLdHgwGPDjtfZsN(str));
        Encoding.m13624EcrQTnpuWeU(outputStream, dexProfileData.f13801oBRSAaY);
        Encoding.m13636zyhKqkFVOX(outputStream, dexProfileData.f13799jtfZsNJMlC);
        Encoding.m13636zyhKqkFVOX(outputStream, dexProfileData.f13796ixm);
        Encoding.m13636zyhKqkFVOX(outputStream, dexProfileData.f13800qkFVOXoBRSAaY);
        Encoding.m13632zyhKq(outputStream, str);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static DexProfileData[] m13681sNJMlCixm(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ProfileVersion.f13824EcrQTnpuWeUzy)) {
            throw Encoding.m13628ixm("Unsupported version");
        }
        int iM13623fZsNJMl = Encoding.m13623fZsNJMl(inputStream);
        byte[] bArrM13637oBRSAaY = Encoding.m13637oBRSAaY(inputStream, (int) Encoding.m13625lCixm(inputStream), (int) Encoding.m13625lCixm(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m13628ixm("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM13637oBRSAaY);
        try {
            DexProfileData[] dexProfileDataArrM13696AaYbLdHgwGPDjtfZ = m13696AaYbLdHgwGPDjtfZ(byteArrayInputStream, str, iM13623fZsNJMl);
            byteArrayInputStream.close();
            return dexProfileDataArrM13696AaYbLdHgwGPDjtfZ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static DexProfileData[] m13682DjtfZsNJMl(InputStream inputStream, int i, DexProfileData[] dexProfileDataArr) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i != dexProfileDataArr.length) {
            throw Encoding.m13628ixm("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM13629puWeUzyhK = Encoding.m13629puWeUzyhK(inputStream);
            iArr[i2] = Encoding.m13629puWeUzyhK(inputStream);
            strArr[i2] = Encoding.m13633jtfZsNJMlC(inputStream, iM13629puWeUzyhK);
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            if (!dexProfileData.f13793EcrQTnpuWeUzy.equals(strArr[i3])) {
                throw Encoding.m13628ixm("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            dexProfileData.f13801oBRSAaY = i4;
            dexProfileData.f13797puWeUzyhK = m13685qkFVOXoB(inputStream, i4);
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static void m13683OXoBRSAa(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        byte[] bArrM13664EcrQTnpuWeUzy = m13664EcrQTnpuWeUzy(dexProfileDataArr, ProfileVersion.f13826ixm);
        Encoding.m13635OXoBRSAaYbL(outputStream, dexProfileDataArr.length);
        Encoding.m13627qkFVOXoB(outputStream, bArrM13664EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static byte[] m13684RSAaYbLdHgwGP(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, Encoding.m13622RSAaYb(inputStream, bArr.length))) {
            return Encoding.m13622RSAaYb(inputStream, ProfileVersion.f13824EcrQTnpuWeUzy.length);
        }
        throw Encoding.m13628ixm("Invalid magic");
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int[] m13685qkFVOXoB(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int iM13629puWeUzyhK = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM13629puWeUzyhK += Encoding.m13629puWeUzyhK(inputStream);
            iArr[i2] = iM13629puWeUzyhK;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static void m13686Cixm(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int i = 0;
        for (Map.Entry entry : dexProfileData.f13795lCixm.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                Encoding.m13624EcrQTnpuWeU(outputStream, iIntValue - i);
                Encoding.m13624EcrQTnpuWeU(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static DexProfileData[] m13687ixm(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        int iM13629puWeUzyhK = Encoding.m13629puWeUzyhK(inputStream);
        byte[] bArrM13637oBRSAaY = Encoding.m13637oBRSAaY(inputStream, (int) Encoding.m13625lCixm(inputStream), (int) Encoding.m13625lCixm(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m13628ixm("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM13637oBRSAaY);
        try {
            DexProfileData[] dexProfileDataArrM13678lCixm = m13678lCixm(byteArrayInputStream, bArr, iM13629puWeUzyhK, dexProfileDataArr);
            byteArrayInputStream.close();
            return dexProfileDataArrM13678lCixm;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static WritableFileSection m13688ixm(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dexProfileDataArr.length; i2++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i2];
                Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, i2);
                Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, dexProfileData.f13801oBRSAaY);
                i = i + 4 + (dexProfileData.f13801oBRSAaY * 2);
                m13694LdHgwGPDjtfZsNJM(byteArrayOutputStream, dexProfileData);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return writableFileSection;
        }
        throw Encoding.m13628ixm("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m13689EcrQTnpuWeUz(byte[] bArr, int i, int i2, DexProfileData dexProfileData) {
        int iM13665DjtfZs = m13665DjtfZs(i, i2, dexProfileData.f13800qkFVOXoBRSAaY);
        int i3 = iM13665DjtfZs / 8;
        bArr[i3] = (byte) ((1 << (iM13665DjtfZs % 8)) | bArr[i3]);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m13690YbLdHgw(OutputStream outputStream, DexProfileData[] dexProfileDataArr) throws IOException {
        byte[] bArrM13664EcrQTnpuWeUzy = m13664EcrQTnpuWeUzy(dexProfileDataArr, ProfileVersion.f13824EcrQTnpuWeUzy);
        Encoding.m13635OXoBRSAaYbL(outputStream, dexProfileDataArr.length);
        Encoding.m13627qkFVOXoB(outputStream, bArrM13664EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m13692zyhKqkFVOX(DexProfileData dexProfileData) {
        Iterator it = dexProfileData.f13795lCixm.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m13693YbLdHgwGPDjtfZsN(int i) {
        return m13704hKqkFVOX(i * 2) / 8;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m13694LdHgwGPDjtfZsNJM(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int[] iArr = dexProfileData.f13797puWeUzyhK;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            Encoding.m13624EcrQTnpuWeU(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m13695zyhKq(BitSet bitSet, int i, int i2) {
        int i3 = bitSet.get(m13665DjtfZs(2, i, i2)) ? 2 : 0;
        return bitSet.get(m13665DjtfZs(4, i, i2)) ? i3 | 4 : i3;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static DexProfileData[] m13696AaYbLdHgwGPDjtfZ(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new DexProfileData[0];
        }
        DexProfileData[] dexProfileDataArr = new DexProfileData[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM13629puWeUzyhK = Encoding.m13629puWeUzyhK(inputStream);
            int iM13629puWeUzyhK2 = Encoding.m13629puWeUzyhK(inputStream);
            dexProfileDataArr[i2] = new DexProfileData(str, Encoding.m13633jtfZsNJMlC(inputStream, iM13629puWeUzyhK), Encoding.m13625lCixm(inputStream), 0L, iM13629puWeUzyhK2, (int) Encoding.m13625lCixm(inputStream), (int) Encoding.m13625lCixm(inputStream), new int[iM13629puWeUzyhK2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            DexProfileData dexProfileData = dexProfileDataArr[i3];
            m13670EcrQTnpuWeU(inputStream, dexProfileData);
            dexProfileData.f13797puWeUzyhK = m13685qkFVOXoB(inputStream, dexProfileData.f13801oBRSAaY);
            m13698xm(inputStream, dexProfileData);
        }
        return dexProfileDataArr;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static byte[] m13697jtfZsNJMlC(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m13686Cixm(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m13698xm(InputStream inputStream, DexProfileData dexProfileData) {
        BitSet bitSetValueOf = BitSet.valueOf(Encoding.m13622RSAaYb(inputStream, Encoding.m13630zyhKqkFVOX(dexProfileData.f13800qkFVOXoBRSAaY * 2)));
        int i = 0;
        while (true) {
            int i2 = dexProfileData.f13800qkFVOXoBRSAaY;
            if (i >= i2) {
                return;
            }
            int iM13695zyhKq = m13695zyhKq(bitSetValueOf, i, i2);
            if (iM13695zyhKq != 0) {
                Integer num = (Integer) dexProfileData.f13795lCixm.get(Integer.valueOf(i));
                if (num == null) {
                    num = 0;
                }
                dexProfileData.f13795lCixm.put(Integer.valueOf(i), Integer.valueOf(iM13695zyhKq | num.intValue()));
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m13699qkFVOXoBRSAaY(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static DexProfileData[] m13700OXoBRSAaYbL(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        if (!Arrays.equals(bArr, ProfileVersion.f13828jtfZsNJMlC)) {
            throw Encoding.m13628ixm("Unsupported meta version");
        }
        int iM13623fZsNJMl = Encoding.m13623fZsNJMl(inputStream);
        byte[] bArrM13637oBRSAaY = Encoding.m13637oBRSAaY(inputStream, (int) Encoding.m13625lCixm(inputStream), (int) Encoding.m13625lCixm(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.m13628ixm("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM13637oBRSAaY);
        try {
            DexProfileData[] dexProfileDataArrM13682DjtfZsNJMl = m13682DjtfZsNJMl(byteArrayInputStream, iM13623fZsNJMl, dexProfileDataArr);
            byteArrayInputStream.close();
            return dexProfileDataArrM13682DjtfZsNJMl;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static DexProfileData[] m13701zyhKqkFVOX(InputStream inputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) {
        if (Arrays.equals(bArr, ProfileVersion.f13828jtfZsNJMlC)) {
            if (Arrays.equals(ProfileVersion.f13827zyhKqkFVOX, bArr2)) {
                throw Encoding.m13628ixm("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m13700OXoBRSAaYbL(inputStream, bArr, dexProfileDataArr);
        }
        if (Arrays.equals(bArr, ProfileVersion.f13829qkFVOXoBRSAaY)) {
            return m13687ixm(inputStream, bArr2, dexProfileDataArr);
        }
        throw Encoding.m13628ixm("Unsupported meta version");
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static byte[] m13702oBRSAaY(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m13673EcrQTnpuWeU(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static WritableFileSection m13703jtfZsNJMlC(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, dexProfileDataArr.length);
            int i = 2;
            for (DexProfileData dexProfileData : dexProfileDataArr) {
                Encoding.m13636zyhKqkFVOX(byteArrayOutputStream, dexProfileData.f13796ixm);
                Encoding.m13636zyhKqkFVOX(byteArrayOutputStream, dexProfileData.f13794RSAaYb);
                Encoding.m13636zyhKqkFVOX(byteArrayOutputStream, dexProfileData.f13800qkFVOXoBRSAaY);
                String strM13668fZsNJMl = m13668fZsNJMl(dexProfileData.f13798zyhKqkFVOX, dexProfileData.f13793EcrQTnpuWeUzy, ProfileVersion.f13827zyhKqkFVOX);
                int iM13631YbLdHgwGPDjtfZsN = Encoding.m13631YbLdHgwGPDjtfZsN(strM13668fZsNJMl);
                Encoding.m13624EcrQTnpuWeU(byteArrayOutputStream, iM13631YbLdHgwGPDjtfZsN);
                i = i + 14 + iM13631YbLdHgwGPDjtfZsN;
                Encoding.m13632zyhKq(byteArrayOutputStream, strM13668fZsNJMl);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return writableFileSection;
            }
            throw Encoding.m13628ixm("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m13704hKqkFVOX(int i) {
        return (i + 7) & (-8);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m13691puWeUzyhK(String str) {
        int iIndexOf = str.indexOf(pMSxj.XPHORCoFw);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }
}
