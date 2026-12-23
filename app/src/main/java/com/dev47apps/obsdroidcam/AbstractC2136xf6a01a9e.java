package com.dev47apps.obsdroidcam;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2136xf6a01a9e extends View {

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public static final String f22615GPDjtfZsNJ = "㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í";

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public ColorStateList f22621GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f22622vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f22623yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public int f22624RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public ColorStateList f22625yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public ColorStateList f22626sNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public int f22627hKqkFVOXoB;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final Rect f22628lCixm;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public Drawable f22629fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ixm f22630lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public int f22631EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f22632;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public Drawable f22633x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public int f22634lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public ValueAnimator f22635xb13f1487;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public float f22636LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int f22637Cixm;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public Drawable f22638xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final Runnable f22639xa7fb02d5;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public ValueAnimator f22640OXoBRS;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public int f22641kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f22642AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f22643zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f22644EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Paint f22645VOXoBRSAa;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public boolean f22646fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public int f22647JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f22648LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public InterfaceC0959n2 f22649puWeUzyh;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Paint f22650RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final List f22651XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Paint f22652zyhKqkFVO;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final Path f22653NJMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public float[] f22654tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public int f22655kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final Matrix f22656vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final List f22657eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f22658SAaYbLdH;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public float f22659npuWeUzy;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public boolean f22660TnpuWeUzyhK;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean f22661fZsNJMlCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final AccessibilityManager f22662ZsNJMlCixm;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public float f22663hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean f22664XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final RectF f22665xad4fce11;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public int f22666zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f22667x6428a58a;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final Rect f22668xb182ba07;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final List f22669OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f22670YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public ColorStateList f22671RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f22672Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public Drawable f22673HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f22674sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f22675Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public boolean f22676xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public ColorStateList f22677qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Paint f22678EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final C1007o5 f22679hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public int f22680ZsNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f22681YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public ColorStateList f22682qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f22683YbLdHgw;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public float f22684EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f22685zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public int f22686EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public boolean f22687npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public float f22688qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean f22689sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Paint f22690LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f22691MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f22692ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public MotionEvent f22693Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public ColorStateList f22694;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public float f22695HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final RectF f22696sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final RectF f22697sNJMlCi;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public int f22698JMlC;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public final ViewTreeObserver.OnGlobalLayoutListener f22699oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public int f22700Cixm;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final RectF f22701DjtfZsNJ;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public int f22702bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int f22703VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public List f22704bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f22705Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Paint f22706jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f22707Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f22708tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final int f22709VOXoBRSAa;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public int f22710fZsNJMl;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final RectF f22711OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean f22712oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public Drawable f22713oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f22714jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public ArrayList f22715x9b5a29ab;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final ViewTreeObserver.OnScrollChangedListener f22716ixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Paint f22717hKqkFVOX;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public static final int f22620hKqkFVOX = AbstractC1249te.Widget_MaterialComponents_Slider;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public static final int f22619fZsNJMlCixm = AbstractC0844ke.motionDurationMedium4;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public static final int f22618Cixm = AbstractC0844ke.motionDurationShort3;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public static final int f22616sNJMlCixm = AbstractC0844ke.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public static final int f22617MlCixm = AbstractC0844ke.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public enum RSAaYb {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final Rect f22725OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final AbstractC2136xf6a01a9e f22726zyhKqkFVOX;

        public ixm(AbstractC2136xf6a01a9e abstractC2136xf6a01a9e) {
            super(abstractC2136xf6a01a9e);
            this.f22725OXoBRSAaYbL = new Rect();
            this.f22726zyhKqkFVOX = abstractC2136xf6a01a9e;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
        public int mo5724RSAaY(float f, float f2) {
            for (int i = 0; i < this.f22726zyhKqkFVOX.getValues().size(); i++) {
                this.f22726zyhKqkFVOX.m24961XoBRSAaYbLdH(i, this.f22725OXoBRSAaYbL);
                if (this.f22725OXoBRSAaYbL.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
        public boolean mo5733OXoBRSAa(int i, int i2, Bundle bundle) {
            if (!this.f22726zyhKqkFVOX.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.f22726zyhKqkFVOX.m24958TnpuWeUzyhK(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.f22726zyhKqkFVOX.m24979qkFVOXoBRSAaY();
                        this.f22726zyhKqkFVOX.postInvalidate();
                        m5726zyhKqkFVO(i);
                        return true;
                    }
                }
                return false;
            }
            float fM25001xm = this.f22726zyhKqkFVOX.m25001xm(20);
            if (i2 == 8192) {
                fM25001xm = -fM25001xm;
            }
            if (this.f22726zyhKqkFVOX.m25017oBRSAaYb()) {
                fM25001xm = -fM25001xm;
            }
            if (!this.f22726zyhKqkFVOX.m24958TnpuWeUzyhK(i, MathUtils.m4521zyhKqkFVOX(this.f22726zyhKqkFVOX.getValues().get(i).floatValue() + fM25001xm, this.f22726zyhKqkFVOX.getValueFrom(), this.f22726zyhKqkFVOX.getValueTo()))) {
                return false;
            }
            this.f22726zyhKqkFVOX.setActiveThumbIndex(i);
            this.f22726zyhKqkFVOX.mo24944JMlC();
            this.f22726zyhKqkFVOX.m24979qkFVOXoBRSAaY();
            this.f22726zyhKqkFVOX.postInvalidate();
            m5726zyhKqkFVO(i);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
        public void mo5741LdHgwGPDjtfZsNJM(List list) {
            for (int i = 0; i < this.f22726zyhKqkFVOX.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
        public void mo5748VOXoBRSAaYb(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5539OXoBRSAa);
            List<Float> values = this.f22726zyhKqkFVOX.getValues();
            Float f = values.get(i);
            float fFloatValue = f.floatValue();
            float valueFrom = this.f22726zyhKqkFVOX.getValueFrom();
            float valueTo = this.f22726zyhKqkFVOX.getValueTo();
            if (this.f22726zyhKqkFVOX.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Segment.SIZE);
                }
                if (fFloatValue < valueTo) {
                    accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                valueFrom = numberInstance.parse(numberInstance.format(valueFrom)).floatValue();
                valueTo = numberInstance.parse(numberInstance.format(valueTo)).floatValue();
                fFloatValue = numberInstance.parse(numberInstance.format(fFloatValue)).floatValue();
            } catch (ParseException unused) {
                Log.w(AbstractC2136xf6a01a9e.f22615GPDjtfZsNJ, String.format("Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.", f, Float.valueOf(valueFrom), Float.valueOf(valueTo)));
            }
            accessibilityNodeInfoCompat.m5346fZsNJMlCix(AccessibilityNodeInfoCompat.RangeInfoCompat.m5444zyhKqkFVOX(1, valueFrom, valueTo, fFloatValue));
            accessibilityNodeInfoCompat.m5333x30d4d93a(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f22726zyhKqkFVOX.getContentDescription() != null) {
                sb.append(this.f22726zyhKqkFVOX.getContentDescription());
                sb.append(",");
            }
            String strM24940zyhKq = this.f22726zyhKqkFVOX.m24940zyhKq(fFloatValue);
            String string = this.f22726zyhKqkFVOX.getContext().getString(AbstractC1159re.material_slider_value);
            if (values.size() > 1) {
                string = m25024tfZsNJMlCixm(i);
            }
            CharSequence charSequenceM4935lCixm = ViewCompat.m4935lCixm(this.f22726zyhKqkFVOX);
            if (TextUtils.isEmpty(charSequenceM4935lCixm)) {
                sb.append(String.format(Locale.getDefault(), "%s, %s", string, strM24940zyhKq));
            } else {
                accessibilityNodeInfoCompat.m5353tfZsNJ(charSequenceM4935lCixm);
            }
            accessibilityNodeInfoCompat.m5376qkFVOXoB(sb.toString());
            this.f22726zyhKqkFVOX.m24961XoBRSAaYbLdH(i, this.f22725OXoBRSAaYbL);
            accessibilityNodeInfoCompat.m5354kFVOXoBRSAaY(this.f22725OXoBRSAaYbL);
        }

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public final String m25024tfZsNJMlCixm(int i) {
            if (i == this.f22726zyhKqkFVOX.getValues().size() - 1) {
                return this.f22726zyhKqkFVOX.getContext().getString(AbstractC1159re.material_slider_range_end);
            }
            return i == 0 ? this.f22726zyhKqkFVOX.getContext().getString(AbstractC1159re.material_slider_range_start) : KLiisXuGtUW.HTbv;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AnimatorListenerAdapter {
        public zyhKqkFVOX() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOverlay viewOverlayM25011Cixm = AbstractC2136xf6a01a9e.this.m25011Cixm();
            if (viewOverlayM25011Cixm == null) {
                return;
            }
            Iterator it = AbstractC2136xf6a01a9e.this.f22651XoBRSAaYbLdHgw.iterator();
            while (it.hasNext()) {
                viewOverlayM25011Cixm.remove((Mm) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static class oBRSAaY extends View.BaseSavedState {
        public static final Parcelable.Creator<oBRSAaY> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public ArrayList f22728VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public float f22729RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public float f22730EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f22731LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public float f22732hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public oBRSAaY[] newArray(int i) {
                return new oBRSAaY[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public oBRSAaY createFromParcel(Parcel parcel) {
                return new oBRSAaY(parcel, null);
            }
        }

        public /* synthetic */ oBRSAaY(Parcel parcel, zyhKqkFVOX zyhkqkfvox) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f22732hKqkFVOX);
            parcel.writeFloat(this.f22730EcrQTnpuWeUz);
            parcel.writeList(this.f22728VOXoBRSAa);
            parcel.writeFloat(this.f22729RSAaY);
            parcel.writeBooleanArray(new boolean[]{this.f22731LdHgwGPDjtfZsNJM});
        }

        public oBRSAaY(Parcelable parcelable) {
            super(parcelable);
        }

        public oBRSAaY(Parcel parcel) {
            super(parcel);
            this.f22732hKqkFVOX = parcel.readFloat();
            this.f22730EcrQTnpuWeUz = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.f22728VOXoBRSAa = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f22729RSAaY = parcel.readFloat();
            this.f22731LdHgwGPDjtfZsNJM = parcel.createBooleanArray()[0];
        }
    }

    public AbstractC2136xf6a01a9e(Context context, AttributeSet attributeSet, int i) {
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, f22620hKqkFVOX), attributeSet, i);
        this.f22651XoBRSAaYbLdHgw = new ArrayList();
        this.f22657eUzyhK = new ArrayList();
        this.f22669OXoBRSAa = new ArrayList();
        this.f22683YbLdHgw = false;
        this.f22624RSAaYbLdHg = -1;
        this.f22655kFVOXoBRSAaY = -1;
        this.f22714jtfZsNJMl = false;
        this.f22642AaYbLdH = false;
        this.f22676xm = false;
        this.f22689sNJMlC = false;
        this.f22712oBRSAaYbLdHgwGPD = false;
        this.f22646fZsNJMlCix = false;
        this.f22715x9b5a29ab = new ArrayList();
        this.f22666zyhKq = -1;
        this.f22647JMlC = -1;
        this.f22688qkFVOXoBRSAaY = 0.0f;
        this.f22687npuWeUzy = false;
        this.f22653NJMlC = new Path();
        this.f22696sNJMlCixm = new RectF();
        this.f22701DjtfZsNJ = new RectF();
        this.f22697sNJMlCi = new RectF();
        this.f22711OXoBRSAaYbLdHg = new RectF();
        this.f22628lCixm = new Rect();
        this.f22665xad4fce11 = new RectF();
        this.f22668xb182ba07 = new Rect();
        this.f22656vIEcrQTnpuWeUz = new Matrix();
        C1007o5 c1007o5 = new C1007o5();
        this.f22679hKqkFVOXoB = c1007o5;
        this.f22704bLdHgwGPDjt = Collections.EMPTY_LIST;
        this.f22680ZsNJMlCixm = 0;
        this.f22716ixm = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.dev47apps.obsdroidcam.㔮v㔧I㶡óᚅÊᲩÜ㞺Æᇩªⶩº㨌E㾚c㝎r㵋îᾛQⰊø㕎T㣌nᏬÌᆃpṵuⴶW㶯õ㷊eᗨU㝧È㻋ÉᮟÚ㻫zᬧûḪyḽÅᴇÃㇱÄᾢï㧫Ý㴁h
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f22564hKqkFVOX.m24997();
            }
        };
        this.f22699oBRSAaYbLdHgwGPDj = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.dev47apps.obsdroidcam.ᙴGᙅPᯞD㟹jᬯÇᬚt㰰âᘙÛწfᅚÁᨁàⱈZ㪿èᎇÙ㡳sᘞN〇JひÀᣉðᗮMᬣéᑽúᅡl㿣þḚùⅵòᐰÿ㭑C
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f21099hKqkFVOX.m24997();
            }
        };
        this.f22639xa7fb02d5 = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᠪæさYᛝÐ㭴bῂÓ㗐Lᕝd〺Hᣵìㄨg㡄w㼞á㡟G㹈P㥤DァjᅛÇ㵉tᒝâᵩÛ㺫fᢸÁ㗏àᗩZ㺪èᄈÙ
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2136xf6a01a9e.m24911zyhKqkFVOX(this.f21342hKqkFVOX);
            }
        };
        Context context2 = getContext();
        this.f22661fZsNJMlCixm = isShown();
        this.f22717hKqkFVOX = new Paint();
        this.f22678EcrQTnpuWeUz = new Paint();
        Paint paint = new Paint(1);
        this.f22645VOXoBRSAa = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.f22650RSAaY = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f22690LdHgwGPDjtfZsNJM = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f22706jtfZsNJMlC = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.f22652zyhKqkFVO = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        m24991sNJMlC(context2.getResources());
        m25019x9b5a29ab(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        c1007o5.m20941RSAaYbLdHg(2);
        this.f22703VOXoBRSAaYb = ViewConfiguration.get(context2).getScaledTouchSlop();
        ixm ixmVar = new ixm(this);
        this.f22630lCixm = ixmVar;
        ViewCompat.m4955kFVOXoBRSAaY(this, ixmVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f22662ZsNJMlCixm = accessibilityManager;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f22709VOXoBRSAa = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
        } else {
            this.f22709VOXoBRSAa = 120000;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m24904EcrQTnpuWeUzy(AbstractC2136xf6a01a9e abstractC2136xf6a01a9e, ValueAnimator valueAnimator) {
        abstractC2136xf6a01a9e.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator it = abstractC2136xf6a01a9e.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            ((Mm) it.next()).m18233hKqkFVO(fFloatValue);
        }
        abstractC2136xf6a01a9e.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m24911zyhKqkFVOX(AbstractC2136xf6a01a9e abstractC2136xf6a01a9e) {
        abstractC2136xf6a01a9e.setActiveThumbIndex(-1);
        abstractC2136xf6a01a9e.invalidate();
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static boolean m24915JMlC(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static float m24917Cixm(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f22630lCixm.m5745xm(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f22717hKqkFVOX.setColor(m24994ixm(this.f22626sNJMl));
        this.f22678EcrQTnpuWeUz.setColor(m24994ixm(this.f22621GPDjtfZsNJMl));
        this.f22690LdHgwGPDjtfZsNJM.setColor(m24994ixm(this.f22694));
        this.f22706jtfZsNJMlC.setColor(m24994ixm(this.f22671RSAaYbLdHgwGPDjt));
        this.f22652zyhKqkFVO.setColor(m24994ixm(this.f22694));
        for (Mm mm : this.f22651XoBRSAaYbLdHgw) {
            if (mm.isStateful()) {
                mm.setState(getDrawableState());
            }
        }
        if (this.f22679hKqkFVOXoB.isStateful()) {
            this.f22679hKqkFVOXoB.setState(getDrawableState());
        }
        this.f22650RSAaY.setColor(m24994ixm(this.f22677qkFVOXoBRSAaY));
        this.f22650RSAaY.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f22630lCixm.m5744AaYbLdHgwGPDjtfZ();
    }

    public int getActiveThumbIndex() {
        return this.f22666zyhKq;
    }

    public int getFocusedThumbIndex() {
        return this.f22647JMlC;
    }

    public int getHaloRadius() {
        return this.f22685zyhK;
    }

    public ColorStateList getHaloTintList() {
        return this.f22677qkFVOXoBRSAaY;
    }

    public int getLabelBehavior() {
        return this.f22622vIEcrQTnpuWeU;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f22688qkFVOXoBRSAaY;
    }

    public float getThumbElevation() {
        return this.f22679hKqkFVOXoB.m20957VOXoBRSAa();
    }

    public int getThumbHeight() {
        return this.f22658SAaYbLdH;
    }

    public int getThumbRadius() {
        return this.f22691MlCixm / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f22679hKqkFVOXoB.m20956EcrQTnpuWeU();
    }

    public float getThumbStrokeWidth() {
        return this.f22679hKqkFVOXoB.m20960XoBRSAaYbLdHgw();
    }

    public ColorStateList getThumbTintList() {
        return this.f22679hKqkFVOXoB.m20959RSAaY();
    }

    public int getThumbTrackGapSize() {
        return this.f22637Cixm;
    }

    public int getThumbWidth() {
        return this.f22691MlCixm;
    }

    public int getTickActiveRadius() {
        return this.f22710fZsNJMl;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f22671RSAaYbLdHgwGPDjt;
    }

    public int getTickInactiveRadius() {
        return this.f22686EcrQTnpuWeUzy;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f22694;
    }

    public ColorStateList getTickTintList() {
        if (this.f22694.equals(this.f22671RSAaYbLdHgwGPDjt)) {
            return this.f22671RSAaYbLdHgwGPDjt;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public int getTickVisibilityMode() {
        return this.f22634lCixm;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f22621GPDjtfZsNJMl;
    }

    public int getTrackCornerSize() {
        int i = this.f22631EcrQTnpuW;
        return i == -1 ? this.f22632 / 2 : i;
    }

    public int getTrackHeight() {
        return this.f22632;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.f22682qkFVOXoB;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.f22713oBRSAaYb;
    }

    public Drawable getTrackIconActiveStart() {
        return this.f22633x30d4d93a;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.f22625yhKqkFVOXoB;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.f22673HgwGPDjtf;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.f22629fZsNJMlCixm;
    }

    public int getTrackIconSize() {
        return this.f22700Cixm;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f22626sNJMl;
    }

    public int getTrackInsideCornerSize() {
        return this.f22627hKqkFVOXoB;
    }

    public int getTrackSidePadding() {
        return this.f22672Cixm;
    }

    public int getTrackStopIndicatorSize() {
        return this.f22698JMlC;
    }

    public ColorStateList getTrackTintList() {
        if (this.f22626sNJMl.equals(this.f22621GPDjtfZsNJMl)) {
            return this.f22621GPDjtfZsNJMl;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f22641kFVOXoB;
    }

    public float getValueFrom() {
        return this.f22663hKqkFVO;
    }

    public float getValueTo() {
        return this.f22684EcrQTnpuWeUzyhK;
    }

    public List<Float> getValues() {
        return new ArrayList(this.f22715x9b5a29ab);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f22661fZsNJMlCixm = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.f22716ixm);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f22699oBRSAaYbLdHgwGPDj);
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            m24971RSAaYbLdHgwGP((Mm) it.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f22644EcrQTnpuWeU;
        if (ecrQTnpuWeUzy != null) {
            removeCallbacks(ecrQTnpuWeUzy);
        }
        this.f22683YbLdHgw = false;
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            m24947RSAaY((Mm) it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.f22716ixm);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f22699oBRSAaYbLdHgwGPDj);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f22664XoBRSAaYbLdH) {
            m24981hKqkFVOXoB();
            m24950NJMlC();
        }
        super.onDraw(canvas);
        int iM24963sNJMlCixm = m24963sNJMlCixm();
        m24941EcrQTnpuWeU(canvas, this.f22641kFVOXoB, iM24963sNJMlCixm);
        m24927lCixm(canvas, this.f22641kFVOXoB, iM24963sNJMlCixm);
        if (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) {
            m24937OXoBRS(canvas, this.f22696sNJMlCixm, this.f22701DjtfZsNJ);
        } else {
            m24937OXoBRS(canvas, this.f22696sNJMlCixm, this.f22697sNJMlCi);
        }
        m24922yhKqkFVOXoB(canvas);
        m25016oBRSAaYbLdHgwGPD(canvas, iM24963sNJMlCixm);
        if ((this.f22646fZsNJMlCix || isFocused()) && isEnabled()) {
            m24974HgwGPDjtf(canvas, this.f22641kFVOXoB, iM24963sNJMlCixm);
        }
        m24997();
        m24955eUzyhK(canvas, this.f22641kFVOXoB, iM24963sNJMlCixm);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            m24975sNJMlCixm(i);
            this.f22630lCixm.m5742ixm(this.f22647JMlC);
        } else {
            this.f22666zyhKq = -1;
            this.f22630lCixm.m5735RSAaYbLdHgwGP(this.f22647JMlC);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f22715x9b5a29ab.size() == 1) {
            this.f22666zyhKq = 0;
        }
        if (this.f22666zyhKq == -1) {
            Boolean boolM24996Cixm = m24996Cixm(i, keyEvent);
            return boolM24996Cixm != null ? boolM24996Cixm.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.f22687npuWeUzy |= keyEvent.isLongPress();
        Float fM25003OXoBRSAaYbL = m25003OXoBRSAaYbL(i);
        if (fM25003OXoBRSAaYbL != null) {
            if (m24988EcrQTnpuWeUzy(((Float) this.f22715x9b5a29ab.get(this.f22666zyhKq)).floatValue() + fM25003OXoBRSAaYbL.floatValue())) {
                m24979qkFVOXoBRSAaY();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m25006bLdHgwGPDjtfZs(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return m25006bLdHgwGPDjtfZs(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.f22666zyhKq = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f22687npuWeUzy = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f22681YbLdHgwG + ((this.f22622vIEcrQTnpuWeU == 1 || m24931lCixm()) ? ((Mm) this.f22651XoBRSAaYbLdHgw.get(0)).getIntrinsicHeight() : 0), 1073741824);
        if (mo24926fZsNJMlCixm()) {
            super.onMeasure(iMakeMeasureSpec, i2);
        } else {
            super.onMeasure(i, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        oBRSAaY obrsaay = (oBRSAaY) parcelable;
        super.onRestoreInstanceState(obrsaay.getSuperState());
        this.f22663hKqkFVO = obrsaay.f22732hKqkFVOX;
        this.f22684EcrQTnpuWeUzyhK = obrsaay.f22730EcrQTnpuWeUz;
        m24951tfZsNJ(obrsaay.f22728VOXoBRSAa);
        this.f22688qkFVOXoBRSAaY = obrsaay.f22729RSAaY;
        if (obrsaay.f22731LdHgwGPDjtfZsNJM) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        oBRSAaY obrsaay = new oBRSAaY(super.onSaveInstanceState());
        obrsaay.f22732hKqkFVOX = this.f22663hKqkFVO;
        obrsaay.f22730EcrQTnpuWeUz = this.f22684EcrQTnpuWeUzyhK;
        obrsaay.f22728VOXoBRSAa = new ArrayList(this.f22715x9b5a29ab);
        obrsaay.f22729RSAaY = this.f22688qkFVOXoBRSAaY;
        obrsaay.f22731LdHgwGPDjtfZsNJM = hasFocus();
        return obrsaay;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (mo24926fZsNJMlCixm()) {
            i = i2;
        }
        m24967xb182ba07(i);
        m24979qkFVOXoBRSAaY();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i;
        if (!isEnabled()) {
            return false;
        }
        float y = mo24926fZsNJMlCixm() ? motionEvent.getY() : motionEvent.getX();
        float x = mo24926fZsNJMlCixm() ? motionEvent.getX() : motionEvent.getY();
        float f = (y - this.f22672Cixm) / this.f22641kFVOXoB;
        this.f22659npuWeUzy = f;
        float fMax = Math.max(0.0f, f);
        this.f22659npuWeUzy = fMax;
        this.f22659npuWeUzy = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f22636LdHgwGPDj = y;
            this.f22695HgwGPDjtfZsNJMl = x;
            if ((mo24926fZsNJMlCixm() || !m24939AaYbLdH(motionEvent)) && (!mo24926fZsNJMlCixm() || !m24930x30d4d93a(motionEvent))) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo24960hKqkFVO()) {
                    requestFocus();
                    this.f22646fZsNJMlCix = true;
                    m24923sNJMl();
                    m24946puWeUzyh();
                    m24989npuWeUzy();
                    m24979qkFVOXoBRSAaY();
                    invalidate();
                }
            }
        } else if (actionMasked == 1) {
            this.f22646fZsNJMlCix = false;
            motionEvent2 = this.f22693Cixm;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f22693Cixm.getX() - motionEvent.getX()) <= this.f22703VOXoBRSAaYb && Math.abs(this.f22693Cixm.getY() - motionEvent.getY()) <= this.f22703VOXoBRSAaYb && mo24960hKqkFVO()) {
                m24946puWeUzyh();
            }
            if (this.f22666zyhKq != -1) {
                m24989npuWeUzy();
                m24979qkFVOXoBRSAaY();
                if (m24929() && (i = this.f22624RSAaYbLdHg) != -1 && this.f22655kFVOXoBRSAaY != -1) {
                    setThumbWidth(i);
                    setThumbTrackGapSize(this.f22655kFVOXoBRSAaY);
                }
                this.f22666zyhKq = -1;
                m24943fZsNJMlCix();
            }
            invalidate();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.f22646fZsNJMlCix = false;
                motionEvent2 = this.f22693Cixm;
                if (motionEvent2 != null) {
                    m24946puWeUzyh();
                }
                if (this.f22666zyhKq != -1) {
                    m24989npuWeUzy();
                    m24979qkFVOXoBRSAaY();
                    if (m24929()) {
                        setThumbWidth(i);
                        setThumbTrackGapSize(this.f22655kFVOXoBRSAaY);
                    }
                    this.f22666zyhKq = -1;
                    m24943fZsNJMlCix();
                }
                invalidate();
            }
        } else if (this.f22646fZsNJMlCix) {
            m24989npuWeUzy();
            m24979qkFVOXoBRSAaY();
            invalidate();
        } else {
            if (!mo24926fZsNJMlCixm() && m24939AaYbLdH(motionEvent) && Math.abs(y - this.f22636LdHgwGPDj) < this.f22703VOXoBRSAaYb) {
                return false;
            }
            if (mo24926fZsNJMlCixm() && m24930x30d4d93a(motionEvent) && Math.abs(x - this.f22695HgwGPDjtfZsNJMl) < this.f22703VOXoBRSAaYb * 0.8f) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            if (mo24960hKqkFVO()) {
                this.f22646fZsNJMlCix = true;
                m24923sNJMl();
                m24946puWeUzyh();
                m24989npuWeUzy();
                m24979qkFVOXoBRSAaY();
                invalidate();
            }
        }
        setPressed(this.f22646fZsNJMlCix);
        this.f22693Cixm = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.f22661fZsNJMlCixm = z;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        ViewOverlay viewOverlayM25011Cixm;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (viewOverlayM25011Cixm = m25011Cixm()) == null) {
            return;
        }
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            viewOverlayM25011Cixm.remove((Mm) it.next());
        }
    }

    public void setActiveThumbIndex(int i) {
        this.f22666zyhKq = i;
    }

    public void setCentered(boolean z) {
        if (this.f22714jtfZsNJMl == z) {
            return;
        }
        this.f22714jtfZsNJMl = z;
        if (z) {
            setValues(Float.valueOf((this.f22663hKqkFVO + this.f22684EcrQTnpuWeUzyhK) / 2.0f));
        } else {
            setValues(Float.valueOf(this.f22663hKqkFVO));
        }
        m24953vIEcrQTnpuWeUz(true);
    }

    public void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f22715x9b5a29ab.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f22647JMlC = i;
        this.f22630lCixm.m5742ixm(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.f22685zyhK) {
            return;
        }
        this.f22685zyhK = i;
        Drawable background = getBackground();
        if (m25014fZsNJMl() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            AbstractC1700kFVOXoB.m23050fZsNJMl((RippleDrawable) background, this.f22685zyhK);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22677qkFVOXoBRSAaY)) {
            return;
        }
        this.f22677qkFVOXoBRSAaY = colorStateList;
        Drawable background = getBackground();
        if (!m25014fZsNJMl() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f22650RSAaY.setColor(m24994ixm(colorStateList));
        this.f22650RSAaY.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.f22622vIEcrQTnpuWeU != i) {
            this.f22622vIEcrQTnpuWeU = i;
            m24953vIEcrQTnpuWeUz(true);
        }
    }

    public void setLabelFormatter(InterfaceC0959n2 interfaceC0959n2) {
        this.f22649puWeUzyh = interfaceC0959n2;
    }

    public void setOrientation(int i) {
        if (this.f22648LdHgwGPDjtfZ == i) {
            return;
        }
        this.f22648LdHgwGPDjtfZ = i;
        m24953vIEcrQTnpuWeUz(true);
    }

    public void setSeparationUnit(int i) {
        this.f22680ZsNJMlCixm = i;
        this.f22664XoBRSAaYbLdH = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f), Float.valueOf(this.f22663hKqkFVO), Float.valueOf(this.f22684EcrQTnpuWeUzyhK)));
        }
        if (this.f22688qkFVOXoBRSAaY != f) {
            this.f22688qkFVOXoBRSAaY = f;
            this.f22664XoBRSAaYbLdH = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.f22679hKqkFVOXoB.m20947(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbHeight(int i) {
        if (i == this.f22658SAaYbLdH) {
            return;
        }
        this.f22658SAaYbLdH = i;
        this.f22679hKqkFVOXoB.setBounds(0, 0, this.f22691MlCixm, i);
        Drawable drawable = this.f22638xb6ca75cb;
        if (drawable != null) {
            m24995zyhKq(drawable);
        }
        Iterator it = this.f22704bLdHgwGPDjt.iterator();
        while (it.hasNext()) {
            m24995zyhKq((Drawable) it.next());
        }
        m24953vIEcrQTnpuWeUz(false);
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f22679hKqkFVOXoB.m20943hKqkFVOXoB(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(AppCompatResources.m559zyhKqkFVOX(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.f22679hKqkFVOXoB.m20998jtfZsNJMl(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22679hKqkFVOXoB.m20959RSAaY())) {
            return;
        }
        this.f22679hKqkFVOXoB.m20973Cixm(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i) {
        if (this.f22637Cixm == i) {
            return;
        }
        this.f22637Cixm = i;
        invalidate();
    }

    public void setThumbWidth(int i) {
        if (i == this.f22691MlCixm) {
            return;
        }
        this.f22691MlCixm = i;
        this.f22679hKqkFVOXoB.setShapeAppearanceModel(C1028oi.m21032zyhKqkFVOX().m21086zyhKqkFVOX(0, this.f22691MlCixm / 2.0f).m21078qkFVOXoB());
        this.f22679hKqkFVOXoB.setBounds(0, 0, this.f22691MlCixm, this.f22658SAaYbLdH);
        Drawable drawable = this.f22638xb6ca75cb;
        if (drawable != null) {
            m24995zyhKq(drawable);
        }
        Iterator it = this.f22704bLdHgwGPDjt.iterator();
        while (it.hasNext()) {
            m24995zyhKq((Drawable) it.next());
        }
        m24953vIEcrQTnpuWeUz(false);
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    public void setTickActiveRadius(int i) {
        if (this.f22710fZsNJMl != i) {
            this.f22710fZsNJMl = i;
            this.f22706jtfZsNJMlC.setStrokeWidth(i * 2);
            m24953vIEcrQTnpuWeUz(false);
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22671RSAaYbLdHgwGPDjt)) {
            return;
        }
        this.f22671RSAaYbLdHgwGPDjt = colorStateList;
        this.f22706jtfZsNJMlC.setColor(m24994ixm(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i) {
        if (this.f22686EcrQTnpuWeUzy != i) {
            this.f22686EcrQTnpuWeUzy = i;
            this.f22690LdHgwGPDjtfZsNJM.setStrokeWidth(i * 2);
            m24953vIEcrQTnpuWeUz(false);
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22694)) {
            return;
        }
        this.f22694 = colorStateList;
        this.f22690LdHgwGPDjtfZsNJM.setColor(m24994ixm(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i) {
        if (this.f22634lCixm != i) {
            this.f22634lCixm = i;
            postInvalidate();
        }
    }

    public void setTickVisible(boolean z) {
        setTickVisibilityMode(m25021hKqkFVOX(z));
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22621GPDjtfZsNJMl)) {
            return;
        }
        this.f22621GPDjtfZsNJMl = colorStateList;
        this.f22678EcrQTnpuWeUz.setColor(m24994ixm(colorStateList));
        invalidate();
    }

    public void setTrackCornerSize(int i) {
        if (this.f22631EcrQTnpuW == i) {
            return;
        }
        this.f22631EcrQTnpuW = i;
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.f22632 != i) {
            this.f22632 = i;
            m24987zyhK();
            m24953vIEcrQTnpuWeUz(false);
        }
    }

    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.f22682qkFVOXoB) {
            return;
        }
        this.f22682qkFVOXoB = colorStateList;
        m25015OXoBRSAaYbLdHg();
        m25002sNJMlCi();
        invalidate();
    }

    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable == this.f22713oBRSAaYb) {
            return;
        }
        this.f22713oBRSAaYb = drawable;
        this.f22676xm = false;
        m25002sNJMlCi();
        invalidate();
    }

    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable == this.f22633x30d4d93a) {
            return;
        }
        this.f22633x30d4d93a = drawable;
        this.f22642AaYbLdH = false;
        m25015OXoBRSAaYbLdHg();
        invalidate();
    }

    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.f22625yhKqkFVOXoB) {
            return;
        }
        this.f22625yhKqkFVOXoB = colorStateList;
        m24962xad4fce11();
        m24925lCixm();
        invalidate();
    }

    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable == this.f22673HgwGPDjtf) {
            return;
        }
        this.f22673HgwGPDjtf = drawable;
        this.f22712oBRSAaYbLdHgwGPD = false;
        m24925lCixm();
        invalidate();
    }

    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable == this.f22629fZsNJMlCixm) {
            return;
        }
        this.f22629fZsNJMlCixm = drawable;
        this.f22689sNJMlC = false;
        m24962xad4fce11();
        invalidate();
    }

    public void setTrackIconSize(int i) {
        if (this.f22700Cixm == i) {
            return;
        }
        this.f22700Cixm = i;
        invalidate();
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f22626sNJMl)) {
            return;
        }
        this.f22626sNJMl = colorStateList;
        this.f22717hKqkFVOX.setColor(m24994ixm(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i) {
        if (this.f22627hKqkFVOXoB == i) {
            return;
        }
        this.f22627hKqkFVOXoB = i;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        if (this.f22698JMlC == i) {
            return;
        }
        this.f22698JMlC = i;
        this.f22652zyhKqkFVO.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f22663hKqkFVO = f;
        this.f22664XoBRSAaYbLdH = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f22684EcrQTnpuWeUzyhK = f;
        this.f22664XoBRSAaYbLdH = true;
        postInvalidate();
    }

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        m24951tfZsNJ(arrayList);
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final void m24918GPDjtfZsNJMl() {
        float fM24963sNJMlCixm = m24963sNJMlCixm();
        this.f22656vIEcrQTnpuWeUz.reset();
        this.f22656vIEcrQTnpuWeUz.setRotate(90.0f, fM24963sNJMlCixm, fM24963sNJMlCixm);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final float m24919vIEcrQTnpuWeU() {
        double dM24938kFVOXoB = m24938kFVOXoB(this.f22659npuWeUzy);
        if (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) {
            dM24938kFVOXoB = 1.0d - dM24938kFVOXoB;
        }
        float f = this.f22684EcrQTnpuWeUzyhK;
        float f2 = this.f22663hKqkFVO;
        return (float) ((dM24938kFVOXoB * ((double) (f - f2))) + ((double) f2));
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final boolean m24920yhKqkFVOX() {
        int paddingTop;
        int paddingBottom;
        if (mo24926fZsNJMlCixm()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i = paddingTop + paddingBottom;
        int iMax = Math.max(this.f22708tfZsNJMlCixm, Math.max(this.f22632 + i, this.f22658SAaYbLdH + i));
        if (iMax == this.f22681YbLdHgwG) {
            return false;
        }
        this.f22681YbLdHgwG = iMax;
        return true;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final boolean m24921RSAaYbLdHg() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m24922yhKqkFVOXoB(Canvas canvas) {
        float[] fArr = this.f22654tfZsNJ;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] fArrM24969YbLdHgwGPDjtfZsN = m24969YbLdHgwGPDjtfZsN();
        int iCeil = (int) Math.ceil(fArrM24969YbLdHgwGPDjtfZsN[0] * ((this.f22654tfZsNJ.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(fArrM24969YbLdHgwGPDjtfZsN[1] * ((this.f22654tfZsNJ.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            m24968OXoBRSAa(0, iCeil * 2, canvas, this.f22690LdHgwGPDjtfZsNJM);
        }
        if (iCeil <= iFloor) {
            m24968OXoBRSAa(iCeil * 2, (iFloor + 1) * 2, canvas, this.f22706jtfZsNJMlC);
        }
        int i = (iFloor + 1) * 2;
        float[] fArr2 = this.f22654tfZsNJ;
        if (i < fArr2.length) {
            m24968OXoBRSAa(i, fArr2.length, canvas, this.f22690LdHgwGPDjtfZsNJM);
        }
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final void m24923sNJMl() {
        if (m24929()) {
            int i = this.f22691MlCixm;
            this.f22624RSAaYbLdHg = i;
            this.f22655kFVOXoBRSAaY = this.f22637Cixm;
            int iRound = Math.round(i * 0.5f);
            int i2 = this.f22691MlCixm - iRound;
            setThumbWidth(iRound);
            setThumbTrackGapSize(this.f22637Cixm - (i2 / 2));
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m24924hKqkFVOXoB(float f) {
        float f2 = this.f22637Cixm + (this.f22691MlCixm / 2.0f);
        float f3 = (this.f22641kFVOXoB + (this.f22672Cixm * 2)) / 2.0f;
        return f >= f3 - f2 && f <= f3 + f2;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m24925lCixm() {
        Drawable drawable = this.f22673HgwGPDjtf;
        if (drawable != null) {
            if (!this.f22712oBRSAaYbLdHgwGPD && this.f22625yhKqkFVOXoB != null) {
                this.f22673HgwGPDjtf = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f22712oBRSAaYbLdHgwGPD = true;
            }
            if (this.f22712oBRSAaYbLdHgwGPD) {
                this.f22673HgwGPDjtf.setTintList(this.f22625yhKqkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public boolean mo24926fZsNJMlCixm() {
        return this.f22648LdHgwGPDjtfZ == 1;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m24927lCixm(Canvas canvas, int i, int i2) {
        int i3;
        float f;
        float f2;
        AbstractC2136xf6a01a9e abstractC2136xf6a01a9e = this;
        float[] fArrM24969YbLdHgwGPDjtfZsN = abstractC2136xf6a01a9e.m24969YbLdHgwGPDjtfZsN();
        int i4 = abstractC2136xf6a01a9e.f22672Cixm;
        float f3 = i;
        float fM25013VOXoBRSAa = i4 + (fArrM24969YbLdHgwGPDjtfZsN[1] * f3);
        float fM25013VOXoBRSAa2 = i4 + (fArrM24969YbLdHgwGPDjtfZsN[0] * f3);
        if (fM25013VOXoBRSAa2 >= fM25013VOXoBRSAa) {
            abstractC2136xf6a01a9e.f22696sNJMlCixm.setEmpty();
            return;
        }
        RSAaYb rSAaYb = RSAaYb.NONE;
        if (abstractC2136xf6a01a9e.f22715x9b5a29ab.size() == 1 && !abstractC2136xf6a01a9e.mo24935Cixm()) {
            rSAaYb = (abstractC2136xf6a01a9e.m25017oBRSAaYb() || abstractC2136xf6a01a9e.mo24926fZsNJMlCixm()) ? RSAaYb.RIGHT : RSAaYb.LEFT;
        }
        RSAaYb rSAaYb2 = rSAaYb;
        int i5 = 0;
        while (i5 < abstractC2136xf6a01a9e.f22715x9b5a29ab.size()) {
            if (abstractC2136xf6a01a9e.f22715x9b5a29ab.size() > 1) {
                if (i5 > 0) {
                    fM25013VOXoBRSAa2 = abstractC2136xf6a01a9e.m25013VOXoBRSAa(((Float) abstractC2136xf6a01a9e.f22715x9b5a29ab.get(i5 - 1)).floatValue());
                }
                fM25013VOXoBRSAa = abstractC2136xf6a01a9e.m25013VOXoBRSAa(((Float) abstractC2136xf6a01a9e.f22715x9b5a29ab.get(i5)).floatValue());
                if (abstractC2136xf6a01a9e.m25017oBRSAaYb() || abstractC2136xf6a01a9e.mo24926fZsNJMlCixm()) {
                    fM25013VOXoBRSAa = fM25013VOXoBRSAa2;
                    fM25013VOXoBRSAa2 = fM25013VOXoBRSAa;
                }
            }
            int trackCornerSize = abstractC2136xf6a01a9e.getTrackCornerSize();
            int iOrdinal = rSAaYb2.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    fM25013VOXoBRSAa2 += abstractC2136xf6a01a9e.f22637Cixm;
                    fM25013VOXoBRSAa += trackCornerSize;
                } else if (iOrdinal == 3) {
                    if (!abstractC2136xf6a01a9e.mo24935Cixm()) {
                        i3 = abstractC2136xf6a01a9e.f22637Cixm;
                        fM25013VOXoBRSAa2 += i3;
                    } else if (fArrM24969YbLdHgwGPDjtfZsN[1] == 0.5f) {
                        fM25013VOXoBRSAa2 += abstractC2136xf6a01a9e.f22637Cixm;
                    } else if (fArrM24969YbLdHgwGPDjtfZsN[0] == 0.5f) {
                        i3 = abstractC2136xf6a01a9e.f22637Cixm;
                    }
                }
                f = fM25013VOXoBRSAa2;
                f2 = fM25013VOXoBRSAa;
                if (f >= f2) {
                    abstractC2136xf6a01a9e.f22696sNJMlCixm.setEmpty();
                } else {
                    RectF rectF = abstractC2136xf6a01a9e.f22696sNJMlCixm;
                    float f4 = i2;
                    int i6 = abstractC2136xf6a01a9e.f22632;
                    rectF.set(f, f4 - (i6 / 2.0f), f2, f4 + (i6 / 2.0f));
                    abstractC2136xf6a01a9e.m25005DjtfZsNJ(canvas, abstractC2136xf6a01a9e.f22678EcrQTnpuWeUz, abstractC2136xf6a01a9e.f22696sNJMlCixm, trackCornerSize, rSAaYb2);
                }
                i5++;
                abstractC2136xf6a01a9e = this;
                fM25013VOXoBRSAa2 = f;
                fM25013VOXoBRSAa = f2;
            } else {
                fM25013VOXoBRSAa2 -= trackCornerSize;
                i3 = abstractC2136xf6a01a9e.f22637Cixm;
            }
            fM25013VOXoBRSAa -= i3;
            f = fM25013VOXoBRSAa2;
            f2 = fM25013VOXoBRSAa;
            if (f >= f2) {
                abstractC2136xf6a01a9e.f22696sNJMlCixm.setEmpty();
            } else {
                RectF rectF2 = abstractC2136xf6a01a9e.f22696sNJMlCixm;
                float f5 = i2;
                int i7 = abstractC2136xf6a01a9e.f22632;
                rectF2.set(f, f5 - (i7 / 2.0f), f2, f5 + (i7 / 2.0f));
                abstractC2136xf6a01a9e.m25005DjtfZsNJ(canvas, abstractC2136xf6a01a9e.f22678EcrQTnpuWeUz, abstractC2136xf6a01a9e.f22696sNJMlCixm, trackCornerSize, rSAaYb2);
            }
            i5++;
            abstractC2136xf6a01a9e = this;
            fM25013VOXoBRSAa2 = f;
            fM25013VOXoBRSAa = f2;
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m24928EcrQTnpuW(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.f22688qkFVOXoBRSAaY)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final boolean m24929() {
        return this.f22637Cixm > 0;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final boolean m24930x30d4d93a(MotionEvent motionEvent) {
        return !m24915JMlC(motionEvent) && m24921RSAaYbLdHg();
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final boolean m24931lCixm() {
        return this.f22622vIEcrQTnpuWeU == 3;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m24932xb13f1487() {
        if (!this.f22683YbLdHgw) {
            this.f22683YbLdHgw = true;
            ValueAnimator valueAnimatorM24980EcrQTnpuWeUz = m24980EcrQTnpuWeUz(true);
            this.f22640OXoBRS = valueAnimatorM24980EcrQTnpuWeUz;
            this.f22635xb13f1487 = null;
            valueAnimatorM24980EcrQTnpuWeUz.start();
        }
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        for (int i = 0; i < this.f22715x9b5a29ab.size() && it.hasNext(); i++) {
            if (i != this.f22647JMlC) {
                m24990qkFVOXoBRSAaY((Mm) it.next(), ((Float) this.f22715x9b5a29ab.get(i)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f22651XoBRSAaYbLdHgw.size()), Integer.valueOf(this.f22715x9b5a29ab.size())));
        }
        m24990qkFVOXoBRSAaY((Mm) it.next(), ((Float) this.f22715x9b5a29ab.get(this.f22647JMlC)).floatValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m24933EcrQTnpuWeU(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            m24998AaYbLdHgwGPDjtfZ(rectF, this.f22665xad4fce11, this.f22700Cixm, this.f22623yhKqkFVOX, z);
            if (this.f22665xad4fce11.isEmpty()) {
                return;
            }
            m24985YbLdHgw(canvas, this.f22665xad4fce11, drawable);
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final boolean m24934LdHgwGPDj(int i) {
        if (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return m25006bLdHgwGPDjtfZs(i);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean mo24935Cixm() {
        return this.f22714jtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final void m24936xb6ca75cb() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f = this.f22688qkFVOXoBRSAaY;
        if (f <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.f22680ZsNJMlCixm != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f22688qkFVOXoBRSAaY)));
        }
        if (minSeparation < f || !m24928EcrQTnpuW(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f22688qkFVOXoBRSAaY), Float.valueOf(this.f22688qkFVOXoBRSAaY)));
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m24937OXoBRS(Canvas canvas, RectF rectF, RectF rectF2) {
        if (m24993MlCixm()) {
            if (this.f22715x9b5a29ab.size() > 1) {
                Log.w(f22615GPDjtfZsNJ, "Track icons can only be used when only 1 thumb is present.");
            }
            m24933EcrQTnpuWeU(canvas, rectF, this.f22633x30d4d93a, true);
            m24933EcrQTnpuWeU(canvas, rectF2, this.f22629fZsNJMlCixm, true);
            m24933EcrQTnpuWeU(canvas, rectF, this.f22713oBRSAaYb, false);
            m24933EcrQTnpuWeU(canvas, rectF2, this.f22673HgwGPDjtf, false);
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final double m24938kFVOXoB(float f) {
        float f2 = this.f22688qkFVOXoBRSAaY;
        if (f2 <= 0.0f) {
            return f;
        }
        int i = (int) ((this.f22684EcrQTnpuWeUzyhK - this.f22663hKqkFVO) / f2);
        return ((double) Math.round(f * i)) / ((double) i);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m24939AaYbLdH(MotionEvent motionEvent) {
        return !m24915JMlC(motionEvent) && m24952kFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final String m24940zyhKq(float f) {
        if (mo24972Cixm()) {
            return this.f22649puWeUzyh.mo20818zyhKqkFVOX(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m24941EcrQTnpuWeU(Canvas canvas, int i, int i2) {
        float[] fArrM24969YbLdHgwGPDjtfZsN = m24969YbLdHgwGPDjtfZsN();
        float f = i2;
        int i3 = this.f22632;
        float f2 = f - (i3 / 2.0f);
        float f3 = f + (i3 / 2.0f);
        float f4 = i;
        m24959ZsNJMlCixm(this.f22672Cixm - getTrackCornerSize(), (this.f22672Cixm + (fArrM24969YbLdHgwGPDjtfZsN[0] * f4)) - this.f22637Cixm, f2, f3, canvas, this.f22701DjtfZsNJ, RSAaYb.LEFT);
        int i4 = this.f22672Cixm;
        m24959ZsNJMlCixm(i4 + (fArrM24969YbLdHgwGPDjtfZsN[1] * f4) + this.f22637Cixm, i4 + i + getTrackCornerSize(), f2, f3, canvas, this.f22697sNJMlCi, RSAaYb.RIGHT);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m24942VOXoBRSAa() {
        if (this.f22651XoBRSAaYbLdHgw.size() > this.f22715x9b5a29ab.size()) {
            List<Mm> listSubList = this.f22651XoBRSAaYbLdHgw.subList(this.f22715x9b5a29ab.size(), this.f22651XoBRSAaYbLdHgw.size());
            for (Mm mm : listSubList) {
                if (isAttachedToWindow()) {
                    m24947RSAaY(mm);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.f22651XoBRSAaYbLdHgw.size() >= this.f22715x9b5a29ab.size()) {
                break;
            }
            Mm mmM18226Cixm = Mm.m18226Cixm(getContext(), null, 0, this.f22675Cixm);
            this.f22651XoBRSAaYbLdHgw.add(mmM18226Cixm);
            if (isAttachedToWindow()) {
                m24971RSAaYbLdHgwGP(mmM18226Cixm);
            }
        }
        int i = this.f22651XoBRSAaYbLdHgw.size() != 1 ? 1 : 0;
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            ((Mm) it.next()).m20998jtfZsNJMl(i);
        }
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final void m24943fZsNJMlCix() {
        Iterator it = this.f22669OXoBRSAa.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void mo24944JMlC() {
        removeCallbacks(this.f22639xa7fb02d5);
        postDelayed(this.f22639xa7fb02d5, this.f22709VOXoBRSAa);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final float[] m24945LdHgwGPDjtfZ(float f, float f2) {
        return mo24926fZsNJMlCixm() ? new float[]{f, f, f, f, f2, f2, f2, f2} : new float[]{f, f, f2, f2, f2, f2, f, f};
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m24946puWeUzyh() {
        Iterator it = this.f22669OXoBRSAa.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m24947RSAaY(Mm mm) {
        ViewGroup viewGroupM22053oBRSAaY = AbstractC1531zq.m22053oBRSAaY(this);
        if (viewGroupM22053oBRSAaY == null) {
            return;
        }
        viewGroupM22053oBRSAaY.getOverlay().remove(mm);
        mm.m18239bLdHgwGPDjtfZs(viewGroupM22053oBRSAaY);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m24948XoBRSAaYbLdHgw(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        if (mo24926fZsNJMlCixm()) {
            canvas.concat(this.f22656vIEcrQTnpuWeUz);
        }
        canvas.translate((this.f22672Cixm + ((int) (m24999HgwGPDjtfZsNJMl(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m24949zyhKqkFVO() {
        for (InterfaceC2061NJMlC interfaceC2061NJMlC : this.f22657eUzyhK) {
            ArrayList arrayList = this.f22715x9b5a29ab;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                interfaceC2061NJMlC.mo22220zyhKqkFVOX(this, ((Float) obj).floatValue(), false);
            }
        }
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void m24950NJMlC() {
        m24981hKqkFVOXoB();
        int iMin = 0;
        if (this.f22688qkFVOXoBRSAaY <= 0.0f) {
            m25000sNJMlCixm(0);
            return;
        }
        int i = this.f22634lCixm;
        if (i == 0) {
            iMin = Math.min(m25012tfZsNJMlCixm(), m24983YbLdHgwG());
        } else if (i == 1) {
            int iM25012tfZsNJMlCixm = m25012tfZsNJMlCixm();
            if (iM25012tfZsNJMlCixm <= m24983YbLdHgwG()) {
                iMin = iM25012tfZsNJMlCixm;
            }
        } else if (i != 2) {
            throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.f22634lCixm);
        }
        m25000sNJMlCixm(iMin);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m24951tfZsNJ(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.f22715x9b5a29ab.size() == arrayList.size() && this.f22715x9b5a29ab.equals(arrayList)) {
            return;
        }
        this.f22715x9b5a29ab = arrayList;
        this.f22664XoBRSAaYbLdH = true;
        this.f22647JMlC = 0;
        m24979qkFVOXoBRSAaY();
        m24942VOXoBRSAa();
        m24949zyhKqkFVO();
        postInvalidate();
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m24952kFVOXoBRSAaY() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final void m24953vIEcrQTnpuWeUz(boolean z) {
        boolean zM24920yhKqkFVOX = m24920yhKqkFVOX();
        boolean zM25004Cixm = m25004Cixm();
        if (mo24926fZsNJMlCixm()) {
            m24918GPDjtfZsNJMl();
        }
        if (zM24920yhKqkFVOX || z) {
            requestLayout();
        } else if (zM25004Cixm) {
            postInvalidate();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final float m24954lCixm() {
        float f = this.f22688qkFVOXoBRSAaY;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m24955eUzyhK(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        int i3;
        int i4;
        int i5 = 0;
        while (i5 < this.f22715x9b5a29ab.size()) {
            float fFloatValue = ((Float) this.f22715x9b5a29ab.get(i5)).floatValue();
            Drawable drawable = this.f22638xb6ca75cb;
            if (drawable != null) {
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                m24948XoBRSAaYbLdHgw(canvas2, i3, i4, fFloatValue, drawable);
            } else {
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                if (i5 < this.f22704bLdHgwGPDjt.size()) {
                    m24948XoBRSAaYbLdHgw(canvas2, i3, i4, fFloatValue, (Drawable) this.f22704bLdHgwGPDjt.get(i5));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle(this.f22672Cixm + (m24999HgwGPDjtfZsNJMl(fFloatValue) * i3), i4, getThumbRadius(), this.f22645VOXoBRSAa);
                    }
                    m24948XoBRSAaYbLdHgw(canvas2, i3, i4, fFloatValue, this.f22679hKqkFVOXoB);
                }
            }
            i5++;
            canvas = canvas2;
            i = i3;
            i2 = i4;
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final Drawable m24956SAaYbLdH(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        m24995zyhKq(drawableNewDrawable);
        return drawableNewDrawable;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final boolean m24958TnpuWeUzyhK(int i, float f) {
        this.f22647JMlC = i;
        if (Math.abs(f - ((Float) this.f22715x9b5a29ab.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f22715x9b5a29ab.set(i, Float.valueOf(m24966x6428a58a(i, f)));
        m25010jtfZsNJMlC(i);
        return true;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m24959ZsNJMlCixm(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, RSAaYb rSAaYb) {
        if (f2 - f > getTrackCornerSize() - this.f22637Cixm) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        m25005DjtfZsNJ(canvas, this.f22717hKqkFVOX, rectF, getTrackCornerSize(), rSAaYb);
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public abstract boolean mo24960hKqkFVO();

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public void m24961XoBRSAaYbLdH(int i, Rect rect) {
        int iM24999HgwGPDjtfZsNJMl = this.f22672Cixm + ((int) (m24999HgwGPDjtfZsNJMl(getValues().get(i).floatValue()) * this.f22641kFVOXoB));
        int iM24963sNJMlCixm = m24963sNJMlCixm();
        int iMax = Math.max(this.f22691MlCixm / 2, this.f22707Cixm / 2);
        int iMax2 = Math.max(this.f22658SAaYbLdH / 2, this.f22707Cixm / 2);
        RectF rectF = new RectF(iM24999HgwGPDjtfZsNJMl - iMax, iM24963sNJMlCixm - iMax2, iM24999HgwGPDjtfZsNJMl + iMax, iM24963sNJMlCixm + iMax2);
        if (mo24926fZsNJMlCixm()) {
            this.f22656vIEcrQTnpuWeUz.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m24962xad4fce11() {
        Drawable drawable = this.f22629fZsNJMlCixm;
        if (drawable != null) {
            if (!this.f22689sNJMlC && this.f22625yhKqkFVOXoB != null) {
                this.f22629fZsNJMlCixm = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f22689sNJMlC = true;
            }
            if (this.f22689sNJMlC) {
                this.f22629fZsNJMlCixm.setTintList(this.f22625yhKqkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m24963sNJMlCixm() {
        return (this.f22681YbLdHgwG / 2) + ((this.f22622vIEcrQTnpuWeU == 1 || m24931lCixm()) ? ((Mm) this.f22651XoBRSAaYbLdHgw.get(0)).getIntrinsicHeight() : 0);
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m24964zyhKq(int i) {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f22644EcrQTnpuWeU;
        if (ecrQTnpuWeUzy == null) {
            this.f22644EcrQTnpuWeU = new EcrQTnpuWeUzy(this, null);
        } else {
            removeCallbacks(ecrQTnpuWeUzy);
        }
        this.f22644EcrQTnpuWeU.m25022zyhKqkFVOX(i);
        postDelayed(this.f22644EcrQTnpuWeU, 200L);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m24965DjtfZsNJMl(Mm mm, float f) {
        int iM24999HgwGPDjtfZsNJMl;
        int intrinsicWidth;
        int iM24963sNJMlCixm;
        int intrinsicHeight;
        int i;
        if (mo24926fZsNJMlCixm()) {
            iM24999HgwGPDjtfZsNJMl = (this.f22672Cixm + ((int) (m24999HgwGPDjtfZsNJMl(f) * this.f22641kFVOXoB))) - (mm.getIntrinsicHeight() / 2);
            intrinsicWidth = mm.getIntrinsicHeight() + iM24999HgwGPDjtfZsNJMl;
            if (m25017oBRSAaYb()) {
                iM24963sNJMlCixm = m24963sNJMlCixm() - (this.f22702bLdHgwGPDjtfZs + (this.f22658SAaYbLdH / 2));
                intrinsicHeight = mm.getIntrinsicWidth();
            } else {
                int iM24963sNJMlCixm2 = m24963sNJMlCixm() + this.f22702bLdHgwGPDjtfZs + (this.f22658SAaYbLdH / 2);
                iM24963sNJMlCixm = mm.getIntrinsicWidth() + iM24963sNJMlCixm2;
                i = iM24963sNJMlCixm2;
            }
            this.f22628lCixm.set(iM24999HgwGPDjtfZsNJMl, i, intrinsicWidth, iM24963sNJMlCixm);
        }
        iM24999HgwGPDjtfZsNJMl = (this.f22672Cixm + ((int) (m24999HgwGPDjtfZsNJMl(f) * this.f22641kFVOXoB))) - (mm.getIntrinsicWidth() / 2);
        intrinsicWidth = mm.getIntrinsicWidth() + iM24999HgwGPDjtfZsNJMl;
        iM24963sNJMlCixm = m24963sNJMlCixm() - (this.f22702bLdHgwGPDjtfZs + (this.f22658SAaYbLdH / 2));
        intrinsicHeight = mm.getIntrinsicHeight();
        i = iM24963sNJMlCixm - intrinsicHeight;
        this.f22628lCixm.set(iM24999HgwGPDjtfZsNJMl, i, intrinsicWidth, iM24963sNJMlCixm);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final float m24966x6428a58a(int i, float f) {
        float minSeparation = getMinSeparation();
        if (this.f22680ZsNJMlCixm == 0) {
            minSeparation = m24992LdHgwGPDjtfZsNJM(minSeparation);
        }
        if (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return MathUtils.m4521zyhKqkFVOX(f, i3 < 0 ? this.f22663hKqkFVO : ((Float) this.f22715x9b5a29ab.get(i3)).floatValue() + minSeparation, i2 >= this.f22715x9b5a29ab.size() ? this.f22684EcrQTnpuWeUzyhK : ((Float) this.f22715x9b5a29ab.get(i2)).floatValue() - minSeparation);
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final void m24967xb182ba07(int i) {
        this.f22641kFVOXoB = Math.max(i - (this.f22672Cixm * 2), 0);
        m24950NJMlC();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m24968OXoBRSAa(int i, int i2, Canvas canvas, Paint paint) {
        while (i < i2) {
            float f = mo24926fZsNJMlCixm() ? this.f22654tfZsNJ[i + 1] : this.f22654tfZsNJ[i];
            if (!m25018jtfZsNJMl(f) && (!mo24935Cixm() || !m24924hKqkFVOXoB(f))) {
                float[] fArr = this.f22654tfZsNJ;
                canvas.drawPoint(fArr[i], fArr[i + 1], paint);
            }
            i += 2;
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final float[] m24969YbLdHgwGPDjtfZsN() {
        float fFloatValue = ((Float) this.f22715x9b5a29ab.get(0)).floatValue();
        ArrayList arrayList = this.f22715x9b5a29ab;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (this.f22715x9b5a29ab.size() == 1) {
            fFloatValue = this.f22663hKqkFVO;
        }
        float fM24999HgwGPDjtfZsNJMl = m24999HgwGPDjtfZsNJMl(fFloatValue);
        float fM24999HgwGPDjtfZsNJMl2 = m24999HgwGPDjtfZsNJMl(fFloatValue2);
        if (mo24935Cixm()) {
            float fMin = Math.min(0.5f, fM24999HgwGPDjtfZsNJMl2);
            fM24999HgwGPDjtfZsNJMl2 = Math.max(0.5f, fM24999HgwGPDjtfZsNJMl2);
            fM24999HgwGPDjtfZsNJMl = fMin;
        }
        return (mo24935Cixm() || !(m25017oBRSAaYb() || mo24926fZsNJMlCixm())) ? new float[]{fM24999HgwGPDjtfZsNJMl, fM24999HgwGPDjtfZsNJMl2} : new float[]{fM24999HgwGPDjtfZsNJMl2, fM24999HgwGPDjtfZsNJMl};
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m24970RSAaYbLdHgwGPDjt() {
        float f;
        boolean zMo24926fZsNJMlCixm = mo24926fZsNJMlCixm();
        boolean zM25017oBRSAaYb = m25017oBRSAaYb();
        float f2 = 0.5f;
        if (zMo24926fZsNJMlCixm && zM25017oBRSAaYb) {
            f = 0.5f;
            f2 = -0.2f;
        } else {
            f = 1.2f;
            if (zMo24926fZsNJMlCixm) {
                f2 = 1.2f;
                f = 0.5f;
            }
        }
        Iterator it = this.f22651XoBRSAaYbLdHgw.iterator();
        while (it.hasNext()) {
            ((Mm) it.next()).m18232puWeUzyh(f2, f);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m24971RSAaYbLdHgwGP(Mm mm) {
        mm.m18231fZsNJMlCix(AbstractC1531zq.m22053oBRSAaY(this));
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean mo24972Cixm() {
        return this.f22649puWeUzyh != null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo24973qkFVOXoB(InterfaceC2061NJMlC interfaceC2061NJMlC) {
        this.f22657eUzyhK.add(interfaceC2061NJMlC);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m24974HgwGPDjtf(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        if (m25014fZsNJMl()) {
            float[] fArr = {this.f22672Cixm + (m24999HgwGPDjtfZsNJMl(((Float) this.f22715x9b5a29ab.get(this.f22647JMlC)).floatValue()) * i), i2};
            if (mo24926fZsNJMlCixm()) {
                this.f22656vIEcrQTnpuWeUz.mapPoints(fArr);
            }
            if (Build.VERSION.SDK_INT < 28) {
                float f = fArr[0];
                int i3 = this.f22685zyhK;
                float f2 = fArr[1];
                canvas2 = canvas;
                canvas2.clipRect(f - i3, f2 - i3, f + i3, f2 + i3, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(fArr[0], fArr[1], this.f22685zyhK, this.f22650RSAaY);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m24975sNJMlCixm(int i) {
        if (i == 1) {
            m25006bLdHgwGPDjtfZs(Integer.MAX_VALUE);
            return;
        }
        if (i == 2) {
            m25006bLdHgwGPDjtfZs(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        } else if (i == 17) {
            m24934LdHgwGPDj(Integer.MAX_VALUE);
        } else {
            if (i != 66) {
                return;
            }
            m24934LdHgwGPDj(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m24976Cixm(Canvas canvas, float f, float f2) {
        ArrayList arrayList = this.f22715x9b5a29ab;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float fM25013VOXoBRSAa = m25013VOXoBRSAa(((Float) obj).floatValue());
            float f3 = this.f22637Cixm + (this.f22691MlCixm / 2.0f);
            if (f >= fM25013VOXoBRSAa - f3 && f <= fM25013VOXoBRSAa + f3) {
                return;
            }
        }
        if (mo24926fZsNJMlCixm()) {
            canvas.drawPoint(f2, f, this.f22652zyhKqkFVO);
        } else {
            canvas.drawPoint(f, f2, this.f22652zyhKqkFVO);
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m24977xm() {
        Rect rect = new Rect();
        AbstractC1531zq.m22053oBRSAaY(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && m24984qkFVOXoB();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final float m24978ixm(float f) {
        if (this.f22715x9b5a29ab.isEmpty() || !m24929()) {
            return f;
        }
        float fM25013VOXoBRSAa = m25013VOXoBRSAa(((Float) this.f22715x9b5a29ab.get((m25017oBRSAaYb() || mo24926fZsNJMlCixm()) ? this.f22715x9b5a29ab.size() - 1 : 0)).floatValue()) - this.f22672Cixm;
        return fM25013VOXoBRSAa < f ? Math.max(fM25013VOXoBRSAa, this.f22627hKqkFVOXoB) : f;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m24979qkFVOXoBRSAaY() {
        if (m25014fZsNJMl() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float fM24999HgwGPDjtfZsNJMl = (m24999HgwGPDjtfZsNJMl(((Float) this.f22715x9b5a29ab.get(this.f22647JMlC)).floatValue()) * this.f22641kFVOXoB) + this.f22672Cixm;
            int iM24963sNJMlCixm = m24963sNJMlCixm();
            int i = this.f22685zyhK;
            float[] fArr = {fM24999HgwGPDjtfZsNJMl - i, iM24963sNJMlCixm - i, fM24999HgwGPDjtfZsNJMl + i, iM24963sNJMlCixm + i};
            if (mo24926fZsNJMlCixm()) {
                this.f22656vIEcrQTnpuWeUz.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ValueAnimator m24980EcrQTnpuWeUz(boolean z) {
        int iM17442jtfZsNJMlC;
        TimeInterpolator timeInterpolatorM17443qkFVOXoBRSAaY;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m24917Cixm(z ? this.f22635xb13f1487 : this.f22640OXoBRS, z ? 0.0f : 1.0f), z ? 1.0f : 0.0f);
        if (z) {
            iM17442jtfZsNJMlC = F8.m17442jtfZsNJMlC(getContext(), f22619fZsNJMlCixm, 83);
            timeInterpolatorM17443qkFVOXoBRSAaY = F8.m17443qkFVOXoBRSAaY(getContext(), f22616sNJMlCixm, AbstractC2237xd714511d.f22989oBRSAaY);
        } else {
            iM17442jtfZsNJMlC = F8.m17442jtfZsNJMlC(getContext(), f22618Cixm, 117);
            timeInterpolatorM17443qkFVOXoBRSAaY = F8.m17443qkFVOXoBRSAaY(getContext(), f22617MlCixm, AbstractC2237xd714511d.f22987ixm);
        }
        valueAnimatorOfFloat.setDuration(iM17442jtfZsNJMlC);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorM17443qkFVOXoBRSAaY);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.dev47apps.obsdroidcam.ᬣmᑽËᅡë㿣Ḛⅵᐰ㭑㩆㾧㥴ⷂ㽚Ⴙᒀṅᾣ㑔㿒
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AbstractC2136xf6a01a9e.m24904EcrQTnpuWeUzy(this.f21521zyhKqkFVOX, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final void m24981hKqkFVOXoB() {
        if (this.f22664XoBRSAaYbLdH) {
            m24957npuWeUzy();
            m25009bLdHgwGPDjt();
            m24936xb6ca75cb();
            m25020ixm();
            this.f22664XoBRSAaYbLdH = false;
        }
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final boolean m24982ZsNJMlCixm(float f) {
        return m24928EcrQTnpuW(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f22663hKqkFVO)), MathContext.DECIMAL64).doubleValue());
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final int m24983YbLdHgwG() {
        return (this.f22641kFVOXoB / this.f22692ixm) + 1;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final boolean m24984qkFVOXoB() {
        return Build.VERSION.SDK_INT >= 24 ? this.f22661fZsNJMlCixm : isShown();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m24985YbLdHgw(Canvas canvas, RectF rectF, Drawable drawable) {
        if (mo24926fZsNJMlCixm()) {
            this.f22656vIEcrQTnpuWeUz.mapRect(rectF);
        }
        rectF.round(this.f22668xb182ba07);
        drawable.setBounds(this.f22668xb182ba07);
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m24986EcrQTnpuWeUzyhK(Mm mm, float f) {
        m24965DjtfZsNJMl(mm, f);
        if (mo24926fZsNJMlCixm()) {
            RectF rectF = new RectF(this.f22628lCixm);
            this.f22656vIEcrQTnpuWeUz.mapRect(rectF);
            rectF.round(this.f22628lCixm);
        }
        AaYbLdHgwGPDjtf.m23277ixm(AbstractC1531zq.m22053oBRSAaY(this), this, this.f22628lCixm);
        mm.setBounds(this.f22628lCixm);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m24987zyhK() {
        this.f22717hKqkFVOX.setStrokeWidth(this.f22632);
        this.f22678EcrQTnpuWeUz.setStrokeWidth(this.f22632);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final boolean m24988EcrQTnpuWeUzy(float f) {
        return m24958TnpuWeUzyhK(this.f22666zyhKq, f);
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final boolean m24989npuWeUzy() {
        return m24988EcrQTnpuWeUzy(m24919vIEcrQTnpuWeU());
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m24990qkFVOXoBRSAaY(Mm mm, float f) {
        mm.m18236EcrQTnpuWeUzyhK(m24940zyhKq(f));
        m24986EcrQTnpuWeUzyhK(mm, f);
        ViewOverlay viewOverlayM25011Cixm = m25011Cixm();
        if (viewOverlayM25011Cixm == null) {
            return;
        }
        viewOverlayM25011Cixm.add(mm);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m24991sNJMlC(Resources resources) {
        this.f22708tfZsNJMlCixm = resources.getDimensionPixelSize(AbstractC0934me.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC0934me.mtrl_slider_track_side_padding);
        this.f22674sNJMlCixm = dimensionPixelOffset;
        this.f22672Cixm = dimensionPixelOffset;
        this.f22643zyhKq = resources.getDimensionPixelSize(AbstractC0934me.mtrl_slider_thumb_radius);
        this.f22670YbLdHgwGPDjtfZsN = resources.getDimensionPixelSize(AbstractC0934me.mtrl_slider_track_height);
        int i = AbstractC0934me.mtrl_slider_tick_radius;
        this.f22705Cixm = resources.getDimensionPixelSize(i);
        this.f22667x6428a58a = resources.getDimensionPixelSize(i);
        this.f22692ixm = resources.getDimensionPixelSize(AbstractC0934me.mtrl_slider_tick_min_spacing);
        this.f22702bLdHgwGPDjtfZs = resources.getDimensionPixelSize(AbstractC0934me.mtrl_slider_label_padding);
        this.f22623yhKqkFVOX = resources.getDimensionPixelOffset(AbstractC0934me.m3_slider_track_icon_padding);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final float m24992LdHgwGPDjtfZsNJM(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.f22672Cixm) / this.f22641kFVOXoB;
        float f3 = this.f22663hKqkFVO;
        return (f2 * (f3 - this.f22684EcrQTnpuWeUzyhK)) + f3;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final boolean m24993MlCixm() {
        return (this.f22633x30d4d93a == null && this.f22713oBRSAaYb == null && this.f22629fZsNJMlCixm == null && this.f22673HgwGPDjtf == null) ? false : true;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final int m24994ixm(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m24995zyhKq(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.f22691MlCixm, this.f22658SAaYbLdH);
        } else {
            float fMax = Math.max(this.f22691MlCixm, this.f22658SAaYbLdH) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final Boolean m24996Cixm(int i, KeyEvent keyEvent) {
        if (i == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(m25006bLdHgwGPDjtfZs(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(m25006bLdHgwGPDjtfZs(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    m25006bLdHgwGPDjtfZs(-1);
                    return Boolean.TRUE;
                }
                if (i != 70) {
                    switch (i) {
                        case 21:
                            m24934LdHgwGPDj(-1);
                            return Boolean.TRUE;
                        case 22:
                            m24934LdHgwGPDj(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            m25006bLdHgwGPDjtfZs(1);
            return Boolean.TRUE;
        }
        this.f22666zyhKq = this.f22647JMlC;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m24997() {
        m24970RSAaYbLdHgwGPDjt();
        int i = this.f22622vIEcrQTnpuWeU;
        if (i == 0 || i == 1) {
            if (this.f22666zyhKq == -1 || !isEnabled()) {
                m25008VOXoBRSAaYb();
                return;
            } else {
                m24932xb13f1487();
                return;
            }
        }
        if (i == 2) {
            m25008VOXoBRSAaYb();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.f22622vIEcrQTnpuWeU);
        }
        if (isEnabled() && m24977xm()) {
            m24932xb13f1487();
        } else {
            m25008VOXoBRSAaYb();
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m24998AaYbLdHgwGPDjtfZ(RectF rectF, RectF rectF2, int i, int i2, boolean z) {
        if (rectF.right - rectF.left < (i2 * 2) + i) {
            rectF2.setEmpty();
            return;
        }
        float f = z ^ (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) ? rectF.left + i2 : (rectF.right - i2) - i;
        float f2 = i;
        float fM24963sNJMlCixm = m24963sNJMlCixm() - (f2 / 2.0f);
        rectF2.set(f, fM24963sNJMlCixm, f + f2, f2 + fM24963sNJMlCixm);
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final float m24999HgwGPDjtfZsNJMl(float f) {
        float f2 = this.f22663hKqkFVO;
        float f3 = (f - f2) / (this.f22684EcrQTnpuWeUzyhK - f2);
        return (m25017oBRSAaYb() || mo24926fZsNJMlCixm()) ? 1.0f - f3 : f3;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final void m25000sNJMlCixm(int i) {
        if (i == 0) {
            this.f22654tfZsNJ = null;
            return;
        }
        float[] fArr = this.f22654tfZsNJ;
        if (fArr == null || fArr.length != i * 2) {
            this.f22654tfZsNJ = new float[i * 2];
        }
        float f = this.f22641kFVOXoB / (i - 1);
        float fM24963sNJMlCixm = m24963sNJMlCixm();
        for (int i2 = 0; i2 < i * 2; i2 += 2) {
            float[] fArr2 = this.f22654tfZsNJ;
            fArr2[i2] = this.f22672Cixm + ((i2 / 2.0f) * f);
            fArr2[i2 + 1] = fM24963sNJMlCixm;
        }
        if (mo24926fZsNJMlCixm()) {
            this.f22656vIEcrQTnpuWeUz.mapPoints(this.f22654tfZsNJ);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final float m25001xm(int i) {
        float fM24954lCixm = m24954lCixm();
        float f = (this.f22684EcrQTnpuWeUzyhK - this.f22663hKqkFVO) / fM24954lCixm;
        float f2 = i;
        return f <= f2 ? fM24954lCixm : Math.round(f / f2) * fM24954lCixm;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m25002sNJMlCi() {
        Drawable drawable = this.f22713oBRSAaYb;
        if (drawable != null) {
            if (!this.f22676xm && this.f22682qkFVOXoB != null) {
                this.f22713oBRSAaYb = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f22676xm = true;
            }
            if (this.f22676xm) {
                this.f22713oBRSAaYb.setTintList(this.f22682qkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Float m25003OXoBRSAaYbL(int i) {
        float fM25001xm = this.f22687npuWeUzy ? m25001xm(20) : m24954lCixm();
        if (i == 69) {
            return Float.valueOf(-fM25001xm);
        }
        if (i == 70 || i == 81) {
            return Float.valueOf(fM25001xm);
        }
        switch (i) {
            case 19:
                if (mo24926fZsNJMlCixm()) {
                    return Float.valueOf(fM25001xm);
                }
                return null;
            case 20:
                if (mo24926fZsNJMlCixm()) {
                    return Float.valueOf(-fM25001xm);
                }
                return null;
            case 21:
                if (!m25017oBRSAaYb()) {
                    fM25001xm = -fM25001xm;
                }
                return Float.valueOf(fM25001xm);
            case 22:
                if (m25017oBRSAaYb()) {
                    fM25001xm = -fM25001xm;
                }
                return Float.valueOf(fM25001xm);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final boolean m25004Cixm() {
        int iMax = this.f22674sNJMlCixm + Math.max(Math.max(Math.max((this.f22691MlCixm / 2) - this.f22643zyhKq, 0), Math.max((this.f22632 - this.f22670YbLdHgwGPDjtfZsN) / 2, 0)), Math.max(Math.max(this.f22710fZsNJMl - this.f22705Cixm, 0), Math.max(this.f22686EcrQTnpuWeUzy - this.f22667x6428a58a, 0)));
        if (this.f22672Cixm == iMax) {
            return false;
        }
        this.f22672Cixm = iMax;
        if (!isLaidOut()) {
            return true;
        }
        m24967xb182ba07(mo24926fZsNJMlCixm() ? getHeight() : getWidth());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void m25005DjtfZsNJ(Canvas canvas, Paint paint, RectF rectF, float f, RSAaYb rSAaYb) {
        int i;
        RectF rectF2;
        float fMax;
        int iOrdinal;
        if (rectF.isEmpty()) {
            return;
        }
        float fM24978ixm = m24978ixm(f);
        float fM25007zyhKqkFVOX = m25007zyhKqkFVOX(f);
        int iOrdinal2 = rSAaYb.ordinal();
        if (iOrdinal2 != 1) {
            if (iOrdinal2 == 2) {
                fM24978ixm = this.f22627hKqkFVOXoB;
            } else if (iOrdinal2 == 3) {
                i = this.f22627hKqkFVOXoB;
                fM24978ixm = i;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            if (m24929()) {
                paint.setAntiAlias(true);
            }
            rectF2 = new RectF(rectF);
            if (mo24926fZsNJMlCixm()) {
                this.f22656vIEcrQTnpuWeUz.mapRect(rectF2);
            }
            this.f22653NJMlC.reset();
            if (rectF.width() >= fM24978ixm + fM25007zyhKqkFVOX) {
                this.f22653NJMlC.addRoundRect(rectF2, m24945LdHgwGPDjtfZ(fM24978ixm, fM25007zyhKqkFVOX), Path.Direction.CW);
                canvas.drawPath(this.f22653NJMlC, paint);
                return;
            }
            float fMin = Math.min(fM24978ixm, fM25007zyhKqkFVOX);
            fMax = Math.max(fM24978ixm, fM25007zyhKqkFVOX);
            canvas.save();
            this.f22653NJMlC.addRoundRect(rectF2, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.f22653NJMlC);
            iOrdinal = rSAaYb.ordinal();
            if (iOrdinal != 1) {
                RectF rectF3 = this.f22711OXoBRSAaYbLdHg;
                float f2 = rectF.left;
                rectF3.set(f2, rectF.top, (2.0f * fMax) + f2, rectF.bottom);
            } else if (iOrdinal != 2) {
                this.f22711OXoBRSAaYbLdHg.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF4 = this.f22711OXoBRSAaYbLdHg;
                float f3 = rectF.right;
                rectF4.set(f3 - (2.0f * fMax), rectF.top, f3, rectF.bottom);
            }
            if (mo24926fZsNJMlCixm()) {
                this.f22656vIEcrQTnpuWeUz.mapRect(this.f22711OXoBRSAaYbLdHg);
            }
            canvas.drawRoundRect(this.f22711OXoBRSAaYbLdHg, fMax, fMax, paint);
            canvas.restore();
        }
        i = this.f22627hKqkFVOXoB;
        fM25007zyhKqkFVOX = i;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (m24929()) {
            paint.setAntiAlias(true);
        }
        rectF2 = new RectF(rectF);
        if (mo24926fZsNJMlCixm()) {
            this.f22656vIEcrQTnpuWeUz.mapRect(rectF2);
        }
        this.f22653NJMlC.reset();
        if (rectF.width() >= fM24978ixm + fM25007zyhKqkFVOX) {
            this.f22653NJMlC.addRoundRect(rectF2, m24945LdHgwGPDjtfZ(fM24978ixm, fM25007zyhKqkFVOX), Path.Direction.CW);
            canvas.drawPath(this.f22653NJMlC, paint);
            return;
        }
        float fMin2 = Math.min(fM24978ixm, fM25007zyhKqkFVOX);
        fMax = Math.max(fM24978ixm, fM25007zyhKqkFVOX);
        canvas.save();
        this.f22653NJMlC.addRoundRect(rectF2, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.f22653NJMlC);
        iOrdinal = rSAaYb.ordinal();
        if (iOrdinal != 1) {
            RectF rectF5 = this.f22711OXoBRSAaYbLdHg;
            float f4 = rectF.left;
            rectF5.set(f4, rectF.top, (2.0f * fMax) + f4, rectF.bottom);
        } else if (iOrdinal != 2) {
            this.f22711OXoBRSAaYbLdHg.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF6 = this.f22711OXoBRSAaYbLdHg;
            float f5 = rectF.right;
            rectF6.set(f5 - (2.0f * fMax), rectF.top, f5, rectF.bottom);
        }
        if (mo24926fZsNJMlCixm()) {
            this.f22656vIEcrQTnpuWeUz.mapRect(this.f22711OXoBRSAaYbLdHg);
        }
        canvas.drawRoundRect(this.f22711OXoBRSAaYbLdHg, fMax, fMax, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final boolean m25006bLdHgwGPDjtfZs(int i) {
        int i2 = this.f22647JMlC;
        int iM4520ixm = (int) MathUtils.m4520ixm(((long) i2) + ((long) i), 0L, this.f22715x9b5a29ab.size() - 1);
        this.f22647JMlC = iM4520ixm;
        if (iM4520ixm == i2) {
            return false;
        }
        if (this.f22666zyhKq != -1) {
            this.f22666zyhKq = iM4520ixm;
        }
        m24979qkFVOXoBRSAaY();
        postInvalidate();
        return true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final float m25007zyhKqkFVOX(float f) {
        if (this.f22715x9b5a29ab.isEmpty() || !m24929()) {
            return f;
        }
        float fM25013VOXoBRSAa = m25013VOXoBRSAa(((Float) this.f22715x9b5a29ab.get((m25017oBRSAaYb() || mo24926fZsNJMlCixm()) ? 0 : this.f22715x9b5a29ab.size() - 1)).floatValue()) - this.f22672Cixm;
        int i = this.f22641kFVOXoB;
        return fM25013VOXoBRSAa > ((float) i) - f ? Math.max(i - fM25013VOXoBRSAa, this.f22627hKqkFVOXoB) : f;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m25008VOXoBRSAaYb() {
        if (this.f22683YbLdHgw) {
            this.f22683YbLdHgw = false;
            ValueAnimator valueAnimatorM24980EcrQTnpuWeUz = m24980EcrQTnpuWeUz(false);
            this.f22635xb13f1487 = valueAnimatorM24980EcrQTnpuWeUz;
            this.f22640OXoBRS = null;
            valueAnimatorM24980EcrQTnpuWeUz.addListener(new zyhKqkFVOX());
            this.f22635xb13f1487.start();
        }
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final void m25009bLdHgwGPDjt() {
        if (this.f22688qkFVOXoBRSAaY > 0.0f && !m24982ZsNJMlCixm(this.f22684EcrQTnpuWeUzyhK)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.f22688qkFVOXoBRSAaY), Float.valueOf(this.f22663hKqkFVO), Float.valueOf(this.f22684EcrQTnpuWeUzyhK)));
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m25010jtfZsNJMlC(int i) {
        Iterator it = this.f22657eUzyhK.iterator();
        while (it.hasNext()) {
            ((InterfaceC2061NJMlC) it.next()).mo22220zyhKqkFVOX(this, ((Float) this.f22715x9b5a29ab.get(i)).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f22662ZsNJMlCixm;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m24964zyhKq(i);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final ViewOverlay m25011Cixm() {
        ViewGroup viewGroupM22053oBRSAaY = AbstractC1531zq.m22053oBRSAaY(this);
        if (viewGroupM22053oBRSAaY == null) {
            return null;
        }
        return viewGroupM22053oBRSAaY.getOverlay();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final int m25012tfZsNJMlCixm() {
        return (int) (((this.f22684EcrQTnpuWeUzyhK - this.f22663hKqkFVO) / this.f22688qkFVOXoBRSAaY) + 1.0f);
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final float m25013VOXoBRSAa(float f) {
        return (m24999HgwGPDjtfZsNJMl(f) * this.f22641kFVOXoB) + this.f22672Cixm;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final boolean m25014fZsNJMl() {
        return this.f22660TnpuWeUzyhK || !(getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m25015OXoBRSAaYbLdHg() {
        Drawable drawable = this.f22633x30d4d93a;
        if (drawable != null) {
            if (!this.f22642AaYbLdH && this.f22682qkFVOXoB != null) {
                this.f22633x30d4d93a = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f22642AaYbLdH = true;
            }
            if (this.f22642AaYbLdH) {
                this.f22633x30d4d93a.setTintList(this.f22682qkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m25016oBRSAaYbLdHgwGPD(Canvas canvas, int i) {
        if (this.f22698JMlC <= 0 || this.f22715x9b5a29ab.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f22715x9b5a29ab;
        float fFloatValue = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        float f = this.f22684EcrQTnpuWeUzyhK;
        if (fFloatValue < f) {
            m24976Cixm(canvas, m25013VOXoBRSAa(f), i);
        }
        if (mo24935Cixm() || (this.f22715x9b5a29ab.size() > 1 && ((Float) this.f22715x9b5a29ab.get(0)).floatValue() > this.f22663hKqkFVO)) {
            m24976Cixm(canvas, m25013VOXoBRSAa(this.f22663hKqkFVO), i);
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m25017oBRSAaYb() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final boolean m25018jtfZsNJMl(float f) {
        float f2 = this.f22637Cixm + (this.f22691MlCixm / 2.0f);
        Iterator it = this.f22715x9b5a29ab.iterator();
        if (it.hasNext()) {
            float fM25013VOXoBRSAa = m25013VOXoBRSAa(((Float) it.next()).floatValue());
            if (f >= fM25013VOXoBRSAa - f2 && f <= fM25013VOXoBRSAa + f2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m25019x9b5a29ab(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context, attributeSet, AbstractC1294ue.Slider, i, f22620hKqkFVOX, new int[0]);
        setOrientation(typedArrayM20378lCixm.getInt(AbstractC1294ue.Slider_android_orientation, 0));
        this.f22675Cixm = typedArrayM20378lCixm.getResourceId(AbstractC1294ue.Slider_labelStyle, AbstractC1249te.Widget_MaterialComponents_Tooltip);
        this.f22663hKqkFVO = typedArrayM20378lCixm.getFloat(AbstractC1294ue.Slider_android_valueFrom, 0.0f);
        this.f22684EcrQTnpuWeUzyhK = typedArrayM20378lCixm.getFloat(AbstractC1294ue.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.f22663hKqkFVO));
        setCentered(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Slider_centered, false));
        this.f22688qkFVOXoBRSAaY = typedArrayM20378lCixm.getFloat(AbstractC1294ue.Slider_android_stepSize, 0.0f);
        this.f22707Cixm = (int) Math.ceil(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Slider_minTouchTargetSize, X4.m19327oBRSAaY(context)));
        int i2 = AbstractC1294ue.Slider_trackColor;
        boolean zHasValue = typedArrayM20378lCixm.hasValue(i2);
        int i3 = zHasValue ? i2 : AbstractC1294ue.Slider_trackColorInactive;
        if (!zHasValue) {
            i2 = AbstractC1294ue.Slider_trackColorActive;
        }
        ColorStateList colorStateListM20824zyhKqkFVOX = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, i3);
        if (colorStateListM20824zyhKqkFVOX == null) {
            colorStateListM20824zyhKqkFVOX = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateListM20824zyhKqkFVOX);
        ColorStateList colorStateListM20824zyhKqkFVOX2 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, i2);
        if (colorStateListM20824zyhKqkFVOX2 == null) {
            colorStateListM20824zyhKqkFVOX2 = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateListM20824zyhKqkFVOX2);
        this.f22679hKqkFVOXoB.m20973Cixm(AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_thumbColor));
        int i4 = AbstractC1294ue.Slider_thumbStrokeColor;
        if (typedArrayM20378lCixm.hasValue(i4)) {
            setThumbStrokeColor(AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, i4));
        }
        setThumbStrokeWidth(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListM20824zyhKqkFVOX3 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_haloColor);
        if (colorStateListM20824zyhKqkFVOX3 == null) {
            colorStateListM20824zyhKqkFVOX3 = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_slider_halo_color);
        }
        setHaloTintList(colorStateListM20824zyhKqkFVOX3);
        int i5 = AbstractC1294ue.Slider_tickVisibilityMode;
        this.f22634lCixm = typedArrayM20378lCixm.hasValue(i5) ? typedArrayM20378lCixm.getInt(i5, -1) : m25021hKqkFVOX(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Slider_tickVisible, true));
        int i6 = AbstractC1294ue.Slider_tickColor;
        boolean zHasValue2 = typedArrayM20378lCixm.hasValue(i6);
        int i7 = zHasValue2 ? i6 : AbstractC1294ue.Slider_tickColorInactive;
        if (!zHasValue2) {
            i6 = AbstractC1294ue.Slider_tickColorActive;
        }
        ColorStateList colorStateListM20824zyhKqkFVOX4 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, i7);
        if (colorStateListM20824zyhKqkFVOX4 == null) {
            colorStateListM20824zyhKqkFVOX4 = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateListM20824zyhKqkFVOX4);
        ColorStateList colorStateListM20824zyhKqkFVOX5 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, i6);
        if (colorStateListM20824zyhKqkFVOX5 == null) {
            colorStateListM20824zyhKqkFVOX5 = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateListM20824zyhKqkFVOX5);
        setThumbTrackGapSize(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_thumbTrackGapSize, 0));
        setTrackStopIndicatorSize(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_trackStopIndicatorSize, 0));
        setTrackCornerSize(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_trackCornerSize, -1));
        setTrackInsideCornerSize(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_trackInsideCornerSize, 0));
        setTrackIconActiveStart(AbstractC0962n5.m20821RSAaYb(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconActiveStart));
        setTrackIconActiveEnd(AbstractC0962n5.m20821RSAaYb(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconActiveEnd));
        setTrackIconActiveColor(AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconActiveColor));
        setTrackIconInactiveStart(AbstractC0962n5.m20821RSAaYb(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconInactiveStart));
        setTrackIconInactiveEnd(AbstractC0962n5.m20821RSAaYb(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconInactiveEnd));
        setTrackIconInactiveColor(AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayM20378lCixm, AbstractC1294ue.Slider_trackIconInactiveColor));
        setTrackIconSize(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_trackIconSize, 0));
        int dimensionPixelSize = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_thumbRadius, 0) * 2;
        int dimensionPixelSize2 = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_thumbWidth, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_thumbHeight, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_haloRadius, 0));
        setThumbElevation(typedArrayM20378lCixm.getDimension(AbstractC1294ue.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_trackHeight, 0));
        setTickActiveRadius(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_tickRadiusActive, this.f22698JMlC / 2));
        setTickInactiveRadius(typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.Slider_tickRadiusInactive, this.f22698JMlC / 2));
        setLabelBehavior(typedArrayM20378lCixm.getInt(AbstractC1294ue.Slider_labelBehavior, 0));
        if (!typedArrayM20378lCixm.getBoolean(AbstractC1294ue.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayM20378lCixm.recycle();
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final void m25020ixm() {
        float f = this.f22688qkFVOXoBRSAaY;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(f22615GPDjtfZsNJ, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.f22663hKqkFVO;
        if (((int) f2) != f2) {
            Log.w(f22615GPDjtfZsNJ, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.f22684EcrQTnpuWeUzyhK;
        if (((int) f3) != f3) {
            Log.w(f22615GPDjtfZsNJ, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f3)));
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m25021hKqkFVOX(boolean z) {
        return z ? 0 : 2;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f22719hKqkFVOX;

        public EcrQTnpuWeUzy() {
            this.f22719hKqkFVOX = -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2136xf6a01a9e.this.f22630lCixm.m5750Cixm(this.f22719hKqkFVOX, 4);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m25022zyhKqkFVOX(int i) {
            this.f22719hKqkFVOX = i;
        }

        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2136xf6a01a9e abstractC2136xf6a01a9e, zyhKqkFVOX zyhkqkfvox) {
            this();
        }
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        this.f22638xb6ca75cb = m24956SAaYbLdH(drawable);
        this.f22704bLdHgwGPDjt.clear();
        postInvalidate();
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final void m24957npuWeUzy() {
        if (this.f22663hKqkFVO >= this.f22684EcrQTnpuWeUzyhK) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.f22663hKqkFVO), Float.valueOf(this.f22684EcrQTnpuWeUzyhK)));
        }
        ArrayList arrayList = this.f22715x9b5a29ab;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Float f = (Float) obj;
            if (f.floatValue() < this.f22663hKqkFVO || f.floatValue() > this.f22684EcrQTnpuWeUzyhK) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f, Float.valueOf(this.f22663hKqkFVO), Float.valueOf(this.f22684EcrQTnpuWeUzyhK)));
            }
            if (this.f22688qkFVOXoBRSAaY > 0.0f && !m24982ZsNJMlCixm(f.floatValue())) {
                throw new IllegalStateException(String.format(IlwauBJaofeFM.atlBtPEYH, f, Float.valueOf(this.f22663hKqkFVO), Float.valueOf(this.f22688qkFVOXoBRSAaY), Float.valueOf(this.f22688qkFVOXoBRSAaY)));
            }
        }
    }

    public void setValues(List<Float> list) {
        m24951tfZsNJ(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f22638xb6ca75cb = null;
        this.f22704bLdHgwGPDjt = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.f22704bLdHgwGPDjt.add(m24956SAaYbLdH(drawable));
        }
        postInvalidate();
    }

    public void setTrackIconActiveEnd(int i) {
        setTrackIconActiveEnd(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    public void setTrackIconActiveStart(int i) {
        setTrackIconActiveStart(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    public void setTrackIconInactiveEnd(int i) {
        setTrackIconInactiveEnd(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    public void setTrackIconInactiveStart(int i) {
        setTrackIconInactiveStart(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }
}
