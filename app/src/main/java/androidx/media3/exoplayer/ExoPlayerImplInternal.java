package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.dev47apps.obsdroidcam.AbstractC0580ei;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public static final long f8935oBRSAaYbLdHgwGPD = Util.m8357npuWeUzy(10000);

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f8936vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f8937RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public SeekPosition f8938hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final HandlerWrapper f8940lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public int f8941EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f8942;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public long f8943x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Clock f8944xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean f8945Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final ArrayList f8946OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f8947AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final MediaSourceList f8948zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Looper f8949EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final RendererCapabilities[] f8950VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public PlaybackInfo f8951LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final TrackSelector f8952RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Timeline.Period f8953XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final BandwidthMeter f8954zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f8955kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final long f8956eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f8957SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final HandlerThread f8958ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final PlayerId f8959x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean f8960OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final LivePlaybackSpeedControl f8961YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f8962Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final MediaPeriodQueue f8964sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Timeline.Window f8965Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public ExoPlaybackException f8966xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Set f8967EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f8968YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public long f8969qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final DefaultMediaClock f8970YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f8971zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public ExoPlayer.PreloadConfiguration f8972sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final TrackSelectorResult f8973LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean f8975ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean f8976JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final PlaybackInfoUpdateListener f8977VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final long f8978Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final LoadControl f8979jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public SeekParameters f8980Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public PlaybackInfoUpdate f8981tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f8982oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public long f8983jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Renderer[] f8984hKqkFVOX;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public long f8939fZsNJMlCixm = -9223372036854775807L;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public long f8974MlCixm = -9223372036854775807L;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public Timeline f8963HgwGPDjtf = Timeline.f7788zyhKqkFVOX;

    public static final class MediaSourceListUpdateMessage {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ShuffleOrder f8986EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long f8987RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f8988ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f8989zyhKqkFVOX;

        public MediaSourceListUpdateMessage(List list, ShuffleOrder shuffleOrder, int i, long j) {
            this.f8989zyhKqkFVOX = list;
            this.f8986EcrQTnpuWeUzy = shuffleOrder;
            this.f8988ixm = i;
            this.f8987RSAaYb = j;
        }
    }

    public static class MoveMediaItemsMessage {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f8990EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final ShuffleOrder f8991RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f8992ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f8993zyhKqkFVOX;
    }

    public static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public long f8994VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Object f8995RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f8996EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final PlayerMessage f8997hKqkFVOX;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.f8997hKqkFVOX = playerMessage;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            Object obj = this.f8995RSAaY;
            if ((obj == null) != (pendingMessageInfo.f8995RSAaY == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.f8996EcrQTnpuWeUz - pendingMessageInfo.f8996EcrQTnpuWeUz;
            return i != 0 ? i : Util.m8399zyhKq(this.f8994VOXoBRSAa, pendingMessageInfo.f8994VOXoBRSAa);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m9244oBRSAaY(int i, long j, Object obj) {
            this.f8996EcrQTnpuWeUz = i;
            this.f8994VOXoBRSAa = j;
            this.f8995RSAaY = obj;
        }
    }

    public static final class PlaybackInfoUpdate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public PlaybackInfo f8998EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f8999RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f9000ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f9001zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f9002oBRSAaY;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo) {
            this.f8998EcrQTnpuWeUzy = playbackInfo;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m9246EcrQTnpuWeUzy(int i) {
            this.f9001zyhKqkFVOX |= i > 0;
            this.f9000ixm += i;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m9247RSAaYb(int i) {
            if (this.f8999RSAaYb && this.f9002oBRSAaY != 5) {
                Assertions.m8063zyhKqkFVOX(i == 5);
                return;
            }
            this.f9001zyhKqkFVOX = true;
            this.f8999RSAaYb = true;
            this.f9002oBRSAaY = i;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m9248ixm(PlaybackInfo playbackInfo) {
            this.f9001zyhKqkFVOX |= this.f8998EcrQTnpuWeUzy != playbackInfo;
            this.f8998EcrQTnpuWeUzy = playbackInfo;
        }
    }

    public interface PlaybackInfoUpdateListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo9249zyhKqkFVOX(PlaybackInfoUpdate playbackInfoUpdate);
    }

    public static final class PositionUpdateForPlaylistChange {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f9003EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f9004RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f9005ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f9006zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final boolean f9007jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final boolean f9008oBRSAaY;

        public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f9006zyhKqkFVOX = mediaPeriodId;
            this.f9003EcrQTnpuWeUzy = j;
            this.f9005ixm = j2;
            this.f9004RSAaYb = z;
            this.f9008oBRSAaY = z2;
            this.f9007jtfZsNJMlC = z3;
        }
    }

    public static final class SeekPosition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f9009EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f9010ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Timeline f9011zyhKqkFVOX;

        public SeekPosition(Timeline timeline, int i, long j) {
            this.f9011zyhKqkFVOX = timeline;
            this.f9009EcrQTnpuWeUzy = i;
            this.f9010ixm = j;
        }
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, BandwidthMeter bandwidthMeter, int i, boolean z, AnalyticsCollector analyticsCollector, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j, boolean z2, boolean z3, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener, PlayerId playerId, Looper looper2, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.f8977VOXoBRSAaYb = playbackInfoUpdateListener;
        this.f8984hKqkFVOX = rendererArr;
        this.f8952RSAaY = trackSelector;
        this.f8973LdHgwGPDjtfZsNJM = trackSelectorResult;
        this.f8979jtfZsNJMlC = loadControl;
        this.f8954zyhKqkFVO = bandwidthMeter;
        this.f8971zyhK = i;
        this.f8945Cixm = z;
        this.f8980Cixm = seekParameters;
        this.f8961YbLdHgwGPDjtfZsN = livePlaybackSpeedControl;
        this.f8978Cixm = j;
        this.f8969qkFVOXoB = j;
        this.f8936vIEcrQTnpuWeU = z2;
        this.f8975ixm = z3;
        this.f8944xb13f1487 = clock;
        this.f8959x6428a58a = playerId;
        this.f8972sNJMlC = preloadConfiguration;
        this.f8956eUzyhK = loadControl.mo8923puWeUzyhK(playerId);
        this.f8960OXoBRSAa = loadControl.mo8928qkFVOXoBRSAaY(playerId);
        PlaybackInfo playbackInfoM9428YbLdHgwGPDjtfZsN = PlaybackInfo.m9428YbLdHgwGPDjtfZsN(trackSelectorResult);
        this.f8951LdHgwGPDjtfZ = playbackInfoM9428YbLdHgwGPDjtfZsN;
        this.f8981tfZsNJMlCixm = new PlaybackInfoUpdate(playbackInfoM9428YbLdHgwGPDjtfZsN);
        this.f8950VOXoBRSAa = new RendererCapabilities[rendererArr.length];
        RendererCapabilities.Listener listenerMo11446ixm = trackSelector.mo11446ixm();
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].mo8859EcrQTnpuWeU(i2, playerId, clock);
            this.f8950VOXoBRSAa[i2] = rendererArr[i2].mo8894OXoBRSAaYbL();
            if (listenerMo11446ixm != null) {
                this.f8950VOXoBRSAa[i2].mo8873DjtfZsNJMl(listenerMo11446ixm);
            }
        }
        this.f8970YbLdHgw = new DefaultMediaClock(this, clock);
        this.f8946OXoBRS = new ArrayList();
        this.f8967EcrQTnpuWeUz = AbstractC0580ei.m20235puWeUzyhK();
        this.f8965Cixm = new Timeline.Window();
        this.f8953XoBRSAaYbLdHgw = new Timeline.Period();
        trackSelector.m11544RSAaYb(this, bandwidthMeter);
        this.f8982oBRSAaYb = true;
        HandlerWrapper handlerWrapperMo8076RSAaYb = clock.mo8076RSAaYb(looper, null);
        this.f8964sNJMlCixm = new MediaPeriodQueue(analyticsCollector, handlerWrapperMo8076RSAaYb, new MediaPeriodHolder.Factory() { // from class: androidx.media3.exoplayer.ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ
            @Override // androidx.media3.exoplayer.MediaPeriodHolder.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final MediaPeriodHolder mo9304zyhKqkFVOX(MediaPeriodInfo mediaPeriodInfo, long j2) {
                return this.f11642zyhKqkFVOX.m9220zyhKqkFVOX(mediaPeriodInfo, j2);
            }
        }, preloadConfiguration);
        this.f8948zyhKq = new MediaSourceList(this, analyticsCollector, handlerWrapperMo8076RSAaYb, playerId);
        if (looper2 != null) {
            this.f8958ZsNJMlCixm = null;
            this.f8949EcrQTnpuWeU = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f8958ZsNJMlCixm = handlerThread;
            handlerThread.start();
            this.f8949EcrQTnpuWeU = handlerThread.getLooper();
        }
        this.f8940lCixm = clock.mo8076RSAaYb(this.f8949EcrQTnpuWeU, this);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public static boolean m9112LdHgwGPDj(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        Object obj = pendingMessageInfo.f8995RSAaY;
        if (obj == null) {
            Pair pairM9115puWeUzyh = m9115puWeUzyh(timeline, new SeekPosition(pendingMessageInfo.f8997hKqkFVOX.m9449puWeUzyhK(), pendingMessageInfo.f8997hKqkFVOX.m9444RSAaYb(), pendingMessageInfo.f8997hKqkFVOX.m9453jtfZsNJMlC() == Long.MIN_VALUE ? -9223372036854775807L : Util.m8364zyhKq(pendingMessageInfo.f8997hKqkFVOX.m9453jtfZsNJMlC())), false, i, z, window, period);
            if (pairM9115puWeUzyh == null) {
                return false;
            }
            pendingMessageInfo.m9244oBRSAaY(timeline.mo7772EcrQTnpuWeUzy(pairM9115puWeUzyh.first), ((Long) pairM9115puWeUzyh.second).longValue(), pairM9115puWeUzyh.first);
            if (pendingMessageInfo.f8997hKqkFVOX.m9453jtfZsNJMlC() == Long.MIN_VALUE) {
                m9124bLdHgwGPDjtfZs(timeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(obj);
        if (iMo7772EcrQTnpuWeUzy == -1) {
            return false;
        }
        if (pendingMessageInfo.f8997hKqkFVOX.m9453jtfZsNJMlC() == Long.MIN_VALUE) {
            m9124bLdHgwGPDjtfZs(timeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.f8996EcrQTnpuWeUz = iMo7772EcrQTnpuWeUzy;
        timeline2.mo7779puWeUzyhK(pendingMessageInfo.f8995RSAaY, period);
        if (period.f7798jtfZsNJMlC && timeline2.m7844zyhKq(period.f7796ixm, window).f7833zyhKq == timeline2.mo7772EcrQTnpuWeUzy(pendingMessageInfo.f8995RSAaY)) {
            Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(window, period, timeline.mo7779puWeUzyhK(pendingMessageInfo.f8995RSAaY, period).f7796ixm, pendingMessageInfo.f8994VOXoBRSAa + period.m7853EcrQTnpuWeU());
            pendingMessageInfo.m9244oBRSAaY(timeline.mo7772EcrQTnpuWeUzy(pairM7842fZsNJMl.first), ((Long) pairM7842fZsNJMl.second).longValue(), pairM7842fZsNJMl.first);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static int m9114fZsNJMlCix(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        Timeline.Period period2;
        Object obj2 = timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(obj, period).f7796ixm, window).f7831zyhKqkFVOX;
        int i2 = 0;
        for (int i3 = 0; i3 < timeline2.mo7774EcrQTnpuWeU(); i3++) {
            if (timeline2.m7844zyhKq(i3, window).f7831zyhKqkFVOX.equals(obj2)) {
                return i3;
            }
        }
        int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(obj);
        int iMo7775lCixm = timeline.mo7775lCixm();
        int iM7841RSAaYb = iMo7772EcrQTnpuWeUzy;
        int iMo7772EcrQTnpuWeUzy2 = -1;
        while (i2 < iMo7775lCixm && iMo7772EcrQTnpuWeUzy2 == -1) {
            Timeline.Window window2 = window;
            period2 = period;
            int i4 = i;
            boolean z2 = z;
            Timeline timeline3 = timeline;
            iM7841RSAaYb = timeline3.m7841RSAaYb(iM7841RSAaYb, period2, window2, i4, z2);
            if (iM7841RSAaYb == -1) {
                if (iMo7772EcrQTnpuWeUzy2 == -1) {
                    return -1;
                }
                return timeline2.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy2, period2).f7796ixm;
            }
            iMo7772EcrQTnpuWeUzy2 = timeline2.mo7772EcrQTnpuWeUzy(timeline3.mo7777qkFVOXoB(iM7841RSAaYb));
            i2++;
            timeline = timeline3;
            period = period2;
            window = window2;
            i = i4;
            z = z2;
        }
        period2 = period;
        if (iMo7772EcrQTnpuWeUzy2 == -1) {
            return -1;
        }
        return timeline2.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy2, period2).f7796ixm;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public static Pair m9115puWeUzyh(Timeline timeline, SeekPosition seekPosition, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        int iM9114fZsNJMlCix;
        Timeline timeline2 = seekPosition.f9011zyhKqkFVOX;
        if (timeline.m7847zyhKqkFVOX()) {
            return null;
        }
        boolean zM7847zyhKqkFVOX = timeline2.m7847zyhKqkFVOX();
        Timeline timeline3 = timeline2;
        if (zM7847zyhKqkFVOX) {
            timeline3 = timeline;
        }
        try {
            Pair pairM7842fZsNJMl = timeline3.m7842fZsNJMl(window, period, seekPosition.f9009EcrQTnpuWeUzy, seekPosition.f9010ixm);
            Timeline timeline4 = timeline3;
            if (timeline.equals(timeline4)) {
                return pairM7842fZsNJMl;
            }
            if (timeline.mo7772EcrQTnpuWeUzy(pairM7842fZsNJMl.first) != -1) {
                return (timeline4.mo7779puWeUzyhK(pairM7842fZsNJMl.first, period).f7798jtfZsNJMlC && timeline4.m7844zyhKq(period.f7796ixm, window).f7833zyhKq == timeline4.mo7772EcrQTnpuWeUzy(pairM7842fZsNJMl.first)) ? timeline.m7842fZsNJMl(window, period, timeline.mo7779puWeUzyhK(pairM7842fZsNJMl.first, period).f7796ixm, seekPosition.f9010ixm) : pairM7842fZsNJMl;
            }
            if (z && (iM9114fZsNJMlCix = m9114fZsNJMlCix(window, period, i, z2, pairM7842fZsNJMl.first, timeline4, timeline)) != -1) {
                return timeline.m7842fZsNJMl(window, period, iM9114fZsNJMlCix, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static Format[] m9116RSAaY(ExoTrackSelection exoTrackSelection) {
        int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = exoTrackSelection.mo10966RSAaYb(i);
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static boolean m9117x6428a58a(Renderer renderer) {
        return renderer.getState() != 0;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static boolean m9118YbLdHgwGPDjtfZsN(boolean z, MediaSource.MediaPeriodId mediaPeriodId, long j, MediaSource.MediaPeriodId mediaPeriodId2, Timeline.Period period, long j2) {
        if (!z && j == j2 && mediaPeriodId.f10408zyhKqkFVOX.equals(mediaPeriodId2.f10408zyhKqkFVOX)) {
            if (mediaPeriodId.m10936ixm() && period.m7859ixm(mediaPeriodId.f10405EcrQTnpuWeUzy)) {
                return (period.m7854lCixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm) == 4 || period.m7854lCixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm) == 2) ? false : true;
            }
            if (mediaPeriodId2.m10936ixm() && period.m7859ixm(mediaPeriodId2.f10405EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ void m9120puWeUzyhK(ExoPlayerImplInternal exoPlayerImplInternal, PlayerMessage playerMessage) {
        exoPlayerImplInternal.getClass();
        try {
            exoPlayerImplInternal.m9215OXoBRSAaYbL(playerMessage);
        } catch (ExoPlaybackException e) {
            Log.m8163RSAaYb("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public static PositionUpdateForPlaylistChange m9122Cixm(Timeline timeline, PlaybackInfo playbackInfo, SeekPosition seekPosition, MediaPeriodQueue mediaPeriodQueue, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        int i2;
        long j;
        int iMo7780zyhKqkFVOX;
        long jLongValue;
        boolean z2;
        boolean z3;
        boolean z4;
        int iMo7780zyhKqkFVOX2;
        boolean z5;
        Timeline timeline2;
        Timeline.Period period2;
        long j2;
        int i3;
        long jLongValue2;
        int iMo7780zyhKqkFVOX3;
        boolean z6;
        boolean z7;
        boolean z8;
        if (timeline.m7847zyhKqkFVOX()) {
            return new PositionUpdateForPlaylistChange(PlaybackInfo.m9427DjtfZs(), 0L, -9223372036854775807L, false, true, false);
        }
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f9125EcrQTnpuWeUzy;
        Object obj = mediaPeriodId.f10408zyhKqkFVOX;
        boolean zM9125Cixm = m9125Cixm(playbackInfo, period);
        long jM7861puWeUzyhK = (playbackInfo.f9125EcrQTnpuWeUzy.m10936ixm() || zM9125Cixm) ? playbackInfo.f9135ixm : playbackInfo.f9131DjtfZsNJMl;
        if (seekPosition != null) {
            i2 = -1;
            j = -9223372036854775807L;
            Pair pairM9115puWeUzyh = m9115puWeUzyh(timeline, seekPosition, true, i, z, window, period);
            if (pairM9115puWeUzyh == null) {
                iMo7780zyhKqkFVOX3 = timeline.mo7780zyhKqkFVOX(z);
                jLongValue2 = jM7861puWeUzyhK;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (seekPosition.f9010ixm == -9223372036854775807L) {
                    iMo7780zyhKqkFVOX3 = timeline.mo7779puWeUzyhK(pairM9115puWeUzyh.first, period).f7796ixm;
                    jLongValue2 = jM7861puWeUzyhK;
                    z6 = false;
                } else {
                    obj = pairM9115puWeUzyh.first;
                    jLongValue2 = ((Long) pairM9115puWeUzyh.second).longValue();
                    iMo7780zyhKqkFVOX3 = -1;
                    z6 = true;
                }
                z7 = playbackInfo.f9144oBRSAaY == 4;
                z8 = false;
            }
            iMo7780zyhKqkFVOX = iMo7780zyhKqkFVOX3;
            jM7861puWeUzyhK = jLongValue2;
            z4 = z6;
            z2 = z7;
            z3 = z8;
        } else {
            i2 = -1;
            j = -9223372036854775807L;
            if (playbackInfo.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
                iMo7780zyhKqkFVOX = timeline.mo7780zyhKqkFVOX(z);
            } else if (timeline.mo7772EcrQTnpuWeUzy(obj) == -1) {
                int iM9114fZsNJMlCix = m9114fZsNJMlCix(window, period, i, z, obj, playbackInfo.f9137zyhKqkFVOX, timeline);
                if (iM9114fZsNJMlCix == -1) {
                    iMo7780zyhKqkFVOX2 = timeline.mo7780zyhKqkFVOX(z);
                    z5 = true;
                } else {
                    iMo7780zyhKqkFVOX2 = iM9114fZsNJMlCix;
                    z5 = false;
                }
                iMo7780zyhKqkFVOX = iMo7780zyhKqkFVOX2;
                obj = obj;
                jM7861puWeUzyhK = jM7861puWeUzyhK;
                z3 = z5;
                z2 = false;
                z4 = false;
            } else if (jM7861puWeUzyhK == -9223372036854775807L) {
                iMo7780zyhKqkFVOX = timeline.mo7779puWeUzyhK(obj, period).f7796ixm;
                obj = obj;
            } else if (zM9125Cixm) {
                playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, period);
                if (playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(period.f7796ixm, window).f7833zyhKq == playbackInfo.f9137zyhKqkFVOX.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX)) {
                    Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(window, period, timeline.mo7779puWeUzyhK(obj, period).f7796ixm, period.m7853EcrQTnpuWeU() + jM7861puWeUzyhK);
                    obj = pairM7842fZsNJMl.first;
                    jLongValue = ((Long) pairM7842fZsNJMl.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = jM7861puWeUzyhK;
                }
                jM7861puWeUzyhK = jLongValue;
                iMo7780zyhKqkFVOX = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                obj = obj;
                iMo7780zyhKqkFVOX = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (iMo7780zyhKqkFVOX != i2) {
            period2 = period;
            Pair pairM7842fZsNJMl2 = timeline.m7842fZsNJMl(window, period2, iMo7780zyhKqkFVOX, -9223372036854775807L);
            timeline2 = timeline;
            obj = pairM7842fZsNJMl2.first;
            jM7861puWeUzyhK = ((Long) pairM7842fZsNJMl2.second).longValue();
            j2 = j;
        } else {
            timeline2 = timeline;
            period2 = period;
            j2 = jM7861puWeUzyhK;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM9325eUzyhK = mediaPeriodQueue.m9325eUzyhK(timeline2, obj, jM7861puWeUzyhK);
        int i4 = mediaPeriodIdM9325eUzyhK.f10409oBRSAaY;
        boolean z9 = mediaPeriodId.f10408zyhKqkFVOX.equals(obj) && !mediaPeriodId.m10936ixm() && !mediaPeriodIdM9325eUzyhK.m10936ixm() && (i4 == i2 || ((i3 = mediaPeriodId.f10409oBRSAaY) != i2 && i4 >= i3));
        long j3 = j2;
        MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
        boolean zM9118YbLdHgwGPDjtfZsN = m9118YbLdHgwGPDjtfZsN(zM9125Cixm, mediaPeriodId, jM7861puWeUzyhK, mediaPeriodId2, timeline2.mo7779puWeUzyhK(obj, period2), j3);
        if (z9 || zM9118YbLdHgwGPDjtfZsN) {
            mediaPeriodId2 = mediaPeriodId;
        }
        if (mediaPeriodId2.m10936ixm()) {
            if (mediaPeriodId2.equals(mediaPeriodId)) {
                jM7861puWeUzyhK = playbackInfo.f9131DjtfZsNJMl;
            } else {
                timeline2.mo7779puWeUzyhK(mediaPeriodId2.f10408zyhKqkFVOX, period2);
                jM7861puWeUzyhK = mediaPeriodId2.f10407ixm == period2.m7858qkFVOXoB(mediaPeriodId2.f10405EcrQTnpuWeUzy) ? period2.m7861puWeUzyhK() : 0L;
            }
        }
        return new PositionUpdateForPlaylistChange(mediaPeriodId2, jM7861puWeUzyhK, j3, z2, z3, z4);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public static void m9124bLdHgwGPDjtfZs(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i = timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(pendingMessageInfo.f8995RSAaY, period).f7796ixm, window).f7827RSAaYbLdHgwGP;
        Object obj = timeline.mo7781qkFVOXoBRSAaY(i, period, true).f7794EcrQTnpuWeUzy;
        long j = period.f7795RSAaYb;
        pendingMessageInfo.m9244oBRSAaY(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static boolean m9125Cixm(PlaybackInfo playbackInfo, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f9125EcrQTnpuWeUzy;
        Timeline timeline = playbackInfo.f9137zyhKqkFVOX;
        return timeline.m7847zyhKqkFVOX() || timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, period).f7798jtfZsNJMlC;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        MediaPeriodHolder mediaPeriodHolderM9324lCixm;
        int i2;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    m9132sNJMl(z, i4 >> 4, true, i4 & 15);
                    break;
                case 2:
                    m9186ixm();
                    break;
                case 3:
                    m9173zyhKq((SeekPosition) message.obj);
                    break;
                case 4:
                    m9158NJMlC((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m9213sNJMlCi((SeekParameters) message.obj);
                    break;
                case 6:
                    m9228VOXoBRSAa(false, true);
                    break;
                case 7:
                    m9232oBRSAaYb();
                    return true;
                case 8:
                    m9194YbLdHgw((MediaPeriod) message.obj);
                    break;
                case 9:
                    m9184Cixm((MediaPeriod) message.obj);
                    break;
                case 10:
                    m9181HgwGPDjtf();
                    break;
                case 11:
                    m9219DjtfZsNJ(message.arg1);
                    break;
                case 12:
                    m9230OXoBRSAaYbLdHg(message.arg1 != 0);
                    break;
                case 13:
                    m9166TnpuWeUzyhK(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m9159tfZsNJ((PlayerMessage) message.obj);
                    break;
                case 15:
                    m9229fZsNJMl((PlayerMessage) message.obj);
                    break;
                case 16:
                    m9143xb13f1487((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    m9170XoBRSAaYbLdH((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    m9207zyhKq((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    m9130RSAaYbLdHg((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    m9193qkFVOXoB(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m9135lCixm((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m9145Cixm();
                    break;
                case 23:
                    m9208(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m9144EcrQTnpuWeU();
                    break;
                case 26:
                    m9231oBRSAaYbLdHgwGPD();
                    break;
                case 27:
                    m9167fZsNJMlCixm(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    m9211sNJMlCixm((ExoPlayer.PreloadConfiguration) message.obj);
                    break;
                case 29:
                    m9141x30d4d93a();
                    break;
            }
        } catch (ParserException e) {
            int i5 = e.f7609EcrQTnpuWeUz;
            if (i5 == 1) {
                i2 = e.f7610hKqkFVOX ? 3001 : Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE;
            } else {
                if (i5 == 4) {
                    i2 = e.f7610hKqkFVOX ? 3002 : Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS_VALUE;
                }
                m9156XoBRSAaYbLdHgw(e, i3);
            }
            i3 = i2;
            m9156XoBRSAaYbLdHgw(e, i3);
        } catch (DataSourceException e2) {
            m9156XoBRSAaYbLdHgw(e2, e2.f8347hKqkFVOX);
        } catch (ExoPlaybackException e3) {
            e = e3;
            if (e.f8806EcrQTnpuWeU == 1 && (mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm()) != null) {
                e = e.m8976ixm(mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX);
            }
            if (e.f8805OXoBRS && (this.f8966xm == null || (i = e.f7621hKqkFVOX) == 5004 || i == 5003)) {
                Log.m8164lCixm("ExoPlayerImplInternal", "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.f8966xm;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f8966xm;
                } else {
                    this.f8966xm = e;
                }
                HandlerWrapper handlerWrapper = this.f8940lCixm;
                handlerWrapper.mo8132EcrQTnpuWeUzy(handlerWrapper.mo8141YbLdHgwGPDjtfZsN(25, e));
            } else {
                ExoPlaybackException exoPlaybackException2 = this.f8966xm;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.f8966xm;
                }
                Log.m8163RSAaYb("ExoPlayerImplInternal", "Playback error", e);
                if (e.f8806EcrQTnpuWeU == 1 && this.f8964sNJMlCixm.m9335ixm() != this.f8964sNJMlCixm.m9324lCixm()) {
                    while (this.f8964sNJMlCixm.m9335ixm() != this.f8964sNJMlCixm.m9324lCixm()) {
                        this.f8964sNJMlCixm.m9311EcrQTnpuWeUzy();
                    }
                    MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) Assertions.m8066oBRSAaY(this.f8964sNJMlCixm.m9335ixm());
                    m9226tfZsNJMlCixm();
                    MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f9057jtfZsNJMlC;
                    MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f9065zyhKqkFVOX;
                    long j = mediaPeriodInfo.f9060EcrQTnpuWeUzy;
                    this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, j, mediaPeriodInfo.f9063ixm, j, true, 0);
                }
                m9228VOXoBRSAa(true, false);
                this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9439jtfZsNJMlC(e);
            }
        } catch (DrmSession.DrmSessionException e4) {
            m9156XoBRSAaYbLdHgw(e4, e4.f9792hKqkFVOX);
        } catch (BehindLiveWindowException e5) {
            m9156XoBRSAaYbLdHgw(e5, 1002);
        } catch (IOException e6) {
            m9156XoBRSAaYbLdHgw(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackExceptionM8973jtfZsNJMlC = ExoPlaybackException.m8973jtfZsNJMlC(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.m8163RSAaYb("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM8973jtfZsNJMlC);
            m9228VOXoBRSAa(true, false);
            this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9439jtfZsNJMlC(exoPlaybackExceptionM8973jtfZsNJMlC);
        }
        m9226tfZsNJMlCixm();
        return true;
    }

    @Override // androidx.media3.exoplayer.DefaultMediaClock.PlaybackParametersListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(16, playbackParameters).mo8145zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void m9126GPDjtfZsNJMl(boolean z, int i, int i2) {
        this.f8940lCixm.mo8140zyhKqkFVOX(1, z ? 1 : 0, i | (i2 << 4)).mo8145zyhKqkFVOX();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo9127EcrQTnpuWeUzy() {
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(10);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final boolean m9128vIEcrQTnpuWeU() {
        MediaPeriodInfo mediaPeriodInfoM9328DjtfZsNJMl;
        this.f8964sNJMlCixm.m9323zyhKqkFVO(this.f8983jtfZsNJMl);
        boolean z = false;
        if (this.f8964sNJMlCixm.m9317OXoBRS() && (mediaPeriodInfoM9328DjtfZsNJMl = this.f8964sNJMlCixm.m9328DjtfZsNJMl(this.f8983jtfZsNJMl, this.f8951LdHgwGPDjtfZ)) != null) {
            MediaPeriodHolder mediaPeriodHolderM9345qkFVOXoBRSAaY = this.f8964sNJMlCixm.m9345qkFVOXoBRSAaY(mediaPeriodInfoM9328DjtfZsNJMl);
            mediaPeriodHolderM9345qkFVOXoBRSAaY.f9054zyhKqkFVOX.mo10783zyhKqkFVOX(this, mediaPeriodInfoM9328DjtfZsNJMl.f9060EcrQTnpuWeUzy);
            if (this.f8964sNJMlCixm.m9335ixm() == mediaPeriodHolderM9345qkFVOXoBRSAaY) {
                m9129yhKqkFVOX(mediaPeriodInfoM9328DjtfZsNJMl.f9060EcrQTnpuWeUzy);
            }
            m9163eUzyhK(false);
            z = true;
        }
        if (!this.f8957SAaYbLdH) {
            m9155LdHgwGPDjtfZ();
            return z;
        }
        this.f8957SAaYbLdH = m9224Cixm();
        m9217oBRSAaYbLdHgwGPDj();
        return z;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m9129yhKqkFVOX(long j) {
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        long jM9284RSAaY = mediaPeriodHolderM9335ixm == null ? j + 1000000000000L : mediaPeriodHolderM9335ixm.m9284RSAaY(j);
        this.f8983jtfZsNJMl = jM9284RSAaY;
        this.f8970YbLdHgw.m8936ixm(jM9284RSAaY);
        for (Renderer renderer : this.f8984hKqkFVOX) {
            if (m9117x6428a58a(renderer)) {
                renderer.mo8868zyhKqkFVO(this.f8983jtfZsNJMl);
            }
        }
        m9160kFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m9130RSAaYbLdHg(MoveMediaItemsMessage moveMediaItemsMessage) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        m9176OXoBRSAa(this.f8948zyhKq.m9377xm(moveMediaItemsMessage.f8993zyhKqkFVOX, moveMediaItemsMessage.f8990EcrQTnpuWeUzy, moveMediaItemsMessage.f8992ixm, moveMediaItemsMessage.f8991RSAaYb), false);
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final void m9132sNJMl(boolean z, int i, boolean z2, int i2) {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(z2 ? 1 : 0);
        this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9441oBRSAaY(z, i2, i);
        m9203Cixm(false, false);
        m9216JMlC(z);
        if (!m9190hKqkFVOXoB()) {
            m9235ixm();
            m9227hKqkFVOX();
            return;
        }
        int i3 = this.f8951LdHgwGPDjtfZ.f9144oBRSAaY;
        if (i3 == 3) {
            this.f8970YbLdHgw.m8940qkFVOXoBRSAaY();
            m9165npuWeUzy();
            this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
        } else if (i3 == 2) {
            this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m9133GPDjtfZsNJ() throws ExoPlaybackException {
        if (this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX() || !this.f8948zyhKq.m9370ixm()) {
            return;
        }
        boolean zM9128vIEcrQTnpuWeU = m9128vIEcrQTnpuWeU();
        m9164SAaYbLdH();
        m9197zyhK();
        m9180Cixm();
        m9205MlCixm(zM9128vIEcrQTnpuWeU);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
        this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(9, mediaPeriod).mo8145zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m9135lCixm(ShuffleOrder shuffleOrder) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        m9176OXoBRSAa(this.f8948zyhKq.m9381jtfZsNJMlC(shuffleOrder), false);
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m9136fZsNJMlCixm(int i, int i2, ShuffleOrder shuffleOrder) {
        this.f8940lCixm.mo8139puWeUzyhK(20, i, i2, shuffleOrder).mo8145zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Looper m9137lCixm() {
        return this.f8949EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m9138EcrQTnpuW() {
        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU().f11115ixm) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo10965DjtfZs();
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
        this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(8, mediaPeriod).mo8145zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m9140() {
        boolean z;
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (mediaPeriodHolderM9335ixm != null) {
            TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU();
            boolean z2 = false;
            int i = 0;
            boolean z3 = false;
            while (true) {
                if (i >= this.f8984hKqkFVOX.length) {
                    z = true;
                    break;
                }
                if (trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i)) {
                    if (this.f8984hKqkFVOX[i].mo8861lCixm() != 1) {
                        z = false;
                        break;
                    } else if (trackSelectorResultM9281EcrQTnpuWeU.f11113EcrQTnpuWeUzy[i].f9170zyhKqkFVOX != 0) {
                        z3 = true;
                    }
                }
                i++;
            }
            if (z3 && z) {
                z2 = true;
            }
            m9178RSAaYbLdHgwGPDjt(z2);
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m9141x30d4d93a() {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        m9131yhKqkFVOXoB(false, false, false, true);
        this.f8979jtfZsNJMlC.mo8927jtfZsNJMlC(this.f8959x6428a58a);
        m9171xad4fce11(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX() ? 4 : 2);
        this.f8948zyhKq.m9369sNJMlCixm(this.f8954zyhKqkFVO.mo10582oBRSAaY());
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m9142lCixm(PlayerMessage playerMessage) {
        if (playerMessage.m9448ixm() != this.f8949EcrQTnpuWeU) {
            this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(15, playerMessage).mo8145zyhKqkFVOX();
            return;
        }
        m9215OXoBRSAaYbL(playerMessage);
        int i = this.f8951LdHgwGPDjtfZ.f9144oBRSAaY;
        if (i == 3 || i == 2) {
            this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m9143xb13f1487(PlaybackParameters playbackParameters, boolean z) {
        m9148OXoBRS(playbackParameters, playbackParameters.f7627zyhKqkFVOX, true, z);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m9144EcrQTnpuWeU() throws ExoPlaybackException {
        m9231oBRSAaYbLdHgwGPD();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m9145Cixm() throws Throwable {
        m9176OXoBRSAa(this.f8948zyhKq.m9364lCixm(), true);
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final boolean m9146xb6ca75cb(boolean z) {
        if (this.f8941EcrQTnpuW == 0) {
            return m9206ixm();
        }
        if (!z) {
            return false;
        }
        if (!this.f8951LdHgwGPDjtfZ.f9141qkFVOXoBRSAaY) {
            return true;
        }
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        long jMo8908ixm = m9223bLdHgwGPDjt(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX) ? this.f8961YbLdHgwGPDjtfZsN.mo8908ixm() : -9223372036854775807L;
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        return (mediaPeriodHolderM9332qkFVOXoB.m9286DjtfZsNJMl() && mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9062lCixm) || (mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX.m10936ixm() && !mediaPeriodHolderM9332qkFVOXoB.f9047RSAaYb) || this.f8979jtfZsNJMlC.mo8924zyhKqkFVOX(new LoadControl.Parameters(this.f8959x6428a58a, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX, mediaPeriodHolderM9335ixm.m9283VOXoBRSAa(this.f8983jtfZsNJMl), m9168ZsNJMlCixm(), this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX, this.f8951LdHgwGPDjtfZ.f9126DjtfZs, this.f8962Cixm, jMo8908ixm));
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final void m9147xa7fb02d5(MediaSource.MediaPeriodId mediaPeriodId, TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.f8979jtfZsNJMlC.mo8929oBRSAaY(this.f8959x6428a58a, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, mediaPeriodId, this.f8984hKqkFVOX, trackGroupArray, trackSelectorResult.f11115ixm);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m9148OXoBRS(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
            }
            this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9440qkFVOXoBRSAaY(playbackParameters);
        }
        m9177sNJMlCixm(playbackParameters.f7627zyhKqkFVOX);
        for (Renderer renderer : this.f8984hKqkFVOX) {
            if (renderer != null) {
                renderer.mo8869lCixm(f, playbackParameters.f7627zyhKqkFVOX);
            }
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final void m9149kFVOXoB(Renderer renderer, long j) {
        renderer.mo8895zyhKqkFVOX();
        if (renderer instanceof TextRenderer) {
            ((TextRenderer) renderer).m11397HgwGPDjtf(j);
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public synchronized boolean m9150AaYbLdH() {
        if (!this.f8968YbLdHgwG && this.f8949EcrQTnpuWeU.getThread().isAlive()) {
            this.f8940lCixm.mo8143qkFVOXoBRSAaY(7);
            m9183MlCixm(new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return Boolean.valueOf(this.f11614hKqkFVOX.f8968YbLdHgwG);
                }
            }, this.f8978Cixm);
            return this.f8968YbLdHgwG;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m9151zyhKq() {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        if (!mediaPeriodHolderM9324lCixm.f9047RSAaYb) {
            return false;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f8984hKqkFVOX;
            if (i >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i];
            SampleStream sampleStream = mediaPeriodHolderM9324lCixm.f9052ixm[i];
            if (renderer.mo8883EcrQTnpuWeUz() != sampleStream || (sampleStream != null && !renderer.mo8855DjtfZs() && !m9182sNJMlCixm(renderer, mediaPeriodHolderM9324lCixm))) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final long m9152EcrQTnpuWeU(long j) {
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        if (mediaPeriodHolderM9332qkFVOXoB == null) {
            return 0L;
        }
        return Math.max(0L, j - mediaPeriodHolderM9332qkFVOXoB.m9283VOXoBRSAa(this.f8983jtfZsNJMl));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long m9153VOXoBRSAa() {
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        return m9202LdHgwGPDjtfZsNJM(playbackInfo.f9137zyhKqkFVOX, playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, playbackInfo.f9131DjtfZsNJMl);
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final long m9154JMlC(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z) {
        return m9200qkFVOXoBRSAaY(mediaPeriodId, j, this.f8964sNJMlCixm.m9335ixm() != this.f8964sNJMlCixm.m9324lCixm(), z);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m9155LdHgwGPDjtfZ() {
        boolean zM9161vIEcrQTnpuWeUz = m9161vIEcrQTnpuWeUz();
        this.f8957SAaYbLdH = zM9161vIEcrQTnpuWeUz;
        if (zM9161vIEcrQTnpuWeUz) {
            this.f8964sNJMlCixm.m9332qkFVOXoB().m9302oBRSAaY(this.f8983jtfZsNJMl, this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX, this.f8974MlCixm);
        }
        m9217oBRSAaYbLdHgwGPDj();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m9156XoBRSAaYbLdHgw(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackExceptionM8975oBRSAaY = ExoPlaybackException.m8975oBRSAaY(iOException, i);
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (mediaPeriodHolderM9335ixm != null) {
            exoPlaybackExceptionM8975oBRSAaY = exoPlaybackExceptionM8975oBRSAaY.m8976ixm(mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX);
        }
        Log.m8163RSAaYb("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM8975oBRSAaY);
        m9228VOXoBRSAa(false, false);
        this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9439jtfZsNJMlC(exoPlaybackExceptionM8975oBRSAaY);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Pair m9157zyhKqkFVO(Timeline timeline) {
        if (timeline.m7847zyhKqkFVOX()) {
            return Pair.create(PlaybackInfo.m9427DjtfZs(), 0L);
        }
        Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(this.f8965Cixm, this.f8953XoBRSAaYbLdHgw, timeline.mo7780zyhKqkFVOX(this.f8945Cixm), -9223372036854775807L);
        MediaSource.MediaPeriodId mediaPeriodIdM9325eUzyhK = this.f8964sNJMlCixm.m9325eUzyhK(timeline, pairM7842fZsNJMl.first, 0L);
        long jLongValue = ((Long) pairM7842fZsNJMl.second).longValue();
        if (mediaPeriodIdM9325eUzyhK.m10936ixm()) {
            timeline.mo7779puWeUzyhK(mediaPeriodIdM9325eUzyhK.f10408zyhKqkFVOX, this.f8953XoBRSAaYbLdHgw);
            jLongValue = mediaPeriodIdM9325eUzyhK.f10407ixm == this.f8953XoBRSAaYbLdHgw.m7858qkFVOXoB(mediaPeriodIdM9325eUzyhK.f10405EcrQTnpuWeUzy) ? this.f8953XoBRSAaYbLdHgw.m7861puWeUzyhK() : 0L;
        }
        return Pair.create(mediaPeriodIdM9325eUzyhK, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void m9158NJMlC(PlaybackParameters playbackParameters) {
        m9199npuWeUzy(playbackParameters);
        m9143xb13f1487(this.f8970YbLdHgw.mo8931RSAaYb(), true);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m9159tfZsNJ(PlayerMessage playerMessage) {
        if (playerMessage.m9453jtfZsNJMlC() == -9223372036854775807L) {
            m9142lCixm(playerMessage);
            return;
        }
        if (this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            this.f8946OXoBRS.add(new PendingMessageInfo(playerMessage));
            return;
        }
        PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
        Timeline timeline = this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX;
        if (!m9112LdHgwGPDj(pendingMessageInfo, timeline, timeline, this.f8971zyhK, this.f8945Cixm, this.f8965Cixm, this.f8953XoBRSAaYbLdHgw)) {
            playerMessage.m9451YbLdHgwGPDjtfZsN(false);
        } else {
            this.f8946OXoBRS.add(pendingMessageInfo);
            Collections.sort(this.f8946OXoBRS);
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m9160kFVOXoBRSAaY() {
        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU().f11115ixm) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo10973YbLdHgwGPDjtfZsN();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final boolean m9161vIEcrQTnpuWeUz() {
        if (!m9224Cixm()) {
            return false;
        }
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        long jM9152EcrQTnpuWeU = m9152EcrQTnpuWeU(mediaPeriodHolderM9332qkFVOXoB.m9278DjtfZs());
        LoadControl.Parameters parameters = new LoadControl.Parameters(this.f8959x6428a58a, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX, mediaPeriodHolderM9332qkFVOXoB == this.f8964sNJMlCixm.m9335ixm() ? mediaPeriodHolderM9332qkFVOXoB.m9283VOXoBRSAa(this.f8983jtfZsNJMl) : mediaPeriodHolderM9332qkFVOXoB.m9283VOXoBRSAa(this.f8983jtfZsNJMl) - mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy, jM9152EcrQTnpuWeU, this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX, this.f8951LdHgwGPDjtfZ.f9126DjtfZs, this.f8962Cixm, m9223bLdHgwGPDjt(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX) ? this.f8961YbLdHgwGPDjtfZsN.mo8908ixm() : -9223372036854775807L);
        boolean zMo8922ixm = this.f8979jtfZsNJMlC.mo8922ixm(parameters);
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (zMo8922ixm || !mediaPeriodHolderM9335ixm.f9047RSAaYb || jM9152EcrQTnpuWeU >= 500000) {
            return zMo8922ixm;
        }
        if (this.f8956eUzyhK <= 0 && !this.f8960OXoBRSAa) {
            return zMo8922ixm;
        }
        mediaPeriodHolderM9335ixm.f9054zyhKqkFVOX.mo10775ixm(this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl, false);
        return this.f8979jtfZsNJMlC.mo8922ixm(parameters);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m9162lCixm(int i, boolean z, long j) throws ExoPlaybackException {
        Renderer renderer = this.f8984hKqkFVOX[i];
        if (m9117x6428a58a(renderer)) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        boolean z2 = mediaPeriodHolderM9324lCixm == this.f8964sNJMlCixm.m9335ixm();
        TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9324lCixm.m9281EcrQTnpuWeU();
        RendererConfiguration rendererConfiguration = trackSelectorResultM9281EcrQTnpuWeU.f11113EcrQTnpuWeUzy[i];
        Format[] formatArrM9116RSAaY = m9116RSAaY(trackSelectorResultM9281EcrQTnpuWeU.f11115ixm[i]);
        boolean z3 = m9190hKqkFVOXoB() && this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3;
        boolean z4 = !z && z3;
        this.f8941EcrQTnpuW++;
        this.f8967EcrQTnpuWeUz.add(renderer);
        renderer.mo8877RSAaYbLdHgwGP(rendererConfiguration, formatArrM9116RSAaY, mediaPeriodHolderM9324lCixm.f9052ixm[i], this.f8983jtfZsNJMl, z4, z2, j, mediaPeriodHolderM9324lCixm.m9288qkFVOXoB(), mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX);
        renderer.mo8900hKqkFVOX(11, new Renderer.WakeupListener() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal.1
            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void mo9237EcrQTnpuWeUzy() {
                if (ExoPlayerImplInternal.this.f8975ixm || ExoPlayerImplInternal.this.f8976JMlC) {
                    ExoPlayerImplInternal.this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
                }
            }

            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void mo9238zyhKqkFVOX() {
                ExoPlayerImplInternal.this.f8955kFVOXoBRSAaY = true;
            }
        });
        this.f8970YbLdHgw.m8930EcrQTnpuWeUzy(renderer);
        if (z3 && z2) {
            renderer.start();
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m9163eUzyhK(boolean z) {
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolderM9332qkFVOXoB == null ? this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy : mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX;
        boolean zEquals = this.f8951LdHgwGPDjtfZ.f9138YbLdHgwGPDjtfZsN.equals(mediaPeriodId);
        if (!zEquals) {
            this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9435ixm(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        playbackInfo.f9143zyhKqkFVOX = mediaPeriodHolderM9332qkFVOXoB == null ? playbackInfo.f9131DjtfZsNJMl : mediaPeriodHolderM9332qkFVOXoB.m9280fZsNJMl();
        this.f8951LdHgwGPDjtfZ.f9142OXoBRSAaYbL = m9168ZsNJMlCixm();
        if ((!zEquals || z) && mediaPeriodHolderM9332qkFVOXoB != null && mediaPeriodHolderM9332qkFVOXoB.f9047RSAaYb) {
            m9147xa7fb02d5(mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX, mediaPeriodHolderM9332qkFVOXoB.m9287RSAaYbLdHgwGP(), mediaPeriodHolderM9332qkFVOXoB.m9281EcrQTnpuWeU());
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m9164SAaYbLdH() {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        if (mediaPeriodHolderM9324lCixm == null) {
            return;
        }
        int i = 0;
        if (mediaPeriodHolderM9324lCixm.m9294YbLdHgwGPDjtfZsN() != null && !this.f8942) {
            if (m9151zyhKq()) {
                if (mediaPeriodHolderM9324lCixm.m9294YbLdHgwGPDjtfZsN().f9047RSAaYb || this.f8983jtfZsNJMl >= mediaPeriodHolderM9324lCixm.m9294YbLdHgwGPDjtfZsN().m9296zyhKq()) {
                    TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9324lCixm.m9281EcrQTnpuWeU();
                    MediaPeriodHolder mediaPeriodHolderM9336ixm = this.f8964sNJMlCixm.m9336ixm();
                    TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU2 = mediaPeriodHolderM9336ixm.m9281EcrQTnpuWeU();
                    Timeline timeline = this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX;
                    m9204fZsNJMlCixm(timeline, mediaPeriodHolderM9336ixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX, timeline, mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX, -9223372036854775807L, false);
                    if (mediaPeriodHolderM9336ixm.f9047RSAaYb && mediaPeriodHolderM9336ixm.f9054zyhKqkFVOX.mo10770EcrQTnpuWeU() != -9223372036854775807L) {
                        m9198EcrQTnpuWeUzy(mediaPeriodHolderM9336ixm.m9296zyhKq());
                        if (mediaPeriodHolderM9336ixm.m9286DjtfZsNJMl()) {
                            return;
                        }
                        this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9336ixm);
                        m9163eUzyhK(false);
                        m9155LdHgwGPDjtfZ();
                        return;
                    }
                    for (int i2 = 0; i2 < this.f8984hKqkFVOX.length; i2++) {
                        boolean zM11548ixm = trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i2);
                        boolean zM11548ixm2 = trackSelectorResultM9281EcrQTnpuWeU2.m11548ixm(i2);
                        if (zM11548ixm && !this.f8984hKqkFVOX[i2].mo8856lCixm()) {
                            boolean z = this.f8950VOXoBRSAa[i2].mo8861lCixm() == -2;
                            RendererConfiguration rendererConfiguration = trackSelectorResultM9281EcrQTnpuWeU.f11113EcrQTnpuWeUzy[i2];
                            RendererConfiguration rendererConfiguration2 = trackSelectorResultM9281EcrQTnpuWeU2.f11113EcrQTnpuWeUzy[i2];
                            if (!zM11548ixm2 || !rendererConfiguration2.equals(rendererConfiguration) || z) {
                                m9149kFVOXoB(this.f8984hKqkFVOX[i2], mediaPeriodHolderM9336ixm.m9296zyhKq());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9062lCixm && !this.f8942) {
            return;
        }
        while (true) {
            Renderer[] rendererArr = this.f8984hKqkFVOX;
            if (i >= rendererArr.length) {
                return;
            }
            Renderer renderer = rendererArr[i];
            SampleStream sampleStream = mediaPeriodHolderM9324lCixm.f9052ixm[i];
            if (sampleStream != null && renderer.mo8883EcrQTnpuWeUz() == sampleStream && renderer.mo8855DjtfZs()) {
                long j = mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9068oBRSAaY;
                m9149kFVOXoB(renderer, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : mediaPeriodHolderM9324lCixm.m9288qkFVOXoB() + mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9068oBRSAaY);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final void m9165npuWeUzy() {
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (mediaPeriodHolderM9335ixm == null) {
            return;
        }
        TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU();
        for (int i = 0; i < this.f8984hKqkFVOX.length; i++) {
            if (trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i) && this.f8984hKqkFVOX[i].getState() == 1) {
                this.f8984hKqkFVOX[i].start();
            }
        }
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void m9166TnpuWeUzyhK(boolean z, AtomicBoolean atomicBoolean) {
        if (this.f8937RSAaYbLdHg != z) {
            this.f8937RSAaYbLdHg = z;
            if (!z) {
                for (Renderer renderer : this.f8984hKqkFVOX) {
                    if (!m9117x6428a58a(renderer) && this.f8967EcrQTnpuWeUz.remove(renderer)) {
                        renderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final void m9167fZsNJMlCixm(int i, int i2, List list) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        m9176OXoBRSAa(this.f8948zyhKq.m9367zyhKqkFVO(i, i2, list), false);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long m9168ZsNJMlCixm() {
        return m9152EcrQTnpuWeU(this.f8951LdHgwGPDjtfZ.f9143zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final void m9169hKqkFVO(long j) {
        long jMin = (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 3 || (!this.f8975ixm && m9190hKqkFVOXoB())) ? f8935oBRSAaYbLdHgwGPD : 1000L;
        if (this.f8975ixm && m9190hKqkFVOXoB()) {
            for (Renderer renderer : this.f8984hKqkFVOX) {
                if (m9117x6428a58a(renderer)) {
                    jMin = Math.min(jMin, Util.m8357npuWeUzy(renderer.mo8879qkFVOXoB(this.f8983jtfZsNJMl, this.f8943x30d4d93a)));
                }
            }
        }
        this.f8940lCixm.mo8136lCixm(2, j + jMin);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m9170XoBRSAaYbLdH(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        if (mediaSourceListUpdateMessage.f8988ixm != -1) {
            this.f8938hKqkFVOXoB = new SeekPosition(new PlaylistTimeline(mediaSourceListUpdateMessage.f8989zyhKqkFVOX, mediaSourceListUpdateMessage.f8986EcrQTnpuWeUzy), mediaSourceListUpdateMessage.f8988ixm, mediaSourceListUpdateMessage.f8987RSAaYb);
        }
        m9176OXoBRSAa(this.f8948zyhKq.m9374LdHgwGPDjtfZsNJM(mediaSourceListUpdateMessage.f8989zyhKqkFVOX, mediaSourceListUpdateMessage.f8986EcrQTnpuWeUzy), false);
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m9171xad4fce11(int i) {
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        if (playbackInfo.f9144oBRSAaY != i) {
            if (i != 2) {
                this.f8939fZsNJMlCixm = -9223372036854775807L;
            }
            this.f8951LdHgwGPDjtfZ = playbackInfo.m9436puWeUzyhK(i);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m9172sNJMlCixm(boolean[] zArr, long j) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9324lCixm.m9281EcrQTnpuWeU();
        for (int i = 0; i < this.f8984hKqkFVOX.length; i++) {
            if (!trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i) && this.f8967EcrQTnpuWeUz.remove(this.f8984hKqkFVOX[i])) {
                this.f8984hKqkFVOX[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f8984hKqkFVOX.length; i2++) {
            if (trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i2)) {
                m9162lCixm(i2, zArr[i2], j);
            }
        }
        mediaPeriodHolderM9324lCixm.f9058qkFVOXoBRSAaY = true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m9173zyhKq(SeekPosition seekPosition) throws Throwable {
        long jLongValue;
        MediaSource.MediaPeriodId mediaPeriodIdM9325eUzyhK;
        long j;
        boolean z;
        long j2;
        MediaSource.MediaPeriodId mediaPeriodId;
        long j3;
        MediaSource.MediaPeriodId mediaPeriodId2;
        MediaPeriodHolder mediaPeriodHolderM9335ixm;
        long jMo10768DjtfZs;
        PlaybackInfo playbackInfo;
        int i;
        int i2;
        long j4;
        MediaSource.MediaPeriodId mediaPeriodId3;
        long j5;
        boolean z2;
        long jM9154JMlC;
        MediaSource.MediaPeriodId mediaPeriodId4;
        long j6;
        ExoPlayerImplInternal exoPlayerImplInternal = this;
        exoPlayerImplInternal.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        Pair pairM9115puWeUzyh = m9115puWeUzyh(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, seekPosition, true, exoPlayerImplInternal.f8971zyhK, exoPlayerImplInternal.f8945Cixm, exoPlayerImplInternal.f8965Cixm, exoPlayerImplInternal.f8953XoBRSAaYbLdHgw);
        try {
            if (pairM9115puWeUzyh != null) {
                Object obj = pairM9115puWeUzyh.first;
                jLongValue = ((Long) pairM9115puWeUzyh.second).longValue();
                long j7 = seekPosition.f9010ixm == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                mediaPeriodIdM9325eUzyhK = exoPlayerImplInternal.f8964sNJMlCixm.m9325eUzyhK(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, obj, jLongValue);
                if (mediaPeriodIdM9325eUzyhK.m10936ixm()) {
                    exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.mo7779puWeUzyhK(mediaPeriodIdM9325eUzyhK.f10408zyhKqkFVOX, exoPlayerImplInternal.f8953XoBRSAaYbLdHgw);
                    jLongValue = exoPlayerImplInternal.f8953XoBRSAaYbLdHgw.m7858qkFVOXoB(mediaPeriodIdM9325eUzyhK.f10405EcrQTnpuWeUzy) == mediaPeriodIdM9325eUzyhK.f10407ixm ? exoPlayerImplInternal.f8953XoBRSAaYbLdHgw.m7861puWeUzyhK() : 0L;
                    z = true;
                    j2 = j7;
                } else {
                    j = 0;
                    z = seekPosition.f9010ixm == -9223372036854775807L;
                    j2 = j7;
                }
                if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
                    if (pairM9115puWeUzyh == null) {
                        if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 1) {
                            exoPlayerImplInternal.m9171xad4fce11(4);
                        }
                        exoPlayerImplInternal.m9131yhKqkFVOXoB(false, true, false, true);
                    } else {
                        if (mediaPeriodIdM9325eUzyhK.equals(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy)) {
                            try {
                                mediaPeriodHolderM9335ixm = exoPlayerImplInternal.f8964sNJMlCixm.m9335ixm();
                                if (mediaPeriodHolderM9335ixm == null && mediaPeriodHolderM9335ixm.f9047RSAaYb && jLongValue != j) {
                                    jMo10768DjtfZs = mediaPeriodHolderM9335ixm.f9054zyhKqkFVOX.mo10768DjtfZs(jLongValue, exoPlayerImplInternal.f8980Cixm);
                                } else {
                                    jMo10768DjtfZs = jLongValue;
                                }
                                mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
                                try {
                                    if (Util.m8357npuWeUzy(jMo10768DjtfZs) != Util.m8357npuWeUzy(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl) && ((i = (playbackInfo = exoPlayerImplInternal.f8951LdHgwGPDjtfZ).f9144oBRSAaY) == 2 || i == 3)) {
                                        long j8 = playbackInfo.f9131DjtfZsNJMl;
                                        i2 = 2;
                                        z = z;
                                        j4 = j8;
                                        mediaPeriodId3 = mediaPeriodId2;
                                        j5 = j8;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z = z;
                                    mediaPeriodId = mediaPeriodId2;
                                    j3 = jLongValue;
                                    exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = z;
                                mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
                            }
                        } else {
                            mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
                            jMo10768DjtfZs = jLongValue;
                        }
                        try {
                            if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            jM9154JMlC = exoPlayerImplInternal.m9154JMlC(mediaPeriodId2, jMo10768DjtfZs, z2);
                            z |= jLongValue != jM9154JMlC;
                            try {
                                PlaybackInfo playbackInfo2 = exoPlayerImplInternal.f8951LdHgwGPDjtfZ;
                                Timeline timeline = playbackInfo2.f9137zyhKqkFVOX;
                                mediaPeriodId4 = mediaPeriodId2;
                                j6 = j2;
                                try {
                                    exoPlayerImplInternal.m9204fZsNJMlCixm(timeline, mediaPeriodId4, timeline, playbackInfo2.f9125EcrQTnpuWeUzy, j6, true);
                                    mediaPeriodId3 = mediaPeriodId4;
                                    j2 = j6;
                                    j5 = jM9154JMlC;
                                    i2 = 2;
                                    j4 = j5;
                                    exoPlayerImplInternal = this;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mediaPeriodId = mediaPeriodId4;
                                    j2 = j6;
                                    j3 = jM9154JMlC;
                                    exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                mediaPeriodId = mediaPeriodId2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            mediaPeriodId = mediaPeriodId2;
                            j3 = jLongValue;
                            exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId, j3, j2, j3, z, 2);
                            throw th;
                        }
                    }
                    exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId3, j5, j2, j4, z, i2);
                    return;
                }
                exoPlayerImplInternal.f8938hKqkFVOXoB = seekPosition;
                z = z;
                mediaPeriodId3 = mediaPeriodIdM9325eUzyhK;
                j5 = jLongValue;
                i2 = 2;
                j4 = j5;
                exoPlayerImplInternal = this;
                exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId3, j5, j2, j4, z, i2);
                return;
            }
            Pair pairM9157zyhKqkFVO = exoPlayerImplInternal.m9157zyhKqkFVO(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
            mediaPeriodIdM9325eUzyhK = (MediaSource.MediaPeriodId) pairM9157zyhKqkFVO.first;
            jLongValue = ((Long) pairM9157zyhKqkFVO.second).longValue();
            z = !exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX();
            j2 = -9223372036854775807L;
            if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
                if (pairM9115puWeUzyh == null) {
                    if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 1) {
                        exoPlayerImplInternal.m9171xad4fce11(4);
                    }
                    exoPlayerImplInternal.m9131yhKqkFVOXoB(false, true, false, true);
                } else {
                    if (mediaPeriodIdM9325eUzyhK.equals(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy)) {
                        mediaPeriodHolderM9335ixm = exoPlayerImplInternal.f8964sNJMlCixm.m9335ixm();
                        if (mediaPeriodHolderM9335ixm == null) {
                            jMo10768DjtfZs = jLongValue;
                        } else {
                            jMo10768DjtfZs = jLongValue;
                        }
                        mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
                        if (Util.m8357npuWeUzy(jMo10768DjtfZs) != Util.m8357npuWeUzy(exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl)) {
                        }
                    } else {
                        mediaPeriodId2 = mediaPeriodIdM9325eUzyhK;
                        jMo10768DjtfZs = jLongValue;
                    }
                    if (exoPlayerImplInternal.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jM9154JMlC = exoPlayerImplInternal.m9154JMlC(mediaPeriodId2, jMo10768DjtfZs, z2);
                    z |= jLongValue != jM9154JMlC;
                    PlaybackInfo playbackInfo3 = exoPlayerImplInternal.f8951LdHgwGPDjtfZ;
                    Timeline timeline2 = playbackInfo3.f9137zyhKqkFVOX;
                    mediaPeriodId4 = mediaPeriodId2;
                    j6 = j2;
                    exoPlayerImplInternal.m9204fZsNJMlCixm(timeline2, mediaPeriodId4, timeline2, playbackInfo3.f9125EcrQTnpuWeUzy, j6, true);
                    mediaPeriodId3 = mediaPeriodId4;
                    j2 = j6;
                    j5 = jM9154JMlC;
                    i2 = 2;
                    j4 = j5;
                    exoPlayerImplInternal = this;
                }
                exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId3, j5, j2, j4, z, i2);
                return;
            }
            exoPlayerImplInternal.f8938hKqkFVOXoB = seekPosition;
            z = z;
            mediaPeriodId3 = mediaPeriodIdM9325eUzyhK;
            j5 = jLongValue;
            i2 = 2;
            j4 = j5;
            exoPlayerImplInternal = this;
            exoPlayerImplInternal.f8951LdHgwGPDjtfZ = exoPlayerImplInternal.m9222VOXoBRSAaYb(mediaPeriodId3, j5, j2, j4, z, i2);
            return;
        } catch (Throwable th6) {
            th = th6;
            z = z;
            mediaPeriodId = mediaPeriodIdM9325eUzyhK;
        }
        j = 0;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m9174DjtfZsNJMl(Renderer renderer) {
        if (m9117x6428a58a(renderer)) {
            this.f8970YbLdHgw.m8938zyhKqkFVOX(renderer);
            m9209AaYbLdHgwGPDjtfZ(renderer);
            renderer.mo8886puWeUzyhK();
            this.f8941EcrQTnpuW--;
        }
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final boolean m9175xb182ba07() {
        MediaPeriodHolder mediaPeriodHolderM9335ixm;
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN;
        return m9190hKqkFVOXoB() && !this.f8942 && (mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm()) != null && (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) != null && this.f8983jtfZsNJMl >= mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9296zyhKq() && mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9058qkFVOXoBRSAaY;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0151  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m9176OXoBRSAa(Timeline timeline, boolean z) throws Throwable {
        int i;
        Timeline timeline2;
        long j;
        Object obj;
        boolean z2;
        int i2;
        timeline = timeline;
        PositionUpdateForPlaylistChange positionUpdateForPlaylistChangeM9122Cixm = m9122Cixm(timeline, this.f8951LdHgwGPDjtfZ, this.f8938hKqkFVOXoB, this.f8964sNJMlCixm, this.f8971zyhK, this.f8945Cixm, this.f8965Cixm, this.f8953XoBRSAaYbLdHgw);
        MediaSource.MediaPeriodId mediaPeriodId = positionUpdateForPlaylistChangeM9122Cixm.f9006zyhKqkFVOX;
        long j2 = positionUpdateForPlaylistChangeM9122Cixm.f9005ixm;
        boolean z3 = positionUpdateForPlaylistChangeM9122Cixm.f9004RSAaYb;
        long jM9154JMlC = positionUpdateForPlaylistChangeM9122Cixm.f9003EcrQTnpuWeUzy;
        int i3 = 1;
        boolean z4 = (this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy.equals(mediaPeriodId) && jM9154JMlC == this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl) ? false : true;
        try {
            if (positionUpdateForPlaylistChangeM9122Cixm.f9008oBRSAaY) {
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 1) {
                    m9171xad4fce11(4);
                }
                m9131yhKqkFVOXoB(false, false, false, true);
            }
            for (Renderer renderer : this.f8984hKqkFVOX) {
                renderer.mo8891zyhKq(timeline);
            }
            try {
                if (z4) {
                    i = 4;
                    i3 = -1;
                    if (!timeline.m7847zyhKqkFVOX()) {
                        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
                            if (mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX.equals(mediaPeriodId)) {
                                mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC = this.f8964sNJMlCixm.m9344xm(timeline, mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC);
                                mediaPeriodHolderM9335ixm.m9295LdHgwGPDjtfZsNJM();
                            }
                        }
                        jM9154JMlC = m9154JMlC(mediaPeriodId, jM9154JMlC, z3);
                    }
                } else {
                    try {
                        try {
                            i = 4;
                            i3 = -1;
                            try {
                                timeline = timeline;
                                if (!this.f8964sNJMlCixm.m9333sNJMlCixm(timeline, this.f8983jtfZsNJMl, m9225jtfZsNJMlC())) {
                                    m9234x9b5a29ab(false);
                                }
                            } catch (Throwable th) {
                                th = th;
                                timeline = timeline;
                                timeline2 = timeline;
                                PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
                                Timeline timeline3 = playbackInfo.f9137zyhKqkFVOX;
                                MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f9125EcrQTnpuWeUzy;
                                if (positionUpdateForPlaylistChangeM9122Cixm.f9007jtfZsNJMlC) {
                                    j = jM9154JMlC;
                                } else {
                                    j = -9223372036854775807L;
                                }
                                m9204fZsNJMlCixm(timeline2, mediaPeriodId, timeline3, mediaPeriodId2, j, false);
                                if (z4 || j2 != this.f8951LdHgwGPDjtfZ.f9135ixm) {
                                    PlaybackInfo playbackInfo2 = this.f8951LdHgwGPDjtfZ;
                                    obj = playbackInfo2.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
                                    Timeline timeline4 = playbackInfo2.f9137zyhKqkFVOX;
                                    if (z4 || !z || timeline4.m7847zyhKqkFVOX() || timeline4.mo7779puWeUzyhK(obj, this.f8953XoBRSAaYbLdHgw).f7798jtfZsNJMlC) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    long j3 = this.f8951LdHgwGPDjtfZ.f9127RSAaYb;
                                    if (timeline2.mo7772EcrQTnpuWeUzy(obj) == i3) {
                                        i2 = i;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, jM9154JMlC, j2, j3, z2, i2);
                                }
                                m9218Cixm();
                                m9210HgwGPDjtfZsNJMl(timeline2, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
                                this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9431fZsNJMl(timeline2);
                                if (!timeline2.m7847zyhKqkFVOX()) {
                                    this.f8938hKqkFVOXoB = null;
                                }
                                m9163eUzyhK(false);
                                this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 4;
                            i3 = -1;
                            timeline2 = timeline;
                            PlaybackInfo playbackInfo3 = this.f8951LdHgwGPDjtfZ;
                            Timeline timeline5 = playbackInfo3.f9137zyhKqkFVOX;
                            MediaSource.MediaPeriodId mediaPeriodId3 = playbackInfo3.f9125EcrQTnpuWeUzy;
                            if (positionUpdateForPlaylistChangeM9122Cixm.f9007jtfZsNJMlC) {
                                j = jM9154JMlC;
                            } else {
                                j = -9223372036854775807L;
                            }
                            m9204fZsNJMlCixm(timeline2, mediaPeriodId, timeline5, mediaPeriodId3, j, false);
                            if (z4) {
                                PlaybackInfo playbackInfo4 = this.f8951LdHgwGPDjtfZ;
                                obj = playbackInfo4.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
                                Timeline timeline6 = playbackInfo4.f9137zyhKqkFVOX;
                                if (z4) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                long j4 = this.f8951LdHgwGPDjtfZ.f9127RSAaYb;
                                if (timeline2.mo7772EcrQTnpuWeUzy(obj) == i3) {
                                    i2 = i;
                                } else {
                                    i2 = 3;
                                }
                                this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, jM9154JMlC, j2, j4, z2, i2);
                            } else {
                                PlaybackInfo playbackInfo5 = this.f8951LdHgwGPDjtfZ;
                                obj = playbackInfo5.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
                                Timeline timeline7 = playbackInfo5.f9137zyhKqkFVOX;
                                if (z4) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                long j5 = this.f8951LdHgwGPDjtfZ.f9127RSAaYb;
                                if (timeline2.mo7772EcrQTnpuWeUzy(obj) == i3) {
                                    i2 = i;
                                } else {
                                    i2 = 3;
                                }
                                this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, jM9154JMlC, j2, j5, z2, i2);
                            }
                            m9218Cixm();
                            m9210HgwGPDjtfZsNJMl(timeline2, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
                            this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9431fZsNJMl(timeline2);
                            if (!timeline2.m7847zyhKqkFVOX()) {
                                this.f8938hKqkFVOXoB = null;
                            }
                            m9163eUzyhK(false);
                            this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 4;
                    }
                }
                PlaybackInfo playbackInfo6 = this.f8951LdHgwGPDjtfZ;
                m9204fZsNJMlCixm(timeline, mediaPeriodId, playbackInfo6.f9137zyhKqkFVOX, playbackInfo6.f9125EcrQTnpuWeUzy, positionUpdateForPlaylistChangeM9122Cixm.f9007jtfZsNJMlC ? jM9154JMlC : -9223372036854775807L, false);
                if (z4 || j2 != this.f8951LdHgwGPDjtfZ.f9135ixm) {
                    PlaybackInfo playbackInfo7 = this.f8951LdHgwGPDjtfZ;
                    Object obj2 = playbackInfo7.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
                    Timeline timeline8 = playbackInfo7.f9137zyhKqkFVOX;
                    this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, jM9154JMlC, j2, this.f8951LdHgwGPDjtfZ.f9127RSAaYb, z4 && z && !timeline8.m7847zyhKqkFVOX() && !timeline8.mo7779puWeUzyhK(obj2, this.f8953XoBRSAaYbLdHgw).f7798jtfZsNJMlC, timeline.mo7772EcrQTnpuWeUzy(obj2) == i3 ? i : 3);
                }
                m9218Cixm();
                m9210HgwGPDjtfZsNJMl(timeline, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
                this.f8951LdHgwGPDjtfZ = this.f8951LdHgwGPDjtfZ.m9431fZsNJMl(timeline);
                if (!timeline.m7847zyhKqkFVOX()) {
                    this.f8938hKqkFVOXoB = null;
                }
                m9163eUzyhK(false);
                this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            i = 4;
            i3 = -1;
        }
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final void m9177sNJMlCixm(float f) {
        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU().f11115ixm) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo10967fZsNJMl(f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m9178RSAaYbLdHgwGPDjt(boolean z) {
        if (z == this.f8976JMlC) {
            return;
        }
        this.f8976JMlC = z;
        if (z || !this.f8951LdHgwGPDjtfZ.f9129EcrQTnpuWeU) {
            return;
        }
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m9179RSAaYbLdHgwGP() {
        TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = this.f8964sNJMlCixm.m9335ixm().m9281EcrQTnpuWeU();
        for (int i = 0; i < this.f8984hKqkFVOX.length; i++) {
            if (trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i)) {
                this.f8984hKqkFVOX[i].mo8893jtfZsNJMlC();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m9180Cixm() {
        boolean z;
        boolean z2 = false;
        while (m9175xb182ba07()) {
            if (z2) {
                m9226tfZsNJMlCixm();
            }
            MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) Assertions.m8066oBRSAaY(this.f8964sNJMlCixm.m9311EcrQTnpuWeUzy());
            if (this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX.equals(mediaPeriodHolder.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10408zyhKqkFVOX)) {
                MediaSource.MediaPeriodId mediaPeriodId = this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy;
                if (mediaPeriodId.f10405EcrQTnpuWeUzy == -1) {
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodHolder.f9057jtfZsNJMlC.f9065zyhKqkFVOX;
                    if (mediaPeriodId2.f10405EcrQTnpuWeUzy != -1 || mediaPeriodId.f10409oBRSAaY == mediaPeriodId2.f10409oBRSAaY) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f9057jtfZsNJMlC;
            MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodInfo.f9065zyhKqkFVOX;
            long j = mediaPeriodInfo.f9060EcrQTnpuWeUzy;
            this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId3, j, mediaPeriodInfo.f9063ixm, j, !z, 0);
            m9218Cixm();
            m9227hKqkFVOX();
            if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                m9165npuWeUzy();
            }
            m9179RSAaYbLdHgwGP();
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m9181HgwGPDjtf() throws ExoPlaybackException {
        float f = this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX;
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        TrackSelectorResult trackSelectorResult = null;
        boolean z = true;
        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null && mediaPeriodHolderM9335ixm.f9047RSAaYb; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
            TrackSelectorResult trackSelectorResultM9297AaYbLdHgwGPDjtfZ = mediaPeriodHolderM9335ixm.m9297AaYbLdHgwGPDjtfZ(f, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
            if (mediaPeriodHolderM9335ixm == this.f8964sNJMlCixm.m9335ixm()) {
                trackSelectorResult = trackSelectorResultM9297AaYbLdHgwGPDjtfZ;
            }
            int i = 0;
            if (!trackSelectorResultM9297AaYbLdHgwGPDjtfZ.m11549zyhKqkFVOX(mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU())) {
                if (z) {
                    MediaPeriodHolder mediaPeriodHolderM9335ixm2 = this.f8964sNJMlCixm.m9335ixm();
                    boolean zM9320EcrQTnpuWeU = this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9335ixm2);
                    boolean[] zArr = new boolean[this.f8984hKqkFVOX.length];
                    long jM9277EcrQTnpuWeUzy = mediaPeriodHolderM9335ixm2.m9277EcrQTnpuWeUzy((TrackSelectorResult) Assertions.m8066oBRSAaY(trackSelectorResult), this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl, zM9320EcrQTnpuWeU, zArr);
                    PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
                    boolean z2 = (playbackInfo.f9144oBRSAaY == 4 || jM9277EcrQTnpuWeUzy == playbackInfo.f9131DjtfZsNJMl) ? false : true;
                    PlaybackInfo playbackInfo2 = this.f8951LdHgwGPDjtfZ;
                    this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(playbackInfo2.f9125EcrQTnpuWeUzy, jM9277EcrQTnpuWeUzy, playbackInfo2.f9135ixm, playbackInfo2.f9127RSAaYb, z2, 5);
                    if (z2) {
                        m9129yhKqkFVOX(jM9277EcrQTnpuWeUzy);
                    }
                    boolean[] zArr2 = new boolean[this.f8984hKqkFVOX.length];
                    while (true) {
                        Renderer[] rendererArr = this.f8984hKqkFVOX;
                        if (i >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i];
                        boolean zM9117x6428a58a = m9117x6428a58a(renderer);
                        zArr2[i] = zM9117x6428a58a;
                        SampleStream sampleStream = mediaPeriodHolderM9335ixm2.f9052ixm[i];
                        if (zM9117x6428a58a) {
                            if (sampleStream != renderer.mo8883EcrQTnpuWeUz()) {
                                m9174DjtfZsNJMl(renderer);
                            } else if (zArr[i]) {
                                renderer.mo8868zyhKqkFVO(this.f8983jtfZsNJMl);
                            }
                        }
                        i++;
                    }
                    m9172sNJMlCixm(zArr2, this.f8983jtfZsNJMl);
                } else {
                    this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9335ixm);
                    if (mediaPeriodHolderM9335ixm.f9047RSAaYb) {
                        mediaPeriodHolderM9335ixm.m9293zyhKqkFVOX(trackSelectorResultM9297AaYbLdHgwGPDjtfZ, Math.max(mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy, mediaPeriodHolderM9335ixm.m9283VOXoBRSAa(this.f8983jtfZsNJMl)), false);
                    }
                }
                m9163eUzyhK(true);
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 4) {
                    m9155LdHgwGPDjtfZ();
                    m9227hKqkFVOX();
                    this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
                    return;
                }
                return;
            }
            if (mediaPeriodHolderM9335ixm == mediaPeriodHolderM9324lCixm) {
                z = false;
            }
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m9182sNJMlCixm(Renderer renderer, MediaPeriodHolder mediaPeriodHolder) {
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolder.m9294YbLdHgwGPDjtfZsN();
        if (mediaPeriodHolder.f9057jtfZsNJMlC.f9066jtfZsNJMlC && mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9047RSAaYb) {
            return (renderer instanceof TextRenderer) || (renderer instanceof MetadataRenderer) || renderer.mo8888LdHgwGPDjtfZsNJM() >= mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9296zyhKq();
        }
        return false;
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public final synchronized void m9183MlCixm(InterfaceC0494cl interfaceC0494cl, long j) {
        long jMo8075EcrQTnpuWeUzy = this.f8944xb13f1487.mo8075EcrQTnpuWeUzy() + j;
        boolean z = false;
        while (!((Boolean) interfaceC0494cl.get()).booleanValue() && j > 0) {
            try {
                this.f8944xb13f1487.mo8079oBRSAaY();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jMo8075EcrQTnpuWeUzy - this.f8944xb13f1487.mo8075EcrQTnpuWeUzy();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m9184Cixm(MediaPeriod mediaPeriod) {
        if (this.f8964sNJMlCixm.m9322RSAaY(mediaPeriod)) {
            this.f8964sNJMlCixm.m9323zyhKqkFVO(this.f8983jtfZsNJMl);
            m9155LdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m9185xm() {
        for (int i = 0; i < this.f8984hKqkFVOX.length; i++) {
            this.f8950VOXoBRSAa[i].mo8887YbLdHgwGPDjtfZsN();
            this.f8984hKqkFVOX[i].mo8882ixm();
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0179  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0173 A[EDGE_INSN: B:151:0x0173->B:103:0x0173 BREAK  A[LOOP:1: B:95:0x014e->B:102:0x0170], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0170 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m9186ixm() throws ExoPlaybackException {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        PlaybackInfo playbackInfo;
        int i;
        int i2;
        Renderer[] rendererArr;
        PlaybackInfo playbackInfo2;
        long jMo8077ixm = this.f8944xb13f1487.mo8077ixm();
        this.f8940lCixm.mo8135fZsNJMl(2);
        m9133GPDjtfZsNJ();
        int i3 = this.f8951LdHgwGPDjtfZ.f9144oBRSAaY;
        if (i3 == 1 || i3 == 4) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (mediaPeriodHolderM9335ixm == null) {
            m9169hKqkFVO(jMo8077ixm);
            return;
        }
        TraceUtil.m8312zyhKqkFVOX("doSomeWork");
        m9227hKqkFVOX();
        if (mediaPeriodHolderM9335ixm.f9047RSAaYb) {
            this.f8943x30d4d93a = Util.m8364zyhKq(this.f8944xb13f1487.mo8075EcrQTnpuWeUzy());
            mediaPeriodHolderM9335ixm.f9054zyhKqkFVOX.mo10775ixm(this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl - this.f8956eUzyhK, this.f8960OXoBRSAa);
            z = true;
            z2 = true;
            int i4 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.f8984hKqkFVOX;
                if (i4 >= rendererArr2.length) {
                    break;
                }
                Renderer renderer = rendererArr2[i4];
                if (m9117x6428a58a(renderer)) {
                    renderer.mo9460qkFVOXoBRSAaY(this.f8983jtfZsNJMl, this.f8943x30d4d93a);
                    z = z && renderer.mo9418EcrQTnpuWeUzy();
                    boolean z6 = mediaPeriodHolderM9335ixm.f9052ixm[i4] != renderer.mo8883EcrQTnpuWeUz();
                    boolean z7 = z6 || (!z6 && renderer.mo8855DjtfZs()) || renderer.isReady() || renderer.mo9418EcrQTnpuWeUzy();
                    z2 = z2 && z7;
                    if (!z7) {
                        renderer.mo8866RSAaY();
                    }
                }
                i4++;
            }
        } else {
            mediaPeriodHolderM9335ixm.f9054zyhKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
            z = true;
            z2 = true;
        }
        long j2 = mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9068oBRSAaY;
        if (z && mediaPeriodHolderM9335ixm.f9047RSAaYb) {
            if (j2 != -9223372036854775807L) {
                j = -9223372036854775807L;
                if (j2 <= this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl) {
                }
                if (z3 && this.f8942) {
                    this.f8942 = false;
                    m9132sNJMl(false, this.f8951LdHgwGPDjtfZ.f9139zyhKq, false, 5);
                }
                if (!z3 && mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9062lCixm) {
                    m9171xad4fce11(4);
                    m9235ixm();
                } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 2 && m9146xb6ca75cb(z2)) {
                    m9171xad4fce11(3);
                    this.f8966xm = null;
                    if (m9190hKqkFVOXoB()) {
                        m9203Cixm(false, false);
                        this.f8970YbLdHgw.m8940qkFVOXoBRSAaY();
                        m9165npuWeUzy();
                    }
                } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3 && (this.f8941EcrQTnpuW != 0 ? !z2 : !m9206ixm())) {
                    m9203Cixm(m9190hKqkFVOXoB(), false);
                    m9171xad4fce11(2);
                    if (this.f8962Cixm) {
                        m9138EcrQTnpuW();
                        this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                    }
                    m9235ixm();
                }
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 2) {
                    i2 = 0;
                    while (true) {
                        rendererArr = this.f8984hKqkFVOX;
                        if (i2 >= rendererArr.length) {
                            break;
                        }
                        if (!m9117x6428a58a(rendererArr[i2]) && this.f8984hKqkFVOX[i2].mo8883EcrQTnpuWeUz() == mediaPeriodHolderM9335ixm.f9052ixm[i2]) {
                            this.f8984hKqkFVOX[i2].mo8866RSAaY();
                        }
                        i2++;
                    }
                    playbackInfo2 = this.f8951LdHgwGPDjtfZ;
                    if (!playbackInfo2.f9141qkFVOXoBRSAaY || playbackInfo2.f9142OXoBRSAaYbL >= 500000 || !m9224Cixm()) {
                        this.f8939fZsNJMlCixm = j;
                    } else if (this.f8939fZsNJMlCixm == j) {
                        this.f8939fZsNJMlCixm = this.f8944xb13f1487.mo8075EcrQTnpuWeUzy();
                    } else if (this.f8944xb13f1487.mo8075EcrQTnpuWeUzy() - this.f8939fZsNJMlCixm >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                } else {
                    this.f8939fZsNJMlCixm = j;
                }
                if (m9190hKqkFVOXoB() || this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                z5 = !this.f8976JMlC && this.f8955kFVOXoBRSAaY && z4;
                playbackInfo = this.f8951LdHgwGPDjtfZ;
                if (playbackInfo.f9129EcrQTnpuWeU != z5) {
                    this.f8951LdHgwGPDjtfZ = playbackInfo.m9432lCixm(z5);
                }
                this.f8955kFVOXoBRSAaY = false;
                if (!z5 && (i = this.f8951LdHgwGPDjtfZ.f9144oBRSAaY) != 4 && (z4 || i == 2 || (i == 3 && this.f8941EcrQTnpuW != 0))) {
                    m9169hKqkFVO(jMo8077ixm);
                }
                TraceUtil.m8311EcrQTnpuWeUzy();
            }
            j = -9223372036854775807L;
            z3 = true;
            if (z3) {
                this.f8942 = false;
                m9132sNJMl(false, this.f8951LdHgwGPDjtfZ.f9139zyhKq, false, 5);
            }
            if (!z3) {
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 2) {
                    if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                        m9203Cixm(m9190hKqkFVOXoB(), false);
                        m9171xad4fce11(2);
                        if (this.f8962Cixm) {
                            m9138EcrQTnpuW();
                            this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                        }
                        m9235ixm();
                    }
                } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                    m9203Cixm(m9190hKqkFVOXoB(), false);
                    m9171xad4fce11(2);
                    if (this.f8962Cixm) {
                        m9138EcrQTnpuW();
                        this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                    }
                    m9235ixm();
                }
            } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 2) {
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                    m9203Cixm(m9190hKqkFVOXoB(), false);
                    m9171xad4fce11(2);
                    if (this.f8962Cixm) {
                        m9138EcrQTnpuW();
                        this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                    }
                    m9235ixm();
                }
            } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                m9203Cixm(m9190hKqkFVOXoB(), false);
                m9171xad4fce11(2);
                if (this.f8962Cixm) {
                    m9138EcrQTnpuW();
                    this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                }
                m9235ixm();
            }
            if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 2) {
                i2 = 0;
                while (true) {
                    rendererArr = this.f8984hKqkFVOX;
                    if (i2 >= rendererArr.length) {
                        break;
                        break;
                    } else {
                        if (!m9117x6428a58a(rendererArr[i2])) {
                        }
                        i2++;
                    }
                }
                playbackInfo2 = this.f8951LdHgwGPDjtfZ;
                if (!playbackInfo2.f9141qkFVOXoBRSAaY) {
                    this.f8939fZsNJMlCixm = j;
                } else {
                    this.f8939fZsNJMlCixm = j;
                }
            } else {
                this.f8939fZsNJMlCixm = j;
            }
            if (m9190hKqkFVOXoB()) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (this.f8976JMlC) {
            }
            playbackInfo = this.f8951LdHgwGPDjtfZ;
            if (playbackInfo.f9129EcrQTnpuWeU != z5) {
                this.f8951LdHgwGPDjtfZ = playbackInfo.m9432lCixm(z5);
            }
            this.f8955kFVOXoBRSAaY = false;
            if (!z5) {
                m9169hKqkFVO(jMo8077ixm);
            }
            TraceUtil.m8311EcrQTnpuWeUzy();
        }
        j = -9223372036854775807L;
        z3 = false;
        if (z3) {
            this.f8942 = false;
            m9132sNJMl(false, this.f8951LdHgwGPDjtfZ.f9139zyhKq, false, 5);
        }
        if (!z3) {
            if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 2) {
                if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                    m9203Cixm(m9190hKqkFVOXoB(), false);
                    m9171xad4fce11(2);
                    if (this.f8962Cixm) {
                        m9138EcrQTnpuW();
                        this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                    }
                    m9235ixm();
                }
            } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                m9203Cixm(m9190hKqkFVOXoB(), false);
                m9171xad4fce11(2);
                if (this.f8962Cixm) {
                    m9138EcrQTnpuW();
                    this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                }
                m9235ixm();
            }
        } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY != 2) {
            if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
                m9203Cixm(m9190hKqkFVOXoB(), false);
                m9171xad4fce11(2);
                if (this.f8962Cixm) {
                    m9138EcrQTnpuW();
                    this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
                }
                m9235ixm();
            }
        } else if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
            m9203Cixm(m9190hKqkFVOXoB(), false);
            m9171xad4fce11(2);
            if (this.f8962Cixm) {
                m9138EcrQTnpuW();
                this.f8961YbLdHgwGPDjtfZsN.mo8906RSAaYb();
            }
            m9235ixm();
        }
        if (this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 2) {
            i2 = 0;
            while (true) {
                rendererArr = this.f8984hKqkFVOX;
                if (i2 >= rendererArr.length) {
                    break;
                    break;
                } else {
                    if (!m9117x6428a58a(rendererArr[i2])) {
                    }
                    i2++;
                }
            }
            playbackInfo2 = this.f8951LdHgwGPDjtfZ;
            if (!playbackInfo2.f9141qkFVOXoBRSAaY) {
                this.f8939fZsNJMlCixm = j;
            } else {
                this.f8939fZsNJMlCixm = j;
            }
        } else {
            this.f8939fZsNJMlCixm = j;
        }
        if (m9190hKqkFVOXoB()) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.f8976JMlC) {
        }
        playbackInfo = this.f8951LdHgwGPDjtfZ;
        if (playbackInfo.f9129EcrQTnpuWeU != z5) {
            this.f8951LdHgwGPDjtfZ = playbackInfo.m9432lCixm(z5);
        }
        this.f8955kFVOXoBRSAaY = false;
        if (!z5) {
            m9169hKqkFVO(jMo8077ixm);
        }
        TraceUtil.m8311EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public void m9187qkFVOXoBRSAaY(List list, int i, long j, ShuffleOrder shuffleOrder) {
        this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(17, new MediaSourceListUpdateMessage(list, shuffleOrder, i, j)).mo8145zyhKqkFVOX();
    }

    @Override // androidx.media3.exoplayer.MediaSourceList.MediaSourceListInfoRefreshListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo9188ixm() {
        this.f8940lCixm.mo8135fZsNJMl(2);
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(22);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final TnpuWeUzyhK m9189EcrQTnpuWeUz(ExoTrackSelection[] exoTrackSelectionArr) {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = new TnpuWeUzyhK.zyhKqkFVOX();
        boolean z = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Metadata metadata = exoTrackSelection.mo10966RSAaYb(0).f7271YbLdHgwGPDjtfZsN;
                if (metadata == null) {
                    zyhkqkfvox.mo22182zyhKqkFVOX(new Metadata(new Metadata.Entry[0]));
                } else {
                    zyhkqkfvox.mo22182zyhKqkFVOX(metadata);
                    z = true;
                }
            }
        }
        return z ? zyhkqkfvox.m22183YbLdHgwGPDjtfZsN() : TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final boolean m9190hKqkFVOXoB() {
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        return playbackInfo.f9126DjtfZs && playbackInfo.f9139zyhKq == 0;
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public void m9191ZsNJMlCixm() {
        this.f8940lCixm.mo8144oBRSAaY(6).mo8145zyhKqkFVOX();
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9192YbLdHgwG(long j, long j2) {
        if (this.f8946OXoBRS.isEmpty() || this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy.m10936ixm()) {
            return;
        }
        if (this.f8982oBRSAaYb) {
            j--;
            this.f8982oBRSAaYb = false;
        }
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        int iMo7772EcrQTnpuWeUzy = playbackInfo.f9137zyhKqkFVOX.mo7772EcrQTnpuWeUzy(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX);
        int iMin = Math.min(this.f8947AaYbLdH, this.f8946OXoBRS.size());
        PendingMessageInfo pendingMessageInfo = iMin > 0 ? (PendingMessageInfo) this.f8946OXoBRS.get(iMin - 1) : null;
        while (pendingMessageInfo != null) {
            int i = pendingMessageInfo.f8996EcrQTnpuWeUz;
            if (i <= iMo7772EcrQTnpuWeUzy && (i != iMo7772EcrQTnpuWeUzy || pendingMessageInfo.f8994VOXoBRSAa <= j)) {
                break;
            }
            int i2 = iMin - 1;
            pendingMessageInfo = i2 > 0 ? (PendingMessageInfo) this.f8946OXoBRS.get(iMin - 2) : null;
            iMin = i2;
        }
        if (iMin < this.f8946OXoBRS.size()) {
            PendingMessageInfo pendingMessageInfo2 = (PendingMessageInfo) this.f8946OXoBRS.get(iMin);
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f8995RSAaY != null) {
                int i3 = pendingMessageInfo2.f8996EcrQTnpuWeUz;
                if (i3 >= iMo7772EcrQTnpuWeUzy && (i3 != iMo7772EcrQTnpuWeUzy || pendingMessageInfo2.f8994VOXoBRSAa > j)) {
                    break;
                }
                iMin++;
                pendingMessageInfo2 = iMin < this.f8946OXoBRS.size() ? (PendingMessageInfo) this.f8946OXoBRS.get(iMin) : null;
            }
            while (pendingMessageInfo2 != null && pendingMessageInfo2.f8995RSAaY != null && pendingMessageInfo2.f8996EcrQTnpuWeUz == iMo7772EcrQTnpuWeUzy) {
                long j3 = pendingMessageInfo2.f8994VOXoBRSAa;
                if (j3 <= j || j3 > j2) {
                    break;
                }
                try {
                    m9142lCixm(pendingMessageInfo2.f8997hKqkFVOX);
                    if (pendingMessageInfo2.f8997hKqkFVOX.m9442EcrQTnpuWeUzy() || pendingMessageInfo2.f8997hKqkFVOX.m9445fZsNJMl()) {
                        this.f8946OXoBRS.remove(iMin);
                    } else {
                        iMin++;
                    }
                    pendingMessageInfo2 = iMin < this.f8946OXoBRS.size() ? (PendingMessageInfo) this.f8946OXoBRS.get(iMin) : null;
                } catch (Throwable th) {
                    if (pendingMessageInfo2.f8997hKqkFVOX.m9442EcrQTnpuWeUzy() || pendingMessageInfo2.f8997hKqkFVOX.m9445fZsNJMl()) {
                        this.f8946OXoBRS.remove(iMin);
                    }
                    throw th;
                }
            }
            this.f8947AaYbLdH = iMin;
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m9193qkFVOXoB(int i, int i2, ShuffleOrder shuffleOrder) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        m9176OXoBRSAa(this.f8948zyhKq.m9365VOXoBRSAa(i, i2, shuffleOrder), false);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m9194YbLdHgw(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (this.f8964sNJMlCixm.m9322RSAaY(mediaPeriod)) {
            MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
            mediaPeriodHolderM9332qkFVOXoB.m9301zyhKqkFVOX(this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX, this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
            m9147xa7fb02d5(mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9065zyhKqkFVOX, mediaPeriodHolderM9332qkFVOXoB.m9287RSAaYbLdHgwGP(), mediaPeriodHolderM9332qkFVOXoB.m9281EcrQTnpuWeU());
            if (mediaPeriodHolderM9332qkFVOXoB == this.f8964sNJMlCixm.m9335ixm()) {
                m9129yhKqkFVOX(mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy);
                m9212xm();
                PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f9125EcrQTnpuWeUzy;
                long j = mediaPeriodHolderM9332qkFVOXoB.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy;
                this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, j, playbackInfo.f9135ixm, j, false, 5);
            }
            m9155LdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m9195EcrQTnpuWeUzyhK(Timeline timeline, int i, long j) {
        this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(3, new SeekPosition(timeline, i, j)).mo8145zyhKqkFVOX();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo9196zyhKqkFVOX(Renderer renderer) {
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(26);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m9197zyhK() throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        if (mediaPeriodHolderM9324lCixm == null || this.f8964sNJMlCixm.m9335ixm() == mediaPeriodHolderM9324lCixm || mediaPeriodHolderM9324lCixm.f9058qkFVOXoBRSAaY || !m9201sNJMlC()) {
            return;
        }
        m9212xm();
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final void m9198EcrQTnpuWeUzy(long j) {
        for (Renderer renderer : this.f8984hKqkFVOX) {
            if (renderer.mo8883EcrQTnpuWeUz() != null) {
                m9149kFVOXoB(renderer, j);
            }
        }
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m9199npuWeUzy(PlaybackParameters playbackParameters) {
        this.f8940lCixm.mo8135fZsNJMl(16);
        this.f8970YbLdHgw.mo8941oBRSAaY(playbackParameters);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final long m9200qkFVOXoBRSAaY(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z, boolean z2) throws ExoPlaybackException {
        m9235ixm();
        m9203Cixm(false, true);
        if (z2 || this.f8951LdHgwGPDjtfZ.f9144oBRSAaY == 3) {
            m9171xad4fce11(2);
        }
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9335ixm;
        while (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null && !mediaPeriodId.equals(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9065zyhKqkFVOX)) {
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN();
        }
        if (z || mediaPeriodHolderM9335ixm != mediaPeriodHolderM9294YbLdHgwGPDjtfZsN || (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null && mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9284RSAaY(j) < 0)) {
            for (Renderer renderer : this.f8984hKqkFVOX) {
                m9174DjtfZsNJMl(renderer);
            }
            if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null) {
                while (this.f8964sNJMlCixm.m9335ixm() != mediaPeriodHolderM9294YbLdHgwGPDjtfZsN) {
                    this.f8964sNJMlCixm.m9311EcrQTnpuWeUzy();
                }
                this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN);
                mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9291EcrQTnpuWeUz(1000000000000L);
                m9212xm();
            }
        }
        if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null) {
            this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN);
            if (!mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9047RSAaYb) {
                mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.m9305EcrQTnpuWeUzy(j);
            } else if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9059oBRSAaY) {
                j = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9054zyhKqkFVOX.mo10774qkFVOXoB(j);
                mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9054zyhKqkFVOX.mo10775ixm(j - this.f8956eUzyhK, this.f8960OXoBRSAa);
            }
            m9129yhKqkFVOX(j);
            m9155LdHgwGPDjtfZ();
        } else {
            this.f8964sNJMlCixm.m9343jtfZsNJMlC();
            m9129yhKqkFVOX(j);
        }
        m9163eUzyhK(false);
        this.f8940lCixm.mo8143qkFVOXoBRSAaY(2);
        return j;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final boolean m9201sNJMlC() {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9324lCixm.m9281EcrQTnpuWeU();
        int i = 0;
        boolean z = false;
        while (true) {
            Renderer[] rendererArr = this.f8984hKqkFVOX;
            if (i >= rendererArr.length) {
                return !z;
            }
            Renderer renderer = rendererArr[i];
            if (m9117x6428a58a(renderer)) {
                boolean z2 = renderer.mo8883EcrQTnpuWeUz() != mediaPeriodHolderM9324lCixm.f9052ixm[i];
                if (!trackSelectorResultM9281EcrQTnpuWeU.m11548ixm(i) || z2) {
                    if (!renderer.mo8856lCixm()) {
                        renderer.mo8864VOXoBRSAa(m9116RSAaY(trackSelectorResultM9281EcrQTnpuWeU.f11115ixm[i]), mediaPeriodHolderM9324lCixm.f9052ixm[i], mediaPeriodHolderM9324lCixm.m9296zyhKq(), mediaPeriodHolderM9324lCixm.m9288qkFVOXoB(), mediaPeriodHolderM9324lCixm.f9057jtfZsNJMlC.f9065zyhKqkFVOX);
                        if (this.f8976JMlC) {
                            m9178RSAaYbLdHgwGPDjt(false);
                        }
                    } else if (renderer.mo9418EcrQTnpuWeUzy()) {
                        m9174DjtfZsNJMl(renderer);
                    } else {
                        z = true;
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long m9202LdHgwGPDjtfZsNJM(Timeline timeline, Object obj, long j) {
        timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(obj, this.f8953XoBRSAaYbLdHgw).f7796ixm, this.f8965Cixm);
        Timeline.Window window = this.f8965Cixm;
        if (window.f7834jtfZsNJMlC != -9223372036854775807L && window.m7874jtfZsNJMlC()) {
            Timeline.Window window2 = this.f8965Cixm;
            if (window2.f7826lCixm) {
                return Util.m8364zyhKq(window2.m7873zyhKqkFVOX() - this.f8965Cixm.f7834jtfZsNJMlC) - (j + this.f8953XoBRSAaYbLdHgw.m7853EcrQTnpuWeU());
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final void m9203Cixm(boolean z, boolean z2) {
        this.f8962Cixm = z;
        this.f8974MlCixm = (!z || z2) ? -9223372036854775807L : this.f8944xb13f1487.mo8075EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final void m9204fZsNJMlCixm(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j, boolean z) {
        if (!m9223bLdHgwGPDjt(timeline, mediaPeriodId)) {
            PlaybackParameters playbackParameters = mediaPeriodId.m10936ixm() ? PlaybackParameters.f7622RSAaYb : this.f8951LdHgwGPDjtfZ.f9132RSAaYbLdHgwGP;
            if (this.f8970YbLdHgw.mo8931RSAaYb().equals(playbackParameters)) {
                return;
            }
            m9199npuWeUzy(playbackParameters);
            m9148OXoBRS(this.f8951LdHgwGPDjtfZ.f9132RSAaYbLdHgwGP, playbackParameters.f7627zyhKqkFVOX, false, false);
            return;
        }
        timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8953XoBRSAaYbLdHgw).f7796ixm, this.f8965Cixm);
        this.f8961YbLdHgwGPDjtfZsN.mo8909zyhKqkFVOX((MediaItem.LiveConfiguration) Util.m8338lCixm(this.f8965Cixm.f7824fZsNJMl));
        if (j != -9223372036854775807L) {
            this.f8961YbLdHgwGPDjtfZsN.mo8912oBRSAaY(m9202LdHgwGPDjtfZsNJM(timeline, mediaPeriodId.f10408zyhKqkFVOX, j));
            return;
        }
        if (!Util.m8380ixm(!timeline2.m7847zyhKqkFVOX() ? timeline2.m7844zyhKq(timeline2.mo7779puWeUzyhK(mediaPeriodId2.f10408zyhKqkFVOX, this.f8953XoBRSAaYbLdHgw).f7796ixm, this.f8965Cixm).f7831zyhKqkFVOX : null, this.f8965Cixm.f7831zyhKqkFVOX) || z) {
            this.f8961YbLdHgwGPDjtfZsN.mo8912oBRSAaY(-9223372036854775807L);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m9205MlCixm(boolean z) {
        if (this.f8972sNJMlC.f8848zyhKqkFVOX != -9223372036854775807L) {
            if (z || !this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX.equals(this.f8963HgwGPDjtf)) {
                Timeline timeline = this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX;
                this.f8963HgwGPDjtf = timeline;
                this.f8964sNJMlCixm.m9342AaYbLdHgwGPDjtfZ(timeline);
            }
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean m9206ixm() {
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        long j = mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9068oBRSAaY;
        if (mediaPeriodHolderM9335ixm.f9047RSAaYb) {
            return j == -9223372036854775807L || this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl < j || !m9190hKqkFVOXoB();
        }
        return false;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m9207zyhKq(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i) throws Throwable {
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(1);
        MediaSourceList mediaSourceList = this.f8948zyhKq;
        if (i == -1) {
            i = mediaSourceList.m9379OXoBRSAaYbL();
        }
        m9176OXoBRSAa(mediaSourceList.m9376jtfZsNJMlC(i, mediaSourceListUpdateMessage.f8989zyhKqkFVOX, mediaSourceListUpdateMessage.f8986EcrQTnpuWeUzy), false);
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m9208(boolean z) throws ExoPlaybackException {
        this.f8936vIEcrQTnpuWeU = z;
        m9218Cixm();
        if (!this.f8942 || this.f8964sNJMlCixm.m9324lCixm() == this.f8964sNJMlCixm.m9335ixm()) {
            return;
        }
        m9234x9b5a29ab(true);
        m9163eUzyhK(false);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m9209AaYbLdHgwGPDjtfZ(Renderer renderer) {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m9210HgwGPDjtfZsNJMl(Timeline timeline, Timeline timeline2) {
        if (timeline.m7847zyhKqkFVOX() && timeline2.m7847zyhKqkFVOX()) {
            return;
        }
        int size = this.f8946OXoBRS.size() - 1;
        while (size >= 0) {
            Timeline timeline3 = timeline;
            Timeline timeline4 = timeline2;
            if (!m9112LdHgwGPDj((PendingMessageInfo) this.f8946OXoBRS.get(size), timeline3, timeline4, this.f8971zyhK, this.f8945Cixm, this.f8965Cixm, this.f8953XoBRSAaYbLdHgw)) {
                ((PendingMessageInfo) this.f8946OXoBRS.get(size)).f8997hKqkFVOX.m9451YbLdHgwGPDjtfZsN(false);
                this.f8946OXoBRS.remove(size);
            }
            size--;
            timeline = timeline3;
            timeline2 = timeline4;
        }
        Collections.sort(this.f8946OXoBRS);
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final void m9211sNJMlCixm(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.f8972sNJMlC = preloadConfiguration;
        this.f8964sNJMlCixm.m9349VOXoBRSAaYb(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, preloadConfiguration);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m9212xm() throws ExoPlaybackException {
        m9172sNJMlCixm(new boolean[this.f8984hKqkFVOX.length], this.f8964sNJMlCixm.m9324lCixm().m9296zyhKq());
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m9213sNJMlCi(SeekParameters seekParameters) {
        this.f8980Cixm = seekParameters;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m9215OXoBRSAaYbL(PlayerMessage playerMessage) {
        if (playerMessage.m9445fZsNJMl()) {
            return;
        }
        try {
            playerMessage.m9454qkFVOXoBRSAaY().mo8900hKqkFVOX(playerMessage.m9446lCixm(), playerMessage.m9455oBRSAaY());
        } finally {
            playerMessage.m9451YbLdHgwGPDjtfZsN(true);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m9216JMlC(boolean z) {
        for (MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm(); mediaPeriodHolderM9335ixm != null; mediaPeriodHolderM9335ixm = mediaPeriodHolderM9335ixm.m9294YbLdHgwGPDjtfZsN()) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU().f11115ixm) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo10970ixm(z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public final void m9217oBRSAaYbLdHgwGPDj() {
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        boolean z = this.f8957SAaYbLdH || (mediaPeriodHolderM9332qkFVOXoB != null && mediaPeriodHolderM9332qkFVOXoB.f9054zyhKqkFVOX.mo10776ixm());
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        if (z != playbackInfo.f9141qkFVOXoBRSAaY) {
            this.f8951LdHgwGPDjtfZ = playbackInfo.m9429EcrQTnpuWeUzy(z);
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m9218Cixm() {
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        this.f8942 = mediaPeriodHolderM9335ixm != null && mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC.f9064puWeUzyhK && this.f8936vIEcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void m9219DjtfZsNJ(int i) throws ExoPlaybackException {
        this.f8971zyhK = i;
        if (!this.f8964sNJMlCixm.m9319zyhKq(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, i)) {
            m9234x9b5a29ab(true);
        }
        m9163eUzyhK(false);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final MediaPeriodHolder m9220zyhKqkFVOX(MediaPeriodInfo mediaPeriodInfo, long j) {
        return new MediaPeriodHolder(this.f8950VOXoBRSAa, j, this.f8952RSAaY, this.f8979jtfZsNJMlC.mo8920lCixm(), this.f8948zyhKq, mediaPeriodInfo, this.f8973LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Sender
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public synchronized void mo9221oBRSAaY(PlayerMessage playerMessage) {
        if (!this.f8968YbLdHgwG && this.f8949EcrQTnpuWeU.getThread().isAlive()) {
            this.f8940lCixm.mo8141YbLdHgwGPDjtfZsN(14, playerMessage).mo8145zyhKqkFVOX();
            return;
        }
        Log.m8166puWeUzyhK("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        playerMessage.m9451YbLdHgwGPDjtfZsN(false);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final PlaybackInfo m9222VOXoBRSAaYb(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, boolean z, int i) {
        List list;
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult;
        this.f8982oBRSAaYb = (!this.f8982oBRSAaYb && j == this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl && mediaPeriodId.equals(this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy)) ? false : true;
        m9218Cixm();
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        TrackGroupArray trackGroupArray2 = playbackInfo.f9136puWeUzyhK;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f9130lCixm;
        List listM22168AaYbLdHgwGPDjtfZ = playbackInfo.f9128fZsNJMl;
        if (this.f8948zyhKq.m9370ixm()) {
            MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
            TrackGroupArray trackGroupArrayM9287RSAaYbLdHgwGP = mediaPeriodHolderM9335ixm == null ? TrackGroupArray.f10646RSAaYb : mediaPeriodHolderM9335ixm.m9287RSAaYbLdHgwGP();
            TrackSelectorResult trackSelectorResultM9281EcrQTnpuWeU = mediaPeriodHolderM9335ixm == null ? this.f8973LdHgwGPDjtfZsNJM : mediaPeriodHolderM9335ixm.m9281EcrQTnpuWeU();
            TnpuWeUzyhK tnpuWeUzyhKM9189EcrQTnpuWeUz = m9189EcrQTnpuWeUz(trackSelectorResultM9281EcrQTnpuWeU.f11115ixm);
            if (mediaPeriodHolderM9335ixm != null) {
                MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC;
                if (mediaPeriodInfo.f9063ixm != j2) {
                    mediaPeriodHolderM9335ixm.f9057jtfZsNJMlC = mediaPeriodInfo.m9306zyhKqkFVOX(j2);
                }
            }
            m9140();
            trackGroupArray = trackGroupArrayM9287RSAaYbLdHgwGP;
            trackSelectorResult = trackSelectorResultM9281EcrQTnpuWeU;
            list = tnpuWeUzyhKM9189EcrQTnpuWeUz;
        } else {
            if (!mediaPeriodId.equals(this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy)) {
                trackGroupArray2 = TrackGroupArray.f10646RSAaYb;
                trackSelectorResult2 = this.f8973LdHgwGPDjtfZsNJM;
                listM22168AaYbLdHgwGPDjtfZ = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            }
            list = listM22168AaYbLdHgwGPDjtfZ;
            trackGroupArray = trackGroupArray2;
            trackSelectorResult = trackSelectorResult2;
        }
        if (z) {
            this.f8981tfZsNJMlCixm.m9247RSAaYb(i);
        }
        return this.f8951LdHgwGPDjtfZ.m9430RSAaYb(mediaPeriodId, j, j2, j3, m9168ZsNJMlCixm(), trackGroupArray, trackSelectorResult, list);
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final boolean m9223bLdHgwGPDjt(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (!mediaPeriodId.m10936ixm() && !timeline.m7847zyhKqkFVOX()) {
            timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8953XoBRSAaYbLdHgw).f7796ixm, this.f8965Cixm);
            if (this.f8965Cixm.m7874jtfZsNJMlC()) {
                Timeline.Window window = this.f8965Cixm;
                if (window.f7826lCixm && window.f7834jtfZsNJMlC != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean m9224Cixm() {
        MediaPeriodHolder mediaPeriodHolderM9332qkFVOXoB = this.f8964sNJMlCixm.m9332qkFVOXoB();
        return (mediaPeriodHolderM9332qkFVOXoB == null || mediaPeriodHolderM9332qkFVOXoB.m9300OXoBRSAaYbL() || mediaPeriodHolderM9332qkFVOXoB.m9278DjtfZs() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long m9225jtfZsNJMlC() {
        MediaPeriodHolder mediaPeriodHolderM9324lCixm = this.f8964sNJMlCixm.m9324lCixm();
        if (mediaPeriodHolderM9324lCixm == null) {
            return 0L;
        }
        long jM9288qkFVOXoB = mediaPeriodHolderM9324lCixm.m9288qkFVOXoB();
        if (!mediaPeriodHolderM9324lCixm.f9047RSAaYb) {
            return jM9288qkFVOXoB;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f8984hKqkFVOX;
            if (i >= rendererArr.length) {
                return jM9288qkFVOXoB;
            }
            if (m9117x6428a58a(rendererArr[i]) && this.f8984hKqkFVOX[i].mo8883EcrQTnpuWeUz() == mediaPeriodHolderM9324lCixm.f9052ixm[i]) {
                long jMo8888LdHgwGPDjtfZsNJM = this.f8984hKqkFVOX[i].mo8888LdHgwGPDjtfZsNJM();
                if (jMo8888LdHgwGPDjtfZsNJM == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM9288qkFVOXoB = Math.max(jMo8888LdHgwGPDjtfZsNJM, jM9288qkFVOXoB);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m9226tfZsNJMlCixm() {
        this.f8981tfZsNJMlCixm.m9248ixm(this.f8951LdHgwGPDjtfZ);
        if (this.f8981tfZsNJMlCixm.f9001zyhKqkFVOX) {
            this.f8977VOXoBRSAaYb.mo9249zyhKqkFVOX(this.f8981tfZsNJMlCixm);
            this.f8981tfZsNJMlCixm = new PlaybackInfoUpdate(this.f8951LdHgwGPDjtfZ);
        }
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final void m9227hKqkFVOX() {
        MediaPeriodHolder mediaPeriodHolderM9335ixm = this.f8964sNJMlCixm.m9335ixm();
        if (mediaPeriodHolderM9335ixm == null) {
            return;
        }
        long jMo10770EcrQTnpuWeU = mediaPeriodHolderM9335ixm.f9047RSAaYb ? mediaPeriodHolderM9335ixm.f9054zyhKqkFVOX.mo10770EcrQTnpuWeU() : -9223372036854775807L;
        if (jMo10770EcrQTnpuWeU != -9223372036854775807L) {
            if (!mediaPeriodHolderM9335ixm.m9286DjtfZsNJMl()) {
                this.f8964sNJMlCixm.m9320EcrQTnpuWeU(mediaPeriodHolderM9335ixm);
                m9163eUzyhK(false);
                m9155LdHgwGPDjtfZ();
            }
            m9129yhKqkFVOX(jMo10770EcrQTnpuWeU);
            if (jMo10770EcrQTnpuWeU != this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl) {
                PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
                long j = jMo10770EcrQTnpuWeU;
                this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(playbackInfo.f9125EcrQTnpuWeUzy, j, playbackInfo.f9135ixm, j, true, 5);
            }
        } else {
            long jM8933lCixm = this.f8970YbLdHgw.m8933lCixm(mediaPeriodHolderM9335ixm != this.f8964sNJMlCixm.m9324lCixm());
            this.f8983jtfZsNJMl = jM8933lCixm;
            long jM9283VOXoBRSAa = mediaPeriodHolderM9335ixm.m9283VOXoBRSAa(jM8933lCixm);
            m9192YbLdHgwG(this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl, jM9283VOXoBRSAa);
            if (this.f8970YbLdHgw.mo8934sNJMlCixm()) {
                boolean z = !this.f8981tfZsNJMlCixm.f8999RSAaYb;
                PlaybackInfo playbackInfo2 = this.f8951LdHgwGPDjtfZ;
                this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(playbackInfo2.f9125EcrQTnpuWeUzy, jM9283VOXoBRSAa, playbackInfo2.f9135ixm, jM9283VOXoBRSAa, z, 6);
            } else {
                this.f8951LdHgwGPDjtfZ.m9433RSAaYbLdHgwGP(jM9283VOXoBRSAa);
            }
        }
        this.f8951LdHgwGPDjtfZ.f9143zyhKqkFVOX = this.f8964sNJMlCixm.m9332qkFVOXoB().m9280fZsNJMl();
        this.f8951LdHgwGPDjtfZ.f9142OXoBRSAaYbL = m9168ZsNJMlCixm();
        PlaybackInfo playbackInfo3 = this.f8951LdHgwGPDjtfZ;
        if (playbackInfo3.f9126DjtfZs && playbackInfo3.f9144oBRSAaY == 3 && m9223bLdHgwGPDjt(playbackInfo3.f9137zyhKqkFVOX, playbackInfo3.f9125EcrQTnpuWeUzy) && this.f8951LdHgwGPDjtfZ.f9132RSAaYbLdHgwGP.f7627zyhKqkFVOX == 1.0f) {
            float fMo8905EcrQTnpuWeUzy = this.f8961YbLdHgwGPDjtfZsN.mo8905EcrQTnpuWeUzy(m9153VOXoBRSAa(), m9168ZsNJMlCixm());
            if (this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX != fMo8905EcrQTnpuWeUzy) {
                m9199npuWeUzy(this.f8951LdHgwGPDjtfZ.f9132RSAaYbLdHgwGP.m7665EcrQTnpuWeUzy(fMo8905EcrQTnpuWeUzy));
                m9148OXoBRS(this.f8951LdHgwGPDjtfZ.f9132RSAaYbLdHgwGP, this.f8970YbLdHgw.mo8931RSAaYb().f7627zyhKqkFVOX, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final void m9228VOXoBRSAa(boolean z, boolean z2) {
        m9131yhKqkFVOXoB(z || !this.f8937RSAaYbLdHg, false, true, false);
        this.f8981tfZsNJMlCixm.m9246EcrQTnpuWeUzy(z2 ? 1 : 0);
        this.f8979jtfZsNJMlC.mo8918RSAaYb(this.f8959x6428a58a);
        m9171xad4fce11(1);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final void m9229fZsNJMl(final PlayerMessage playerMessage) {
        Looper looperM9448ixm = playerMessage.m9448ixm();
        if (looperM9448ixm.getThread().isAlive()) {
            this.f8944xb13f1487.mo8076RSAaYb(looperM9448ixm, null).mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ
                @Override // java.lang.Runnable
                public final void run() {
                    ExoPlayerImplInternal.m9120puWeUzyhK(this.f11638hKqkFVOX, playerMessage);
                }
            });
        } else {
            Log.m8166puWeUzyhK("TAG", "Trying to send message on a dead thread.");
            playerMessage.m9451YbLdHgwGPDjtfZsN(false);
        }
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m9230OXoBRSAaYbLdHg(boolean z) throws ExoPlaybackException {
        this.f8945Cixm = z;
        if (!this.f8964sNJMlCixm.m9330YbLdHgwGPDjtfZsN(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX, z)) {
            m9234x9b5a29ab(true);
        }
        m9163eUzyhK(false);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m9231oBRSAaYbLdHgwGPD() throws ExoPlaybackException {
        m9181HgwGPDjtf();
        m9234x9b5a29ab(true);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m9232oBRSAaYb() {
        try {
            m9131yhKqkFVOXoB(true, false, true, false);
            m9185xm();
            this.f8979jtfZsNJMlC.mo8916EcrQTnpuWeUzy(this.f8959x6428a58a);
            m9171xad4fce11(1);
            HandlerThread handlerThread = this.f8958ZsNJMlCixm;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.f8968YbLdHgwG = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f8958ZsNJMlCixm;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.f8968YbLdHgwG = true;
                notifyAll();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public void m9233jtfZsNJMl() {
        this.f8940lCixm.mo8144oBRSAaY(29).mo8145zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m9234x9b5a29ab(boolean z) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.f8964sNJMlCixm.m9335ixm().f9057jtfZsNJMlC.f9065zyhKqkFVOX;
        long jM9200qkFVOXoBRSAaY = m9200qkFVOXoBRSAaY(mediaPeriodId, this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl, true, false);
        if (jM9200qkFVOXoBRSAaY != this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl) {
            PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
            this.f8951LdHgwGPDjtfZ = m9222VOXoBRSAaYb(mediaPeriodId, jM9200qkFVOXoBRSAaY, playbackInfo.f9135ixm, playbackInfo.f9127RSAaYb, z, 5);
        }
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final void m9235ixm() {
        this.f8970YbLdHgw.m8937puWeUzyhK();
        for (Renderer renderer : this.f8984hKqkFVOX) {
            if (m9117x6428a58a(renderer)) {
                m9209AaYbLdHgwGPDjtfZ(renderer);
            }
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m9236hKqkFVOX(long j) {
        this.f8969qkFVOXoB = j;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[PHI: r5 r6 r8
  0x00a5: PHI (r5v3 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId) = 
  (r5v2 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId)
  (r5v6 androidx.media3.exoplayer.source.MediaSource$MediaPeriodId)
 binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r6v2 long) = (r6v1 long), (r6v9 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r8v4 long) = (r8v3 long), (r8v9 long) binds: [B:30:0x007b, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec A[PHI: r0
  0x00ec: PHI (r0v10 androidx.media3.common.Timeline) = 
  (r0v9 androidx.media3.common.Timeline)
  (r0v9 androidx.media3.common.Timeline)
  (r0v20 androidx.media3.common.Timeline)
  (r0v20 androidx.media3.common.Timeline)
 binds: [B:36:0x00b2, B:38:0x00b6, B:40:0x00c7, B:42:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m9131yhKqkFVOXoB(boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        boolean z5;
        Timeline timeline;
        MediaSource.MediaPeriodId mediaPeriodId;
        this.f8940lCixm.mo8135fZsNJMl(2);
        this.f8966xm = null;
        m9203Cixm(false, true);
        this.f8970YbLdHgw.m8937puWeUzyhK();
        this.f8983jtfZsNJMl = 1000000000000L;
        Renderer[] rendererArr = this.f8984hKqkFVOX;
        int length = rendererArr.length;
        int i = 0;
        while (true) {
            str = NSeizlmZ.DYycjN;
            if (i >= length) {
                break;
            }
            try {
                m9174DjtfZsNJMl(rendererArr[i]);
            } catch (ExoPlaybackException | RuntimeException e) {
                Log.m8163RSAaYb(str, "Disable failed.", e);
            }
            i++;
        }
        if (z) {
            for (Renderer renderer : this.f8984hKqkFVOX) {
                if (this.f8967EcrQTnpuWeUz.remove(renderer)) {
                    try {
                        renderer.reset();
                    } catch (RuntimeException e2) {
                        Log.m8163RSAaYb(str, "Reset failed.", e2);
                    }
                }
            }
        }
        this.f8941EcrQTnpuW = 0;
        PlaybackInfo playbackInfo = this.f8951LdHgwGPDjtfZ;
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f9125EcrQTnpuWeUzy;
        long jLongValue = playbackInfo.f9131DjtfZsNJMl;
        long j = (this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy.m10936ixm() || m9125Cixm(this.f8951LdHgwGPDjtfZ, this.f8953XoBRSAaYbLdHgw)) ? this.f8951LdHgwGPDjtfZ.f9135ixm : this.f8951LdHgwGPDjtfZ.f9131DjtfZsNJMl;
        if (z2) {
            this.f8938hKqkFVOXoB = null;
            Pair pairM9157zyhKqkFVO = m9157zyhKqkFVO(this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX);
            mediaPeriodId2 = (MediaSource.MediaPeriodId) pairM9157zyhKqkFVO.first;
            jLongValue = ((Long) pairM9157zyhKqkFVO.second).longValue();
            j = -9223372036854775807L;
            z5 = mediaPeriodId2.equals(this.f8951LdHgwGPDjtfZ.f9125EcrQTnpuWeUzy) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.f8964sNJMlCixm.m9343jtfZsNJMlC();
        this.f8957SAaYbLdH = false;
        Timeline timelineM9459zyhKqkFVO = this.f8951LdHgwGPDjtfZ.f9137zyhKqkFVOX;
        if (z3 && (timelineM9459zyhKqkFVO instanceof PlaylistTimeline)) {
            timelineM9459zyhKqkFVO = ((PlaylistTimeline) timelineM9459zyhKqkFVO).m9459zyhKqkFVO(this.f8948zyhKq.m9380zyhKqkFVOX());
            if (mediaPeriodId2.f10405EcrQTnpuWeUzy != -1) {
                timelineM9459zyhKqkFVO.mo7779puWeUzyhK(mediaPeriodId2.f10408zyhKqkFVOX, this.f8953XoBRSAaYbLdHgw);
                if (timelineM9459zyhKqkFVO.m7844zyhKq(this.f8953XoBRSAaYbLdHgw.f7796ixm, this.f8965Cixm).m7874jtfZsNJMlC()) {
                    timeline = timelineM9459zyhKqkFVO;
                    mediaPeriodId = new MediaSource.MediaPeriodId(mediaPeriodId2.f10408zyhKqkFVOX, mediaPeriodId2.f10406RSAaYb);
                } else {
                    timeline = timelineM9459zyhKqkFVO;
                    mediaPeriodId = mediaPeriodId2;
                }
            } else {
                timeline = timelineM9459zyhKqkFVO;
                mediaPeriodId = mediaPeriodId2;
            }
        } else {
            timeline = timelineM9459zyhKqkFVO;
            mediaPeriodId = mediaPeriodId2;
        }
        PlaybackInfo playbackInfo2 = this.f8951LdHgwGPDjtfZ;
        int i2 = playbackInfo2.f9144oBRSAaY;
        ExoPlaybackException exoPlaybackException = z4 ? null : playbackInfo2.f9140jtfZsNJMlC;
        TrackGroupArray trackGroupArray = z5 ? TrackGroupArray.f10646RSAaYb : playbackInfo2.f9136puWeUzyhK;
        TrackSelectorResult trackSelectorResult = z5 ? this.f8973LdHgwGPDjtfZsNJM : playbackInfo2.f9130lCixm;
        List listM22168AaYbLdHgwGPDjtfZ = z5 ? TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ() : playbackInfo2.f9128fZsNJMl;
        PlaybackInfo playbackInfo3 = this.f8951LdHgwGPDjtfZ;
        this.f8951LdHgwGPDjtfZ = new PlaybackInfo(timeline, mediaPeriodId, j3, j2, i2, exoPlaybackException, false, trackGroupArray, trackSelectorResult, listM22168AaYbLdHgwGPDjtfZ, mediaPeriodId, playbackInfo3.f9126DjtfZs, playbackInfo3.f9133qkFVOXoB, playbackInfo3.f9139zyhKq, playbackInfo3.f9132RSAaYbLdHgwGP, j2, 0L, j2, 0L, false);
        if (z3) {
            this.f8964sNJMlCixm.m9326ZsNJMlCixm();
            this.f8948zyhKq.m9382hKqkFVOX();
        }
    }
}
