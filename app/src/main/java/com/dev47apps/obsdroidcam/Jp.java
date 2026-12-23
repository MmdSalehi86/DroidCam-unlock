package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Jp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C2303MlCixm f17125EcrQTnpuWeUzy = C2303MlCixm.f23048EcrQTnpuWeUz.m25487puWeUzyhK(new String[0]);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final AbstractC1295uf f17126RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String f17127lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final AbstractC0195Cf f17128ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean f17129puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f17130zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final TimeZone f17131jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final C0488cf f17132qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final C0708hb f17133oBRSAaY;

    static {
        byte[] bArr = new byte[0];
        f17130zyhKqkFVOX = bArr;
        f17128ixm = AbstractC0195Cf.EcrQTnpuWeUzy.m17181lCixm(AbstractC0195Cf.Companion, bArr, null, 1, null);
        f17126RSAaYb = AbstractC1295uf.zyhKqkFVOX.m21589RSAaYbLdHgwGP(AbstractC1295uf.Companion, bArr, null, 0, 0, 7, null);
        C0708hb.zyhKqkFVOX zyhkqkfvox = C0708hb.f19117VOXoBRSAa;
        C0100.zyhKqkFVOX zyhkqkfvox2 = C0100.f23351RSAaY;
        f17133oBRSAaY = zyhkqkfvox.m20419RSAaYb(zyhkqkfvox2.m25769EcrQTnpuWeUzy("efbbbf"), zyhkqkfvox2.m25769EcrQTnpuWeUzy("feff"), zyhkqkfvox2.m25769EcrQTnpuWeUzy("fffe"), zyhkqkfvox2.m25769EcrQTnpuWeUzy("0000ffff"), zyhkqkfvox2.m25769EcrQTnpuWeUzy(xBrkh.bDHdsS));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        N.m18273ixm(timeZone);
        f17131jtfZsNJMlC = timeZone;
        f17132qkFVOXoBRSAaY = new C0488cf("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f17129puWeUzyhK = false;
        String name = C0333Ua.class.getName();
        N.m18281oBRSAaY(name, "OkHttpClient::class.java.name");
        f17127lCixm = Pk.m18538Cixm(Pk.m18492yhKqkFVOXoB(name, "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final void m17799vIEcrQTnpuWeU(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX, int i) {
        N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "<this>");
        interfaceC2087eUzyhKqkFVOX.writeByte((i >>> 16) & 255);
        interfaceC2087eUzyhKqkFVOX.writeByte((i >>> 8) & 255);
        interfaceC2087eUzyhKqkFVOX.writeByte(i & 255);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final void m17800DjtfZs(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final boolean m17801lCixm(RSAaYbLd rSAaYbLd, File file) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(rSAaYbLd, "<this>");
        N.m18278jtfZsNJMlC(file, "file");
        InterfaceC1524zj interfaceC1524zjSink = rSAaYbLd.sink(file);
        try {
            try {
                rSAaYbLd.delete(file);
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(interfaceC1524zjSink, null);
                return true;
            } catch (IOException unused) {
                Ho ho = Ho.f16996zyhKqkFVOX;
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(interfaceC1524zjSink, null);
                rSAaYbLd.delete(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(interfaceC1524zjSink, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m17802RSAaYb(byte b, int i) {
        return b & i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final boolean m17803fZsNJMl(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB2) {
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "<this>");
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB2, "other");
        return N.m18265EcrQTnpuWeUzy(c2102zyhKqkFVOXoB.m24738puWeUzyhK(), c2102zyhKqkFVOXoB2.m24738puWeUzyhK()) && c2102zyhKqkFVOXoB.m24736qkFVOXoB() == c2102zyhKqkFVOXoB2.m24736qkFVOXoB() && N.m18265EcrQTnpuWeUzy(c2102zyhKqkFVOXoB.m24744zyhKqkFVOX(), c2102zyhKqkFVOXoB2.m24744zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final Thread m17804xb13f1487(String str, boolean z, Runnable runnable) {
        N.m18278jtfZsNJMlC(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final int m17805EcrQTnpuWeU(String str, char c, int i, int i2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            if (str.charAt(i) == c) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final ThreadFactory m17806OXoBRS(final String str, final boolean z) {
        N.m18278jtfZsNJMlC(str, "name");
        return new ThreadFactory() { // from class: com.dev47apps.obsdroidcam.Fp
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Jp.m17804xb13f1487(str, z, runnable);
            }
        };
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final boolean m17807lCixm(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return f17132qkFVOXoBRSAaY.m19754EcrQTnpuWeUzy(str);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final String m17808zyhKq(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, boolean z) {
        String strM24738puWeUzyhK;
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "<this>");
        if (Pk.m18505zyhKq(c2102zyhKqkFVOXoB.m24738puWeUzyhK(), ":", false, 2, null)) {
            strM24738puWeUzyhK = '[' + c2102zyhKqkFVOXoB.m24738puWeUzyhK() + ']';
        } else {
            strM24738puWeUzyhK = c2102zyhKqkFVOXoB.m24738puWeUzyhK();
        }
        if (!z && c2102zyhKqkFVOXoB.m24736qkFVOXoB() == C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24753ixm(c2102zyhKqkFVOXoB.m24744zyhKqkFVOX())) {
            return strM24738puWeUzyhK;
        }
        return strM24738puWeUzyhK + ':' + c2102zyhKqkFVOXoB.m24736qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final boolean m17809EcrQTnpuWeU(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        return Mk.m18205EcrQTnpuWeUz(str, "Authorization", true) || Mk.m18205EcrQTnpuWeUz(str, "Cookie", true) || Mk.m18205EcrQTnpuWeUz(str, "Proxy-Authorization", true) || Mk.m18205EcrQTnpuWeUz(str, "Set-Cookie", true);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ int m17810VOXoBRSAa(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m17829EcrQTnpuWeUz(str, i, i2);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final String m17811LdHgwGPDjtfZ(String str, int i, int i2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        int iM17829EcrQTnpuWeUz = m17829EcrQTnpuWeUz(str, i, i2);
        String strSubstring = str.substring(iM17829EcrQTnpuWeUz, m17812RSAaY(str, iM17829EcrQTnpuWeUz, i2));
        N.m18281oBRSAaY(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int m17812RSAaY(String str, int i, int i2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                int i4 = i3 - 1;
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3 = i4;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final Charset m17813XoBRSAaYbLdHgw(AaYbLdHgwGP aaYbLdHgwGP, Charset charset) {
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
        N.m18278jtfZsNJMlC(charset, "default");
        int iMo18354RSAaYbLdHgwGP = aaYbLdHgwGP.mo18354RSAaYbLdHgwGP(f17133oBRSAaY);
        if (iMo18354RSAaYbLdHgwGP == -1) {
            return charset;
        }
        if (iMo18354RSAaYbLdHgwGP == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            N.m18281oBRSAaY(charset2, "UTF_8");
            return charset2;
        }
        if (iMo18354RSAaYbLdHgwGP == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            N.m18281oBRSAaY(charset3, "UTF_16BE");
            return charset3;
        }
        if (iMo18354RSAaYbLdHgwGP == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            N.m18281oBRSAaY(charset4, "UTF_16LE");
            return charset4;
        }
        if (iMo18354RSAaYbLdHgwGP == 3) {
            return EcrQTnpu.f22761zyhKqkFVOX.m25079zyhKqkFVOX();
        }
        if (iMo18354RSAaYbLdHgwGP == 4) {
            return EcrQTnpu.f22761zyhKqkFVOX.m25078EcrQTnpuWeUzy();
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String[] m17814zyhKqkFVO(String[] strArr, String[] strArr2, Comparator comparator) {
        N.m18278jtfZsNJMlC(strArr, "<this>");
        N.m18278jtfZsNJMlC(strArr2, "other");
        N.m18278jtfZsNJMlC(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str = strArr[i];
            i++;
            int length2 = strArr2.length;
            int i2 = 0;
            while (i2 < length2) {
                String str2 = strArr2[i2];
                i2++;
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final boolean m17815lCixm(String[] strArr, String[] strArr2, Comparator comparator) {
        N.m18278jtfZsNJMlC(strArr, "<this>");
        N.m18278jtfZsNJMlC(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                i++;
                Iterator itM25470zyhKqkFVOX = AbstractC2298HgwGPDjtfZsNJMl.m25470zyhKqkFVOX(strArr2);
                while (itM25470zyhKqkFVOX.hasNext()) {
                    if (comparator.compare(str, (String) itM25470zyhKqkFVOX.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final int m17816eUzyhK(AaYbLdHgwGP aaYbLdHgwGP) {
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
        return m17802RSAaYb(aaYbLdHgwGP.readByte(), 255) | (m17802RSAaYb(aaYbLdHgwGP.readByte(), 255) << 16) | (m17802RSAaYb(aaYbLdHgwGP.readByte(), 255) << 8);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final boolean m17817ZsNJMlCixm(Socket socket, AaYbLdHgwGP aaYbLdHgwGP) {
        N.m18278jtfZsNJMlC(socket, "<this>");
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !aaYbLdHgwGP.exhausted();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final List m17818sNJMlCixm(Object... objArr) {
        N.m18278jtfZsNJMlC(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Arrays.copyOf(objArr2, objArr2.length)));
        N.m18281oBRSAaY(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final boolean m17819DjtfZsNJMl(Rj rj, int i, TimeUnit timeUnit) {
        N.m18278jtfZsNJMlC(rj, "<this>");
        N.m18278jtfZsNJMlC(timeUnit, "timeUnit");
        try {
            return m17831YbLdHgw(rj, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final Map m17820x6428a58a(Map map) {
        N.m18278jtfZsNJMlC(map, "<this>");
        if (map.isEmpty()) {
            return V4.m19188oBRSAaY();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        N.m18281oBRSAaY(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final int m17821OXoBRSAa(oBRSAaYbLdH obrsaaybldh, byte b) throws EOFException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
        int i = 0;
        while (!obrsaaybldh.exhausted() && obrsaaybldh.m24319xb13f1487(0L) == b) {
            i++;
            obrsaaybldh.readByte();
        }
        return i;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static /* synthetic */ String m17822YbLdHgwGPDjtfZsN(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return m17808zyhKq(c2102zyhKqkFVOXoB, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final String[] m17823RSAaYbLdHgwGP(String[] strArr, String str) {
        N.m18278jtfZsNJMlC(strArr, "<this>");
        N.m18278jtfZsNJMlC(str, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        N.m18281oBRSAaY(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[AbstractC1803YbLdHgwGPDjtf.m23617zyhKqkFVO(strArr2)] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final void m17824qkFVOXoB(Closeable closeable) {
        N.m18278jtfZsNJMlC(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static final C2303MlCixm m17825sNJMlCixm(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        C2303MlCixm.zyhKqkFVOX zyhkqkfvox = new C2303MlCixm.zyhKqkFVOX();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2466YbLdHgwGP c2466YbLdHgwGP = (C2466YbLdHgwGP) it.next();
            zyhkqkfvox.m25493ixm(c2466YbLdHgwGP.m25858zyhKqkFVOX().m25760zyhKqkFVO(), c2466YbLdHgwGP.m25857EcrQTnpuWeUzy().m25760zyhKqkFVO());
        }
        return zyhkqkfvox.m25492RSAaYb();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final int m17826Cixm(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final String m17827ixm(String str, Object... objArr) {
        N.m18278jtfZsNJMlC(str, "format");
        N.m18278jtfZsNJMlC(objArr, "args");
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        N.m18281oBRSAaY(str2, "format(locale, format, *args)");
        return str2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m17828ixm(List list, Object obj) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final int m17829EcrQTnpuWeUz(String str, int i, int i2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final Throwable m17830YbLdHgwG(Exception exc, List list) throws IllegalAccessException, InvocationTargetException {
        N.m18278jtfZsNJMlC(exc, "<this>");
        N.m18278jtfZsNJMlC(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2015x88314b18.m24459zyhKqkFVOX(exc, (Exception) it.next());
        }
        return exc;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final boolean m17831YbLdHgw(Rj rj, int i, TimeUnit timeUnit) {
        N.m18278jtfZsNJMlC(rj, "<this>");
        N.m18278jtfZsNJMlC(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo21970ixm = rj.timeout().mo21975oBRSAaY() ? rj.timeout().mo21970ixm() - jNanoTime : Long.MAX_VALUE;
        rj.timeout().mo21969RSAaYb(Math.min(jMo21970ixm, timeUnit.toNanos(i)) + jNanoTime);
        try {
            oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
            while (rj.read(obrsaaybldh, 8192L) != -1) {
                obrsaaybldh.m24333zyhKqkFVOX();
            }
            if (jMo21970ixm == Long.MAX_VALUE) {
                rj.timeout().mo21972zyhKqkFVOX();
                return true;
            }
            rj.timeout().mo21969RSAaYb(jNanoTime + jMo21970ixm);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo21970ixm == Long.MAX_VALUE) {
                rj.timeout().mo21972zyhKqkFVOX();
                return false;
            }
            rj.timeout().mo21969RSAaYb(jNanoTime + jMo21970ixm);
            return false;
        } catch (Throwable th) {
            if (jMo21970ixm == Long.MAX_VALUE) {
                rj.timeout().mo21972zyhKqkFVOX();
            } else {
                rj.timeout().mo21969RSAaYb(jNanoTime + jMo21970ixm);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final AbstractC1855LdHgwGPDjtfZsNJMl m17832puWeUzyhK(AbstractC1855LdHgwGPDjtfZsNJMl abstractC1855LdHgwGPDjtfZsNJMl, InterfaceC2377fZsNJMl interfaceC2377fZsNJMl) {
        N.m18278jtfZsNJMlC(abstractC1855LdHgwGPDjtfZsNJMl, "$this_asFactory");
        N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "it");
        return abstractC1855LdHgwGPDjtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final int m17834YbLdHgwGPDjtfZsN(String str, long j, TimeUnit timeUnit) {
        N.m18278jtfZsNJMlC(str, "name");
        if (j < 0) {
            throw new IllegalStateException(N.m18266DjtfZs(str, " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(N.m18266DjtfZs(str, " too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(N.m18266DjtfZs(str, " too small.").toString());
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static /* synthetic */ int m17835LdHgwGPDjtfZsNJM(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m17812RSAaY(str, i, i2);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final long m17836ixm(String str, long j) {
        N.m18278jtfZsNJMlC(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final void m17837zyhKq(Socket socket) {
        N.m18278jtfZsNJMlC(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!N.m18265EcrQTnpuWeUzy(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static final int m17838AaYbLdHgwGPDjtfZ(String[] strArr, String str, Comparator comparator) {
        N.m18278jtfZsNJMlC(strArr, "<this>");
        N.m18278jtfZsNJMlC(str, "value");
        N.m18278jtfZsNJMlC(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final long m17839jtfZsNJMlC(int i, long j) {
        return j & ((long) i);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final long m17840xm(C0187Bf c0187Bf) {
        N.m18278jtfZsNJMlC(c0187Bf, "<this>");
        String strM25479ixm = c0187Bf.m17018ZsNJMlCixm().m25479ixm("Content-Length");
        if (strM25479ixm == null) {
            return -1L;
        }
        return m17836ixm(strM25479ixm, -1L);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final AbstractC1855LdHgwGPDjtfZsNJMl.ixm m17841qkFVOXoBRSAaY(final AbstractC1855LdHgwGPDjtfZsNJMl abstractC1855LdHgwGPDjtfZsNJMl) {
        N.m18278jtfZsNJMlC(abstractC1855LdHgwGPDjtfZsNJMl, "<this>");
        return new AbstractC1855LdHgwGPDjtfZsNJMl.ixm() { // from class: com.dev47apps.obsdroidcam.Dp
            @Override // com.dev47apps.obsdroidcam.AbstractC1855LdHgwGPDjtfZsNJMl.ixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final AbstractC1855LdHgwGPDjtfZsNJMl mo17264zyhKqkFVOX(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl) {
                return Jp.m17832puWeUzyhK(abstractC1855LdHgwGPDjtfZsNJMl, interfaceC2377fZsNJMl);
            }
        };
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static /* synthetic */ int m17842OXoBRSAaYbL(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m17805EcrQTnpuWeU(str, c, i, i2);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final int m17843zyhKqkFVOX(String str, String str2, int i, int i2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "delimiters");
        while (i < i2) {
            int i3 = i + 1;
            if (Pk.m18521sNJMlCixm(str2, str.charAt(i), false, 2, null)) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m17844oBRSAaY(short s, int i) {
        return s & i;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final List m17845VOXoBRSAaYb(C2303MlCixm c2303MlCixm) {
        N.m18278jtfZsNJMlC(c2303MlCixm, "<this>");
        C1451y c1451yM17457YbLdHgwGPDjtfZsN = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(0, c2303MlCixm.size());
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(c1451yM17457YbLdHgwGPDjtfZsN, 10));
        Iterator it = c1451yM17457YbLdHgwGPDjtfZsN.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC1271u) it).nextInt();
            arrayList.add(new C2466YbLdHgwGP(c2303MlCixm.m25477RSAaYb(iNextInt), c2303MlCixm.m25478qkFVOXoB(iNextInt)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final List m17846Cixm(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2183aYbLdHgw.m25178jtfZsNJMl(list));
        N.m18281oBRSAaY(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final int m17847jtfZsNJMlC(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        int length = str.length();
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i;
            }
            i = i2;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final int m17848Cixm(String str, int i) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
            }
        }
        if (lValueOf == null) {
            return i;
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static /* synthetic */ String m17849tfZsNJMlCixm(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m17811LdHgwGPDjtfZ(str, i, i2);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final int m17850hKqkFVOX(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (N.m18279qkFVOXoBRSAaY(cCharAt, 31) <= 0 || N.m18279qkFVOXoBRSAaY(cCharAt, 127) >= 0) {
                return i;
            }
            i = i2;
        }
        return -1;
    }
}
