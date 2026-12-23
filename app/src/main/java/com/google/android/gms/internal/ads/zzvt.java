package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzvt extends zzix {

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public static final byte[] f44915xb182ba07 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public zzvs f44916GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final zzty f44917vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public boolean f44918yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public MediaCrypto f44919RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public boolean f44920yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public long f44921sNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public zzvj f44922hKqkFVOXoB;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public zziz f44923lCixm;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public zzvm f44924fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f44925EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final AtomicInteger f44926;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public MediaFormat f44927x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public int f44928lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean f44929LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public zzmz f44930Cixm;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public boolean f44931kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f44932AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final zzvh f44933zyhKq;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public ByteBuffer f44934fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public boolean f44935JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final zzva f44936LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public int f44937puWeUzyh;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public boolean f44938NJMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public int f44939tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public long f44940kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public zzug f44941SAaYbLdH;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public boolean f44942TnpuWeUzyhK;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public boolean f44943hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean f44944XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public zzgww f44945xad4fce11;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public boolean f44946zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final zziv f44947x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final zzvv f44948YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public boolean f44949RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public zzv f44950Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f44951HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final Context f44952sNJMlCixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public ArrayDeque f44953xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean f44954qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final ArrayDeque f44955YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public zzvp f44956qkFVOXoB;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public boolean f44957EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public zzug f44958zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public boolean f44959EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public long f44960npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public boolean f44961qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f44962sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public zzv f44963MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final zziv f44964ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public int f44965Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public zzjb f44966;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public long f44967HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public boolean f44968sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public long f44969sNJMlCi;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public float f44970JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public boolean f44971Cixm;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public boolean f44972DjtfZsNJ;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public long f44973bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final float f44974Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final zziv f44975Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final MediaCodec.BufferInfo f44976tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public int f44977fZsNJMl;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public zziz f44978OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean f44979oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public float f44980oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public zzv f44981jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public boolean f44982x9b5a29ab;

    public zzvt(Context context, int i, zzvh zzvhVar, zzvv zzvvVar, boolean z, float f) {
        super(i);
        this.f44952sNJMlCixm = context.getApplicationContext();
        this.f44933zyhKq = zzvhVar;
        zzvvVar.getClass();
        this.f44948YbLdHgwGPDjtfZsN = zzvvVar;
        this.f44974Cixm = f;
        this.f44926 = new AtomicInteger();
        this.f44947x6428a58a = new zziv(0, 0);
        this.f44964ixm = new zziv(0, 0);
        this.f44975Cixm = new zziv(2, 0);
        zzva zzvaVar = new zzva();
        this.f44936LdHgwGPDjtfZ = zzvaVar;
        this.f44976tfZsNJMlCixm = new MediaCodec.BufferInfo();
        this.f44970JMlC = 1.0f;
        this.f44925EcrQTnpuW = 1.0f;
        this.f44940kFVOXoBRSAaY = -9223372036854775807L;
        this.f44955YbLdHgwG = new ArrayDeque();
        this.f44916GPDjtfZsNJMl = zzvs.f44909jtfZsNJMlC;
        zzvaVar.m40087fZsNJMl(0);
        zzvaVar.f43743RSAaYb.order(ByteOrder.nativeOrder());
        this.f44917vIEcrQTnpuWeU = new zzty();
        this.f44980oBRSAaYb = -1.0f;
        this.f44962sNJMlC = 0;
        this.f44939tfZsNJ = 0;
        this.f44965Cixm = -1;
        this.f44937puWeUzyh = -1;
        this.f44967HgwGPDjtfZsNJMl = -9223372036854775807L;
        this.f44960npuWeUzy = -9223372036854775807L;
        this.f44921sNJMl = -9223372036854775807L;
        this.f44973bLdHgwGPDjtfZs = -9223372036854775807L;
        this.f44928lCixm = 0;
        this.f44977fZsNJMl = 0;
        this.f44966 = new zzjb();
        this.f44972DjtfZsNJ = false;
        this.f44969sNJMlCi = 0L;
        this.f44945xad4fce11 = zzgww.m37594RSAaYbLdHgwGP();
        zziz zzizVar = zziz.f43770EcrQTnpuWeUzy;
        this.f44978OXoBRSAaYbLdHg = zzizVar;
        this.f44923lCixm = zzizVar;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    private final void m41112() {
        this.f44982x9b5a29ab = false;
        m41143sNJMlCi();
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public static boolean m41113oBRSAaYbLdHgwGPDj(zzv zzvVar) {
        return zzvVar.f44837xb13f1487 == 0;
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public void mo29107GPDjtfZsNJMl() {
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public boolean mo29108yhKqkFVOX() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo29109RSAaYbLdHg(boolean z, boolean z2) {
        this.f44966 = new zzjb();
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m41114yhKqkFVOXoB() throws zzjk {
        boolean zM41149OXoBRSAaYbLdHg = m41149OXoBRSAaYbLdHg();
        if (zM41149OXoBRSAaYbLdHg) {
            m41121x30d4d93a();
        }
        return zM41149OXoBRSAaYbLdHg;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public abstract boolean mo29110sNJMl(long j, long j2, zzvj zzvjVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar);

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public final void m41115RSAaYbLdHg(zzvs zzvsVar) {
        this.f44916GPDjtfZsNJMl = zzvsVar;
        if (zzvsVar.f44912ixm != -9223372036854775807L) {
            this.f44938NJMlC = true;
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m41116GPDjtfZsNJ() {
        this.f44965Cixm = -1;
        this.f44964ixm.f43743RSAaYb = null;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m41117hKqkFVOXoB() {
        return this.f44937puWeUzyh >= 0;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m41118lCixm() {
        try {
            zzvj zzvjVar = this.f44922hKqkFVOXoB;
            if (zzvjVar == null) {
                throw null;
            }
            zzvjVar.mo41033fZsNJMl();
            mo29117LdHgwGPDj();
        } catch (Throwable th) {
            mo29117LdHgwGPDj();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final zzv m41119fZsNJMlCixm() {
        return this.f44981jtfZsNJMl;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m41120EcrQTnpuW(long j) {
        return this.f44940kFVOXoBRSAaY == -9223372036854775807L || m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy() - j < this.f44940kFVOXoBRSAaY;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x020e  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e9 A[Catch: zzvp -> 0x0082, TryCatch #5 {zzvp -> 0x0082, blocks: (B:25:0x0055, B:27:0x005c, B:29:0x0060, B:31:0x0076, B:36:0x0087, B:40:0x0093, B:42:0x009b, B:44:0x009f, B:46:0x00a3, B:48:0x00ac, B:172:0x02cf, B:174:0x02e9, B:176:0x02f2, B:179:0x02fc, B:180:0x02fe, B:175:0x02ec, B:182:0x0300, B:183:0x0301, B:185:0x0306, B:186:0x0307, B:187:0x0311, B:38:0x008a, B:39:0x0092, B:189:0x0314), top: B:202:0x0055, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02ec A[Catch: zzvp -> 0x0082, TryCatch #5 {zzvp -> 0x0082, blocks: (B:25:0x0055, B:27:0x005c, B:29:0x0060, B:31:0x0076, B:36:0x0087, B:40:0x0093, B:42:0x009b, B:44:0x009f, B:46:0x00a3, B:48:0x00ac, B:172:0x02cf, B:174:0x02e9, B:176:0x02f2, B:179:0x02fc, B:180:0x02fe, B:175:0x02ec, B:182:0x0300, B:183:0x0301, B:185:0x0306, B:186:0x0307, B:187:0x0311, B:38:0x008a, B:39:0x0092, B:189:0x0314), top: B:202:0x0055, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:211:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.google.android.gms.internal.ads.zzvh] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v56, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.gms.internal.ads.zzvm] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.google.android.gms.internal.ads.zzvg] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzvt] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m41121x30d4d93a() throws zzjk {
        zzv zzvVar;
        int i;
        int i2;
        ?? r10;
        zzvp zzvpVar;
        zzvp zzvpVar2;
        long j;
        int i3;
        ?? r0;
        if (this.f44922hKqkFVOXoB != null || this.f44982x9b5a29ab || (zzvVar = this.f44950Cixm) == null) {
            return;
        }
        int i4 = 1;
        if (m41124AaYbLdH(zzvVar)) {
            m41112();
            String str = zzvVar.f44838EcrQTnpuWeU;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.f44936LdHgwGPDjtfZ.m41081zyhKq(32);
            } else {
                this.f44936LdHgwGPDjtfZ.m41081zyhKq(1);
            }
            this.f44982x9b5a29ab = true;
            return;
        }
        zzug zzugVar = this.f44958zyhK;
        this.f44941SAaYbLdH = zzugVar;
        if (zzugVar != null) {
            zzgtj.m37382lCixm(true);
            this.f44941SAaYbLdH.mo41017zyhKqkFVOX();
        }
        int i5 = 0;
        try {
            zzv zzvVar2 = this.f44950Cixm;
            MediaCrypto mediaCrypto = null;
            if (zzvVar2 == null) {
                throw null;
            }
            if (this.f44953xm == null) {
                try {
                    List listMo29147qkFVOXoBRSAaY = mo29147qkFVOXoBRSAaY(this.f44948YbLdHgwGPDjtfZsN, zzvVar2, false);
                    listMo29147qkFVOXoBRSAaY.isEmpty();
                    this.f44953xm = new ArrayDeque();
                    if (!listMo29147qkFVOXoBRSAaY.isEmpty()) {
                        this.f44953xm.add((zzvm) listMo29147qkFVOXoBRSAaY.get(0));
                    }
                    this.f44956qkFVOXoB = null;
                } catch (zzvx e) {
                    throw new zzvp(zzvVar2, (Throwable) e, false, -49998);
                }
            }
            if (this.f44953xm.isEmpty()) {
                throw new zzvp(zzvVar2, (Throwable) null, false, -49999);
            }
            ArrayDeque arrayDeque = this.f44953xm;
            if (arrayDeque == null) {
                throw null;
            }
            while (this.f44922hKqkFVOXoB == null) {
                zzvm zzvmVar = (zzvm) arrayDeque.peekFirst();
                if (zzvmVar == null) {
                    throw mediaCrypto;
                }
                mo29126puWeUzyh(zzvVar2);
                if (!mo29166oBRSAaYb(zzvmVar)) {
                    return;
                }
                try {
                    this.f44924fZsNJMlCixm = zzvmVar;
                    zzv zzvVar3 = this.f44950Cixm;
                    if (zzvVar3 == null) {
                        throw mediaCrypto;
                    }
                    String str2 = zzvmVar.f44896zyhKqkFVOX;
                    float fMo29121kFVOXoB = mo29121kFVOXoB(this.f44925EcrQTnpuW, zzvVar3, m40127ixm());
                    if (fMo29121kFVOXoB <= this.f44974Cixm) {
                        fMo29121kFVOXoB = -1.0f;
                    }
                    long jMo33866EcrQTnpuWeUzy = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy();
                    i = i4;
                    try {
                        ?? Mo29113lCixm = mo29113lCixm(zzvmVar, zzvVar3, mediaCrypto, fMo29121kFVOXoB);
                        i2 = i5;
                        try {
                            int i6 = Build.VERSION.SDK_INT;
                            if (i6 >= 31) {
                                LogSessionId logSessionIdM40631zyhKqkFVOX = m40108LdHgwGPDjtfZ().m40631zyhKqkFVOX();
                                j = jMo33866EcrQTnpuWeUzy;
                                if (!logSessionIdM40631zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                    Mo29113lCixm.f44882EcrQTnpuWeUzy.setString("log-session-id", logSessionIdM40631zyhKqkFVOX.getStringId());
                                }
                            } else {
                                j = jMo33866EcrQTnpuWeUzy;
                            }
                            try {
                                StringBuilder sb = new StringBuilder(str2.length() + 12);
                                sb.append("createCodec:");
                                sb.append(str2);
                                Trace.beginSection(sb.toString());
                                zzvj zzvjVarMo41025zyhKqkFVOX = this.f44933zyhKq.mo41025zyhKqkFVOX(Mo29113lCixm);
                                this.f44922hKqkFVOXoB = zzvjVarMo41025zyhKqkFVOX;
                                this.f44929LdHgwGPDj = zzvjVarMo41025zyhKqkFVOX.mo41042YbLdHgwGPDjtfZsN(new zzvr(this, null));
                                Trace.endSection();
                                long jMo33866EcrQTnpuWeUzy2 = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy();
                                if (!zzvmVar.m41099ixm(this.f44952sNJMlCixm, zzvVar3)) {
                                    Object[] objArr = new Object[2];
                                    objArr[i2] = zzv.m41074oBRSAaY(zzvVar3);
                                    objArr[i] = str2;
                                    String str3 = zzfl.f39469zyhKqkFVOX;
                                    zzeg.m34738ixm("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", objArr));
                                }
                                this.f44980oBRSAaYb = fMo29121kFVOXoB;
                                this.f44981jtfZsNJMl = zzvVar3;
                                if (i6 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str2)) {
                                    String str4 = Build.MODEL;
                                    if (str4.startsWith("SM-T585") || str4.startsWith("SM-A510") || str4.startsWith("SM-A520") || str4.startsWith("SM-J700")) {
                                        i3 = 2;
                                    } else if (i6 < 24) {
                                        i3 = i2;
                                    } else {
                                        i3 = i2;
                                    }
                                } else if (i6 < 24 || !("OMX.Nvidia.h264.decode".equals(str2) || "OMX.Nvidia.h264.decode.secure".equals(str2))) {
                                    i3 = i2;
                                } else {
                                    String str5 = Build.DEVICE;
                                    if ("flounder".equals(str5) || "flounder_lte".equals(str5) || "grouper".equals(str5) || "tilapia".equals(str5)) {
                                        i3 = i;
                                    } else {
                                        i3 = i2;
                                    }
                                }
                                this.f44962sNJMlC = i3;
                                this.f44951HgwGPDjtf = (i6 == 29 && "c2.android.aac.decoder".equals(str2)) ? i : i2;
                                this.f44979oBRSAaYbLdHgwGPD = (i6 == 23 && "OMX.google.vorbis.decoder".equals(str2)) ? i : i2;
                                String str6 = zzvmVar.f44896zyhKqkFVOX;
                                if (i6 <= 25 && "OMX.rk.video_decoder.avc".equals(str6)) {
                                    r0 = i;
                                } else if ((i6 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str6) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str6) || "OMX.bcm.vdec.avc.tunnel".equals(str6) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str6) || "OMX.bcm.vdec.hevc.tunnel".equals(str6) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str6))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && zzvmVar.f44898jtfZsNJMlC)) {
                                    r0 = i2;
                                } else {
                                    r0 = i;
                                }
                                this.f44918yhKqkFVOX = r0;
                                if (this.f44922hKqkFVOXoB == null) {
                                    throw null;
                                }
                                if (mo40121ixm() == 2) {
                                    this.f44967HgwGPDjtfZsNJMl = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy() + 1000;
                                }
                                this.f44966.f43779zyhKqkFVOX++;
                                long j2 = jMo33866EcrQTnpuWeUzy2 - j;
                                if (i6 >= 31 && !this.f44945xad4fce11.isEmpty()) {
                                    zzvj zzvjVar = this.f44922hKqkFVOXoB;
                                    if (zzvjVar == null) {
                                        throw null;
                                    }
                                    zzvjVar.mo41044jtfZsNJMlC(new ArrayList(this.f44945xad4fce11));
                                }
                                Mo29113lCixm = zzvmVar;
                                try {
                                    mo29132TnpuWeUzyhK(str2, Mo29113lCixm, jMo33866EcrQTnpuWeUzy2, j2);
                                    i4 = i;
                                    i5 = i2;
                                } catch (Exception e2) {
                                    e = e2;
                                    r10 = Mo29113lCixm;
                                    zzeg.m34737RSAaYb("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.f44896zyhKqkFVOX), e);
                                    arrayDeque.removeFirst();
                                    zzvpVar = new zzvp(zzvVar2, (Throwable) e, (boolean) i2, (zzvm) r10);
                                    mo29135XoBRSAaYbLdH(zzvpVar);
                                    zzvpVar2 = this.f44956qkFVOXoB;
                                    if (zzvpVar2 == null) {
                                        this.f44956qkFVOXoB = zzvpVar;
                                    } else {
                                        this.f44956qkFVOXoB = zzvpVar2.m41111zyhKqkFVOX(zzvpVar);
                                    }
                                    if (!arrayDeque.isEmpty()) {
                                        throw this.f44956qkFVOXoB;
                                    }
                                    i4 = i;
                                    i5 = 0;
                                }
                                mediaCrypto = null;
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            r10 = zzvmVar;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        r10 = zzvmVar;
                        i2 = i5;
                    }
                } catch (Exception e5) {
                    e = e5;
                    i = i4;
                    i2 = i5;
                }
                r10 = zzvmVar;
                zzeg.m34737RSAaYb("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.f44896zyhKqkFVOX), e);
                arrayDeque.removeFirst();
                zzvpVar = new zzvp(zzvVar2, (Throwable) e, (boolean) i2, (zzvm) r10);
                mo29135XoBRSAaYbLdH(zzvpVar);
                zzvpVar2 = this.f44956qkFVOXoB;
                if (zzvpVar2 == null) {
                    this.f44956qkFVOXoB = zzvpVar;
                } else {
                    this.f44956qkFVOXoB = zzvpVar2.m41111zyhKqkFVOX(zzvpVar);
                }
                if (!arrayDeque.isEmpty()) {
                    throw this.f44956qkFVOXoB;
                }
                i4 = i;
                i5 = 0;
                mediaCrypto = null;
            }
            this.f44953xm = mediaCrypto;
        } catch (zzvp e6) {
            throw m40103(e6, zzvVar, false, 4001);
        }
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public abstract zzvg mo29113lCixm(zzvm zzvmVar, zzv zzvVar, MediaCrypto mediaCrypto, float f);

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzmv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo29116EcrQTnpuWeU(int i, Object obj) {
        if (i != 11) {
            return;
        }
        zzmz zzmzVar = (zzmz) obj;
        zzmzVar.getClass();
        this.f44930Cixm = zzmzVar;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public void mo29117LdHgwGPDj() {
        m41116GPDjtfZsNJ();
        m41147hKqkFVOX();
        m41129xad4fce11();
        this.f44967HgwGPDjtfZsNJMl = -9223372036854775807L;
        this.f44931kFVOXoB = false;
        this.f44973bLdHgwGPDjtfZs = -9223372036854775807L;
        this.f44959EcrQTnpuWeUzy = false;
        this.f44920yhKqkFVOXoB = false;
        this.f44971Cixm = false;
        this.f44943hKqkFVO = false;
        this.f44957EcrQTnpuWeUzyhK = false;
        this.f44928lCixm = 0;
        this.f44977fZsNJMl = 0;
        this.f44939tfZsNJ = this.f44961qkFVOXoBRSAaY ? 1 : 0;
        this.f44972DjtfZsNJ = false;
        this.f44969sNJMlCi = 0L;
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final boolean m41122xb6ca75cb() {
        return m41140fZsNJMlCixm(this.f44981jtfZsNJMl);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final /* synthetic */ void m41123xa7fb02d5(zzlw zzlwVar) {
        this.f44926.set(m40118Cixm(zzlwVar, this.f44964ixm, 0));
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public float mo29121kFVOXoB(float f, zzv zzvVar, zzv[] zzvVarArr) {
        throw null;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m41124AaYbLdH(zzv zzvVar) {
        return this.f44958zyhK == null && mo40993tfZsNJ(zzvVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0191 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a1 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01c7 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x03eb A[LOOP:0: B:128:0x01fd->B:255:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:384:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:386:0x0604  */
    /* JADX WARN: Code duplicated, block: B:390:0x0617  */
    /* JADX WARN: Code duplicated, block: B:393:0x0622  */
    /* JADX WARN: Code duplicated, block: B:395:0x0625  */
    /* JADX WARN: Code duplicated, block: B:398:0x0634  */
    /* JADX WARN: Code duplicated, block: B:399:0x0637  */
    /* JADX WARN: Code duplicated, block: B:424:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:? A[LOOP:5: B:65:0x00d6->B:476:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, EDGE_INSN: B:71:0x00e9->B:111:0x01c1 BREAK  A[LOOP:5: B:65:0x00d6->B:476:?], TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f3 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0105 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x011d A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x012b A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TRY_ENTER, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x017e A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #5 {IllegalStateException -> 0x009c, blocks: (B:121:0x01d9, B:46:0x0099, B:56:0x00ac, B:58:0x00b0, B:61:0x00b9, B:64:0x00c7, B:65:0x00d6, B:69:0x00e3, B:71:0x00e9, B:111:0x01c1, B:113:0x01c7, B:114:0x01ca, B:116:0x01d0, B:118:0x01d4, B:72:0x00f3, B:74:0x00f9, B:75:0x0105, B:77:0x0115, B:80:0x0125, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0143, B:90:0x0160, B:91:0x0168, B:92:0x0169, B:94:0x0170, B:96:0x0178, B:98:0x017e, B:99:0x0185, B:101:0x0191, B:102:0x019a, B:107:0x01b5, B:109:0x01bb, B:105:0x01a1, B:79:0x011d, B:110:0x01be, B:125:0x01e8, B:127:0x01ef, B:128:0x01fd, B:130:0x0201, B:137:0x0218, B:139:0x021e, B:141:0x0226, B:143:0x0230, B:145:0x0238, B:147:0x023e, B:149:0x0244, B:152:0x024e, B:153:0x025b, B:155:0x0261, B:157:0x026d, B:166:0x027e, B:167:0x0286, B:168:0x028e, B:169:0x0296, B:170:0x029e, B:171:0x02a6, B:173:0x02b2, B:174:0x02b7, B:175:0x02bd, B:176:0x02be, B:178:0x02c2, B:180:0x02c6, B:182:0x02ca, B:183:0x02cd, B:185:0x02d3, B:187:0x02e2), top: B:408:0x0028 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzvt] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public void mo29123EcrQTnpuWeU(long j, long j2) throws Throwable {
        boolean z;
        ?? r12;
        ?? r13;
        boolean z2;
        ?? r2;
        zzvl zzvlVarMo29151Cixm;
        int i;
        StackTraceElement[] stackTrace;
        boolean z3;
        ?? r3;
        boolean z4;
        zzlw zzlwVarM40116x6428a58a;
        zziv zzivVar;
        int iM40118Cixm;
        byte b;
        zzv zzvVar;
        long jM40133Cixm;
        zzv zzvVar2;
        Throwable th;
        boolean z5 = true;
        try {
            try {
                if (this.f44954qkFVOXoBRSAaY) {
                    mo29153sNJMlCixm();
                    return;
                }
                int i2 = 2;
                if (this.f44950Cixm == null && !m41144JMlC(2)) {
                    return;
                }
                m41121x30d4d93a();
                byte b2 = -5;
                ?? r6 = 0;
                try {
                    try {
                        try {
                            try {
                                if (this.f44982x9b5a29ab) {
                                    try {
                                        try {
                                            Trace.beginSection("bypassRender");
                                            while (true) {
                                                zzgtj.m37382lCixm(this.f44954qkFVOXoBRSAaY ^ z5);
                                                zzva zzvaVar = this.f44936LdHgwGPDjtfZ;
                                                try {
                                                    if (zzvaVar.m41083zyhKqkFVOX()) {
                                                        ByteBuffer byteBuffer = zzvaVar.f43743RSAaYb;
                                                        int i3 = this.f44937puWeUzyh;
                                                        int iM41079EcrQTnpuWeU = zzvaVar.m41079EcrQTnpuWeU();
                                                        long j3 = zzvaVar.f43746jtfZsNJMlC;
                                                        boolean zM41125gwGPDjtfZsNJ = m41125gwGPDjtfZsNJ(m40133Cixm(), zzvaVar.m41080RSAaYbLdHgwGP());
                                                        boolean zM40073EcrQTnpuWeUzy = zzvaVar.m40073EcrQTnpuWeUzy();
                                                        zzv zzvVar3 = this.f44963MlCixm;
                                                        if (zzvVar3 == null) {
                                                            throw r6;
                                                        }
                                                        if (mo29110sNJMl(j, j2, null, byteBuffer, i3, 0, iM41079EcrQTnpuWeU, j3, zM41125gwGPDjtfZsNJ, zM40073EcrQTnpuWeUzy, zzvVar3)) {
                                                            mo29136zyhKq(zzvaVar.m41080RSAaYbLdHgwGP());
                                                            zzvaVar.mo40078zyhKqkFVOX();
                                                            r3 = 0;
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        z4 = false;
                                                        break;
                                                    }
                                                    r3 = r6;
                                                    if (this.f44944XoBRSAaYbLdH) {
                                                        z5 = true;
                                                        this.f44954qkFVOXoBRSAaY = true;
                                                        z4 = false;
                                                        break;
                                                    }
                                                    z5 = true;
                                                    if (this.f44946zyhKq) {
                                                        zzgtj.m37382lCixm(zzvaVar.m41082OXoBRSAaYbL(this.f44975Cixm));
                                                        z4 = false;
                                                        this.f44946zyhKq = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    if (this.f44935JMlC) {
                                                        if (!zzvaVar.m41083zyhKqkFVOX()) {
                                                            m41112();
                                                            this.f44935JMlC = z4;
                                                            m41121x30d4d93a();
                                                            if (!this.f44982x9b5a29ab) {
                                                                break;
                                                            }
                                                            zzgtj.m37382lCixm(!this.f44944XoBRSAaYbLdH);
                                                            zzlwVarM40116x6428a58a = m40116x6428a58a();
                                                            zzivVar = this.f44975Cixm;
                                                            zzivVar.mo40078zyhKqkFVOX();
                                                            while (true) {
                                                                zzivVar.mo40078zyhKqkFVOX();
                                                                iM40118Cixm = m40118Cixm(zzlwVarM40116x6428a58a, zzivVar, z4 ? 1 : 0);
                                                                b = -5;
                                                                if (iM40118Cixm != -5) {
                                                                    mo29142qkFVOXoBRSAaY(zzlwVarM40116x6428a58a);
                                                                    break;
                                                                }
                                                                if (iM40118Cixm != -4) {
                                                                    if (mo40110XoBRSAaYbLdHgw()) {
                                                                        break;
                                                                    }
                                                                    m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                    break;
                                                                }
                                                                if (zzivVar.m40073EcrQTnpuWeUzy()) {
                                                                    this.f44944XoBRSAaYbLdH = true;
                                                                    m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                    break;
                                                                }
                                                                this.f44960npuWeUzy = Math.max(this.f44960npuWeUzy, zzivVar.f43746jtfZsNJMlC);
                                                                if (mo40110XoBRSAaYbLdHgw()) {
                                                                    m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                } else {
                                                                    m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                }
                                                                if (this.f44949RSAaYbLdHgwGPDjt) {
                                                                    zzvVar2 = this.f44950Cixm;
                                                                    if (zzvVar2 != null) {
                                                                        throw r3;
                                                                    }
                                                                    this.f44963MlCixm = zzvVar2;
                                                                    if (Objects.equals(zzvVar2.f44838EcrQTnpuWeU, "audio/opus")) {
                                                                        int iM37447oBRSAaY = zzgv.m37447oBRSAaY((byte[]) this.f44963MlCixm.f44850DjtfZsNJMl.get(z4 ? 1 : 0));
                                                                        zzt zztVarM41078zyhKqkFVOX = this.f44963MlCixm.m41078zyhKqkFVOX();
                                                                        zztVarM41078zyhKqkFVOX.m40833fZsNJMl(iM37447oBRSAaY);
                                                                        this.f44963MlCixm = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
                                                                    }
                                                                    mo29139RSAaYbLdHgwGPDjt(this.f44963MlCixm, r3);
                                                                    this.f44949RSAaYbLdHgwGPDjt = z4;
                                                                }
                                                                zzivVar.m40086DjtfZs();
                                                                zzvVar = this.f44963MlCixm;
                                                                if (zzvVar != null) {
                                                                    if (zzivVar.m40081oBRSAaY()) {
                                                                        zzivVar.f43742EcrQTnpuWeUzy = this.f44963MlCixm;
                                                                        mo29156DjtfZsNJ(zzivVar);
                                                                    }
                                                                    if (zzgv.m37445jtfZsNJMlC(m40133Cixm(), zzivVar.f43746jtfZsNJMlC)) {
                                                                        this.f44917vIEcrQTnpuWeU.m41002zyhKqkFVOX(zzivVar, this.f44963MlCixm.f44850DjtfZsNJMl);
                                                                    }
                                                                }
                                                                if (!zzvaVar.m41083zyhKqkFVOX()) {
                                                                    jM40133Cixm = m40133Cixm();
                                                                    if (m41125gwGPDjtfZsNJ(jM40133Cixm, zzvaVar.m41080RSAaYbLdHgwGP()) == m41125gwGPDjtfZsNJ(jM40133Cixm, zzivVar.f43746jtfZsNJMlC)) {
                                                                    }
                                                                    this.f44946zyhKq = true;
                                                                    break;
                                                                }
                                                                if (!zzvaVar.m41082OXoBRSAaYbL(zzivVar)) {
                                                                    this.f44946zyhKq = true;
                                                                    break;
                                                                }
                                                            }
                                                            if (zzvaVar.m41083zyhKqkFVOX()) {
                                                                zzvaVar.m40086DjtfZs();
                                                            }
                                                            if (!zzvaVar.m41083zyhKqkFVOX()) {
                                                                break;
                                                                break;
                                                            }
                                                            continue;
                                                        } else {
                                                            b = -5;
                                                        }
                                                        r6 = r3;
                                                    } else {
                                                        zzgtj.m37382lCixm(!this.f44944XoBRSAaYbLdH);
                                                        zzlwVarM40116x6428a58a = m40116x6428a58a();
                                                        zzivVar = this.f44975Cixm;
                                                        zzivVar.mo40078zyhKqkFVOX();
                                                        while (true) {
                                                            zzivVar.mo40078zyhKqkFVOX();
                                                            iM40118Cixm = m40118Cixm(zzlwVarM40116x6428a58a, zzivVar, z4 ? 1 : 0);
                                                            b = -5;
                                                            if (iM40118Cixm != -5) {
                                                                mo29142qkFVOXoBRSAaY(zzlwVarM40116x6428a58a);
                                                                break;
                                                            }
                                                            if (iM40118Cixm != -4) {
                                                                if (mo40110XoBRSAaYbLdHgw()) {
                                                                    break;
                                                                }
                                                                m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                break;
                                                            }
                                                            if (zzivVar.m40073EcrQTnpuWeUzy()) {
                                                                this.f44944XoBRSAaYbLdH = true;
                                                                m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                break;
                                                            }
                                                            this.f44960npuWeUzy = Math.max(this.f44960npuWeUzy, zzivVar.f43746jtfZsNJMlC);
                                                            if (mo40110XoBRSAaYbLdHgw() || this.f44964ixm.m40074RSAaYb()) {
                                                                m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                            }
                                                            if (this.f44949RSAaYbLdHgwGPDjt) {
                                                                zzvVar2 = this.f44950Cixm;
                                                                if (zzvVar2 != null) {
                                                                    throw r3;
                                                                }
                                                                this.f44963MlCixm = zzvVar2;
                                                                if (Objects.equals(zzvVar2.f44838EcrQTnpuWeU, "audio/opus") && !this.f44963MlCixm.f44850DjtfZsNJMl.isEmpty()) {
                                                                    int iM37447oBRSAaY2 = zzgv.m37447oBRSAaY((byte[]) this.f44963MlCixm.f44850DjtfZsNJMl.get(z4 ? 1 : 0));
                                                                    zzt zztVarM41078zyhKqkFVOX2 = this.f44963MlCixm.m41078zyhKqkFVOX();
                                                                    zztVarM41078zyhKqkFVOX2.m40833fZsNJMl(iM37447oBRSAaY2);
                                                                    this.f44963MlCixm = zztVarM41078zyhKqkFVOX2.m40858RSAaYbLdHgwGP();
                                                                }
                                                                mo29139RSAaYbLdHgwGPDjt(this.f44963MlCixm, r3);
                                                                this.f44949RSAaYbLdHgwGPDjt = z4;
                                                            }
                                                            zzivVar.m40086DjtfZs();
                                                            zzvVar = this.f44963MlCixm;
                                                            if (zzvVar != null && Objects.equals(zzvVar.f44838EcrQTnpuWeU, "audio/opus")) {
                                                                if (zzivVar.m40081oBRSAaY()) {
                                                                    zzivVar.f43742EcrQTnpuWeUzy = this.f44963MlCixm;
                                                                    mo29156DjtfZsNJ(zzivVar);
                                                                }
                                                                if (zzgv.m37445jtfZsNJMlC(m40133Cixm(), zzivVar.f43746jtfZsNJMlC)) {
                                                                    this.f44917vIEcrQTnpuWeU.m41002zyhKqkFVOX(zzivVar, this.f44963MlCixm.f44850DjtfZsNJMl);
                                                                }
                                                            }
                                                            if (!zzvaVar.m41083zyhKqkFVOX()) {
                                                                jM40133Cixm = m40133Cixm();
                                                                if (m41125gwGPDjtfZsNJ(jM40133Cixm, zzvaVar.m41080RSAaYbLdHgwGP()) == m41125gwGPDjtfZsNJ(jM40133Cixm, zzivVar.f43746jtfZsNJMlC)) {
                                                                }
                                                                this.f44946zyhKq = true;
                                                                break;
                                                            }
                                                            if (!zzvaVar.m41082OXoBRSAaYbL(zzivVar)) {
                                                                this.f44946zyhKq = true;
                                                                break;
                                                            }
                                                        }
                                                        if (zzvaVar.m41083zyhKqkFVOX()) {
                                                            zzvaVar.m40086DjtfZs();
                                                        }
                                                        if (!zzvaVar.m41083zyhKqkFVOX() && !this.f44944XoBRSAaYbLdH && !this.f44935JMlC) {
                                                            break;
                                                        }
                                                        r6 = r3;
                                                    }
                                                } catch (IllegalStateException e) {
                                                    e = e;
                                                    z5 = true;
                                                    b2 = 0;
                                                    z = z5;
                                                    r13 = b2;
                                                    z2 = e instanceof MediaCodec.CodecException;
                                                    if (!z2) {
                                                        stackTrace = e.getStackTrace();
                                                        if (stackTrace.length > 0) {
                                                        }
                                                        throw e;
                                                    }
                                                    mo29135XoBRSAaYbLdH(e);
                                                    if (z2) {
                                                        r2 = r13;
                                                    } else {
                                                        r2 = r13;
                                                    }
                                                    if (r2 != 0) {
                                                        m41150oBRSAaYbLdHgwGPD();
                                                    }
                                                    zzvlVarMo29151Cixm = mo29151Cixm(e, this.f44924fZsNJMlCixm);
                                                    if (zzvlVarMo29151Cixm.f44888hKqkFVOX == 1101) {
                                                        i = 4006;
                                                    } else {
                                                        i = 4003;
                                                    }
                                                    throw m40103(zzvlVarMo29151Cixm, this.f44950Cixm, r2, i);
                                                }
                                            }
                                            Trace.endSection();
                                        } catch (MediaCodec.CryptoException e2) {
                                            e = e2;
                                            b2 = 0;
                                            r12 = b2;
                                            throw m40103(e, this.f44950Cixm, r12, zzfl.m35702puWeUzyhK(e.getErrorCode()));
                                        }
                                    } catch (IllegalStateException e3) {
                                        e = e3;
                                    }
                                } else {
                                    byte b3 = -5;
                                    Throwable th2 = null;
                                    boolean z6 = false;
                                    if (this.f44922hKqkFVOXoB != null) {
                                        long jMo33866EcrQTnpuWeUzy = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy();
                                        Trace.beginSection("drainAndFeed");
                                        long j4 = jMo33866EcrQTnpuWeUzy;
                                        while (true) {
                                            zzvj zzvjVar = this.f44922hKqkFVOXoB;
                                            if (zzvjVar == null) {
                                                throw th2;
                                            }
                                            if (m41117hKqkFVOXoB()) {
                                                th = th2;
                                            } else {
                                                try {
                                                    MediaCodec.BufferInfo bufferInfo = this.f44976tfZsNJMlCixm;
                                                    int iMo41045qkFVOXoBRSAaY = zzvjVar.mo41045qkFVOXoBRSAaY(bufferInfo);
                                                    if (iMo41045qkFVOXoBRSAaY >= 0) {
                                                        th = th2;
                                                        bufferInfo.presentationTimeUs -= this.f44969sNJMlCi;
                                                        if (!this.f44971Cixm) {
                                                            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                                                                m41133MlCixm();
                                                                break;
                                                            }
                                                            this.f44937puWeUzyh = iMo41045qkFVOXoBRSAaY;
                                                            ByteBuffer byteBufferMo41048jtfZsNJMl = zzvjVar.mo41048jtfZsNJMl(iMo41045qkFVOXoBRSAaY);
                                                            this.f44934fZsNJMlCix = byteBufferMo41048jtfZsNJMl;
                                                            if (byteBufferMo41048jtfZsNJMl != null) {
                                                                byteBufferMo41048jtfZsNJMl.position(bufferInfo.offset);
                                                                this.f44934fZsNJMlCix.limit(bufferInfo.offset + bufferInfo.size);
                                                            }
                                                            zzv zzvVar4 = (zzv) this.f44916GPDjtfZsNJMl.f44911RSAaYb.m35522oBRSAaY(bufferInfo.presentationTimeUs);
                                                            if (zzvVar4 == null && this.f44938NJMlC && this.f44927x30d4d93a != null) {
                                                                zzvVar4 = (zzv) this.f44916GPDjtfZsNJMl.f44911RSAaYb.m35518RSAaYb();
                                                            }
                                                            if (zzvVar4 != null) {
                                                                this.f44963MlCixm = zzvVar4;
                                                            } else if (this.f44932AaYbLdH && this.f44963MlCixm != null) {
                                                            }
                                                            zzv zzvVar5 = this.f44963MlCixm;
                                                            if (zzvVar5 == null) {
                                                                throw th;
                                                            }
                                                            mo29139RSAaYbLdHgwGPDjt(zzvVar5, this.f44927x30d4d93a);
                                                            this.f44932AaYbLdH = z6;
                                                            this.f44938NJMlC = z6;
                                                        } else {
                                                            this.f44971Cixm = z6;
                                                            zzvjVar.mo41031DjtfZs(iMo41045qkFVOXoBRSAaY, z6);
                                                            if (!m41120EcrQTnpuW(j4)) {
                                                                break;
                                                                break;
                                                            }
                                                            th2 = th;
                                                            z5 = true;
                                                            i2 = 2;
                                                            z6 = false;
                                                            b3 = -5;
                                                        }
                                                    } else {
                                                        if (iMo41045qkFVOXoBRSAaY != -2) {
                                                            if (this.f44918yhKqkFVOX && (this.f44944XoBRSAaYbLdH || this.f44928lCixm == i2)) {
                                                                m41133MlCixm();
                                                            }
                                                            long j5 = this.f44973bLdHgwGPDjtfZs;
                                                            if (j5 != -9223372036854775807L && j5 + 100 < m40135tfZsNJMlCixm().mo33868zyhKqkFVOX()) {
                                                                m41133MlCixm();
                                                            }
                                                            th = th2;
                                                            break;
                                                        }
                                                        this.f44942TnpuWeUzyhK = z5;
                                                        zzvj zzvjVar2 = this.f44922hKqkFVOXoB;
                                                        if (zzvjVar2 == null) {
                                                            throw th2;
                                                        }
                                                        MediaFormat mediaFormatMo41047oBRSAaY = zzvjVar2.mo41047oBRSAaY();
                                                        if (this.f44962sNJMlC != 0 && mediaFormatMo41047oBRSAaY.getInteger("width") == 32 && mediaFormatMo41047oBRSAaY.getInteger("height") == 32) {
                                                            this.f44971Cixm = z5;
                                                        } else {
                                                            if (Build.VERSION.SDK_INT >= 29 && !this.f44945xad4fce11.isEmpty()) {
                                                                zzgww<String> zzgwwVar = this.f44945xad4fce11;
                                                                zziz zzizVar = zziz.f43770EcrQTnpuWeUzy;
                                                                zziy zziyVar = new zziy();
                                                                for (String str : zzgwwVar) {
                                                                    if (mediaFormatMo41047oBRSAaY.containsKey(str)) {
                                                                        int valueTypeForKey = mediaFormatMo41047oBRSAaY.getValueTypeForKey(str);
                                                                        if (valueTypeForKey == z5) {
                                                                            zziyVar.m40140zyhKqkFVOX(str, mediaFormatMo41047oBRSAaY.getInteger(str));
                                                                        } else if (valueTypeForKey == i2) {
                                                                            zziyVar.m40137EcrQTnpuWeUzy(str, mediaFormatMo41047oBRSAaY.getLong(str));
                                                                        } else if (valueTypeForKey == 3) {
                                                                            zziyVar.m40139ixm(str, mediaFormatMo41047oBRSAaY.getFloat(str));
                                                                        } else if (valueTypeForKey == 4) {
                                                                            zziyVar.m40138RSAaYb(str, mediaFormatMo41047oBRSAaY.getString(str));
                                                                        } else if (valueTypeForKey == 5) {
                                                                            zziyVar.m40143oBRSAaY(str, mediaFormatMo41047oBRSAaY.getByteBuffer(str));
                                                                        }
                                                                    }
                                                                }
                                                                zziz zzizVarM40142qkFVOXoBRSAaY = zziyVar.m40142qkFVOXoBRSAaY();
                                                                if (!zzizVarM40142qkFVOXoBRSAaY.equals(this.f44923lCixm)) {
                                                                    this.f44923lCixm = zzizVarM40142qkFVOXoBRSAaY;
                                                                    mo29127NJMlC(zzizVarM40142qkFVOXoBRSAaY);
                                                                }
                                                            }
                                                            this.f44927x30d4d93a = mediaFormatMo41047oBRSAaY;
                                                            this.f44932AaYbLdH = z5;
                                                        }
                                                        th = th2;
                                                        if (!m41120EcrQTnpuW(j4)) {
                                                            break;
                                                        }
                                                        th2 = th;
                                                        z5 = true;
                                                        i2 = 2;
                                                        z6 = false;
                                                        b3 = -5;
                                                    }
                                                } catch (IllegalStateException e4) {
                                                    e = e4;
                                                    z3 = z6;
                                                    z = true;
                                                    r13 = z3;
                                                    z2 = e instanceof MediaCodec.CodecException;
                                                    if (!z2) {
                                                        stackTrace = e.getStackTrace();
                                                        if (stackTrace.length > 0) {
                                                        }
                                                        throw e;
                                                    }
                                                    mo29135XoBRSAaYbLdH(e);
                                                    if (z2) {
                                                        r2 = r13;
                                                    } else {
                                                        r2 = r13;
                                                    }
                                                    if (r2 != 0) {
                                                        m41150oBRSAaYbLdHgwGPD();
                                                    }
                                                    zzvlVarMo29151Cixm = mo29151Cixm(e, this.f44924fZsNJMlCixm);
                                                    if (zzvlVarMo29151Cixm.f44888hKqkFVOX == 1101) {
                                                        i = 4006;
                                                    } else {
                                                        i = 4003;
                                                    }
                                                    throw m40103(zzvlVarMo29151Cixm, this.f44950Cixm, r2, i);
                                                }
                                            }
                                            boolean z7 = (this.f44972DjtfZsNJ || this.f44976tfZsNJMlCixm.presentationTimeUs < m40133Cixm()) ? true : z6;
                                            this.f44943hKqkFVO = z7;
                                            long j6 = this.f44916GPDjtfZsNJMl.f44914oBRSAaY;
                                            boolean z8 = (j6 == -9223372036854775807L || j6 > this.f44976tfZsNJMlCixm.presentationTimeUs) ? z6 : true;
                                            this.f44957EcrQTnpuWeUzyhK = z8;
                                            ByteBuffer byteBuffer2 = this.f44934fZsNJMlCix;
                                            int i4 = this.f44937puWeUzyh;
                                            MediaCodec.BufferInfo bufferInfo2 = this.f44976tfZsNJMlCixm;
                                            long j7 = j4;
                                            int i5 = bufferInfo2.flags;
                                            long j8 = bufferInfo2.presentationTimeUs;
                                            zzv zzvVar6 = this.f44963MlCixm;
                                            if (zzvVar6 == null) {
                                                throw th;
                                            }
                                            if (mo29110sNJMl(j, j2, zzvjVar, byteBuffer2, i4, i5, 1, j8, z7, z8, zzvVar6)) {
                                                mo29136zyhKq(bufferInfo2.presentationTimeUs);
                                                boolean z9 = (bufferInfo2.flags & 4) != 0;
                                                if (!z9 && this.f44931kFVOXoB && this.f44957EcrQTnpuWeUzyhK) {
                                                    this.f44973bLdHgwGPDjtfZs = m40135tfZsNJMlCixm().mo33868zyhKqkFVOX();
                                                }
                                                m41147hKqkFVOX();
                                                if (z9) {
                                                    m41133MlCixm();
                                                } else {
                                                    j4 = j7;
                                                    if (!m41120EcrQTnpuW(j4)) {
                                                        break;
                                                        break;
                                                    }
                                                    th2 = th;
                                                    z5 = true;
                                                    i2 = 2;
                                                    z6 = false;
                                                    b3 = -5;
                                                }
                                            }
                                            j4 = j7;
                                            break;
                                        }
                                        do {
                                            zzvj zzvjVar3 = this.f44922hKqkFVOXoB;
                                            if (zzvjVar3 != null && this.f44928lCixm != 2 && !this.f44944XoBRSAaYbLdH) {
                                                if (this.f44965Cixm < 0) {
                                                    int iMo41037ixm = zzvjVar3.mo41037ixm();
                                                    this.f44965Cixm = iMo41037ixm;
                                                    if (iMo41037ixm >= 0) {
                                                        zziv zzivVar2 = this.f44964ixm;
                                                        zzivVar2.f43743RSAaYb = zzvjVar3.mo41039YbLdHgw(iMo41037ixm);
                                                        zzivVar2.mo40078zyhKqkFVOX();
                                                    }
                                                }
                                                z = true;
                                                if (this.f44928lCixm == 1) {
                                                    if (!this.f44918yhKqkFVOX) {
                                                        this.f44931kFVOXoB = true;
                                                        zzvjVar3.mo41041zyhKqkFVOX(this.f44965Cixm, 0, 0, 0L, 4);
                                                        m41116GPDjtfZsNJ();
                                                    }
                                                    this.f44928lCixm = 2;
                                                    break;
                                                }
                                                try {
                                                    if (this.f44920yhKqkFVOXoB) {
                                                        this.f44920yhKqkFVOXoB = false;
                                                        ByteBuffer byteBuffer3 = this.f44964ixm.f43743RSAaYb;
                                                        if (byteBuffer3 == null) {
                                                            throw th;
                                                        }
                                                        byteBuffer3.put(f44915xb182ba07);
                                                        zzvjVar3.mo41041zyhKqkFVOX(this.f44965Cixm, 0, 38, 0L, 0);
                                                        m41116GPDjtfZsNJ();
                                                        this.f44959EcrQTnpuWeUzy = true;
                                                    } else {
                                                        if (this.f44939tfZsNJ == 1) {
                                                            int i6 = 0;
                                                            while (true) {
                                                                zzv zzvVar7 = this.f44981jtfZsNJMl;
                                                                if (zzvVar7 == null) {
                                                                    throw th;
                                                                }
                                                                if (i6 >= zzvVar7.f44850DjtfZsNJMl.size()) {
                                                                    this.f44939tfZsNJ = 2;
                                                                    break;
                                                                }
                                                                byte[] bArr = (byte[]) this.f44981jtfZsNJMl.f44850DjtfZsNJMl.get(i6);
                                                                ByteBuffer byteBuffer4 = this.f44964ixm.f43743RSAaYb;
                                                                if (byteBuffer4 == null) {
                                                                    throw th;
                                                                }
                                                                byteBuffer4.put(bArr);
                                                                i6++;
                                                            }
                                                        }
                                                        ByteBuffer byteBuffer5 = this.f44964ixm.f43743RSAaYb;
                                                        if (byteBuffer5 == null) {
                                                            throw th;
                                                        }
                                                        int iPosition = byteBuffer5.position();
                                                        final zzlw zzlwVarM40116x6428a58a2 = m40116x6428a58a();
                                                        try {
                                                            zzvjVar3.mo41029EcrQTnpuWeUzy(new Runnable() { // from class: com.google.android.gms.internal.ads.zzvq
                                                                @Override // java.lang.Runnable
                                                                public final /* synthetic */ void run() {
                                                                    this.f44907hKqkFVOX.m41123xa7fb02d5(zzlwVarM40116x6428a58a2);
                                                                }
                                                            });
                                                            int i7 = this.f44926.get();
                                                            if (i7 == -3) {
                                                                if (!mo40110XoBRSAaYbLdHgw()) {
                                                                    break;
                                                                }
                                                                m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                break;
                                                            }
                                                            if (i7 == -5) {
                                                                if (this.f44939tfZsNJ == 2) {
                                                                    this.f44964ixm.mo40078zyhKqkFVOX();
                                                                    this.f44939tfZsNJ = 1;
                                                                }
                                                                mo29142qkFVOXoBRSAaY(zzlwVarM40116x6428a58a2);
                                                            } else {
                                                                zziv zzivVar3 = this.f44964ixm;
                                                                if (zzivVar3.m40073EcrQTnpuWeUzy()) {
                                                                    m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                    if (this.f44939tfZsNJ == 2) {
                                                                        zzivVar3.mo40078zyhKqkFVOX();
                                                                        this.f44939tfZsNJ = 1;
                                                                    }
                                                                    this.f44944XoBRSAaYbLdH = true;
                                                                    if (this.f44959EcrQTnpuWeUzy) {
                                                                        if (!this.f44918yhKqkFVOX) {
                                                                            this.f44931kFVOXoB = true;
                                                                            zzvjVar3.mo41041zyhKqkFVOX(this.f44965Cixm, 0, 0, 0L, 4);
                                                                            m41116GPDjtfZsNJ();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    }
                                                                    m41133MlCixm();
                                                                    break;
                                                                }
                                                                if (this.f44959EcrQTnpuWeUzy || zzivVar3.m40076ixm()) {
                                                                    long j9 = zzivVar3.f43746jtfZsNJMlC;
                                                                    if (!mo29145EcrQTnpuWeUzyhK(zzivVar3)) {
                                                                        boolean zM40089YbLdHgwGPDjtfZsN = zzivVar3.m40089YbLdHgwGPDjtfZsN();
                                                                        if (zM40089YbLdHgwGPDjtfZsN) {
                                                                            zzivVar3.f43744ixm.m40084ixm(iPosition);
                                                                        }
                                                                        if (this.f44949RSAaYbLdHgwGPDjt) {
                                                                            zzfh zzfhVar = m41153ZsNJMlCi().f44911RSAaYb;
                                                                            zzv zzvVar8 = this.f44950Cixm;
                                                                            if (zzvVar8 == null) {
                                                                                throw th;
                                                                            }
                                                                            zzfhVar.m35520zyhKqkFVOX(j9, zzvVar8);
                                                                            this.f44949RSAaYbLdHgwGPDjt = false;
                                                                        }
                                                                        this.f44960npuWeUzy = Math.max(this.f44960npuWeUzy, j9);
                                                                        if (mo40110XoBRSAaYbLdHgw() || zzivVar3.m40074RSAaYb()) {
                                                                            m41153ZsNJMlCi().f44914oBRSAaY = this.f44960npuWeUzy;
                                                                        }
                                                                        zzivVar3.m40086DjtfZs();
                                                                        if (zzivVar3.m40081oBRSAaY()) {
                                                                            mo29156DjtfZsNJ(zzivVar3);
                                                                        }
                                                                        if (this.f44972DjtfZsNJ) {
                                                                            long j10 = this.f44960npuWeUzy;
                                                                            if (j9 <= j10) {
                                                                                this.f44969sNJMlCi += (j10 - j9) + 1;
                                                                            }
                                                                            this.f44960npuWeUzy = j9;
                                                                            this.f44972DjtfZsNJ = false;
                                                                        }
                                                                        mo29124fZsNJMlCix(zzivVar3);
                                                                        int iMo29134hKqkFVO = mo29134hKqkFVO(zzivVar3);
                                                                        long j11 = j9 + this.f44969sNJMlCi;
                                                                        if (zM40089YbLdHgwGPDjtfZsN) {
                                                                            zzvjVar3.mo41040puWeUzyhK(this.f44965Cixm, 0, zzivVar3.f43744ixm, j11, iMo29134hKqkFVO);
                                                                        } else {
                                                                            int i8 = this.f44965Cixm;
                                                                            ByteBuffer byteBuffer6 = zzivVar3.f43743RSAaYb;
                                                                            if (byteBuffer6 == null) {
                                                                                throw th;
                                                                            }
                                                                            zzvjVar3.mo41041zyhKqkFVOX(i8, 0, byteBuffer6.limit(), j11, iMo29134hKqkFVO);
                                                                        }
                                                                        m41116GPDjtfZsNJ();
                                                                        this.f44959EcrQTnpuWeUzy = true;
                                                                        this.f44939tfZsNJ = 0;
                                                                        this.f44966.f43777ixm++;
                                                                    }
                                                                } else {
                                                                    zzivVar3.mo40078zyhKqkFVOX();
                                                                    if (this.f44939tfZsNJ == 2) {
                                                                        this.f44939tfZsNJ = 1;
                                                                    }
                                                                }
                                                            }
                                                        } catch (zziu e5) {
                                                            mo29135XoBRSAaYbLdH(e5);
                                                            m41144JMlC(0);
                                                            m41118lCixm();
                                                        }
                                                    }
                                                } catch (IllegalStateException e6) {
                                                    e = e6;
                                                    r13 = 0;
                                                    z2 = e instanceof MediaCodec.CodecException;
                                                    if (!z2) {
                                                        stackTrace = e.getStackTrace();
                                                        if (stackTrace.length > 0 || !stackTrace[r13].getClassName().equals("android.media.MediaCodec")) {
                                                            throw e;
                                                        }
                                                    }
                                                    mo29135XoBRSAaYbLdH(e);
                                                    if (z2 || !((MediaCodec.CodecException) e).isRecoverable()) {
                                                        r2 = r13;
                                                    } else {
                                                        r2 = z;
                                                    }
                                                    if (r2 != 0) {
                                                        m41150oBRSAaYbLdHgwGPD();
                                                    }
                                                    zzvlVarMo29151Cixm = mo29151Cixm(e, this.f44924fZsNJMlCixm);
                                                    if (zzvlVarMo29151Cixm.f44888hKqkFVOX == 1101) {
                                                        i = 4006;
                                                    } else {
                                                        i = 4003;
                                                    }
                                                    throw m40103(zzvlVarMo29151Cixm, this.f44950Cixm, r2, i);
                                                }
                                            }
                                            break;
                                        } while (m41120EcrQTnpuW(j4));
                                        Trace.endSection();
                                    } else {
                                        this.f44966.f43774RSAaYb += m40126MlCixm(j);
                                        m41144JMlC(1);
                                    }
                                }
                                this.f44966.m40148zyhKqkFVOX();
                            } catch (IllegalStateException e7) {
                                e = e7;
                                z3 = false;
                            }
                        } catch (IllegalStateException e8) {
                            e = e8;
                        }
                    } catch (MediaCodec.CryptoException e9) {
                        e = e9;
                    }
                } catch (MediaCodec.CryptoException e10) {
                    e = e10;
                    throw m40103(e, this.f44950Cixm, r12, zzfl.m35702puWeUzyhK(e.getErrorCode()));
                } catch (IllegalStateException e11) {
                    e = e11;
                    z2 = e instanceof MediaCodec.CodecException;
                    if (!z2) {
                        stackTrace = e.getStackTrace();
                        if (stackTrace.length > 0) {
                        }
                        throw e;
                    }
                    mo29135XoBRSAaYbLdH(e);
                    if (z2) {
                        r2 = r13;
                    } else {
                        r2 = r13;
                    }
                    if (r2 != 0) {
                        m41150oBRSAaYbLdHgwGPD();
                    }
                    zzvlVarMo29151Cixm = mo29151Cixm(e, this.f44924fZsNJMlCixm);
                    if (zzvlVarMo29151Cixm.f44888hKqkFVOX == 1101) {
                        i = 4006;
                    } else {
                        i = 4003;
                    }
                    throw m40103(zzvlVarMo29151Cixm, this.f44950Cixm, r2, i);
                }
            } catch (MediaCodec.CryptoException e12) {
                e = e12;
                r12 = 0;
            }
        } catch (IllegalStateException e13) {
            e = e13;
            z = true;
        }
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public void mo29124fZsNJMlCix(zziv zzivVar) {
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final boolean m41125gwGPDjtfZsNJ(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzv zzvVar = this.f44963MlCixm;
        return (zzvVar != null && Objects.equals(zzvVar.f44838EcrQTnpuWeU, "audio/opus") && zzgv.m37445jtfZsNJMlC(j, j2)) ? false : true;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public abstract int mo29125JMlC(zzvv zzvvVar, zzv zzvVar);

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public boolean mo29126puWeUzyh(zzv zzvVar) {
        return true;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public abstract void mo29127NJMlC(zziz zzizVar);

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
    public boolean mo40993tfZsNJ(zzv zzvVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo29128kFVOXoBRSAaY(zzv[] zzvVarArr, long j, long j2, zzxk zzxkVar) {
        if (this.f44916GPDjtfZsNJMl.f44912ixm == -9223372036854775807L) {
            m41115RSAaYbLdHg(new zzvs(-9223372036854775807L, j, j2));
            if (this.f44968sNJMlCixm) {
                mo29107GPDjtfZsNJMl();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.f44955YbLdHgwG;
        if (arrayDeque.isEmpty()) {
            long j3 = this.f44960npuWeUzy;
            if (j3 != -9223372036854775807L) {
                long j4 = this.f44921sNJMl;
                if (j4 != -9223372036854775807L) {
                }
            }
            m41115RSAaYbLdHg(new zzvs(-9223372036854775807L, j, j2));
            if (this.f44916GPDjtfZsNJMl.f44912ixm != -9223372036854775807L) {
                mo29107GPDjtfZsNJMl();
                return;
            }
            return;
        }
        arrayDeque.add(new zzvs(this.f44960npuWeUzy, j, j2));
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final float m41126vIEcrQTnpuWeUz() {
        return this.f44970JMlC;
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final long m41127npuWeUzy() {
        return this.f44960npuWeUzy;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK */
    public void mo29132TnpuWeUzyhK(String str, zzvg zzvgVar, long j, long j2) {
        throw null;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final /* synthetic */ zzmz m41128fZsNJMlCixm() {
        return this.f44930Cixm;
    }

    @Override // com.google.android.gms.internal.ads.zznc
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public final int mo40467ZsNJMlCixm(zzv zzvVar) throws zzjk {
        try {
            return mo29125JMlC(this.f44948YbLdHgwGPDjtfZsN, zzvVar);
        } catch (zzvx e) {
            throw m40103(e, zzvVar, false, 4002);
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public int mo29134hKqkFVO(zziv zzivVar) {
        return 0;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public void mo29135XoBRSAaYbLdH(Exception exc) {
        throw null;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m41129xad4fce11() {
        this.f44960npuWeUzy = -9223372036854775807L;
        m41153ZsNJMlCi().f44914oBRSAaY = -9223372036854775807L;
        this.f44921sNJMl = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final long mo40114sNJMlCixm(long j, long j2) {
        return mo40994EcrQTnpuWeUzy(j, j2, this.f44929LdHgwGPDj);
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public void mo29136zyhKq(long j) {
        this.f44921sNJMl = j;
        while (true) {
            ArrayDeque arrayDeque = this.f44955YbLdHgwG;
            if (arrayDeque.isEmpty() || j < ((zzvs) arrayDeque.peek()).f44913zyhKqkFVOX) {
                return;
            }
            zzvs zzvsVar = (zzvs) arrayDeque.poll();
            zzvsVar.getClass();
            m41115RSAaYbLdHg(zzvsVar);
            mo29107GPDjtfZsNJMl();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zznc
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final int mo40115DjtfZsNJMl() {
        return 8;
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final boolean m41130xb182ba07() {
        if (this.f44950Cixm == null) {
            return false;
        }
        if (m40113SAaYbLdH() || m41117hKqkFVOXoB()) {
            return true;
        }
        return this.f44967HgwGPDjtfZsNJMl != -9223372036854775807L && m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy() < this.f44967HgwGPDjtfZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public void mo29137OXoBRSAa(long j, boolean z, boolean z2) throws zzjk {
        ArrayDeque arrayDeque = this.f44955YbLdHgwG;
        if (!arrayDeque.isEmpty()) {
            this.f44916GPDjtfZsNJMl = (zzvs) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.f44944XoBRSAaYbLdH = false;
            this.f44954qkFVOXoBRSAaY = false;
            if (this.f44982x9b5a29ab) {
                m41143sNJMlCi();
            } else {
                m41114yhKqkFVOXoB();
            }
            zzfh zzfhVar = this.f44916GPDjtfZsNJMl.f44911RSAaYb;
            if (zzfhVar.m35519ixm() > 0) {
                this.f44949RSAaYbLdHgwGPDjt = true;
            }
            zzfhVar.m35517EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final void m41131sNJMlCixm() throws zzjk {
        if (this.f44959EcrQTnpuWeUzy) {
            this.f44928lCixm = 1;
            this.f44977fZsNJMl = 3;
        } else {
            m41150oBRSAaYbLdHgwGPD();
            m41121x30d4d93a();
        }
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public void mo29139RSAaYbLdHgwGPDjt(zzv zzvVar, MediaFormat mediaFormat) {
        throw null;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final zzvm m41132HgwGPDjtf() {
        return this.f44924fZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public void mo29140sNJMlCixm() {
        try {
            m41112();
            m41150oBRSAaYbLdHgwGPD();
        } finally {
            this.f44958zyhK = null;
        }
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public final void m41133MlCixm() throws zzjk {
        int i = this.f44977fZsNJMl;
        if (i == 1) {
            m41118lCixm();
            return;
        }
        if (i == 2) {
            m41118lCixm();
            m41141vIEcr();
        } else if (i != 3) {
            this.f44954qkFVOXoBRSAaY = true;
            mo29153sNJMlCixm();
        } else {
            m41150oBRSAaYbLdHgwGPD();
            m41121x30d4d93a();
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m41134xm() {
        return this.f44982x9b5a29ab;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public boolean mo29141ixm() {
        return this.f44954qkFVOXoBRSAaY;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ */
    public zzjc mo29142qkFVOXoBRSAaY(zzlw zzlwVar) throws zzjk {
        int i;
        boolean z = true;
        this.f44949RSAaYbLdHgwGPDjt = true;
        zzv zzvVarM40858RSAaYbLdHgwGP = zzlwVar.f44064EcrQTnpuWeUzy;
        zzvVarM40858RSAaYbLdHgwGP.getClass();
        String str = zzvVarM40858RSAaYbLdHgwGP.f44838EcrQTnpuWeU;
        if (str == null) {
            throw m40103(new IllegalArgumentException("Sample MIME type is null."), zzvVarM40858RSAaYbLdHgwGP, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9") || (str.equals("video/dolby-vision") && Objects.equals(zzwf.m41170qkFVOXoBRSAaY(zzvVarM40858RSAaYbLdHgwGP), "video/av01"))) && !zzvVarM40858RSAaYbLdHgwGP.f44850DjtfZsNJMl.isEmpty()) {
            zzt zztVarM41078zyhKqkFVOX = zzvVarM40858RSAaYbLdHgwGP.m41078zyhKqkFVOX();
            zztVarM41078zyhKqkFVOX.m40875sNJMlC(null);
            zzvVarM40858RSAaYbLdHgwGP = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
        }
        zzv zzvVar = zzvVarM40858RSAaYbLdHgwGP;
        this.f44958zyhK = zzlwVar.f44065zyhKqkFVOX;
        this.f44950Cixm = zzvVar;
        if (this.f44982x9b5a29ab) {
            this.f44935JMlC = true;
            return null;
        }
        zzvj zzvjVar = this.f44922hKqkFVOXoB;
        if (zzvjVar == null) {
            this.f44953xm = null;
            m41121x30d4d93a();
            return null;
        }
        zzvm zzvmVar = this.f44924fZsNJMlCixm;
        zzvmVar.getClass();
        zzv zzvVar2 = this.f44981jtfZsNJMl;
        zzvVar2.getClass();
        zzug zzugVar = this.f44941SAaYbLdH;
        zzug zzugVar2 = this.f44958zyhK;
        if (zzugVar != zzugVar2) {
            m41131sNJMlCixm();
            return new zzjc(zzvmVar.f44896zyhKqkFVOX, zzvVar2, zzvVar, 0, 128);
        }
        zzjc zzjcVarMo29163fZsNJMl = mo29163fZsNJMl(zzvmVar, zzvVar2, zzvVar);
        int i2 = zzjcVarMo29163fZsNJMl.f43785RSAaYb;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (m41140fZsNJMlCixm(zzvVar)) {
                        this.f44981jtfZsNJMl = zzvVar;
                        if (zzugVar2 != zzugVar && !m41139Cixm()) {
                            i = 2;
                        }
                    } else {
                        i = 16;
                    }
                } else if (m41140fZsNJMlCixm(zzvVar)) {
                    this.f44961qkFVOXoBRSAaY = true;
                    this.f44939tfZsNJ = 1;
                    int i3 = this.f44962sNJMlC;
                    if (i3 != 2 && (i3 != 1 || zzvVar.f44849sNJMlCixm != zzvVar2.f44849sNJMlCixm || zzvVar.f44864AaYbLdHgwGPDjtfZ != zzvVar2.f44864AaYbLdHgwGPDjtfZ)) {
                        z = false;
                    }
                    this.f44920yhKqkFVOXoB = z;
                    this.f44981jtfZsNJMl = zzvVar;
                    if (zzugVar2 != zzugVar && !m41139Cixm()) {
                        i = 2;
                    }
                } else {
                    i = 16;
                }
            } else if (m41140fZsNJMlCixm(zzvVar)) {
                this.f44981jtfZsNJMl = zzvVar;
                if (zzugVar2 != zzugVar) {
                    if (!m41139Cixm()) {
                        i = 2;
                    }
                } else if (this.f44959EcrQTnpuWeUzy) {
                    this.f44928lCixm = 1;
                    if (this.f44979oBRSAaYbLdHgwGPD) {
                        this.f44977fZsNJMl = 3;
                        i = 2;
                    } else {
                        this.f44977fZsNJMl = 1;
                    }
                }
            } else {
                i = 16;
            }
            return (i2 != 0 || (this.f44922hKqkFVOXoB == zzvjVar && this.f44977fZsNJMl != 3)) ? zzjcVarMo29163fZsNJMl : new zzjc(zzvmVar.f44896zyhKqkFVOX, zzvVar2, zzvVar, 0, i);
        }
        m41131sNJMlCixm();
        i = 0;
        if (i2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final zzmz m41135hKqkFVOXoB() {
        return this.f44930Cixm;
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final long m41136ZsNJMlCixm() {
        return this.f44916GPDjtfZsNJMl.f44912ixm;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final zzvj m41137qkFVOXoB() {
        return this.f44922hKqkFVOXoB;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
    public boolean mo29145EcrQTnpuWeUzyhK(zziv zzivVar) {
        return false;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public long mo40994EcrQTnpuWeUzy(long j, long j2, boolean z) {
        return super.mo40114sNJMlCixm(j, j2);
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public void mo29146npuWeUzy(String str) {
        throw null;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public abstract List mo29147qkFVOXoBRSAaY(zzvv zzvvVar, zzv zzvVar, boolean z);

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final MediaFormat m41138sNJMlC() {
        return this.f44927x30d4d93a;
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final boolean m41139Cixm() {
        if (this.f44959EcrQTnpuWeUzy) {
            this.f44928lCixm = 1;
            if (this.f44979oBRSAaYbLdHgwGPD) {
                this.f44977fZsNJMl = 3;
                return false;
            }
            this.f44977fZsNJMl = 2;
        } else {
            m41141vIEcr();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final boolean m41140fZsNJMlCixm(zzv zzvVar) throws zzjk {
        if (this.f44922hKqkFVOXoB != null && this.f44977fZsNJMl != 3 && mo40121ixm() != 0) {
            float f = this.f44925EcrQTnpuW;
            zzvVar.getClass();
            float fMo29121kFVOXoB = mo29121kFVOXoB(f, zzvVar, m40127ixm());
            float f2 = this.f44980oBRSAaYb;
            if (f2 != fMo29121kFVOXoB) {
                if (fMo29121kFVOXoB == -1.0f) {
                    m41131sNJMlCixm();
                    return false;
                }
                if (f2 != -1.0f || fMo29121kFVOXoB > this.f44974Cixm) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fMo29121kFVOXoB);
                    zzvj zzvjVar = this.f44922hKqkFVOXoB;
                    zzvjVar.getClass();
                    zzvjVar.mo41030yhKqkFVOX(bundle);
                    this.f44980oBRSAaYb = fMo29121kFVOXoB;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public zzvl mo29151Cixm(Throwable th, zzvm zzvmVar) {
        return new zzvl(th, zzvmVar);
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public final void m41141vIEcr() {
        zzug zzugVar = this.f44958zyhK;
        zzugVar.getClass();
        this.f44941SAaYbLdH = zzugVar;
        this.f44928lCixm = 0;
        this.f44977fZsNJMl = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public boolean mo29152AaYbLdHgwGPDjtfZ() {
        throw null;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m41142HgwGPDjtfZsNJMl() {
        mo29117LdHgwGPDj();
        this.f44953xm = null;
        this.f44924fZsNJMlCixm = null;
        this.f44981jtfZsNJMl = null;
        this.f44927x30d4d93a = null;
        this.f44932AaYbLdH = false;
        this.f44942TnpuWeUzyhK = false;
        this.f44980oBRSAaYb = -1.0f;
        this.f44962sNJMlC = 0;
        this.f44951HgwGPDjtf = false;
        this.f44979oBRSAaYbLdHgwGPD = false;
        this.f44918yhKqkFVOX = false;
        this.f44929LdHgwGPDj = false;
        this.f44961qkFVOXoBRSAaY = false;
        this.f44939tfZsNJ = 0;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public void mo29153sNJMlCixm() {
        throw null;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m41143sNJMlCi() {
        m41129xad4fce11();
        this.f44935JMlC = false;
        this.f44936LdHgwGPDjtfZ.mo40078zyhKqkFVOX();
        this.f44975Cixm.mo40078zyhKqkFVOX();
        this.f44946zyhKq = false;
        this.f44917vIEcrQTnpuWeU.m41001EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final boolean m41144JMlC(int i) throws zzjk {
        zzlw zzlwVarM40116x6428a58a = m40116x6428a58a();
        zziv zzivVar = this.f44947x6428a58a;
        zzivVar.mo40078zyhKqkFVOX();
        int iM40118Cixm = m40118Cixm(zzlwVarM40116x6428a58a, zzivVar, i | 4);
        if (iM40118Cixm == -5) {
            mo29142qkFVOXoBRSAaY(zzlwVarM40116x6428a58a);
            return true;
        }
        if (iM40118Cixm != -4 || !zzivVar.m40073EcrQTnpuWeUzy()) {
            return false;
        }
        this.f44944XoBRSAaYbLdH = true;
        m41133MlCixm();
        return false;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public boolean mo29155Cixm() {
        int i = this.f44977fZsNJMl;
        if (i == 3 || ((this.f44951HgwGPDjtf && !this.f44942TnpuWeUzyhK) || (this.f44979oBRSAaYbLdHgwGPD && this.f44931kFVOXoB))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            m41141vIEcr();
            return false;
        } catch (zzjk e) {
            zzeg.m34737RSAaYb("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public void mo29156DjtfZsNJ(zziv zzivVar) {
        throw null;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final long m41145bLdHgwGPDjtfZs() {
        return this.f44969sNJMlCi;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public void mo29157VOXoBRSAaYb() {
        this.f44950Cixm = null;
        m41115RSAaYbLdHg(zzvs.f44909jtfZsNJMlC);
        this.f44955YbLdHgwG.clear();
        if (this.f44982x9b5a29ab) {
            m41112();
        } else {
            m41149OXoBRSAaYbLdHg();
        }
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final long m41146bLdHgwGPDjt() {
        return this.f44916GPDjtfZsNJMl.f44914oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo29158jtfZsNJMlC(float f, float f2) throws zzjk {
        this.f44970JMlC = f;
        this.f44925EcrQTnpuW = f2;
        m41140fZsNJMlCixm(this.f44981jtfZsNJMl);
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final void m41147hKqkFVOX() {
        this.f44937puWeUzyh = -1;
        this.f44934fZsNJMlCix = null;
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final long m41148VOXoBRSAa() {
        return this.f44916GPDjtfZsNJMl.f44910EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public zzjc mo29163fZsNJMl(zzvm zzvmVar, zzv zzvVar, zzv zzvVar2) {
        throw null;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final boolean m41149OXoBRSAaYbLdHg() {
        if (this.f44922hKqkFVOXoB == null) {
            return false;
        }
        if (mo29155Cixm()) {
            m41150oBRSAaYbLdHgwGPD();
            return true;
        }
        if (mo29108yhKqkFVOX()) {
            m41118lCixm();
            return false;
        }
        this.f44972DjtfZsNJ = true;
        return false;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m41150oBRSAaYbLdHgwGPD() {
        try {
            zzvj zzvjVar = this.f44922hKqkFVOXoB;
            if (zzvjVar != null) {
                zzvjVar.mo41035lCixm();
                this.f44966.f43772EcrQTnpuWeUzy++;
                zzvm zzvmVar = this.f44924fZsNJMlCixm;
                if (zzvmVar == null) {
                    throw null;
                }
                mo29146npuWeUzy(zzvmVar.f44896zyhKqkFVOX);
            }
            this.f44922hKqkFVOXoB = null;
            this.f44919RSAaYbLdHg = null;
            this.f44941SAaYbLdH = null;
            m41142HgwGPDjtfZsNJMl();
        } catch (Throwable th) {
            this.f44922hKqkFVOXoB = null;
            this.f44919RSAaYbLdHg = null;
            this.f44941SAaYbLdH = null;
            m41142HgwGPDjtfZsNJMl();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public boolean mo29166oBRSAaYb(zzvm zzvmVar) {
        return true;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m41151jtfZsNJMl() {
        this.f44968sNJMlCixm = true;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final long m41152x9b5a29ab() {
        return this.f44921sNJMl;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final zzvs m41153ZsNJMlCi() {
        ArrayDeque arrayDeque = this.f44955YbLdHgwG;
        return !arrayDeque.isEmpty() ? (zzvs) arrayDeque.getLast() : this.f44916GPDjtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final void m41154ixm(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f44978OXoBRSAaYbLdHg.m40144EcrQTnpuWeUzy(mediaFormat);
        }
    }
}
