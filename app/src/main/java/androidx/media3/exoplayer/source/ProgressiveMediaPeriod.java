package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback<ExtractingLoadable>, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f10443vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f10445hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Allocator f10446lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public boolean f10447EcrQTnpuW;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public long f10450Cixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final long f10453EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final DrmSessionManager f10454VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public TrackState f10455LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f10456RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Listener f10458zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f10459kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final ProgressiveMediaExtractor f10460eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f10461SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final String f10462ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f10463x6428a58a;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f10466Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public IcyHeaders f10467sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final long f10468Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final DataSource f10469EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public long f10470YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean f10472zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f10473LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f10474MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f10475ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public int f10476JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public MediaPeriod.Callback f10477VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f10478Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f10479jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f10480Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public SeekMap f10481tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Uri f10482hKqkFVOX;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final Map f10442jtfZsNJMl = m10992YbLdHgw();

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static final Format f10441x30d4d93a = new Format.Builder().m7440vIEcrQTnpuWeU("icy").m7450AaYbLdH("application/x-icy").m7454eUzyhK();

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Loader f10457XoBRSAaYbLdHgw = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final ConditionVariable f10464OXoBRSAa = new ConditionVariable();

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Runnable f10471YbLdHgw = new Runnable() { // from class: androidx.media3.exoplayer.source.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K
        @Override // java.lang.Runnable
        public final void run() {
            this.f10900hKqkFVOX.m11014YbLdHgwGPDjtfZsN();
        }
    };

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final Runnable f10451OXoBRS = new Runnable() { // from class: androidx.media3.exoplayer.source.ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod.m10994AaYbLdHgwGPDjtfZ(this.f10897hKqkFVOX);
        }
    };

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Handler f10449xb13f1487 = Util.m8342VOXoBRSAa();

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public TrackId[] f10465YbLdHgwGPDjtfZsN = new TrackId[0];

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public SampleQueue[] f10452zyhKq = new SampleQueue[0];

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public long f10444RSAaYbLdHg = -9223372036854775807L;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f10448 = 1;

    public final class ExtractingLoadable implements Loader.Loadable, IcyDataSource.Listener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Uri f10484EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public TrackOutput f10485DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final ProgressiveMediaExtractor f10486RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long f10487fZsNJMl;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f10489qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final StatsDataSource f10490ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public volatile boolean f10491puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final ConditionVariable f10495jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ExtractorOutput f10497oBRSAaY;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final PositionHolder f10496qkFVOXoBRSAaY = new PositionHolder();

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f10488lCixm = true;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f10492zyhKqkFVOX = LoadEventInfo.m10909zyhKqkFVOX();

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public DataSpec f10493YbLdHgwGPDjtfZsN = m11034puWeUzyhK(0);

        public ExtractingLoadable(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.f10484EcrQTnpuWeUzy = uri;
            this.f10490ixm = new StatsDataSource(dataSource);
            this.f10486RSAaYb = progressiveMediaExtractor;
            this.f10497oBRSAaY = extractorOutput;
            this.f10495jtfZsNJMlC = conditionVariable;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() {
            int iMo10765oBRSAaY = 0;
            while (iMo10765oBRSAaY == 0 && !this.f10491puWeUzyhK) {
                try {
                    long j = this.f10496qkFVOXoBRSAaY.f11871zyhKqkFVOX;
                    DataSpec dataSpecM11034puWeUzyhK = m11034puWeUzyhK(j);
                    this.f10493YbLdHgwGPDjtfZsN = dataSpecM11034puWeUzyhK;
                    long jMo8482EcrQTnpuWeUzy = this.f10490ixm.mo8482EcrQTnpuWeUzy(dataSpecM11034puWeUzyhK);
                    if (this.f10491puWeUzyhK) {
                        if (iMo10765oBRSAaY != 1 && this.f10486RSAaYb.mo10760EcrQTnpuWeUzy() != -1) {
                            this.f10496qkFVOXoBRSAaY.f11871zyhKqkFVOX = this.f10486RSAaYb.mo10760EcrQTnpuWeUzy();
                        }
                        DataSourceUtil.m8503zyhKqkFVOX(this.f10490ixm);
                        return;
                    }
                    if (jMo8482EcrQTnpuWeUzy != -1) {
                        jMo8482EcrQTnpuWeUzy += j;
                        ProgressiveMediaPeriod.this.m11006LdHgwGPDjtfZ();
                    }
                    long j2 = jMo8482EcrQTnpuWeUzy;
                    ProgressiveMediaPeriod.this.f10467sNJMlCixm = IcyHeaders.m12345zyhKqkFVOX(this.f10490ixm.mo8484lCixm());
                    DataReader icyDataSource = this.f10490ixm;
                    if (ProgressiveMediaPeriod.this.f10467sNJMlCixm != null && ProgressiveMediaPeriod.this.f10467sNJMlCixm.f12097jtfZsNJMlC != -1) {
                        icyDataSource = new IcyDataSource(this.f10490ixm, ProgressiveMediaPeriod.this.f10467sNJMlCixm.f12097jtfZsNJMlC, this);
                        TrackOutput trackOutputM11022VOXoBRSAaYb = ProgressiveMediaPeriod.this.m11022VOXoBRSAaYb();
                        this.f10485DjtfZs = trackOutputM11022VOXoBRSAaYb;
                        trackOutputM11022VOXoBRSAaYb.mo11108oBRSAaY(ProgressiveMediaPeriod.f10441x30d4d93a);
                    }
                    this.f10486RSAaYb.mo10764jtfZsNJMlC(icyDataSource, this.f10484EcrQTnpuWeUzy, this.f10490ixm.mo8484lCixm(), j, j2, this.f10497oBRSAaY);
                    if (ProgressiveMediaPeriod.this.f10467sNJMlCixm != null) {
                        this.f10486RSAaYb.mo10761RSAaYb();
                    }
                    if (this.f10488lCixm) {
                        this.f10486RSAaYb.mo10763zyhKqkFVOX(j, this.f10487fZsNJMl);
                        this.f10488lCixm = false;
                    }
                    while (iMo10765oBRSAaY == 0 && !this.f10491puWeUzyhK) {
                        try {
                            this.f10495jtfZsNJMlC.m8092zyhKqkFVOX();
                            iMo10765oBRSAaY = this.f10486RSAaYb.mo10765oBRSAaY(this.f10496qkFVOXoBRSAaY);
                            long jMo10760EcrQTnpuWeUzy = this.f10486RSAaYb.mo10760EcrQTnpuWeUzy();
                            if (jMo10760EcrQTnpuWeUzy > ProgressiveMediaPeriod.this.f10453EcrQTnpuWeU + j) {
                                this.f10495jtfZsNJMlC.m8090RSAaYb();
                                ProgressiveMediaPeriod.this.f10449xb13f1487.post(ProgressiveMediaPeriod.this.f10451OXoBRS);
                                j = jMo10760EcrQTnpuWeUzy;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo10765oBRSAaY == 1) {
                        iMo10765oBRSAaY = 0;
                    } else if (this.f10486RSAaYb.mo10760EcrQTnpuWeUzy() != -1) {
                        this.f10496qkFVOXoBRSAaY.f11871zyhKqkFVOX = this.f10486RSAaYb.mo10760EcrQTnpuWeUzy();
                    }
                    DataSourceUtil.m8503zyhKqkFVOX(this.f10490ixm);
                } catch (Throwable th) {
                    if (iMo10765oBRSAaY != 1 && this.f10486RSAaYb.mo10760EcrQTnpuWeUzy() != -1) {
                        this.f10496qkFVOXoBRSAaY.f11871zyhKqkFVOX = this.f10486RSAaYb.mo10760EcrQTnpuWeUzy();
                    }
                    DataSourceUtil.m8503zyhKqkFVOX(this.f10490ixm);
                    throw th;
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo11032EcrQTnpuWeUzy() {
            this.f10491puWeUzyhK = true;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m11033lCixm(long j, long j2) {
            this.f10496qkFVOXoBRSAaY.f11871zyhKqkFVOX = j;
            this.f10487fZsNJMl = j2;
            this.f10488lCixm = true;
            this.f10489qkFVOXoB = false;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final DataSpec m11034puWeUzyhK(long j) {
            return new DataSpec.Builder().m8514lCixm(this.f10484EcrQTnpuWeUzy).m8516puWeUzyhK(j).m8519jtfZsNJMlC(ProgressiveMediaPeriod.this.f10462ZsNJMlCixm).m8511EcrQTnpuWeUzy(6).m8521oBRSAaY(ProgressiveMediaPeriod.f10442jtfZsNJMl).m8517zyhKqkFVOX();
        }

        @Override // androidx.media3.exoplayer.source.IcyDataSource.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10908zyhKqkFVOX(ParsableByteArray parsableByteArray) {
            long jMax = !this.f10489qkFVOXoB ? this.f10487fZsNJMl : Math.max(ProgressiveMediaPeriod.this.m11002xb13f1487(true), this.f10487fZsNJMl);
            int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
            TrackOutput trackOutput = (TrackOutput) Assertions.m8066oBRSAaY(this.f10485DjtfZs);
            trackOutput.mo11070RSAaYb(parsableByteArray, iM8258zyhKqkFVOX);
            trackOutput.mo9274jtfZsNJMlC(jMax, 1, iM8258zyhKqkFVOX, 0, null);
            this.f10489qkFVOXoB = true;
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        void mo11035eUzyhK(long j, boolean z, boolean z2);
    }

    public final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f10499hKqkFVOX;

        public SampleStreamImpl(int i) {
            this.f10499hKqkFVOX = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return ProgressiveMediaPeriod.this.m11005zyhKq(this.f10499hKqkFVOX);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo10785RSAaYb() throws IOException {
            ProgressiveMediaPeriod.this.m11024Cixm(this.f10499hKqkFVOX);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return ProgressiveMediaPeriod.this.m11015Cixm(this.f10499hKqkFVOX, formatHolder, decoderInputBuffer, i);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo10787lCixm(long j) {
            return ProgressiveMediaPeriod.this.m11003Cixm(this.f10499hKqkFVOX, j);
        }
    }

    public static final class TrackId {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f10500EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10501zyhKqkFVOX;

        public TrackId(int i, boolean z) {
            this.f10501zyhKqkFVOX = i;
            this.f10500EcrQTnpuWeUzy = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && TrackId.class == obj.getClass()) {
                TrackId trackId = (TrackId) obj;
                if (this.f10501zyhKqkFVOX == trackId.f10501zyhKqkFVOX && this.f10500EcrQTnpuWeUzy == trackId.f10500EcrQTnpuWeUzy) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f10501zyhKqkFVOX * 31) + (this.f10500EcrQTnpuWeUzy ? 1 : 0);
        }
    }

    public static final class TrackState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean[] f10502EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean[] f10503RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean[] f10504ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackGroupArray f10505zyhKqkFVOX;

        public TrackState(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f10505zyhKqkFVOX = trackGroupArray;
            this.f10502EcrQTnpuWeUzy = zArr;
            int i = trackGroupArray.f10650zyhKqkFVOX;
            this.f10504ixm = new boolean[i];
            this.f10503RSAaYb = new boolean[i];
        }
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Listener listener, Allocator allocator, String str, int i, long j) {
        this.f10482hKqkFVOX = uri;
        this.f10469EcrQTnpuWeUz = dataSource;
        this.f10454VOXoBRSAa = drmSessionManager;
        this.f10479jtfZsNJMlC = eventDispatcher;
        this.f10456RSAaY = loadErrorHandlingPolicy;
        this.f10473LdHgwGPDjtfZsNJM = eventDispatcher2;
        this.f10458zyhKqkFVO = listener;
        this.f10446lCixm = allocator;
        this.f10462ZsNJMlCixm = str;
        this.f10453EcrQTnpuWeU = i;
        this.f10460eUzyhK = progressiveMediaExtractor;
        this.f10468Cixm = j;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    private boolean m10989sNJMlCixm() {
        return this.f10444RSAaYbLdHg != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static Map m10992YbLdHgw() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static /* synthetic */ void m10994AaYbLdHgwGPDjtfZ(ProgressiveMediaPeriod progressiveMediaPeriod) {
        if (progressiveMediaPeriod.f10445hKqkFVOXoB) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(progressiveMediaPeriod.f10477VOXoBRSAaYb)).mo9214qkFVOXoBRSAaY(progressiveMediaPeriod);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        return mo10784oBRSAaY();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo11017puWeUzyhK(ExtractingLoadable extractingLoadable, long j, long j2, IOException iOException, int i) {
        ExtractingLoadable extractingLoadable2;
        Loader.LoadErrorAction loadErrorActionM11586qkFVOXoBRSAaY;
        StatsDataSource statsDataSource = extractingLoadable.f10490ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f10492zyhKqkFVOX, extractingLoadable.f10493YbLdHgwGPDjtfZsN, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, statsDataSource.m8600RSAaYbLdHgwGP());
        long jMo11581zyhKqkFVOX = this.f10456RSAaY.mo11581zyhKqkFVOX(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, Util.m8357npuWeUzy(extractingLoadable.f10487fZsNJMl), Util.m8357npuWeUzy(this.f10470YbLdHgwG)), iOException, i));
        if (jMo11581zyhKqkFVOX == -9223372036854775807L) {
            loadErrorActionM11586qkFVOXoBRSAaY = Loader.f11183qkFVOXoBRSAaY;
            extractingLoadable2 = extractingLoadable;
        } else {
            int iM11004OXoBRS = m11004OXoBRS();
            extractingLoadable2 = extractingLoadable;
            loadErrorActionM11586qkFVOXoBRSAaY = m11013OXoBRSAa(extractingLoadable2, iM11004OXoBRS) ? Loader.m11586qkFVOXoBRSAaY(iM11004OXoBRS > this.f10476JMlC, jMo11581zyhKqkFVOX) : Loader.f11182jtfZsNJMlC;
        }
        boolean zM11598ixm = loadErrorActionM11586qkFVOXoBRSAaY.m11598ixm();
        this.f10473LdHgwGPDjtfZsNJM.m10955zyhKq(loadEventInfo, 1, -1, null, 0, null, extractingLoadable2.f10487fZsNJMl, this.f10470YbLdHgwG, iOException, !zM11598ixm);
        if (!zM11598ixm) {
            this.f10456RSAaY.mo11579EcrQTnpuWeUzy(extractingLoadable2.f10492zyhKqkFVOX);
        }
        return loadErrorActionM11586qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m10999RSAaYbLdHg() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.f10482hKqkFVOX, this.f10469EcrQTnpuWeUz, this.f10460eUzyhK, this, this.f10464OXoBRSAa);
        if (this.f10463x6428a58a) {
            Assertions.m8065qkFVOXoBRSAaY(m10989sNJMlCixm());
            long j = this.f10470YbLdHgwG;
            if (j != -9223372036854775807L && this.f10444RSAaYbLdHg > j) {
                this.f10447EcrQTnpuW = true;
                this.f10444RSAaYbLdHg = -9223372036854775807L;
                return;
            }
            extractingLoadable.m11033lCixm(((SeekMap) Assertions.m8066oBRSAaY(this.f10481tfZsNJMlCixm)).mo11321YbLdHgwGPDjtfZsN(this.f10444RSAaYbLdHg).f11873zyhKqkFVOX.f11877EcrQTnpuWeUzy, this.f10444RSAaYbLdHg);
            for (SampleQueue sampleQueue : this.f10452zyhKq) {
                sampleQueue.m11112Cixm(this.f10444RSAaYbLdHg);
            }
            this.f10444RSAaYbLdHg = -9223372036854775807L;
        }
        this.f10476JMlC = m11004OXoBRS();
        this.f10473LdHgwGPDjtfZsNJM.m10959zyhKqkFVOX(new LoadEventInfo(extractingLoadable.f10492zyhKqkFVOX, extractingLoadable.f10493YbLdHgwGPDjtfZsN, this.f10457XoBRSAaYbLdHgw.m11593zyhKq(extractingLoadable, this, this.f10456RSAaY.mo11580ixm(this.f10448))), 1, -1, null, 0, null, extractingLoadable.f10487fZsNJMl, this.f10470YbLdHgwG);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        m11009eUzyhK();
        if (!this.f10481tfZsNJMlCixm.mo11322oBRSAaY()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPointsMo11321YbLdHgwGPDjtfZsN = this.f10481tfZsNJMlCixm.mo11321YbLdHgwGPDjtfZsN(j);
        return seekParameters.m9462zyhKqkFVOX(j, seekPointsMo11321YbLdHgwGPDjtfZsN.f11873zyhKqkFVOX.f11878zyhKqkFVOX, seekPointsMo11321YbLdHgwGPDjtfZsN.f11872EcrQTnpuWeUzy.f11878zyhKqkFVOX);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public TrackOutput mo9268RSAaYb(int i, int i2) {
        return m11000(new TrackId(i, false));
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final TrackOutput m11000(TrackId trackId) {
        int length = this.f10452zyhKq.length;
        for (int i = 0; i < length; i++) {
            if (trackId.equals(this.f10465YbLdHgwGPDjtfZsN[i])) {
                return this.f10452zyhKq[i];
            }
        }
        if (this.f10478Cixm) {
            Log.m8166puWeUzyhK("ProgressiveMediaPeriod", "Extractor added new track (id=" + trackId.f10501zyhKqkFVOX + ") after finishing tracks.");
            return new DiscardingTrackOutput();
        }
        SampleQueue sampleQueueM11065YbLdHgwGPDjtfZsN = SampleQueue.m11065YbLdHgwGPDjtfZsN(this.f10446lCixm, this.f10454VOXoBRSAa, this.f10479jtfZsNJMlC);
        sampleQueueM11065YbLdHgwGPDjtfZsN.m11113tfZsNJMlCixm(this);
        int i2 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.f10465YbLdHgwGPDjtfZsN, i2);
        trackIdArr[length] = trackId;
        this.f10465YbLdHgwGPDjtfZsN = (TrackId[]) Util.m8330fZsNJMl(trackIdArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f10452zyhKq, i2);
        sampleQueueArr[length] = sampleQueueM11065YbLdHgwGPDjtfZsN;
        this.f10452zyhKq = (SampleQueue[]) Util.m8330fZsNJMl(sampleQueueArr);
        return sampleQueueM11065YbLdHgwGPDjtfZsN;
    }

    @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void mo11001fZsNJMl(Format format) {
        this.f10449xb13f1487.post(this.f10471YbLdHgw);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final long m11002xb13f1487(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.f10452zyhKq.length; i++) {
            if (z || ((TrackState) Assertions.m8066oBRSAaY(this.f10455LdHgwGPDjtfZ)).f10504ixm[i]) {
                jMax = Math.max(jMax, this.f10452zyhKq[i].m11085sNJMlCixm());
            }
        }
        return jMax;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public long mo10770EcrQTnpuWeU() {
        if (!this.f10474MlCixm) {
            return -9223372036854775807L;
        }
        if (!this.f10447EcrQTnpuW && m11004OXoBRS() <= this.f10476JMlC) {
            return -9223372036854775807L;
        }
        this.f10474MlCixm = false;
        return this.f10450Cixm;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int m11003Cixm(int i, long j) throws Throwable {
        if (m11007kFVOXoBRSAaY()) {
            return 0;
        }
        m11023Cixm(i);
        SampleQueue sampleQueue = this.f10452zyhKq[i];
        int iM11080RSAaY = sampleQueue.m11080RSAaY(j, this.f10447EcrQTnpuW);
        sampleQueue.m11097YbLdHgwG(iM11080RSAaY);
        if (iM11080RSAaY == 0) {
            m11012x6428a58a(i);
        }
        return iM11080RSAaY;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final int m11004OXoBRS() {
        int iM11111jtfZsNJMlC = 0;
        for (SampleQueue sampleQueue : this.f10452zyhKq) {
            iM11111jtfZsNJMlC += sampleQueue.m11111jtfZsNJMlC();
        }
        return iM11111jtfZsNJMlC;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9269lCixm(final SeekMap seekMap) {
        this.f10449xb13f1487.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò
            @Override // java.lang.Runnable
            public final void run() {
                this.f10896hKqkFVOX.m11018zyhK(seekMap);
            }
        });
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean m11005zyhKq(int i) {
        return !m11007kFVOXoBRSAaY() && this.f10452zyhKq[i].m11077EcrQTnpuWeU(this.f10447EcrQTnpuW);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m11006LdHgwGPDjtfZ() {
        this.f10449xb13f1487.post(new Runnable() { // from class: androidx.media3.exoplayer.source.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY
            @Override // java.lang.Runnable
            public final void run() {
                this.f10903hKqkFVOX.f10472zyhK = true;
            }
        });
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m11007kFVOXoBRSAaY() {
        return this.f10474MlCixm || m10989sNJMlCixm();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m11009eUzyhK() {
        Assertions.m8065qkFVOXoBRSAaY(this.f10463x6428a58a);
        Assertions.m8066oBRSAaY(this.f10455LdHgwGPDjtfZ);
        Assertions.m8066oBRSAaY(this.f10481tfZsNJMlCixm);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean m11010SAaYbLdH(boolean[] zArr, long j) {
        int length = this.f10452zyhKq.length;
        for (int i = 0; i < length; i++) {
            SampleQueue sampleQueue = this.f10452zyhKq[i];
            if (!(this.f10480Cixm ? sampleQueue.m11110Cixm(sampleQueue.m11105xm()) : sampleQueue.m11087x6428a58a(j, false)) && (zArr[i] || !this.f10475ixm)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m11012x6428a58a(int i) {
        m11009eUzyhK();
        boolean[] zArr = this.f10455LdHgwGPDjtfZ.f10502EcrQTnpuWeUzy;
        if (this.f10459kFVOXoBRSAaY && zArr[i]) {
            if (this.f10452zyhKq[i].m11077EcrQTnpuWeU(false)) {
                return;
            }
            this.f10444RSAaYbLdHg = 0L;
            this.f10459kFVOXoBRSAaY = false;
            this.f10474MlCixm = true;
            this.f10450Cixm = 0L;
            this.f10476JMlC = 0;
            for (SampleQueue sampleQueue : this.f10452zyhKq) {
                sampleQueue.m11092sNJMlCixm();
            }
            ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10477VOXoBRSAaYb)).mo9214qkFVOXoBRSAaY(this);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m11013OXoBRSAa(ExtractingLoadable extractingLoadable, int i) {
        SeekMap seekMap;
        if (this.f10472zyhK || !((seekMap = this.f10481tfZsNJMlCixm) == null || seekMap.mo11026qkFVOXoB() == -9223372036854775807L)) {
            this.f10476JMlC = i;
            return true;
        }
        if (this.f10463x6428a58a && !m11007kFVOXoBRSAaY()) {
            this.f10459kFVOXoBRSAaY = true;
            return false;
        }
        this.f10474MlCixm = this.f10463x6428a58a;
        this.f10450Cixm = 0L;
        this.f10476JMlC = 0;
        for (SampleQueue sampleQueue : this.f10452zyhKq) {
            sampleQueue.m11092sNJMlCixm();
        }
        extractingLoadable.m11033lCixm(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m11014YbLdHgwGPDjtfZsN() {
        if (this.f10445hKqkFVOXoB || this.f10463x6428a58a || !this.f10478Cixm || this.f10481tfZsNJMlCixm == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f10452zyhKq) {
            if (sampleQueue.m11101LdHgwGPDjtfZsNJM() == null) {
                return;
            }
        }
        this.f10464OXoBRSAa.m8090RSAaYb();
        int length = this.f10452zyhKq.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            Format formatM7454eUzyhK = (Format) Assertions.m8066oBRSAaY(this.f10452zyhKq[i].m11101LdHgwGPDjtfZsNJM());
            String str = formatM7454eUzyhK.f7273zyhKq;
            boolean zM7654YbLdHgwGPDjtfZsN = MimeTypes.m7654YbLdHgwGPDjtfZsN(str);
            boolean z = zM7654YbLdHgwGPDjtfZsN || MimeTypes.m7655zyhKq(str);
            zArr[i] = z;
            this.f10475ixm = z | this.f10475ixm;
            this.f10480Cixm = this.f10468Cixm != -9223372036854775807L && length == 1 && MimeTypes.m7645DjtfZs(str);
            IcyHeaders icyHeaders = this.f10467sNJMlCixm;
            if (icyHeaders != null) {
                if (zM7654YbLdHgwGPDjtfZsN || this.f10465YbLdHgwGPDjtfZsN[i].f10500EcrQTnpuWeUzy) {
                    Metadata metadata = formatM7454eUzyhK.f7271YbLdHgwGPDjtfZsN;
                    formatM7454eUzyhK = formatM7454eUzyhK.m7402zyhKqkFVOX().m7441RSAaYbLdHg(metadata == null ? new Metadata(icyHeaders) : metadata.m7636zyhKqkFVOX(icyHeaders)).m7454eUzyhK();
                }
                if (zM7654YbLdHgwGPDjtfZsN && formatM7454eUzyhK.f7277qkFVOXoBRSAaY == -1 && formatM7454eUzyhK.f7269puWeUzyhK == -1 && icyHeaders.f12098hKqkFVOX != -1) {
                    formatM7454eUzyhK = formatM7454eUzyhK.m7402zyhKqkFVOX().m7465YbLdHgw(icyHeaders.f12098hKqkFVOX).m7454eUzyhK();
                }
            }
            trackGroupArr[i] = new TrackGroup(Integer.toString(i), formatM7454eUzyhK.m7399EcrQTnpuWeUzy(this.f10454VOXoBRSAa.mo10169RSAaYb(formatM7454eUzyhK)));
        }
        this.f10455LdHgwGPDjtfZ = new TrackState(new TrackGroupArray(trackGroupArr), zArr);
        if (this.f10480Cixm && this.f10470YbLdHgwG == -9223372036854775807L) {
            this.f10470YbLdHgwG = this.f10468Cixm;
            this.f10481tfZsNJMlCixm = new ForwardingSeekMap(this.f10481tfZsNJMlCixm) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod.1
                @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
                /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
                public long mo11026qkFVOXoB() {
                    return ProgressiveMediaPeriod.this.f10470YbLdHgwG;
                }
            };
        }
        this.f10458zyhKqkFVO.mo11035eUzyhK(this.f10470YbLdHgwG, this.f10481tfZsNJMlCixm.mo11322oBRSAaY(), this.f10443vIEcrQTnpuWeU);
        this.f10463x6428a58a = true;
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10477VOXoBRSAaYb)).mo9139RSAaYb(this);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo9270RSAaYbLdHgwGP() {
        this.f10478Cixm = true;
        this.f10449xb13f1487.post(this.f10471YbLdHgw);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int m11015Cixm(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (m11007kFVOXoBRSAaY()) {
            return -3;
        }
        m11023Cixm(i);
        int iM11074OXoBRS = this.f10452zyhKq[i].m11074OXoBRS(formatHolder, decoderInputBuffer, i2, this.f10447EcrQTnpuW);
        if (iM11074OXoBRS == -3) {
            m11012x6428a58a(i);
        }
        return iM11074OXoBRS;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo10774qkFVOXoB(long j) {
        m11009eUzyhK();
        boolean[] zArr = this.f10455LdHgwGPDjtfZ.f10502EcrQTnpuWeUzy;
        if (!this.f10481tfZsNJMlCixm.mo11322oBRSAaY()) {
            j = 0;
        }
        int i = 0;
        this.f10474MlCixm = false;
        this.f10450Cixm = j;
        if (m10989sNJMlCixm()) {
            this.f10444RSAaYbLdHg = j;
            return j;
        }
        if (this.f10448 == 7 || ((!this.f10447EcrQTnpuW && !this.f10457XoBRSAaYbLdHgw.m11589lCixm()) || !m11010SAaYbLdH(zArr, j))) {
            this.f10459kFVOXoBRSAaY = false;
            this.f10444RSAaYbLdHg = j;
            this.f10447EcrQTnpuW = false;
            if (this.f10457XoBRSAaYbLdHgw.m11589lCixm()) {
                SampleQueue[] sampleQueueArr = this.f10452zyhKq;
                int length = sampleQueueArr.length;
                while (i < length) {
                    sampleQueueArr[i].m11073EcrQTnpuWeU();
                    i++;
                }
                this.f10457XoBRSAaYbLdHgw.m11595oBRSAaY();
                return j;
            }
            this.f10457XoBRSAaYbLdHgw.m11594jtfZsNJMlC();
            SampleQueue[] sampleQueueArr2 = this.f10452zyhKq;
            int length2 = sampleQueueArr2.length;
            while (i < length2) {
                sampleQueueArr2[i].m11092sNJMlCixm();
                i++;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo10775ixm(long j, boolean z) {
        if (this.f10480Cixm) {
            return;
        }
        m11009eUzyhK();
        if (m10989sNJMlCixm()) {
            return;
        }
        boolean[] zArr = this.f10455LdHgwGPDjtfZ.f10504ixm;
        int length = this.f10452zyhKq.length;
        for (int i = 0; i < length; i++) {
            this.f10452zyhKq[i].m11090RSAaYbLdHgwGP(j, z, zArr[i]);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        return this.f10457XoBRSAaYbLdHgw.m11589lCixm() && this.f10464OXoBRSAa.m8094oBRSAaY();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11011DjtfZsNJMl(ExtractingLoadable extractingLoadable, long j, long j2) {
        SeekMap seekMap;
        if (this.f10470YbLdHgwG == -9223372036854775807L && (seekMap = this.f10481tfZsNJMlCixm) != null) {
            boolean zMo11322oBRSAaY = seekMap.mo11322oBRSAaY();
            long jM11002xb13f1487 = m11002xb13f1487(true);
            long j3 = jM11002xb13f1487 == Long.MIN_VALUE ? 0L : jM11002xb13f1487 + 10000;
            this.f10470YbLdHgwG = j3;
            this.f10458zyhKqkFVO.mo11035eUzyhK(j3, zMo11322oBRSAaY, this.f10443vIEcrQTnpuWeU);
        }
        StatsDataSource statsDataSource = extractingLoadable.f10490ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f10492zyhKqkFVOX, extractingLoadable.f10493YbLdHgwGPDjtfZsN, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, statsDataSource.m8600RSAaYbLdHgwGP());
        this.f10456RSAaY.mo11579EcrQTnpuWeUzy(extractingLoadable.f10492zyhKqkFVOX);
        this.f10473LdHgwGPDjtfZsNJM.m10944DjtfZs(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f10487fZsNJMl, this.f10470YbLdHgwG);
        this.f10447EcrQTnpuW = true;
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10477VOXoBRSAaYb)).mo9214qkFVOXoBRSAaY(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        if (this.f10447EcrQTnpuW || this.f10457XoBRSAaYbLdHgw.m11591puWeUzyhK() || this.f10459kFVOXoBRSAaY) {
            return false;
        }
        if (this.f10463x6428a58a && this.f10461SAaYbLdH == 0) {
            return false;
        }
        boolean zM8093jtfZsNJMlC = this.f10464OXoBRSAa.m8093jtfZsNJMlC();
        if (this.f10457XoBRSAaYbLdHgw.m11589lCixm()) {
            return zM8093jtfZsNJMlC;
        }
        m10999RSAaYbLdHg();
        return true;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m11018zyhK(SeekMap seekMap) {
        this.f10481tfZsNJMlCixm = this.f10467sNJMlCixm == null ? seekMap : new SeekMap.Unseekable(-9223372036854775807L);
        this.f10470YbLdHgwG = seekMap.mo11026qkFVOXoB();
        boolean z = !this.f10472zyhK && seekMap.mo11026qkFVOXoB() == -9223372036854775807L;
        this.f10443vIEcrQTnpuWeU = z;
        this.f10448 = z ? 7 : 1;
        if (this.f10463x6428a58a) {
            this.f10458zyhKqkFVO.mo11035eUzyhK(this.f10470YbLdHgwG, seekMap.mo11322oBRSAaY(), this.f10443vIEcrQTnpuWeU);
        } else {
            m11014YbLdHgwGPDjtfZsN();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10779YbLdHgwGPDjtfZsN() throws IOException {
        m11020ixm();
        if (this.f10447EcrQTnpuW && !this.f10463x6428a58a) {
            throw ParserException.m7662zyhKqkFVOX("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m11019MlCixm() {
        if (this.f10463x6428a58a) {
            for (SampleQueue sampleQueue : this.f10452zyhKq) {
                sampleQueue.m11098YbLdHgw();
            }
        }
        this.f10457XoBRSAaYbLdHgw.m11590qkFVOXoB(this);
        this.f10449xb13f1487.removeCallbacksAndMessages(null);
        this.f10477VOXoBRSAaYb = null;
        this.f10445hKqkFVOXoB = true;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m11020ixm() throws IOException {
        this.f10457XoBRSAaYbLdHgw.m11592YbLdHgwGPDjtfZsN(this.f10456RSAaY.mo11580ixm(this.f10448));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        ExoTrackSelection exoTrackSelection;
        m11009eUzyhK();
        TrackState trackState = this.f10455LdHgwGPDjtfZ;
        TrackGroupArray trackGroupArray = trackState.f10505zyhKqkFVOX;
        boolean[] zArr3 = trackState.f10504ixm;
        int i = this.f10461SAaYbLdH;
        int i2 = 0;
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                int i4 = ((SampleStreamImpl) sampleStream).f10499hKqkFVOX;
                Assertions.m8065qkFVOXoBRSAaY(zArr3[i4]);
                this.f10461SAaYbLdH--;
                zArr3[i4] = false;
                sampleStreamArr[i3] = null;
            }
        }
        boolean z = !this.f10466Cixm ? j == 0 || this.f10480Cixm : i != 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            if (sampleStreamArr[i5] == null && (exoTrackSelection = exoTrackSelectionArr[i5]) != null) {
                Assertions.m8065qkFVOXoBRSAaY(exoTrackSelection.length() == 1);
                Assertions.m8065qkFVOXoBRSAaY(exoTrackSelection.mo10974jtfZsNJMlC(0) == 0);
                int iM11155RSAaYb = trackGroupArray.m11155RSAaYb(exoTrackSelection.mo10972zyhKqkFVOX());
                Assertions.m8065qkFVOXoBRSAaY(!zArr3[iM11155RSAaYb]);
                this.f10461SAaYbLdH++;
                zArr3[iM11155RSAaYb] = true;
                sampleStreamArr[i5] = new SampleStreamImpl(iM11155RSAaYb);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue sampleQueue = this.f10452zyhKq[iM11155RSAaYb];
                    z = (sampleQueue.m11096EcrQTnpuWeUz() == 0 || sampleQueue.m11087x6428a58a(j, true)) ? false : true;
                }
            }
        }
        if (this.f10461SAaYbLdH == 0) {
            this.f10459kFVOXoBRSAaY = false;
            this.f10474MlCixm = false;
            if (this.f10457XoBRSAaYbLdHgw.m11589lCixm()) {
                SampleQueue[] sampleQueueArr = this.f10452zyhKq;
                int length = sampleQueueArr.length;
                while (i2 < length) {
                    sampleQueueArr[i2].m11073EcrQTnpuWeU();
                    i2++;
                }
                this.f10457XoBRSAaYbLdHgw.m11595oBRSAaY();
            } else {
                this.f10447EcrQTnpuW = false;
                SampleQueue[] sampleQueueArr2 = this.f10452zyhKq;
                int length2 = sampleQueueArr2.length;
                while (i2 < length2) {
                    sampleQueueArr2[i2].m11092sNJMlCixm();
                    i2++;
                }
            }
        } else if (z) {
            j = mo10774qkFVOXoB(j);
            while (i2 < sampleStreamArr.length) {
                if (sampleStreamArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f10466Cixm = true;
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo11021qkFVOXoBRSAaY() {
        for (SampleQueue sampleQueue : this.f10452zyhKq) {
            sampleQueue.m11072xb13f1487();
        }
        this.f10460eUzyhK.mo10762ixm();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        m11009eUzyhK();
        return this.f10455LdHgwGPDjtfZ.f10505zyhKqkFVOX;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        this.f10477VOXoBRSAaYb = callback;
        this.f10464OXoBRSAa.m8093jtfZsNJMlC();
        m10999RSAaYbLdHg();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        long jM11002xb13f1487;
        m11009eUzyhK();
        if (this.f10447EcrQTnpuW || this.f10461SAaYbLdH == 0) {
            return Long.MIN_VALUE;
        }
        if (m10989sNJMlCixm()) {
            return this.f10444RSAaYbLdHg;
        }
        if (this.f10475ixm) {
            int length = this.f10452zyhKq.length;
            jM11002xb13f1487 = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                TrackState trackState = this.f10455LdHgwGPDjtfZ;
                if (trackState.f10502EcrQTnpuWeUzy[i] && trackState.f10504ixm[i] && !this.f10452zyhKq[i].m11084ZsNJMlCixm()) {
                    jM11002xb13f1487 = Math.min(jM11002xb13f1487, this.f10452zyhKq[i].m11085sNJMlCixm());
                }
            }
        } else {
            jM11002xb13f1487 = Long.MAX_VALUE;
        }
        if (jM11002xb13f1487 == Long.MAX_VALUE) {
            jM11002xb13f1487 = m11002xb13f1487(false);
        }
        return jM11002xb13f1487 == Long.MIN_VALUE ? this.f10450Cixm : jM11002xb13f1487;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public TrackOutput m11022VOXoBRSAaYb() {
        return m11000(new TrackId(0, true));
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m11023Cixm(int i) {
        m11009eUzyhK();
        TrackState trackState = this.f10455LdHgwGPDjtfZ;
        boolean[] zArr = trackState.f10503RSAaYb;
        if (zArr[i]) {
            return;
        }
        Format formatM7881zyhKqkFVOX = trackState.f10505zyhKqkFVOX.m11154EcrQTnpuWeUzy(i).m7881zyhKqkFVOX(0);
        this.f10473LdHgwGPDjtfZsNJM.m10953puWeUzyhK(MimeTypes.m7652puWeUzyhK(formatM7881zyhKqkFVOX.f7273zyhKq), formatM7881zyhKqkFVOX, 0, null, this.f10450Cixm);
        zArr[i] = true;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m11024Cixm(int i) throws IOException {
        this.f10452zyhKq[i].m11081XoBRSAaYbLdHgw();
        m11020ixm();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo11008lCixm(ExtractingLoadable extractingLoadable, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = extractingLoadable.f10490ixm;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f10492zyhKqkFVOX, extractingLoadable.f10493YbLdHgwGPDjtfZsN, statsDataSource.m8599EcrQTnpuWeU(), statsDataSource.m8602zyhKqkFVOX(), j, j2, statsDataSource.m8600RSAaYbLdHgwGP());
        this.f10456RSAaY.mo11579EcrQTnpuWeUzy(extractingLoadable.f10492zyhKqkFVOX);
        this.f10473LdHgwGPDjtfZsNJM.m10945fZsNJMl(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f10487fZsNJMl, this.f10470YbLdHgwG);
        if (z) {
            return;
        }
        for (SampleQueue sampleQueue : this.f10452zyhKq) {
            sampleQueue.m11092sNJMlCixm();
        }
        if (this.f10461SAaYbLdH > 0) {
            ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10477VOXoBRSAaYb)).mo9214qkFVOXoBRSAaY(this);
        }
    }
}
