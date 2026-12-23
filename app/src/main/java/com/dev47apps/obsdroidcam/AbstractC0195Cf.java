package com.dev47apps.obsdroidcam;

import com.applovin.sdk.AppLovinEventTypes;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0195Cf implements Closeable {
    public static final EcrQTnpuWeUzy Companion = new EcrQTnpuWeUzy(null);
    public Reader reader;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Cf$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Cf$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX extends AbstractC0195Cf {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final /* synthetic */ AaYbLdHgwGP f16629VOXoBRSAa;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ long f16630EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ X7 f16631hKqkFVOX;

            public zyhKqkFVOX(X7 x7, long j, AaYbLdHgwGP aaYbLdHgwGP) {
                this.f16631hKqkFVOX = x7;
                this.f16630EcrQTnpuWeUz = j;
                this.f16629VOXoBRSAa = aaYbLdHgwGP;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
            public long contentLength() {
                return this.f16630EcrQTnpuWeUz;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
            public X7 contentType() {
                return this.f16631hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
            public AaYbLdHgwGP source() {
                return this.f16629VOXoBRSAa;
            }
        }

        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static /* synthetic */ AbstractC0195Cf m17181lCixm(EcrQTnpuWeUzy ecrQTnpuWeUzy, byte[] bArr, X7 x7, int i, Object obj) {
            if ((i & 1) != 0) {
                x7 = null;
            }
            return ecrQTnpuWeUzy.m17185puWeUzyhK(bArr, x7);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AbstractC0195Cf m17182EcrQTnpuWeUzy(C0100 c0100, X7 x7) {
            N.m18278jtfZsNJMlC(c0100, "<this>");
            return m17186zyhKqkFVOX(new oBRSAaYbLdH().mo18306eUzyhK(c0100), x7, c0100.m25763EcrQTnpuWeUz());
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AbstractC0195Cf m17183RSAaYb(X7 x7, C0100 c0100) {
            N.m18278jtfZsNJMlC(c0100, AppLovinEventTypes.USER_VIEWED_CONTENT);
            return m17182EcrQTnpuWeUzy(c0100, x7);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AbstractC0195Cf m17184ixm(X7 x7, long j, AaYbLdHgwGP aaYbLdHgwGP) {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, AppLovinEventTypes.USER_VIEWED_CONTENT);
            return m17186zyhKqkFVOX(aaYbLdHgwGP, x7, j);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final AbstractC0195Cf m17185puWeUzyhK(byte[] bArr, X7 x7) {
            N.m18278jtfZsNJMlC(bArr, "<this>");
            return m17186zyhKqkFVOX(new oBRSAaYbLdH().write(bArr), x7, bArr.length);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AbstractC0195Cf m17186zyhKqkFVOX(AaYbLdHgwGP aaYbLdHgwGP, X7 x7, long j) {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
            return new zyhKqkFVOX(x7, j, aaYbLdHgwGP);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final AbstractC0195Cf m17187jtfZsNJMlC(X7 x7, byte[] bArr) {
            N.m18278jtfZsNJMlC(bArr, AppLovinEventTypes.USER_VIEWED_CONTENT);
            return m17185puWeUzyhK(bArr, x7);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final AbstractC0195Cf m17188qkFVOXoBRSAaY(String str, X7 x7) {
            N.m18278jtfZsNJMlC(str, "<this>");
            Charset charset = EcrQTnpu.f22756EcrQTnpuWeUzy;
            if (x7 != null) {
                Charset charsetM19330RSAaYb = X7.m19330RSAaYb(x7, null, 1, null);
                if (charsetM19330RSAaYb == null) {
                    x7 = X7.f18142oBRSAaY.m19335EcrQTnpuWeUzy(x7 + "; charset=utf-8");
                } else {
                    charset = charsetM19330RSAaYb;
                }
            }
            oBRSAaYbLdH obrsaaybldhM24313yhKqkFVOX = new oBRSAaYbLdH().m24313yhKqkFVOX(str, charset);
            return m17186zyhKqkFVOX(obrsaaybldhM24313yhKqkFVOX, x7, obrsaaybldhM24313yhKqkFVOX.size());
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AbstractC0195Cf m17189oBRSAaY(X7 x7, String str) {
            N.m18278jtfZsNJMlC(str, AppLovinEventTypes.USER_VIEWED_CONTENT);
            return m17188qkFVOXoBRSAaY(str, x7);
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Cf$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends Reader {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f16632VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Reader f16633RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Charset f16634EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final AaYbLdHgwGP f16635hKqkFVOX;

        public zyhKqkFVOX(AaYbLdHgwGP aaYbLdHgwGP, Charset charset) {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
            N.m18278jtfZsNJMlC(charset, "charset");
            this.f16635hKqkFVOX = aaYbLdHgwGP;
            this.f16634EcrQTnpuWeUz = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Ho ho;
            this.f16632VOXoBRSAa = true;
            Reader reader = this.f16633RSAaY;
            if (reader == null) {
                ho = null;
            } else {
                reader.close();
                ho = Ho.f16996zyhKqkFVOX;
            }
            if (ho == null) {
                this.f16635hKqkFVOX.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            N.m18278jtfZsNJMlC(cArr, "cbuf");
            if (this.f16632VOXoBRSAa) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.f16633RSAaY;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f16635hKqkFVOX.inputStream(), Jp.m17813XoBRSAaYbLdHgw(this.f16635hKqkFVOX, this.f16634EcrQTnpuWeUz));
                this.f16633RSAaY = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i, i2);
        }
    }

    public static final AbstractC0195Cf create(AaYbLdHgwGP aaYbLdHgwGP, X7 x7, long j) {
        return Companion.m17186zyhKqkFVOX(aaYbLdHgwGP, x7, j);
    }

    public final InputStream byteStream() {
        return source().inputStream();
    }

    public final C0100 byteString() throws IllegalAccessException, IOException, InvocationTargetException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(N.m18266DjtfZs("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
        }
        AaYbLdHgwGP aaYbLdHgwGPSource = source();
        try {
            C0100 byteString = aaYbLdHgwGPSource.readByteString();
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, null);
            int iM25763EcrQTnpuWeUz = byteString.m25763EcrQTnpuWeUz();
            if (jContentLength == -1 || jContentLength == iM25763EcrQTnpuWeUz) {
                return byteString;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iM25763EcrQTnpuWeUz + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, th);
                throw th2;
            }
        }
    }

    public final byte[] bytes() throws IllegalAccessException, IOException, InvocationTargetException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(N.m18266DjtfZs("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
        }
        AaYbLdHgwGP aaYbLdHgwGPSource = source();
        try {
            byte[] byteArray = aaYbLdHgwGPSource.readByteArray();
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, null);
            int length = byteArray.length;
            if (jContentLength == -1 || jContentLength == length) {
                return byteArray;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, th);
                throw th2;
            }
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(source(), m17180zyhKqkFVOX());
        this.reader = zyhkqkfvox;
        return zyhkqkfvox;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Jp.m17824qkFVOXoB(source());
    }

    public abstract long contentLength();

    public abstract X7 contentType();

    public abstract AaYbLdHgwGP source();

    public final String string() throws IllegalAccessException, IOException, InvocationTargetException {
        AaYbLdHgwGP aaYbLdHgwGPSource = source();
        try {
            AaYbLdHgwGP aaYbLdHgwGP = aaYbLdHgwGPSource;
            String string = aaYbLdHgwGP.readString(Jp.m17813XoBRSAaYbLdHgw(aaYbLdHgwGP, m17180zyhKqkFVOX()));
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPSource, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Charset m17180zyhKqkFVOX() {
        X7 x7ContentType = contentType();
        Charset charsetM19333ixm = x7ContentType == null ? null : x7ContentType.m19333ixm(EcrQTnpu.f22756EcrQTnpuWeUzy);
        return charsetM19333ixm == null ? EcrQTnpu.f22756EcrQTnpuWeUzy : charsetM19333ixm;
    }

    public static final AbstractC0195Cf create(C0100 c0100, X7 x7) {
        return Companion.m17182EcrQTnpuWeUzy(c0100, x7);
    }

    public static final AbstractC0195Cf create(X7 x7, long j, AaYbLdHgwGP aaYbLdHgwGP) {
        return Companion.m17184ixm(x7, j, aaYbLdHgwGP);
    }

    public static final AbstractC0195Cf create(X7 x7, C0100 c0100) {
        return Companion.m17183RSAaYb(x7, c0100);
    }

    public static final AbstractC0195Cf create(X7 x7, String str) {
        return Companion.m17189oBRSAaY(x7, str);
    }

    public static final AbstractC0195Cf create(X7 x7, byte[] bArr) {
        return Companion.m17187jtfZsNJMlC(x7, bArr);
    }

    public static final AbstractC0195Cf create(String str, X7 x7) {
        return Companion.m17188qkFVOXoBRSAaY(str, x7);
    }

    public static final AbstractC0195Cf create(byte[] bArr, X7 x7) {
        return Companion.m17185puWeUzyhK(bArr, x7);
    }
}
