package androidx.media3.exoplayer.source;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultMediaSourceFactory implements MediaSourceFactory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public DataSource.Factory f10305EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f10306DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public MediaSource.Factory f10307RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f10308fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f10309lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f10310qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SubtitleParser.Factory f10311ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public LoadErrorHandlingPolicy f10312puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DelegateFactoryLoader f10313zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f10314YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f10315zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AdsLoader.Provider f10316jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AdViewProvider f10317qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ExternalLoader f10318oBRSAaY;

    @Deprecated
    public interface AdsLoaderProvider extends AdsLoader.Provider {
    }

    public static final class DelegateFactoryLoader {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public DataSource.Factory f10320RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public LoadErrorHandlingPolicy f10321lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public DrmSessionManagerProvider f10323puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ExtractorsFactory f10324zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public SubtitleParser.Factory f10325jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public CmcdConfiguration.Factory f10326qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Map f10319EcrQTnpuWeUzy = new HashMap();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Map f10322ixm = new HashMap();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f10327oBRSAaY = true;

        public DelegateFactoryLoader(ExtractorsFactory extractorsFactory, SubtitleParser.Factory factory) {
            this.f10324zyhKqkFVOX = extractorsFactory;
            this.f10325jtfZsNJMlC = factory;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static /* synthetic */ MediaSource.Factory m10876ixm(DelegateFactoryLoader delegateFactoryLoader, DataSource.Factory factory) {
            return new ProgressiveMediaSource.Factory(factory, delegateFactoryLoader.f10324zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m10879DjtfZs(DataSource.Factory factory) {
            if (factory != this.f10320RSAaYb) {
                this.f10320RSAaYb = factory;
                this.f10319EcrQTnpuWeUzy.clear();
                this.f10322ixm.clear();
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final InterfaceC0494cl m10880fZsNJMl(int i) {
            try {
                return m10882lCixm(i);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m10881EcrQTnpuWeU(boolean z) {
            this.f10327oBRSAaY = z;
            this.f10324zyhKqkFVOX.mo12105ixm(z);
            Iterator it = this.f10322ixm.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo10873oBRSAaY(z);
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final InterfaceC0494cl m10882lCixm(int i) {
            InterfaceC0494cl interfaceC0494cl;
            InterfaceC0494cl interfaceC0494cl2;
            InterfaceC0494cl interfaceC0494cl3 = (InterfaceC0494cl) this.f10319EcrQTnpuWeUzy.get(Integer.valueOf(i));
            if (interfaceC0494cl3 != null) {
                return interfaceC0494cl3;
            }
            final DataSource.Factory factory = (DataSource.Factory) Assertions.m8066oBRSAaY(this.f10320RSAaYb);
            if (i == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                interfaceC0494cl = new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.source.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                    public final Object get() {
                        return DefaultMediaSourceFactory.m10858RSAaYbLdHgwGP(clsAsSubclass, factory);
                    }
                };
            } else {
                if (i != 1) {
                    if (i == 2) {
                        final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                        interfaceC0494cl = new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.source.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                            public final Object get() {
                                return DefaultMediaSourceFactory.m10858RSAaYbLdHgwGP(clsAsSubclass2, factory);
                            }
                        };
                    } else if (i == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                        interfaceC0494cl2 = new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.source.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                            public final Object get() {
                                return DefaultMediaSourceFactory.m10860zyhKq(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i);
                        }
                        interfaceC0494cl2 = new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.source.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                            public final Object get() {
                                return DefaultMediaSourceFactory.DelegateFactoryLoader.m10876ixm(this.f10905hKqkFVOX, factory);
                            }
                        };
                    }
                    this.f10319EcrQTnpuWeUzy.put(Integer.valueOf(i), interfaceC0494cl2);
                    return interfaceC0494cl2;
                }
                final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                interfaceC0494cl = new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.source.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                    public final Object get() {
                        return DefaultMediaSourceFactory.m10858RSAaYbLdHgwGP(clsAsSubclass4, factory);
                    }
                };
            }
            interfaceC0494cl2 = interfaceC0494cl;
            this.f10319EcrQTnpuWeUzy.put(Integer.valueOf(i), interfaceC0494cl2);
            return interfaceC0494cl2;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m10883RSAaYbLdHgwGP(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f10321lCixm = loadErrorHandlingPolicy;
            Iterator it = this.f10322ixm.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo10866ixm(loadErrorHandlingPolicy);
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m10884qkFVOXoB(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f10323puWeUzyhK = drmSessionManagerProvider;
            Iterator it = this.f10322ixm.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo10862RSAaYb(drmSessionManagerProvider);
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int[] m10885puWeUzyhK() {
            m10888jtfZsNJMlC();
            return Q.m18596qkFVOXoB(this.f10319EcrQTnpuWeUzy.keySet());
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m10886YbLdHgwGPDjtfZsN(CmcdConfiguration.Factory factory) {
            this.f10326qkFVOXoBRSAaY = factory;
            Iterator it = this.f10322ixm.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo10870qkFVOXoBRSAaY(factory);
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m10887zyhKq(int i) {
            ExtractorsFactory extractorsFactory = this.f10324zyhKqkFVOX;
            if (extractorsFactory instanceof DefaultExtractorsFactory) {
                ((DefaultExtractorsFactory) extractorsFactory).m12108YbLdHgwGPDjtfZsN(i);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m10888jtfZsNJMlC() {
            m10880fZsNJMl(0);
            m10880fZsNJMl(1);
            m10880fZsNJMl(2);
            m10880fZsNJMl(3);
            m10880fZsNJMl(4);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public MediaSource.Factory m10889qkFVOXoBRSAaY(int i) {
            MediaSource.Factory factory = (MediaSource.Factory) this.f10322ixm.get(Integer.valueOf(i));
            if (factory != null) {
                return factory;
            }
            MediaSource.Factory factory2 = (MediaSource.Factory) m10882lCixm(i).get();
            CmcdConfiguration.Factory factory3 = this.f10326qkFVOXoBRSAaY;
            if (factory3 != null) {
                factory2.mo10870qkFVOXoBRSAaY(factory3);
            }
            DrmSessionManagerProvider drmSessionManagerProvider = this.f10323puWeUzyhK;
            if (drmSessionManagerProvider != null) {
                factory2.mo10862RSAaYb(drmSessionManagerProvider);
            }
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f10321lCixm;
            if (loadErrorHandlingPolicy != null) {
                factory2.mo10866ixm(loadErrorHandlingPolicy);
            }
            factory2.mo10867zyhKqkFVOX(this.f10325jtfZsNJMlC);
            factory2.mo10873oBRSAaY(this.f10327oBRSAaY);
            this.f10322ixm.put(Integer.valueOf(i), factory2);
            return factory2;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m10890zyhKqkFVOX(SubtitleParser.Factory factory) {
            this.f10325jtfZsNJMlC = factory;
            this.f10324zyhKqkFVOX.mo12107zyhKqkFVOX(factory);
            Iterator it = this.f10322ixm.values().iterator();
            while (it.hasNext()) {
                ((MediaSource.Factory) it.next()).mo10867zyhKqkFVOX(factory);
            }
        }
    }

    public static final class UnknownSubtitlesExtractor implements Extractor {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Format f10328zyhKqkFVOX;

        public UnknownSubtitlesExtractor(Format format) {
            this.f10328zyhKqkFVOX = format;
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
            return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
            return extractorInput.mo12090zyhKqkFVOX(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public /* synthetic */ List mo10893lCixm() {
            return AbstractC1598ixm.m22654zyhKqkFVOX(this);
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo10894ixm() {
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
            TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(0, 3);
            extractorOutput.mo9269lCixm(new SeekMap.Unseekable(-9223372036854775807L));
            extractorOutput.mo9270RSAaYbLdHgwGP();
            trackOutputMo9268RSAaYb.mo11108oBRSAaY(this.f10328zyhKqkFVOX.m7402zyhKqkFVOX().m7450AaYbLdH("text/x-unknown").m7447xb13f1487(this.f10328zyhKqkFVOX.f7273zyhKq).m7454eUzyhK());
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo10896zyhKqkFVOX(long j, long j2) {
        }

        @Override // androidx.media3.extractor.Extractor
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
            return true;
        }
    }

    public DefaultMediaSourceFactory(Context context, ExtractorsFactory extractorsFactory) {
        this(new DefaultDataSource.Factory(context), extractorsFactory);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static MediaSource m10855DjtfZs(MediaItem mediaItem, MediaSource mediaSource) {
        MediaItem.ClippingConfiguration clippingConfiguration = mediaItem.f7361jtfZsNJMlC;
        if (clippingConfiguration.f7389EcrQTnpuWeUzy == 0 && clippingConfiguration.f7390RSAaYb == Long.MIN_VALUE && !clippingConfiguration.f7393jtfZsNJMlC) {
            return mediaSource;
        }
        MediaItem.ClippingConfiguration clippingConfiguration2 = mediaItem.f7361jtfZsNJMlC;
        return new ClippingMediaSource(mediaSource, clippingConfiguration2.f7389EcrQTnpuWeUzy, clippingConfiguration2.f7390RSAaYb, !clippingConfiguration2.f7394qkFVOXoBRSAaY, clippingConfiguration2.f7395oBRSAaY, clippingConfiguration2.f7393jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static MediaSource.Factory m10858RSAaYbLdHgwGP(Class cls, DataSource.Factory factory) {
        try {
            return (MediaSource.Factory) cls.getConstructor(DataSource.Factory.class).newInstance(factory);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m10859puWeUzyhK(DefaultMediaSourceFactory defaultMediaSourceFactory, Format format) {
        return new Extractor[]{defaultMediaSourceFactory.f10311ixm.mo12772zyhKqkFVOX(format) ? new SubtitleExtractor(defaultMediaSourceFactory.f10311ixm.mo12771ixm(format), format) : new UnknownSubtitlesExtractor(format)};
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static MediaSource.Factory m10860zyhKq(Class cls) {
        try {
            return (MediaSource.Factory) cls.getConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MediaSource mo10861EcrQTnpuWeUzy(MediaItem mediaItem) {
        Assertions.m8066oBRSAaY(mediaItem.f7356EcrQTnpuWeUzy);
        String scheme = mediaItem.f7356EcrQTnpuWeUzy.f7459zyhKqkFVOX.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((MediaSource.Factory) Assertions.m8066oBRSAaY(this.f10307RSAaYb)).mo10861EcrQTnpuWeUzy(mediaItem);
        }
        if (Objects.equals(mediaItem.f7356EcrQTnpuWeUzy.f7453EcrQTnpuWeUzy, "application/x-image-uri")) {
            return new ExternallyLoadedMediaSource.Factory(Util.m8364zyhKq(mediaItem.f7356EcrQTnpuWeUzy.f7455fZsNJMl), (ExternalLoader) Assertions.m8066oBRSAaY(this.f10318oBRSAaY)).mo10861EcrQTnpuWeUzy(mediaItem);
        }
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f7356EcrQTnpuWeUzy;
        int iM8395sNJMlC = Util.m8395sNJMlC(localConfiguration.f7459zyhKqkFVOX, localConfiguration.f7453EcrQTnpuWeUzy);
        if (mediaItem.f7356EcrQTnpuWeUzy.f7455fZsNJMl != -9223372036854775807L) {
            this.f10313zyhKqkFVOX.m10887zyhKq(1);
        }
        try {
            MediaSource.Factory factoryM10889qkFVOXoBRSAaY = this.f10313zyhKqkFVOX.m10889qkFVOXoBRSAaY(iM8395sNJMlC);
            MediaItem.LiveConfiguration.Builder builderM7531zyhKqkFVOX = mediaItem.f7357RSAaYb.m7531zyhKqkFVOX();
            if (mediaItem.f7357RSAaYb.f7438zyhKqkFVOX == -9223372036854775807L) {
                builderM7531zyhKqkFVOX.m7540YbLdHgwGPDjtfZsN(this.f10309lCixm);
            }
            if (mediaItem.f7357RSAaYb.f7436RSAaYb == -3.4028235E38f) {
                builderM7531zyhKqkFVOX.m7537fZsNJMl(this.f10306DjtfZs);
            }
            if (mediaItem.f7357RSAaYb.f7439oBRSAaY == -3.4028235E38f) {
                builderM7531zyhKqkFVOX.m7539puWeUzyhK(this.f10310qkFVOXoB);
            }
            if (mediaItem.f7357RSAaYb.f7435EcrQTnpuWeUzy == -9223372036854775807L) {
                builderM7531zyhKqkFVOX.m7538lCixm(this.f10308fZsNJMl);
            }
            if (mediaItem.f7357RSAaYb.f7437ixm == -9223372036854775807L) {
                builderM7531zyhKqkFVOX.m7542qkFVOXoBRSAaY(this.f10314YbLdHgwGPDjtfZsN);
            }
            MediaItem.LiveConfiguration liveConfigurationM7541jtfZsNJMlC = builderM7531zyhKqkFVOX.m7541jtfZsNJMlC();
            if (!liveConfigurationM7541jtfZsNJMlC.equals(mediaItem.f7357RSAaYb)) {
                mediaItem = mediaItem.m7499zyhKqkFVOX().m7501RSAaYb(liveConfigurationM7541jtfZsNJMlC).m7506zyhKqkFVOX();
            }
            MediaSource mediaSourceMo10861EcrQTnpuWeUzy = factoryM10889qkFVOXoBRSAaY.mo10861EcrQTnpuWeUzy(mediaItem);
            TnpuWeUzyhK tnpuWeUzyhK = ((MediaItem.LocalConfiguration) Util.m8338lCixm(mediaItem.f7356EcrQTnpuWeUzy)).f7461qkFVOXoBRSAaY;
            if (!tnpuWeUzyhK.isEmpty()) {
                MediaSource[] mediaSourceArr = new MediaSource[tnpuWeUzyhK.size() + 1];
                mediaSourceArr[0] = mediaSourceMo10861EcrQTnpuWeUzy;
                for (int i = 0; i < tnpuWeUzyhK.size(); i++) {
                    if (this.f10315zyhKq) {
                        final Format formatM7454eUzyhK = new Format.Builder().m7450AaYbLdH(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7480EcrQTnpuWeUzy).m7455SAaYbLdH(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7482ixm).m7462xm(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7481RSAaYb).m7477jtfZsNJMl(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7486oBRSAaY).m7459Cixm(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7484jtfZsNJMlC).m7440vIEcrQTnpuWeU(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7485qkFVOXoBRSAaY).m7454eUzyhK();
                        ProgressiveMediaSource.Factory factory = new ProgressiveMediaSource.Factory(this.f10305EcrQTnpuWeUzy, new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㙟µほñⲸåầi㛘xᚆmῥË㕰ëသ㣣ᚊ㧆Ⴐᯃ㢄㑬ㆴ㐈㴦Ἓ㿑ⴗ
                            @Override // androidx.media3.extractor.ExtractorsFactory
                            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                            public final Extractor[] mo12102EcrQTnpuWeUzy() {
                                return DefaultMediaSourceFactory.m10859puWeUzyhK(this.f22775EcrQTnpuWeUzy, formatM7454eUzyhK);
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public /* synthetic */ Extractor[] mo12104RSAaYb(Uri uri, Map map) {
                                return HgwGPDjtfZsNJMlC.m26003zyhKqkFVOX(this, uri, map);
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                            public /* synthetic */ ExtractorsFactory mo12105ixm(boolean z) {
                                return HgwGPDjtfZsNJMlC.m26000EcrQTnpuWeUzy(this, z);
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                            public /* synthetic */ ExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory2) {
                                return HgwGPDjtfZsNJMlC.m26002ixm(this, factory2);
                            }
                        });
                        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f10312puWeUzyhK;
                        if (loadErrorHandlingPolicy != null) {
                            factory.mo10866ixm(loadErrorHandlingPolicy);
                        }
                        mediaSourceArr[i + 1] = factory.mo10861EcrQTnpuWeUzy(MediaItem.m7498EcrQTnpuWeUzy(((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i)).f7483zyhKqkFVOX.toString()));
                    } else {
                        SingleSampleMediaSource.Factory factory2 = new SingleSampleMediaSource.Factory(this.f10305EcrQTnpuWeUzy);
                        LoadErrorHandlingPolicy loadErrorHandlingPolicy2 = this.f10312puWeUzyhK;
                        if (loadErrorHandlingPolicy2 != null) {
                            factory2.m11140EcrQTnpuWeUzy(loadErrorHandlingPolicy2);
                        }
                        mediaSourceArr[i + 1] = factory2.m11141zyhKqkFVOX((MediaItem.SubtitleConfiguration) tnpuWeUzyhK.get(i), -9223372036854775807L);
                    }
                }
                mediaSourceMo10861EcrQTnpuWeUzy = new MergingMediaSource(mediaSourceArr);
            }
            return m10865qkFVOXoB(mediaItem, m10855DjtfZs(mediaItem, mediaSourceMo10861EcrQTnpuWeUzy));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo10870qkFVOXoBRSAaY(CmcdConfiguration.Factory factory) {
        this.f10313zyhKqkFVOX.m10886YbLdHgwGPDjtfZsN((CmcdConfiguration.Factory) Assertions.m8066oBRSAaY(factory));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo10867zyhKqkFVOX(SubtitleParser.Factory factory) {
        this.f10311ixm = (SubtitleParser.Factory) Assertions.m8066oBRSAaY(factory);
        this.f10313zyhKqkFVOX.m10890zyhKqkFVOX(factory);
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final MediaSource m10865qkFVOXoB(MediaItem mediaItem, MediaSource mediaSource) {
        Assertions.m8066oBRSAaY(mediaItem.f7356EcrQTnpuWeUzy);
        MediaItem.AdsConfiguration adsConfiguration = mediaItem.f7356EcrQTnpuWeUzy.f7454RSAaYb;
        if (adsConfiguration == null) {
            return mediaSource;
        }
        AdsLoader.Provider provider = this.f10316jtfZsNJMlC;
        AdViewProvider adViewProvider = this.f10317qkFVOXoBRSAaY;
        if (provider == null || adViewProvider == null) {
            Log.m8166puWeUzyhK("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return mediaSource;
        }
        AdsLoader adsLoaderM11170zyhKqkFVOX = provider.m11170zyhKqkFVOX(adsConfiguration);
        if (adsLoaderM11170zyhKqkFVOX == null) {
            Log.m8166puWeUzyhK("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return mediaSource;
        }
        DataSpec dataSpec = new DataSpec(adsConfiguration.f7366zyhKqkFVOX);
        Object objM22166LdHgwGPDjtfZsNJM = adsConfiguration.f7365EcrQTnpuWeUzy;
        if (objM22166LdHgwGPDjtfZsNJM == null) {
            objM22166LdHgwGPDjtfZsNJM = TnpuWeUzyhK.m22166LdHgwGPDjtfZsNJM(mediaItem.f7360zyhKqkFVOX, mediaItem.f7356EcrQTnpuWeUzy.f7459zyhKqkFVOX, adsConfiguration.f7366zyhKqkFVOX);
        }
        return new AdsMediaSource(mediaSource, dataSpec, objM22166LdHgwGPDjtfZsNJM, this, adsLoaderM11170zyhKqkFVOX, adViewProvider);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo10873oBRSAaY(boolean z) {
        this.f10315zyhKq = z;
        this.f10313zyhKqkFVOX.m10881EcrQTnpuWeU(z);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int[] mo10869jtfZsNJMlC() {
        return this.f10313zyhKqkFVOX.m10885puWeUzyhK();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo10866ixm(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        this.f10312puWeUzyhK = (LoadErrorHandlingPolicy) Assertions.m8064jtfZsNJMlC(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f10313zyhKqkFVOX.m10883RSAaYbLdHgwGP(loadErrorHandlingPolicy);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DefaultMediaSourceFactory mo10862RSAaYb(DrmSessionManagerProvider drmSessionManagerProvider) {
        this.f10313zyhKqkFVOX.m10884qkFVOXoB((DrmSessionManagerProvider) Assertions.m8064jtfZsNJMlC(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    public DefaultMediaSourceFactory(DataSource.Factory factory) {
        this(factory, new DefaultExtractorsFactory());
    }

    public DefaultMediaSourceFactory(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
        this.f10305EcrQTnpuWeUzy = factory;
        DefaultSubtitleParserFactory defaultSubtitleParserFactory = new DefaultSubtitleParserFactory();
        this.f10311ixm = defaultSubtitleParserFactory;
        DelegateFactoryLoader delegateFactoryLoader = new DelegateFactoryLoader(extractorsFactory, defaultSubtitleParserFactory);
        this.f10313zyhKqkFVOX = delegateFactoryLoader;
        delegateFactoryLoader.m10879DjtfZs(factory);
        this.f10309lCixm = -9223372036854775807L;
        this.f10308fZsNJMl = -9223372036854775807L;
        this.f10314YbLdHgwGPDjtfZsN = -9223372036854775807L;
        this.f10306DjtfZs = -3.4028235E38f;
        this.f10310qkFVOXoB = -3.4028235E38f;
        this.f10315zyhKq = true;
    }
}
