package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioRouting$OnRoutingChangedListener;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.ToInt16PcmAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioCapabilities;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC2012oBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2604LdHgwGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.ExecutorC2541xf6e04fed;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static boolean f9521x30d4d93a;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static final Object f9522AaYbLdH = new Object();

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static int f9523xm;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static ExecutorService f9524oBRSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final androidx.media3.common.audio.AudioProcessorChain f9525EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f9526vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f9527RSAaYbLdHg;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f9528DjtfZs;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public long f9529hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f9530lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public long f9531EcrQTnpuW;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ChannelMappingAudioProcessor f9532RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f9533;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ArrayDeque f9534fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f9535xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final AudioTrackBufferSizeProvider f9536EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public long f9537Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f9538OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AudioTrackPositionTracker f9539lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ByteBuffer f9540zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f9541EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public OnRoutingChangedListenerApi24 f9542VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f9543LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AudioAttributes f9544RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f9545XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public PlaybackParameters f9546zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f9547kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Configuration f9548lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f9549eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f9550SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ByteBuffer f9551ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public AudioProcessingPipeline f9552sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public PlayerId f9553DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public byte[] f9554x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public long f9555OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f9556YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final PendingExceptionHolder f9557RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public AuxEffectInfo f9558Cixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public StreamEventCallbackV29 f9559qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public float f9560sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public long f9561Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public AudioSink.Listener f9562ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f9563ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AudioCapabilitiesReceiver f9564EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f9565YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f9566YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ConditionVariable f9567puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9568zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public long f9569zyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f9570YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public MediaPositionParameters f9571LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public AudioDeviceInfoApi23 f9572MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f9573ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final PendingExceptionHolder f9574zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public AudioTrack f9575AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final TnpuWeUzyhK f9576jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Configuration f9577xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final TnpuWeUzyhK f9578qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final ExoPlayer.AudioOffloadListener f9579OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public Looper f9580JMlC;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final AudioOffloadSupportProvider f9581zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final TrimmingAudioProcessor f9582oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public long f9583VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ByteBuffer f9584Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public MediaPositionParameters f9585jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f9586Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f9587tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public Handler f9588jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public AudioCapabilities f9589hKqkFVOX;

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m9980zyhKqkFVOX(AudioTrack audioTrack, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            audioTrack.setPreferredDevice(audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.f9418zyhKqkFVOX);
        }
    }

    public static final class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m9981zyhKqkFVOX(AudioTrack audioTrack, PlayerId playerId) {
            LogSessionId logSessionIdM9762zyhKqkFVOX = playerId.m9762zyhKqkFVOX();
            if (logSessionIdM9762zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM9762zyhKqkFVOX);
        }
    }

    public interface AudioOffloadSupportProvider {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        AudioOffloadSupport mo9931zyhKqkFVOX(Format format, AudioAttributes audioAttributes);
    }

    @Deprecated
    public interface AudioProcessorChain extends androidx.media3.common.audio.AudioProcessorChain {
    }

    public interface AudioTrackBufferSizeProvider {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final AudioTrackBufferSizeProvider f9590zyhKqkFVOX = new DefaultAudioTrackBufferSizeProvider.Builder().m10030puWeUzyhK();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        int mo9982zyhKqkFVOX(int i, int i2, int i3, int i4, int i5, int i6, double d);
    }

    public static final class Configuration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f9600EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final boolean f9601DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f9602RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final boolean f9603fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final AudioProcessingPipeline f9604lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f9605ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f9606puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Format f9607zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean f9608YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f9609jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f9610qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f9611oBRSAaY;

        public Configuration(Format format, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessingPipeline audioProcessingPipeline, boolean z, boolean z2, boolean z3) {
            this.f9607zyhKqkFVOX = format;
            this.f9600EcrQTnpuWeUzy = i;
            this.f9605ixm = i2;
            this.f9602RSAaYb = i3;
            this.f9611oBRSAaY = i4;
            this.f9609jtfZsNJMlC = i5;
            this.f9610qkFVOXoBRSAaY = i6;
            this.f9606puWeUzyhK = i7;
            this.f9604lCixm = audioProcessingPipeline;
            this.f9603fZsNJMl = z;
            this.f9608YbLdHgwGPDjtfZsN = z2;
            this.f9601DjtfZs = z3;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static android.media.AudioAttributes m9997fZsNJMl(AudioAttributes audioAttributes, boolean z) {
            return z ? m9998YbLdHgwGPDjtfZsN() : audioAttributes.m7327zyhKqkFVOX().f7148zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static android.media.AudioAttributes m9998YbLdHgwGPDjtfZsN() {
            return new android.media.AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public AudioSink.AudioTrackConfig m9999EcrQTnpuWeUzy() {
            return new AudioSink.AudioTrackConfig(this.f9610qkFVOXoBRSAaY, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9601DjtfZs, this.f9605ixm == 1, this.f9606puWeUzyhK);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long m10000DjtfZs(long j) {
            return Util.m8392npuWeUzy(j, this.f9607zyhKqkFVOX.f7272LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Configuration m10001RSAaYb(int i) {
            return new Configuration(this.f9607zyhKqkFVOX, this.f9600EcrQTnpuWeUzy, this.f9605ixm, this.f9602RSAaYb, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9610qkFVOXoBRSAaY, i, this.f9604lCixm, this.f9603fZsNJMl, this.f9608YbLdHgwGPDjtfZsN, this.f9601DjtfZs);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public long m10002lCixm(long j) {
            return Util.m8392npuWeUzy(j, this.f9611oBRSAaY);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean m10003qkFVOXoB() {
            return this.f9605ixm == 1;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m10004ixm(Configuration configuration) {
            return configuration.f9605ixm == this.f9605ixm && configuration.f9610qkFVOXoBRSAaY == this.f9610qkFVOXoBRSAaY && configuration.f9611oBRSAaY == this.f9611oBRSAaY && configuration.f9609jtfZsNJMlC == this.f9609jtfZsNJMlC && configuration.f9602RSAaYb == this.f9602RSAaYb && configuration.f9603fZsNJMl == this.f9603fZsNJMl && configuration.f9608YbLdHgwGPDjtfZsN == this.f9608YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final AudioTrack m10005puWeUzyhK(AudioAttributes audioAttributes, int i) {
            int iM8325EcrQTnpuW = Util.m8325EcrQTnpuW(audioAttributes.f7144ixm);
            return i == 0 ? new AudioTrack(iM8325EcrQTnpuW, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9610qkFVOXoBRSAaY, this.f9606puWeUzyhK, 1) : new AudioTrack(iM8325EcrQTnpuW, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9610qkFVOXoBRSAaY, this.f9606puWeUzyhK, 1, i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public AudioTrack m10006zyhKqkFVOX(AudioAttributes audioAttributes, int i) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackM10009oBRSAaY = m10009oBRSAaY(audioAttributes, i);
                int state = audioTrackM10009oBRSAaY.getState();
                if (state == 1) {
                    return audioTrackM10009oBRSAaY;
                }
                try {
                    audioTrackM10009oBRSAaY.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9606puWeUzyhK, this.f9607zyhKqkFVOX, m10003qkFVOXoB(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.InitializationException(0, this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9606puWeUzyhK, this.f9607zyhKqkFVOX, m10003qkFVOXoB(), e);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final AudioTrack m10007jtfZsNJMlC(AudioAttributes audioAttributes, int i) {
            return new AudioTrack(m9997fZsNJMl(audioAttributes, this.f9601DjtfZs), Util.m8386YbLdHgw(this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9610qkFVOXoBRSAaY), this.f9606puWeUzyhK, 1, i);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final AudioTrack m10008qkFVOXoBRSAaY(AudioAttributes audioAttributes, int i) {
            return new AudioTrack.Builder().setAudioAttributes(m9997fZsNJMl(audioAttributes, this.f9601DjtfZs)).setAudioFormat(Util.m8386YbLdHgw(this.f9611oBRSAaY, this.f9609jtfZsNJMlC, this.f9610qkFVOXoBRSAaY)).setTransferMode(1).setBufferSizeInBytes(this.f9606puWeUzyhK).setSessionId(i).setOffloadedPlayback(this.f9605ixm == 1).build();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AudioTrack m10009oBRSAaY(AudioAttributes audioAttributes, int i) {
            int i2 = Util.f8239zyhKqkFVOX;
            if (i2 >= 29) {
                return m10008qkFVOXoBRSAaY(audioAttributes, i);
            }
            return i2 >= 21 ? m10007jtfZsNJMlC(audioAttributes, i) : m10005puWeUzyhK(audioAttributes, i);
        }
    }

    public static class DefaultAudioProcessorChain implements AudioProcessorChain {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SilenceSkippingAudioProcessor f9612EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final androidx.media3.common.audio.SonicAudioProcessor f9613ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AudioProcessor[] f9614zyhKqkFVOX;

        public DefaultAudioProcessorChain(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new SilenceSkippingAudioProcessor(), new androidx.media3.common.audio.SonicAudioProcessor());
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public long mo7961EcrQTnpuWeUzy() {
            return this.f9612EcrQTnpuWeUzy.m10077lCixm();
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public AudioProcessor[] mo7962RSAaYb() {
            return this.f9614zyhKqkFVOX;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo7963ixm(boolean z) {
            this.f9612EcrQTnpuWeUzy.m10089jtfZsNJMlC(z);
            return z;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public long mo7964zyhKqkFVOX(long j) {
            return this.f9613ixm.mo7957ixm() ? this.f9613ixm.m8007zyhKqkFVOX(j) : j;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public PlaybackParameters mo7965oBRSAaY(PlaybackParameters playbackParameters) {
            this.f9613ixm.m8008YbLdHgwGPDjtfZsN(playbackParameters.f7627zyhKqkFVOX);
            this.f9613ixm.m8004fZsNJMl(playbackParameters.f7625EcrQTnpuWeUzy);
            return playbackParameters;
        }

        public DefaultAudioProcessorChain(AudioProcessor[] audioProcessorArr, SilenceSkippingAudioProcessor silenceSkippingAudioProcessor, androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f9614zyhKqkFVOX = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f9612EcrQTnpuWeUzy = silenceSkippingAudioProcessor;
            this.f9613ixm = sonicAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length] = silenceSkippingAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
        }
    }

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    public static final class MediaPositionParameters {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f9615EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f9616ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final PlaybackParameters f9617zyhKqkFVOX;

        public MediaPositionParameters(PlaybackParameters playbackParameters, long j, long j2) {
            this.f9617zyhKqkFVOX = playbackParameters;
            this.f9615EcrQTnpuWeUzy = j;
            this.f9616ixm = j2;
        }
    }

    public static final class OnRoutingChangedListenerApi24 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AudioCapabilitiesReceiver f9618EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public AudioRouting$OnRoutingChangedListener f9619ixm = new AudioRouting$OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f9710zyhKqkFVOX.m10010EcrQTnpuWeUzy(audioRouting);
            }
        };

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AudioTrack f9620zyhKqkFVOX;

        public OnRoutingChangedListenerApi24(AudioTrack audioTrack, AudioCapabilitiesReceiver audioCapabilitiesReceiver) {
            this.f9620zyhKqkFVOX = audioTrack;
            this.f9618EcrQTnpuWeUzy = audioCapabilitiesReceiver;
            audioTrack.addOnRoutingChangedListener(this.f9619ixm, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m10010EcrQTnpuWeUzy(AudioRouting audioRouting) {
            if (this.f9619ixm == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f9618EcrQTnpuWeUzy.m9790lCixm(audioRouting.getRoutedDevice());
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m10012ixm() {
            this.f9620zyhKqkFVOX.removeOnRoutingChangedListener(AbstractC2012oBRSAa.m24451zyhKqkFVOX(Assertions.m8066oBRSAaY(this.f9619ixm)));
            this.f9619ixm = null;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputMode {
    }

    public static final class PendingExceptionHolder<T extends Exception> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Exception f9621EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f9622ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f9623zyhKqkFVOX;

        public PendingExceptionHolder(long j) {
            this.f9623zyhKqkFVOX = j;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m10013EcrQTnpuWeUzy(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f9621EcrQTnpuWeUzy == null) {
                this.f9621EcrQTnpuWeUzy = exc;
                this.f9622ixm = this.f9623zyhKqkFVOX + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f9622ixm) {
                Exception exc2 = this.f9621EcrQTnpuWeUzy;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f9621EcrQTnpuWeUzy;
                m10014zyhKqkFVOX();
                throw exc3;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10014zyhKqkFVOX() {
            this.f9621EcrQTnpuWeUzy = null;
        }
    }

    public final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
        public PositionTrackerListener() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo9903EcrQTnpuWeUzy(long j) {
            Log.m8166puWeUzyhK("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9904RSAaYb(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m9976Cixm() + ", " + DefaultAudioSink.this.m9963x6428a58a();
            if (DefaultAudioSink.f9521x30d4d93a) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m8166puWeUzyhK("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo9905ixm(long j) {
            if (DefaultAudioSink.this.f9562ixm != null) {
                DefaultAudioSink.this.f9562ixm.mo9861ixm(j);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo9906zyhKqkFVOX(int i, long j) {
            if (DefaultAudioSink.this.f9562ixm != null) {
                DefaultAudioSink.this.f9562ixm.mo9865qkFVOXoBRSAaY(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f9537Cixm);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo9907oBRSAaY(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m9976Cixm() + ", " + DefaultAudioSink.this.m9963x6428a58a();
            if (DefaultAudioSink.f9521x30d4d93a) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.m8166puWeUzyhK("DefaultAudioSink", str);
        }
    }

    public final class StreamEventCallbackV29 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AudioTrack$StreamEventCallback f9625EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f9627zyhKqkFVOX = new Handler(Looper.myLooper());

        public StreamEventCallbackV29() {
            this.f9625EcrQTnpuWeUzy = new AudioTrack$StreamEventCallback() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink.StreamEventCallbackV29.1
                public void onDataRequest(AudioTrack audioTrack, int i) {
                    if (audioTrack.equals(DefaultAudioSink.this.f9575AaYbLdHgwGPDjtfZ) && DefaultAudioSink.this.f9562ixm != null && DefaultAudioSink.this.f9565YbLdHgwG) {
                        DefaultAudioSink.this.f9562ixm.mo9859fZsNJMl();
                    }
                }

                public void onPresentationEnded(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.f9575AaYbLdHgwGPDjtfZ)) {
                        DefaultAudioSink.this.f9587tfZsNJMlCixm = true;
                    }
                }

                public void onTearDown(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.f9575AaYbLdHgwGPDjtfZ) && DefaultAudioSink.this.f9562ixm != null && DefaultAudioSink.this.f9565YbLdHgwG) {
                        DefaultAudioSink.this.f9562ixm.mo9859fZsNJMl();
                    }
                }
            };
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m10015EcrQTnpuWeUzy(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f9625EcrQTnpuWeUzy);
            this.f9627zyhKqkFVOX.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10016zyhKqkFVOX(AudioTrack audioTrack) {
            Handler handler = this.f9627zyhKqkFVOX;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC2541xf6e04fed(handler), this.f9625EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static void m9934RSAaYbLdHg(final AudioTrack audioTrack, final ConditionVariable conditionVariable, final AudioSink.Listener listener, final AudioSink.AudioTrackConfig audioTrackConfig) {
        conditionVariable.m8090RSAaYb();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f9522AaYbLdH) {
            try {
                if (f9524oBRSAaYb == null) {
                    f9524oBRSAaYb = Util.m8344JMlC("ExoPlayer:AudioTrackReleaseThread");
                }
                f9523xm++;
                f9524oBRSAaYb.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.㐬Ä㤯ïᖕÝᅱh㜓ôᚑK㽒ÏᢍÂブqᑻÍᝣkⰩFᦑVⰋçᓴO
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.m9940RSAaY(audioTrack, listener, handler, audioTrackConfig, conditionVariable);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static void m9936x30d4d93a(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static int m9937zyhKq(int i, int i2, int i3) {
        int minBufferSize = AudioTrack.getMinBufferSize(i, i2, i3);
        Assertions.m8065qkFVOXoBRSAaY(minBufferSize != -2);
        return minBufferSize;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static boolean m9939LdHgwGPDjtfZ(int i) {
        return (Util.f8239zyhKqkFVOX >= 24 && i == -6) || i == -32;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static /* synthetic */ void m9940RSAaY(AudioTrack audioTrack, final AudioSink.Listener listener, Handler handler, final AudioSink.AudioTrackConfig audioTrackConfig, ConditionVariable conditionVariable) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᶲÕ㳆Ø㾕X㝭ÞᠯöክÒặäဤoᑋBᓹíềü㢼ÎㅗÔⶠýṉR㖘SびAἵÑ㧋a㟒êᅍãᓦæႻY㳖Ð㘇bᝬÓ
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.mo9857EcrQTnpuWeUzy(audioTrackConfig);
                    }
                });
            }
            conditionVariable.m8093jtfZsNJMlC();
            synchronized (f9522AaYbLdH) {
                try {
                    int i = f9523xm - 1;
                    f9523xm = i;
                    if (i == 0) {
                        f9524oBRSAaYb.shutdown();
                        f9524oBRSAaYb = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᶲÕ㳆Ø㾕X㝭ÞᠯöክÒặäဤoᑋBᓹíềü㢼ÎㅗÔⶠýṉR㖘SびAἵÑ㧋a㟒êᅍãᓦæႻY㳖Ð㘇bᝬÓ
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.mo9857EcrQTnpuWeUzy(audioTrackConfig);
                    }
                });
            }
            conditionVariable.m8093jtfZsNJMlC();
            synchronized (f9522AaYbLdH) {
                try {
                    int i2 = f9523xm - 1;
                    f9523xm = i2;
                    if (i2 == 0) {
                        f9524oBRSAaYb.shutdown();
                        f9524oBRSAaYb = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static int m9945YbLdHgwGPDjtfZsN(int i, ByteBuffer byteBuffer) {
        if (i == 20) {
            return OpusUtil.m12187puWeUzyhK(byteBuffer);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM12173qkFVOXoB = MpegAudioUtil.m12173qkFVOXoB(Util.m8416VOXoBRSAaYb(byteBuffer, byteBuffer.position()));
                    if (iM12173qkFVOXoB != -1) {
                        return iM12173qkFVOXoB;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return Segment.SHARE_MINIMUM;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iM12016EcrQTnpuWeUzy = Ac3Util.m12016EcrQTnpuWeUzy(byteBuffer);
                            if (iM12016EcrQTnpuWeUzy == -1) {
                                return 0;
                            }
                            return Ac3Util.m12019lCixm(byteBuffer, iM12016EcrQTnpuWeUzy) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return Segment.SHARE_MINIMUM;
                        case 17:
                            return Ac4Util.m12028ixm(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i);
                    }
                    break;
            }
            return Ac3Util.m12025oBRSAaY(byteBuffer);
        }
        return DtsUtil.m12124jtfZsNJMlC(byteBuffer);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static boolean m9947YbLdHgwG(AudioTrack audioTrack) {
        return Util.f8239zyhKqkFVOX >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static int m9948sNJMlC(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static void m9951jtfZsNJMl(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        OnRoutingChangedListenerApi24 onRoutingChangedListenerApi24;
        if (m9978tfZsNJMlCixm()) {
            m9961kFVOXoBRSAaY();
            if (this.f9539lCixm.m9886lCixm()) {
                this.f9575AaYbLdHgwGPDjtfZ.pause();
            }
            if (m9947YbLdHgwG(this.f9575AaYbLdHgwGPDjtfZ)) {
                ((StreamEventCallbackV29) Assertions.m8066oBRSAaY(this.f9559qkFVOXoB)).m10015EcrQTnpuWeUzy(this.f9575AaYbLdHgwGPDjtfZ);
            }
            int i = Util.f8239zyhKqkFVOX;
            if (i < 21 && !this.f9526vIEcrQTnpuWeU) {
                this.f9533 = 0;
            }
            AudioSink.AudioTrackConfig audioTrackConfigM9999EcrQTnpuWeUzy = this.f9577xm.m9999EcrQTnpuWeUzy();
            Configuration configuration = this.f9548lCixm;
            if (configuration != null) {
                this.f9577xm = configuration;
                this.f9548lCixm = null;
            }
            this.f9539lCixm.m9901zyhKqkFVOX();
            if (i >= 24 && (onRoutingChangedListenerApi24 = this.f9542VOXoBRSAa) != null) {
                onRoutingChangedListenerApi24.m10012ixm();
                this.f9542VOXoBRSAa = null;
            }
            m9934RSAaYbLdHg(this.f9575AaYbLdHgwGPDjtfZ, this.f9567puWeUzyhK, this.f9562ixm, audioTrackConfigM9999EcrQTnpuWeUzy);
            this.f9575AaYbLdHgwGPDjtfZ = null;
        }
        this.f9557RSAaYbLdHgwGP.m10014zyhKqkFVOX();
        this.f9574zyhKq.m10014zyhKqkFVOX();
        this.f9531EcrQTnpuW = 0L;
        this.f9529hKqkFVOXoB = 0L;
        Handler handler = this.f9588jtfZsNJMl;
        if (handler != null) {
            ((Handler) Assertions.m8066oBRSAaY(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.f9565YbLdHgwG = false;
        if (m9978tfZsNJMlCixm()) {
            if (this.f9539lCixm.m9885EcrQTnpuWeU() || m9947YbLdHgwG(this.f9575AaYbLdHgwGPDjtfZ)) {
                this.f9575AaYbLdHgwGPDjtfZ.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        flush();
        Oo it = this.f9576jtfZsNJMlC.iterator();
        while (it.hasNext()) {
            ((AudioProcessor) it.next()).reset();
        }
        Oo it2 = this.f9578qkFVOXoBRSAaY.iterator();
        while (it2.hasNext()) {
            ((AudioProcessor) it2.next()).reset();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.f9552sNJMlCixm;
        if (audioProcessingPipeline != null) {
            audioProcessingPipeline.m7947fZsNJMl();
        }
        this.f9565YbLdHgwG = false;
        this.f9527RSAaYbLdHg = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f9572MlCixm = audioDeviceInfo == null ? null : new AudioDeviceInfoApi23(audioDeviceInfo);
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f9564EcrQTnpuWeUz;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m9790lCixm(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f9575AaYbLdHgwGPDjtfZ;
        if (audioTrack != null) {
            Api23.m9980zyhKqkFVOX(audioTrack, this.f9572MlCixm);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9830EcrQTnpuWeUzy() {
        if (m9978tfZsNJMlCixm()) {
            return this.f9586Cixm && !mo9831DjtfZs();
        }
        return true;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m9952vIEcrQTnpuWeU() {
        if (this.f9577xm.m10003qkFVOXoB()) {
            this.f9527RSAaYbLdHg = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo9831DjtfZs() {
        if (m9978tfZsNJMlCixm()) {
            return !(Util.f8239zyhKqkFVOX >= 29 && this.f9575AaYbLdHgwGPDjtfZ.isOffloadedPlayback() && this.f9587tfZsNJMlCixm) && this.f9539lCixm.m9893puWeUzyhK(m9963x6428a58a());
        }
        return false;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void m9953hKqkFVOXoB() {
        if (m9978tfZsNJMlCixm()) {
            if (Util.f8239zyhKqkFVOX >= 21) {
                m9951jtfZsNJMl(this.f9575AaYbLdHgwGPDjtfZ, this.f9560sNJMlCixm);
            } else {
                m9936x30d4d93a(this.f9575AaYbLdHgwGPDjtfZ, this.f9560sNJMlCixm);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m9954fZsNJMlCixm(ByteBuffer byteBuffer, long j) throws Exception {
        DefaultAudioSink defaultAudioSink;
        ByteBuffer byteBuffer2;
        int iM9948sNJMlC;
        AudioSink.Listener listener;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f9584Cixm;
            boolean z = true;
            if (byteBuffer3 != null) {
                Assertions.m8063zyhKqkFVOX(byteBuffer3 == byteBuffer);
            } else {
                this.f9584Cixm = byteBuffer;
                if (Util.f8239zyhKqkFVOX < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f9554x6428a58a;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f9554x6428a58a = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f9554x6428a58a, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f9573ixm = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Util.f8239zyhKqkFVOX < 21) {
                int iM9892ixm = this.f9539lCixm.m9892ixm(this.f9549eUzyhK);
                if (iM9892ixm > 0) {
                    iM9948sNJMlC = this.f9575AaYbLdHgwGPDjtfZ.write(this.f9554x6428a58a, this.f9573ixm, Math.min(iRemaining2, iM9892ixm));
                    if (iM9948sNJMlC > 0) {
                        this.f9573ixm += iM9948sNJMlC;
                        byteBuffer.position(byteBuffer.position() + iM9948sNJMlC);
                    }
                } else {
                    iM9948sNJMlC = 0;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f9550SAaYbLdH) {
                Assertions.m8065qkFVOXoBRSAaY(j != -9223372036854775807L);
                if (j == Long.MIN_VALUE) {
                    j = this.f9569zyhK;
                } else {
                    this.f9569zyhK = j;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iM9948sNJMlC = defaultAudioSink.m9966HgwGPDjtf(this.f9575AaYbLdHgwGPDjtfZ, byteBuffer2, iRemaining2, j);
            } else {
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iM9948sNJMlC = m9948sNJMlC(defaultAudioSink.f9575AaYbLdHgwGPDjtfZ, byteBuffer2, iRemaining2);
            }
            defaultAudioSink.f9537Cixm = SystemClock.elapsedRealtime();
            if (iM9948sNJMlC < 0) {
                if (!m9939LdHgwGPDjtfZ(iM9948sNJMlC)) {
                    z = false;
                } else if (m9963x6428a58a() <= 0) {
                    if (m9947YbLdHgwG(defaultAudioSink.f9575AaYbLdHgwGPDjtfZ)) {
                        m9952vIEcrQTnpuWeU();
                    } else {
                        z = false;
                    }
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iM9948sNJMlC, defaultAudioSink.f9577xm.f9607zyhKqkFVOX, z);
                AudioSink.Listener listener2 = defaultAudioSink.f9562ixm;
                if (listener2 != null) {
                    listener2.mo9858RSAaYb(writeException);
                }
                if (writeException.f9441EcrQTnpuWeUz) {
                    defaultAudioSink.f9589hKqkFVOX = AudioCapabilities.f9395ixm;
                    throw writeException;
                }
                defaultAudioSink.f9557RSAaYbLdHgwGP.m10013EcrQTnpuWeUzy(writeException);
                return;
            }
            defaultAudioSink.f9557RSAaYbLdHgwGP.m10014zyhKqkFVOX();
            if (m9947YbLdHgwG(defaultAudioSink.f9575AaYbLdHgwGPDjtfZ)) {
                if (defaultAudioSink.f9555OXoBRSAa > 0) {
                    defaultAudioSink.f9547kFVOXoBRSAaY = false;
                }
                if (defaultAudioSink.f9565YbLdHgwG && (listener = defaultAudioSink.f9562ixm) != null && iM9948sNJMlC < iRemaining2 && !defaultAudioSink.f9547kFVOXoBRSAaY) {
                    listener.mo9864jtfZsNJMlC();
                }
            }
            int i = defaultAudioSink.f9577xm.f9605ixm;
            if (i == 0) {
                defaultAudioSink.f9549eUzyhK += (long) iM9948sNJMlC;
            }
            if (iM9948sNJMlC == iRemaining2) {
                if (i != 0) {
                    Assertions.m8065qkFVOXoBRSAaY(byteBuffer2 == defaultAudioSink.f9540zyhKq);
                    defaultAudioSink.f9555OXoBRSAa += ((long) defaultAudioSink.f9566YbLdHgw) * ((long) defaultAudioSink.f9556YbLdHgwGPDjtfZsN);
                }
                defaultAudioSink.f9584Cixm = null;
            }
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m9955EcrQTnpuW() {
        if (m9978tfZsNJMlCixm()) {
            try {
                this.f9575AaYbLdHgwGPDjtfZ.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f9546zyhKqkFVO.f7627zyhKqkFVOX).setPitch(this.f9546zyhKqkFVO.f7625EcrQTnpuWeUzy).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                Log.m8164lCixm("DefaultAudioSink", "Failed to set playback params", e);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.f9575AaYbLdHgwGPDjtfZ.getPlaybackParams().getSpeed(), this.f9575AaYbLdHgwGPDjtfZ.getPlaybackParams().getPitch());
            this.f9546zyhKqkFVO = playbackParameters;
            this.f9539lCixm.m9891ixm(playbackParameters.f7627zyhKqkFVOX);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo9832RSAaYb() {
        return this.f9546zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m9956() {
        if (this.f9529hKqkFVOXoB >= 300000) {
            this.f9562ixm.mo9866oBRSAaY();
            this.f9529hKqkFVOXoB = 0L;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public AudioOffloadSupport mo9833fZsNJMl(Format format) {
        return this.f9527RSAaYbLdHg ? AudioOffloadSupport.f9419RSAaYb : this.f9581zyhKqkFVOX.mo9931zyhKqkFVOX(format, this.f9544RSAaY);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final AudioTrack m9957xb13f1487(Configuration configuration) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackM10006zyhKqkFVOX = configuration.m10006zyhKqkFVOX(this.f9544RSAaY, this.f9533);
            ExoPlayer.AudioOffloadListener audioOffloadListener = this.f9579OXoBRSAaYbL;
            if (audioOffloadListener == null) {
                return audioTrackM10006zyhKqkFVOX;
            }
            audioOffloadListener.mo8983EcrQTnpuWeUz(m9947YbLdHgwG(audioTrackM10006zyhKqkFVOX));
            return audioTrackM10006zyhKqkFVOX;
        } catch (AudioSink.InitializationException e) {
            AudioSink.Listener listener = this.f9562ixm;
            if (listener != null) {
                listener.mo9858RSAaYb(e);
            }
            throw e;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo9834EcrQTnpuWeU(int i) {
        Assertions.m8065qkFVOXoBRSAaY(Util.f8239zyhKqkFVOX >= 29);
        this.f9528DjtfZs = i;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m9958Cixm(AudioTrack audioTrack) {
        if (this.f9559qkFVOXoB == null) {
            this.f9559qkFVOXoB = new StreamEventCallbackV29();
        }
        this.f9559qkFVOXoB.m10016zyhKqkFVOX(audioTrack);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final long m9959OXoBRS(long j) {
        long jMo7961EcrQTnpuWeUzy = this.f9525EcrQTnpuWeUzy.mo7961EcrQTnpuWeUzy();
        long jM10002lCixm = j + this.f9577xm.m10002lCixm(jMo7961EcrQTnpuWeUzy);
        long j2 = this.f9531EcrQTnpuW;
        if (jMo7961EcrQTnpuWeUzy > j2) {
            long jM10002lCixm2 = this.f9577xm.m10002lCixm(jMo7961EcrQTnpuWeUzy - j2);
            this.f9531EcrQTnpuW = jMo7961EcrQTnpuWeUzy;
            m9973ixm(jM10002lCixm2);
        }
        return jM10002lCixm;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9835lCixm(AudioAttributes audioAttributes) {
        if (this.f9544RSAaY.equals(audioAttributes)) {
            return;
        }
        this.f9544RSAaY = audioAttributes;
        if (this.f9550SAaYbLdH) {
            return;
        }
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f9564EcrQTnpuWeUz;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m9791puWeUzyhK(audioAttributes);
        }
        flush();
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m9960AaYbLdH() {
        AudioProcessingPipeline audioProcessingPipeline = this.f9577xm.f9604lCixm;
        this.f9552sNJMlCixm = audioProcessingPipeline;
        audioProcessingPipeline.m7945EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo9836VOXoBRSAa(Clock clock) {
        this.f9539lCixm.m9887lCixm(clock);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m9961kFVOXoBRSAaY() {
        this.f9561Cixm = 0L;
        this.f9545XoBRSAaYbLdHgw = 0L;
        this.f9549eUzyhK = 0L;
        this.f9555OXoBRSAa = 0L;
        this.f9547kFVOXoBRSAaY = false;
        this.f9566YbLdHgw = 0;
        this.f9585jtfZsNJMlC = new MediaPositionParameters(this.f9546zyhKqkFVO, 0L, 0L);
        this.f9583VOXoBRSAaYb = 0L;
        this.f9571LdHgwGPDjtfZsNJM = null;
        this.f9534fZsNJMl.clear();
        this.f9540zyhKq = null;
        this.f9556YbLdHgwGPDjtfZsN = 0;
        this.f9584Cixm = null;
        this.f9543LdHgwGPDjtfZ = false;
        this.f9586Cixm = false;
        this.f9587tfZsNJMlCixm = false;
        this.f9551ZsNJMlCixm = null;
        this.f9541EcrQTnpuWeU = 0;
        this.f9582oBRSAaY.m10102zyhKq();
        m9960AaYbLdH();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo9837lCixm() {
        this.f9538OXoBRS = true;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m9962SAaYbLdH() {
        if (this.f9543LdHgwGPDjtfZ) {
            return;
        }
        this.f9543LdHgwGPDjtfZ = true;
        this.f9539lCixm.m9899qkFVOXoBRSAaY(m9963x6428a58a());
        if (m9947YbLdHgwG(this.f9575AaYbLdHgwGPDjtfZ)) {
            this.f9587tfZsNJMlCixm = false;
        }
        this.f9575AaYbLdHgwGPDjtfZ.stop();
        this.f9541EcrQTnpuWeU = 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo9839DjtfZsNJMl(PlayerId playerId) {
        this.f9553DjtfZsNJMl = playerId;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final long m9963x6428a58a() {
        Configuration configuration = this.f9577xm;
        return configuration.f9605ixm == 0 ? Util.m8319DjtfZs(this.f9549eUzyhK, configuration.f9602RSAaYb) : this.f9555OXoBRSAa;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m9964OXoBRSAa(long j) {
        PlaybackParameters playbackParametersMo7965oBRSAaY;
        if (m9969qkFVOXoB()) {
            playbackParametersMo7965oBRSAaY = PlaybackParameters.f7622RSAaYb;
        } else {
            playbackParametersMo7965oBRSAaY = m9979oBRSAaYb() ? this.f9525EcrQTnpuWeUzy.mo7965oBRSAaY(this.f9546zyhKqkFVO) : PlaybackParameters.f7622RSAaYb;
            this.f9546zyhKqkFVO = playbackParametersMo7965oBRSAaY;
        }
        PlaybackParameters playbackParameters = playbackParametersMo7965oBRSAaY;
        this.f9530lCixm = m9979oBRSAaYb() ? this.f9525EcrQTnpuWeUzy.mo7963ixm(this.f9530lCixm) : false;
        this.f9534fZsNJMl.add(new MediaPositionParameters(playbackParameters, Math.max(0L, j), this.f9577xm.m10002lCixm(m9963x6428a58a())));
        m9960AaYbLdH();
        AudioSink.Listener listener = this.f9562ixm;
        if (listener != null) {
            listener.onSkipSilenceEnabledChanged(this.f9530lCixm);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo9840RSAaYbLdHgwGP(AudioSink.Listener listener) {
        this.f9562ixm = listener;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m9965Cixm() {
        if (this.f9564EcrQTnpuWeUz != null || this.f9568zyhKqkFVOX == null) {
            return;
        }
        this.f9580JMlC = Looper.myLooper();
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.f9568zyhKqkFVOX, new AudioCapabilitiesReceiver.Listener() { // from class: com.dev47apps.obsdroidcam.㷎h㗤ôⰫK㶭Ï㥸ÂᛳqᮜÍ㱶k㯄F㤜V㿀çᵚO㝥Õ㟙ØᨯX㛫ÞᵭöᑰÒ㹷ä㝠o
            @Override // androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver.Listener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo9798zyhKqkFVOX(AudioCapabilities audioCapabilities) {
                this.f23461zyhKqkFVOX.m9972MlCixm(audioCapabilities);
            }
        }, this.f9544RSAaY, this.f9572MlCixm);
        this.f9564EcrQTnpuWeUz = audioCapabilitiesReceiver;
        this.f9589hKqkFVOX = audioCapabilitiesReceiver.m9793qkFVOXoBRSAaY();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo9841qkFVOXoB(int i) {
        if (this.f9533 != i) {
            this.f9533 = i;
            this.f9526vIEcrQTnpuWeU = i != 0;
            flush();
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final int m9966HgwGPDjtf(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (Util.f8239zyhKqkFVOX >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f9551ZsNJMlCixm == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f9551ZsNJMlCixm = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f9551ZsNJMlCixm.putInt(1431633921);
        }
        if (this.f9541EcrQTnpuWeU == 0) {
            this.f9551ZsNJMlCixm.putInt(4, i);
            this.f9551ZsNJMlCixm.putLong(8, j * 1000);
            this.f9551ZsNJMlCixm.position(0);
            this.f9541EcrQTnpuWeU = i;
        }
        int iRemaining = this.f9551ZsNJMlCixm.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f9551ZsNJMlCixm, iRemaining, 1);
            if (iWrite < 0) {
                this.f9541EcrQTnpuWeU = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM9948sNJMlC = m9948sNJMlC(audioTrack, byteBuffer, i);
        if (iM9948sNJMlC < 0) {
            this.f9541EcrQTnpuWeU = 0;
            return iM9948sNJMlC;
        }
        this.f9541EcrQTnpuWeU -= iM9948sNJMlC;
        return iM9948sNJMlC;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m9967sNJMlCixm() throws Exception {
        ByteBuffer byteBuffer;
        if (this.f9552sNJMlCixm.m7952jtfZsNJMlC()) {
            this.f9552sNJMlCixm.m7950puWeUzyhK();
            m9971zyhK(Long.MIN_VALUE);
            return this.f9552sNJMlCixm.m7954oBRSAaY() && ((byteBuffer = this.f9584Cixm) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f9584Cixm;
        if (byteBuffer2 == null) {
            return true;
        }
        m9954fZsNJMlCixm(byteBuffer2, Long.MIN_VALUE);
        return this.f9584Cixm == null;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m9968xm(int i) {
        return this.f9563ixm && Util.m8316yhKqkFVOX(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public /* synthetic */ void mo9842ixm(long j) {
        AbstractC2604LdHgwGPDjtfZsNJ.m26101zyhKqkFVOX(this, j);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo9843ixm() {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f9564EcrQTnpuWeUz;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m9789fZsNJMl();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo9844EcrQTnpuWeUz(AuxEffectInfo auxEffectInfo) {
        if (this.f9558Cixm.equals(auxEffectInfo)) {
            return;
        }
        int i = auxEffectInfo.f7155zyhKqkFVOX;
        float f = auxEffectInfo.f7154EcrQTnpuWeUzy;
        AudioTrack audioTrack = this.f9575AaYbLdHgwGPDjtfZ;
        if (audioTrack != null) {
            if (this.f9558Cixm.f7155zyhKqkFVOX != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f9575AaYbLdHgwGPDjtfZ.setAuxEffectSendLevel(f);
            }
        }
        this.f9558Cixm = auxEffectInfo;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final boolean m9969qkFVOXoB() {
        Configuration configuration = this.f9577xm;
        return configuration != null && configuration.f9603fZsNJMl && Util.f8239zyhKqkFVOX >= 23;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final long m9970YbLdHgw(long j) {
        while (!this.f9534fZsNJMl.isEmpty() && j >= ((MediaPositionParameters) this.f9534fZsNJMl.getFirst()).f9616ixm) {
            this.f9585jtfZsNJMlC = (MediaPositionParameters) this.f9534fZsNJMl.remove();
        }
        long j2 = j - this.f9585jtfZsNJMlC.f9616ixm;
        if (this.f9534fZsNJMl.isEmpty()) {
            return this.f9585jtfZsNJMlC.f9615EcrQTnpuWeUzy + this.f9525EcrQTnpuWeUzy.mo7964zyhKqkFVOX(j2);
        }
        MediaPositionParameters mediaPositionParameters = (MediaPositionParameters) this.f9534fZsNJMl.getFirst();
        return mediaPositionParameters.f9615EcrQTnpuWeUzy - Util.m8372Cixm(mediaPositionParameters.f9616ixm - j, this.f9585jtfZsNJMlC.f9617zyhKqkFVOX.f7627zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo9845puWeUzyhK(Format format, int i, int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessingPipeline audioProcessingPipeline;
        int i2;
        int i3;
        boolean z;
        int iIntValue;
        int iIntValue2;
        boolean z2;
        int i4;
        int i5;
        int iMo9982zyhKqkFVOX;
        int[] iArr2;
        m9965Cixm();
        int iM8334Cixm = -1;
        if ("audio/raw".equals(format.f7273zyhKq)) {
            Assertions.m8063zyhKqkFVOX(Util.m8413bLdHgwGPDjtfZs(format.f7281jtfZsNJMlC));
            iM8334Cixm = Util.m8334Cixm(format.f7281jtfZsNJMlC, format.f7254RSAaY);
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = new TnpuWeUzyhK.zyhKqkFVOX();
            if (m9968xm(format.f7281jtfZsNJMlC)) {
                zyhkqkfvox.m22179fZsNJMl(this.f9578qkFVOXoBRSAaY);
            } else {
                zyhkqkfvox.m22179fZsNJMl(this.f9576jtfZsNJMlC);
                zyhkqkfvox.m22180lCixm(this.f9525EcrQTnpuWeUzy.mo7962RSAaYb());
            }
            AudioProcessingPipeline audioProcessingPipeline2 = new AudioProcessingPipeline(zyhkqkfvox.m22183YbLdHgwGPDjtfZsN());
            if (audioProcessingPipeline2.equals(this.f9552sNJMlCixm)) {
                audioProcessingPipeline2 = this.f9552sNJMlCixm;
            }
            this.f9582oBRSAaY.m10100RSAaYbLdHgwGP(format.f7256zyhKqkFVO, format.f7247lCixm);
            if (Util.f8239zyhKqkFVOX < 21 && format.f7254RSAaY == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i6 = 0; i6 < 6; i6++) {
                    iArr2[i6] = i6;
                }
            } else {
                iArr2 = iArr;
            }
            this.f9532RSAaYb.m9908qkFVOXoB(iArr2);
            try {
                AudioProcessor.AudioFormat audioFormatM7951zyhKqkFVOX = audioProcessingPipeline2.m7951zyhKqkFVOX(new AudioProcessor.AudioFormat(format));
                int i7 = audioFormatM7951zyhKqkFVOX.f7979ixm;
                i2 = audioFormatM7951zyhKqkFVOX.f7980zyhKqkFVOX;
                int iM8336OXoBRS = Util.m8336OXoBRS(audioFormatM7951zyhKqkFVOX.f7977EcrQTnpuWeUzy);
                int iM8334Cixm2 = Util.m8334Cixm(i7, audioFormatM7951zyhKqkFVOX.f7977EcrQTnpuWeUzy);
                i3 = 0;
                iIntValue = i7;
                iIntValue2 = iM8336OXoBRS;
                z2 = this.f9570YbLdHgwGPDjtfZsN;
                audioProcessingPipeline = audioProcessingPipeline2;
                i4 = iM8334Cixm2;
                z = false;
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw new AudioSink.ConfigurationException(e, format);
            }
        } else {
            audioProcessingPipeline = new AudioProcessingPipeline(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ());
            i2 = format.f7272LdHgwGPDjtfZsNJM;
            AudioOffloadSupport audioOffloadSupportMo9833fZsNJMl = this.f9528DjtfZs != 0 ? mo9833fZsNJMl(format) : AudioOffloadSupport.f9419RSAaYb;
            if (this.f9528DjtfZs == 0 || !audioOffloadSupportMo9833fZsNJMl.f9422zyhKqkFVOX) {
                Pair pairM9773lCixm = this.f9589hKqkFVOX.m9773lCixm(format, this.f9544RSAaY);
                if (pairM9773lCixm == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                i3 = 2;
                z = false;
                iIntValue = ((Integer) pairM9773lCixm.first).intValue();
                iIntValue2 = ((Integer) pairM9773lCixm.second).intValue();
                z2 = this.f9570YbLdHgwGPDjtfZsN;
            } else {
                int iM7651ixm = MimeTypes.m7651ixm((String) Assertions.m8066oBRSAaY(format.f7273zyhKq), format.f7249fZsNJMl);
                int iM8336OXoBRS2 = Util.m8336OXoBRS(format.f7254RSAaY);
                z = audioOffloadSupportMo9833fZsNJMl.f9420EcrQTnpuWeUzy;
                iIntValue = iM7651ixm;
                iIntValue2 = iM8336OXoBRS2;
                z2 = true;
                i3 = 1;
            }
            i4 = iM8334Cixm;
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i3 + ") for: " + format, format);
        }
        if (iIntValue2 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i3 + ") for: " + format, format);
        }
        int i8 = format.f7251lCixm;
        if ("audio/vnd.dts.hd;profile=lbr".equals(format.f7273zyhKq) && i8 == -1) {
            i8 = 768000;
        }
        int i9 = i8;
        if (i != 0) {
            iMo9982zyhKqkFVOX = i;
            i5 = i2;
        } else {
            i5 = i2;
            iMo9982zyhKqkFVOX = this.f9536EcrQTnpuWeU.mo9982zyhKqkFVOX(m9937zyhKq(i2, iIntValue2, iIntValue), iIntValue, i3, i4 != -1 ? i4 : 1, i5, i9, z2 ? 8.0d : 1.0d);
        }
        this.f9527RSAaYbLdHg = false;
        boolean z3 = z;
        int i10 = i3;
        Configuration configuration = new Configuration(format, iM8334Cixm, i10, i4, i5, iIntValue2, iIntValue, iMo9982zyhKqkFVOX, audioProcessingPipeline, z2, z3, this.f9550SAaYbLdH);
        if (m9978tfZsNJMlCixm()) {
            this.f9548lCixm = configuration;
        } else {
            this.f9577xm = configuration;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo9846zyhKqkFVOX(Format format) {
        return mo9838sNJMlCixm(format) != 0;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m9971zyhK(long j) throws Exception {
        ByteBuffer byteBufferM7946RSAaYb;
        if (!this.f9552sNJMlCixm.m7952jtfZsNJMlC()) {
            ByteBuffer byteBuffer = this.f9540zyhKq;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f7975zyhKqkFVOX;
            }
            m9954fZsNJMlCixm(byteBuffer, j);
            return;
        }
        while (!this.f9552sNJMlCixm.m7954oBRSAaY()) {
            do {
                byteBufferM7946RSAaYb = this.f9552sNJMlCixm.m7946RSAaYb();
                if (byteBufferM7946RSAaYb.hasRemaining()) {
                    m9954fZsNJMlCixm(byteBufferM7946RSAaYb, j);
                } else {
                    ByteBuffer byteBuffer2 = this.f9540zyhKq;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f9552sNJMlCixm.m7948lCixm(this.f9540zyhKq);
                    }
                }
            } while (!byteBufferM7946RSAaYb.hasRemaining());
            return;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo9847YbLdHgwGPDjtfZsN() {
        if (!this.f9586Cixm && m9978tfZsNJMlCixm() && m9967sNJMlCixm()) {
            m9962SAaYbLdH();
            this.f9586Cixm = true;
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m9972MlCixm(AudioCapabilities audioCapabilities) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f9580JMlC;
        if (looper == looperMyLooper) {
            if (audioCapabilities.equals(this.f9589hKqkFVOX)) {
                return;
            }
            this.f9589hKqkFVOX = audioCapabilities;
            AudioSink.Listener listener = this.f9562ixm;
            if (listener != null) {
                listener.mo9862puWeUzyhK();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m9973ixm(long j) {
        this.f9529hKqkFVOXoB += j;
        if (this.f9588jtfZsNJMl == null) {
            this.f9588jtfZsNJMl = new Handler(Looper.myLooper());
        }
        this.f9588jtfZsNJMl.removeCallbacksAndMessages(null);
        this.f9588jtfZsNJMl.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.ㅤiㄳx㭭m㝬Ëᰐë㿲㦱㳝㨉㓾ⵞㅾẰモ㿓Ⲝ
            @Override // java.lang.Runnable
            public final void run() {
                this.f22415hKqkFVOX.m9956();
            }
        }, 100L);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo9848zyhKq(int i, int i2) {
        Configuration configuration;
        AudioTrack audioTrack = this.f9575AaYbLdHgwGPDjtfZ;
        if (audioTrack == null || !m9947YbLdHgwG(audioTrack) || (configuration = this.f9577xm) == null || !configuration.f9608YbLdHgwGPDjtfZsN) {
            return;
        }
        this.f9575AaYbLdHgwGPDjtfZ.setOffloadDelayPadding(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public boolean mo9849AaYbLdHgwGPDjtfZ(ByteBuffer byteBuffer, long j, int i) throws Exception {
        ByteBuffer byteBuffer2 = this.f9540zyhKq;
        Assertions.m8063zyhKqkFVOX(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f9548lCixm != null) {
            if (!m9967sNJMlCixm()) {
                return false;
            }
            if (this.f9548lCixm.m10004ixm(this.f9577xm)) {
                this.f9577xm = this.f9548lCixm;
                this.f9548lCixm = null;
                AudioTrack audioTrack = this.f9575AaYbLdHgwGPDjtfZ;
                if (audioTrack != null && m9947YbLdHgwG(audioTrack) && this.f9577xm.f9608YbLdHgwGPDjtfZsN) {
                    if (this.f9575AaYbLdHgwGPDjtfZ.getPlayState() == 3) {
                        this.f9575AaYbLdHgwGPDjtfZ.setOffloadEndOfStream();
                        this.f9539lCixm.m9894zyhKqkFVOX();
                    }
                    AudioTrack audioTrack2 = this.f9575AaYbLdHgwGPDjtfZ;
                    Format format = this.f9577xm.f9607zyhKqkFVOX;
                    audioTrack2.setOffloadDelayPadding(format.f7256zyhKqkFVO, format.f7247lCixm);
                    this.f9547kFVOXoBRSAaY = true;
                }
            } else {
                m9962SAaYbLdH();
                if (mo9831DjtfZs()) {
                    return false;
                }
                flush();
            }
            m9964OXoBRSAa(j);
        }
        if (!m9978tfZsNJMlCixm()) {
            try {
                if (!m9977Cixm()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e) {
                if (e.f9436EcrQTnpuWeUz) {
                    throw e;
                }
                this.f9574zyhKq.m10013EcrQTnpuWeUzy(e);
                return false;
            }
        }
        this.f9574zyhKq.m10014zyhKqkFVOX();
        if (this.f9535xb13f1487) {
            this.f9583VOXoBRSAaYb = Math.max(0L, j);
            this.f9538OXoBRS = false;
            this.f9535xb13f1487 = false;
            if (m9969qkFVOXoB()) {
                m9955EcrQTnpuW();
            }
            m9964OXoBRSAa(j);
            if (this.f9565YbLdHgwG) {
                mo9852qkFVOXoBRSAaY();
            }
        }
        if (!this.f9539lCixm.m9895YbLdHgwGPDjtfZsN(m9963x6428a58a())) {
            return false;
        }
        if (this.f9540zyhKq == null) {
            Assertions.m8063zyhKqkFVOX(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            Configuration configuration = this.f9577xm;
            if (configuration.f9605ixm != 0 && this.f9566YbLdHgw == 0) {
                int iM9945YbLdHgwGPDjtfZsN = m9945YbLdHgwGPDjtfZsN(configuration.f9610qkFVOXoBRSAaY, byteBuffer);
                this.f9566YbLdHgw = iM9945YbLdHgwGPDjtfZsN;
                if (iM9945YbLdHgwGPDjtfZsN == 0) {
                    return true;
                }
            }
            if (this.f9571LdHgwGPDjtfZsNJM != null) {
                if (!m9967sNJMlCixm()) {
                    return false;
                }
                m9964OXoBRSAa(j);
                this.f9571LdHgwGPDjtfZsNJM = null;
            }
            long jM10000DjtfZs = this.f9583VOXoBRSAaYb + this.f9577xm.m10000DjtfZs(m9976Cixm() - this.f9582oBRSAaY.m10101qkFVOXoB());
            if (!this.f9538OXoBRS && Math.abs(jM10000DjtfZs - j) > 200000) {
                AudioSink.Listener listener = this.f9562ixm;
                if (listener != null) {
                    listener.mo9858RSAaYb(new AudioSink.UnexpectedDiscontinuityException(j, jM10000DjtfZs));
                }
                this.f9538OXoBRS = true;
            }
            if (this.f9538OXoBRS) {
                if (!m9967sNJMlCixm()) {
                    return false;
                }
                long j2 = j - jM10000DjtfZs;
                this.f9583VOXoBRSAaYb += j2;
                this.f9538OXoBRS = false;
                m9964OXoBRSAa(j);
                AudioSink.Listener listener2 = this.f9562ixm;
                if (listener2 != null && j2 != 0) {
                    listener2.mo9860lCixm();
                }
            }
            if (this.f9577xm.f9605ixm == 0) {
                this.f9561Cixm += (long) byteBuffer.remaining();
            } else {
                this.f9545XoBRSAaYbLdHgw += ((long) this.f9566YbLdHgw) * ((long) i);
            }
            this.f9540zyhKq = byteBuffer;
            this.f9556YbLdHgwGPDjtfZsN = i;
        }
        m9971zyhK(j);
        if (!this.f9540zyhKq.hasRemaining()) {
            this.f9540zyhKq = null;
            this.f9556YbLdHgwGPDjtfZsN = 0;
            return true;
        }
        if (!this.f9539lCixm.m9884fZsNJMl(m9963x6428a58a())) {
            return false;
        }
        Log.m8166puWeUzyhK("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9850jtfZsNJMlC(float f) {
        if (this.f9560sNJMlCixm != f) {
            this.f9560sNJMlCixm = f;
            m9953hKqkFVOXoB();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo9851xm() {
        Assertions.m8065qkFVOXoBRSAaY(Util.f8239zyhKqkFVOX >= 21);
        Assertions.m8065qkFVOXoBRSAaY(this.f9526vIEcrQTnpuWeU);
        if (this.f9550SAaYbLdH) {
            return;
        }
        this.f9550SAaYbLdH = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9852qkFVOXoBRSAaY() {
        this.f9565YbLdHgwG = true;
        if (m9978tfZsNJMlCixm()) {
            this.f9539lCixm.m9898xm();
            this.f9575AaYbLdHgwGPDjtfZ.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo9853OXoBRSAaYbL() {
        if (this.f9550SAaYbLdH) {
            this.f9550SAaYbLdH = false;
            flush();
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m9974JMlC(PlaybackParameters playbackParameters) {
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, -9223372036854775807L, -9223372036854775807L);
        if (m9978tfZsNJMlCixm()) {
            this.f9571LdHgwGPDjtfZsNJM = mediaPositionParameters;
        } else {
            this.f9585jtfZsNJMlC = mediaPositionParameters;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public long mo9854zyhKqkFVOX(boolean z) {
        if (!m9978tfZsNJMlCixm() || this.f9535xb13f1487) {
            return Long.MIN_VALUE;
        }
        return m9959OXoBRS(m9970YbLdHgw(Math.min(this.f9539lCixm.m9883RSAaYb(z), this.f9577xm.m10002lCixm(m9963x6428a58a()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo9855oBRSAaY(PlaybackParameters playbackParameters) {
        this.f9546zyhKqkFVO = new PlaybackParameters(Util.m8371RSAaYbLdHgwGP(playbackParameters.f7627zyhKqkFVOX, 0.1f, 8.0f), Util.m8371RSAaYbLdHgwGP(playbackParameters.f7625EcrQTnpuWeUzy, 0.1f, 8.0f));
        if (m9969qkFVOXoB()) {
            m9955EcrQTnpuW();
        } else {
            m9974JMlC(playbackParameters);
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final AudioTrack m9975VOXoBRSAaYb() throws AudioSink.InitializationException {
        try {
            return m9957xb13f1487((Configuration) Assertions.m8066oBRSAaY(this.f9577xm));
        } catch (AudioSink.InitializationException e) {
            Configuration configuration = this.f9577xm;
            if (configuration.f9606puWeUzyhK > 1000000) {
                Configuration configurationM10001RSAaYb = configuration.m10001RSAaYb(1000000);
                try {
                    AudioTrack audioTrackM9957xb13f1487 = m9957xb13f1487(configurationM10001RSAaYb);
                    this.f9577xm = configurationM10001RSAaYb;
                    return audioTrackM9957xb13f1487;
                } catch (AudioSink.InitializationException e2) {
                    e.addSuppressed(e2);
                    m9952vIEcrQTnpuWeU();
                    throw e;
                }
            }
            m9952vIEcrQTnpuWeU();
            throw e;
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final long m9976Cixm() {
        Configuration configuration = this.f9577xm;
        return configuration.f9605ixm == 0 ? this.f9561Cixm / ((long) configuration.f9600EcrQTnpuWeUzy) : this.f9545XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m9977Cixm() throws AudioSink.InitializationException {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver;
        PlayerId playerId;
        if (!this.f9567puWeUzyhK.m8094oBRSAaY()) {
            return false;
        }
        AudioTrack audioTrackM9975VOXoBRSAaYb = m9975VOXoBRSAaYb();
        this.f9575AaYbLdHgwGPDjtfZ = audioTrackM9975VOXoBRSAaYb;
        if (m9947YbLdHgwG(audioTrackM9975VOXoBRSAaYb)) {
            m9958Cixm(this.f9575AaYbLdHgwGPDjtfZ);
            Configuration configuration = this.f9577xm;
            if (configuration.f9608YbLdHgwGPDjtfZsN) {
                AudioTrack audioTrack = this.f9575AaYbLdHgwGPDjtfZ;
                Format format = configuration.f9607zyhKqkFVOX;
                audioTrack.setOffloadDelayPadding(format.f7256zyhKqkFVO, format.f7247lCixm);
            }
        }
        int i = Util.f8239zyhKqkFVOX;
        if (i >= 31 && (playerId = this.f9553DjtfZsNJMl) != null) {
            Api31.m9981zyhKqkFVOX(this.f9575AaYbLdHgwGPDjtfZ, playerId);
        }
        this.f9533 = this.f9575AaYbLdHgwGPDjtfZ.getAudioSessionId();
        AudioTrackPositionTracker audioTrackPositionTracker = this.f9539lCixm;
        AudioTrack audioTrack2 = this.f9575AaYbLdHgwGPDjtfZ;
        Configuration configuration2 = this.f9577xm;
        audioTrackPositionTracker.m9889DjtfZsNJMl(audioTrack2, configuration2.f9605ixm == 2, configuration2.f9610qkFVOXoBRSAaY, configuration2.f9602RSAaYb, configuration2.f9606puWeUzyhK);
        m9953hKqkFVOXoB();
        int i2 = this.f9558Cixm.f7155zyhKqkFVOX;
        if (i2 != 0) {
            this.f9575AaYbLdHgwGPDjtfZ.attachAuxEffect(i2);
            this.f9575AaYbLdHgwGPDjtfZ.setAuxEffectSendLevel(this.f9558Cixm.f7154EcrQTnpuWeUzy);
        }
        AudioDeviceInfoApi23 audioDeviceInfoApi23 = this.f9572MlCixm;
        if (audioDeviceInfoApi23 != null && i >= 23) {
            Api23.m9980zyhKqkFVOX(this.f9575AaYbLdHgwGPDjtfZ, audioDeviceInfoApi23);
            AudioCapabilitiesReceiver audioCapabilitiesReceiver2 = this.f9564EcrQTnpuWeUz;
            if (audioCapabilitiesReceiver2 != null) {
                audioCapabilitiesReceiver2.m9790lCixm(this.f9572MlCixm.f9418zyhKqkFVOX);
            }
        }
        if (i >= 24 && (audioCapabilitiesReceiver = this.f9564EcrQTnpuWeUz) != null) {
            this.f9542VOXoBRSAa = new OnRoutingChangedListenerApi24(this.f9575AaYbLdHgwGPDjtfZ, audioCapabilitiesReceiver);
        }
        this.f9535xb13f1487 = true;
        AudioSink.Listener listener = this.f9562ixm;
        if (listener != null) {
            listener.mo9863zyhKqkFVOX(this.f9577xm.m9999EcrQTnpuWeUzy());
        }
        return true;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final boolean m9978tfZsNJMlCixm() {
        return this.f9575AaYbLdHgwGPDjtfZ != null;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m9979oBRSAaYb() {
        if (this.f9550SAaYbLdH) {
            return false;
        }
        Configuration configuration = this.f9577xm;
        return configuration.f9605ixm == 0 && !m9968xm(configuration.f9607zyhKqkFVOX.f7281jtfZsNJMlC);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo9856hKqkFVOX(boolean z) {
        this.f9530lCixm = z;
        m9974JMlC(m9969qkFVOXoB() ? PlaybackParameters.f7622RSAaYb : this.f9546zyhKqkFVO);
    }

    public DefaultAudioSink(Builder builder) {
        Context context = builder.f9596zyhKqkFVOX;
        this.f9568zyhKqkFVOX = context;
        AudioAttributes audioAttributes = AudioAttributes.f7141qkFVOXoBRSAaY;
        this.f9544RSAaY = audioAttributes;
        this.f9589hKqkFVOX = context != null ? AudioCapabilities.m9771oBRSAaY(context, audioAttributes, null) : builder.f9591EcrQTnpuWeUzy;
        this.f9525EcrQTnpuWeUzy = builder.f9594ixm;
        int i = Util.f8239zyhKqkFVOX;
        this.f9563ixm = i >= 21 && builder.f9592RSAaYb;
        this.f9570YbLdHgwGPDjtfZsN = i >= 23 && builder.f9599oBRSAaY;
        this.f9528DjtfZs = 0;
        this.f9536EcrQTnpuWeU = builder.f9598qkFVOXoBRSAaY;
        this.f9581zyhKqkFVOX = (AudioOffloadSupportProvider) Assertions.m8066oBRSAaY(builder.f9595puWeUzyhK);
        ConditionVariable conditionVariable = new ConditionVariable(Clock.f8126zyhKqkFVOX);
        this.f9567puWeUzyhK = conditionVariable;
        conditionVariable.m8093jtfZsNJMlC();
        this.f9539lCixm = new AudioTrackPositionTracker(new PositionTrackerListener());
        ChannelMappingAudioProcessor channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.f9532RSAaYb = channelMappingAudioProcessor;
        TrimmingAudioProcessor trimmingAudioProcessor = new TrimmingAudioProcessor();
        this.f9582oBRSAaY = trimmingAudioProcessor;
        this.f9576jtfZsNJMlC = TnpuWeUzyhK.m22166LdHgwGPDjtfZsNJM(new ToInt16PcmAudioProcessor(), channelMappingAudioProcessor, trimmingAudioProcessor);
        this.f9578qkFVOXoBRSAaY = TnpuWeUzyhK.m22172hKqkFVOX(new ToFloatPcmAudioProcessor());
        this.f9560sNJMlCixm = 1.0f;
        this.f9533 = 0;
        this.f9558Cixm = new AuxEffectInfo(0, 0.0f);
        PlaybackParameters playbackParameters = PlaybackParameters.f7622RSAaYb;
        this.f9585jtfZsNJMlC = new MediaPositionParameters(playbackParameters, 0L, 0L);
        this.f9546zyhKqkFVO = playbackParameters;
        this.f9530lCixm = false;
        this.f9534fZsNJMl = new ArrayDeque();
        this.f9574zyhKq = new PendingExceptionHolder(100L);
        this.f9557RSAaYbLdHgwGP = new PendingExceptionHolder(100L);
        this.f9579OXoBRSAaYbL = builder.f9593lCixm;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public int mo9838sNJMlCixm(Format format) {
        m9965Cixm();
        if ("audio/raw".equals(format.f7273zyhKq)) {
            if (!Util.m8413bLdHgwGPDjtfZs(format.f7281jtfZsNJMlC)) {
                Log.m8166puWeUzyhK("DefaultAudioSink", bSkeQy.UGuLZCnj + format.f7281jtfZsNJMlC);
                return 0;
            }
            int i = format.f7281jtfZsNJMlC;
            if (i == 2 || (this.f9563ixm && i == 4)) {
                return 2;
            }
            return 1;
        }
        if (!this.f9589hKqkFVOX.m9774YbLdHgwGPDjtfZsN(format, this.f9544RSAaY)) {
            return 0;
        }
        return 2;
    }

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public AudioCapabilities f9591EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f9592RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public ExoPlayer.AudioOffloadListener f9593lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public androidx.media3.common.audio.AudioProcessorChain f9594ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public AudioOffloadSupportProvider f9595puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f9596zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f9597jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public AudioTrackBufferSizeProvider f9598qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f9599oBRSAaY;

        @Deprecated
        public Builder() {
            this.f9596zyhKqkFVOX = null;
            this.f9591EcrQTnpuWeUzy = AudioCapabilities.f9395ixm;
            this.f9598qkFVOXoBRSAaY = AudioTrackBufferSizeProvider.f9590zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Builder m9991DjtfZs(AudioProcessor[] audioProcessorArr) {
            Assertions.m8066oBRSAaY(audioProcessorArr);
            return m9995YbLdHgwGPDjtfZsN(new DefaultAudioProcessorChain(audioProcessorArr));
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Builder m9992fZsNJMl(AudioCapabilities audioCapabilities) {
            Assertions.m8066oBRSAaY(audioCapabilities);
            this.f9591EcrQTnpuWeUzy = audioCapabilities;
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public DefaultAudioSink m9993lCixm() {
            Assertions.m8065qkFVOXoBRSAaY(!this.f9597jtfZsNJMlC);
            this.f9597jtfZsNJMlC = true;
            if (this.f9594ixm == null) {
                this.f9594ixm = new DefaultAudioProcessorChain(new AudioProcessor[0]);
            }
            if (this.f9595puWeUzyhK == null) {
                this.f9595puWeUzyhK = new DefaultAudioOffloadSupportProvider(this.f9596zyhKqkFVOX);
            }
            return new DefaultAudioSink(this);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Builder m9994qkFVOXoB(boolean z) {
            this.f9599oBRSAaY = z;
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Builder m9995YbLdHgwGPDjtfZsN(androidx.media3.common.audio.AudioProcessorChain audioProcessorChain) {
            Assertions.m8066oBRSAaY(audioProcessorChain);
            this.f9594ixm = audioProcessorChain;
            return this;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Builder m9996zyhKq(boolean z) {
            this.f9592RSAaYb = z;
            return this;
        }

        public Builder(Context context) {
            this.f9596zyhKqkFVOX = context;
            this.f9591EcrQTnpuWeUzy = AudioCapabilities.f9395ixm;
            this.f9598qkFVOXoBRSAaY = AudioTrackBufferSizeProvider.f9590zyhKqkFVOX;
        }
    }
}
