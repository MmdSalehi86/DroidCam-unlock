package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.PlaceholderDataSource;
import androidx.media3.datasource.PriorityDataSource;
import androidx.media3.datasource.TeeDataSource;
import androidx.media3.datasource.TransferListener;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import java.io.File;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CacheDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataSource f8530EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public DataSpec f8531DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final DataSource f8532RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Uri f8533fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f8534EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f8535lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f8536lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f8537DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f8538RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public DataSource f8539qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f8540ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final DataSource f8541ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f8542puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Cache f8543zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public DataSpec f8544YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f8545zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final EventListener f8546jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f8547qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f8548OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public CacheSpan f8549zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final CacheKeyFactory f8550oBRSAaY;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    public interface EventListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void m8639EcrQTnpuWeUzy(long j, long j2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m8640zyhKqkFVOX(int i);
    }

    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public DataSource.Factory f8551EcrQTnpuWeUzy = new FileDataSource.Factory();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public CacheKeyFactory f8552RSAaYb = CacheKeyFactory.f8566zyhKqkFVOX;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public EventListener f8553fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f8554lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public DataSink.Factory f8555ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f8556puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Cache f8557zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public DataSource.Factory f8558jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public PriorityTaskManager f8559qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f8560oBRSAaY;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public CacheDataSource mo8498zyhKqkFVOX() {
            DataSource.Factory factory = this.f8558jtfZsNJMlC;
            return m8650oBRSAaY(factory != null ? factory.mo8498zyhKqkFVOX() : null, this.f8554lCixm, this.f8556puWeUzyhK);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public CacheDataSource m8642RSAaYb() {
            return m8650oBRSAaY(null, this.f8554lCixm | 1, -4000);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Factory m8643fZsNJMl(int i) {
            this.f8554lCixm = i;
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Factory m8644lCixm(DataSink.Factory factory) {
            this.f8555ixm = factory;
            this.f8560oBRSAaY = factory == null;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CacheDataSource m8645ixm() {
            DataSource.Factory factory = this.f8558jtfZsNJMlC;
            return m8650oBRSAaY(factory != null ? factory.mo8498zyhKqkFVOX() : null, this.f8554lCixm | 1, -4000);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Factory m8646puWeUzyhK(DataSource.Factory factory) {
            this.f8551EcrQTnpuWeUzy = factory;
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Factory m8647YbLdHgwGPDjtfZsN(DataSource.Factory factory) {
            this.f8558jtfZsNJMlC = factory;
            return this;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public PriorityTaskManager m8648jtfZsNJMlC() {
            return this.f8559qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Factory m8649qkFVOXoBRSAaY(Cache cache) {
            this.f8557zyhKqkFVOX = cache;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final CacheDataSource m8650oBRSAaY(DataSource dataSource, int i, int i2) {
            DataSink dataSinkMo8497zyhKqkFVOX;
            Cache cache = (Cache) Assertions.m8066oBRSAaY(this.f8557zyhKqkFVOX);
            if (this.f8560oBRSAaY || dataSource == null) {
                dataSinkMo8497zyhKqkFVOX = null;
            } else {
                DataSink.Factory factory = this.f8555ixm;
                dataSinkMo8497zyhKqkFVOX = factory != null ? factory.mo8497zyhKqkFVOX() : new CacheDataSink.Factory().m8624EcrQTnpuWeUzy(cache).mo8497zyhKqkFVOX();
            }
            return new CacheDataSource(cache, dataSource, this.f8551EcrQTnpuWeUzy.mo8498zyhKqkFVOX(), dataSinkMo8497zyhKqkFVOX, this.f8552RSAaYb, i, this.f8559qkFVOXoBRSAaY, i2, this.f8553fZsNJMl);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Uri m8625OXoBRSAaYbL(Cache cache, String str, Uri uri) {
        Uri uriM23665EcrQTnpuWeUzy = AbstractC1819ZsNJM.m23665EcrQTnpuWeUzy(cache.mo8612ixm(str));
        return uriM23665EcrQTnpuWeUzy != null ? uriM23665EcrQTnpuWeUzy : uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8544YbLdHgwGPDjtfZsN = null;
        this.f8533fZsNJMl = null;
        this.f8538RSAaYbLdHgwGP = 0L;
        m8635AaYbLdHgwGPDjtfZ();
        try {
            m8632RSAaYbLdHgwGP();
        } catch (Throwable th) {
            m8631DjtfZsNJMl(th);
            throw th;
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f8534EcrQTnpuWeU == 0) {
            return -1;
        }
        DataSpec dataSpec = (DataSpec) Assertions.m8066oBRSAaY(this.f8544YbLdHgwGPDjtfZsN);
        DataSpec dataSpec2 = (DataSpec) Assertions.m8066oBRSAaY(this.f8531DjtfZs);
        try {
            if (this.f8538RSAaYbLdHgwGP >= this.f8536lCixm) {
                m8634EcrQTnpuWeUz(dataSpec, true);
            }
            int i3 = ((DataSource) Assertions.m8066oBRSAaY(this.f8539qkFVOXoB)).read(bArr, i, i2);
            if (i3 == -1) {
                if (m8636xm()) {
                    long j = dataSpec2.f8359puWeUzyhK;
                    if (j == -1 || this.f8545zyhKq < j) {
                        m8627VOXoBRSAa((String) Util.m8338lCixm(dataSpec.f8357lCixm));
                        return i3;
                    }
                }
                long j2 = this.f8534EcrQTnpuWeU;
                if (j2 <= 0) {
                    if (j2 == -1) {
                    }
                }
                m8632RSAaYbLdHgwGP();
                m8634EcrQTnpuWeUz(dataSpec, false);
                return read(bArr, i, i2);
            }
            if (m8629lCixm()) {
                this.f8540ixm += (long) i3;
            }
            long j3 = i3;
            this.f8538RSAaYbLdHgwGP += j3;
            this.f8545zyhKq += j3;
            long j4 = this.f8534EcrQTnpuWeU;
            if (j4 != -1) {
                this.f8534EcrQTnpuWeU = j4 - j3;
                return i3;
            }
            return i3;
        } catch (Throwable th) {
            m8631DjtfZsNJMl(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        try {
            String strMo8662zyhKqkFVOX = this.f8550oBRSAaY.mo8662zyhKqkFVOX(dataSpec);
            DataSpec dataSpecM8517zyhKqkFVOX = dataSpec.m8507zyhKqkFVOX().m8519jtfZsNJMlC(strMo8662zyhKqkFVOX).m8517zyhKqkFVOX();
            this.f8544YbLdHgwGPDjtfZsN = dataSpecM8517zyhKqkFVOX;
            this.f8533fZsNJMl = m8625OXoBRSAaYbL(this.f8543zyhKqkFVOX, strMo8662zyhKqkFVOX, dataSpecM8517zyhKqkFVOX.f8360zyhKqkFVOX);
            this.f8538RSAaYbLdHgwGP = dataSpec.f8363qkFVOXoBRSAaY;
            int iM8628RSAaY = m8628RSAaY(dataSpec);
            boolean z = iM8628RSAaY != -1;
            this.f8537DjtfZsNJMl = z;
            if (z) {
                m8638hKqkFVOX(iM8628RSAaY);
            }
            if (this.f8537DjtfZsNJMl) {
                this.f8534EcrQTnpuWeU = -1L;
            } else {
                long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(this.f8543zyhKqkFVOX.mo8612ixm(strMo8662zyhKqkFVOX));
                this.f8534EcrQTnpuWeU = jM23666zyhKqkFVOX;
                if (jM23666zyhKqkFVOX != -1) {
                    long j = jM23666zyhKqkFVOX - dataSpec.f8363qkFVOXoBRSAaY;
                    this.f8534EcrQTnpuWeU = j;
                    if (j < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = dataSpec.f8359puWeUzyhK;
            if (jMin != -1) {
                long j2 = this.f8534EcrQTnpuWeU;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.f8534EcrQTnpuWeU = jMin;
            }
            long j3 = this.f8534EcrQTnpuWeU;
            if (j3 > 0 || j3 == -1) {
                m8634EcrQTnpuWeUz(dataSpecM8517zyhKqkFVOX, false);
            }
            long j4 = dataSpec.f8359puWeUzyhK;
            return j4 != -1 ? j4 : this.f8534EcrQTnpuWeU;
        } catch (Throwable th) {
            m8631DjtfZsNJMl(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8530EcrQTnpuWeUzy.mo8483RSAaYb(transferListener);
        this.f8532RSAaYb.mo8483RSAaYb(transferListener);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Cache m8626EcrQTnpuWeU() {
        return this.f8543zyhKqkFVOX;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        return m8636xm() ? this.f8532RSAaYb.mo8484lCixm() : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m8627VOXoBRSAa(String str) {
        this.f8534EcrQTnpuWeU = 0L;
        if (m8630sNJMlCixm()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.m8730qkFVOXoBRSAaY(contentMetadataMutations, this.f8538RSAaYbLdHgwGP);
            this.f8543zyhKqkFVOX.mo8615YbLdHgwGPDjtfZsN(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int m8628RSAaY(DataSpec dataSpec) {
        if (this.f8542puWeUzyhK && this.f8548OXoBRSAaYbL) {
            return 0;
        }
        return (this.f8535lCixm && dataSpec.f8359puWeUzyhK == -1) ? 1 : -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m8629lCixm() {
        return this.f8539qkFVOXoB == this.f8530EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m8630sNJMlCixm() {
        return this.f8539qkFVOXoB == this.f8541ixm;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m8631DjtfZsNJMl(Throwable th) {
        if (m8629lCixm() || (th instanceof Cache.CacheException)) {
            this.f8548OXoBRSAaYbL = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m8632RSAaYbLdHgwGP() {
        DataSource dataSource = this.f8539qkFVOXoB;
        if (dataSource == null) {
            return;
        }
        try {
            dataSource.close();
        } finally {
            this.f8531DjtfZs = null;
            this.f8539qkFVOXoB = null;
            CacheSpan cacheSpan = this.f8549zyhKqkFVOX;
            if (cacheSpan != null) {
                this.f8543zyhKqkFVOX.mo8607EcrQTnpuWeUzy(cacheSpan);
                this.f8549zyhKqkFVOX = null;
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8533fZsNJMl;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m8633ixm() {
        return this.f8539qkFVOXoB == this.f8532RSAaYb;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m8634EcrQTnpuWeUz(DataSpec dataSpec, boolean z) throws InterruptedIOException {
        CacheSpan cacheSpanMo8613puWeUzyhK;
        long jMin;
        DataSpec dataSpecM8517zyhKqkFVOX;
        DataSource dataSource;
        String str = (String) Util.m8338lCixm(dataSpec.f8357lCixm);
        if (this.f8537DjtfZsNJMl) {
            cacheSpanMo8613puWeUzyhK = null;
        } else if (this.f8547qkFVOXoBRSAaY) {
            try {
                cacheSpanMo8613puWeUzyhK = this.f8543zyhKqkFVOX.mo8613puWeUzyhK(str, this.f8538RSAaYbLdHgwGP, this.f8534EcrQTnpuWeU);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpanMo8613puWeUzyhK = this.f8543zyhKqkFVOX.mo8616jtfZsNJMlC(str, this.f8538RSAaYbLdHgwGP, this.f8534EcrQTnpuWeU);
        }
        if (cacheSpanMo8613puWeUzyhK == null) {
            dataSource = this.f8532RSAaYb;
            dataSpecM8517zyhKqkFVOX = dataSpec.m8507zyhKqkFVOX().m8516puWeUzyhK(this.f8538RSAaYbLdHgwGP).m8520qkFVOXoBRSAaY(this.f8534EcrQTnpuWeU).m8517zyhKqkFVOX();
        } else if (cacheSpanMo8613puWeUzyhK.f8568RSAaY) {
            Uri uriFromFile = Uri.fromFile((File) Util.m8338lCixm(cacheSpanMo8613puWeUzyhK.f8570LdHgwGPDjtfZsNJM));
            long j = cacheSpanMo8613puWeUzyhK.f8569EcrQTnpuWeUz;
            long j2 = this.f8538RSAaYbLdHgwGP - j;
            long jMin2 = cacheSpanMo8613puWeUzyhK.f8567VOXoBRSAa - j2;
            long j3 = this.f8534EcrQTnpuWeU;
            if (j3 != -1) {
                jMin2 = Math.min(jMin2, j3);
            }
            dataSpecM8517zyhKqkFVOX = dataSpec.m8507zyhKqkFVOX().m8514lCixm(uriFromFile).m8518YbLdHgwGPDjtfZsN(j).m8516puWeUzyhK(j2).m8520qkFVOXoBRSAaY(jMin2).m8517zyhKqkFVOX();
            dataSource = this.f8530EcrQTnpuWeUzy;
        } else {
            if (cacheSpanMo8613puWeUzyhK.m8664puWeUzyhK()) {
                jMin = this.f8534EcrQTnpuWeU;
            } else {
                jMin = cacheSpanMo8613puWeUzyhK.f8567VOXoBRSAa;
                long j4 = this.f8534EcrQTnpuWeU;
                if (j4 != -1) {
                    jMin = Math.min(jMin, j4);
                }
            }
            dataSpecM8517zyhKqkFVOX = dataSpec.m8507zyhKqkFVOX().m8516puWeUzyhK(this.f8538RSAaYbLdHgwGP).m8520qkFVOXoBRSAaY(jMin).m8517zyhKqkFVOX();
            dataSource = this.f8541ixm;
            if (dataSource == null) {
                dataSource = this.f8532RSAaYb;
                this.f8543zyhKqkFVOX.mo8607EcrQTnpuWeUzy(cacheSpanMo8613puWeUzyhK);
                cacheSpanMo8613puWeUzyhK = null;
            }
        }
        this.f8536lCixm = (this.f8537DjtfZsNJMl || dataSource != this.f8532RSAaYb) ? Long.MAX_VALUE : this.f8538RSAaYbLdHgwGP + 102400;
        if (z) {
            Assertions.m8065qkFVOXoBRSAaY(m8633ixm());
            if (dataSource == this.f8532RSAaYb) {
                return;
            }
            try {
                m8632RSAaYbLdHgwGP();
            } catch (Throwable th) {
                if (((CacheSpan) Util.m8338lCixm(cacheSpanMo8613puWeUzyhK)).m8665oBRSAaY()) {
                    this.f8543zyhKqkFVOX.mo8607EcrQTnpuWeUzy(cacheSpanMo8613puWeUzyhK);
                }
                throw th;
            }
        }
        if (cacheSpanMo8613puWeUzyhK != null && cacheSpanMo8613puWeUzyhK.m8665oBRSAaY()) {
            this.f8549zyhKqkFVOX = cacheSpanMo8613puWeUzyhK;
        }
        this.f8539qkFVOXoB = dataSource;
        this.f8531DjtfZs = dataSpecM8517zyhKqkFVOX;
        this.f8545zyhKq = 0L;
        long jMo8482EcrQTnpuWeUzy = dataSource.mo8482EcrQTnpuWeUzy(dataSpecM8517zyhKqkFVOX);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecM8517zyhKqkFVOX.f8359puWeUzyhK == -1 && jMo8482EcrQTnpuWeUzy != -1) {
            this.f8534EcrQTnpuWeU = jMo8482EcrQTnpuWeUzy;
            ContentMetadataMutations.m8730qkFVOXoBRSAaY(contentMetadataMutations, this.f8538RSAaYbLdHgwGP + jMo8482EcrQTnpuWeUzy);
        }
        if (m8636xm()) {
            Uri uriMo8485qkFVOXoB = dataSource.mo8485qkFVOXoB();
            this.f8533fZsNJMl = uriMo8485qkFVOXoB;
            ContentMetadataMutations.m8729puWeUzyhK(contentMetadataMutations, dataSpec.f8360zyhKqkFVOX.equals(uriMo8485qkFVOXoB) ? null : this.f8533fZsNJMl);
        }
        if (m8630sNJMlCixm()) {
            this.f8543zyhKqkFVOX.mo8615YbLdHgwGPDjtfZsN(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m8635AaYbLdHgwGPDjtfZ() {
        EventListener eventListener = this.f8546jtfZsNJMlC;
        if (eventListener == null || this.f8540ixm <= 0) {
            return;
        }
        eventListener.m8639EcrQTnpuWeUzy(this.f8543zyhKqkFVOX.mo8608DjtfZs(), this.f8540ixm);
        this.f8540ixm = 0L;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m8636xm() {
        return !m8629lCixm();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public CacheKeyFactory m8637zyhKqkFVOX() {
        return this.f8550oBRSAaY;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m8638hKqkFVOX(int i) {
        EventListener eventListener = this.f8546jtfZsNJMlC;
        if (eventListener != null) {
            eventListener.m8640zyhKqkFVOX(i);
        }
    }

    public CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, CacheKeyFactory cacheKeyFactory, int i, PriorityTaskManager priorityTaskManager, int i2, EventListener eventListener) {
        this.f8543zyhKqkFVOX = cache;
        this.f8530EcrQTnpuWeUzy = dataSource2;
        this.f8550oBRSAaY = cacheKeyFactory == null ? CacheKeyFactory.f8566zyhKqkFVOX : cacheKeyFactory;
        this.f8547qkFVOXoBRSAaY = (i & 1) != 0;
        this.f8542puWeUzyhK = (i & 2) != 0;
        this.f8535lCixm = (i & 4) != 0;
        if (dataSource != null) {
            dataSource = priorityTaskManager != null ? new PriorityDataSource(dataSource, priorityTaskManager, i2) : dataSource;
            this.f8532RSAaYb = dataSource;
            this.f8541ixm = dataSink != null ? new TeeDataSource(dataSource, dataSink) : null;
        } else {
            this.f8532RSAaYb = PlaceholderDataSource.f8479zyhKqkFVOX;
            this.f8541ixm = null;
        }
        this.f8546jtfZsNJMlC = eventListener;
    }
}
