package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Yi;
import com.dev47apps.obsdroidcam.wGPDjtfZsNJMl;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class ExoPlayerImpl extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TrackSelectorResult f8849EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public SphericalGLSurfaceView f8850vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f8851yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public DecoderCounters f8852RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public PlaybackInfo f8853yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final ListenerSet f8854DjtfZs;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f8855hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public boolean f8856fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final long f8857lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f8858EcrQTnpuW;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ConditionVariable f8859RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f8860;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f8861x30d4d93a;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ExoPlayerImplInternal.PlaybackInfoUpdateListener f8862fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public ShuffleOrder f8863xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean f8864EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public DecoderCounters f8865Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public SeekParameters f8866OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final HandlerWrapper f8867lCixm;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f8868AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Player.Commands f8869zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean f8870EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AudioBecomingNoisyManager f8871VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public Object f8872LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final AudioFocusManager f8873RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f8874XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final WifiLockManager f8875zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public int f8876kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final long f8877lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f8878eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f8879SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public AudioManager f8880ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final long f8881sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Looper f8882DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Format f8883x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f8884OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public MediaMetadata f8885YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final List f8886RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public TextureView f8887Cixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final CopyOnWriteArraySet f8888qkFVOXoB;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public VideoSize f8889HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f8890sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f8891Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public PriorityTaskManager f8892xm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final BandwidthMeter f8893ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Player.Commands f8894ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final FrameMetadataListener f8895EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public SurfaceHolder f8896YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public boolean f8897qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f8898YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final TrackSelector f8899puWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public Size f8900zyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ExoPlayerImplInternal f8901YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public DeviceInfo f8902sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final StreamVolumeManager f8903LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f8904MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Format f8905ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Timeline.Period f8906zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Clock f8907AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Player f8908jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final long f8909xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Renderer[] f8910qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final AnalyticsCollector f8911OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public AudioAttributes f8912JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public int f8913Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public long f8914bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final MediaSource.Factory f8915zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f8916oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public ExoPlayer.PreloadConfiguration f8917VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public MediaMetadata f8918Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final WakeLockManager f8919jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public AudioTrack f8920Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Surface f8921tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public MediaMetadata f8922oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f8923oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public CueGroup f8924jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ComponentListener f8925hKqkFVOX;

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m9089EcrQTnpuWeUzy(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m9090zyhKqkFVOX(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!Util.m8343fZsNJMlCix(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i = Util.f8239zyhKqkFVOX;
                if (i >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static PlayerId m9091zyhKqkFVOX(Context context, ExoPlayerImpl exoPlayerImpl, boolean z, String str) {
            MediaMetricsListener mediaMetricsListenerM9718HgwGPDjtfZsNJMl = MediaMetricsListener.m9718HgwGPDjtfZsNJMl(context);
            if (mediaMetricsListenerM9718HgwGPDjtfZsNJMl == null) {
                Log.m8166puWeUzyhK("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new PlayerId(LogSessionId.LOG_SESSION_ID_NONE, str);
            }
            if (z) {
                exoPlayerImpl.m9072(mediaMetricsListenerM9718HgwGPDjtfZsNJMl);
            }
            return new PlayerId(mediaMetricsListenerM9718HgwGPDjtfZsNJMl.m9729zyhKq(), str);
        }
    }

    public final class ComponentListener implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.VideoSurfaceListener, AudioFocusManager.PlayerControl, AudioBecomingNoisyManager.EventListener, StreamVolumeManager.Listener, ExoPlayer.AudioOffloadListener {
        public ComponentListener() {
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public void onCues(final List list) {
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(list);
                }
            });
        }

        @Override // androidx.media3.exoplayer.metadata.MetadataOutput
        public void onMetadata(final Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.f8922oBRSAaYbLdHgwGPD = exoPlayerImpl.f8922oBRSAaYbLdHgwGPD.m7561zyhKqkFVOX().m7614OXoBRSAa(metadata).m7618Cixm();
            MediaMetadata mediaMetadataM9057NJMlC = ExoPlayerImpl.this.m9057NJMlC();
            if (!mediaMetadataM9057NJMlC.equals(ExoPlayerImpl.this.f8885YbLdHgwGPDjtfZsN)) {
                ExoPlayerImpl.this.f8885YbLdHgwGPDjtfZsN = mediaMetadataM9057NJMlC;
                ExoPlayerImpl.this.f8854DjtfZs.m8153puWeUzyhK(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onMediaMetadataChanged(ExoPlayerImpl.this.f8885YbLdHgwGPDjtfZsN);
                    }
                });
            }
            ExoPlayerImpl.this.f8854DjtfZs.m8153puWeUzyhK(28, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMetadata(metadata);
                }
            });
            ExoPlayerImpl.this.f8854DjtfZs.m8155jtfZsNJMlC();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (ExoPlayerImpl.this.f8855hKqkFVOXoB == z) {
                return;
            }
            ExoPlayerImpl.this.f8855hKqkFVOXoB = z;
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(23, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.m9051x6321fc81(surfaceTexture);
            ExoPlayerImpl.this.m9063sNJMlCixm(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.m9077bLdHgwGPDj(null);
            ExoPlayerImpl.this.m9063sNJMlCixm(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.m9063sNJMlCixm(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public void onVideoSizeChanged(final VideoSize videoSize) {
            ExoPlayerImpl.this.f8889HgwGPDjtf = videoSize;
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(25, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVideoSizeChanged(videoSize);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            ExoPlayerImpl.this.m9063sNJMlCixm(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f8860) {
                ExoPlayerImpl.this.m9077bLdHgwGPDj(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f8860) {
                ExoPlayerImpl.this.m9077bLdHgwGPDj(null);
            }
            ExoPlayerImpl.this.m9063sNJMlCixm(0, 0);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo8951EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9484EcrQTnpuWeUzy(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo8942DjtfZs(Object obj, long j) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9485DjtfZs(obj, j);
            if (ExoPlayerImpl.this.f8872LdHgwGPDjtfZ == obj) {
                ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(26, new Yi());
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo8952RSAaYb(Exception exc) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9487RSAaYb(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo8953fZsNJMl(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f8852RSAaYbLdHg = decoderCounters;
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9488fZsNJMl(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public void mo8954EcrQTnpuWeU(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.f8905ixm = format;
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9489EcrQTnpuWeU(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo8943lCixm(int i, long j) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9490lCixm(i, j);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void mo9100VOXoBRSAa(Surface surface) {
            ExoPlayerImpl.this.m9077bLdHgwGPDj(surface);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void mo9101RSAaY(final int i, final boolean z) {
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(30, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public void mo8944lCixm(long j, int i) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9493lCixm(j, i);
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
        public void mo8852sNJMlCixm(float f) {
            ExoPlayerImpl.this.m9084qkFVOXoBRS();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public void mo8955DjtfZsNJMl(int i, long j, long j2) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9495DjtfZsNJMl(i, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo8956RSAaYbLdHgwGP(long j) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9496RSAaYbLdHgwGP(j);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo8945qkFVOXoB(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.f8883x6428a58a = format;
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9497qkFVOXoB(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public void mo8957ixm(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9498ixm(decoderCounters);
            ExoPlayerImpl.this.f8905ixm = null;
            ExoPlayerImpl.this.f8852RSAaYbLdHg = null;
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo9102ixm(int i) {
            final DeviceInfo deviceInfoM9037DjtfZsNJ = ExoPlayerImpl.m9037DjtfZsNJ(ExoPlayerImpl.this.f8903LdHgwGPDjtfZsNJM);
            if (deviceInfoM9037DjtfZsNJ.equals(ExoPlayerImpl.this.f8902sNJMlC)) {
                return;
            }
            ExoPlayerImpl.this.f8902sNJMlC = deviceInfoM9037DjtfZsNJ;
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(29, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceInfoChanged(deviceInfoM9037DjtfZsNJ);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
        public /* synthetic */ void mo8983EcrQTnpuWeUz(boolean z) {
            wGPDjtfZsNJMl.m23962zyhKqkFVOX(this, z);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo8958puWeUzyhK(String str, long j, long j2) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9500puWeUzyhK(str, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo8959zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9501zyhKqkFVOX(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo8946YbLdHgwGPDjtfZsN(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f8865Cixm = decoderCounters;
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9502YbLdHgwGPDjtfZsN(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
        public void mo8984LdHgwGPDjtfZsNJM(boolean z) {
            ExoPlayerImpl.this.m9078ZsNJMlCi();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo8947zyhKq(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9503zyhKq(decoderCounters);
            ExoPlayerImpl.this.f8883x6428a58a = null;
            ExoPlayerImpl.this.f8865Cixm = null;
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
        public void mo8853AaYbLdHgwGPDjtfZ(int i) {
            ExoPlayerImpl.this.m9079oBRSAaYbLdHgw(ExoPlayerImpl.this.mo7491YbLdHgwGPDjtfZsN(), i, ExoPlayerImpl.m9012npuWeUzy(i));
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo8948jtfZsNJMlC(String str, long j, long j2) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9504jtfZsNJMlC(str, j, j2);
        }

        @Override // androidx.media3.exoplayer.AudioBecomingNoisyManager.EventListener
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public void mo8833xm() {
            ExoPlayerImpl.this.m9079oBRSAaYbLdHgw(false, -1, 3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo8960qkFVOXoBRSAaY(String str) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9505qkFVOXoBRSAaY(str);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public void mo8949OXoBRSAaYbL(Exception exc) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9506OXoBRSAaYbL(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo8961zyhKqkFVOX(Exception exc) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9507zyhKqkFVOX(exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo8950oBRSAaY(String str) {
            ExoPlayerImpl.this.f8911OXoBRSAaYbL.mo9508oBRSAaY(str);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public void mo9103hKqkFVOX(Surface surface) {
            ExoPlayerImpl.this.m9077bLdHgwGPDj(null);
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public void onCues(final CueGroup cueGroup) {
            ExoPlayerImpl.this.f8924jtfZsNJMl = cueGroup;
            ExoPlayerImpl.this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(cueGroup);
                }
            });
        }
    }

    public static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public VideoFrameMetadataListener f8927VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public CameraMotionListener f8928RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public CameraMotionListener f8929EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public VideoFrameMetadataListener f8930hKqkFVOX;

        private FrameMetadataListener() {
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo9104RSAaYb() {
            CameraMotionListener cameraMotionListener = this.f8928RSAaY;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo9104RSAaYb();
            }
            CameraMotionListener cameraMotionListener2 = this.f8929EcrQTnpuWeUz;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo9104RSAaYb();
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo9105zyhKqkFVOX(long j, float[] fArr) {
            CameraMotionListener cameraMotionListener = this.f8928RSAaY;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo9105zyhKqkFVOX(j, fArr);
            }
            CameraMotionListener cameraMotionListener2 = this.f8929EcrQTnpuWeUz;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo9105zyhKqkFVOX(j, fArr);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo9106oBRSAaY(long j, long j2, Format format, MediaFormat mediaFormat) {
            long j3;
            long j4;
            Format format2;
            MediaFormat mediaFormat2;
            VideoFrameMetadataListener videoFrameMetadataListener = this.f8927VOXoBRSAa;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.mo9106oBRSAaY(j, j2, format, mediaFormat);
                mediaFormat2 = mediaFormat;
                format2 = format;
                j4 = j2;
                j3 = j;
            } else {
                j3 = j;
                j4 = j2;
                format2 = format;
                mediaFormat2 = mediaFormat;
            }
            VideoFrameMetadataListener videoFrameMetadataListener2 = this.f8930hKqkFVOX;
            if (videoFrameMetadataListener2 != null) {
                videoFrameMetadataListener2.mo9106oBRSAaY(j3, j4, format2, mediaFormat2);
            }
        }

        @Override // androidx.media3.exoplayer.PlayerMessage.Target
        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
        public void mo8900hKqkFVOX(int i, Object obj) {
            if (i == 7) {
                this.f8930hKqkFVOX = (VideoFrameMetadataListener) obj;
                return;
            }
            if (i == 8) {
                this.f8929EcrQTnpuWeUz = (CameraMotionListener) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f8927VOXoBRSAa = null;
                this.f8928RSAaY = null;
            } else {
                this.f8927VOXoBRSAa = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f8928RSAaY = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    public static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MediaSource f8931EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Timeline f8932ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Object f8933zyhKqkFVOX;

        public MediaSourceHolderSnapshot(Object obj, MaskingMediaSource maskingMediaSource) {
            this.f8933zyhKqkFVOX = obj;
            this.f8931EcrQTnpuWeUzy = maskingMediaSource;
            this.f8932ixm = maskingMediaSource.m10922lCixm();
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Timeline mo9107EcrQTnpuWeUzy() {
            return this.f8932ixm;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m9108ixm(Timeline timeline) {
            this.f8932ixm = timeline;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object mo9109zyhKqkFVOX() {
            return this.f8933zyhKqkFVOX;
        }
    }

    public final class NoSuitableOutputPlaybackSuppressionAudioDeviceCallback extends AudioDeviceCallback {
        public NoSuitableOutputPlaybackSuppressionAudioDeviceCallback() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.m9060fZsNJMlCixm() && ExoPlayerImpl.this.f8853yhKqkFVOXoB.f9139zyhKq == 3) {
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.m9056YbLdHgwGPDjtf(exoPlayerImpl.f8853yhKqkFVOXoB.f9126DjtfZs, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.m9060fZsNJMlCixm()) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.m9056YbLdHgwGPDjtf(exoPlayerImpl.f8853yhKqkFVOXoB.f9126DjtfZs, 1, 3);
        }
    }

    static {
        MediaLibraryInfo.m7558zyhKqkFVOX("media3.exoplayer");
    }

    public ExoPlayerImpl(ExoPlayer.Builder builder, Player player) {
        ConditionVariable conditionVariable = new ConditionVariable();
        this.f8859RSAaYb = conditionVariable;
        try {
            Log.m8168jtfZsNJMlC("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + Util.f8245oBRSAaY + "]");
            Context applicationContext = builder.f8834zyhKqkFVOX.getApplicationContext();
            this.f8916oBRSAaY = applicationContext;
            AnalyticsCollector analyticsCollector = (AnalyticsCollector) builder.f8818lCixm.apply(builder.f8812EcrQTnpuWeUzy);
            this.f8911OXoBRSAaYbL = analyticsCollector;
            this.f8923oBRSAaYb = builder.f8835YbLdHgwGPDjtfZsN;
            this.f8892xm = builder.f8813DjtfZs;
            this.f8912JMlC = builder.f8828qkFVOXoB;
            this.f8904MlCixm = builder.f8826DjtfZsNJMl;
            this.f8879SAaYbLdH = builder.f8830ixm;
            this.f8855hKqkFVOXoB = builder.f8843zyhKqkFVOX;
            this.f8857lCixm = builder.f8821RSAaY;
            ComponentListener componentListener = new ComponentListener();
            this.f8925hKqkFVOX = componentListener;
            FrameMetadataListener frameMetadataListener = new FrameMetadataListener();
            this.f8895EcrQTnpuWeUz = frameMetadataListener;
            Handler handler = new Handler(builder.f8816fZsNJMl);
            Renderer[] rendererArrMo8968zyhKqkFVOX = ((RenderersFactory) builder.f8815RSAaYb.get()).mo8968zyhKqkFVOX(handler, componentListener, componentListener, componentListener, componentListener);
            this.f8910qkFVOXoBRSAaY = rendererArrMo8968zyhKqkFVOX;
            Assertions.m8065qkFVOXoBRSAaY(rendererArrMo8968zyhKqkFVOX.length > 0);
            TrackSelector trackSelector = (TrackSelector) builder.f8839jtfZsNJMlC.get();
            this.f8899puWeUzyhK = trackSelector;
            this.f8915zyhKqkFVOX = (MediaSource.Factory) builder.f8844oBRSAaY.get();
            BandwidthMeter bandwidthMeter = (BandwidthMeter) builder.f8833puWeUzyhK.get();
            this.f8893ixm = bandwidthMeter;
            this.f8864EcrQTnpuWeU = builder.f8823lCixm;
            this.f8866OXoBRS = builder.f8840xm;
            this.f8877lCixm = builder.f8825sNJMlCixm;
            this.f8909xm = builder.f8838AaYbLdHgwGPDjtfZ;
            this.f8881sNJMlCixm = builder.f8846hKqkFVOX;
            this.f8890sNJMlCixm = builder.f8836LdHgwGPDjtfZsNJM;
            Looper looper = builder.f8816fZsNJMl;
            this.f8882DjtfZsNJMl = looper;
            Clock clock = builder.f8812EcrQTnpuWeUzy;
            this.f8907AaYbLdHgwGPDjtfZ = clock;
            Player player2 = player == null ? this : player;
            this.f8908jtfZsNJMlC = player2;
            boolean z = builder.f8824ZsNJMlCixm;
            this.f8870EcrQTnpuWeU = z;
            this.f8854DjtfZs = new ListenerSet(looper, clock, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò
                @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo8158zyhKqkFVOX(Object obj, FlagSet flagSet) {
                    ((Player.Listener) obj).onEvents(this.f11616zyhKqkFVOX.f8908jtfZsNJMlC, new Player.Events(flagSet));
                }
            });
            this.f8888qkFVOXoB = new CopyOnWriteArraySet();
            this.f8886RSAaYbLdHgwGP = new ArrayList();
            this.f8863xb13f1487 = new ShuffleOrder.DefaultShuffleOrder(0);
            this.f8917VOXoBRSAaYb = ExoPlayer.PreloadConfiguration.f8847EcrQTnpuWeUzy;
            TrackSelectorResult trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[rendererArrMo8968zyhKqkFVOX.length], new ExoTrackSelection[rendererArrMo8968zyhKqkFVOX.length], Tracks.f7947EcrQTnpuWeUzy, null);
            this.f8849EcrQTnpuWeUzy = trackSelectorResult;
            this.f8906zyhKq = new Timeline.Period();
            Player.Commands commandsM7681oBRSAaY = new Player.Commands.Builder().m7679ixm(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).m7678RSAaYb(29, trackSelector.mo11449qkFVOXoBRSAaY()).m7678RSAaYb(23, builder.f8842OXoBRSAaYbL).m7678RSAaYb(25, builder.f8842OXoBRSAaYbL).m7678RSAaYb(33, builder.f8842OXoBRSAaYbL).m7678RSAaYb(26, builder.f8842OXoBRSAaYbL).m7678RSAaYb(34, builder.f8842OXoBRSAaYbL).m7681oBRSAaY();
            this.f8894ixm = commandsM7681oBRSAaY;
            this.f8869zyhKq = new Player.Commands.Builder().m7677EcrQTnpuWeUzy(commandsM7681oBRSAaY).m7680zyhKqkFVOX(4).m7680zyhKqkFVOX(10).m7681oBRSAaY();
            this.f8867lCixm = clock.mo8076RSAaYb(looper, null);
            ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener = new ExoPlayerImplInternal.PlaybackInfoUpdateListener() { // from class: androidx.media3.exoplayer.㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N
                @Override // androidx.media3.exoplayer.ExoPlayerImplInternal.PlaybackInfoUpdateListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo9249zyhKqkFVOX(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
                    ExoPlayerImpl exoPlayerImpl = this.f11669zyhKqkFVOX;
                    exoPlayerImpl.f8867lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f11613hKqkFVOX.m9053xa7fb02d5(playbackInfoUpdate);
                        }
                    });
                }
            };
            this.f8862fZsNJMl = playbackInfoUpdateListener;
            this.f8853yhKqkFVOXoB = PlaybackInfo.m9428YbLdHgwGPDjtfZsN(trackSelectorResult);
            analyticsCollector.mo9491zyhKq(player2, looper);
            int i = Util.f8239zyhKqkFVOX;
            ExoPlayerImplInternal exoPlayerImplInternal = new ExoPlayerImplInternal(rendererArrMo8968zyhKqkFVOX, trackSelector, trackSelectorResult, (LoadControl) builder.f8841qkFVOXoBRSAaY.get(), bandwidthMeter, this.f8891Cixm, this.f8874XoBRSAaYbLdHgw, analyticsCollector, this.f8866OXoBRS, builder.f8832EcrQTnpuWeUz, builder.f8820VOXoBRSAa, this.f8890sNJMlCixm, builder.f8829Cixm, looper, clock, playbackInfoUpdateListener, i < 31 ? new PlayerId(builder.f8819EcrQTnpuWeU) : Api31.m9091zyhKqkFVOX(applicationContext, this, builder.f8845jtfZsNJMlC, builder.f8819EcrQTnpuWeU), builder.f8822zyhKqkFVO, this.f8917VOXoBRSAaYb);
            this.f8901YbLdHgwGPDjtfZsN = exoPlayerImplInternal;
            this.f8858EcrQTnpuW = 1.0f;
            this.f8891Cixm = 0;
            MediaMetadata mediaMetadata = MediaMetadata.f7508XoBRSAaYbLdHgw;
            this.f8885YbLdHgwGPDjtfZsN = mediaMetadata;
            this.f8918Cixm = mediaMetadata;
            this.f8922oBRSAaYbLdHgwGPD = mediaMetadata;
            this.f8913Cixm = -1;
            if (i < 21) {
                this.f8876kFVOXoBRSAaY = m9049GPDjtfZsNJ(0);
            } else {
                this.f8876kFVOXoBRSAaY = Util.m8355eUzyhK(applicationContext);
            }
            this.f8924jtfZsNJMl = CueGroup.f8103ixm;
            this.f8861x30d4d93a = true;
            mo7670Cixm(analyticsCollector);
            bandwidthMeter.mo10580EcrQTnpuWeUzy(new Handler(looper), analyticsCollector);
            m9046GPDjtfZsNJMl(componentListener);
            long j = builder.f8831ixm;
            if (j > 0) {
                exoPlayerImplInternal.m9236hKqkFVOX(j);
            }
            AudioBecomingNoisyManager audioBecomingNoisyManager = new AudioBecomingNoisyManager(builder.f8834zyhKqkFVOX, handler, componentListener);
            this.f8871VOXoBRSAa = audioBecomingNoisyManager;
            audioBecomingNoisyManager.m8832EcrQTnpuWeUzy(builder.f8817EcrQTnpuWeU);
            AudioFocusManager audioFocusManager = new AudioFocusManager(builder.f8834zyhKqkFVOX, handler, componentListener);
            this.f8873RSAaY = audioFocusManager;
            audioFocusManager.m8842qkFVOXoB(builder.f8837zyhKq ? this.f8912JMlC : null);
            if (z && i >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f8880ZsNJMlCixm = audioManager;
                Api23.m9089EcrQTnpuWeUzy(audioManager, new NoSuitableOutputPlaybackSuppressionAudioDeviceCallback(), new Handler(looper));
            }
            if (builder.f8842OXoBRSAaYbL) {
                StreamVolumeManager streamVolumeManager = new StreamVolumeManager(builder.f8834zyhKqkFVOX, handler, componentListener);
                this.f8903LdHgwGPDjtfZsNJM = streamVolumeManager;
                streamVolumeManager.m9475puWeUzyhK(Util.m8325EcrQTnpuW(this.f8912JMlC.f7144ixm));
            } else {
                this.f8903LdHgwGPDjtfZsNJM = null;
            }
            WakeLockManager wakeLockManager = new WakeLockManager(builder.f8834zyhKqkFVOX);
            this.f8919jtfZsNJMlC = wakeLockManager;
            wakeLockManager.m9480zyhKqkFVOX(builder.f8827RSAaYbLdHgwGP != 0);
            WifiLockManager wifiLockManager = new WifiLockManager(builder.f8834zyhKqkFVOX);
            this.f8875zyhKqkFVO = wifiLockManager;
            wifiLockManager.m9483zyhKqkFVOX(builder.f8827RSAaYbLdHgwGP == 2);
            this.f8902sNJMlC = m9037DjtfZsNJ(this.f8903LdHgwGPDjtfZsNJM);
            this.f8889HgwGPDjtf = VideoSize.f7964oBRSAaY;
            this.f8900zyhK = Size.f8214ixm;
            trackSelector.mo11447YbLdHgwGPDjtfZsN(this.f8912JMlC);
            m9055gwGPDjtfZsNJ(1, 10, Integer.valueOf(this.f8876kFVOXoBRSAaY));
            m9055gwGPDjtfZsNJ(2, 10, Integer.valueOf(this.f8876kFVOXoBRSAaY));
            m9055gwGPDjtfZsNJ(1, 3, this.f8912JMlC);
            m9055gwGPDjtfZsNJ(2, 4, Integer.valueOf(this.f8904MlCixm));
            m9055gwGPDjtfZsNJ(2, 5, Integer.valueOf(this.f8879SAaYbLdH));
            m9055gwGPDjtfZsNJ(1, 9, Boolean.valueOf(this.f8855hKqkFVOXoB));
            m9055gwGPDjtfZsNJ(2, 7, frameMetadataListener);
            m9055gwGPDjtfZsNJ(6, 8, frameMetadataListener);
            m9075Cixm(16, Integer.valueOf(this.f8923oBRSAaYb));
            conditionVariable.m8093jtfZsNJMlC();
        } catch (Throwable th) {
            this.f8859RSAaYb.m8093jtfZsNJMlC();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static /* synthetic */ void m9001Cixm(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onLoadingChanged(playbackInfo.f9141qkFVOXoBRSAaY);
        listener.onIsLoadingChanged(playbackInfo.f9141qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    private void m9008xm() {
        this.f8859RSAaYb.m8091ixm();
        if (Thread.currentThread() != m9061xad4fce11().getThread()) {
            String strM8341EcrQTnpuWeU = Util.m8341EcrQTnpuWeU("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), m9061xad4fce11().getThread().getName());
            if (this.f8861x30d4d93a) {
                throw new IllegalStateException(strM8341EcrQTnpuWeU);
            }
            Log.m8164lCixm("ExoPlayerImpl", strM8341EcrQTnpuWeU, this.f8868AaYbLdH ? null : new IllegalStateException());
            this.f8868AaYbLdH = true;
        }
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public static int m9012npuWeUzy(int i) {
        return i == -1 ? 2 : 1;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static /* synthetic */ void m9022YbLdHgwG(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public static long m9035oBRSAaYbLdHgwGPDj(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, period);
        return playbackInfo.f9135ixm == -9223372036854775807L ? playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(period.f7796ixm, window).m7872ixm() : period.m7853EcrQTnpuWeU() + playbackInfo.f9135ixm;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public static DeviceInfo m9037DjtfZsNJ(StreamVolumeManager streamVolumeManager) {
        return new DeviceInfo.Builder(0).m7371qkFVOXoBRSAaY(streamVolumeManager != null ? streamVolumeManager.m9472RSAaYb() : 0).m7370jtfZsNJMlC(streamVolumeManager != null ? streamVolumeManager.m9474ixm() : 0).m7372oBRSAaY();
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        m9008xm();
        return Util.m8357npuWeUzy(m9066hKqkFVOXoB(this.f8853yhKqkFVOXoB));
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        m9008xm();
        if (!mo7481lCixm()) {
            return m7342VOXoBRSAaYb();
        }
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f9125EcrQTnpuWeUzy;
        playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8906zyhKq);
        return Util.m8357npuWeUzy(this.f8906zyhKq.m7860ixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm));
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        m9008xm();
        this.f8873RSAaY.m8839EcrQTnpuWeU(mo7491YbLdHgwGPDjtfZsN(), 1);
        m9068bLdHgwGPD(null);
        this.f8924jtfZsNJMl = new CueGroup(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), this.f8853yhKqkFVOXoB.f9131DjtfZsNJMl);
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void m9046GPDjtfZsNJMl(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.f8888qkFVOXoB.add(audioOffloadListener);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Format mo8977EcrQTnpuWeUzy() {
        m9008xm();
        return this.f8905ixm;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final List m9047sNJMl(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaSourceList.MediaSourceHolder mediaSourceHolder = new MediaSourceList.MediaSourceHolder((MediaSource) list.get(i2), this.f8864EcrQTnpuWeU);
            arrayList.add(mediaSourceHolder);
            this.f8886RSAaYbLdHgwGP.add(i2 + i, new MediaSourceHolderSnapshot(mediaSourceHolder.f9102EcrQTnpuWeUzy, mediaSourceHolder.f9105zyhKqkFVOX));
        }
        this.f8863xb13f1487 = this.f8863xb13f1487.mo11121oBRSAaY(i, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public final PlaybackInfo m9048RSAaYbLdHg(PlaybackInfo playbackInfo, int i, int i2) {
        int iM9052xb6ca75cb = m9052xb6ca75cb(playbackInfo);
        long jM9058vIEcrQTnpuWeUz = m9058vIEcrQTnpuWeUz(playbackInfo);
        Timeline timeline = playbackInfo.f9137zyhKqkFVOX;
        int size = this.f8886RSAaYbLdHgwGP.size();
        this.f8878eUzyhK++;
        m9087ZsNJMlCi(i, i2);
        Timeline timelineM9074sNJMlCi = m9074sNJMlCi();
        PlaybackInfo playbackInfoM9070fZsNJMlCixm = m9070fZsNJMlCixm(playbackInfo, timelineM9074sNJMlCi, m9076bLdHgwGPDjt(timeline, timelineM9074sNJMlCi, iM9052xb6ca75cb, jM9058vIEcrQTnpuWeUz));
        int i3 = playbackInfoM9070fZsNJMlCixm.f9144oBRSAaY;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && iM9052xb6ca75cb >= playbackInfoM9070fZsNJMlCixm.f9137zyhKqkFVOX.mo7774EcrQTnpuWeU()) {
            playbackInfoM9070fZsNJMlCixm = playbackInfoM9070fZsNJMlCixm.m9436puWeUzyhK(4);
        }
        this.f8901YbLdHgwGPDjtfZsN.m9136fZsNJMlCixm(i, i2, this.f8863xb13f1487);
        return playbackInfoM9070fZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final int m9049GPDjtfZsNJ(int i) {
        AudioTrack audioTrack = this.f8920Cixm;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.f8920Cixm.release();
            this.f8920Cixm = null;
        }
        if (this.f8920Cixm == null) {
            this.f8920Cixm = new AudioTrack(3, Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, 4, 2, 2, 0, i);
        }
        return this.f8920Cixm.getAudioSessionId();
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final Pair m9050lCixm(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z, int i, boolean z2, boolean z3) {
        Timeline timeline = playbackInfo2.f9137zyhKqkFVOX;
        Timeline timeline2 = playbackInfo.f9137zyhKqkFVOX;
        if (timeline2.m7847zyhKqkFVOX() && timeline.m7847zyhKqkFVOX()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (timeline2.m7847zyhKqkFVOX() != timeline.m7847zyhKqkFVOX()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(playbackInfo2.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, this.f8906zyhKq).f7796ixm, this.f7156zyhKqkFVOX).f7831zyhKqkFVOX.equals(timeline2.m7844zyhKq(timeline2.mo7779puWeUzyhK(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, this.f8906zyhKq).f7796ixm, this.f7156zyhKqkFVOX).f7831zyhKqkFVOX)) {
            if (z && i == 0 && playbackInfo2.f9125EcrQTnpuWeUzy.f10406RSAaYb < playbackInfo.f9125EcrQTnpuWeUzy.f10406RSAaYb) {
                return new Pair(Boolean.TRUE, 0);
            }
            return (z && i == 1 && z3) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i2));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public int mo7478lCixm() {
        m9008xm();
        if (mo7481lCixm()) {
            return this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.f10405EcrQTnpuWeUzy;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo7479RSAaYb() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9132RSAaYbLdHgwGP;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public long mo7480fZsNJMl() {
        m9008xm();
        return Util.m8357npuWeUzy(this.f8853yhKqkFVOXoB.f9142OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public final void m9051x6321fc81(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m9077bLdHgwGPDj(surface);
        this.f8921tfZsNJMlCixm = surface;
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final int m9052xb6ca75cb(PlaybackInfo playbackInfo) {
        return playbackInfo.f9137zyhKqkFVOX.m7847zyhKqkFVOX() ? this.f8913Cixm : playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, this.f8906zyhKq).f7796ixm;
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final void m9053xa7fb02d5(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        boolean z;
        long jM9065MlCixm;
        int i = this.f8878eUzyhK - playbackInfoUpdate.f9000ixm;
        this.f8878eUzyhK = i;
        boolean z2 = true;
        if (playbackInfoUpdate.f8999RSAaYb) {
            this.f8884OXoBRSAa = playbackInfoUpdate.f9002oBRSAaY;
            this.f8898YbLdHgw = true;
        }
        if (i == 0) {
            Timeline timeline = playbackInfoUpdate.f8998EcrQTnpuWeUzy.f9137zyhKqkFVOX;
            if (!this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7847zyhKqkFVOX() && timeline.m7847zyhKqkFVOX()) {
                this.f8913Cixm = -1;
                this.f8914bLdHgwGPDjtfZs = 0L;
                this.f8851yhKqkFVOX = 0;
            }
            if (!timeline.m7847zyhKqkFVOX()) {
                List listM9458lCixm = ((PlaylistTimeline) timeline).m9458lCixm();
                Assertions.m8065qkFVOXoBRSAaY(listM9458lCixm.size() == this.f8886RSAaYbLdHgwGP.size());
                for (int i2 = 0; i2 < listM9458lCixm.size(); i2++) {
                    ((MediaSourceHolderSnapshot) this.f8886RSAaYbLdHgwGP.get(i2)).m9108ixm((Timeline) listM9458lCixm.get(i2));
                }
            }
            long j = -9223372036854775807L;
            if (this.f8898YbLdHgw) {
                if (playbackInfoUpdate.f8998EcrQTnpuWeUzy.f9125EcrQTnpuWeUzy.equals(this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy) && playbackInfoUpdate.f8998EcrQTnpuWeUzy.f9127RSAaYb == this.f8853yhKqkFVOXoB.f9131DjtfZsNJMl) {
                    z2 = false;
                }
                if (z2) {
                    if (timeline.m7847zyhKqkFVOX() || playbackInfoUpdate.f8998EcrQTnpuWeUzy.f9125EcrQTnpuWeUzy.m10936ixm()) {
                        jM9065MlCixm = playbackInfoUpdate.f8998EcrQTnpuWeUzy.f9127RSAaYb;
                    } else {
                        PlaybackInfo playbackInfo = playbackInfoUpdate.f8998EcrQTnpuWeUzy;
                        jM9065MlCixm = m9065MlCixm(timeline, playbackInfo.f9125EcrQTnpuWeUzy, playbackInfo.f9127RSAaYb);
                    }
                    j = jM9065MlCixm;
                }
                z = z2;
            } else {
                z = false;
            }
            this.f8898YbLdHgw = false;
            m9064EcrQTnpuWeU(playbackInfoUpdate.f8998EcrQTnpuWeUzy, 1, z, this.f8884OXoBRSAa, j, -1, false);
        }
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public void m9054EcrQTnpuWeUzy(List list, boolean z) {
        m9008xm();
        m9059Cixm(list, -1, -9223372036854775807L, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public DecoderCounters mo8978OXoBRS() {
        m9008xm();
        return this.f8852RSAaYbLdHg;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public boolean mo7481lCixm() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.m10936ixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo7482VOXoBRSAa() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9144oBRSAaY;
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final void m9055gwGPDjtfZsNJ(int i, int i2, Object obj) {
        for (Renderer renderer : this.f8910qkFVOXoBRSAaY) {
            if (i == -1 || renderer.mo8861lCixm() == i) {
                m9085OXoBRSAaYbLdHg(renderer).m9452zyhKq(i2).m9447qkFVOXoB(obj).m9443DjtfZs();
            }
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public Format mo8979RSAaY() {
        m9008xm();
        return this.f8883x6428a58a;
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public final void m9056YbLdHgwGPDjtf(boolean z, int i, int i2) {
        this.f8878eUzyhK++;
        PlaybackInfo playbackInfoM9437zyhKqkFVOX = this.f8853yhKqkFVOXoB;
        if (playbackInfoM9437zyhKqkFVOX.f9129EcrQTnpuWeU) {
            playbackInfoM9437zyhKqkFVOX = playbackInfoM9437zyhKqkFVOX.m9437zyhKqkFVOX();
        }
        PlaybackInfo playbackInfoM9441oBRSAaY = playbackInfoM9437zyhKqkFVOX.m9441oBRSAaY(z, i, i2);
        this.f8901YbLdHgwGPDjtfZsN.m9126GPDjtfZsNJMl(z, i, i2);
        m9064EcrQTnpuWeU(playbackInfoM9441oBRSAaY, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public int mo7483XoBRSAaYbLdHgw() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9139zyhKq;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public void mo7667zyhKqkFVO(Player.Listener listener) {
        m9008xm();
        this.f8854DjtfZs.m8150fZsNJMl((Player.Listener) Assertions.m8066oBRSAaY(listener));
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final MediaMetadata m9057NJMlC() {
        Timeline timelineMo7487OXoBRSAa = mo7487OXoBRSAa();
        if (timelineMo7487OXoBRSAa.m7847zyhKqkFVOX()) {
            return this.f8922oBRSAaYbLdHgwGPD;
        }
        return this.f8922oBRSAaYbLdHgwGPD.m7561zyhKqkFVOX().m7611eUzyhK(timelineMo7487OXoBRSAa.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).f7829ixm.f7363oBRSAaY).m7618Cixm();
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final long m9058vIEcrQTnpuWeUz(PlaybackInfo playbackInfo) {
        if (!playbackInfo.f9125EcrQTnpuWeUzy.m10936ixm()) {
            return Util.m8357npuWeUzy(m9066hKqkFVOXoB(playbackInfo));
        }
        playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, this.f8906zyhKq);
        return playbackInfo.f9135ixm == -9223372036854775807L ? playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(m9052xb6ca75cb(playbackInfo), this.f7156zyhKqkFVOX).m7870EcrQTnpuWeUzy() : this.f8906zyhKq.m7857RSAaYbLdHgwGP() + Util.m8357npuWeUzy(playbackInfo.f9135ixm);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public int mo7668eUzyhK() {
        m9008xm();
        return this.f8891Cixm;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public final void m9059Cixm(List list, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        PlaybackInfo playbackInfoM9436puWeUzyhK;
        boolean z2;
        int iMo7780zyhKqkFVOX = i;
        int iM9052xb6ca75cb = m9052xb6ca75cb(this.f8853yhKqkFVOXoB);
        long currentPosition = getCurrentPosition();
        this.f8878eUzyhK++;
        if (!this.f8886RSAaYbLdHgwGP.isEmpty()) {
            m9087ZsNJMlCi(0, this.f8886RSAaYbLdHgwGP.size());
        }
        List listM9047sNJMl = m9047sNJMl(0, list);
        Timeline timelineM9074sNJMlCi = m9074sNJMlCi();
        if (!timelineM9074sNJMlCi.m7847zyhKqkFVOX() && iMo7780zyhKqkFVOX >= timelineM9074sNJMlCi.mo7774EcrQTnpuWeU()) {
            throw new IllegalSeekPositionException(timelineM9074sNJMlCi, iMo7780zyhKqkFVOX, j);
        }
        if (!z) {
            if (iMo7780zyhKqkFVOX == -1) {
                i2 = iM9052xb6ca75cb;
                j2 = currentPosition;
            } else {
                j2 = j;
            }
            PlaybackInfo playbackInfoM9070fZsNJMlCixm = m9070fZsNJMlCixm(this.f8853yhKqkFVOXoB, timelineM9074sNJMlCi, m9069Cixm(timelineM9074sNJMlCi, i2, j2));
            i3 = playbackInfoM9070fZsNJMlCixm.f9144oBRSAaY;
            if (i2 != -1 && i3 != 1) {
                if (!timelineM9074sNJMlCi.m7847zyhKqkFVOX() || i2 >= timelineM9074sNJMlCi.mo7774EcrQTnpuWeU()) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
            }
            playbackInfoM9436puWeUzyhK = playbackInfoM9070fZsNJMlCixm.m9436puWeUzyhK(i3);
            this.f8901YbLdHgwGPDjtfZsN.m9187qkFVOXoBRSAaY(listM9047sNJMl, i2, Util.m8364zyhKq(j2), this.f8863xb13f1487);
            if (!this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX.equals(playbackInfoM9436puWeUzyhK.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX) || this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
                z2 = false;
            } else {
                z2 = true;
            }
            m9064EcrQTnpuWeU(playbackInfoM9436puWeUzyhK, 0, z2, 4, m9066hKqkFVOXoB(playbackInfoM9436puWeUzyhK), -1, false);
        }
        iMo7780zyhKqkFVOX = timelineM9074sNJMlCi.mo7780zyhKqkFVOX(this.f8874XoBRSAaYbLdHgw);
        j2 = -9223372036854775807L;
        i2 = iMo7780zyhKqkFVOX;
        PlaybackInfo playbackInfoM9070fZsNJMlCixm2 = m9070fZsNJMlCixm(this.f8853yhKqkFVOXoB, timelineM9074sNJMlCi, m9069Cixm(timelineM9074sNJMlCi, i2, j2));
        i3 = playbackInfoM9070fZsNJMlCixm2.f9144oBRSAaY;
        if (i2 != -1) {
            if (timelineM9074sNJMlCi.m7847zyhKqkFVOX()) {
                i3 = 4;
            } else {
                i3 = 4;
            }
        }
        playbackInfoM9436puWeUzyhK = playbackInfoM9070fZsNJMlCixm2.m9436puWeUzyhK(i3);
        this.f8901YbLdHgwGPDjtfZsN.m9187qkFVOXoBRSAaY(listM9047sNJMl, i2, Util.m8364zyhKq(j2), this.f8863xb13f1487);
        if (this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX.equals(playbackInfoM9436puWeUzyhK.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX)) {
            z2 = false;
        } else {
            z2 = false;
        }
        m9064EcrQTnpuWeU(playbackInfoM9436puWeUzyhK, 0, z2, 4, m9066hKqkFVOXoB(playbackInfoM9436puWeUzyhK), -1, false);
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final boolean m9060fZsNJMlCixm() {
        AudioManager audioManager = this.f8880ZsNJMlCixm;
        if (audioManager == null || Util.f8239zyhKqkFVOX < 23) {
            return true;
        }
        return Api23.m9090zyhKqkFVOX(this.f8916oBRSAaY, audioManager.getDevices(2));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public int mo7485ZsNJMlCixm() {
        m9008xm();
        int iM9052xb6ca75cb = m9052xb6ca75cb(this.f8853yhKqkFVOXoB);
        if (iM9052xb6ca75cb == -1) {
            return 0;
        }
        return iM9052xb6ca75cb;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public Looper m9061xad4fce11() {
        return this.f8882DjtfZsNJMl;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public long mo7486sNJMlCixm() {
        m9008xm();
        return m9058vIEcrQTnpuWeUz(this.f8853yhKqkFVOXoB);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo7669DjtfZsNJMl(int i, int i2) {
        m9008xm();
        Assertions.m8063zyhKqkFVOX(i >= 0 && i2 >= i);
        int size = this.f8886RSAaYbLdHgwGP.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        PlaybackInfo playbackInfoM9048RSAaYbLdHg = m9048RSAaYbLdHg(this.f8853yhKqkFVOXoB, i, iMin);
        m9064EcrQTnpuWeU(playbackInfoM9048RSAaYbLdHg, 0, !playbackInfoM9048RSAaYbLdHg.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX.equals(this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX), 4, m9066hKqkFVOXoB(playbackInfoM9048RSAaYbLdHg), -1, false);
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public long m9062xb182ba07() {
        m9008xm();
        if (this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            return this.f8914bLdHgwGPDjtfZs;
        }
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        if (playbackInfo.f9138YbLdHgwGPDjtfZsN.f10406RSAaYb != playbackInfo.f9125EcrQTnpuWeUzy.f10406RSAaYb) {
            return playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(mo7485ZsNJMlCixm(), this.f7156zyhKqkFVOX).m7871RSAaYb();
        }
        long j = playbackInfo.f9143zyhKqkFVOX;
        if (this.f8853yhKqkFVOXoB.f9138YbLdHgwGPDjtfZsN.m10936ixm()) {
            PlaybackInfo playbackInfo2 = this.f8853yhKqkFVOXoB;
            Timeline.Period periodMo7779puWeUzyhK = playbackInfo2.f9137zyhKqkFVOX.mo7779puWeUzyhK(playbackInfo2.f9138YbLdHgwGPDjtfZsN.f10408zyhKqkFVOX, this.f8906zyhKq);
            long jM7866qkFVOXoBRSAaY = periodMo7779puWeUzyhK.m7866qkFVOXoBRSAaY(this.f8853yhKqkFVOXoB.f9138YbLdHgwGPDjtfZsN.f10405EcrQTnpuWeUzy);
            j = jM7866qkFVOXoBRSAaY == Long.MIN_VALUE ? periodMo7779puWeUzyhK.f7795RSAaYb : jM7866qkFVOXoBRSAaY;
        }
        PlaybackInfo playbackInfo3 = this.f8853yhKqkFVOXoB;
        return Util.m8357npuWeUzy(m9065MlCixm(playbackInfo3.f9137zyhKqkFVOX, playbackInfo3.f9138YbLdHgwGPDjtfZsN, j));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public Timeline mo7487OXoBRSAa() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final void m9063sNJMlCixm(final int i, final int i2) {
        if (i == this.f8900zyhK.m8280EcrQTnpuWeUzy() && i2 == this.f8900zyhK.m8281zyhKqkFVOX()) {
            return;
        }
        this.f8900zyhK = new Size(i, i2);
        this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(24, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        m9055gwGPDjtfZsNJ(2, 14, new Size(i, i2));
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public final void m9064EcrQTnpuWeU(final PlaybackInfo playbackInfo, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        PlaybackInfo playbackInfo2 = this.f8853yhKqkFVOXoB;
        this.f8853yhKqkFVOXoB = playbackInfo;
        boolean zEquals = playbackInfo2.f9137zyhKqkFVOX.equals(playbackInfo.f9137zyhKqkFVOX);
        Pair pairM9050lCixm = m9050lCixm(playbackInfo, playbackInfo2, z, i2, !zEquals, z2);
        boolean zBooleanValue = ((Boolean) pairM9050lCixm.first).booleanValue();
        final int iIntValue = ((Integer) pairM9050lCixm.second).intValue();
        final MediaItem mediaItem = null;
        if (zBooleanValue) {
            if (!playbackInfo.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
                mediaItem = playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX, this.f8906zyhKq).f7796ixm, this.f7156zyhKqkFVOX).f7829ixm;
            }
            this.f8922oBRSAaYbLdHgwGPD = MediaMetadata.f7508XoBRSAaYbLdHgw;
        }
        if (zBooleanValue || !playbackInfo2.f9128fZsNJMl.equals(playbackInfo.f9128fZsNJMl)) {
            this.f8922oBRSAaYbLdHgwGPD = this.f8922oBRSAaYbLdHgwGPD.m7561zyhKqkFVOX().m7622YbLdHgw(playbackInfo.f9128fZsNJMl).m7618Cixm();
        }
        MediaMetadata mediaMetadataM9057NJMlC = m9057NJMlC();
        boolean zEquals2 = mediaMetadataM9057NJMlC.equals(this.f8885YbLdHgwGPDjtfZsN);
        this.f8885YbLdHgwGPDjtfZsN = mediaMetadataM9057NJMlC;
        boolean z3 = playbackInfo2.f9126DjtfZs != playbackInfo.f9126DjtfZs;
        boolean z4 = playbackInfo2.f9144oBRSAaY != playbackInfo.f9144oBRSAaY;
        if (z4 || z3) {
            m9078ZsNJMlCi();
        }
        boolean z5 = playbackInfo2.f9141qkFVOXoBRSAaY;
        boolean z6 = playbackInfo.f9141qkFVOXoBRSAaY;
        boolean z7 = z5 != z6;
        if (z7) {
            m9083hKqkFVOX(z6);
        }
        if (!zEquals) {
            this.f8854DjtfZs.m8153puWeUzyhK(0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    listener.onTimelineChanged(playbackInfo.f9137zyhKqkFVOX, i);
                }
            });
        }
        if (z) {
            final Player.PositionInfo positionInfoM9088ixm = m9088ixm(i2, playbackInfo2, i3);
            final Player.PositionInfo positionInfoM9081VOXoBRSAa = m9081VOXoBRSAa(j);
            this.f8854DjtfZs.m8153puWeUzyhK(11, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m9022YbLdHgwG(i2, positionInfoM9088ixm, positionInfoM9081VOXoBRSAa, (Player.Listener) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f8854DjtfZs.m8153puWeUzyhK(1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.f9140jtfZsNJMlC != playbackInfo.f9140jtfZsNJMlC) {
            this.f8854DjtfZs.m8153puWeUzyhK(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlayerErrorChanged(playbackInfo.f9140jtfZsNJMlC);
                }
            });
            if (playbackInfo.f9140jtfZsNJMlC != null) {
                this.f8854DjtfZs.m8153puWeUzyhK(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onPlayerError(playbackInfo.f9140jtfZsNJMlC);
                    }
                });
            }
        }
        TrackSelectorResult trackSelectorResult = playbackInfo2.f9130lCixm;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f9130lCixm;
        if (trackSelectorResult != trackSelectorResult2) {
            this.f8899puWeUzyhK.mo11529puWeUzyhK(trackSelectorResult2.f11117oBRSAaY);
            this.f8854DjtfZs.m8153puWeUzyhK(2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTracksChanged(playbackInfo.f9130lCixm.f11114RSAaYb);
                }
            });
        }
        if (!zEquals2) {
            final MediaMetadata mediaMetadata = this.f8885YbLdHgwGPDjtfZsN;
            this.f8854DjtfZs.m8153puWeUzyhK(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (z7) {
            this.f8854DjtfZs.m8153puWeUzyhK(3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m9001Cixm(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z4 || z3) {
            this.f8854DjtfZs.m8153puWeUzyhK(-1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    PlaybackInfo playbackInfo3 = playbackInfo;
                    ((Player.Listener) obj).onPlayerStateChanged(playbackInfo3.f9126DjtfZs, playbackInfo3.f9144oBRSAaY);
                }
            });
        }
        if (z4) {
            this.f8854DjtfZs.m8153puWeUzyhK(4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackStateChanged(playbackInfo.f9144oBRSAaY);
                }
            });
        }
        if (z3 || playbackInfo2.f9133qkFVOXoB != playbackInfo.f9133qkFVOXoB) {
            this.f8854DjtfZs.m8153puWeUzyhK(5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    PlaybackInfo playbackInfo3 = playbackInfo;
                    ((Player.Listener) obj).onPlayWhenReadyChanged(playbackInfo3.f9126DjtfZs, playbackInfo3.f9133qkFVOXoB);
                }
            });
        }
        if (playbackInfo2.f9139zyhKq != playbackInfo.f9139zyhKq) {
            this.f8854DjtfZs.m8153puWeUzyhK(6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackSuppressionReasonChanged(playbackInfo.f9139zyhKq);
                }
            });
        }
        if (playbackInfo2.m9438zyhKq() != playbackInfo.m9438zyhKq()) {
            this.f8854DjtfZs.m8153puWeUzyhK(7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onIsPlayingChanged(playbackInfo.m9438zyhKq());
                }
            });
        }
        if (!playbackInfo2.f9132RSAaYbLdHgwGP.equals(playbackInfo.f9132RSAaYbLdHgwGP)) {
            this.f8854DjtfZs.m8153puWeUzyhK(12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackParametersChanged(playbackInfo.f9132RSAaYbLdHgwGP);
                }
            });
        }
        m9082hKqkFVOXo();
        this.f8854DjtfZs.m8155jtfZsNJMlC();
        if (playbackInfo2.f9129EcrQTnpuWeU != playbackInfo.f9129EcrQTnpuWeU) {
            Iterator it = this.f8888qkFVOXoB.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.AudioOffloadListener) it.next()).mo8984LdHgwGPDjtfZsNJM(playbackInfo.f9129EcrQTnpuWeU);
            }
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public VideoSize mo7488RSAaYbLdHgwGP() {
        m9008xm();
        return this.f8889HgwGPDjtf;
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public final long m9065MlCixm(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j) {
        timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8906zyhKq);
        return j + this.f8906zyhKq.m7853EcrQTnpuWeU();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public void mo7670Cixm(Player.Listener listener) {
        this.f8854DjtfZs.m8152ixm((Player.Listener) Assertions.m8066oBRSAaY(listener));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo7489ixm() {
        m9008xm();
        m9071vIEcr();
        m9077bLdHgwGPDj(null);
        m9063sNJMlCixm(0, 0);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8980ixm() {
        AudioTrack audioTrack;
        Log.m8168jtfZsNJMlC("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + Util.f8245oBRSAaY + "] [" + MediaLibraryInfo.m7557EcrQTnpuWeUzy() + "]");
        m9008xm();
        if (Util.f8239zyhKqkFVOX < 21 && (audioTrack = this.f8920Cixm) != null) {
            audioTrack.release();
            this.f8920Cixm = null;
        }
        this.f8871VOXoBRSAa.m8832EcrQTnpuWeUzy(false);
        StreamVolumeManager streamVolumeManager = this.f8903LdHgwGPDjtfZsNJM;
        if (streamVolumeManager != null) {
            streamVolumeManager.m9476qkFVOXoBRSAaY();
        }
        this.f8919jtfZsNJMlC.m9478EcrQTnpuWeUzy(false);
        this.f8875zyhKqkFVO.m9481EcrQTnpuWeUzy(false);
        this.f8873RSAaY.m8840lCixm();
        if (!this.f8901YbLdHgwGPDjtfZsN.m9150AaYbLdH()) {
            this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlayerError(ExoPlaybackException.m8973jtfZsNJMlC(new ExoTimeoutException(1), 1003));
                }
            });
        }
        this.f8854DjtfZs.m8151lCixm();
        this.f8867lCixm.mo8133DjtfZs(null);
        this.f8893ixm.mo10581zyhKqkFVOX(this.f8911OXoBRSAaYbL);
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        if (playbackInfo.f9129EcrQTnpuWeU) {
            this.f8853yhKqkFVOXoB = playbackInfo.m9437zyhKqkFVOX();
        }
        PlaybackInfo playbackInfoM9436puWeUzyhK = this.f8853yhKqkFVOXoB.m9436puWeUzyhK(1);
        this.f8853yhKqkFVOXoB = playbackInfoM9436puWeUzyhK;
        PlaybackInfo playbackInfoM9435ixm = playbackInfoM9436puWeUzyhK.m9435ixm(playbackInfoM9436puWeUzyhK.f9125EcrQTnpuWeUzy);
        this.f8853yhKqkFVOXoB = playbackInfoM9435ixm;
        playbackInfoM9435ixm.f9143zyhKqkFVOX = playbackInfoM9435ixm.f9131DjtfZsNJMl;
        this.f8853yhKqkFVOXoB.f9142OXoBRSAaYbL = 0L;
        this.f8911OXoBRSAaYbL.mo9499ixm();
        this.f8899puWeUzyhK.mo11440lCixm();
        m9071vIEcr();
        Surface surface = this.f8921tfZsNJMlCixm;
        if (surface != null) {
            surface.release();
            this.f8921tfZsNJMlCixm = null;
        }
        if (this.f8897qkFVOXoB) {
            ((PriorityTaskManager) Assertions.m8066oBRSAaY(this.f8892xm)).m7686RSAaYb(this.f8923oBRSAaYb);
            this.f8897qkFVOXoB = false;
        }
        this.f8924jtfZsNJMl = CueGroup.f8103ixm;
        this.f8856fZsNJMlCixm = true;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo8981EcrQTnpuWeUz(MediaSource mediaSource) {
        m9008xm();
        m9086gwGPDjtfZ(Collections.singletonList(mediaSource));
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final long m9066hKqkFVOXoB(PlaybackInfo playbackInfo) {
        if (playbackInfo.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            return Util.m8364zyhKq(this.f8914bLdHgwGPDjtfZs);
        }
        long jM9434qkFVOXoB = playbackInfo.f9129EcrQTnpuWeU ? playbackInfo.m9434qkFVOXoB() : playbackInfo.f9131DjtfZsNJMl;
        return playbackInfo.f9125EcrQTnpuWeUzy.m10936ixm() ? jM9434qkFVOXoB : m9065MlCixm(playbackInfo.f9137zyhKqkFVOX, playbackInfo.f9125EcrQTnpuWeUzy, jM9434qkFVOXoB);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ExoPlaybackException mo7484lCixm() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9140jtfZsNJMlC;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public boolean mo7671YbLdHgw() {
        m9008xm();
        return this.f8874XoBRSAaYbLdHgw;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo7490puWeUzyhK(Surface surface) {
        m9008xm();
        m9071vIEcr();
        m9077bLdHgwGPDj(surface);
        int i = surface == null ? 0 : -1;
        m9063sNJMlCixm(i, i);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public DecoderCounters mo8982zyhKqkFVOX() {
        m9008xm();
        return this.f8865Cixm;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo7491YbLdHgwGPDjtfZsN() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9126DjtfZs;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public Tracks mo7492LdHgwGPDjtfZsNJM() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9130lCixm.f11114RSAaYb;
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public final void m9068bLdHgwGPD(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        PlaybackInfo playbackInfoM9435ixm = playbackInfo.m9435ixm(playbackInfo.f9125EcrQTnpuWeUzy);
        playbackInfoM9435ixm.f9143zyhKqkFVOX = playbackInfoM9435ixm.f9131DjtfZsNJMl;
        playbackInfoM9435ixm.f9142OXoBRSAaYbL = 0L;
        PlaybackInfo playbackInfoM9436puWeUzyhK = playbackInfoM9435ixm.m9436puWeUzyhK(1);
        if (exoPlaybackException != null) {
            playbackInfoM9436puWeUzyhK = playbackInfoM9436puWeUzyhK.m9439jtfZsNJMlC(exoPlaybackException);
        }
        this.f8878eUzyhK++;
        this.f8901YbLdHgwGPDjtfZsN.m9191ZsNJMlCixm();
        m9064EcrQTnpuWeU(playbackInfoM9436puWeUzyhK, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final Pair m9069Cixm(Timeline timeline, int i, long j) {
        if (timeline.m7847zyhKqkFVOX()) {
            this.f8913Cixm = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f8914bLdHgwGPDjtfZs = j;
            this.f8851yhKqkFVOX = 0;
            return null;
        }
        if (i == -1 || i >= timeline.mo7774EcrQTnpuWeU()) {
            i = timeline.mo7780zyhKqkFVOX(this.f8874XoBRSAaYbLdHgw);
            j = timeline.m7844zyhKq(i, this.f7156zyhKqkFVOX).m7870EcrQTnpuWeUzy();
        }
        return timeline.m7842fZsNJMl(this.f7156zyhKqkFVOX, this.f8906zyhKq, i, Util.m8364zyhKq(j));
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final PlaybackInfo m9070fZsNJMlCixm(PlaybackInfo playbackInfo, Timeline timeline, Pair pair) {
        Assertions.m8063zyhKqkFVOX(timeline.m7847zyhKqkFVOX() || pair != null);
        Timeline timeline2 = playbackInfo.f9137zyhKqkFVOX;
        long jM9058vIEcrQTnpuWeUz = m9058vIEcrQTnpuWeUz(playbackInfo);
        PlaybackInfo playbackInfoM9431fZsNJMl = playbackInfo.m9431fZsNJMl(timeline);
        if (timeline.m7847zyhKqkFVOX()) {
            MediaSource.MediaPeriodId mediaPeriodIdM9427DjtfZs = PlaybackInfo.m9427DjtfZs();
            long jM8364zyhKq = Util.m8364zyhKq(this.f8914bLdHgwGPDjtfZs);
            PlaybackInfo playbackInfoM9435ixm = playbackInfoM9431fZsNJMl.m9430RSAaYb(mediaPeriodIdM9427DjtfZs, jM8364zyhKq, jM8364zyhKq, jM8364zyhKq, 0L, TrackGroupArray.f10646RSAaYb, this.f8849EcrQTnpuWeUzy, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ()).m9435ixm(mediaPeriodIdM9427DjtfZs);
            playbackInfoM9435ixm.f9143zyhKqkFVOX = playbackInfoM9435ixm.f9131DjtfZsNJMl;
            return playbackInfoM9435ixm;
        }
        Object obj = playbackInfoM9431fZsNJMl.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
        boolean zEquals = obj.equals(((Pair) Util.m8338lCixm(pair)).first);
        MediaSource.MediaPeriodId mediaPeriodId = !zEquals ? new MediaSource.MediaPeriodId(pair.first) : playbackInfoM9431fZsNJMl.f9125EcrQTnpuWeUzy;
        long jLongValue = ((Long) pair.second).longValue();
        long jM8364zyhKq2 = Util.m8364zyhKq(jM9058vIEcrQTnpuWeUz);
        if (!timeline2.m7847zyhKqkFVOX()) {
            jM8364zyhKq2 -= timeline2.mo7779puWeUzyhK(obj, this.f8906zyhKq).m7853EcrQTnpuWeU();
        }
        if (!zEquals || jLongValue < jM8364zyhKq2) {
            MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
            Assertions.m8065qkFVOXoBRSAaY(!mediaPeriodId2.m10936ixm());
            PlaybackInfo playbackInfoM9435ixm2 = playbackInfoM9431fZsNJMl.m9430RSAaYb(mediaPeriodId2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? TrackGroupArray.f10646RSAaYb : playbackInfoM9431fZsNJMl.f9136puWeUzyhK, !zEquals ? this.f8849EcrQTnpuWeUzy : playbackInfoM9431fZsNJMl.f9130lCixm, !zEquals ? TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ() : playbackInfoM9431fZsNJMl.f9128fZsNJMl).m9435ixm(mediaPeriodId2);
            playbackInfoM9435ixm2.f9143zyhKqkFVOX = jLongValue;
            return playbackInfoM9435ixm2;
        }
        if (jLongValue != jM8364zyhKq2) {
            MediaSource.MediaPeriodId mediaPeriodId3 = mediaPeriodId;
            Assertions.m8065qkFVOXoBRSAaY(!mediaPeriodId3.m10936ixm());
            long jMax = Math.max(0L, playbackInfoM9431fZsNJMl.f9142OXoBRSAaYbL - (jLongValue - jM8364zyhKq2));
            long j = playbackInfoM9431fZsNJMl.f9143zyhKqkFVOX;
            if (playbackInfoM9431fZsNJMl.f9138YbLdHgwGPDjtfZsN.equals(playbackInfoM9431fZsNJMl.f9125EcrQTnpuWeUzy)) {
                j = jLongValue + jMax;
            }
            PlaybackInfo playbackInfoM9430RSAaYb = playbackInfoM9431fZsNJMl.m9430RSAaYb(mediaPeriodId3, jLongValue, jLongValue, jLongValue, jMax, playbackInfoM9431fZsNJMl.f9136puWeUzyhK, playbackInfoM9431fZsNJMl.f9130lCixm, playbackInfoM9431fZsNJMl.f9128fZsNJMl);
            playbackInfoM9430RSAaYb.f9143zyhKqkFVOX = j;
            return playbackInfoM9430RSAaYb;
        }
        int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(playbackInfoM9431fZsNJMl.f9138YbLdHgwGPDjtfZsN.f10408zyhKqkFVOX);
        if (iMo7772EcrQTnpuWeUzy != -1 && timeline.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, this.f8906zyhKq).f7796ixm == timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8906zyhKq).f7796ixm) {
            return playbackInfoM9431fZsNJMl;
        }
        timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f8906zyhKq);
        long jM7860ixm = mediaPeriodId.m10936ixm() ? this.f8906zyhKq.m7860ixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm) : this.f8906zyhKq.f7795RSAaYb;
        MediaSource.MediaPeriodId mediaPeriodId4 = mediaPeriodId;
        PlaybackInfo playbackInfoM9435ixm3 = playbackInfoM9431fZsNJMl.m9430RSAaYb(mediaPeriodId4, playbackInfoM9431fZsNJMl.f9131DjtfZsNJMl, playbackInfoM9431fZsNJMl.f9131DjtfZsNJMl, playbackInfoM9431fZsNJMl.f9127RSAaYb, jM7860ixm - playbackInfoM9431fZsNJMl.f9131DjtfZsNJMl, playbackInfoM9431fZsNJMl.f9136puWeUzyhK, playbackInfoM9431fZsNJMl.f9130lCixm, playbackInfoM9431fZsNJMl.f9128fZsNJMl).m9435ixm(mediaPeriodId4);
        playbackInfoM9435ixm3.f9143zyhKqkFVOX = jM7860ixm;
        return playbackInfoM9435ixm3;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public int mo7493zyhKq() {
        m9008xm();
        if (this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            return this.f8851yhKqkFVOX;
        }
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        return playbackInfo.f9137zyhKqkFVOX.mo7772EcrQTnpuWeUzy(playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public final void m9071vIEcr() {
        if (this.f8850vIEcrQTnpuWeU != null) {
            m9085OXoBRSAaYbLdHg(this.f8895EcrQTnpuWeUz).m9452zyhKq(10000).m9447qkFVOXoB(null).m9443DjtfZs();
            this.f8850vIEcrQTnpuWeU.m12005jtfZsNJMlC(this.f8925hKqkFVOX);
            this.f8850vIEcrQTnpuWeU = null;
        }
        TextureView textureView = this.f8887Cixm;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f8925hKqkFVOX) {
                Log.m8166puWeUzyhK("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f8887Cixm.setSurfaceTextureListener(null);
            }
            this.f8887Cixm = null;
        }
        SurfaceHolder surfaceHolder = this.f8896YbLdHgwG;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f8925hKqkFVOX);
            this.f8896YbLdHgwG = null;
        }
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public void m9072(AnalyticsListener analyticsListener) {
        this.f8911OXoBRSAaYbL.mo9492VOXoBRSAa((AnalyticsListener) Assertions.m8066oBRSAaY(analyticsListener));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public long mo7672AaYbLdHgwGPDjtfZ() {
        m9008xm();
        if (!mo7481lCixm()) {
            return m9062xb182ba07();
        }
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        return playbackInfo.f9138YbLdHgwGPDjtfZsN.equals(playbackInfo.f9125EcrQTnpuWeUzy) ? Util.m8357npuWeUzy(this.f8853yhKqkFVOXoB.f9143zyhKqkFVOX) : getDuration();
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final int m9073sNJMlCixm(boolean z, int i) {
        if (i == 0) {
            return 1;
        }
        if (!this.f8870EcrQTnpuWeU) {
            return 0;
        }
        if (!z || m9060fZsNJMlCixm()) {
            return (z || this.f8853yhKqkFVOXoB.f9139zyhKq != 3) ? 0 : 3;
        }
        return 3;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo7494jtfZsNJMlC(float f) {
        m9008xm();
        final float fM8371RSAaYbLdHgwGP = Util.m8371RSAaYbLdHgwGP(f, 0.0f, 1.0f);
        if (this.f8858EcrQTnpuW == fM8371RSAaYbLdHgwGP) {
            return;
        }
        this.f8858EcrQTnpuW = fM8371RSAaYbLdHgwGP;
        m9084qkFVOXoBRS();
        this.f8854DjtfZs.m8154YbLdHgwGPDjtfZsN(22, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onVolumeChanged(fM8371RSAaYbLdHgwGP);
            }
        });
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo7673xm(boolean z) {
        m9008xm();
        int iM8839EcrQTnpuWeU = this.f8873RSAaY.m8839EcrQTnpuWeU(z, mo7482VOXoBRSAa());
        m9079oBRSAaYbLdHgw(z, iM8839EcrQTnpuWeU, m9012npuWeUzy(iM8839EcrQTnpuWeU));
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final Timeline m9074sNJMlCi() {
        return new PlaylistTimeline(this.f8886RSAaYbLdHgwGP, this.f8863xb13f1487);
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m9075Cixm(int i, Object obj) {
        m9055gwGPDjtfZsNJ(-1, i, obj);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public int mo7495zyhKqkFVOX() {
        m9008xm();
        if (mo7481lCixm()) {
            return this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.f10407ixm;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7674oBRSAaY() {
        m9008xm();
        boolean zMo7491YbLdHgwGPDjtfZsN = mo7491YbLdHgwGPDjtfZsN();
        int iM8839EcrQTnpuWeU = this.f8873RSAaY.m8839EcrQTnpuWeU(zMo7491YbLdHgwGPDjtfZsN, 2);
        m9079oBRSAaYbLdHgw(zMo7491YbLdHgwGPDjtfZsN, iM8839EcrQTnpuWeU, m9012npuWeUzy(iM8839EcrQTnpuWeU));
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        if (playbackInfo.f9144oBRSAaY != 1) {
            return;
        }
        PlaybackInfo playbackInfoM9439jtfZsNJMlC = playbackInfo.m9439jtfZsNJMlC(null);
        PlaybackInfo playbackInfoM9436puWeUzyhK = playbackInfoM9439jtfZsNJMlC.m9436puWeUzyhK(playbackInfoM9439jtfZsNJMlC.f9137zyhKqkFVOX.m7847zyhKqkFVOX() ? 4 : 2);
        this.f8878eUzyhK++;
        this.f8901YbLdHgwGPDjtfZsN.m9233jtfZsNJMl();
        m9064EcrQTnpuWeU(playbackInfoM9436puWeUzyhK, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final Pair m9076bLdHgwGPDjt(Timeline timeline, Timeline timeline2, int i, long j) {
        if (timeline.m7847zyhKqkFVOX() || timeline2.m7847zyhKqkFVOX()) {
            boolean z = !timeline.m7847zyhKqkFVOX() && timeline2.m7847zyhKqkFVOX();
            return m9069Cixm(timeline2, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(this.f7156zyhKqkFVOX, this.f8906zyhKq, i, Util.m8364zyhKq(j));
        Object obj = ((Pair) Util.m8338lCixm(pairM7842fZsNJMl)).first;
        if (timeline2.mo7772EcrQTnpuWeUzy(obj) != -1) {
            return pairM7842fZsNJMl;
        }
        int iM9114fZsNJMlCix = ExoPlayerImplInternal.m9114fZsNJMlCix(this.f7156zyhKqkFVOX, this.f8906zyhKq, this.f8891Cixm, this.f8874XoBRSAaYbLdHgw, obj, timeline, timeline2);
        return iM9114fZsNJMlCix != -1 ? m9069Cixm(timeline2, iM9114fZsNJMlCix, timeline2.m7844zyhKq(iM9114fZsNJMlCix, this.f7156zyhKqkFVOX).m7870EcrQTnpuWeUzy()) : m9069Cixm(timeline2, -1, -9223372036854775807L);
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo7343Cixm(int i, long j, int i2, boolean z) {
        m9008xm();
        if (i == -1) {
            return;
        }
        Assertions.m8063zyhKqkFVOX(i >= 0);
        Timeline timeline = this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX;
        if (timeline.m7847zyhKqkFVOX() || i < timeline.mo7774EcrQTnpuWeU()) {
            this.f8911OXoBRSAaYbL.mo9486lCixm();
            this.f8878eUzyhK++;
            if (mo7481lCixm()) {
                Log.m8166puWeUzyhK("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.f8853yhKqkFVOXoB);
                playbackInfoUpdate.m9246EcrQTnpuWeUzy(1);
                this.f8862fZsNJMl.mo9249zyhKqkFVOX(playbackInfoUpdate);
                return;
            }
            PlaybackInfo playbackInfoM9436puWeUzyhK = this.f8853yhKqkFVOXoB;
            int i3 = playbackInfoM9436puWeUzyhK.f9144oBRSAaY;
            if (i3 == 3 || (i3 == 4 && !timeline.m7847zyhKqkFVOX())) {
                playbackInfoM9436puWeUzyhK = this.f8853yhKqkFVOXoB.m9436puWeUzyhK(2);
            }
            int iMo7485ZsNJMlCixm = mo7485ZsNJMlCixm();
            PlaybackInfo playbackInfoM9070fZsNJMlCixm = m9070fZsNJMlCixm(playbackInfoM9436puWeUzyhK, timeline, m9069Cixm(timeline, i, j));
            this.f8901YbLdHgwGPDjtfZsN.m9195EcrQTnpuWeUzyhK(timeline, i, Util.m8364zyhKq(j));
            m9064EcrQTnpuWeU(playbackInfoM9070fZsNJMlCixm, 0, true, 1, m9066hKqkFVOXoB(playbackInfoM9070fZsNJMlCixm), iMo7485ZsNJMlCixm, z);
        }
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public final void m9077bLdHgwGPDj(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Renderer renderer : this.f8910qkFVOXoBRSAaY) {
            if (renderer.mo8861lCixm() == 2) {
                arrayList.add(m9085OXoBRSAaYbLdHg(renderer).m9452zyhKq(1).m9447qkFVOXoB(obj).m9443DjtfZs());
            }
        }
        Object obj2 = this.f8872LdHgwGPDjtfZ;
        if (obj2 != null && obj2 != obj) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((PlayerMessage) obj3).m9450zyhKqkFVOX(this.f8857lCixm);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj4 = this.f8872LdHgwGPDjtfZ;
            Surface surface = this.f8921tfZsNJMlCixm;
            if (obj4 == surface) {
                surface.release();
                this.f8921tfZsNJMlCixm = null;
            }
        }
        this.f8872LdHgwGPDjtfZ = obj;
        if (z) {
            m9068bLdHgwGPD(ExoPlaybackException.m8973jtfZsNJMlC(new ExoTimeoutException(3), 1003));
        }
    }

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public final void m9078ZsNJMlCi() {
        int iMo7482VOXoBRSAa = mo7482VOXoBRSAa();
        boolean z = false;
        if (iMo7482VOXoBRSAa != 1) {
            if (iMo7482VOXoBRSAa == 2 || iMo7482VOXoBRSAa == 3) {
                boolean zM9080hKqkFVOX = m9080hKqkFVOX();
                WakeLockManager wakeLockManager = this.f8919jtfZsNJMlC;
                if (mo7491YbLdHgwGPDjtfZsN() && !zM9080hKqkFVOX) {
                    z = true;
                }
                wakeLockManager.m9478EcrQTnpuWeUzy(z);
                this.f8875zyhKqkFVO.m9481EcrQTnpuWeUzy(mo7491YbLdHgwGPDjtfZsN());
                return;
            }
            if (iMo7482VOXoBRSAa != 4) {
                throw new IllegalStateException();
            }
        }
        this.f8919jtfZsNJMlC.m9478EcrQTnpuWeUzy(false);
        this.f8875zyhKqkFVO.m9481EcrQTnpuWeUzy(false);
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public final void m9079oBRSAaYbLdHgw(boolean z, int i, int i2) {
        boolean z2 = z && i != -1;
        int iM9073sNJMlCixm = m9073sNJMlCixm(z2, i);
        PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
        if (playbackInfo.f9126DjtfZs == z2 && playbackInfo.f9139zyhKq == iM9073sNJMlCixm && playbackInfo.f9133qkFVOXoB == i2) {
            return;
        }
        m9056YbLdHgwGPDjtf(z2, i2, iM9073sNJMlCixm);
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public boolean m9080hKqkFVOX() {
        m9008xm();
        return this.f8853yhKqkFVOXoB.f9129EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final Player.PositionInfo m9081VOXoBRSAa(long j) {
        Object obj;
        int iMo7772EcrQTnpuWeUzy;
        MediaItem mediaItem;
        Object obj2;
        int iMo7485ZsNJMlCixm = mo7485ZsNJMlCixm();
        if (this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            obj = null;
            iMo7772EcrQTnpuWeUzy = -1;
            mediaItem = null;
            obj2 = null;
        } else {
            PlaybackInfo playbackInfo = this.f8853yhKqkFVOXoB;
            Object obj3 = playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
            playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(obj3, this.f8906zyhKq);
            iMo7772EcrQTnpuWeUzy = this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.mo7772EcrQTnpuWeUzy(obj3);
            obj2 = obj3;
            obj = this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX.m7844zyhKq(iMo7485ZsNJMlCixm, this.f7156zyhKqkFVOX).f7831zyhKqkFVOX;
            mediaItem = this.f7156zyhKqkFVOX.f7829ixm;
        }
        int i = iMo7772EcrQTnpuWeUzy;
        long jM8357npuWeUzy = Util.m8357npuWeUzy(j);
        long jM8357npuWeUzy2 = this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy.m10936ixm() ? Util.m8357npuWeUzy(m9035oBRSAaYbLdHgwGPDj(this.f8853yhKqkFVOXoB)) : jM8357npuWeUzy;
        MediaSource.MediaPeriodId mediaPeriodId = this.f8853yhKqkFVOXoB.f9125EcrQTnpuWeUzy;
        return new Player.PositionInfo(obj, iMo7485ZsNJMlCixm, mediaItem, obj2, i, jM8357npuWeUzy, jM8357npuWeUzy2, mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm);
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public final void m9082hKqkFVOXo() {
        Player.Commands commands = this.f8869zyhKq;
        Player.Commands commandsM8331xb13f1487 = Util.m8331xb13f1487(this.f8908jtfZsNJMlC, this.f8894ixm);
        this.f8869zyhKq = commandsM8331xb13f1487;
        if (commandsM8331xb13f1487.equals(commands)) {
            return;
        }
        this.f8854DjtfZs.m8153puWeUzyhK(13, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onAvailableCommandsChanged(this.f11673zyhKqkFVOX.f8869zyhKq);
            }
        });
    }

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public final void m9083hKqkFVOX(boolean z) {
        PriorityTaskManager priorityTaskManager = this.f8892xm;
        if (priorityTaskManager != null) {
            if (z && !this.f8897qkFVOXoB) {
                priorityTaskManager.m7688zyhKqkFVOX(this.f8923oBRSAaYb);
                this.f8897qkFVOXoB = true;
            } else {
                if (z || !this.f8897qkFVOXoB) {
                    return;
                }
                priorityTaskManager.m7686RSAaYb(this.f8923oBRSAaYb);
                this.f8897qkFVOXoB = false;
            }
        }
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public final void m9084qkFVOXoBRS() {
        m9055gwGPDjtfZsNJ(1, 2, Float.valueOf(this.f8858EcrQTnpuW * this.f8873RSAaY.m8849qkFVOXoBRSAaY()));
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final PlayerMessage m9085OXoBRSAaYbLdHg(PlayerMessage.Target target) {
        int iM9052xb6ca75cb = m9052xb6ca75cb(this.f8853yhKqkFVOXoB);
        ExoPlayerImplInternal exoPlayerImplInternal = this.f8901YbLdHgwGPDjtfZsN;
        Timeline timeline = this.f8853yhKqkFVOXoB.f9137zyhKqkFVOX;
        if (iM9052xb6ca75cb == -1) {
            iM9052xb6ca75cb = 0;
        }
        return new PlayerMessage(exoPlayerImplInternal, target, timeline, iM9052xb6ca75cb, this.f8907AaYbLdHgwGPDjtfZ, exoPlayerImplInternal.m9137lCixm());
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public void m9086gwGPDjtfZ(List list) {
        m9008xm();
        m9054EcrQTnpuWeUzy(list, true);
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m9087ZsNJMlCi(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f8886RSAaYbLdHgwGP.remove(i3);
        }
        this.f8863xb13f1487 = this.f8863xb13f1487.mo11118zyhKqkFVOX(i, i2);
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final Player.PositionInfo m9088ixm(int i, PlaybackInfo playbackInfo, int i2) {
        int i3;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i4;
        long jM9035oBRSAaYbLdHgwGPDj;
        long jM9035oBRSAaYbLdHgwGPDj2;
        Timeline.Period period = new Timeline.Period();
        if (playbackInfo.f9137zyhKqkFVOX.m7847zyhKqkFVOX()) {
            i3 = i2;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = playbackInfo.f9125EcrQTnpuWeUzy.f10408zyhKqkFVOX;
            playbackInfo.f9137zyhKqkFVOX.mo7779puWeUzyhK(obj3, period);
            int i5 = period.f7796ixm;
            int iMo7772EcrQTnpuWeUzy = playbackInfo.f9137zyhKqkFVOX.mo7772EcrQTnpuWeUzy(obj3);
            Object obj4 = playbackInfo.f9137zyhKqkFVOX.m7844zyhKq(i5, this.f7156zyhKqkFVOX).f7831zyhKqkFVOX;
            mediaItem = this.f7156zyhKqkFVOX.f7829ixm;
            obj2 = obj3;
            i4 = iMo7772EcrQTnpuWeUzy;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (playbackInfo.f9125EcrQTnpuWeUzy.m10936ixm()) {
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f9125EcrQTnpuWeUzy;
                jM9035oBRSAaYbLdHgwGPDj = period.m7860ixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm);
                jM9035oBRSAaYbLdHgwGPDj2 = m9035oBRSAaYbLdHgwGPDj(playbackInfo);
            } else {
                jM9035oBRSAaYbLdHgwGPDj = playbackInfo.f9125EcrQTnpuWeUzy.f10409oBRSAaY != -1 ? m9035oBRSAaYbLdHgwGPDj(this.f8853yhKqkFVOXoB) : period.f7800oBRSAaY + period.f7795RSAaYb;
                jM9035oBRSAaYbLdHgwGPDj2 = jM9035oBRSAaYbLdHgwGPDj;
            }
        } else if (playbackInfo.f9125EcrQTnpuWeUzy.m10936ixm()) {
            jM9035oBRSAaYbLdHgwGPDj = playbackInfo.f9131DjtfZsNJMl;
            jM9035oBRSAaYbLdHgwGPDj2 = m9035oBRSAaYbLdHgwGPDj(playbackInfo);
        } else {
            jM9035oBRSAaYbLdHgwGPDj = period.f7800oBRSAaY + playbackInfo.f9131DjtfZsNJMl;
            jM9035oBRSAaYbLdHgwGPDj2 = jM9035oBRSAaYbLdHgwGPDj;
        }
        long jM8357npuWeUzy = Util.m8357npuWeUzy(jM9035oBRSAaYbLdHgwGPDj);
        long jM8357npuWeUzy2 = Util.m8357npuWeUzy(jM9035oBRSAaYbLdHgwGPDj2);
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f9125EcrQTnpuWeUzy;
        return new Player.PositionInfo(obj, i3, mediaItem, obj2, i4, jM8357npuWeUzy, jM8357npuWeUzy2, mediaPeriodId2.f10405EcrQTnpuWeUzy, mediaPeriodId2.f10407ixm);
    }
}
