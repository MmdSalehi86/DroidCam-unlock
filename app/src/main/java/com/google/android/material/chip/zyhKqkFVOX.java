package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.text.BidiFormatter;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.AbstractC0323Sf;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC0827k5;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC1700kFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2312Cixm;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.D8;
import com.dev47apps.obsdroidcam.Pl;
import com.dev47apps.obsdroidcam.Sl;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.chip.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class zyhKqkFVOX extends C1007o5 implements TintAwareDrawable, Drawable.Callback, Sl.EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public static final int[] f49267GPDjtfZsNJ = {R.attr.state_enabled};

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public static final ShapeDrawable f49268hKqkFVOX = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public int f49269GPDjtfZsNJMl;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public float f49270yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public ColorStateList f49271RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public Drawable f49272yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public int f49273sNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public ColorStateList f49274hKqkFVOXoB;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public int f49275lCixm;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public float f49276fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f49277EcrQTnpuW;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public ColorStateList f49278x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public float f49279lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean f49280LdHgwGPDj;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public PorterDuff.Mode f49281xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public int f49282xa7fb02d5;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final Paint f49283kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public CharSequence f49284AaYbLdH;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public D8 f49285fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public float f49286JMlC;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public ColorStateList f49287puWeUzyh;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public int f49288NJMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public float f49289tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public ColorStateList f49290kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public PorterDuffColorFilter f49291vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public boolean f49292npuWeUzy;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final Paint f49293TnpuWeUzyhK;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean f49294fZsNJMlCixm;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public D8 f49295hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final RectF f49296XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public int f49297xad4fce11;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public float f49298zyhKq;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public ColorFilter f49299xb182ba07;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final Path f49300RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f49301HgwGPDjtf;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public Drawable f49302xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final PointF f49303qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public ColorStateList f49304hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public ColorStateList f49305ZsNJMlCixm;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public ColorStateList f49306qkFVOXoB;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public float f49307EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final Context f49308EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final Paint.FontMetrics f49309npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public float f49310qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean f49311sNJMlC;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public Drawable f49312Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final Sl f49313;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean f49314HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public int f49315sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public int f49316sNJMlCi;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public float f49317JMlC;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public boolean f49318oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public ColorStateList f49319Cixm;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public int f49320DjtfZsNJ;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public CharSequence f49321bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public int[] f49322bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public WeakReference f49323VOXoBRSAa;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public float f49324fZsNJMl;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public boolean f49325OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public Drawable f49326oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f49327oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public float f49328jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public float f49329x9b5a29ab;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public TextUtils.TruncateAt f49330ixm;

    /* JADX INFO: renamed from: com.google.android.material.chip.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0119zyhKqkFVOX {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo46056zyhKqkFVOX();
    }

    public zyhKqkFVOX(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f49277EcrQTnpuW = -1.0f;
        this.f49283kFVOXoB = new Paint(1);
        this.f49309npuWeUzy = new Paint.FontMetrics();
        this.f49296XoBRSAaYbLdH = new RectF();
        this.f49303qkFVOXoBRSAaY = new PointF();
        this.f49300RSAaYbLdHgwGPDjt = new Path();
        this.f49297xad4fce11 = 255;
        this.f49281xb6ca75cb = PorterDuff.Mode.SRC_IN;
        this.f49323VOXoBRSAa = new WeakReference(null);
        m20955zyhKq(context);
        this.f49308EcrQTnpuWeUzy = context;
        Sl sl = new Sl(this);
        this.f49313 = sl;
        this.f49284AaYbLdH = "";
        sl.m18850jtfZsNJMlC().density = context.getResources().getDisplayMetrics().density;
        this.f49293TnpuWeUzyhK = null;
        int[] iArr = f49267GPDjtfZsNJ;
        setState(iArr);
        m46199x6fab2f24(iArr);
        this.f49318oBRSAaYbLdHgwGPDj = true;
        f49268hKqkFVOX.setTint(-1);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static zyhKqkFVOX m46065fZsNJMlCix(Context context, AttributeSet attributeSet, int i, int i2) {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(context, attributeSet, i, i2);
        zyhkqkfvox.m46201gwGPDjtfZ(attributeSet, i, i2);
        return zyhkqkfvox;
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public static boolean m46066gwGPDjtfZsNJ(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public static boolean m46067MlCixm(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public static boolean m46068Cixm(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public static boolean m46069qkFVOXoBRS(Pl pl) {
        return (pl == null || pl.m18555fZsNJMl() == null || !pl.m18555fZsNJMl().isStateful()) ? false : true;
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iM25505zyhKqkFVOX;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.f49297xad4fce11;
        if (i < 255) {
            canvas2 = canvas;
            iM25505zyhKqkFVOX = AbstractC2312Cixm.m25505zyhKqkFVOX(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iM25505zyhKqkFVOX = 0;
        }
        m46104JMlC(canvas2, bounds);
        m46145EcrQTnpuWeUzyhK(canvas2, bounds);
        if (this.f49294fZsNJMlCixm) {
            super.draw(canvas2);
        }
        m46129zyhKq(canvas2, bounds);
        m46112tfZsNJ(canvas2, bounds);
        m46200x9b5a29ab(canvas2, bounds);
        m46125hKqkFVO(canvas2, bounds);
        if (this.f49318oBRSAaYbLdHgwGPDj) {
            m46192fZsNJMl(canvas2, bounds);
        }
        m46151qkFVOXoBRSAaY(canvas2, bounds);
        m46091lCixm(canvas2, bounds);
        if (this.f49297xad4fce11 < 255) {
            canvas2.restoreToCount(iM25505zyhKqkFVOX);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f49297xad4fce11;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f49299xb182ba07;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f49317JMlC;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f49307EcrQTnpuWeUzyhK + m46195oBRSAaYbLdHgwGPD() + this.f49286JMlC + this.f49313.m18851qkFVOXoBRSAaY(m46123fZsNJMlCixm().toString()) + this.f49310qkFVOXoBRSAaY + m46177bLdHgwGPDjtfZs() + this.f49324fZsNJMl), this.f49282xa7fb02d5);
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f49294fZsNJMlCixm) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f49277EcrQTnpuW);
        } else {
            outline.setRoundRect(bounds, this.f49277EcrQTnpuW);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m46066gwGPDjtfZsNJ(this.f49271RSAaYbLdHg) || m46066gwGPDjtfZsNJ(this.f49290kFVOXoBRSAaY) || m46066gwGPDjtfZsNJ(this.f49274hKqkFVOXoB)) {
            return true;
        }
        return (this.f49292npuWeUzy && m46066gwGPDjtfZsNJ(this.f49305ZsNJMlCixm)) || m46069qkFVOXoBRS(this.f49313.m18852oBRSAaY()) || m46108puWeUzyh() || m46068Cixm(this.f49302xm) || m46068Cixm(this.f49312Cixm) || m46066gwGPDjtfZsNJ(this.f49304hKqkFVOXoB);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m46076yhKqkFVOXoB()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m4337qkFVOXoB(this.f49302xm, i);
        }
        if (m46198tfZsNJMl()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m4337qkFVOXoB(this.f49312Cixm, i);
        }
        if (m46128QTnpuWeUz()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m4337qkFVOXoB(this.f49326oBRSAaYbLdHgwGPD, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (m46076yhKqkFVOXoB()) {
            zOnLevelChange |= this.f49302xm.setLevel(i);
        }
        if (m46198tfZsNJMl()) {
            zOnLevelChange |= this.f49312Cixm.setLevel(i);
        }
        if (m46128QTnpuWeUz()) {
            zOnLevelChange |= this.f49326oBRSAaYbLdHgwGPD.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable, com.dev47apps.obsdroidcam.Sl.EcrQTnpuWeUzy
    public boolean onStateChange(int[] iArr) {
        if (this.f49294fZsNJMlCixm) {
            super.onStateChange(iArr);
        }
        return m46121Cixm(iArr, m46130xb182ba07());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f49297xad4fce11 != i) {
            this.f49297xad4fce11 = i;
            invalidateSelf();
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f49299xb182ba07 != colorFilter) {
            this.f49299xb182ba07 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f49304hKqkFVOXoB != colorStateList) {
            this.f49304hKqkFVOXoB = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f49281xb6ca75cb != mode) {
            this.f49281xb6ca75cb = mode;
            this.f49291vIEcrQTnpuWeUz = AbstractC1700kFVOXoB.m23055YbLdHgwGPDjtfZsN(this, this.f49304hKqkFVOXoB, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m46076yhKqkFVOXoB()) {
            visible |= this.f49302xm.setVisible(z, z2);
        }
        if (m46198tfZsNJMl()) {
            visible |= this.f49312Cixm.setVisible(z, z2);
        }
        if (m46128QTnpuWeUz()) {
            visible |= this.f49326oBRSAaYbLdHgwGPD.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public void m46070TnpuWeUzyh(int i) {
        m46094oBRSAaYb(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public float m46071GPDjtfZsNJMl() {
        return this.f49317JMlC;
    }

    /* JADX INFO: renamed from: ၕªᎉº㹺EὈcιr㕴î㾲Qᕮø㳜Tᵓn㻆Ì㜴p㽵uᕯWⵎõ㓦eႭU㴘È㲏É㵗ÚᘇzኌûᚮyဓÅᆎÃሴÄ㩢ï, reason: contains not printable characters */
    public void m46072EcrQTnpuWeUzy(float f) {
        if (this.f49286JMlC != f) {
            this.f49286JMlC = f;
            invalidateSelf();
            m46102EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public void m46073GPDjtfZsN(int i) {
        m46109xm(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public void m46074Cixm(float f) {
        if (this.f49298zyhKq != f) {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49298zyhKq = f;
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m46075yhKqkFVOX(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m46128QTnpuWeUz()) {
            float f = this.f49324fZsNJMl + this.f49279lCixm + this.f49270yhKqkFVOX + this.f49289tfZsNJ + this.f49310qkFVOXoBRSAaY;
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: ჱy㨽Å㣞Ã㙐Ä㵡ï㚥Ýᶧhᨪô㭽KᐂÏ㒩ÂᇶqⴷÍ㬊k㲯F㖼VᙼçᡙOᑸÕᘒØㄤXⳚÞ㘙ö㽌Ò㲪ä㵶oⱻBᦷíᗁüᴴÎቨÔ, reason: contains not printable characters */
    public final boolean m46076yhKqkFVOXoB() {
        return this.f49327oBRSAaYb && this.f49302xm != null;
    }

    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public void m46077x2c73e2ee(D8 d8) {
        this.f49295hKqkFVO = d8;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m46078yhKqkFVOXoB(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m46128QTnpuWeUz()) {
            float f = this.f49324fZsNJMl + this.f49279lCixm + this.f49270yhKqkFVOX + this.f49289tfZsNJ + this.f49310qkFVOXoBRSAaY;
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public float m46079sNJMl() {
        return this.f49307EcrQTnpuWeUzyhK;
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public void m46080xm(float f) {
        if (this.f49270yhKqkFVOX != f) {
            this.f49270yhKqkFVOX = f;
            invalidateSelf();
            if (m46128QTnpuWeUz()) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public boolean m46081RSAaYbLdHg() {
        return this.f49280LdHgwGPDj;
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public void m46082oBRSAaYbL(int i) {
        m46117Cixm(AppCompatResources.m558EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public Pl m46083GPDjtfZsNJ() {
        return this.f49313.m18852oBRSAaY();
    }

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public void m46084QTnpuWeUzyhKqkF(int i) {
        m46162wGPDjtf(D8.m17226ixm(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public float m46085lCixm() {
        return this.f49270yhKqkFVOX;
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public void m46086YbLdHgwGPDjtfZ(int i) {
        m46196XoB(this.f49308EcrQTnpuWeUzy.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public void m46087VOXoBRSAa(InterfaceC0119zyhKqkFVOX interfaceC0119zyhKqkFVOX) {
        this.f49323VOXoBRSAa = new WeakReference(interfaceC0119zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç, reason: contains not printable characters */
    public void m46088hKqkFV(int i) {
        this.f49282xa7fb02d5 = i;
    }

    /* JADX INFO: renamed from: ᐉÿ㼑C㲅µᾞñᬰåᇵiΩxᒾm㹵Ëⲗëᡚ㣷ႨႯ, reason: contains not printable characters */
    public void m46089Cixm(boolean z) {
        if (this.f49292npuWeUzy != z) {
            this.f49292npuWeUzy = z;
            m46171EcrQTnpuWeU();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public void m46090ZsNJMl(int i) {
        m46172RSAaYbLdHgw(AppCompatResources.m558EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m46091lCixm(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f49293TnpuWeUzyhK;
        if (paint != null) {
            paint.setColor(ColorUtils.m4234YbLdHgwGPDjtfZsN(-16777216, 127));
            canvas.drawRect(rect, this.f49293TnpuWeUzyhK);
            if (m46076yhKqkFVOXoB() || m46198tfZsNJMl()) {
                m46138HgwGPDjtf(rect, this.f49296XoBRSAaYbLdH);
                canvas.drawRect(this.f49296XoBRSAaYbLdH, this.f49293TnpuWeUzyhK);
            }
            if (this.f49284AaYbLdH != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f49293TnpuWeUzyhK);
            } else {
                canvas2 = canvas;
            }
            if (m46128QTnpuWeUz()) {
                m46174Cixm(rect, this.f49296XoBRSAaYbLdH);
                canvas2.drawRect(this.f49296XoBRSAaYbLdH, this.f49293TnpuWeUzyhK);
            }
            this.f49293TnpuWeUzyhK.setColor(ColorUtils.m4234YbLdHgwGPDjtfZsN(-65536, 127));
            m46078yhKqkFVOXoB(rect, this.f49296XoBRSAaYbLdH);
            canvas2.drawRect(this.f49296XoBRSAaYbLdH, this.f49293TnpuWeUzyhK);
            this.f49293TnpuWeUzyhK.setColor(ColorUtils.m4234YbLdHgwGPDjtfZsN(-16711936, 127));
            m46075yhKqkFVOX(rect, this.f49296XoBRSAaYbLdH);
            canvas2.drawRect(this.f49296XoBRSAaYbLdH, this.f49293TnpuWeUzyhK);
        }
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public boolean m46092x6321fc81(boolean z) {
        if (this.f49326oBRSAaYbLdHgwGPD != null) {
            return m46199x6fab2f24(z ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : f49267GPDjtfZsNJ);
        }
        return false;
    }

    /* JADX INFO: renamed from: ᓤêႥã㬜æᘸYኳÐ㻯bᇷÓ㽜LᡵdⳁHㇶìᏉg㟘w㯀áⰨGㄐP㭺Dㅇj㘆Ç㢠tᬙâ, reason: contains not printable characters */
    public void m46093YbLdHgwGPDjt(float f) {
        Pl plM46083GPDjtfZsNJ = m46083GPDjtfZsNJ();
        if (plM46083GPDjtfZsNJ != null) {
            plM46083GPDjtfZsNJ.m18558RSAaYbLdHgwGP(f);
            this.f49313.m18850jtfZsNJMlC().setTextSize(f);
            mo18237zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public void m46094oBRSAaYb(ColorStateList colorStateList) {
        if (this.f49274hKqkFVOXoB != colorStateList) {
            this.f49274hKqkFVOXoB = colorStateList;
            if (this.f49294fZsNJMlCixm) {
                m20943hKqkFVOXoB(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ᔳgፕwᇏáᇇG㚄P㱏D㱮j㒾Ç㣱tⶍâ㩘Ûមf, reason: contains not printable characters */
    public final void m46095gwGPDjtf(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m46096LdHgwGPDj(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f49284AaYbLdH != null) {
            float fM46195oBRSAaYbLdHgwGPD = this.f49307EcrQTnpuWeUzyhK + m46195oBRSAaYbLdHgwGPD() + this.f49286JMlC;
            float fM46177bLdHgwGPDjtfZs = this.f49324fZsNJMl + m46177bLdHgwGPDjtfZs() + this.f49310qkFVOXoBRSAaY;
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                rectF.left = rect.left + fM46195oBRSAaYbLdHgwGPD;
                rectF.right = rect.right - fM46177bLdHgwGPDjtfZs;
            } else {
                rectF.left = rect.left + fM46177bLdHgwGPDjtfZs;
                rectF.right = rect.right - fM46195oBRSAaYbLdHgwGPD;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public void m46097xe272e21e(int i) {
        m46153zyh(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public void m46098tfZsNJM(float f) {
        if (this.f49307EcrQTnpuWeUzyhK != f) {
            this.f49307EcrQTnpuWeUzyhK = f;
            invalidateSelf();
            m46102EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public void m46099npuWeUzy(int i) {
        m46154xd142c30e(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final float m46100xb6ca75cb() {
        Drawable drawable = this.f49325OXoBRSAaYbLdHg ? this.f49312Cixm : this.f49302xm;
        float fCeil = this.f49276fZsNJMlCixm;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(AbstractC1531zq.m22047ixm(this.f49308EcrQTnpuWeUzy, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public D8 m46101xa7fb02d5() {
        return this.f49285fZsNJMlCix;
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public void m46102EcrQTnpuWeUzy() {
        InterfaceC0119zyhKqkFVOX interfaceC0119zyhKqkFVOX = (InterfaceC0119zyhKqkFVOX) this.f49323VOXoBRSAa.get();
        if (interfaceC0119zyhKqkFVOX != null) {
            interfaceC0119zyhKqkFVOX.mo46056zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public ColorStateList m46103kFVOXoB() {
        return this.f49287puWeUzyh;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m46104JMlC(Canvas canvas, Rect rect) {
        if (this.f49294fZsNJMlCixm) {
            return;
        }
        this.f49283kFVOXoB.setColor(this.f49269GPDjtfZsNJMl);
        this.f49283kFVOXoB.setStyle(Paint.Style.FILL);
        this.f49296XoBRSAaYbLdH.set(rect);
        canvas.drawRoundRect(this.f49296XoBRSAaYbLdH, m46148npuWeUzy(), m46148npuWeUzy(), this.f49283kFVOXoB);
    }

    /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N, reason: contains not printable characters */
    public boolean m46105x1ca0eae6() {
        return this.f49318oBRSAaYbLdHgwGPDj;
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public void m46106x28790d1(int i) {
        m46144puWeUzyhKqkFVO(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô, reason: contains not printable characters */
    public void m46107TnpuWeUzyh(float f) {
        if (this.f49310qkFVOXoBRSAaY != f) {
            this.f49310qkFVOXoBRSAaY = f;
            invalidateSelf();
            m46102EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final boolean m46108puWeUzyh() {
        return this.f49314HgwGPDjtfZsNJMl && this.f49312Cixm != null && this.f49280LdHgwGPDj;
    }

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    public void m46109xm(ColorStateList colorStateList) {
        if (this.f49290kFVOXoBRSAaY != colorStateList) {
            this.f49290kFVOXoBRSAaY = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public void m46110YbLdHgwGPDjtf(int i) {
        m46136EcrQTnpuWeU(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public ColorStateList m46111NJMlC() {
        return this.f49274hKqkFVOXoB;
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m46112tfZsNJ(Canvas canvas, Rect rect) {
        this.f49283kFVOXoB.setColor(this.f49320DjtfZsNJ);
        this.f49283kFVOXoB.setStyle(Paint.Style.FILL);
        this.f49296XoBRSAaYbLdH.set(rect);
        if (!this.f49294fZsNJMlCixm) {
            canvas.drawRoundRect(this.f49296XoBRSAaYbLdH, m46148npuWeUzy(), m46148npuWeUzy(), this.f49283kFVOXoB);
        } else {
            m20942DjtfZs(new RectF(rect), this.f49300RSAaYbLdHgwGPDjt);
            super.m20963lCixm(canvas, this.f49283kFVOXoB, this.f49300RSAaYbLdHgwGPDjt, m20989AaYbLdHgwGPDjtfZ());
        }
    }

    /* JADX INFO: renamed from: ᥬäⱚo㒅B㢒íዎüⰔÎᗑÔゟý㭼R㶍SဿA㑺Ñ㭞aᦀê, reason: contains not printable characters */
    public void m46113oBRSAa(Pl pl) {
        this.f49313.m18845fZsNJMl(pl, this.f49308EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᦇÿⲷCᵫµᏮñ㸧å㭎iㆩxΉm㛑Ëყëᢄᵡ㦕ᑑ㓨ᑂᯏ㮐ᓋⵌぽᯜⱢᆽᦪዘቋ㰮ₜᐋố㤈㧝, reason: contains not printable characters */
    public final void m46114Cixm() {
        this.f49272yhKqkFVOXoB = new RippleDrawable(AbstractC0323Sf.m18831zyhKqkFVOX(m46173oBRSAaYbLdHgwGPDj()), this.f49326oBRSAaYbLdHgwGPD, f49268hKqkFVOX);
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public void m46115zyhKqkFVO(int i) {
        m46186xm(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public ColorStateList m46116vIEcrQTnpuWeUz() {
        return this.f49319Cixm;
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public void m46117Cixm(Drawable drawable) {
        Drawable drawableM46139qkFVOXoBRSAaY = m46139qkFVOXoBRSAaY();
        if (drawableM46139qkFVOXoBRSAaY != drawable) {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49302xm = drawable != null ? DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate() : null;
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            m46095gwGPDjtf(drawableM46139qkFVOXoBRSAaY);
            if (m46076yhKqkFVOXoB()) {
                m46152sNJMlC(this.f49302xm);
            }
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public void m46118QTnpuWeUzyhK(float f) {
        if (this.f49279lCixm != f) {
            this.f49279lCixm = f;
            invalidateSelf();
            if (m46128QTnpuWeUz()) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public TextUtils.TruncateAt m46119npuWeUzy() {
        return this.f49330ixm;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public ColorStateList m46120TnpuWeUzyhK() {
        return this.f49290kFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public final boolean m46121Cixm(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f49271RSAaYbLdHg;
        int iM20992zyhKqkFVOX = m20992zyhKqkFVOX(colorStateList != null ? colorStateList.getColorForState(iArr, this.f49269GPDjtfZsNJMl) : 0);
        boolean state = true;
        if (this.f49269GPDjtfZsNJMl != iM20992zyhKqkFVOX) {
            this.f49269GPDjtfZsNJMl = iM20992zyhKqkFVOX;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f49290kFVOXoBRSAaY;
        int iM20992zyhKqkFVOX2 = m20992zyhKqkFVOX(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f49273sNJMl) : 0);
        if (this.f49273sNJMl != iM20992zyhKqkFVOX2) {
            this.f49273sNJMl = iM20992zyhKqkFVOX2;
            zOnStateChange = true;
        }
        int iM20607lCixm = AbstractC0827k5.m20607lCixm(iM20992zyhKqkFVOX, iM20992zyhKqkFVOX2);
        if ((this.f49288NJMlC != iM20607lCixm) | (m20959RSAaY() == null)) {
            this.f49288NJMlC = iM20607lCixm;
            m20973Cixm(ColorStateList.valueOf(iM20607lCixm));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f49274hKqkFVOXoB;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f49315sNJMlCixm) : 0;
        if (this.f49315sNJMlCixm != colorForState) {
            this.f49315sNJMlCixm = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f49305ZsNJMlCixm == null || !AbstractC0323Sf.m18830EcrQTnpuWeUzy(iArr)) ? 0 : this.f49305ZsNJMlCixm.getColorForState(iArr, this.f49320DjtfZsNJ);
        if (this.f49320DjtfZsNJ != colorForState2) {
            this.f49320DjtfZsNJ = colorForState2;
            if (this.f49292npuWeUzy) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f49313.m18852oBRSAaY() == null || this.f49313.m18852oBRSAaY().m18555fZsNJMl() == null) ? 0 : this.f49313.m18852oBRSAaY().m18555fZsNJMl().getColorForState(iArr, this.f49316sNJMlCi);
        if (this.f49316sNJMlCi != colorForState3) {
            this.f49316sNJMlCi = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = m46067MlCixm(getState(), R.attr.state_checked) && this.f49280LdHgwGPDj;
        if (this.f49325OXoBRSAaYbLdHg == z2 || this.f49312Cixm == null) {
            z = false;
        } else {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49325OXoBRSAaYbLdHg = z2;
            if (fM46195oBRSAaYbLdHgwGPD != m46195oBRSAaYbLdHgwGPD()) {
                zOnStateChange = true;
                z = true;
            } else {
                z = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f49304hKqkFVOXoB;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f49275lCixm) : 0;
        if (this.f49275lCixm != colorForState4) {
            this.f49275lCixm = colorForState4;
            this.f49291vIEcrQTnpuWeUz = AbstractC1700kFVOXoB.m23055YbLdHgwGPDjtfZsN(this, this.f49304hKqkFVOXoB, this.f49281xb6ca75cb);
        } else {
            state = zOnStateChange;
        }
        if (m46068Cixm(this.f49302xm)) {
            state |= this.f49302xm.setState(iArr);
        }
        if (m46068Cixm(this.f49312Cixm)) {
            state |= this.f49312Cixm.setState(iArr);
        }
        if (m46068Cixm(this.f49326oBRSAaYbLdHgwGPD)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f49326oBRSAaYbLdHgwGPD.setState(iArr3);
        }
        if (m46068Cixm(this.f49272yhKqkFVOXoB)) {
            state |= this.f49272yhKqkFVOXoB.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            m46102EcrQTnpuWeUzy();
        }
        return state;
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public void m46122zyhKqkFV(ColorStateList colorStateList) {
        if (this.f49278x30d4d93a != colorStateList) {
            this.f49278x30d4d93a = colorStateList;
            m46171EcrQTnpuWeU();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public CharSequence m46123fZsNJMlCixm() {
        return this.f49284AaYbLdH;
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public void m46124Cixm(int i) {
        m46098tfZsNJM(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final void m46125hKqkFVO(Canvas canvas, Rect rect) {
        if (m46198tfZsNJMl()) {
            m46138HgwGPDjtf(rect, this.f49296XoBRSAaYbLdH);
            RectF rectF = this.f49296XoBRSAaYbLdH;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f49312Cixm.setBounds(0, 0, (int) this.f49296XoBRSAaYbLdH.width(), (int) this.f49296XoBRSAaYbLdH.height());
            this.f49312Cixm.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public float m46126XoBRSAaYbLdH() {
        return this.f49324fZsNJMl;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public float m46127xad4fce11() {
        return this.f49289tfZsNJ;
    }

    /* JADX INFO: renamed from: ṚQ㜁ø㠦TおnⰀÌᵽp㒍uኪW㚏õ㶾eᗪU㓭ÈᄢÉᮿÚ㒝zᡔû, reason: contains not printable characters */
    public final boolean m46128QTnpuWeUz() {
        return this.f49301HgwGPDjtf && this.f49326oBRSAaYbLdHgwGPD != null;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m46129zyhKq(Canvas canvas, Rect rect) {
        if (this.f49328jtfZsNJMl <= 0.0f || this.f49294fZsNJMlCixm) {
            return;
        }
        this.f49283kFVOXoB.setColor(this.f49315sNJMlCixm);
        this.f49283kFVOXoB.setStyle(Paint.Style.STROKE);
        if (!this.f49294fZsNJMlCixm) {
            this.f49283kFVOXoB.setColorFilter(m46158Cixm());
        }
        RectF rectF = this.f49296XoBRSAaYbLdH;
        float f = rect.left;
        float f2 = this.f49328jtfZsNJMl;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.f49277EcrQTnpuW - (this.f49328jtfZsNJMl / 2.0f);
        canvas.drawRoundRect(this.f49296XoBRSAaYbLdH, f3, f3, this.f49283kFVOXoB);
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public int[] m46130xb182ba07() {
        return this.f49322bLdHgwGPDjt;
    }

    /* JADX INFO: renamed from: ỔYᣭÐ㘍b㝾ÓḞLẸdអHጿì㥂gᅲw㴵á㳫G㝕PᱷD㩏jሖÇᕓtሹâᢇÛ㣈fឍÁᔝà㜄Zᎄè㻦ÙⶻsỶN㵈J㬋À㫪ð㛓M, reason: contains not printable characters */
    public void m46131YbLdHgwGPDjtfZsNJM(int i) {
        m46072EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public void m46132gwGPDjtfZsNJM(int i) {
        m46143RSAaYbLdHgwGP(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public void m46133HgwGPDjtfZsNJM(CharSequence charSequence) {
        if (this.f49321bLdHgwGPDjtfZs != charSequence) {
            this.f49321bLdHgwGPDjtfZs = BidiFormatter.m4661ixm().m4667puWeUzyhK(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ỾäᅫoᕅB㚸í㱛ü㙏ÎᦄÔ㲟ýᙩR㳶SṊAㆰÑᴷaむêⲭã㗛æ㰾YᲆÐ㝵bἓÓἚL㽝dᣢH㭓ì㮃gᑛw㝷á㛜G㲎P㼚D㠃j㫧Ç㚛tၹâ, reason: contains not printable characters */
    public void m46134x1804d471(int i) {
        m46113oBRSAa(new Pl(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public boolean m46135sNJMlCixm() {
        return this.f49292npuWeUzy;
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public void m46136EcrQTnpuWeU(ColorStateList colorStateList) {
        if (this.f49287puWeUzyh != colorStateList) {
            this.f49287puWeUzyh = colorStateList;
            if (m46108puWeUzyh()) {
                this.f49312Cixm.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public float m46137RSAaYbLdHgwGPDjt() {
        return this.f49276fZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m46138HgwGPDjtf(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m46076yhKqkFVOXoB() || m46198tfZsNJMl()) {
            float f = this.f49307EcrQTnpuWeUzyhK + this.f49329x9b5a29ab;
            float fM46180bLdHgwGPDjt = m46180bLdHgwGPDjt();
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fM46180bLdHgwGPDjt;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fM46180bLdHgwGPDjt;
            }
            float fM46100xb6ca75cb = m46100xb6ca75cb();
            float fExactCenterY = rect.exactCenterY() - (fM46100xb6ca75cb / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM46100xb6ca75cb;
        }
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public Drawable m46139qkFVOXoBRSAaY() {
        Drawable drawable = this.f49302xm;
        if (drawable != null) {
            return DrawableCompat.m4346zyhKqkFVOX(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰, reason: contains not printable characters */
    public void m46140ixm(boolean z) {
        this.f49318oBRSAaYbLdHgwGPDj = z;
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void m46141hKqkFVOXoB(RectF rectF) {
        m46075yhKqkFVOX(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public D8 m46142ZsNJMlCixm() {
        return this.f49295hKqkFVO;
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public void m46143RSAaYbLdHgwGP(ColorStateList colorStateList) {
        this.f49311sNJMlC = true;
        if (this.f49306qkFVOXoB != colorStateList) {
            this.f49306qkFVOXoB = colorStateList;
            if (m46076yhKqkFVOXoB()) {
                this.f49302xm.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public void m46144puWeUzyhKqkFVO(float f) {
        if (this.f49317JMlC != f) {
            this.f49317JMlC = f;
            invalidateSelf();
            m46102EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m46145EcrQTnpuWeUzyhK(Canvas canvas, Rect rect) {
        if (this.f49294fZsNJMlCixm) {
            return;
        }
        this.f49283kFVOXoB.setColor(this.f49273sNJMl);
        this.f49283kFVOXoB.setStyle(Paint.Style.FILL);
        this.f49283kFVOXoB.setColorFilter(m46158Cixm());
        this.f49296XoBRSAaYbLdH.set(rect);
        canvas.drawRoundRect(this.f49296XoBRSAaYbLdH, m46148npuWeUzy(), m46148npuWeUzy(), this.f49283kFVOXoB);
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public void m46146oBRS(float f) {
        if (this.f49328jtfZsNJMl != f) {
            this.f49328jtfZsNJMl = f;
            this.f49283kFVOXoB.setStrokeWidth(f);
            if (this.f49294fZsNJMlCixm) {
                super.m20998jtfZsNJMl(f);
            }
            invalidateSelf();
        }
    }

    @Override // com.dev47apps.obsdroidcam.Sl.EcrQTnpuWeUzy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo18237zyhKqkFVOX() {
        m46102EcrQTnpuWeUzy();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public Drawable m46147EcrQTnpuWeUzy() {
        return this.f49312Cixm;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public float m46148npuWeUzy() {
        return this.f49294fZsNJMlCixm ? m20964eUzyhK() : this.f49277EcrQTnpuW;
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public void m46149GPDjtfZsNJ(int i) {
        m46080xm(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public void m46150XoB(int i) {
        m46160xd714511d(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m46151qkFVOXoBRSAaY(Canvas canvas, Rect rect) {
        if (m46128QTnpuWeUz()) {
            m46174Cixm(rect, this.f49296XoBRSAaYbLdH);
            RectF rectF = this.f49296XoBRSAaYbLdH;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f49326oBRSAaYbLdHgwGPD.setBounds(0, 0, (int) this.f49296XoBRSAaYbLdH.width(), (int) this.f49296XoBRSAaYbLdH.height());
            this.f49272yhKqkFVOXoB.setBounds(this.f49326oBRSAaYbLdHgwGPD.getBounds());
            this.f49272yhKqkFVOXoB.jumpToCurrentState();
            this.f49272yhKqkFVOXoB.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m46152sNJMlC(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.m4337qkFVOXoB(drawable, DrawableCompat.m4343jtfZsNJMlC(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f49326oBRSAaYbLdHgwGPD) {
            if (drawable.isStateful()) {
                drawable.setState(m46130xb182ba07());
            }
            drawable.setTintList(this.f49319Cixm);
            return;
        }
        Drawable drawable2 = this.f49302xm;
        if (drawable == drawable2 && this.f49311sNJMlC) {
            drawable2.setTintList(this.f49306qkFVOXoB);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public void m46153zyh(float f) {
        if (this.f49276fZsNJMlCixm != f) {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49276fZsNJMlCixm = f;
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public void m46154xd142c30e(float f) {
        if (this.f49324fZsNJMl != f) {
            this.f49324fZsNJMl = f;
            invalidateSelf();
            m46102EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public void m46155puWeUzyhKqkFV(TextUtils.TruncateAt truncateAt) {
        this.f49330ixm = truncateAt;
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public void m46156ixm(int i) {
        m46118QTnpuWeUzyhK(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public void m46157bLdHgwGPD(int i) {
        m46183bLdHgwGPDj(this.f49308EcrQTnpuWeUzy.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final ColorFilter m46158Cixm() {
        ColorFilter colorFilter = this.f49299xb182ba07;
        return colorFilter != null ? colorFilter : this.f49291vIEcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public float m46159fZsNJMlCixm() {
        return this.f49286JMlC;
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public void m46160xd714511d(ColorStateList colorStateList) {
        if (this.f49319Cixm != colorStateList) {
            this.f49319Cixm = colorStateList;
            if (m46128QTnpuWeUz()) {
                this.f49326oBRSAaYbLdHgwGPD.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public void m46161m(int i) {
        m46077x2c73e2ee(D8.m17226ixm(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    public void m46162wGPDjtf(D8 d8) {
        this.f49285fZsNJMlCix = d8;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public final void m46163npuWeUzy(ColorStateList colorStateList) {
        if (this.f49271RSAaYbLdHg != colorStateList) {
            this.f49271RSAaYbLdHg = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public Paint.Align m46164Cixm(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f49284AaYbLdH != null) {
            float fM46195oBRSAaYbLdHgwGPD = this.f49307EcrQTnpuWeUzyhK + m46195oBRSAaYbLdHgwGPD() + this.f49286JMlC;
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                pointF.x = rect.left + fM46195oBRSAaYbLdHgwGPD;
            } else {
                pointF.x = rect.right - fM46195oBRSAaYbLdHgwGPD;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m46168HgwGPDjtfZsNJMl();
        }
        return align;
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public boolean m46165vIEcr() {
        return this.f49301HgwGPDjtf;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public ColorStateList m46166() {
        return this.f49306qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ, reason: contains not printable characters */
    public void m46167fZsNJMl(float f) {
        if (this.f49329x9b5a29ab != f) {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49329x9b5a29ab = f;
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final float m46168HgwGPDjtfZsNJMl() {
        this.f49313.m18850jtfZsNJMlC().getFontMetrics(this.f49309npuWeUzy);
        Paint.FontMetrics fontMetrics = this.f49309npuWeUzy;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public float m46169sNJMlCixm() {
        return this.f49328jtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public CharSequence m46170sNJMlCi() {
        return this.f49321bLdHgwGPDjtfZs;
    }

    /* JADX INFO: renamed from: 㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ, reason: contains not printable characters */
    public final void m46171EcrQTnpuWeU() {
        this.f49305ZsNJMlCixm = this.f49292npuWeUzy ? AbstractC0323Sf.m18831zyhKqkFVOX(this.f49278x30d4d93a) : null;
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public void m46172RSAaYbLdHgw(Drawable drawable) {
        Drawable drawableM46175DjtfZsNJ = m46175DjtfZsNJ();
        if (drawableM46175DjtfZsNJ != drawable) {
            float fM46177bLdHgwGPDjtfZs = m46177bLdHgwGPDjtfZs();
            this.f49326oBRSAaYbLdHgwGPD = drawable != null ? DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate() : null;
            m46114Cixm();
            float fM46177bLdHgwGPDjtfZs2 = m46177bLdHgwGPDjtfZs();
            m46095gwGPDjtf(drawableM46175DjtfZsNJ);
            if (m46128QTnpuWeUz()) {
                m46152sNJMlC(this.f49326oBRSAaYbLdHgwGPD);
            }
            invalidateSelf();
            if (fM46177bLdHgwGPDjtfZs != fM46177bLdHgwGPDjtfZs2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public ColorStateList m46173oBRSAaYbLdHgwGPDj() {
        return this.f49278x30d4d93a;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m46174Cixm(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m46128QTnpuWeUz()) {
            float f = this.f49324fZsNJMl + this.f49279lCixm;
            if (DrawableCompat.m4343jtfZsNJMlC(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f49270yhKqkFVOX;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f49270yhKqkFVOX;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.f49270yhKqkFVOX;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public Drawable m46175DjtfZsNJ() {
        Drawable drawable = this.f49326oBRSAaYbLdHgwGPD;
        if (drawable != null) {
            return DrawableCompat.m4346zyhKqkFVOX(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public void m46176(boolean z) {
        if (this.f49301HgwGPDjtf != z) {
            boolean zM46128QTnpuWeUz = m46128QTnpuWeUz();
            this.f49301HgwGPDjtf = z;
            boolean zM46128QTnpuWeUz2 = m46128QTnpuWeUz();
            if (zM46128QTnpuWeUz != zM46128QTnpuWeUz2) {
                if (zM46128QTnpuWeUz2) {
                    m46152sNJMlC(this.f49326oBRSAaYbLdHgwGPD);
                } else {
                    m46095gwGPDjtf(this.f49326oBRSAaYbLdHgwGPD);
                }
                invalidateSelf();
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public float m46177bLdHgwGPDjtfZs() {
        if (m46128QTnpuWeUz()) {
            return this.f49289tfZsNJ + this.f49270yhKqkFVOX + this.f49279lCixm;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S, reason: contains not printable characters */
    public void m46178XoBRS(int i) {
        m46167fZsNJMl(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㲡í㹱üᝫÎ㨒ÔᴏýᝈR㣎SⰛA㬭Ñᕈaၮêᡋã㗈æሼY㺭ÐუbḉÓၺLጡdፇHᤃìបgဟw㷩áᰇGᨿP㫬DᲛjᐃÇᬒt㺼âᐸÛ㶪f, reason: contains not printable characters */
    public void m46179xfc7664fc(int i) {
        m46107TnpuWeUzyh(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final float m46180bLdHgwGPDjt() {
        Drawable drawable = this.f49325OXoBRSAaYbLdHg ? this.f49312Cixm : this.f49302xm;
        float f = this.f49276fZsNJMlCixm;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public void m46181Cixm(float f) {
        if (this.f49289tfZsNJ != f) {
            this.f49289tfZsNJ = f;
            invalidateSelf();
            if (m46128QTnpuWeUz()) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR, reason: contains not printable characters */
    public void m46182oBR(int i) {
        m46122zyhKqkFV(AppCompatResources.m559zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public void m46183bLdHgwGPDj(boolean z) {
        if (this.f49280LdHgwGPDj != z) {
            this.f49280LdHgwGPDj = z;
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            if (!z && this.f49325OXoBRSAaYbLdHg) {
                this.f49325OXoBRSAaYbLdHg = false;
            }
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
    public void m46184YbLdHgwGPDjtfZsN(int i) {
        m46074Cixm(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public void m46185NJMlCixm(int i) {
        m46181Cixm(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public void m46186xm(float f) {
        if (this.f49277EcrQTnpuW != f) {
            this.f49277EcrQTnpuW = f;
            setShapeAppearanceModel(m20966ZsNJMlCixm().m21049AaYbLdHgwGPDjtfZ(f));
        }
    }

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public void m46187ZsNJMlCi(boolean z) {
        if (this.f49314HgwGPDjtfZsNJMl != z) {
            boolean zM46198tfZsNJMl = m46198tfZsNJMl();
            this.f49314HgwGPDjtfZsNJMl = z;
            boolean zM46198tfZsNJMl2 = m46198tfZsNJMl();
            if (zM46198tfZsNJMl != zM46198tfZsNJMl2) {
                if (zM46198tfZsNJMl2) {
                    m46152sNJMlC(this.f49312Cixm);
                } else {
                    m46095gwGPDjtf(this.f49312Cixm);
                }
                invalidateSelf();
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public void m46188oBRSAaYbLdHgw(int i) {
        m46191hKqkFVOXo(AppCompatResources.m558EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy, i));
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public float m46189hKqkFVOX() {
        return this.f49310qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public float m46190VOXoBRSAa() {
        return this.f49298zyhKq;
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public void m46191hKqkFVOXo(Drawable drawable) {
        if (this.f49312Cixm != drawable) {
            float fM46195oBRSAaYbLdHgwGPD = m46195oBRSAaYbLdHgwGPD();
            this.f49312Cixm = drawable;
            float fM46195oBRSAaYbLdHgwGPD2 = m46195oBRSAaYbLdHgwGPD();
            m46095gwGPDjtf(this.f49312Cixm);
            m46152sNJMlC(this.f49312Cixm);
            invalidateSelf();
            if (fM46195oBRSAaYbLdHgwGPD != fM46195oBRSAaYbLdHgwGPD2) {
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final void m46192fZsNJMl(Canvas canvas, Rect rect) {
        if (this.f49284AaYbLdH != null) {
            Paint.Align alignM46164Cixm = m46164Cixm(rect, this.f49303qkFVOXoBRSAaY);
            m46096LdHgwGPDj(rect, this.f49296XoBRSAaYbLdH);
            if (this.f49313.m18852oBRSAaY() != null) {
                this.f49313.m18850jtfZsNJMlC().drawableState = getState();
                this.f49313.m18843DjtfZs(this.f49308EcrQTnpuWeUzy);
            }
            this.f49313.m18850jtfZsNJMlC().setTextAlign(alignM46164Cixm);
            int iSave = 0;
            boolean z = Math.round(this.f49313.m18851qkFVOXoBRSAaY(m46123fZsNJMlCixm().toString())) > Math.round(this.f49296XoBRSAaYbLdH.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.f49296XoBRSAaYbLdH);
            }
            CharSequence charSequenceEllipsize = this.f49284AaYbLdH;
            if (z && this.f49330ixm != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f49313.m18850jtfZsNJMlC(), this.f49296XoBRSAaYbLdH.width(), this.f49330ixm);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f49303qkFVOXoBRSAaY;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f49313.m18850jtfZsNJMlC());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public void m46193hKqkFVOX(int i) {
        m46187ZsNJMlCi(this.f49308EcrQTnpuWeUzy.getResources().getBoolean(i));
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public float m46194OXoBRSAaYbLdHg() {
        return this.f49279lCixm;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public float m46195oBRSAaYbLdHgwGPD() {
        if (m46076yhKqkFVOXoB() || m46198tfZsNJMl()) {
            return this.f49329x9b5a29ab + m46180bLdHgwGPDjt() + this.f49298zyhKq;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public void m46196XoB(boolean z) {
        if (this.f49327oBRSAaYb != z) {
            boolean zM46076yhKqkFVOXoB = m46076yhKqkFVOXoB();
            this.f49327oBRSAaYb = z;
            boolean zM46076yhKqkFVOXoB2 = m46076yhKqkFVOXoB();
            if (zM46076yhKqkFVOXoB != zM46076yhKqkFVOXoB2) {
                if (zM46076yhKqkFVOXoB2) {
                    m46152sNJMlC(this.f49302xm);
                } else {
                    m46095gwGPDjtf(this.f49302xm);
                }
                invalidateSelf();
                m46102EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public void m46197Cixm(int i) {
        m46146oBRS(this.f49308EcrQTnpuWeUzy.getResources().getDimension(i));
    }

    /* JADX INFO: renamed from: 㼞Ç㡟t㹈â㥤ÛァfᅛÁ㵉àᒝZᵩè㺫Ùᢸs㗏NᗩJ㺪ÀᄈðᩁMᎴéⱞúጸl㛟þṈù㖨òハÿ, reason: contains not printable characters */
    public final boolean m46198tfZsNJMl() {
        return this.f49314HgwGPDjtfZsNJMl && this.f49312Cixm != null && this.f49325OXoBRSAaYbLdHg;
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public boolean m46199x6fab2f24(int[] iArr) {
        if (Arrays.equals(this.f49322bLdHgwGPDjt, iArr)) {
            return false;
        }
        this.f49322bLdHgwGPDjt = iArr;
        if (m46128QTnpuWeUz()) {
            return m46121Cixm(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m46200x9b5a29ab(Canvas canvas, Rect rect) {
        if (m46076yhKqkFVOXoB()) {
            m46138HgwGPDjtf(rect, this.f49296XoBRSAaYbLdH);
            RectF rectF = this.f49296XoBRSAaYbLdH;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f49302xm.setBounds(0, 0, (int) this.f49296XoBRSAaYbLdH.width(), (int) this.f49296XoBRSAaYbLdH.height());
            this.f49302xm.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX INFO: renamed from: 㾓ñ㗕åᦸiቫx㖪m㗽Ëᅽëⳇၜᰙ㭥ᡠ㤥ᬘㄻ㗠ዣᲯいᑹ㞃Ẉ㯆ⴁ, reason: contains not printable characters */
    public void m46202ixm(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f49284AaYbLdH, charSequence)) {
            return;
        }
        this.f49284AaYbLdH = charSequence;
        this.f49313.m18849YbLdHgwGPDjtfZsN(true);
        invalidateSelf();
        m46102EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public boolean m46203ZsNJMlCi() {
        return m46068Cixm(this.f49326oBRSAaYbLdHgwGPD);
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public float m46204ixm() {
        return this.f49329x9b5a29ab;
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final void m46201gwGPDjtfZ(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(this.f49308EcrQTnpuWeUzy, attributeSet, AbstractC1294ue.Chip, i, i2, new int[0]);
        this.f49294fZsNJMlCixm = typedArrayM20378lCixm.hasValue(AbstractC1294ue.Chip_shapeAppearance);
        m46163npuWeUzy(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_chipSurfaceColor));
        m46109xm(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_chipBackgroundColor));
        m46144puWeUzyhKqkFVO(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipMinHeight, 0.0f));
        int i3 = AbstractC1294ue.Chip_chipCornerRadius;
        if (typedArrayM20378lCixm.hasValue(i3)) {
            m46186xm(typedArrayM20378lCixm.getDimension(i3, 0.0f));
        }
        m46094oBRSAaYb(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_chipStrokeColor));
        m46146oBRS(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipStrokeWidth, 0.0f));
        m46122zyhKqkFV(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_rippleColor));
        m46202ixm(typedArrayM20378lCixm.getText(AbstractC1294ue.Chip_android_text));
        Pl plM20825jtfZsNJMlC = AbstractC0962n5.m20825jtfZsNJMlC(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_android_textAppearance);
        plM20825jtfZsNJMlC.m18558RSAaYbLdHgwGP(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_android_textSize, plM20825jtfZsNJMlC.m18560YbLdHgwGPDjtfZsN()));
        m46113oBRSAa(plM20825jtfZsNJMlC);
        int i4 = typedArrayM20378lCixm.getInt(AbstractC1294ue.Chip_android_ellipsize, 0);
        if (i4 == 1) {
            m46155puWeUzyhKqkFV(TextUtils.TruncateAt.START);
        } else if (i4 == 2) {
            m46155puWeUzyhKqkFV(TextUtils.TruncateAt.MIDDLE);
        } else if (i4 == 3) {
            m46155puWeUzyhKqkFV(TextUtils.TruncateAt.END);
        }
        m46196XoB(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", SpZuYIVeht.nyrnubgZUKiMWdL) == null) {
            m46196XoB(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_chipIconEnabled, false));
        }
        m46117Cixm(AbstractC0962n5.m20821RSAaYb(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_chipIcon));
        int i5 = AbstractC1294ue.Chip_chipIconTint;
        if (typedArrayM20378lCixm.hasValue(i5)) {
            m46143RSAaYbLdHgwGP(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, i5));
        }
        m46153zyh(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipIconSize, -1.0f));
        m46176(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m46176(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_closeIconEnabled, false));
        }
        m46172RSAaYbLdHgw(AbstractC0962n5.m20821RSAaYb(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_closeIcon));
        m46160xd714511d(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_closeIconTint));
        m46080xm(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_closeIconSize, 0.0f));
        m46183bLdHgwGPDj(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_android_checkable, false));
        m46187ZsNJMlCi(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m46187ZsNJMlCi(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Chip_checkedIconEnabled, false));
        }
        m46191hKqkFVOXo(AbstractC0962n5.m20821RSAaYb(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_checkedIcon));
        int i6 = AbstractC1294ue.Chip_checkedIconTint;
        if (typedArrayM20378lCixm.hasValue(i6)) {
            m46136EcrQTnpuWeU(AbstractC0962n5.m20824zyhKqkFVOX(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, i6));
        }
        m46162wGPDjtf(D8.m17224EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_showMotionSpec));
        m46077x2c73e2ee(D8.m17224EcrQTnpuWeUzy(this.f49308EcrQTnpuWeUzy, typedArrayM20378lCixm, AbstractC1294ue.Chip_hideMotionSpec));
        m46098tfZsNJM(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipStartPadding, 0.0f));
        m46167fZsNJMl(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_iconStartPadding, 0.0f));
        m46074Cixm(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_iconEndPadding, 0.0f));
        m46072EcrQTnpuWeUzy(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_textStartPadding, 0.0f));
        m46107TnpuWeUzyh(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_textEndPadding, 0.0f));
        m46181Cixm(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_closeIconStartPadding, 0.0f));
        m46118QTnpuWeUzyhK(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_closeIconEndPadding, 0.0f));
        m46154xd142c30e(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Chip_chipEndPadding, 0.0f));
        m46088hKqkFV(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayM20378lCixm.recycle();
    }
}
