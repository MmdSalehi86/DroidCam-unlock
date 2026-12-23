package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.applovin.shadow.okio.Segment;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback<SourceLoadable> {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final long f10602lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Format f10603EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final TransferListener f10604VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f10605RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f10606XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public byte[] f10608eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f10610OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean f10611Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final DataSource.Factory f10612EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f10613LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final TrackGroupArray f10614jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final DataSpec f10615hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final ArrayList f10607zyhKqkFVO = new ArrayList();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Loader f10609ZsNJMlCixm = new Loader("SingleSampleMediaPeriod");

    public final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f10617EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f10618hKqkFVOX;

        public SampleStreamImpl() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return SingleSampleMediaPeriod.this.f10606XoBRSAaYbLdHgw;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m11136EcrQTnpuWeUzy() {
            if (this.f10618hKqkFVOX == 2) {
                this.f10618hKqkFVOX = 1;
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo10785RSAaYb() throws IOException {
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            if (singleSampleMediaPeriod.f10611Cixm) {
                return;
            }
            singleSampleMediaPeriod.f10609ZsNJMlCixm.m11588fZsNJMl();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            m11137zyhKqkFVOX();
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            boolean z = singleSampleMediaPeriod.f10606XoBRSAaYbLdHgw;
            if (z && singleSampleMediaPeriod.f10608eUzyhK == null) {
                this.f10618hKqkFVOX = 2;
            }
            int i2 = this.f10618hKqkFVOX;
            if (i2 == 2) {
                decoderInputBuffer.m8775fZsNJMl(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                formatHolder.f9013EcrQTnpuWeUzy = singleSampleMediaPeriod.f10603EcrQTnpuWeU;
                this.f10618hKqkFVOX = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            Assertions.m8066oBRSAaY(singleSampleMediaPeriod.f10608eUzyhK);
            decoderInputBuffer.m8775fZsNJMl(1);
            decoderInputBuffer.f8654jtfZsNJMlC = 0L;
            if ((i & 4) == 0) {
                decoderInputBuffer.m8798xm(SingleSampleMediaPeriod.this.f10610OXoBRSAa);
                ByteBuffer byteBuffer = decoderInputBuffer.f8649RSAaY;
                SingleSampleMediaPeriod singleSampleMediaPeriod2 = SingleSampleMediaPeriod.this;
                byteBuffer.put(singleSampleMediaPeriod2.f10608eUzyhK, 0, singleSampleMediaPeriod2.f10610OXoBRSAa);
            }
            if ((i & 1) == 0) {
                this.f10618hKqkFVOX = 2;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo10787lCixm(long j) {
            m11137zyhKqkFVOX();
            if (j <= 0 || this.f10618hKqkFVOX == 2) {
                return 0;
            }
            this.f10618hKqkFVOX = 2;
            return 1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m11137zyhKqkFVOX() {
            if (this.f10617EcrQTnpuWeUz) {
                return;
            }
            SingleSampleMediaPeriod.this.f10613LdHgwGPDjtfZsNJM.m10953puWeUzyhK(MimeTypes.m7652puWeUzyhK(SingleSampleMediaPeriod.this.f10603EcrQTnpuWeU.f7273zyhKq), SingleSampleMediaPeriod.this.f10603EcrQTnpuWeU, 0, null, 0L);
            this.f10617EcrQTnpuWeUz = true;
        }
    }

    public static final class SourceLoadable implements Loader.Loadable {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final DataSpec f10619EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public byte[] f10620RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final StatsDataSource f10621ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f10622zyhKqkFVOX = LoadEventInfo.m10909zyhKqkFVOX();

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.f10619EcrQTnpuWeUzy = dataSpec;
            this.f10621ixm = new StatsDataSource(dataSource);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() {
            this.f10621ixm.m8601OXoBRSAaYbL();
            try {
                this.f10621ixm.mo8482EcrQTnpuWeUzy(this.f10619EcrQTnpuWeUzy);
                int i = 0;
                while (i != -1) {
                    int iM8600RSAaYbLdHgwGP = (int) this.f10621ixm.m8600RSAaYbLdHgwGP();
                    byte[] bArr = this.f10620RSAaYb;
                    if (bArr == null) {
                        this.f10620RSAaYb = new byte[Segment.SHARE_MINIMUM];
                    } else if (iM8600RSAaYbLdHgwGP == bArr.length) {
                        this.f10620RSAaYb = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    StatsDataSource statsDataSource = this.f10621ixm;
                    byte[] bArr2 = this.f10620RSAaYb;
                    i = statsDataSource.read(bArr2, iM8600RSAaYbLdHgwGP, bArr2.length - iM8600RSAaYbLdHgwGP);
                }
            } finally {
                DataSourceUtil.m8503zyhKqkFVOX(this.f10621ixm);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo11032EcrQTnpuWeUzy() {
        }
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.f10615hKqkFVOX = dataSpec;
        this.f10612EcrQTnpuWeUz = factory;
        this.f10604VOXoBRSAa = transferListener;
        this.f10603EcrQTnpuWeU = format;
        this.f10602lCixm = j;
        this.f10605RSAaY = loadErrorHandlingPolicy;
        this.f10613LdHgwGPDjtfZsNJM = eventDispatcher;
        this.f10611Cixm = z;
        this.f10614jtfZsNJMlC = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        return (this.f10606XoBRSAaYbLdHgw || this.f10609ZsNJMlCixm.m11589lCixm()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo11017puWeUzyhK(SourceLoadable sourceLoadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionM11586qkFVOXoBRSAaY;
        StatsDataSource statsDataSource = sourceLoadable.f10621ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f10622zyhKqkFVOX, sourceLoadable.f10619EcrQTnpuWeUzy, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, statsDataSource.m8600RSAaYbLdHgwGP());
        long jMo11581zyhKqkFVOX = this.f10605RSAaY.mo11581zyhKqkFVOX(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.f10603EcrQTnpuWeU, 0, null, 0L, Util.m8357npuWeUzy(this.f10602lCixm)), iOException, i));
        boolean z = jMo11581zyhKqkFVOX == -9223372036854775807L || i >= this.f10605RSAaY.mo11580ixm(1);
        if (this.f10611Cixm && z) {
            Log.m8164lCixm("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f10606XoBRSAaYbLdHgw = true;
            loadErrorActionM11586qkFVOXoBRSAaY = Loader.f11182jtfZsNJMlC;
        } else {
            loadErrorActionM11586qkFVOXoBRSAaY = jMo11581zyhKqkFVOX != -9223372036854775807L ? Loader.m11586qkFVOXoBRSAaY(false, jMo11581zyhKqkFVOX) : Loader.f11183qkFVOXoBRSAaY;
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionM11586qkFVOXoBRSAaY;
        boolean zM11598ixm = loadErrorAction.m11598ixm();
        this.f10613LdHgwGPDjtfZsNJM.m10955zyhKq(loadEventInfo, 1, -1, this.f10603EcrQTnpuWeU, 0, null, 0L, this.f10602lCixm, iOException, !zM11598ixm);
        if (!zM11598ixm) {
            this.f10605RSAaY.mo11579EcrQTnpuWeUzy(sourceLoadable.f10622zyhKqkFVOX);
        }
        return loadErrorAction;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public long mo10770EcrQTnpuWeU() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11011DjtfZsNJMl(SourceLoadable sourceLoadable, long j, long j2) {
        this.f10610OXoBRSAa = (int) sourceLoadable.f10621ixm.m8600RSAaYbLdHgwGP();
        this.f10608eUzyhK = (byte[]) Assertions.m8066oBRSAaY(sourceLoadable.f10620RSAaYb);
        this.f10606XoBRSAaYbLdHgw = true;
        StatsDataSource statsDataSource = sourceLoadable.f10621ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f10622zyhKqkFVOX, sourceLoadable.f10619EcrQTnpuWeUzy, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, this.f10610OXoBRSAa);
        this.f10605RSAaY.mo11579EcrQTnpuWeUzy(sourceLoadable.f10622zyhKqkFVOX);
        this.f10613LdHgwGPDjtfZsNJM.m10944DjtfZs(loadEventInfo, 1, -1, this.f10603EcrQTnpuWeU, 0, null, 0L, this.f10602lCixm);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m11134RSAaYbLdHgwGP() {
        this.f10609ZsNJMlCixm.m11587DjtfZs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo10774qkFVOXoB(long j) {
        for (int i = 0; i < this.f10607zyhKqkFVO.size(); i++) {
            ((SampleStreamImpl) this.f10607zyhKqkFVO.get(i)).m11136EcrQTnpuWeUzy();
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo10775ixm(long j, boolean z) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        return this.f10609ZsNJMlCixm.m11589lCixm();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        if (this.f10606XoBRSAaYbLdHgw || this.f10609ZsNJMlCixm.m11589lCixm() || this.f10609ZsNJMlCixm.m11591puWeUzyhK()) {
            return false;
        }
        DataSource dataSourceMo8498zyhKqkFVOX = this.f10612EcrQTnpuWeUz.mo8498zyhKqkFVOX();
        TransferListener transferListener = this.f10604VOXoBRSAa;
        if (transferListener != null) {
            dataSourceMo8498zyhKqkFVOX.mo8483RSAaYb(transferListener);
        }
        SourceLoadable sourceLoadable = new SourceLoadable(this.f10615hKqkFVOX, dataSourceMo8498zyhKqkFVOX);
        this.f10613LdHgwGPDjtfZsNJM.m10959zyhKqkFVOX(new LoadEventInfo(sourceLoadable.f10622zyhKqkFVOX, this.f10615hKqkFVOX, this.f10609ZsNJMlCixm.m11593zyhKq(sourceLoadable, this, this.f10605RSAaY.mo11580ixm(1))), 1, -1, this.f10603EcrQTnpuWeU, 0, null, 0L, this.f10602lCixm);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10779YbLdHgwGPDjtfZsN() {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                this.f10607zyhKqkFVO.remove(sampleStream);
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
                this.f10607zyhKqkFVO.add(sampleStreamImpl);
                sampleStreamArr[i] = sampleStreamImpl;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11008lCixm(SourceLoadable sourceLoadable, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = sourceLoadable.f10621ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f10622zyhKqkFVOX, sourceLoadable.f10619EcrQTnpuWeUzy, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, statsDataSource.m8600RSAaYbLdHgwGP());
        this.f10605RSAaY.mo11579EcrQTnpuWeUzy(sourceLoadable.f10622zyhKqkFVOX);
        this.f10613LdHgwGPDjtfZsNJM.m10945fZsNJMl(loadEventInfo, 1, -1, null, 0, null, 0L, this.f10602lCixm);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        return this.f10614jtfZsNJMlC;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        callback.mo9139RSAaYb(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        return this.f10606XoBRSAaYbLdHgw ? Long.MIN_VALUE : 0L;
    }
}
