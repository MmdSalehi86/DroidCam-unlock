package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Segment;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᑔMᝋéᴁúᨃlᦫþ㼠ùᄋò㤡ÿᶦCᤈµ㨱ñᱛå㜟i㗋x㚎m㙳Ëሔë㦮ᥑ㿎㴓ᑓὡⵒᖠᮔᤋ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1599MlCixm extends AbstractC2248oBRSAa {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final CharsetEncoder m22656RSAaYb(Charset charset) {
        N.m18278jtfZsNJMlC(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final ByteBuffer m22657ixm(int i, CharsetEncoder charsetEncoder) {
        N.m18278jtfZsNJMlC(charsetEncoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i * ((int) Math.ceil(charsetEncoder.maxBytesPerChar())));
        N.m18281oBRSAaY(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final void m22658puWeUzyhK(OutputStream outputStream, String str, Charset charset) throws IOException {
        N.m18278jtfZsNJMlC(outputStream, "<this>");
        N.m18278jtfZsNJMlC(str, "text");
        N.m18278jtfZsNJMlC(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            N.m18281oBRSAaY(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderM22656RSAaYb = m22656RSAaYb(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(Segment.SIZE);
        N.m18273ixm(charsetEncoderM22656RSAaYb);
        ByteBuffer byteBufferM22657ixm = m22657ixm(Segment.SIZE, charsetEncoderM22656RSAaYb);
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            N.m18281oBRSAaY(cArrArray, "array(...)");
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderM22656RSAaYb.encode(charBufferAllocate, byteBufferM22657ixm, i3 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferM22657ixm.array(), 0, byteBufferM22657ixm.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferM22657ixm.clear();
            i = i3;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ String m22659jtfZsNJMlC(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = EcrQTnpu.f22756EcrQTnpuWeUzy;
        }
        return m22661oBRSAaY(file, charset);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String m22661oBRSAaY(File file, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(file, "<this>");
        N.m18278jtfZsNJMlC(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM20249ixm = AbstractC0584em.m20249ixm(inputStreamReader);
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(inputStreamReader, null);
            return strM20249ixm;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m22660qkFVOXoBRSAaY(File file, String str, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(file, "<this>");
        N.m18278jtfZsNJMlC(str, "text");
        N.m18278jtfZsNJMlC(charset, Rmgpdv.RKK);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m22658puWeUzyhK(fileOutputStream, str, charset);
            Ho ho = Ho.f16996zyhKqkFVOX;
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
