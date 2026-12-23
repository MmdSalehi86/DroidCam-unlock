package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC0580ei;
import com.dev47apps.obsdroidcam.AbstractC1777KqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY;
import com.dev47apps.obsdroidcam.InterfaceC0363Yc;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final InterfaceC0363Yc f8392DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final HttpDataSource.RequestProperties f8393fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public InputStream f8394EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String f8395lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f8396DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public HttpURLConnection f8397RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean f8398qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f8399ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f8400puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final HttpDataSource.RequestProperties f8401YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public DataSpec f8402zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f8403jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f8404qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f8405OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f8406zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f8407oBRSAaY;

    public static final class Factory implements HttpDataSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public TransferListener f8408EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public String f8409RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f8410lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public InterfaceC0363Yc f8411ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f8412puWeUzyhK;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f8415qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final HttpDataSource.RequestProperties f8413zyhKqkFVOX = new HttpDataSource.RequestProperties();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f8416oBRSAaY = 8000;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f8414jtfZsNJMlC = 8000;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DefaultHttpDataSource mo8498zyhKqkFVOX() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.f8409RSAaYb, this.f8416oBRSAaY, this.f8414jtfZsNJMlC, this.f8415qkFVOXoBRSAaY, this.f8412puWeUzyhK, this.f8413zyhKqkFVOX, this.f8411ixm, this.f8410lCixm);
            TransferListener transferListener = this.f8408EcrQTnpuWeUzy;
            if (transferListener != null) {
                defaultHttpDataSource.mo8483RSAaYb(transferListener);
            }
            return defaultHttpDataSource;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Factory m8543ixm(String str) {
            this.f8409RSAaYb = str;
            return this;
        }
    }

    public static class NullFilteringHeadersMap extends AbstractC2479qkFVOXoBRSAaY {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Map f8417hKqkFVOX;

        public NullFilteringHeadersMap(Map map) {
            this.f8417hKqkFVOX = map;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static /* synthetic */ boolean m8544YbLdHgwGPDjtfZsN(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static /* synthetic */ boolean m8545zyhKqkFVOX(String str) {
            return str != null;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.m25870puWeUzyhK(obj);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        public Set entrySet() {
            return AbstractC0580ei.m20230EcrQTnpuWeUzy(super.entrySet(), new InterfaceC0363Yc() { // from class: androidx.media3.datasource.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m8544YbLdHgwGPDjtfZsN((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m25869lCixm(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.m25868fZsNJMl();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        public Set keySet() {
            return AbstractC0580ei.m20230EcrQTnpuWeUzy(super.keySet(), new InterfaceC0363Yc() { // from class: androidx.media3.datasource.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m8545zyhKqkFVOX((String) obj);
                }
            });
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2479qkFVOXoBRSAaY, java.util.Map
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC2593YbLdHgwGPDjt
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map mo22230oBRSAaY() {
            return this.f8417hKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static boolean m8533lCixm(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m8534AaYbLdHgwGPDjtfZ(HttpURLConnection httpURLConnection, long j) {
        if (httpURLConnection == null || Util.f8239zyhKqkFVOX > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) Assertions.m8066oBRSAaY(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        try {
            InputStream inputStream = this.f8394EcrQTnpuWeU;
            if (inputStream != null) {
                long j = this.f8396DjtfZsNJMl;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f8399ixm;
                }
                m8534AaYbLdHgwGPDjtfZ(this.f8397RSAaYbLdHgwGP, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, (DataSpec) Util.m8338lCixm(this.f8402zyhKq), 2000, 3);
                }
            }
            this.f8394EcrQTnpuWeU = null;
            m8537DjtfZsNJMl();
            if (this.f8406zyhKqkFVOX) {
                this.f8406zyhKqkFVOX = false;
                m8491EcrQTnpuWeU();
            }
        } catch (Throwable th) {
            this.f8394EcrQTnpuWeU = null;
            m8537DjtfZsNJMl();
            if (this.f8406zyhKqkFVOX) {
                this.f8406zyhKqkFVOX = false;
                m8491EcrQTnpuWeU();
            }
            throw th;
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            return m8539EcrQTnpuWeUz(bArr, i, i2);
        } catch (IOException e) {
            throw HttpDataSource.HttpDataSourceException.m8556ixm(e, (DataSpec) Util.m8338lCixm(this.f8402zyhKq), 2);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrM23448EcrQTnpuWeUzy;
        this.f8402zyhKq = dataSpec;
        long j = 0;
        this.f8399ixm = 0L;
        this.f8396DjtfZsNJMl = 0L;
        m8494zyhKqkFVOX(dataSpec);
        try {
            HttpURLConnection httpURLConnectionM8540xm = m8540xm(dataSpec);
            this.f8397RSAaYbLdHgwGP = httpURLConnectionM8540xm;
            this.f8405OXoBRSAaYbL = httpURLConnectionM8540xm.getResponseCode();
            String responseMessage = httpURLConnectionM8540xm.getResponseMessage();
            int i = this.f8405OXoBRSAaYbL;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM8540xm.getHeaderFields();
                if (this.f8405OXoBRSAaYbL == 416) {
                    if (dataSpec.f8363qkFVOXoBRSAaY == HttpUtil.m8589ixm(httpURLConnectionM8540xm.getHeaderField("Content-Range"))) {
                        this.f8406zyhKqkFVOX = true;
                        m8493OXoBRSAaYbL(dataSpec);
                        long j2 = dataSpec.f8359puWeUzyhK;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM8540xm.getErrorStream();
                try {
                    bArrM23448EcrQTnpuWeUzy = errorStream != null ? AbstractC1777KqkFVOXoB.m23448EcrQTnpuWeUzy(errorStream) : Util.f8242jtfZsNJMlC;
                } catch (IOException unused) {
                    bArrM23448EcrQTnpuWeUzy = Util.f8242jtfZsNJMlC;
                }
                byte[] bArr = bArrM23448EcrQTnpuWeUzy;
                m8537DjtfZsNJMl();
                throw new HttpDataSource.InvalidResponseCodeException(this.f8405OXoBRSAaYbL, responseMessage, this.f8405OXoBRSAaYbL == 416 ? new DataSourceException(2008) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionM8540xm.getContentType();
            InterfaceC0363Yc interfaceC0363Yc = this.f8392DjtfZs;
            if (interfaceC0363Yc != null && !interfaceC0363Yc.apply(contentType)) {
                m8537DjtfZsNJMl();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f8405OXoBRSAaYbL == 200) {
                long j3 = dataSpec.f8363qkFVOXoBRSAaY;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zM8533lCixm = m8533lCixm(httpURLConnectionM8540xm);
            if (zM8533lCixm) {
                this.f8396DjtfZsNJMl = dataSpec.f8359puWeUzyhK;
            } else {
                long j4 = dataSpec.f8359puWeUzyhK;
                if (j4 != -1) {
                    this.f8396DjtfZsNJMl = j4;
                } else {
                    long jM8588EcrQTnpuWeUzy = HttpUtil.m8588EcrQTnpuWeUzy(httpURLConnectionM8540xm.getHeaderField("Content-Length"), httpURLConnectionM8540xm.getHeaderField("Content-Range"));
                    this.f8396DjtfZsNJMl = jM8588EcrQTnpuWeUzy != -1 ? jM8588EcrQTnpuWeUzy - j : -1L;
                }
            }
            try {
                this.f8394EcrQTnpuWeU = httpURLConnectionM8540xm.getInputStream();
                if (zM8533lCixm) {
                    this.f8394EcrQTnpuWeU = new GZIPInputStream(this.f8394EcrQTnpuWeU);
                }
                this.f8406zyhKqkFVOX = true;
                m8493OXoBRSAaYbL(dataSpec);
                try {
                    m8535VOXoBRSAa(j, dataSpec);
                    return this.f8396DjtfZsNJMl;
                } catch (IOException e) {
                    m8537DjtfZsNJMl();
                    if (e instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 2000, 1);
                }
            } catch (IOException e2) {
                m8537DjtfZsNJMl();
                throw new HttpDataSource.HttpDataSourceException(e2, dataSpec, 2000, 1);
            }
        } catch (IOException e3) {
            m8537DjtfZsNJMl();
            throw HttpDataSource.HttpDataSourceException.m8556ixm(e3, dataSpec, 1);
        }
    }

    @Override // androidx.media3.datasource.BaseDataSource, androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        HttpURLConnection httpURLConnection = this.f8397RSAaYbLdHgwGP;
        return httpURLConnection == null ? AbstractC1985TnpuWeUzyhK.m24367fZsNJMl() : new NullFilteringHeadersMap(httpURLConnection.getHeaderFields());
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m8535VOXoBRSAa(long j, DataSpec dataSpec) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[Buffer.SEGMENTING_THRESHOLD];
        while (j > 0) {
            int i = ((InputStream) Util.m8338lCixm(this.f8394EcrQTnpuWeU)).read(bArr, 0, (int) Math.min(j, Buffer.SEGMENTING_THRESHOLD));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), dataSpec, 2000, 1);
            }
            if (i == -1) {
                throw new HttpDataSource.HttpDataSourceException(dataSpec, 2008, 1);
            }
            j -= (long) i;
            m8492RSAaYbLdHgwGP(i);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final HttpURLConnection m8536sNJMlCixm(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM8541hKqkFVOX = m8541hKqkFVOX(url);
        httpURLConnectionM8541hKqkFVOX.setConnectTimeout(this.f8404qkFVOXoBRSAaY);
        httpURLConnectionM8541hKqkFVOX.setReadTimeout(this.f8400puWeUzyhK);
        HashMap map2 = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f8393fZsNJMl;
        if (requestProperties != null) {
            map2.putAll(requestProperties.m8557zyhKqkFVOX());
        }
        map2.putAll(this.f8401YbLdHgwGPDjtfZsN.m8557zyhKqkFVOX());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM8541hKqkFVOX.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM8590zyhKqkFVOX = HttpUtil.m8590zyhKqkFVOX(j, j2);
        if (strM8590zyhKqkFVOX != null) {
            httpURLConnectionM8541hKqkFVOX.setRequestProperty("Range", strM8590zyhKqkFVOX);
        }
        String str = this.f8395lCixm;
        if (str != null) {
            httpURLConnectionM8541hKqkFVOX.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM8541hKqkFVOX.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnectionM8541hKqkFVOX.setInstanceFollowRedirects(z2);
        httpURLConnectionM8541hKqkFVOX.setDoOutput(bArr != null);
        httpURLConnectionM8541hKqkFVOX.setRequestMethod(DataSpec.m8504ixm(i));
        if (bArr == null) {
            httpURLConnectionM8541hKqkFVOX.connect();
            return httpURLConnectionM8541hKqkFVOX;
        }
        httpURLConnectionM8541hKqkFVOX.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM8541hKqkFVOX.connect();
        OutputStream outputStream = httpURLConnectionM8541hKqkFVOX.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM8541hKqkFVOX;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m8537DjtfZsNJMl() {
        HttpURLConnection httpURLConnection = this.f8397RSAaYbLdHgwGP;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m8163RSAaYb("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f8397RSAaYbLdHgwGP = null;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        HttpURLConnection httpURLConnection = this.f8397RSAaYbLdHgwGP;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final URL m8538ixm(URL url, String str, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource.HttpDataSourceException("Unsupported protocol redirect: " + protocol, dataSpec, 2001, 1);
            }
            if (this.f8407oBRSAaY || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f8403jtfZsNJMlC) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 2001, 1);
                }
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", dataSpec, 2001, 1);
        } catch (MalformedURLException e2) {
            throw new HttpDataSource.HttpDataSourceException(e2, dataSpec, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m8539EcrQTnpuWeUz(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f8396DjtfZsNJMl;
        if (j != -1) {
            long j2 = j - this.f8399ixm;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) Util.m8338lCixm(this.f8394EcrQTnpuWeU)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f8399ixm += (long) i3;
        m8492RSAaYbLdHgwGP(i3);
        return i3;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final HttpURLConnection m8540xm(DataSpec dataSpec) throws IOException {
        URL url = new URL(dataSpec.f8360zyhKqkFVOX.toString());
        int i = dataSpec.f8358ixm;
        byte[] bArr = dataSpec.f8355RSAaYb;
        long j = dataSpec.f8363qkFVOXoBRSAaY;
        long j2 = dataSpec.f8359puWeUzyhK;
        int i2 = 1;
        boolean zM8506RSAaYb = dataSpec.m8506RSAaYb(1);
        if (!this.f8407oBRSAaY && !this.f8403jtfZsNJMlC && !this.f8398qkFVOXoB) {
            return m8536sNJMlCixm(url, i, bArr, j, j2, zM8506RSAaYb, true, dataSpec.f8364oBRSAaY);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i4), dataSpec, 2001, 1);
            }
            HttpURLConnection httpURLConnectionM8536sNJMlCixm = m8536sNJMlCixm(url, i, bArr, j, j2, zM8506RSAaYb, false, dataSpec.f8364oBRSAaY);
            int responseCode = httpURLConnectionM8536sNJMlCixm.getResponseCode();
            String headerField = httpURLConnectionM8536sNJMlCixm.getHeaderField("Location");
            if ((i == i2 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM8536sNJMlCixm.disconnect();
                url = m8538ixm(url, headerField, dataSpec);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM8536sNJMlCixm;
                }
                httpURLConnectionM8536sNJMlCixm.disconnect();
                if (!this.f8398qkFVOXoB || responseCode != 302) {
                    bArr = null;
                    i = 1;
                }
                url = m8538ixm(url, headerField, dataSpec);
            }
            i3 = i4;
            i2 = 1;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public HttpURLConnection m8541hKqkFVOX(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    public DefaultHttpDataSource(String str, int i, int i2, boolean z, boolean z2, HttpDataSource.RequestProperties requestProperties, InterfaceC0363Yc interfaceC0363Yc, boolean z3) {
        super(true);
        this.f8395lCixm = str;
        this.f8404qkFVOXoBRSAaY = i;
        this.f8400puWeUzyhK = i2;
        this.f8407oBRSAaY = z;
        this.f8403jtfZsNJMlC = z2;
        if (z && z2) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f8393fZsNJMl = requestProperties;
        this.f8392DjtfZs = interfaceC0363Yc;
        this.f8401YbLdHgwGPDjtfZsN = new HttpDataSource.RequestProperties();
        this.f8398qkFVOXoB = z3;
    }
}
