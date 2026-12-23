package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.OggOpusAudioPacketizer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.FrameworkCryptoConfig;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.OpusUtil;
import com.dev47apps.obsdroidcam.AbstractC1586lCixm;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public static final byte[] f9930xad4fce11 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public boolean f9931GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public Format f9932vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public boolean f9933yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public float f9934RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public boolean f9935yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public boolean f9936sNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public MediaFormat f9937hKqkFVOXoB;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public boolean f9938lCixm;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public boolean f9939fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public Format f9940EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Format f9941;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public float f9942x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public boolean f9943lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean f9944LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public long f9945Cixm;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public int f9946kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public ArrayDeque f9947AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean f9948zyhKq;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public int f9949fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public boolean f9950JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final MediaCodec.BufferInfo f9951LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public long f9952puWeUzyh;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public boolean f9953NJMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public boolean f9954tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public float f9955kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public Renderer.WakeupListener f9956SAaYbLdH;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public boolean f9957TnpuWeUzyhK;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public int f9958hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean f9959XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public boolean f9960zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final DecoderInputBuffer f9961x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final float f9962YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public long f9963RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public DrmSession f9964Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f9965HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final MediaCodecSelector f9966sNJMlCixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public MediaCodecInfo f9967xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public long f9968qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final OggOpusAudioPacketizer f9969YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f9970qkFVOXoB;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public ByteBuffer f9971EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public MediaCrypto f9972zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public int f9973EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public boolean f9974npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public boolean f9975qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean f9976sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public DrmSession f9977MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final DecoderInputBuffer f9978ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public boolean f9979Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public boolean f9980;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean f9981HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public ExoPlaybackException f9982sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public OutputStreamInfo f9983sNJMlCi;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public MediaCodecAdapter f9984JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public boolean f9985Cixm;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public DecoderCounters f9986DjtfZsNJ;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public boolean f9987bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final MediaCodecAdapter.Factory f9988VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final DecoderInputBuffer f9989Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final BatchBuffer f9990Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final ArrayDeque f9991tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public int f9992fZsNJMl;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public long f9993OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean f9994oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public DecoderInitializationException f9995oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f9996jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public boolean f9997x9b5a29ab;

    public static final class Api21 {
        private Api21() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m10485zyhKqkFVOX(MediaCodecAdapter mediaCodecAdapter, MediaCodecRendererCodecAdapterListener mediaCodecRendererCodecAdapterListener) {
            return mediaCodecAdapter.mo10324oBRSAaY(mediaCodecRendererCodecAdapterListener);
        }
    }

    public static final class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m10486zyhKqkFVOX(MediaCodecAdapter.Configuration configuration, PlayerId playerId) {
            LogSessionId logSessionIdM9762zyhKqkFVOX = playerId.m9762zyhKqkFVOX();
            if (logSessionIdM9762zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.f9909EcrQTnpuWeUzy.setString("log-session-id", logSessionIdM9762zyhKqkFVOX.getStringId());
        }
    }

    public final class MediaCodecRendererCodecAdapterListener implements MediaCodecAdapter.OnBufferAvailableListener {
        public MediaCodecRendererCodecAdapterListener() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnBufferAvailableListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10375EcrQTnpuWeUzy() {
            if (MediaCodecRenderer.this.f9956SAaYbLdH != null) {
                MediaCodecRenderer.this.f9956SAaYbLdH.mo9237EcrQTnpuWeUzy();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnBufferAvailableListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10376zyhKqkFVOX() {
            if (MediaCodecRenderer.this.f9956SAaYbLdH != null) {
                MediaCodecRenderer.this.f9956SAaYbLdH.mo9237EcrQTnpuWeUzy();
            }
        }
    }

    public static final class OutputStreamInfo {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final OutputStreamInfo f10004oBRSAaY = new OutputStreamInfo(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f10005EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final TimedValueQueue f10006RSAaYb = new TimedValueQueue();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f10007ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f10008zyhKqkFVOX;

        public OutputStreamInfo(long j, long j2, long j3) {
            this.f10008zyhKqkFVOX = j;
            this.f10005EcrQTnpuWeUzy = j2;
            this.f10007ixm = j3;
        }
    }

    public MediaCodecRenderer(int i, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, float f) {
        super(i);
        this.f9988VOXoBRSAaYb = factory;
        this.f9966sNJMlCixm = (MediaCodecSelector) Assertions.m8066oBRSAaY(mediaCodecSelector);
        this.f9948zyhKq = z;
        this.f9962YbLdHgwGPDjtfZsN = f;
        this.f9989Cixm = DecoderInputBuffer.m8793hKqkFVOX();
        this.f9961x6428a58a = new DecoderInputBuffer(0);
        this.f9978ixm = new DecoderInputBuffer(2);
        BatchBuffer batchBuffer = new BatchBuffer();
        this.f9990Cixm = batchBuffer;
        this.f9951LdHgwGPDjtfZ = new MediaCodec.BufferInfo();
        this.f9934RSAaYbLdHg = 1.0f;
        this.f9955kFVOXoBRSAaY = 1.0f;
        this.f9945Cixm = -9223372036854775807L;
        this.f9991tfZsNJMlCixm = new ArrayDeque();
        this.f9983sNJMlCi = OutputStreamInfo.f10004oBRSAaY;
        batchBuffer.m8798xm(0);
        batchBuffer.f8649RSAaY.order(ByteOrder.nativeOrder());
        this.f9969YbLdHgwG = new OggOpusAudioPacketizer();
        this.f9942x30d4d93a = -1.0f;
        this.f9970qkFVOXoB = 0;
        this.f9992fZsNJMl = 0;
        this.f9949fZsNJMlCix = -1;
        this.f9958hKqkFVO = -1;
        this.f9952puWeUzyh = -9223372036854775807L;
        this.f9968qkFVOXoBRSAaY = -9223372036854775807L;
        this.f9963RSAaYbLdHgwGPDjt = -9223372036854775807L;
        this.f9993OXoBRSAaYbLdHg = -9223372036854775807L;
        this.f9973EcrQTnpuWeUzy = 0;
        this.f9946kFVOXoB = 0;
        this.f9986DjtfZsNJ = new DecoderCounters();
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    private boolean m10415yhKqkFVOX() throws ExoPlaybackException {
        int i;
        if (this.f9984JMlC == null || (i = this.f9973EcrQTnpuWeUzy) == 2 || this.f9980) {
            return false;
        }
        if (i == 0 && m10476bLdHgwGPDj()) {
            m10456HgwGPDjtf();
        }
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.m8066oBRSAaY(this.f9984JMlC);
        if (this.f9949fZsNJMlCix < 0) {
            int iMo10311fZsNJMl = mediaCodecAdapter.mo10311fZsNJMl();
            this.f9949fZsNJMlCix = iMo10311fZsNJMl;
            if (iMo10311fZsNJMl < 0) {
                return false;
            }
            this.f9961x6428a58a.f8649RSAaY = mediaCodecAdapter.mo10320zyhKq(iMo10311fZsNJMl);
            this.f9961x6428a58a.mo8780YbLdHgwGPDjtfZsN();
        }
        if (this.f9973EcrQTnpuWeUzy == 1) {
            if (!this.f9981HgwGPDjtfZsNJMl) {
                this.f9974npuWeUzy = true;
                mediaCodecAdapter.mo10308EcrQTnpuWeUzy(this.f9949fZsNJMlCix, 0, 0, 0L, 4);
                m10483ZsNJMlCi();
            }
            this.f9973EcrQTnpuWeUzy = 2;
            return false;
        }
        if (this.f9987bLdHgwGPDjtfZs) {
            this.f9987bLdHgwGPDjtfZs = false;
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY);
            byte[] bArr = f9930xad4fce11;
            byteBuffer.put(bArr);
            mediaCodecAdapter.mo10308EcrQTnpuWeUzy(this.f9949fZsNJMlCix, 0, bArr.length, 0L, 0);
            m10483ZsNJMlCi();
            this.f9957TnpuWeUzyhK = true;
            return true;
        }
        if (this.f9992fZsNJMl == 1) {
            for (int i2 = 0; i2 < ((Format) Assertions.m8066oBRSAaY(this.f9940EcrQTnpuW)).f7279zyhKqkFVOX.size(); i2++) {
                ((ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY)).put((byte[]) this.f9940EcrQTnpuW.f7279zyhKqkFVOX.get(i2));
            }
            this.f9992fZsNJMl = 2;
        }
        int iPosition = ((ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY)).position();
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        try {
            int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9961x6428a58a, 0);
            if (iM8878Cixm == -3) {
                if (mo8855DjtfZs()) {
                    this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
                }
                return false;
            }
            if (iM8878Cixm == -5) {
                if (this.f9992fZsNJMl == 2) {
                    this.f9961x6428a58a.mo8780YbLdHgwGPDjtfZsN();
                    this.f9992fZsNJMl = 1;
                }
                mo10046xb6ca75cb(formatHolderM8875OXoBRSAa);
                return true;
            }
            if (this.f9961x6428a58a.m8776EcrQTnpuWeU()) {
                this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
                if (this.f9992fZsNJMl == 2) {
                    this.f9961x6428a58a.mo8780YbLdHgwGPDjtfZsN();
                    this.f9992fZsNJMl = 1;
                }
                this.f9980 = true;
                if (!this.f9957TnpuWeUzyhK) {
                    m10419xa7fb02d5();
                    return false;
                }
                try {
                    if (!this.f9981HgwGPDjtfZsNJMl) {
                        this.f9974npuWeUzy = true;
                        mediaCodecAdapter.mo10308EcrQTnpuWeUzy(this.f9949fZsNJMlCix, 0, 0, 0L, 4);
                        m10483ZsNJMlCi();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw m8863EcrQTnpuWeU(e, this.f9932vIEcrQTnpuWeU, Util.m8420Cixm(e.getErrorCode()));
                }
            }
            if (!this.f9957TnpuWeUzyhK && !this.f9961x6428a58a.m8781OXoBRSAaYbL()) {
                this.f9961x6428a58a.mo8780YbLdHgwGPDjtfZsN();
                if (this.f9992fZsNJMl == 2) {
                    this.f9992fZsNJMl = 1;
                }
                return true;
            }
            boolean zM8797AaYbLdHgwGPDjtfZ = this.f9961x6428a58a.m8797AaYbLdHgwGPDjtfZ();
            if (zM8797AaYbLdHgwGPDjtfZ) {
                this.f9961x6428a58a.f8648VOXoBRSAa.m8783EcrQTnpuWeUzy(iPosition);
            }
            if (this.f9939fZsNJMlCixm && !zM8797AaYbLdHgwGPDjtfZ) {
                NalUnitUtil.m8444EcrQTnpuWeUzy((ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY));
                if (((ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY)).position() == 0) {
                    return true;
                }
                this.f9939fZsNJMlCixm = false;
            }
            long j = this.f9961x6428a58a.f8654jtfZsNJMlC;
            if (this.f9936sNJMl) {
                if (this.f9991tfZsNJMlCixm.isEmpty()) {
                    this.f9983sNJMlCi.f10006RSAaYb.m8296zyhKqkFVOX(j, (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU));
                } else {
                    ((OutputStreamInfo) this.f9991tfZsNJMlCixm.peekLast()).f10006RSAaYb.m8296zyhKqkFVOX(j, (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU));
                }
                this.f9936sNJMl = false;
            }
            this.f9968qkFVOXoBRSAaY = Math.max(this.f9968qkFVOXoBRSAaY, j);
            if (mo8855DjtfZs() || this.f9961x6428a58a.m8777DjtfZsNJMl()) {
                this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
            }
            this.f9961x6428a58a.m8795sNJMlCixm();
            if (this.f9961x6428a58a.m8778qkFVOXoB()) {
                mo10056npuWeUzy(this.f9961x6428a58a);
            }
            mo10484ixm(this.f9961x6428a58a);
            int iMo10442fZsNJMlCix = mo10442fZsNJMlCix(this.f9961x6428a58a);
            try {
                if (zM8797AaYbLdHgwGPDjtfZ) {
                    ((MediaCodecAdapter) Assertions.m8066oBRSAaY(mediaCodecAdapter)).mo10310RSAaYb(this.f9949fZsNJMlCix, 0, this.f9961x6428a58a.f8648VOXoBRSAa, j, iMo10442fZsNJMlCix);
                } else {
                    ((MediaCodecAdapter) Assertions.m8066oBRSAaY(mediaCodecAdapter)).mo10308EcrQTnpuWeUzy(this.f9949fZsNJMlCix, 0, ((ByteBuffer) Assertions.m8066oBRSAaY(this.f9961x6428a58a.f8649RSAaY)).limit(), j, iMo10442fZsNJMlCix);
                }
                m10483ZsNJMlCi();
                this.f9957TnpuWeUzyhK = true;
                this.f9992fZsNJMl = 0;
                this.f9986DjtfZsNJ.f8726ixm++;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw m8863EcrQTnpuWeU(e2, this.f9932vIEcrQTnpuWeU, Util.m8420Cixm(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e3) {
            mo10052xb182ba07(e3);
            m10477hKqkFVOX(0);
            m10475bLdHgwGPDjtfZs();
            return true;
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static boolean m10416hKqkFVOXoB(String str) {
        if (Util.f8239zyhKqkFVOX >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(Util.f8237ixm)) {
            return false;
        }
        String str2 = Util.f8229EcrQTnpuWeUzy;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static boolean m10417EcrQTnpuW(String str, Format format) {
        return Util.f8239zyhKqkFVOX < 21 && format.f7279zyhKqkFVOX.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static boolean m10418x30d4d93a(String str) {
        return Util.f8239zyhKqkFVOX == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    private void m10419xa7fb02d5() throws ExoPlaybackException {
        int i = this.f9946kFVOXoB;
        if (i == 1) {
            m10475bLdHgwGPDjtfZs();
            return;
        }
        if (i == 2) {
            m10475bLdHgwGPDjtfZs();
            m10445YbLdHgwGPDjtf();
        } else if (i == 3) {
            m10465fZsNJMlCixm();
        } else {
            this.f9931GPDjtfZsNJMl = true;
            mo10054sNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    private void m10420EcrQTnpuWeUzy(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f9977MlCixm, drmSession);
        this.f9977MlCixm = drmSession;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static boolean m10421AaYbLdH(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f9924zyhKqkFVOX;
        int i = Util.f8239zyhKqkFVOX;
        if (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Util.f8237ixm) && "AFTS".equals(Util.f8231RSAaYb) && mediaCodecInfo.f9927qkFVOXoBRSAaY;
        }
        return true;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static boolean m10422xm(String str) {
        return Util.f8239zyhKqkFVOX == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public static boolean m10424sNJMlCi(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public static boolean m10425DjtfZsNJ(IllegalStateException illegalStateException) {
        if (Util.f8239zyhKqkFVOX >= 21 && m10424sNJMlCi(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public static boolean m10426oBRSAaYbLdHgw(Format format) {
        int i = format.f7258eUzyhK;
        return i == 0 || i == 2;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public static boolean m10427OXoBRSAaYbLdHg(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static boolean m10428oBRSAaYb(String str) {
        if (Util.f8239zyhKqkFVOX == 19 && Util.f8231RSAaYb.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static boolean m10429jtfZsNJMl(String str) {
        int i = Util.f8239zyhKqkFVOX;
        if (i <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i != 19) {
            return false;
        }
        String str2 = Util.f8229EcrQTnpuWeUzy;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        if (this.f9932vIEcrQTnpuWeU == null) {
            return false;
        }
        if (m8880sNJMlCixm() || m10451XoBRSAaYbLdH()) {
            return true;
        }
        return this.f9952puWeUzyh != -9223372036854775807L && m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy() < this.f9952puWeUzyh;
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final boolean m10430GPDjtfZsNJMl() throws ExoPlaybackException {
        Assertions.m8065qkFVOXoBRSAaY(this.f9972zyhK == null);
        DrmSession drmSession = this.f9964Cixm;
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY = drmSession.mo10137qkFVOXoBRSAaY();
        if (FrameworkCryptoConfig.f9807RSAaYb && (cryptoConfigMo10137qkFVOXoBRSAaY instanceof FrameworkCryptoConfig)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.m8066oBRSAaY(drmSession.getError());
                throw m8863EcrQTnpuWeU(drmSessionException, this.f9932vIEcrQTnpuWeU, drmSessionException.f9792hKqkFVOX);
            }
            if (state != 4) {
                return false;
            }
        }
        if (cryptoConfigMo10137qkFVOXoBRSAaY == null) {
            return drmSession.getError() != null;
        }
        if (cryptoConfigMo10137qkFVOXoBRSAaY instanceof FrameworkCryptoConfig) {
            FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfigMo10137qkFVOXoBRSAaY;
            try {
                this.f9972zyhK = new MediaCrypto(frameworkCryptoConfig.f9810zyhKqkFVOX, frameworkCryptoConfig.f9808EcrQTnpuWeUzy);
            } catch (MediaCryptoException e) {
                throw m8863EcrQTnpuWeU(e, this.f9932vIEcrQTnpuWeU, 6006);
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return this.f9931GPDjtfZsNJMl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8854vIEcrQTnpuWeU(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        if (this.f9983sNJMlCi.f10007ixm == -9223372036854775807L) {
            m10471Cixm(new OutputStreamInfo(-9223372036854775807L, j, j2));
            return;
        }
        if (this.f9991tfZsNJMlCixm.isEmpty()) {
            long j3 = this.f9968qkFVOXoBRSAaY;
            if (j3 != -9223372036854775807L) {
                long j4 = this.f9993OXoBRSAaYbLdHg;
                if (j4 != -9223372036854775807L) {
                }
            }
            m10471Cixm(new OutputStreamInfo(-9223372036854775807L, j, j2));
            if (this.f9983sNJMlCi.f10007ixm != -9223372036854775807L) {
                mo10060VOXoBRSAa();
                return;
            }
            return;
        }
        this.f9991tfZsNJMlCixm.add(new OutputStreamInfo(this.f9968qkFVOXoBRSAaY, j, j2));
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final boolean m10431RSAaYbLdHg(long j, long j2) throws ExoPlaybackException {
        boolean z;
        Assertions.m8065qkFVOXoBRSAaY(!this.f9931GPDjtfZsNJMl);
        if (this.f9990Cixm.m10365lCixm()) {
            BatchBuffer batchBuffer = this.f9990Cixm;
            z = false;
            if (!mo10051fZsNJMlCixm(j, j2, null, batchBuffer.f8649RSAaY, this.f9958hKqkFVO, 0, batchBuffer.m10368zyhKqkFVO(), this.f9990Cixm.m10370LdHgwGPDjtfZsNJM(), m10470sNJMlCixm(m8860OXoBRS(), this.f9990Cixm.m10371jtfZsNJMlC()), this.f9990Cixm.m8776EcrQTnpuWeU(), (Format) Assertions.m8066oBRSAaY(this.f9941))) {
                return false;
            }
            mo10459ZsNJMlCixm(this.f9990Cixm.m10371jtfZsNJMlC());
            this.f9990Cixm.mo8780YbLdHgwGPDjtfZsN();
        } else {
            z = false;
        }
        if (this.f9980) {
            this.f9931GPDjtfZsNJMl = true;
            return z;
        }
        if (this.f9975qkFVOXoBRSAaY) {
            Assertions.m8065qkFVOXoBRSAaY(this.f9990Cixm.m10366VOXoBRSAa(this.f9978ixm));
            this.f9975qkFVOXoBRSAaY = z;
        }
        if (this.f9954tfZsNJ) {
            if (this.f9990Cixm.m10365lCixm()) {
                return true;
            }
            m10437fZsNJMlCixm();
            this.f9954tfZsNJ = z;
            m10436lCixm();
            if (!this.f9950JMlC) {
                return z;
            }
        }
        m10440Cixm();
        if (this.f9990Cixm.m10365lCixm()) {
            this.f9990Cixm.m8795sNJMlCixm();
        }
        if (this.f9990Cixm.m10365lCixm() || this.f9980 || this.f9954tfZsNJ) {
            return true;
        }
        return z;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m10432yhKqkFVOXoB(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean zMo10051fZsNJMlCixm;
        int iMo10319YbLdHgwGPDjtfZsN;
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.m8066oBRSAaY(this.f9984JMlC);
        if (!m10451XoBRSAaYbLdH()) {
            if (this.f9935yhKqkFVOXoB && this.f9974npuWeUzy) {
                try {
                    iMo10319YbLdHgwGPDjtfZsN = mediaCodecAdapter.mo10319YbLdHgwGPDjtfZsN(this.f9951LdHgwGPDjtfZ);
                } catch (IllegalStateException unused) {
                    m10419xa7fb02d5();
                    if (this.f9931GPDjtfZsNJMl) {
                        m10464Cixm();
                    }
                    return false;
                }
            } else {
                iMo10319YbLdHgwGPDjtfZsN = mediaCodecAdapter.mo10319YbLdHgwGPDjtfZsN(this.f9951LdHgwGPDjtfZ);
            }
            if (iMo10319YbLdHgwGPDjtfZsN < 0) {
                if (iMo10319YbLdHgwGPDjtfZsN == -2) {
                    m10435GPDjtfZsNJ();
                    return true;
                }
                if (this.f9981HgwGPDjtfZsNJMl && (this.f9980 || this.f9973EcrQTnpuWeUzy == 2)) {
                    m10419xa7fb02d5();
                }
                return false;
            }
            if (this.f9944LdHgwGPDj) {
                this.f9944LdHgwGPDj = false;
                mediaCodecAdapter.mo10309DjtfZs(iMo10319YbLdHgwGPDjtfZsN, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f9951LdHgwGPDjtfZ;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m10419xa7fb02d5();
                return false;
            }
            this.f9958hKqkFVO = iMo10319YbLdHgwGPDjtfZsN;
            ByteBuffer byteBufferMo10312EcrQTnpuWeU = mediaCodecAdapter.mo10312EcrQTnpuWeU(iMo10319YbLdHgwGPDjtfZsN);
            this.f9971EcrQTnpuWeUzyhK = byteBufferMo10312EcrQTnpuWeU;
            if (byteBufferMo10312EcrQTnpuWeU != null) {
                byteBufferMo10312EcrQTnpuWeU.position(this.f9951LdHgwGPDjtfZ.offset);
                ByteBuffer byteBuffer = this.f9971EcrQTnpuWeUzyhK;
                MediaCodec.BufferInfo bufferInfo2 = this.f9951LdHgwGPDjtfZ;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f9985Cixm) {
                MediaCodec.BufferInfo bufferInfo3 = this.f9951LdHgwGPDjtfZ;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f9968qkFVOXoBRSAaY != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f9963RSAaYbLdHgwGPDjt;
                }
            }
            this.f9997x9b5a29ab = this.f9951LdHgwGPDjtfZ.presentationTimeUs < m8860OXoBRS();
            long j3 = this.f9963RSAaYbLdHgwGPDjt;
            this.f9960zyhKq = j3 != -9223372036854775807L && j3 <= this.f9951LdHgwGPDjtfZ.presentationTimeUs;
            m10479hKqkFVOX(this.f9951LdHgwGPDjtfZ.presentationTimeUs);
        }
        if (this.f9935yhKqkFVOXoB && this.f9974npuWeUzy) {
            try {
                ByteBuffer byteBuffer2 = this.f9971EcrQTnpuWeUzyhK;
                int i = this.f9958hKqkFVO;
                MediaCodec.BufferInfo bufferInfo4 = this.f9951LdHgwGPDjtfZ;
                z = false;
                try {
                    zMo10051fZsNJMlCixm = mo10051fZsNJMlCixm(j, j2, mediaCodecAdapter, byteBuffer2, i, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f9997x9b5a29ab, this.f9960zyhKq, (Format) Assertions.m8066oBRSAaY(this.f9941));
                } catch (IllegalStateException unused2) {
                    m10419xa7fb02d5();
                    if (this.f9931GPDjtfZsNJMl) {
                        m10464Cixm();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            ByteBuffer byteBuffer3 = this.f9971EcrQTnpuWeUzyhK;
            int i2 = this.f9958hKqkFVO;
            MediaCodec.BufferInfo bufferInfo5 = this.f9951LdHgwGPDjtfZ;
            zMo10051fZsNJMlCixm = mo10051fZsNJMlCixm(j, j2, mediaCodecAdapter, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f9997x9b5a29ab, this.f9960zyhKq, (Format) Assertions.m8066oBRSAaY(this.f9941));
        }
        if (zMo10051fZsNJMlCixm) {
            mo10459ZsNJMlCixm(this.f9951LdHgwGPDjtfZ.presentationTimeUs);
            boolean z2 = (this.f9951LdHgwGPDjtfZ.flags & 4) != 0 ? true : z;
            m10467vIEcr();
            if (!z2) {
                return true;
            }
            m10419xa7fb02d5();
        }
        return z;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final boolean m10433sNJMl() {
        return this.f9950JMlC;
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public void m10434RSAaYbLdHg() {
        mo10457MlCixm();
        this.f9982sNJMlCixm = null;
        this.f9947AaYbLdH = null;
        this.f9967xm = null;
        this.f9940EcrQTnpuW = null;
        this.f9937hKqkFVOXoB = null;
        this.f9996jtfZsNJMl = false;
        this.f9959XoBRSAaYbLdH = false;
        this.f9942x30d4d93a = -1.0f;
        this.f9970qkFVOXoB = 0;
        this.f9939fZsNJMlCixm = false;
        this.f9976sNJMlC = false;
        this.f9965HgwGPDjtf = false;
        this.f9994oBRSAaYbLdHgwGPD = false;
        this.f9935yhKqkFVOXoB = false;
        this.f9985Cixm = false;
        this.f9933yhKqkFVOX = false;
        this.f9981HgwGPDjtfZsNJMl = false;
        this.f9979Cixm = false;
        this.f9943lCixm = false;
        this.f9992fZsNJMl = 0;
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m10435GPDjtfZsNJ() {
        this.f9959XoBRSAaYbLdH = true;
        MediaFormat mediaFormatMo10317puWeUzyhK = ((MediaCodecAdapter) Assertions.m8066oBRSAaY(this.f9984JMlC)).mo10317puWeUzyhK();
        if (this.f9970qkFVOXoB != 0 && mediaFormatMo10317puWeUzyhK.getInteger("width") == 32 && mediaFormatMo10317puWeUzyhK.getInteger("height") == 32) {
            this.f9944LdHgwGPDj = true;
            return;
        }
        if (this.f9933yhKqkFVOX) {
            mediaFormatMo10317puWeUzyhK.setInteger("channel-count", 1);
        }
        this.f9937hKqkFVOXoB = mediaFormatMo10317puWeUzyhK;
        this.f9996jtfZsNJMl = true;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m10436lCixm() throws ExoPlaybackException {
        Format format;
        if (this.f9984JMlC != null || this.f9950JMlC || (format = this.f9932vIEcrQTnpuWeU) == null) {
            return;
        }
        if (m10446NJMlC(format)) {
            m10455RSAaYbLdHgwGPDjt(format);
            return;
        }
        m10443gwGPDjtfZsNJ(this.f9977MlCixm);
        if (this.f9964Cixm == null || m10430GPDjtfZsNJMl()) {
            try {
                DrmSession drmSession = this.f9964Cixm;
                m10452xad4fce11(this.f9972zyhK, drmSession != null && drmSession.mo10135jtfZsNJMlC((String) Assertions.m8060lCixm(format.f7273zyhKq)));
            } catch (DecoderInitializationException e) {
                throw m8863EcrQTnpuWeU(e, format, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f9972zyhK;
        if (mediaCrypto == null || this.f9984JMlC != null) {
            return;
        }
        mediaCrypto.release();
        this.f9972zyhK = null;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m10437fZsNJMlCixm() {
        this.f9954tfZsNJ = false;
        this.f9990Cixm.mo8780YbLdHgwGPDjtfZsN();
        this.f9978ixm.mo8780YbLdHgwGPDjtfZsN();
        this.f9975qkFVOXoBRSAaY = false;
        this.f9950JMlC = false;
        this.f9969YbLdHgwG.m10066RSAaYb();
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public abstract MediaCodecAdapter.Configuration mo10044lCixm(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f);

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public boolean mo10438x6321fc81(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final boolean m10439LdHgwGPDj() throws ExoPlaybackException {
        boolean zM10469HgwGPDjtfZsNJMl = m10469HgwGPDjtfZsNJMl();
        if (zM10469HgwGPDjtfZsNJMl) {
            m10436lCixm();
        }
        return zM10469HgwGPDjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m10440Cixm() throws ExoPlaybackException {
        Assertions.m8065qkFVOXoBRSAaY(!this.f9980);
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        this.f9978ixm.mo8780YbLdHgwGPDjtfZsN();
        do {
            this.f9978ixm.mo8780YbLdHgwGPDjtfZsN();
            int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9978ixm, 0);
            if (iM8878Cixm == -5) {
                mo10046xb6ca75cb(formatHolderM8875OXoBRSAa);
                return;
            }
            if (iM8878Cixm == -4) {
                if (!this.f9978ixm.m8776EcrQTnpuWeU()) {
                    this.f9968qkFVOXoBRSAaY = Math.max(this.f9968qkFVOXoBRSAaY, this.f9978ixm.f8654jtfZsNJMlC);
                    if (mo8855DjtfZs() || this.f9961x6428a58a.m8777DjtfZsNJMl()) {
                        this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
                    }
                    if (this.f9936sNJMl) {
                        Format format = (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU);
                        this.f9941 = format;
                        if (Objects.equals(format.f7273zyhKq, "audio/opus") && !this.f9941.f7279zyhKqkFVOX.isEmpty()) {
                            this.f9941 = ((Format) Assertions.m8066oBRSAaY(this.f9941)).m7402zyhKqkFVOX().m7469ixm(OpusUtil.m12190jtfZsNJMlC((byte[]) this.f9941.f7279zyhKqkFVOX.get(0))).m7454eUzyhK();
                        }
                        mo10059bLdHgwGPDjt(this.f9941, null);
                        this.f9936sNJMl = false;
                    }
                    this.f9978ixm.m8795sNJMlCixm();
                    Format format2 = this.f9941;
                    if (format2 != null && Objects.equals(format2.f7273zyhKq, "audio/opus")) {
                        if (this.f9978ixm.m8778qkFVOXoB()) {
                            DecoderInputBuffer decoderInputBuffer = this.f9978ixm;
                            decoderInputBuffer.f8652EcrQTnpuWeUz = this.f9941;
                            mo10056npuWeUzy(decoderInputBuffer);
                        }
                        if (OpusUtil.m12191qkFVOXoBRSAaY(m8860OXoBRS(), this.f9978ixm.f8654jtfZsNJMlC)) {
                            this.f9969YbLdHgwG.m10068zyhKqkFVOX(this.f9978ixm, ((Format) Assertions.m8066oBRSAaY(this.f9941)).f7279zyhKqkFVOX);
                        }
                    }
                    if (!m10458qkFVOXoBRSAaY()) {
                        break;
                    }
                } else {
                    this.f9980 = true;
                    this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
                    return;
                }
            } else {
                if (iM8878Cixm != -3) {
                    throw new IllegalStateException();
                }
                if (mo8855DjtfZs()) {
                    this.f9963RSAaYbLdHgwGPDjt = this.f9968qkFVOXoBRSAaY;
                    return;
                }
                return;
            }
        } while (this.f9990Cixm.m10366VOXoBRSAa(this.f9978ixm));
        this.f9975qkFVOXoBRSAaY = true;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
    public DecoderReuseEvaluation mo10046xb6ca75cb(FormatHolder formatHolder) throws ExoPlaybackException {
        int i;
        boolean z = true;
        this.f9936sNJMl = true;
        Format formatM7454eUzyhK = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
        String str = formatM7454eUzyhK.f7273zyhKq;
        if (str == null) {
            throw m8863EcrQTnpuWeU(new IllegalArgumentException("Sample MIME type is null."), formatM7454eUzyhK, 4005);
        }
        if (Objects.equals(str, "video/av01") && !formatM7454eUzyhK.f7279zyhKqkFVOX.isEmpty()) {
            formatM7454eUzyhK = formatM7454eUzyhK.m7402zyhKqkFVOX().m7445(null).m7454eUzyhK();
        }
        Format format = formatM7454eUzyhK;
        m10420EcrQTnpuWeUzy(formatHolder.f9014zyhKqkFVOX);
        this.f9932vIEcrQTnpuWeU = format;
        if (this.f9950JMlC) {
            this.f9954tfZsNJ = true;
            return null;
        }
        MediaCodecAdapter mediaCodecAdapter = this.f9984JMlC;
        if (mediaCodecAdapter == null) {
            this.f9947AaYbLdH = null;
            m10436lCixm();
            return null;
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.m8066oBRSAaY(this.f9967xm);
        Format format2 = (Format) Assertions.m8066oBRSAaY(this.f9940EcrQTnpuW);
        if (m10474Cixm(mediaCodecInfo, format, this.f9964Cixm, this.f9977MlCixm)) {
            m10456HgwGPDjtf();
            return new DecoderReuseEvaluation(mediaCodecInfo.f9924zyhKqkFVOX, format2, format, 0, 128);
        }
        boolean z2 = this.f9977MlCixm != this.f9964Cixm;
        Assertions.m8065qkFVOXoBRSAaY(!z2 || Util.f8239zyhKqkFVOX >= 23);
        DecoderReuseEvaluation decoderReuseEvaluationMo10048kFVOXoBRSAaY = mo10048kFVOXoBRSAaY(mediaCodecInfo, format2, format);
        int i2 = decoderReuseEvaluationMo10048kFVOXoBRSAaY.f8734RSAaYb;
        if (i2 != 0) {
            i = 16;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m10454EcrQTnpuWeU(format)) {
                        this.f9940EcrQTnpuW = format;
                        if (z2 && !m10481oBRSAaYbLdHgwGPD()) {
                            i = 2;
                        }
                    }
                } else if (m10454EcrQTnpuWeU(format)) {
                    this.f9943lCixm = true;
                    this.f9992fZsNJMl = 1;
                    int i3 = this.f9970qkFVOXoB;
                    if (i3 != 2 && (i3 != 1 || format.f7266ixm != format2.f7266ixm || format.f7257lCixm != format2.f7257lCixm)) {
                        z = false;
                    }
                    this.f9987bLdHgwGPDjtfZs = z;
                    this.f9940EcrQTnpuW = format;
                    if (z2 && !m10481oBRSAaYbLdHgwGPD()) {
                        i = 2;
                    }
                }
            } else if (m10454EcrQTnpuWeU(format)) {
                this.f9940EcrQTnpuW = format;
                if (!z2 ? !m10463sNJMlC() : !m10481oBRSAaYbLdHgwGPD()) {
                    i = 2;
                }
            }
            return (decoderReuseEvaluationMo10048kFVOXoBRSAaY.f8734RSAaYb != 0 || (this.f9984JMlC == mediaCodecAdapter && this.f9946kFVOXoB != 3)) ? decoderReuseEvaluationMo10048kFVOXoBRSAaY : new DecoderReuseEvaluation(mediaCodecInfo.f9924zyhKqkFVOX, format2, format, 0, i);
        }
        m10456HgwGPDjtf();
        i = 0;
        if (decoderReuseEvaluationMo10048kFVOXoBRSAaY.f8734RSAaYb != 0) {
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public float m10441kFVOXoB() {
        return this.f9934RSAaYbLdHg;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f9932vIEcrQTnpuWeU = null;
        m10471Cixm(OutputStreamInfo.f10004oBRSAaY);
        this.f9991tfZsNJMlCixm.clear();
        m10469HgwGPDjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public int mo10442fZsNJMlCix(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final void m10443gwGPDjtfZsNJ(DrmSession drmSession) {
        AbstractC1586lCixm.m22577zyhKqkFVOX(this.f9964Cixm, drmSession);
        this.f9964Cixm = drmSession;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public abstract List mo10047JMlC(MediaCodecSelector mediaCodecSelector, Format format, boolean z);

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public void mo8865LdHgwGPDjtfZ() {
        try {
            m10437fZsNJMlCixm();
            m10464Cixm();
        } finally {
            m10420EcrQTnpuWeUzy(null);
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final MediaCodecAdapter m10444puWeUzyh() {
        return this.f9984JMlC;
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public final void m10445YbLdHgwGPDjtf() throws ExoPlaybackException {
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY = ((DrmSession) Assertions.m8066oBRSAaY(this.f9977MlCixm)).mo10137qkFVOXoBRSAaY();
        if (cryptoConfigMo10137qkFVOXoBRSAaY instanceof FrameworkCryptoConfig) {
            try {
                ((MediaCrypto) Assertions.m8066oBRSAaY(this.f9972zyhK)).setMediaDrmSession(((FrameworkCryptoConfig) cryptoConfigMo10137qkFVOXoBRSAaY).f9808EcrQTnpuWeUzy);
            } catch (MediaCryptoException e) {
                throw m8863EcrQTnpuWeU(e, this.f9932vIEcrQTnpuWeU, 6006);
            }
        }
        m10443gwGPDjtfZsNJ(this.f9977MlCixm);
        this.f9973EcrQTnpuWeUzy = 0;
        this.f9946kFVOXoB = 0;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final boolean m10446NJMlC(Format format) {
        return this.f9977MlCixm == null && mo10058bLdHgwGPD(format);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public long m10447tfZsNJ() {
        return this.f9963RSAaYbLdHgwGPDjt;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public DecoderReuseEvaluation mo10048kFVOXoBRSAaY(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new DecoderReuseEvaluation(mediaCodecInfo.f9924zyhKqkFVOX, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z */
    public void mo10049vIEcrQTnpuWeUz(String str, MediaCodecAdapter.Configuration configuration, long j, long j2) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo8869lCixm(float f, float f2) throws ExoPlaybackException {
        this.f9934RSAaYbLdHg = f;
        this.f9955kFVOXoBRSAaY = f2;
        m10454EcrQTnpuWeU(this.f9940EcrQTnpuW);
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä */
    public void mo10050npuWeUzy(long j) {
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final Renderer.WakeupListener m10448TnpuWeUzyhK() {
        return this.f9956SAaYbLdH;
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public final boolean m10449Cixm(long j) {
        return this.f9945Cixm == -9223372036854775807L || m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy() - j < this.f9945Cixm;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë */
    public abstract boolean mo10051fZsNJMlCixm(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format);

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final MediaCodecInfo m10450hKqkFVO() {
        return this.f9967xm;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final boolean m10451XoBRSAaYbLdH() {
        return this.f9958hKqkFVO >= 0;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m10452xad4fce11(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        Format format = (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU);
        if (this.f9947AaYbLdH == null) {
            try {
                List listM10466Cixm = m10466Cixm(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f9947AaYbLdH = arrayDeque;
                if (this.f9948zyhKq) {
                    arrayDeque.addAll(listM10466Cixm);
                } else if (!listM10466Cixm.isEmpty()) {
                    this.f9947AaYbLdH.add((MediaCodecInfo) listM10466Cixm.get(0));
                }
                this.f9995oBRSAaYb = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(format, e, z, -49998);
            }
        }
        if (this.f9947AaYbLdH.isEmpty()) {
            throw new DecoderInitializationException(format, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) Assertions.m8066oBRSAaY(this.f9947AaYbLdH);
        while (this.f9984JMlC == null) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.m8066oBRSAaY((MediaCodecInfo) arrayDeque2.peekFirst());
            if (!mo10438x6321fc81(mediaCodecInfo)) {
                return;
            }
            try {
                m10468(mediaCodecInfo, mediaCrypto);
            } catch (Exception e2) {
                Log.m8164lCixm("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo, e2);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(format, e2, z, mediaCodecInfo);
                mo10052xb182ba07(decoderInitializationException);
                if (this.f9995oBRSAaYb == null) {
                    this.f9995oBRSAaYb = decoderInitializationException;
                } else {
                    this.f9995oBRSAaYb = this.f9995oBRSAaYb.m10490ixm(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f9995oBRSAaYb;
                }
            }
        }
        this.f9947AaYbLdH = null;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final MediaFormat m10453zyhKq() {
        return this.f9937hKqkFVOXoB;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) throws ExoPlaybackException {
        this.f9980 = false;
        this.f9931GPDjtfZsNJMl = false;
        this.f9953NJMlC = false;
        if (this.f9950JMlC) {
            this.f9990Cixm.mo8780YbLdHgwGPDjtfZsN();
            this.f9978ixm.mo8780YbLdHgwGPDjtfZsN();
            this.f9975qkFVOXoBRSAaY = false;
            this.f9969YbLdHgwG.m10066RSAaYb();
        } else {
            m10439LdHgwGPDj();
        }
        if (this.f9983sNJMlCi.f10006RSAaYb.m8290DjtfZs() > 0) {
            this.f9936sNJMl = true;
        }
        this.f9983sNJMlCi.f10006RSAaYb.m8294ixm();
        this.f9991tfZsNJMlCixm.clear();
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J */
    public void mo10052xb182ba07(Exception exc) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        this.f9986DjtfZsNJ = new DecoderCounters();
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m */
    public void mo10054sNJMlCixm() {
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public final boolean m10454EcrQTnpuWeU(Format format) throws ExoPlaybackException {
        if (Util.f8239zyhKqkFVOX >= 23 && this.f9984JMlC != null && this.f9946kFVOXoB != 3 && getState() != 0) {
            float fMo10063x9b5a29ab = mo10063x9b5a29ab(this.f9955kFVOXoBRSAaY, (Format) Assertions.m8066oBRSAaY(format), m8896VOXoBRSAaYb());
            float f = this.f9942x30d4d93a;
            if (f == fMo10063x9b5a29ab) {
                return true;
            }
            if (fMo10063x9b5a29ab == -1.0f) {
                m10456HgwGPDjtf();
                return false;
            }
            if (f == -1.0f && fMo10063x9b5a29ab <= this.f9962YbLdHgwGPDjtfZsN) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo10063x9b5a29ab);
            ((MediaCodecAdapter) Assertions.m8066oBRSAaY(this.f9984JMlC)).mo10318zyhKqkFVOX(bundle);
            this.f9942x30d4d93a = fMo10063x9b5a29ab;
        }
        return true;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m10455RSAaYbLdHgwGPDjt(Format format) {
        m10437fZsNJMlCixm();
        String str = format.f7273zyhKq;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f9990Cixm.m10369ZsNJMlCixm(32);
        } else {
            this.f9990Cixm.m10369ZsNJMlCixm(1);
        }
        this.f9950JMlC = true;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final long mo8879qkFVOXoB(long j, long j2) {
        return mo10057qkFVOXoBRSAaY(this.f9979Cixm, j, j2);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m10456HgwGPDjtf() throws ExoPlaybackException {
        if (!this.f9957TnpuWeUzyhK) {
            m10465fZsNJMlCixm();
        } else {
            this.f9973EcrQTnpuWeUzy = 1;
            this.f9946kFVOXoB = 3;
        }
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public void mo10457MlCixm() {
        m10483ZsNJMlCi();
        m10467vIEcr();
        this.f9952puWeUzyh = -9223372036854775807L;
        this.f9974npuWeUzy = false;
        this.f9957TnpuWeUzyhK = false;
        this.f9987bLdHgwGPDjtfZs = false;
        this.f9944LdHgwGPDj = false;
        this.f9997x9b5a29ab = false;
        this.f9960zyhKq = false;
        this.f9968qkFVOXoBRSAaY = -9223372036854775807L;
        this.f9963RSAaYbLdHgwGPDjt = -9223372036854775807L;
        this.f9993OXoBRSAaYbLdHg = -9223372036854775807L;
        this.f9973EcrQTnpuWeUzy = 0;
        this.f9946kFVOXoB = 0;
        this.f9992fZsNJMl = this.f9943lCixm ? 1 : 0;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final boolean m10458qkFVOXoBRSAaY() {
        if (!this.f9990Cixm.m10365lCixm()) {
            return true;
        }
        long jM8860OXoBRS = m8860OXoBRS();
        return m10470sNJMlCixm(jM8860OXoBRS, this.f9990Cixm.m10371jtfZsNJMlC()) == m10470sNJMlCixm(jM8860OXoBRS, this.f9978ixm.f8654jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í */
    public void mo10055hKqkFVOXoB(String str) {
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public void mo10459ZsNJMlCixm(long j) {
        this.f9993OXoBRSAaYbLdHg = j;
        while (!this.f9991tfZsNJMlCixm.isEmpty() && j >= ((OutputStreamInfo) this.f9991tfZsNJMlCixm.peek()).f10008zyhKqkFVOX) {
            m10471Cixm((OutputStreamInfo) Assertions.m8066oBRSAaY((OutputStreamInfo) this.f9991tfZsNJMlCixm.poll()));
            mo10060VOXoBRSAa();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo8884YbLdHgwG() {
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public MediaCodecDecoderException mo10460qkFVOXoB(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public boolean mo10461EcrQTnpuWeUzyhK() {
        return false;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo9423zyhKqkFVOX(Format format) throws ExoPlaybackException {
        try {
            return mo10061hKqkFVOXo(this.f9966sNJMlCixm, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw m8863EcrQTnpuWeU(e, format, 4002);
        }
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final long m10462EcrQTnpuWeUzy() {
        return this.f9983sNJMlCi.f10005EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public void mo10056npuWeUzy(DecoderInputBuffer decoderInputBuffer) {
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public long mo10057qkFVOXoBRSAaY(boolean z, long j, long j2) {
        return super.mo8879qkFVOXoB(j, j2);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final boolean m10463sNJMlC() {
        if (this.f9957TnpuWeUzyhK) {
            this.f9973EcrQTnpuWeUzy = 1;
            if (this.f9976sNJMlC || this.f9994oBRSAaYbLdHgwGPD) {
                this.f9946kFVOXoB = 3;
                return false;
            }
            this.f9946kFVOXoB = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D */
    public boolean mo10058bLdHgwGPD(Format format) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m10464Cixm() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.f9984JMlC;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo10316ixm();
                this.f9986DjtfZsNJ.f8721EcrQTnpuWeUzy++;
                mo10055hKqkFVOXoB(((MediaCodecInfo) Assertions.m8066oBRSAaY(this.f9967xm)).f9924zyhKqkFVOX);
            }
            this.f9984JMlC = null;
            try {
                MediaCrypto mediaCrypto = this.f9972zyhK;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f9972zyhK = null;
                m10443gwGPDjtfZsNJ(null);
                m10434RSAaYbLdHg();
            }
        } catch (Throwable th) {
            this.f9984JMlC = null;
            try {
                MediaCrypto mediaCrypto2 = this.f9972zyhK;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f9972zyhK = null;
                m10443gwGPDjtfZsNJ(null);
                m10434RSAaYbLdHg();
            }
        }
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final void m10465fZsNJMlCixm() throws ExoPlaybackException {
        m10464Cixm();
        m10436lCixm();
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final List m10466Cixm(boolean z) {
        Format format = (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU);
        List listMo10047JMlC = mo10047JMlC(this.f9966sNJMlCixm, format, z);
        if (!listMo10047JMlC.isEmpty() || !z) {
            return listMo10047JMlC;
        }
        List listMo10047JMlC2 = mo10047JMlC(this.f9966sNJMlCixm, format, false);
        if (!listMo10047JMlC2.isEmpty()) {
            Log.m8166puWeUzyhK("MediaCodecRenderer", "Drm session requires secure decoder for " + format.f7273zyhKq + ", but no secure decoder available. Trying to proceed with " + listMo10047JMlC2 + ".");
        }
        return listMo10047JMlC2;
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public final void m10467vIEcr() {
        this.f9958hKqkFVO = -1;
        this.f9971EcrQTnpuWeUzyhK = null;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m10468(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        Format format = (Format) Assertions.m8066oBRSAaY(this.f9932vIEcrQTnpuWeU);
        String str = mediaCodecInfo.f9924zyhKqkFVOX;
        int i = Util.f8239zyhKqkFVOX;
        float fMo10063x9b5a29ab = i < 23 ? -1.0f : mo10063x9b5a29ab(this.f9955kFVOXoBRSAaY, format, m8896VOXoBRSAaYb());
        float f = fMo10063x9b5a29ab > this.f9962YbLdHgwGPDjtfZsN ? fMo10063x9b5a29ab : -1.0f;
        mo10473oBRSAaYbLdHgwGPDj(format);
        long jMo8075EcrQTnpuWeUzy = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy();
        MediaCodecAdapter.Configuration configurationMo10044lCixm = mo10044lCixm(mediaCodecInfo, format, mediaCrypto, f);
        if (i >= 31) {
            Api31.m10486zyhKqkFVOX(configurationMo10044lCixm, m8858xb13f1487());
        }
        try {
            TraceUtil.m8312zyhKqkFVOX("createCodec:" + str);
            MediaCodecAdapter mediaCodecAdapterMo10329zyhKqkFVOX = this.f9988VOXoBRSAaYb.mo10329zyhKqkFVOX(configurationMo10044lCixm);
            this.f9984JMlC = mediaCodecAdapterMo10329zyhKqkFVOX;
            this.f9979Cixm = i >= 21 && Api21.m10485zyhKqkFVOX(mediaCodecAdapterMo10329zyhKqkFVOX, new MediaCodecRendererCodecAdapterListener());
            TraceUtil.m8311EcrQTnpuWeUzy();
            long jMo8075EcrQTnpuWeUzy2 = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy();
            if (!mediaCodecInfo.m10403qkFVOXoB(format)) {
                Log.m8166puWeUzyhK("MediaCodecRenderer", Util.m8341EcrQTnpuWeU("Format exceeds selected codec's capabilities [%s, %s]", Format.m7398qkFVOXoBRSAaY(format), str));
            }
            this.f9967xm = mediaCodecInfo;
            this.f9942x30d4d93a = f;
            this.f9940EcrQTnpuW = format;
            this.f9970qkFVOXoB = m10472JMlC(str);
            this.f9939fZsNJMlCixm = m10417EcrQTnpuW(str, (Format) Assertions.m8066oBRSAaY(this.f9940EcrQTnpuW));
            this.f9976sNJMlC = m10428oBRSAaYb(str);
            this.f9965HgwGPDjtf = m10422xm(str);
            this.f9994oBRSAaYbLdHgwGPD = m10429jtfZsNJMl(str);
            this.f9935yhKqkFVOXoB = m10418x30d4d93a(str);
            this.f9985Cixm = m10416hKqkFVOXoB(str);
            this.f9933yhKqkFVOX = false;
            this.f9981HgwGPDjtfZsNJMl = m10421AaYbLdH(mediaCodecInfo) || mo10461EcrQTnpuWeUzyhK();
            if (((MediaCodecAdapter) Assertions.m8066oBRSAaY(this.f9984JMlC)).mo10322jtfZsNJMlC()) {
                this.f9943lCixm = true;
                this.f9992fZsNJMl = 1;
                this.f9987bLdHgwGPDjtfZs = this.f9970qkFVOXoB != 0;
            }
            if (getState() == 2) {
                this.f9952puWeUzyh = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy() + 1000;
            }
            this.f9986DjtfZsNJ.f8728zyhKqkFVOX++;
            mo10049vIEcrQTnpuWeUz(str, configurationMo10044lCixm, jMo8075EcrQTnpuWeUzy2, jMo8075EcrQTnpuWeUzy2 - jMo8075EcrQTnpuWeUzy);
        } catch (Throwable th) {
            TraceUtil.m8311EcrQTnpuWeUzy();
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final int mo8892AaYbLdHgwGPDjtfZ() {
        return 8;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean m10469HgwGPDjtfZsNJMl() {
        if (this.f9984JMlC == null) {
            return false;
        }
        int i = this.f9946kFVOXoB;
        if (i == 3 || this.f9976sNJMlC || ((this.f9965HgwGPDjtf && !this.f9959XoBRSAaYbLdH) || (this.f9994oBRSAaYbLdHgwGPD && this.f9974npuWeUzy))) {
            m10464Cixm();
            return true;
        }
        if (i == 2) {
            int i2 = Util.f8239zyhKqkFVOX;
            Assertions.m8065qkFVOXoBRSAaY(i2 >= 23);
            if (i2 >= 23) {
                try {
                    m10445YbLdHgwGPDjtf();
                } catch (ExoPlaybackException e) {
                    Log.m8164lCixm("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    m10464Cixm();
                    return true;
                }
            }
        }
        m10475bLdHgwGPDjtfZs();
        return false;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final boolean m10470sNJMlCixm(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        Format format = this.f9941;
        return (format != null && Objects.equals(format.f7273zyhKq, "audio/opus") && OpusUtil.m12191qkFVOXoBRSAaY(j, j2)) ? false : true;
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m10471Cixm(OutputStreamInfo outputStreamInfo) {
        this.f9983sNJMlCi = outputStreamInfo;
        long j = outputStreamInfo.f10007ixm;
        if (j != -9223372036854775807L) {
            this.f9938lCixm = true;
            mo10050npuWeUzy(j);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final int m10472JMlC(String str) {
        int i = Util.f8239zyhKqkFVOX;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Util.f8231RSAaYb;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = Util.f8229EcrQTnpuWeUzy;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public void mo10473oBRSAaYbLdHgwGPDj(Format format) {
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final boolean m10474Cixm(MediaCodecInfo mediaCodecInfo, Format format, DrmSession drmSession, DrmSession drmSession2) {
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY;
        CryptoConfig cryptoConfigMo10137qkFVOXoBRSAaY2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (cryptoConfigMo10137qkFVOXoBRSAaY = drmSession2.mo10137qkFVOXoBRSAaY()) != null && (cryptoConfigMo10137qkFVOXoBRSAaY2 = drmSession.mo10137qkFVOXoBRSAaY()) != null && cryptoConfigMo10137qkFVOXoBRSAaY.getClass().equals(cryptoConfigMo10137qkFVOXoBRSAaY2.getClass())) {
            if (!(cryptoConfigMo10137qkFVOXoBRSAaY instanceof FrameworkCryptoConfig)) {
                return false;
            }
            if (!drmSession2.mo10118EcrQTnpuWeUzy().equals(drmSession.mo10118EcrQTnpuWeUzy()) || Util.f8239zyhKqkFVOX < 23) {
                return true;
            }
            UUID uuid = C.f7163oBRSAaY;
            if (!uuid.equals(drmSession.mo10118EcrQTnpuWeUzy()) && !uuid.equals(drmSession2.mo10118EcrQTnpuWeUzy())) {
                return !mediaCodecInfo.f9927qkFVOXoBRSAaY && drmSession2.mo10135jtfZsNJMlC((String) Assertions.m8066oBRSAaY(format.f7273zyhKq));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m10475bLdHgwGPDjtfZs() {
        try {
            ((MediaCodecAdapter) Assertions.m8060lCixm(this.f9984JMlC)).flush();
        } finally {
            mo10457MlCixm();
        }
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â */
    public void mo10059bLdHgwGPDjt(Format format, MediaFormat mediaFormat) {
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public boolean m10476bLdHgwGPDj() {
        return false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo8899tfZsNJMlCixm() {
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final boolean m10477hKqkFVOX(int i) throws ExoPlaybackException {
        FormatHolder formatHolderM8875OXoBRSAa = m8875OXoBRSAa();
        this.f9989Cixm.mo8780YbLdHgwGPDjtfZsN();
        int iM8878Cixm = m8878Cixm(formatHolderM8875OXoBRSAa, this.f9989Cixm, i | 4);
        if (iM8878Cixm == -5) {
            mo10046xb6ca75cb(formatHolderM8875OXoBRSAa);
            return true;
        }
        if (iM8878Cixm != -4 || !this.f9989Cixm.m8776EcrQTnpuWeU()) {
            return false;
        }
        this.f9980 = true;
        m10419xa7fb02d5();
        return false;
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ */
    public void mo10060VOXoBRSAa() {
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo */
    public abstract int mo10061hKqkFVOXo(MediaCodecSelector mediaCodecSelector, Format format);

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final long m10478fZsNJMl() {
        return this.f9983sNJMlCi.f10007ixm;
    }

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public final void m10479hKqkFVOX(long j) {
        Format format = (Format) this.f9983sNJMlCi.f10006RSAaYb.m8292fZsNJMl(j);
        if (format == null && this.f9938lCixm && this.f9937hKqkFVOXoB != null) {
            format = (Format) this.f9983sNJMlCi.f10006RSAaYb.m8293lCixm();
        }
        if (format != null) {
            this.f9941 = format;
        } else if (!this.f9996jtfZsNJMl || this.f9941 == null) {
            return;
        }
        mo10059bLdHgwGPDjt((Format) Assertions.m8066oBRSAaY(this.f9941), this.f9937hKqkFVOXoB);
        this.f9996jtfZsNJMl = false;
        this.f9938lCixm = false;
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public final void m10480qkFVOXoBRS() {
        this.f9953NJMlC = true;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final boolean m10481oBRSAaYbLdHgwGPD() throws ExoPlaybackException {
        if (this.f9957TnpuWeUzyhK) {
            this.f9973EcrQTnpuWeUzy = 1;
            if (this.f9976sNJMlC || this.f9994oBRSAaYbLdHgwGPD) {
                this.f9946kFVOXoB = 3;
                return false;
            }
            this.f9946kFVOXoB = 2;
        } else {
            m10445YbLdHgwGPDjtf();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
    public float mo10063x9b5a29ab(float f, Format format, Format[] formatArr) {
        return -1.0f;
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final void m10482gwGPDjtfZ(ExoPlaybackException exoPlaybackException) {
        this.f9982sNJMlCixm = exoPlaybackException;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m10483ZsNJMlCi() {
        this.f9949fZsNJMlCix = -1;
        this.f9961x6428a58a.f8649RSAaY = null;
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public void mo10484ixm(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i == 11) {
            this.f9956SAaYbLdH = (Renderer.WakeupListener) obj;
        } else {
            super.mo8900hKqkFVOX(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.f9953NJMlC) {
            this.f9953NJMlC = false;
            m10419xa7fb02d5();
        }
        ExoPlaybackException exoPlaybackException = this.f9982sNJMlCixm;
        if (exoPlaybackException != null) {
            this.f9982sNJMlCixm = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f9931GPDjtfZsNJMl) {
                mo10054sNJMlCixm();
                return;
            }
            if (this.f9932vIEcrQTnpuWeU != null || m10477hKqkFVOX(2)) {
                m10436lCixm();
                if (this.f9950JMlC) {
                    TraceUtil.m8312zyhKqkFVOX(Rmgpdv.twH);
                    while (m10431RSAaYbLdHg(j, j2)) {
                    }
                    TraceUtil.m8311EcrQTnpuWeUzy();
                } else if (this.f9984JMlC != null) {
                    long jMo8075EcrQTnpuWeUzy = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy();
                    TraceUtil.m8312zyhKqkFVOX("drainAndFeed");
                    while (m10432yhKqkFVOXoB(j, j2) && m10449Cixm(jMo8075EcrQTnpuWeUzy)) {
                    }
                    while (m10415yhKqkFVOX() && m10449Cixm(jMo8075EcrQTnpuWeUzy)) {
                    }
                    TraceUtil.m8311EcrQTnpuWeUzy();
                } else {
                    this.f9986DjtfZsNJ.f8723RSAaYb += m8871SAaYbLdH(j);
                    m10477hKqkFVOX(1);
                }
                this.f9986DjtfZsNJ.m8902ixm();
            }
        } catch (IllegalStateException e) {
            if (!m10425DjtfZsNJ(e)) {
                throw e;
            }
            mo10052xb182ba07(e);
            if (Util.f8239zyhKqkFVOX >= 21 && m10427OXoBRSAaYbLdHg(e)) {
                z = true;
            }
            if (z) {
                m10464Cixm();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionMo10460qkFVOXoB = mo10460qkFVOXoB(e, m10450hKqkFVO());
            throw m8881Cixm(mediaCodecDecoderExceptionMo10460qkFVOXoB, this.f9932vIEcrQTnpuWeU, z, mediaCodecDecoderExceptionMo10460qkFVOXoB.f9915VOXoBRSAa == 1101 ? 4006 : 4003);
        }
    }

    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final MediaCodecInfo f9998VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final String f9999RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final boolean f10000EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final DecoderInitializationException f10001LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final String f10002hKqkFVOX;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + format, th, format.f7273zyhKq, z, null, m10487EcrQTnpuWeUzy(i), null);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static String m10487EcrQTnpuWeUzy(int i) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static String m10488RSAaYb(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final DecoderInitializationException m10490ixm(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f10002hKqkFVOX, this.f10000EcrQTnpuWeUz, this.f9998VOXoBRSAa, this.f9999RSAaY, decoderInitializationException);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, MediaCodecInfo mediaCodecInfo) {
            this("Decoder init failed: " + mediaCodecInfo.f9924zyhKqkFVOX + ", " + format, th, format.f7273zyhKq, z, mediaCodecInfo, Util.f8239zyhKqkFVOX >= 21 ? m10488RSAaYb(th) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, MediaCodecInfo mediaCodecInfo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f10002hKqkFVOX = str2;
            this.f10000EcrQTnpuWeUz = z;
            this.f9998VOXoBRSAa = mediaCodecInfo;
            this.f9999RSAaY = str3;
            this.f10001LdHgwGPDjtfZsNJM = decoderInitializationException;
        }
    }
}
