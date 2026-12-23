package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f8375EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public DataSource f8376RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public DataSource f8377fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DataSource f8378lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final DataSource f8379ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public DataSource f8380puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f8381zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public DataSource f8382YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public DataSource f8383jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public DataSource f8384qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DataSource f8385oBRSAaY;

    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final DataSource.Factory f8386EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public TransferListener f8387ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f8388zyhKqkFVOX;

        public Factory(Context context) {
            this(context, new DefaultHttpDataSource.Factory());
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DefaultDataSource mo8498zyhKqkFVOX() {
            DefaultDataSource defaultDataSource = new DefaultDataSource(this.f8388zyhKqkFVOX, this.f8386EcrQTnpuWeUzy.mo8498zyhKqkFVOX());
            TransferListener transferListener = this.f8387ixm;
            if (transferListener != null) {
                defaultDataSource.mo8483RSAaYb(transferListener);
            }
            return defaultDataSource;
        }

        public Factory(Context context, DataSource.Factory factory) {
            this.f8388zyhKqkFVOX = context.getApplicationContext();
            this.f8386EcrQTnpuWeUzy = factory;
        }
    }

    public DefaultDataSource(Context context, DataSource dataSource) {
        this.f8381zyhKqkFVOX = context.getApplicationContext();
        this.f8379ixm = (DataSource) Assertions.m8066oBRSAaY(dataSource);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        DataSource dataSource = this.f8382YbLdHgwGPDjtfZsN;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                this.f8382YbLdHgwGPDjtfZsN = null;
            }
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        return ((DataSource) Assertions.m8066oBRSAaY(this.f8382YbLdHgwGPDjtfZsN)).read(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8382YbLdHgwGPDjtfZsN == null);
        String scheme = dataSpec.f8360zyhKqkFVOX.getScheme();
        if (Util.m8400Cixm(dataSpec.f8360zyhKqkFVOX)) {
            String path = dataSpec.f8360zyhKqkFVOX.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f8382YbLdHgwGPDjtfZsN = m8525DjtfZsNJMl();
            } else {
                this.f8382YbLdHgwGPDjtfZsN = m8522EcrQTnpuWeU();
            }
        } else if ("asset".equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8522EcrQTnpuWeU();
        } else if (AppLovinEventTypes.USER_VIEWED_CONTENT.equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8530zyhKqkFVOX();
        } else if ("rtmp".equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8523lCixm();
        } else if ("udp".equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8528xm();
        } else if ("data".equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8529OXoBRSAaYbL();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f8382YbLdHgwGPDjtfZsN = m8527ixm();
        } else {
            this.f8382YbLdHgwGPDjtfZsN = this.f8379ixm;
        }
        return this.f8382YbLdHgwGPDjtfZsN.mo8482EcrQTnpuWeUzy(dataSpec);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8379ixm.mo8483RSAaYb(transferListener);
        this.f8375EcrQTnpuWeUzy.add(transferListener);
        m8524sNJMlCixm(this.f8376RSAaYb, transferListener);
        m8524sNJMlCixm(this.f8385oBRSAaY, transferListener);
        m8524sNJMlCixm(this.f8383jtfZsNJMlC, transferListener);
        m8524sNJMlCixm(this.f8384qkFVOXoBRSAaY, transferListener);
        m8524sNJMlCixm(this.f8380puWeUzyhK, transferListener);
        m8524sNJMlCixm(this.f8378lCixm, transferListener);
        m8524sNJMlCixm(this.f8377fZsNJMl, transferListener);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final DataSource m8522EcrQTnpuWeU() {
        if (this.f8385oBRSAaY == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f8381zyhKqkFVOX);
            this.f8385oBRSAaY = assetDataSource;
            m8526RSAaYbLdHgwGP(assetDataSource);
        }
        return this.f8385oBRSAaY;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        DataSource dataSource = this.f8382YbLdHgwGPDjtfZsN;
        return dataSource == null ? Collections.EMPTY_MAP : dataSource.mo8484lCixm();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m8524sNJMlCixm(DataSource dataSource, TransferListener transferListener) {
        if (dataSource != null) {
            dataSource.mo8483RSAaYb(transferListener);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final DataSource m8525DjtfZsNJMl() {
        if (this.f8376RSAaYb == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f8376RSAaYb = fileDataSource;
            m8526RSAaYbLdHgwGP(fileDataSource);
        }
        return this.f8376RSAaYb;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m8526RSAaYbLdHgwGP(DataSource dataSource) {
        for (int i = 0; i < this.f8375EcrQTnpuWeUzy.size(); i++) {
            dataSource.mo8483RSAaYb((TransferListener) this.f8375EcrQTnpuWeUzy.get(i));
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        DataSource dataSource = this.f8382YbLdHgwGPDjtfZsN;
        if (dataSource == null) {
            return null;
        }
        return dataSource.mo8485qkFVOXoB();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final DataSource m8527ixm() {
        if (this.f8377fZsNJMl == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f8381zyhKqkFVOX);
            this.f8377fZsNJMl = rawResourceDataSource;
            m8526RSAaYbLdHgwGP(rawResourceDataSource);
        }
        return this.f8377fZsNJMl;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final DataSource m8528xm() {
        if (this.f8380puWeUzyhK == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f8380puWeUzyhK = udpDataSource;
            m8526RSAaYbLdHgwGP(udpDataSource);
        }
        return this.f8380puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final DataSource m8529OXoBRSAaYbL() {
        if (this.f8378lCixm == null) {
            DataSchemeDataSource dataSchemeDataSource = new DataSchemeDataSource();
            this.f8378lCixm = dataSchemeDataSource;
            m8526RSAaYbLdHgwGP(dataSchemeDataSource);
        }
        return this.f8378lCixm;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final DataSource m8530zyhKqkFVOX() {
        if (this.f8383jtfZsNJMlC == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f8381zyhKqkFVOX);
            this.f8383jtfZsNJMlC = contentDataSource;
            m8526RSAaYbLdHgwGP(contentDataSource);
        }
        return this.f8383jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final DataSource m8523lCixm() {
        if (this.f8384qkFVOXoBRSAaY == null) {
            try {
                DataSource dataSource = (DataSource) Class.forName(QoFXof.yivC).getConstructor(null).newInstance(null);
                this.f8384qkFVOXoBRSAaY = dataSource;
                m8526RSAaYbLdHgwGP(dataSource);
            } catch (ClassNotFoundException unused) {
                Log.m8166puWeUzyhK("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f8384qkFVOXoBRSAaY == null) {
                this.f8384qkFVOXoBRSAaY = this.f8379ixm;
            }
        }
        return this.f8384qkFVOXoBRSAaY;
    }
}
