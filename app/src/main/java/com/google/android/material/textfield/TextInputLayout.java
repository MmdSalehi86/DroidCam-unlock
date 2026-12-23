package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.dev47apps.obsdroidcam.AaYbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC0827k5;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0889le;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.C0375a;
import com.dev47apps.obsdroidcam.C0895lk;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1028oi;
import com.dev47apps.obsdroidcam.C1921qkFVOXoBRSA;
import com.dev47apps.obsdroidcam.EcrQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.F8;
import com.dev47apps.obsdroidcam.FVOXoBRSAaY;
import com.dev47apps.obsdroidcam.InterfaceC0940mk;
import com.dev47apps.obsdroidcam.Y4;
import com.dev47apps.obsdroidcam.Zj;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public static final int f49533NJMlC = AbstractC1249te.Widget_Design_TextInputLayout;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public static final int[][] f49534sNJMlCixm = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public boolean f49535GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public ColorStateList f49536vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public Drawable f49537yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f49538RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final RectF f49539yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public boolean f49540sNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f49541hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f49542fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f49543lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public C1028oi f49544EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f49545;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int f49546x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public int f49547lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f49548xb13f1487;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final LinkedHashSet f49549LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public StateListDrawable f49550Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public TextView f49551OXoBRS;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public int f49552kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f49553AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f49554zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f49555EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final com.google.android.material.textfield.zyhKqkFVOX f49556VOXoBRSAa;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public ColorStateList f49557fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public ColorStateList f49558JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public ColorStateList f49559LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public Drawable f49560puWeUzyh;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f49561RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f49562XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f49563zyhKqkFVO;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public int f49564tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public C1007o5 f49565kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f49566eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public C1007o5 f49567SAaYbLdH;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public boolean f49568TnpuWeUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f49569ZsNJMlCixm;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public ColorStateList f49570hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean f49571XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public int f49572zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f49573x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f49574OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public TextView f49575YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public ValueAnimator f49576RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public CharSequence f49577Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final Rect f49578HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public CharSequence f49579sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final C0375a f49580Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f49581xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean f49582qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Zj f49583EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ColorStateList f49584YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f49585qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public jtfZsNJMlC f49586YbLdHgw;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public int f49587EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public C1007o5 f49588zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public int f49589EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final C1921qkFVOXoBRSA f49590npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public int f49591qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f49592sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public EditText f49593LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f49594MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Fade f49595ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public int f49596Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public boolean f49597;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public Drawable f49598HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public C1007o5 f49599JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public Typeface f49600Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public int f49601bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f49602VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ColorStateList f49603Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public CharSequence f49604jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public Fade f49605Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ColorStateList f49606tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public int f49607fZsNJMl;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final Rect f49608oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f49609oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final int f49610jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public int f49611x9b5a29ab;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final FrameLayout f49612hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AccessibilityDelegateCompat {
        public EcrQTnpuWeUzy() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5382EcrQTnpuWeUzy(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb implements ValueAnimator.AnimatorUpdateListener {
        public RSAaYb() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f49590npuWeUzy.m24159JMlC(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements Runnable {
        public ixm() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f49556VOXoBRSAa.m46530puWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
    public static class puWeUzyhK extends AbsSavedState {
        public static final Parcelable.Creator<puWeUzyhK> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public CharSequence f49616VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f49617RSAaY;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public puWeUzyhK createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new puWeUzyhK(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public puWeUzyhK[] newArray(int i) {
                return new puWeUzyhK[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public puWeUzyhK createFromParcel(Parcel parcel) {
                return new puWeUzyhK(parcel, null);
            }
        }

        public puWeUzyhK(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f49616VOXoBRSAa) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f49616VOXoBRSAa, parcel, i);
            parcel.writeInt(this.f49617RSAaY ? 1 : 0);
        }

        public puWeUzyhK(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f49616VOXoBRSAa = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f49617RSAaY = parcel.readInt() == 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements TextWatcher {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ EditText f49619EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f49620hKqkFVOX;

        public zyhKqkFVOX(EditText editText) {
            this.f49619EcrQTnpuWeUz = editText;
            this.f49620hKqkFVOX = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m46408yhKqkFVOXoB(!textInputLayout.f49535GPDjtfZsNJMl);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f49562XoBRSAaYbLdHgw) {
                textInputLayout2.m46410hKqkFVOXoB(editable);
            }
            if (TextInputLayout.this.f49554zyhKq) {
                TextInputLayout.this.m46419LdHgwGPDj(editable);
            }
            int lineCount = this.f49619EcrQTnpuWeUz.getLineCount();
            int i = this.f49620hKqkFVOX;
            if (lineCount != i) {
                if (lineCount < i) {
                    int minimumHeight = this.f49619EcrQTnpuWeUz.getMinimumHeight();
                    int i2 = TextInputLayout.this.f49552kFVOXoB;
                    if (minimumHeight != i2) {
                        this.f49619EcrQTnpuWeUz.setMinimumHeight(i2);
                    }
                }
                this.f49620hKqkFVOX = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public interface jtfZsNJMlC {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        int mo19771zyhKqkFVOX(Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public interface qkFVOXoBRSAaY {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo46476zyhKqkFVOX(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static class oBRSAaY extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final TextInputLayout f49621RSAaYb;

        public oBRSAaY(TextInputLayout textInputLayout) {
            this.f49621RSAaYb = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo4774puWeUzyhK(View view, AccessibilityEvent accessibilityEvent) {
            super.mo4774puWeUzyhK(view, accessibilityEvent);
            this.f49621RSAaYb.f49556VOXoBRSAa.m46520qkFVOXoB().mo23433EcrQTnpuWeU(view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            EditText editText = this.f49621RSAaYb.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f49621RSAaYb.getHint();
            CharSequence error = this.f49621RSAaYb.getError();
            CharSequence placeholderText = this.f49621RSAaYb.getPlaceholderText();
            int counterMaxLength = this.f49621RSAaYb.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f49621RSAaYb.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM46443sNJMlCixm = this.f49621RSAaYb.m46443sNJMlCixm();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f49621RSAaYb.f49583EcrQTnpuWeUz.m19525VOXoBRSAa(accessibilityNodeInfoCompat);
            if (!zIsEmpty) {
                accessibilityNodeInfoCompat.m5334lCixm(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.m5334lCixm(string);
                if (!zM46443sNJMlCixm && placeholderText != null) {
                    accessibilityNodeInfoCompat.m5334lCixm(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.m5334lCixm(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.m5397Cixm(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.m5334lCixm(string);
                }
                accessibilityNodeInfoCompat.m5361zyhKq(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.m5398bLdHgwGPDjtfZs(counterMaxLength);
            if (z) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.m5385sNJMlC(error);
            }
            View viewM19586ixm = this.f49621RSAaYb.f49580Cixm.m19586ixm();
            if (viewM19586ixm != null) {
                accessibilityNodeInfoCompat.m5324yhKqkFVOX(viewM19586ixm);
            }
            this.f49621RSAaYb.f49556VOXoBRSAa.m46520qkFVOXoB().mo23440RSAaYbLdHgwGP(view, accessibilityNodeInfoCompat);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.textInputStyle);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (!(editText instanceof AutoCompleteTextView) || EcrQTnpuWeUzyh.m23585zyhKqkFVOX(editText)) {
            return this.f49567SAaYbLdH;
        }
        int iM20605RSAaYb = AbstractC0827k5.m20605RSAaYb(this.f49593LdHgwGPDjtfZsNJM, androidx.appcompat.R.attr.colorControlHighlight);
        int i = this.f49546x30d4d93a;
        if (i == 2) {
            return m46395OXoBRSAa(getContext(), this.f49567SAaYbLdH, iM20605RSAaYb, f49534sNJMlCixm);
        }
        if (i == 1) {
            return m46396Cixm(this.f49567SAaYbLdH, this.f49592sNJMlC, iM20605RSAaYb, f49534sNJMlCixm);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f49550Cixm == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f49550Cixm = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f49550Cixm.addState(new int[0], m46424EcrQTnpuWeU(false));
        }
        return this.f49550Cixm;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f49588zyhK == null) {
            this.f49588zyhK = m46424EcrQTnpuWeU(true);
        }
        return this.f49588zyhK;
    }

    private void setEditText(EditText editText) {
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f49593LdHgwGPDjtfZsNJM = editText;
        int i = this.f49563zyhKqkFVO;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.f49569ZsNJMlCixm);
        }
        int i2 = this.f49543lCixm;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.f49555EcrQTnpuWeU);
        }
        this.f49538RSAaYbLdHg = false;
        m46455ixm();
        setTextInputAccessibilityDelegate(new oBRSAaY(this));
        this.f49590npuWeUzy.m24166oBRSAaYb(this.f49593LdHgwGPDjtfZsNJM.getTypeface());
        this.f49590npuWeUzy.m24104RSAaYbLdHg(this.f49593LdHgwGPDjtfZsNJM.getTextSize());
        this.f49590npuWeUzy.m24151MlCixm(this.f49593LdHgwGPDjtfZsNJM.getLetterSpacing());
        int gravity = this.f49593LdHgwGPDjtfZsNJM.getGravity();
        this.f49590npuWeUzy.m24123LdHgwGPDjtfZ((gravity & (-113)) | 48);
        this.f49590npuWeUzy.m24116Cixm(gravity);
        this.f49552kFVOXoB = editText.getMinimumHeight();
        this.f49593LdHgwGPDjtfZsNJM.addTextChangedListener(new zyhKqkFVOX(editText));
        if (this.f49557fZsNJMlCix == null) {
            this.f49557fZsNJMlCix = this.f49593LdHgwGPDjtfZsNJM.getHintTextColors();
        }
        if (this.f49545) {
            if (TextUtils.isEmpty(this.f49577Cixm)) {
                CharSequence hint = this.f49593LdHgwGPDjtfZsNJM.getHint();
                this.f49604jtfZsNJMlC = hint;
                setHint(hint);
                this.f49593LdHgwGPDjtfZsNJM.setHint((CharSequence) null);
            }
            this.f49594MlCixm = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m46422AaYbLdH();
        }
        if (this.f49551OXoBRS != null) {
            m46410hKqkFVOXoB(this.f49593LdHgwGPDjtfZsNJM.getText());
        }
        m46444xm();
        this.f49580Cixm.m19594jtfZsNJMlC();
        this.f49583EcrQTnpuWeUz.bringToFront();
        this.f49556VOXoBRSAa.bringToFront();
        m46468jtfZsNJMlC();
        this.f49556VOXoBRSAa.m46543Cixm();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m46463Cixm(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f49577Cixm)) {
            return;
        }
        this.f49577Cixm = charSequence;
        this.f49590npuWeUzy.m24112x30d4d93a(charSequence);
        if (this.f49568TnpuWeUzyhK) {
            return;
        }
        m46469Cixm();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f49554zyhKq == z) {
            return;
        }
        if (z) {
            m46451YbLdHgwGPDjtfZsN();
        } else {
            m46405vIEcrQTnpuWeU();
            this.f49575YbLdHgwGPDjtfZsN = null;
        }
        this.f49554zyhKq = z;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static Drawable m46395OXoBRSAa(Context context, C1007o5 c1007o5, int i, int[][] iArr) {
        int iM20608ixm = AbstractC0827k5.m20608ixm(context, AbstractC0844ke.colorSurface, "TextInputLayout");
        C1007o5 c1007o6 = new C1007o5(c1007o5.m20966ZsNJMlCixm());
        int iM20606fZsNJMl = AbstractC0827k5.m20606fZsNJMl(i, iM20608ixm, 0.1f);
        c1007o6.m20973Cixm(new ColorStateList(iArr, new int[]{iM20606fZsNJMl, 0}));
        c1007o6.setTint(iM20608ixm);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM20606fZsNJMl, iM20608ixm});
        C1007o5 c1007o7 = new C1007o5(c1007o5.m20966ZsNJMlCixm());
        c1007o7.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c1007o6, c1007o7), c1007o5});
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static Drawable m46396Cixm(C1007o5 c1007o5, int i, int i2, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC0827k5.m20606fZsNJMl(i2, i, 0.1f), i}), c1007o5, c1007o5);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ int m46397ixm(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static void m46403tfZsNJMlCixm(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m46403tfZsNJMlCixm((ViewGroup) childAt, z);
            }
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static void m46404jtfZsNJMl(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? AbstractC1159re.character_counter_overflowed_content_description : AbstractC1159re.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f49612hKqkFVOX.addView(view, layoutParams2);
        this.f49612hKqkFVOX.setLayoutParams(layoutParams);
        m46470oBRSAaYbLdHgwGPD();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f49604jtfZsNJMlC != null) {
            boolean z = this.f49594MlCixm;
            this.f49594MlCixm = false;
            CharSequence hint = editText.getHint();
            this.f49593LdHgwGPDjtfZsNJM.setHint(this.f49604jtfZsNJMlC);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f49593LdHgwGPDjtfZsNJM.setHint(hint);
                this.f49594MlCixm = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f49612hKqkFVOX.getChildCount());
        for (int i2 = 0; i2 < this.f49612hKqkFVOX.getChildCount(); i2++) {
            View childAt = this.f49612hKqkFVOX.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.f49593LdHgwGPDjtfZsNJM) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f49535GPDjtfZsNJMl = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f49535GPDjtfZsNJMl = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m46412lCixm(canvas);
        m46429zyhKqkFVO(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f49597) {
            return;
        }
        this.f49597 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C1921qkFVOXoBRSA c1921qkFVOXoBRSA = this.f49590npuWeUzy;
        boolean zM24167jtfZsNJMl = c1921qkFVOXoBRSA != null ? c1921qkFVOXoBRSA.m24167jtfZsNJMl(drawableState) : false;
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            m46408yhKqkFVOXoB(isLaidOut() && isEnabled());
        }
        m46444xm();
        m46457Cixm();
        if (zM24167jtfZsNJMl) {
            invalidate();
        }
        this.f49597 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m46435sNJMlCixm() : super.getBaseline();
    }

    public C1007o5 getBoxBackground() {
        int i = this.f49546x30d4d93a;
        if (i == 1 || i == 2) {
            return this.f49567SAaYbLdH;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f49592sNJMlC;
    }

    public int getBoxBackgroundMode() {
        return this.f49546x30d4d93a;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f49553AaYbLdH;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return AbstractC1531zq.m22048puWeUzyhK(this) ? this.f49544EcrQTnpuW.m21037fZsNJMl().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB) : this.f49544EcrQTnpuW.m21036DjtfZs().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
    }

    public float getBoxCornerRadiusBottomStart() {
        return AbstractC1531zq.m22048puWeUzyhK(this) ? this.f49544EcrQTnpuW.m21036DjtfZs().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB) : this.f49544EcrQTnpuW.m21037fZsNJMl().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
    }

    public float getBoxCornerRadiusTopEnd() {
        return AbstractC1531zq.m22048puWeUzyhK(this) ? this.f49544EcrQTnpuW.m21051OXoBRSAaYbL().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB) : this.f49544EcrQTnpuW.m21044ixm().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
    }

    public float getBoxCornerRadiusTopStart() {
        return AbstractC1531zq.m22048puWeUzyhK(this) ? this.f49544EcrQTnpuW.m21044ixm().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB) : this.f49544EcrQTnpuW.m21051OXoBRSAaYbL().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
    }

    public int getBoxStrokeColor() {
        return this.f49572zyhKq;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f49558JMlC;
    }

    public int getBoxStrokeWidth() {
        return this.f49581xm;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f49585qkFVOXoB;
    }

    public int getCounterMaxLength() {
        return this.f49566eUzyhK;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f49562XoBRSAaYbLdHgw && this.f49574OXoBRSAa && (textView = this.f49551OXoBRS) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f49606tfZsNJMlCixm;
    }

    public ColorStateList getCounterTextColor() {
        return this.f49559LdHgwGPDjtfZ;
    }

    public ColorStateList getCursorColor() {
        return this.f49584YbLdHgwG;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f49536vIEcrQTnpuWeU;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f49557fZsNJMlCix;
    }

    public EditText getEditText() {
        return this.f49593LdHgwGPDjtfZsNJM;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f49556VOXoBRSAa.m46487DjtfZs();
    }

    public Drawable getEndIconDrawable() {
        return this.f49556VOXoBRSAa.m46537zyhKq();
    }

    public int getEndIconMinSize() {
        return this.f49556VOXoBRSAa.m46518RSAaYbLdHgwGP();
    }

    public int getEndIconMode() {
        return this.f49556VOXoBRSAa.m46496EcrQTnpuWeU();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f49556VOXoBRSAa.m46544zyhKqkFVOX();
    }

    public CheckableImageButton getEndIconView() {
        return this.f49556VOXoBRSAa.m46541OXoBRSAaYbL();
    }

    public CharSequence getError() {
        if (this.f49580Cixm.m19571VOXoBRSAa()) {
            return this.f49580Cixm.m19566EcrQTnpuWeU();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f49580Cixm.m19592zyhKq();
    }

    public CharSequence getErrorContentDescription() {
        return this.f49580Cixm.m19582RSAaYbLdHgwGP();
    }

    public int getErrorCurrentTextColors() {
        return this.f49580Cixm.m19598zyhKqkFVOX();
    }

    public Drawable getErrorIconDrawable() {
        return this.f49556VOXoBRSAa.m46514DjtfZsNJMl();
    }

    public CharSequence getHelperText() {
        if (this.f49580Cixm.m19572RSAaY()) {
            return this.f49580Cixm.m19579DjtfZsNJMl();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f49580Cixm.m19575lCixm();
    }

    public CharSequence getHint() {
        if (this.f49545) {
            return this.f49577Cixm;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f49590npuWeUzy.m24160zyhKqkFVOX();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.f49590npuWeUzy.m24141ixm();
    }

    public int getHintMaxLines() {
        return this.f49590npuWeUzy.m24154AaYbLdHgwGPDjtfZ();
    }

    public ColorStateList getHintTextColor() {
        return this.f49570hKqkFVO;
    }

    public jtfZsNJMlC getLengthCounter() {
        return this.f49586YbLdHgw;
    }

    public int getMaxEms() {
        return this.f49543lCixm;
    }

    public int getMaxWidth() {
        return this.f49555EcrQTnpuWeU;
    }

    public int getMinEms() {
        return this.f49563zyhKqkFVO;
    }

    public int getMinWidth() {
        return this.f49569ZsNJMlCixm;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f49556VOXoBRSAa.m46509lCixm();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f49556VOXoBRSAa.m46539xm();
    }

    public CharSequence getPlaceholderText() {
        if (this.f49554zyhKq) {
            return this.f49579sNJMlCixm;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f49573x6428a58a;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f49603Cixm;
    }

    public CharSequence getPrefixText() {
        return this.f49583EcrQTnpuWeUz.m19536zyhKqkFVOX();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f49583EcrQTnpuWeUz.m19519EcrQTnpuWeUzy();
    }

    public TextView getPrefixTextView() {
        return this.f49583EcrQTnpuWeUz.m19521RSAaYb();
    }

    public C1028oi getShapeAppearanceModel() {
        return this.f49544EcrQTnpuW;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f49583EcrQTnpuWeUz.m19546oBRSAaY();
    }

    public Drawable getStartIconDrawable() {
        return this.f49583EcrQTnpuWeUz.m19541jtfZsNJMlC();
    }

    public int getStartIconMinSize() {
        return this.f49583EcrQTnpuWeUz.m19543qkFVOXoBRSAaY();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f49583EcrQTnpuWeUz.m19535puWeUzyhK();
    }

    public CharSequence getSuffixText() {
        return this.f49556VOXoBRSAa.m46513sNJMlCixm();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f49556VOXoBRSAa.m46538AaYbLdHgwGPDjtfZ();
    }

    public TextView getSuffixTextView() {
        return this.f49556VOXoBRSAa.m46526EcrQTnpuWeUz();
    }

    public Typeface getTypeface() {
        return this.f49600Cixm;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f49590npuWeUzy.m24133OXoBRSAa(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f49556VOXoBRSAa.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f49540sNJMl = false;
        boolean zM46442HgwGPDjtf = m46442HgwGPDjtf();
        boolean zM46471oBRSAaYb = m46471oBRSAaYb();
        if (zM46442HgwGPDjtf || zM46471oBRSAaYb) {
            this.f49593LdHgwGPDjtfZsNJM.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.bm
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18485hKqkFVOX.f49593LdHgwGPDjtfZsNJM.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText != null) {
            Rect rect = this.f49578HgwGPDjtf;
            AaYbLdHgwGPDjtf.m23278zyhKqkFVOX(this, editText, rect);
            m46430kFVOXoBRSAaY(rect);
            if (this.f49545) {
                this.f49590npuWeUzy.m24104RSAaYbLdHg(this.f49593LdHgwGPDjtfZsNJM.getTextSize());
                int gravity = this.f49593LdHgwGPDjtfZsNJM.getGravity();
                this.f49590npuWeUzy.m24123LdHgwGPDjtfZ((gravity & (-113)) | 48);
                this.f49590npuWeUzy.m24116Cixm(gravity);
                this.f49590npuWeUzy.m24134YbLdHgwGPDjtfZsN(m46436DjtfZsNJMl(rect));
                this.f49590npuWeUzy.m24136Cixm(m46460xm(rect));
                this.f49590npuWeUzy.m24117OXoBRS();
                if (!m46453LdHgwGPDjtfZsNJM() || this.f49568TnpuWeUzyhK) {
                    return;
                }
                m46469Cixm();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.f49540sNJMl) {
            this.f49556VOXoBRSAa.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f49540sNJMl = true;
        }
        m46406yhKqkFVOX();
        this.f49556VOXoBRSAa.m46543Cixm();
        if (m46423zyhKq()) {
            return;
        }
        m46462JMlC((this.f49593LdHgwGPDjtfZsNJM.getMeasuredWidth() - this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingLeft()) - this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingRight());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof puWeUzyhK)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        puWeUzyhK puweuzyhk = (puWeUzyhK) parcelable;
        super.onRestoreInstanceState(puweuzyhk.m5711zyhKqkFVOX());
        setError(puweuzyhk.f49616VOXoBRSAa);
        if (puweuzyhk.f49617RSAaY) {
            post(new ixm());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.f49541hKqkFVOXoB) {
            float fMo20363zyhKqkFVOX = this.f49544EcrQTnpuW.m21051OXoBRSAaYbL().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
            float fMo20363zyhKqkFVOX2 = this.f49544EcrQTnpuW.m21044ixm().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB);
            C1028oi c1028oiM21078qkFVOXoB = C1028oi.m21032zyhKqkFVOX().m21082LdHgwGPDjtfZsNJM(this.f49544EcrQTnpuW.m21042DjtfZsNJMl()).m21074ZsNJMlCixm(this.f49544EcrQTnpuW.m21052zyhKqkFVOX()).m21073lCixm(this.f49544EcrQTnpuW.m21047YbLdHgwGPDjtfZsN()).m21088hKqkFVOX(this.f49544EcrQTnpuW.m21039lCixm()).m21087jtfZsNJMlC(fMo20363zyhKqkFVOX2).m21069EcrQTnpuWeU(fMo20363zyhKqkFVOX).m21084xm(this.f49544EcrQTnpuW.m21036DjtfZs().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB)).m21081EcrQTnpuWeUz(this.f49544EcrQTnpuW.m21037fZsNJMl().mo20363zyhKqkFVOX(this.f49539yhKqkFVOXoB)).m21078qkFVOXoB();
            this.f49541hKqkFVOXoB = z;
            setShapeAppearanceModel(c1028oiM21078qkFVOXoB);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        puWeUzyhK puweuzyhk = new puWeUzyhK(super.onSaveInstanceState());
        if (m46454MlCixm()) {
            puweuzyhk.f49616VOXoBRSAa = getError();
        }
        puweuzyhk.f49617RSAaY = this.f49556VOXoBRSAa.m46507zyhKqkFVO();
        return puweuzyhk;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f49592sNJMlC != i) {
            this.f49592sNJMlC = i;
            this.f49591qkFVOXoBRSAaY = i;
            this.f49547lCixm = i;
            this.f49607fZsNJMl = i;
            m46456zyhKq();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(ContextCompat.m4029ixm(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f49591qkFVOXoBRSAaY = defaultColor;
        this.f49592sNJMlC = defaultColor;
        this.f49564tfZsNJ = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f49547lCixm = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f49607fZsNJMl = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m46456zyhKq();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f49546x30d4d93a) {
            return;
        }
        this.f49546x30d4d93a = i;
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            m46455ixm();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f49553AaYbLdH = i;
    }

    public void setBoxCornerFamily(int i) {
        this.f49544EcrQTnpuW = this.f49544EcrQTnpuW.m21041sNJMlCixm().m21071RSAaY(i, this.f49544EcrQTnpuW.m21051OXoBRSAaYbL()).m21067lCixm(i, this.f49544EcrQTnpuW.m21044ixm()).m21080ixm(i, this.f49544EcrQTnpuW.m21037fZsNJMl()).m21083AaYbLdHgwGPDjtfZ(i, this.f49544EcrQTnpuW.m21036DjtfZs()).m21078qkFVOXoB();
        m46456zyhKq();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f49572zyhKq != i) {
            this.f49572zyhKq = i;
            m46457Cixm();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f49587EcrQTnpuWeUzyhK = colorStateList.getDefaultColor();
            this.f49589EcrQTnpuWeUzy = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f49611x9b5a29ab = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f49572zyhKq = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f49572zyhKq != colorStateList.getDefaultColor()) {
            this.f49572zyhKq = colorStateList.getDefaultColor();
        }
        m46457Cixm();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f49558JMlC != colorStateList) {
            this.f49558JMlC = colorStateList;
            m46457Cixm();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f49581xm = i;
        m46457Cixm();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f49585qkFVOXoB = i;
        m46457Cixm();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f49562XoBRSAaYbLdHgw != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f49551OXoBRS = appCompatTextView;
                appCompatTextView.setId(AbstractC1024oe.textinput_counter);
                Typeface typeface = this.f49600Cixm;
                if (typeface != null) {
                    this.f49551OXoBRS.setTypeface(typeface);
                }
                this.f49551OXoBRS.setMaxLines(1);
                this.f49580Cixm.m19599oBRSAaY(this.f49551OXoBRS, 2);
                ((ViewGroup.MarginLayoutParams) this.f49551OXoBRS.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(AbstractC0934me.mtrl_textinput_counter_margin_start));
                m46415x30d4d93a();
                m46413EcrQTnpuW();
            } else {
                this.f49580Cixm.m19591LdHgwGPDjtfZsNJM(this.f49551OXoBRS, 2);
                this.f49551OXoBRS = null;
            }
            this.f49562XoBRSAaYbLdHgw = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f49566eUzyhK != i) {
            if (i > 0) {
                this.f49566eUzyhK = i;
            } else {
                this.f49566eUzyhK = -1;
            }
            if (this.f49562XoBRSAaYbLdHgw) {
                m46413EcrQTnpuW();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f49548xb13f1487 != i) {
            this.f49548xb13f1487 = i;
            m46415x30d4d93a();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f49606tfZsNJMlCixm != colorStateList) {
            this.f49606tfZsNJMlCixm = colorStateList;
            m46415x30d4d93a();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f49602VOXoBRSAaYb != i) {
            this.f49602VOXoBRSAaYb = i;
            m46415x30d4d93a();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f49559LdHgwGPDjtfZ != colorStateList) {
            this.f49559LdHgwGPDjtfZ = colorStateList;
            m46415x30d4d93a();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f49584YbLdHgwG != colorStateList) {
            this.f49584YbLdHgwG = colorStateList;
            m46422AaYbLdH();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f49536vIEcrQTnpuWeU != colorStateList) {
            this.f49536vIEcrQTnpuWeU = colorStateList;
            if (m46438YbLdHgwGPDjtfZsN()) {
                m46422AaYbLdH();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f49557fZsNJMlCix = colorStateList;
        this.f49570hKqkFVO = colorStateList;
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            m46408yhKqkFVOXoB(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m46403tfZsNJMlCixm(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f49556VOXoBRSAa.m46498OXoBRS(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f49556VOXoBRSAa.m46495xb13f1487(z);
    }

    public void setEndIconContentDescription(int i) {
        this.f49556VOXoBRSAa.m46545VOXoBRSAaYb(i);
    }

    public void setEndIconDrawable(int i) {
        this.f49556VOXoBRSAa.m46501zyhKq(i);
    }

    public void setEndIconMinSize(int i) {
        this.f49556VOXoBRSAa.m46546Cixm(i);
    }

    public void setEndIconMode(int i) {
        this.f49556VOXoBRSAa.m46515x6428a58a(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f49556VOXoBRSAa.m46536ixm(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f49556VOXoBRSAa.m46548Cixm(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f49556VOXoBRSAa.m46504LdHgwGPDjtfZ(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f49556VOXoBRSAa.m46549tfZsNJMlCixm(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f49556VOXoBRSAa.m46527YbLdHgwG(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.f49556VOXoBRSAa.m46483vIEcrQTnpuWeU(z);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f49580Cixm.m19571VOXoBRSAa()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f49580Cixm.m19578sNJMlCixm();
        } else {
            this.f49580Cixm.m19584sNJMlCixm(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.f49580Cixm.m19574zyhKqkFVO(i);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f49580Cixm.m19563lCixm(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f49580Cixm.m19577ZsNJMlCixm(z);
    }

    public void setErrorIconDrawable(int i) {
        this.f49556VOXoBRSAa.m46492(i);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f49556VOXoBRSAa.m46535MlCixm(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f49556VOXoBRSAa.m46511SAaYbLdH(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f49556VOXoBRSAa.m46531zyhK(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f49556VOXoBRSAa.m46497Cixm(mode);
    }

    public void setErrorTextAppearance(int i) {
        this.f49580Cixm.m19570EcrQTnpuWeU(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f49580Cixm.m19585Cixm(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f49571XoBRSAaYbLdH != z) {
            this.f49571XoBRSAaYbLdH = z;
            m46408yhKqkFVOXoB(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m46466VOXoBRSAaYb()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m46466VOXoBRSAaYb()) {
                setHelperTextEnabled(true);
            }
            this.f49580Cixm.m19569zyhKq(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f49580Cixm.m19580OXoBRSAa(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f49580Cixm.m19576eUzyhK(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f49580Cixm.m19573XoBRSAaYbLdHgw(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f49545) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f49582qkFVOXoBRSAaY = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f49545) {
            this.f49545 = z;
            if (z) {
                CharSequence hint = this.f49593LdHgwGPDjtfZsNJM.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f49577Cixm)) {
                        setHint(hint);
                    }
                    this.f49593LdHgwGPDjtfZsNJM.setHint((CharSequence) null);
                }
                this.f49594MlCixm = true;
            } else {
                this.f49594MlCixm = false;
                if (!TextUtils.isEmpty(this.f49577Cixm) && TextUtils.isEmpty(this.f49593LdHgwGPDjtfZsNJM.getHint())) {
                    this.f49593LdHgwGPDjtfZsNJM.setHint(this.f49577Cixm);
                }
                setHintInternal(null);
            }
            if (this.f49593LdHgwGPDjtfZsNJM != null) {
                m46470oBRSAaYbLdHgwGPD();
            }
        }
    }

    public void setHintMaxLines(int i) {
        this.f49590npuWeUzy.m24162Cixm(i);
        this.f49590npuWeUzy.m24129SAaYbLdH(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        this.f49590npuWeUzy.m24132x6428a58a(i);
        this.f49570hKqkFVO = this.f49590npuWeUzy.m24115EcrQTnpuWeU();
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            m46408yhKqkFVOXoB(false);
            m46470oBRSAaYbLdHgwGPD();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f49570hKqkFVO != colorStateList) {
            if (this.f49557fZsNJMlCix == null) {
                this.f49590npuWeUzy.m24164Cixm(colorStateList);
            }
            this.f49570hKqkFVO = colorStateList;
            if (this.f49593LdHgwGPDjtfZsNJM != null) {
                m46408yhKqkFVOXoB(false);
            }
        }
    }

    public void setLengthCounter(jtfZsNJMlC jtfzsnjmlc) {
        this.f49586YbLdHgw = jtfzsnjmlc;
    }

    public void setMaxEms(int i) {
        this.f49543lCixm = i;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.f49555EcrQTnpuWeU = i;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.f49563zyhKqkFVO = i;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.f49569ZsNJMlCixm = i;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        this.f49556VOXoBRSAa.m46508kFVOXoBRSAaY(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        this.f49556VOXoBRSAa.m46491EcrQTnpuW(i);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.f49556VOXoBRSAa.m46552jtfZsNJMl(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f49556VOXoBRSAa.m46493x30d4d93a(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f49556VOXoBRSAa.m46500AaYbLdH(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f49575YbLdHgwGPDjtfZsN == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f49575YbLdHgwGPDjtfZsN = appCompatTextView;
            appCompatTextView.setId(AbstractC1024oe.textinput_placeholder);
            this.f49575YbLdHgwGPDjtfZsN.setImportantForAccessibility(1);
            this.f49575YbLdHgwGPDjtfZsN.setAccessibilityLiveRegion(1);
            Fade fadeM46427RSAaY = m46427RSAaY();
            this.f49595ixm = fadeM46427RSAaY;
            fadeM46427RSAaY.mo15097x30d4d93a(67L);
            this.f49605Cixm = m46427RSAaY();
            setPlaceholderTextAppearance(this.f49573x6428a58a);
            setPlaceholderTextColor(this.f49603Cixm);
            ViewCompat.m4955kFVOXoBRSAaY(this.f49575YbLdHgwGPDjtfZsN, new EcrQTnpuWeUzy());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f49554zyhKq) {
                setPlaceholderTextEnabled(true);
            }
            this.f49579sNJMlCixm = charSequence;
        }
        m46464bLdHgwGPDjtfZs();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f49573x6428a58a = i;
        TextView textView = this.f49575YbLdHgwGPDjtfZsN;
        if (textView != null) {
            TextViewCompat.m5664zyhKq(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f49603Cixm != colorStateList) {
            this.f49603Cixm = colorStateList;
            TextView textView = this.f49575YbLdHgwGPDjtfZsN;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f49583EcrQTnpuWeUz.m19539zyhKq(charSequence);
    }

    public void setPrefixTextAppearance(int i) {
        this.f49583EcrQTnpuWeUz.m19530RSAaYbLdHgwGP(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f49583EcrQTnpuWeUz.m19523EcrQTnpuWeU(colorStateList);
    }

    public void setShapeAppearanceModel(C1028oi c1028oi) {
        C1007o5 c1007o5 = this.f49567SAaYbLdH;
        if (c1007o5 == null || c1007o5.m20966ZsNJMlCixm() == c1028oi) {
            return;
        }
        this.f49544EcrQTnpuW = c1028oi;
        m46456zyhKq();
    }

    public void setStartIconCheckable(boolean z) {
        this.f49583EcrQTnpuWeUz.m19545zyhKqkFVOX(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        this.f49583EcrQTnpuWeUz.m19532ixm(i);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f49583EcrQTnpuWeUz.m19527lCixm(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f49583EcrQTnpuWeUz.m19542xm(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f49583EcrQTnpuWeUz.m19528sNJMlCixm(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f49583EcrQTnpuWeUz.m19540AaYbLdHgwGPDjtfZ(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f49583EcrQTnpuWeUz.m19547hKqkFVOX(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.f49583EcrQTnpuWeUz.m19534EcrQTnpuWeUz(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f49556VOXoBRSAa.m46551oBRSAaYb(charSequence);
    }

    public void setSuffixTextAppearance(int i) {
        this.f49556VOXoBRSAa.m46524xm(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f49556VOXoBRSAa.m46528qkFVOXoB(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(oBRSAaY obrsaay) {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText != null) {
            ViewCompat.m4955kFVOXoBRSAaY(editText, obrsaay);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f49600Cixm) {
            this.f49600Cixm = typeface;
            this.f49590npuWeUzy.m24166oBRSAaYb(typeface);
            this.f49580Cixm.m19567OXoBRS(typeface);
            TextView textView = this.f49551OXoBRS;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m46405vIEcrQTnpuWeU() {
        TextView textView = this.f49575YbLdHgwGPDjtfZsN;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m46406yhKqkFVOX() {
        EditText editText;
        if (this.f49575YbLdHgwGPDjtfZsN == null || (editText = this.f49593LdHgwGPDjtfZsNJM) == null) {
            return;
        }
        this.f49575YbLdHgwGPDjtfZsN.setGravity(editText.getGravity());
        this.f49575YbLdHgwGPDjtfZsN.setPadding(this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingLeft(), this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingTop(), this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingRight(), this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m46407RSAaYbLdHg() {
        if (this.f49546x30d4d93a == 1) {
            if (AbstractC0962n5.m20823puWeUzyhK(getContext())) {
                this.f49553AaYbLdH = getResources().getDimensionPixelSize(AbstractC0934me.material_font_2_0_box_collapsed_padding_top);
            } else if (AbstractC0962n5.m20826qkFVOXoBRSAaY(getContext())) {
                this.f49553AaYbLdH = getResources().getDimensionPixelSize(AbstractC0934me.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public void m46408yhKqkFVOXoB(boolean z) {
        m46463Cixm(z, false);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m46409DjtfZs() {
        if (this.f49593LdHgwGPDjtfZsNJM == null || this.f49546x30d4d93a != 1) {
            return;
        }
        if (!m46423zyhKq()) {
            EditText editText = this.f49593LdHgwGPDjtfZsNJM;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.f49590npuWeUzy.m24160zyhKqkFVOX() + this.f49561RSAaY), this.f49593LdHgwGPDjtfZsNJM.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC0934me.material_filled_edittext_font_1_3_padding_bottom));
        } else if (AbstractC0962n5.m20823puWeUzyhK(getContext())) {
            EditText editText2 = this.f49593LdHgwGPDjtfZsNJM;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC0934me.material_filled_edittext_font_2_0_padding_top), this.f49593LdHgwGPDjtfZsNJM.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC0934me.material_filled_edittext_font_2_0_padding_bottom));
        } else if (AbstractC0962n5.m20826qkFVOXoBRSAaY(getContext())) {
            EditText editText3 = this.f49593LdHgwGPDjtfZsNJM;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC0934me.material_filled_edittext_font_1_3_padding_top), this.f49593LdHgwGPDjtfZsNJM.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC0934me.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void m46410hKqkFVOXoB(Editable editable) {
        int iMo19771zyhKqkFVOX = this.f49586YbLdHgw.mo19771zyhKqkFVOX(editable);
        boolean z = this.f49574OXoBRSAa;
        int i = this.f49566eUzyhK;
        if (i == -1) {
            this.f49551OXoBRS.setText(String.valueOf(iMo19771zyhKqkFVOX));
            this.f49551OXoBRS.setContentDescription(null);
            this.f49574OXoBRSAa = false;
        } else {
            this.f49574OXoBRSAa = iMo19771zyhKqkFVOX > i;
            m46404jtfZsNJMl(getContext(), this.f49551OXoBRS, iMo19771zyhKqkFVOX, this.f49566eUzyhK, this.f49574OXoBRSAa);
            if (z != this.f49574OXoBRSAa) {
                m46415x30d4d93a();
            }
            this.f49551OXoBRS.setText(BidiFormatter.m4661ixm().m4665fZsNJMl(getContext().getString(AbstractC1159re.character_counter_pattern, Integer.valueOf(iMo19771zyhKqkFVOX), Integer.valueOf(this.f49566eUzyhK))));
        }
        if (this.f49593LdHgwGPDjtfZsNJM == null || z == this.f49574OXoBRSAa) {
            return;
        }
        m46408yhKqkFVOXoB(false);
        m46457Cixm();
        m46444xm();
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m46411fZsNJMlCixm() {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || this.f49567SAaYbLdH == null) {
            return;
        }
        if ((this.f49538RSAaYbLdHg || editText.getBackground() == null) && this.f49546x30d4d93a != 0) {
            m46448qkFVOXoB();
            this.f49538RSAaYbLdHg = true;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m46412lCixm(Canvas canvas) {
        if (this.f49545) {
            this.f49590npuWeUzy.m24149YbLdHgwGPDjtfZsN(canvas);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m46413EcrQTnpuW() {
        if (this.f49551OXoBRS != null) {
            EditText editText = this.f49593LdHgwGPDjtfZsNJM;
            m46410hKqkFVOXoB(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m46414() {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i = this.f49546x30d4d93a;
                if (i == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m46415x30d4d93a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f49551OXoBRS;
        if (textView != null) {
            m46440Cixm(textView, this.f49574OXoBRSAa ? this.f49548xb13f1487 : this.f49602VOXoBRSAaYb);
            if (!this.f49574OXoBRSAa && (colorStateList2 = this.f49559LdHgwGPDjtfZ) != null) {
                this.f49551OXoBRS.setTextColor(colorStateList2);
            }
            if (!this.f49574OXoBRSAa || (colorStateList = this.f49606tfZsNJMlCixm) == null) {
                return;
            }
            this.f49551OXoBRS.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m46416fZsNJMl(qkFVOXoBRSAaY qkfvoxobrsaay) {
        this.f49549LdHgwGPDj.add(qkfvoxobrsaay);
        if (this.f49593LdHgwGPDjtfZsNJM != null) {
            qkfvoxobrsaay.mo46476zyhKqkFVOX(this);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean m46417xb13f1487() {
        return this.f49580Cixm.m19571VOXoBRSAa();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m46418EcrQTnpuWeU(RectF rectF) {
        float f = rectF.left;
        int i = this.f49610jtfZsNJMl;
        rectF.left = f - i;
        rectF.right += i;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m46419LdHgwGPDj(Editable editable) {
        if (this.f49586YbLdHgw.mo19771zyhKqkFVOX(editable) != 0 || this.f49568TnpuWeUzyhK) {
            m46449YbLdHgw();
        } else {
            m46420Cixm();
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m46420Cixm() {
        if (this.f49575YbLdHgwGPDjtfZsN == null || !this.f49554zyhKq || TextUtils.isEmpty(this.f49579sNJMlCixm)) {
            return;
        }
        this.f49575YbLdHgwGPDjtfZsN.setText(this.f49579sNJMlCixm);
        TransitionManager.m15154zyhKqkFVOX(this.f49612hKqkFVOX, this.f49595ixm);
        this.f49575YbLdHgwGPDjtfZsN.setVisibility(0);
        this.f49575YbLdHgwGPDjtfZsN.bringToFront();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean m46421OXoBRS() {
        return this.f49556VOXoBRSAa.m46490lCixm();
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m46422AaYbLdH() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM20613qkFVOXoBRSAaY = this.f49584YbLdHgwG;
        if (colorStateListM20613qkFVOXoBRSAaY == null) {
            colorStateListM20613qkFVOXoBRSAaY = AbstractC0827k5.m20613qkFVOXoBRSAaY(getContext(), androidx.appcompat.R.attr.colorControlActivated);
        }
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(this.f49593LdHgwGPDjtfZsNJM.getTextCursorDrawable()).mutate();
        if (m46438YbLdHgwGPDjtfZsN() && (colorStateList = this.f49536vIEcrQTnpuWeU) != null) {
            colorStateListM20613qkFVOXoBRSAaY = colorStateList;
        }
        drawableMutate.setTintList(colorStateListM20613qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m46423zyhKq() {
        return getHintMaxLines() == 1;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final C1007o5 m46424EcrQTnpuWeU(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC0934me.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        float popupElevation = editText instanceof Y4 ? ((Y4) editText).getPopupElevation() : getResources().getDimensionPixelOffset(AbstractC0934me.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC0934me.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C1028oi c1028oiM21078qkFVOXoB = C1028oi.m21032zyhKqkFVOX().m21087jtfZsNJMlC(f).m21069EcrQTnpuWeU(f).m21084xm(dimensionPixelOffset).m21081EcrQTnpuWeUz(dimensionPixelOffset).m21078qkFVOXoB();
        EditText editText2 = this.f49593LdHgwGPDjtfZsNJM;
        C1007o5 c1007o5M20937OXoBRSAaYbL = C1007o5.m20937OXoBRSAaYbL(getContext(), popupElevation, editText2 instanceof Y4 ? ((Y4) editText2).getDropDownBackgroundTintList() : null);
        c1007o5M20937OXoBRSAaYbL.setShapeAppearanceModel(c1028oiM21078qkFVOXoB);
        c1007o5M20937OXoBRSAaYbL.m20983zyhK(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return c1007o5M20937OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m46425VOXoBRSAa(boolean z) {
        ValueAnimator valueAnimator = this.f49576RSAaYbLdHgwGPDjt;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f49576RSAaYbLdHgwGPDjt.cancel();
        }
        if (z && this.f49582qkFVOXoBRSAaY) {
            m46441qkFVOXoB(1.0f);
        } else {
            this.f49590npuWeUzy.m24159JMlC(1.0f);
        }
        this.f49568TnpuWeUzyhK = false;
        if (m46453LdHgwGPDjtfZsNJM()) {
            m46469Cixm();
        }
        m46464bLdHgwGPDjtfZs();
        this.f49583EcrQTnpuWeUz.m19520DjtfZs(false);
        this.f49556VOXoBRSAa.m46502EcrQTnpuWeU(false);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m46426LdHgwGPDjtfZ() {
        if (!m46453LdHgwGPDjtfZsNJM() || this.f49568TnpuWeUzyhK) {
            return;
        }
        m46446EcrQTnpuWeUz();
        m46469Cixm();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Fade m46427RSAaY() {
        Fade fade = new Fade();
        fade.mo15108kFVOXoBRSAaY(F8.m17442jtfZsNJMlC(getContext(), AbstractC0844ke.motionDurationShort2, 87));
        fade.mo15095EcrQTnpuW(F8.m17443qkFVOXoBRSAaY(getContext(), AbstractC0844ke.motionEasingLinearInterpolator, AbstractC2237xd714511d.f22988zyhKqkFVOX));
        return fade;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int m46428XoBRSAaYbLdHgw(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingLeft() : this.f49556VOXoBRSAa.m46553hKqkFVOX();
        } else {
            compoundPaddingLeft = this.f49583EcrQTnpuWeUz.m19533ixm();
        }
        return i + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m46429zyhKqkFVO(Canvas canvas) {
        C1007o5 c1007o5;
        if (this.f49599JMlC == null || (c1007o5 = this.f49565kFVOXoBRSAaY) == null) {
            return;
        }
        c1007o5.draw(canvas);
        if (this.f49593LdHgwGPDjtfZsNJM.isFocused()) {
            Rect bounds = this.f49599JMlC.getBounds();
            Rect bounds2 = this.f49565kFVOXoBRSAaY.getBounds();
            float fM24124RSAaY = this.f49590npuWeUzy.m24124RSAaY();
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC2237xd714511d.m25378ixm(iCenterX, bounds2.left, fM24124RSAaY);
            bounds.right = AbstractC2237xd714511d.m25378ixm(iCenterX, bounds2.right, fM24124RSAaY);
            this.f49599JMlC.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m46430kFVOXoBRSAaY(Rect rect) {
        C1007o5 c1007o5 = this.f49565kFVOXoBRSAaY;
        if (c1007o5 != null) {
            int i = rect.bottom;
            c1007o5.setBounds(rect.left, i - this.f49581xm, rect.right, i);
        }
        C1007o5 c1007o6 = this.f49599JMlC;
        if (c1007o6 != null) {
            int i2 = rect.bottom;
            c1007o6.setBounds(rect.left, i2 - this.f49585qkFVOXoB, rect.right, i2);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m46431lCixm(Rect rect, float f) {
        if (m46437x6428a58a()) {
            return (int) (rect.centerY() - (f / 2.0f));
        }
        return (rect.top + this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingTop()) - ((this.f49546x30d4d93a != 0 || m46423zyhKq()) ? 0 : (int) (this.f49590npuWeUzy.m24122VOXoBRSAa() / 2.0f));
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int m46432eUzyhK(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingRight() : this.f49583EcrQTnpuWeUz.m19533ixm();
        } else {
            compoundPaddingRight = this.f49556VOXoBRSAa.m46553hKqkFVOX();
        }
        return i - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean m46433SAaYbLdH() {
        return (this.f49556VOXoBRSAa.m46512ZsNJMlCixm() || ((this.f49556VOXoBRSAa.m46503VOXoBRSAa() && m46421OXoBRS()) || this.f49556VOXoBRSAa.m46513sNJMlCixm() != null)) && this.f49556VOXoBRSAa.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m46434ZsNJMlCixm(boolean z) {
        ValueAnimator valueAnimator = this.f49576RSAaYbLdHgwGPDjt;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f49576RSAaYbLdHgwGPDjt.cancel();
        }
        if (z && this.f49582qkFVOXoBRSAaY) {
            m46441qkFVOXoB(0.0f);
        } else {
            this.f49590npuWeUzy.m24159JMlC(0.0f);
        }
        if (m46453LdHgwGPDjtfZsNJM() && ((FVOXoBRSAaY) this.f49567SAaYbLdH).m22072yhKqkFVOXoB()) {
            m46446EcrQTnpuWeUz();
        }
        this.f49568TnpuWeUzyhK = true;
        m46449YbLdHgw();
        this.f49583EcrQTnpuWeUz.m19520DjtfZs(true);
        this.f49556VOXoBRSAa.m46502EcrQTnpuWeU(true);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m46435sNJMlCixm() {
        if (!this.f49545) {
            return 0;
        }
        int i = this.f49546x30d4d93a;
        if (i == 0) {
            return (int) this.f49590npuWeUzy.m24160zyhKqkFVOX();
        }
        if (i != 2) {
            return 0;
        }
        return m46423zyhKq() ? (int) (this.f49590npuWeUzy.m24160zyhKqkFVOX() / 2.0f) : Math.max(0, (int) (this.f49590npuWeUzy.m24160zyhKqkFVOX() - (this.f49590npuWeUzy.m24153zyhKq() / 2.0f)));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Rect m46436DjtfZsNJMl(Rect rect) {
        if (this.f49593LdHgwGPDjtfZsNJM == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f49608oBRSAaYbLdHgwGPD;
        boolean zM22048puWeUzyhK = AbstractC1531zq.m22048puWeUzyhK(this);
        rect2.bottom = rect.bottom;
        int i = this.f49546x30d4d93a;
        if (i == 1) {
            rect2.left = m46428XoBRSAaYbLdHgw(rect.left, zM22048puWeUzyhK);
            rect2.top = rect.top + this.f49553AaYbLdH;
            rect2.right = m46432eUzyhK(rect.right, zM22048puWeUzyhK);
            return rect2;
        }
        if (i != 2) {
            rect2.left = m46428XoBRSAaYbLdHgw(rect.left, zM22048puWeUzyhK);
            rect2.top = getPaddingTop();
            rect2.right = m46432eUzyhK(rect.right, zM22048puWeUzyhK);
            return rect2;
        }
        rect2.left = rect.left + this.f49593LdHgwGPDjtfZsNJM.getPaddingLeft();
        rect2.top = rect.top - m46435sNJMlCixm();
        rect2.right = rect.right - this.f49593LdHgwGPDjtfZsNJM.getPaddingRight();
        return rect2;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean m46437x6428a58a() {
        return this.f49546x30d4d93a == 1 && this.f49593LdHgwGPDjtfZsNJM.getMinLines() <= 1;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m46438YbLdHgwGPDjtfZsN() {
        if (m46454MlCixm()) {
            return true;
        }
        return this.f49551OXoBRS != null && this.f49574OXoBRSAa;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m46439RSAaYbLdHgwGP() {
        if (this.f49565kFVOXoBRSAaY == null || this.f49599JMlC == null) {
            return;
        }
        if (m46472hKqkFVOX()) {
            this.f49565kFVOXoBRSAaY.m20973Cixm(this.f49593LdHgwGPDjtfZsNJM.isFocused() ? ColorStateList.valueOf(this.f49587EcrQTnpuWeUzyhK) : ColorStateList.valueOf(this.f49542fZsNJMlCixm));
            this.f49599JMlC.m20973Cixm(ColorStateList.valueOf(this.f49542fZsNJMlCixm));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m46440Cixm(TextView textView, int i) {
        try {
            TextViewCompat.m5664zyhKq(textView, i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.m5664zyhKq(textView, androidx.appcompat.R.style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(ContextCompat.m4029ixm(getContext(), AbstractC0889le.design_error));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m46441qkFVOXoB(float f) {
        if (this.f49590npuWeUzy.m24124RSAaY() == f) {
            return;
        }
        if (this.f49576RSAaYbLdHgwGPDjt == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f49576RSAaYbLdHgwGPDjt = valueAnimator;
            valueAnimator.setInterpolator(F8.m17443qkFVOXoBRSAaY(getContext(), AbstractC0844ke.motionEasingEmphasizedInterpolator, AbstractC2237xd714511d.f22985EcrQTnpuWeUzy));
            this.f49576RSAaYbLdHgwGPDjt.setDuration(F8.m17442jtfZsNJMlC(getContext(), AbstractC0844ke.motionDurationMedium4, 167));
            this.f49576RSAaYbLdHgwGPDjt.addUpdateListener(new RSAaYb());
        }
        this.f49576RSAaYbLdHgwGPDjt.setFloatValues(this.f49590npuWeUzy.m24124RSAaY(), f);
        this.f49576RSAaYbLdHgwGPDjt.start();
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final boolean m46442HgwGPDjtf() {
        int iMax;
        if (this.f49593LdHgwGPDjtfZsNJM == null || this.f49593LdHgwGPDjtfZsNJM.getMeasuredHeight() >= (iMax = Math.max(this.f49556VOXoBRSAa.getMeasuredHeight(), this.f49583EcrQTnpuWeUz.getMeasuredHeight()))) {
            return false;
        }
        this.f49593LdHgwGPDjtfZsNJM.setMinimumHeight(iMax);
        return true;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m46443sNJMlCixm() {
        return this.f49568TnpuWeUzyhK;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public void m46444xm() {
        Drawable background;
        TextView textView;
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        if (editText == null || this.f49546x30d4d93a != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.m1259zyhKqkFVOX(background)) {
            background = background.mutate();
        }
        if (m46454MlCixm()) {
            background.setColorFilter(AppCompatDrawableManager.m1035oBRSAaY(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f49574OXoBRSAa && (textView = this.f49551OXoBRS) != null) {
            background.setColorFilter(AppCompatDrawableManager.m1035oBRSAaY(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.m4338ixm(background);
            this.f49593LdHgwGPDjtfZsNJM.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m46445ixm(Rect rect, Rect rect2, float f) {
        return m46437x6428a58a() ? (int) (rect2.top + f) : rect.bottom - this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m46446EcrQTnpuWeUz() {
        if (m46453LdHgwGPDjtfZsNJM()) {
            ((FVOXoBRSAaY) this.f49567SAaYbLdH).m22073Cixm();
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m46447YbLdHgwG() {
        this.f49583EcrQTnpuWeUz.m19531qkFVOXoB();
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m46448qkFVOXoB() {
        this.f49593LdHgwGPDjtfZsNJM.setBackground(getEditTextBoxBackground());
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m46449YbLdHgw() {
        TextView textView = this.f49575YbLdHgwGPDjtfZsN;
        if (textView == null || !this.f49554zyhKq) {
            return;
        }
        textView.setText((CharSequence) null);
        TransitionManager.m15154zyhKqkFVOX(this.f49612hKqkFVOX, this.f49605Cixm);
        this.f49575YbLdHgwGPDjtfZsN.setVisibility(4);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final boolean m46450zyhK() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f49583EcrQTnpuWeUz.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m46451YbLdHgwGPDjtfZsN() {
        TextView textView = this.f49575YbLdHgwGPDjtfZsN;
        if (textView != null) {
            this.f49612hKqkFVOX.addView(textView);
            this.f49575YbLdHgwGPDjtfZsN.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m46452sNJMlC(int i) {
        if (this.f49593LdHgwGPDjtfZsNJM == null) {
            return;
        }
        float fM24143EcrQTnpuWeUz = this.f49590npuWeUzy.m24143EcrQTnpuWeUz();
        float height = 0.0f;
        if (this.f49579sNJMlCixm != null) {
            TextPaint textPaint = new TextPaint(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
            textPaint.set(this.f49575YbLdHgwGPDjtfZsN.getPaint());
            textPaint.setTextSize(this.f49575YbLdHgwGPDjtfZsN.getTextSize());
            textPaint.setTypeface(this.f49575YbLdHgwGPDjtfZsN.getTypeface());
            textPaint.setLetterSpacing(this.f49575YbLdHgwGPDjtfZsN.getLetterSpacing());
            StaticLayout staticLayoutM20710zyhKqkFVOX = C0895lk.m20704EcrQTnpuWeUzy(this.f49579sNJMlCixm, textPaint, i).m20712qkFVOXoBRSAaY(getLayoutDirection() == 1).m20711jtfZsNJMlC(true).m20709puWeUzyhK(this.f49575YbLdHgwGPDjtfZsN.getLineSpacingExtra(), this.f49575YbLdHgwGPDjtfZsN.getLineSpacingMultiplier()).m20706fZsNJMl(new InterfaceC0940mk() { // from class: com.dev47apps.obsdroidcam.dm
                @Override // com.dev47apps.obsdroidcam.InterfaceC0940mk
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final void mo20070zyhKqkFVOX(StaticLayout.Builder builder) {
                    builder.setBreakStrategy(this.f18852zyhKqkFVOX.f49575YbLdHgwGPDjtfZsN.getBreakStrategy());
                }
            }).m20710zyhKqkFVOX();
            if (this.f49546x30d4d93a == 1) {
                height = this.f49561RSAaY + this.f49590npuWeUzy.m24160zyhKqkFVOX() + this.f49553AaYbLdH;
            }
            height += staticLayoutM20710zyhKqkFVOX.getHeight();
        }
        float fMax = Math.max(fM24143EcrQTnpuWeUz, height);
        if (this.f49593LdHgwGPDjtfZsNJM.getMeasuredHeight() < fMax) {
            this.f49593LdHgwGPDjtfZsNJM.setMinimumHeight(Math.round(fMax));
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m46453LdHgwGPDjtfZsNJM() {
        return this.f49545 && !TextUtils.isEmpty(this.f49577Cixm) && (this.f49567SAaYbLdH instanceof FVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean m46454MlCixm() {
        return this.f49580Cixm.m19562DjtfZs();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m46455ixm() {
        m46465zyhKqkFVOX();
        m46411fZsNJMlCixm();
        m46457Cixm();
        m46407RSAaYbLdHg();
        m46409DjtfZs();
        if (this.f49546x30d4d93a != 0) {
            m46470oBRSAaYbLdHgwGPD();
        }
        m46414();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m46456zyhKq() {
        C1007o5 c1007o5 = this.f49567SAaYbLdH;
        if (c1007o5 == null) {
            return;
        }
        C1028oi c1028oiM20966ZsNJMlCixm = c1007o5.m20966ZsNJMlCixm();
        C1028oi c1028oi = this.f49544EcrQTnpuW;
        if (c1028oiM20966ZsNJMlCixm != c1028oi) {
            this.f49567SAaYbLdH.setShapeAppearanceModel(c1028oi);
        }
        if (m46458AaYbLdHgwGPDjtfZ()) {
            this.f49567SAaYbLdH.m20991JMlC(this.f49609oBRSAaYb, this.f49542fZsNJMlCixm);
        }
        int iM46461OXoBRSAaYbL = m46461OXoBRSAaYbL();
        this.f49592sNJMlC = iM46461OXoBRSAaYbL;
        this.f49567SAaYbLdH.m20973Cixm(ColorStateList.valueOf(iM46461OXoBRSAaYbL));
        m46439RSAaYbLdHgwGP();
        m46411fZsNJMlCixm();
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public void m46457Cixm() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f49567SAaYbLdH == null || this.f49546x30d4d93a == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f49593LdHgwGPDjtfZsNJM) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f49593LdHgwGPDjtfZsNJM) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.f49542fZsNJMlCixm = this.f49589EcrQTnpuWeUzy;
        } else if (m46454MlCixm()) {
            if (this.f49558JMlC != null) {
                m46459HgwGPDjtfZsNJMl(z2, z);
            } else {
                this.f49542fZsNJMlCixm = getErrorCurrentTextColors();
            }
        } else if (!this.f49574OXoBRSAa || (textView = this.f49551OXoBRS) == null) {
            if (z2) {
                this.f49542fZsNJMlCixm = this.f49572zyhKq;
            } else if (z) {
                this.f49542fZsNJMlCixm = this.f49611x9b5a29ab;
            } else {
                this.f49542fZsNJMlCixm = this.f49587EcrQTnpuWeUzyhK;
            }
        } else if (this.f49558JMlC != null) {
            m46459HgwGPDjtfZsNJMl(z2, z);
        } else {
            this.f49542fZsNJMlCixm = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m46422AaYbLdH();
        }
        this.f49556VOXoBRSAa.m46523Cixm();
        m46447YbLdHgwG();
        if (this.f49546x30d4d93a == 2) {
            int i = this.f49609oBRSAaYb;
            if (z2 && isEnabled()) {
                this.f49609oBRSAaYb = this.f49585qkFVOXoB;
            } else {
                this.f49609oBRSAaYb = this.f49581xm;
            }
            if (this.f49609oBRSAaYb != i) {
                m46426LdHgwGPDjtfZ();
            }
        }
        if (this.f49546x30d4d93a == 1) {
            if (!isEnabled()) {
                this.f49592sNJMlC = this.f49564tfZsNJ;
            } else if (z && !z2) {
                this.f49592sNJMlC = this.f49607fZsNJMl;
            } else if (z2) {
                this.f49592sNJMlC = this.f49547lCixm;
            } else {
                this.f49592sNJMlC = this.f49591qkFVOXoBRSAaY;
            }
        }
        m46456zyhKq();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m46458AaYbLdHgwGPDjtfZ() {
        return this.f49546x30d4d93a == 2 && m46472hKqkFVOX();
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m46459HgwGPDjtfZsNJMl(boolean z, boolean z2) {
        int defaultColor = this.f49558JMlC.getDefaultColor();
        int colorForState = this.f49558JMlC.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f49558JMlC.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.f49542fZsNJMlCixm = colorForState2;
        } else if (z2) {
            this.f49542fZsNJMlCixm = colorForState;
        } else {
            this.f49542fZsNJMlCixm = defaultColor;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Rect m46460xm(Rect rect) {
        if (this.f49593LdHgwGPDjtfZsNJM == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f49608oBRSAaYbLdHgwGPD;
        float fM24122VOXoBRSAa = m46423zyhKq() ? this.f49590npuWeUzy.m24122VOXoBRSAa() : this.f49590npuWeUzy.m24168hKqkFVOX() * this.f49590npuWeUzy.m24130sNJMlCixm();
        rect2.left = rect.left + this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingLeft();
        rect2.top = m46431lCixm(rect, fM24122VOXoBRSAa);
        rect2.right = rect.right - this.f49593LdHgwGPDjtfZsNJM.getCompoundPaddingRight();
        rect2.bottom = m46445ixm(rect, rect2, fM24122VOXoBRSAa);
        return rect2;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m46461OXoBRSAaYbL() {
        return this.f49546x30d4d93a == 1 ? AbstractC0827k5.m20607lCixm(AbstractC0827k5.m20614oBRSAaY(this, AbstractC0844ke.colorSurface, 0), this.f49592sNJMlC) : this.f49592sNJMlC;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m46462JMlC(int i) {
        this.f49590npuWeUzy.m24107fZsNJMlCixm(i);
        Rect rect = this.f49578HgwGPDjtf;
        AaYbLdHgwGPDjtf.m23278zyhKqkFVOX(this, this.f49593LdHgwGPDjtfZsNJM, rect);
        this.f49590npuWeUzy.m24134YbLdHgwGPDjtfZsN(m46436DjtfZsNJMl(rect));
        m46470oBRSAaYbLdHgwGPD();
        m46409DjtfZs();
        m46452sNJMlC(i);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m46463Cixm(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        boolean z3 = false;
        boolean z4 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f49593LdHgwGPDjtfZsNJM;
        if (editText2 != null && editText2.hasFocus()) {
            z3 = true;
        }
        ColorStateList colorStateList2 = this.f49557fZsNJMlCix;
        if (colorStateList2 != null) {
            this.f49590npuWeUzy.m24138sNJMlCixm(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f49557fZsNJMlCix;
            this.f49590npuWeUzy.m24138sNJMlCixm(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f49589EcrQTnpuWeUzy) : this.f49589EcrQTnpuWeUzy));
        } else if (m46454MlCixm()) {
            this.f49590npuWeUzy.m24138sNJMlCixm(this.f49580Cixm.m19597OXoBRSAaYbL());
        } else if (this.f49574OXoBRSAa && (textView = this.f49551OXoBRS) != null) {
            this.f49590npuWeUzy.m24138sNJMlCixm(textView.getTextColors());
        } else if (z3 && (colorStateList = this.f49570hKqkFVO) != null) {
            this.f49590npuWeUzy.m24164Cixm(colorStateList);
        }
        if (z4 || !this.f49571XoBRSAaYbLdH || (isEnabled() && z3)) {
            if (z2 || this.f49568TnpuWeUzyhK) {
                m46425VOXoBRSAa(z);
                return;
            }
            return;
        }
        if (z2 || !this.f49568TnpuWeUzyhK) {
            m46434ZsNJMlCixm(z);
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m46464bLdHgwGPDjtfZs() {
        EditText editText = this.f49593LdHgwGPDjtfZsNJM;
        m46419LdHgwGPDj(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m46465zyhKqkFVOX() {
        int i = this.f49546x30d4d93a;
        if (i == 0) {
            this.f49567SAaYbLdH = null;
            this.f49565kFVOXoBRSAaY = null;
            this.f49599JMlC = null;
            return;
        }
        if (i == 1) {
            this.f49567SAaYbLdH = new C1007o5(this.f49544EcrQTnpuW);
            this.f49565kFVOXoBRSAaY = new C1007o5();
            this.f49599JMlC = new C1007o5();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f49546x30d4d93a + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f49545 || (this.f49567SAaYbLdH instanceof FVOXoBRSAaY)) {
                this.f49567SAaYbLdH = new C1007o5(this.f49544EcrQTnpuW);
            } else {
                this.f49567SAaYbLdH = FVOXoBRSAaY.m22070oBRSAaYbLdHgwGPD(this.f49544EcrQTnpuW);
            }
            this.f49565kFVOXoBRSAaY = null;
            this.f49599JMlC = null;
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean m46466VOXoBRSAaYb() {
        return this.f49580Cixm.m19572RSAaY();
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean m46467Cixm() {
        return this.f49594MlCixm;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m46468jtfZsNJMlC() {
        Iterator it = this.f49549LdHgwGPDj.iterator();
        while (it.hasNext()) {
            ((qkFVOXoBRSAaY) it.next()).mo46476zyhKqkFVOX(this);
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m46469Cixm() {
        if (m46453LdHgwGPDjtfZsNJM()) {
            RectF rectF = this.f49539yhKqkFVOXoB;
            this.f49590npuWeUzy.m24135RSAaYbLdHgwGP(rectF, this.f49593LdHgwGPDjtfZsNJM.getWidth(), this.f49593LdHgwGPDjtfZsNJM.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m46418EcrQTnpuWeU(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f49609oBRSAaYb);
            rectF.top = 0.0f;
            ((FVOXoBRSAaY) this.f49567SAaYbLdH).m22074bLdHgwGPDjtfZs(rectF);
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m46470oBRSAaYbLdHgwGPD() {
        if (this.f49546x30d4d93a != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f49612hKqkFVOX.getLayoutParams();
            int iM46435sNJMlCixm = m46435sNJMlCixm();
            if (iM46435sNJMlCixm != layoutParams.topMargin) {
                layoutParams.topMargin = iM46435sNJMlCixm;
                this.f49612hKqkFVOX.requestLayout();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean m46471oBRSAaYb() {
        boolean z;
        if (this.f49593LdHgwGPDjtfZsNJM == null) {
            return false;
        }
        boolean z2 = true;
        if (m46450zyhK()) {
            int measuredWidth = this.f49583EcrQTnpuWeUz.getMeasuredWidth() - this.f49593LdHgwGPDjtfZsNJM.getPaddingLeft();
            if (this.f49537yhKqkFVOX == null || this.f49601bLdHgwGPDjtfZs != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f49537yhKqkFVOX = colorDrawable;
                this.f49601bLdHgwGPDjtfZs = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f49593LdHgwGPDjtfZsNJM.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f49537yhKqkFVOX;
            if (drawable != drawable2) {
                this.f49593LdHgwGPDjtfZsNJM.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.f49537yhKqkFVOX != null) {
            Drawable[] compoundDrawablesRelative2 = this.f49593LdHgwGPDjtfZsNJM.getCompoundDrawablesRelative();
            this.f49593LdHgwGPDjtfZsNJM.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.f49537yhKqkFVOX = null;
            z = true;
        } else {
            z = false;
        }
        if (m46433SAaYbLdH()) {
            int measuredWidth2 = this.f49556VOXoBRSAa.m46526EcrQTnpuWeUz().getMeasuredWidth() - this.f49593LdHgwGPDjtfZsNJM.getPaddingRight();
            CheckableImageButton checkableImageButtonM46532YbLdHgwGPDjtfZsN = this.f49556VOXoBRSAa.m46532YbLdHgwGPDjtfZsN();
            if (checkableImageButtonM46532YbLdHgwGPDjtfZsN != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM46532YbLdHgwGPDjtfZsN.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) checkableImageButtonM46532YbLdHgwGPDjtfZsN.getLayoutParams()).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.f49593LdHgwGPDjtfZsNJM.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f49598HgwGPDjtfZsNJMl;
            if (drawable3 != null && this.f49596Cixm != measuredWidth2) {
                this.f49596Cixm = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f49593LdHgwGPDjtfZsNJM.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f49598HgwGPDjtfZsNJMl, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f49598HgwGPDjtfZsNJMl = colorDrawable2;
                this.f49596Cixm = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.f49598HgwGPDjtfZsNJMl;
            if (drawable4 != drawable5) {
                this.f49560puWeUzyh = drawable4;
                this.f49593LdHgwGPDjtfZsNJM.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.f49598HgwGPDjtfZsNJMl != null) {
            Drawable[] compoundDrawablesRelative4 = this.f49593LdHgwGPDjtfZsNJM.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f49598HgwGPDjtfZsNJMl) {
                this.f49593LdHgwGPDjtfZsNJM.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f49560puWeUzyh, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.f49598HgwGPDjtfZsNJMl = null;
            return z2;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m46472hKqkFVOX() {
        return this.f49609oBRSAaYb > -1 && this.f49542fZsNJMlCixm != 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2 = f49533NJMlC;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        this.f49563zyhKqkFVO = -1;
        this.f49543lCixm = -1;
        this.f49569ZsNJMlCixm = -1;
        this.f49555EcrQTnpuWeU = -1;
        this.f49580Cixm = new C0375a(this);
        this.f49586YbLdHgw = new jtfZsNJMlC() { // from class: com.dev47apps.obsdroidcam.cm
            @Override // com.google.android.material.textfield.TextInputLayout.jtfZsNJMlC
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final int mo19771zyhKqkFVOX(Editable editable) {
                return TextInputLayout.m46397ixm(editable);
            }
        };
        this.f49578HgwGPDjtf = new Rect();
        this.f49608oBRSAaYbLdHgwGPD = new Rect();
        this.f49539yhKqkFVOXoB = new RectF();
        this.f49549LdHgwGPDj = new LinkedHashSet();
        C1921qkFVOXoBRSA c1921qkFVOXoBRSA = new C1921qkFVOXoBRSA(this);
        this.f49590npuWeUzy = c1921qkFVOXoBRSA;
        this.f49540sNJMl = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f49612hKqkFVOX = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = AbstractC2237xd714511d.f22988zyhKqkFVOX;
        c1921qkFVOXoBRSA.m24119AaYbLdH(timeInterpolator);
        c1921qkFVOXoBRSA.m24106hKqkFVOXoB(timeInterpolator);
        c1921qkFVOXoBRSA.m24123LdHgwGPDjtfZ(8388659);
        int[] iArr = AbstractC1294ue.TextInputLayout;
        int i3 = AbstractC1294ue.TextInputLayout_counterTextAppearance;
        int i4 = AbstractC1294ue.TextInputLayout_counterOverflowTextAppearance;
        int i5 = AbstractC1294ue.TextInputLayout_errorTextAppearance;
        int i6 = AbstractC1294ue.TextInputLayout_helperTextTextAppearance;
        int i7 = AbstractC1294ue.TextInputLayout_hintTextAppearance;
        TintTypedArray tintTypedArrayM20377fZsNJMl = AbstractC0674gm.m20377fZsNJMl(context2, attributeSet, iArr, i, i2, i3, i4, i5, i6, i7);
        Zj zj = new Zj(this, tintTypedArrayM20377fZsNJMl);
        this.f49583EcrQTnpuWeUz = zj;
        this.f49545 = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_hintEnabled, true);
        setHint(tintTypedArrayM20377fZsNJMl.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_android_hint));
        this.f49582qkFVOXoBRSAaY = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_hintAnimationEnabled, true);
        this.f49571XoBRSAaYbLdH = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_expandedHintEnabled, true);
        int i8 = AbstractC1294ue.TextInputLayout_android_minEms;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i8)) {
            setMinEms(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(i8, -1));
        } else {
            int i9 = AbstractC1294ue.TextInputLayout_android_minWidth;
            if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i9)) {
                setMinWidth(tintTypedArrayM20377fZsNJMl.m1538jtfZsNJMlC(i9, -1));
            }
        }
        int i10 = AbstractC1294ue.TextInputLayout_android_maxEms;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i10)) {
            setMaxEms(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(i10, -1));
        } else {
            int i11 = AbstractC1294ue.TextInputLayout_android_maxWidth;
            if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i11)) {
                setMaxWidth(tintTypedArrayM20377fZsNJMl.m1538jtfZsNJMlC(i11, -1));
            }
        }
        this.f49544EcrQTnpuW = C1028oi.m21035oBRSAaY(context2, attributeSet, i, i2).m21078qkFVOXoB();
        this.f49610jtfZsNJMl = context2.getResources().getDimensionPixelOffset(AbstractC0934me.mtrl_textinput_box_label_cutout_padding);
        this.f49553AaYbLdH = tintTypedArrayM20377fZsNJMl.m1542oBRSAaY(AbstractC1294ue.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f49561RSAaY = getResources().getDimensionPixelSize(AbstractC0934me.m3_multiline_hint_filled_text_extra_space);
        this.f49581xm = tintTypedArrayM20377fZsNJMl.m1538jtfZsNJMlC(AbstractC1294ue.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(AbstractC0934me.mtrl_textinput_box_stroke_width_default));
        this.f49585qkFVOXoB = tintTypedArrayM20377fZsNJMl.m1538jtfZsNJMlC(AbstractC1294ue.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(AbstractC0934me.mtrl_textinput_box_stroke_width_focused));
        this.f49609oBRSAaYb = this.f49581xm;
        float fM1524RSAaYb = tintTypedArrayM20377fZsNJMl.m1524RSAaYb(AbstractC1294ue.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fM1524RSAaYb2 = tintTypedArrayM20377fZsNJMl.m1524RSAaYb(AbstractC1294ue.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fM1524RSAaYb3 = tintTypedArrayM20377fZsNJMl.m1524RSAaYb(AbstractC1294ue.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fM1524RSAaYb4 = tintTypedArrayM20377fZsNJMl.m1524RSAaYb(AbstractC1294ue.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        C1028oi.EcrQTnpuWeUzy ecrQTnpuWeUzyM21041sNJMlCixm = this.f49544EcrQTnpuW.m21041sNJMlCixm();
        if (fM1524RSAaYb >= 0.0f) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21087jtfZsNJMlC(fM1524RSAaYb);
        }
        if (fM1524RSAaYb2 >= 0.0f) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21069EcrQTnpuWeU(fM1524RSAaYb2);
        }
        if (fM1524RSAaYb3 >= 0.0f) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21081EcrQTnpuWeUz(fM1524RSAaYb3);
        }
        if (fM1524RSAaYb4 >= 0.0f) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21084xm(fM1524RSAaYb4);
        }
        this.f49544EcrQTnpuW = ecrQTnpuWeUzyM21041sNJMlCixm.m21078qkFVOXoB();
        ColorStateList colorStateListM20820EcrQTnpuWeUzy = AbstractC0962n5.m20820EcrQTnpuWeUzy(context2, tintTypedArrayM20377fZsNJMl, AbstractC1294ue.TextInputLayout_boxBackgroundColor);
        if (colorStateListM20820EcrQTnpuWeUzy != null) {
            int defaultColor = colorStateListM20820EcrQTnpuWeUzy.getDefaultColor();
            this.f49591qkFVOXoBRSAaY = defaultColor;
            this.f49592sNJMlC = defaultColor;
            if (colorStateListM20820EcrQTnpuWeUzy.isStateful()) {
                this.f49564tfZsNJ = colorStateListM20820EcrQTnpuWeUzy.getColorForState(new int[]{-16842910}, -1);
                this.f49547lCixm = colorStateListM20820EcrQTnpuWeUzy.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f49607fZsNJMl = colorStateListM20820EcrQTnpuWeUzy.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f49547lCixm = this.f49591qkFVOXoBRSAaY;
                ColorStateList colorStateListM559zyhKqkFVOX = AppCompatResources.m559zyhKqkFVOX(context2, AbstractC0889le.mtrl_filled_background_color);
                this.f49564tfZsNJ = colorStateListM559zyhKqkFVOX.getColorForState(new int[]{-16842910}, -1);
                this.f49607fZsNJMl = colorStateListM559zyhKqkFVOX.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f49592sNJMlC = 0;
            this.f49591qkFVOXoBRSAaY = 0;
            this.f49564tfZsNJ = 0;
            this.f49547lCixm = 0;
            this.f49607fZsNJMl = 0;
        }
        int i12 = AbstractC1294ue.TextInputLayout_android_textColorHint;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i12)) {
            ColorStateList colorStateListM1532ixm = tintTypedArrayM20377fZsNJMl.m1532ixm(i12);
            this.f49570hKqkFVO = colorStateListM1532ixm;
            this.f49557fZsNJMlCix = colorStateListM1532ixm;
        }
        int i13 = AbstractC1294ue.TextInputLayout_boxStrokeColor;
        ColorStateList colorStateListM20820EcrQTnpuWeUzy2 = AbstractC0962n5.m20820EcrQTnpuWeUzy(context2, tintTypedArrayM20377fZsNJMl, i13);
        this.f49572zyhKq = tintTypedArrayM20377fZsNJMl.m1522EcrQTnpuWeUzy(i13, 0);
        this.f49587EcrQTnpuWeUzyhK = ContextCompat.m4029ixm(context2, AbstractC0889le.mtrl_textinput_default_box_stroke_color);
        this.f49589EcrQTnpuWeUzy = ContextCompat.m4029ixm(context2, AbstractC0889le.mtrl_textinput_disabled_color);
        this.f49611x9b5a29ab = ContextCompat.m4029ixm(context2, AbstractC0889le.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM20820EcrQTnpuWeUzy2 != null) {
            setBoxStrokeColorStateList(colorStateListM20820EcrQTnpuWeUzy2);
        }
        int i14 = AbstractC1294ue.TextInputLayout_boxStrokeErrorColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i14)) {
            setBoxStrokeErrorColor(AbstractC0962n5.m20820EcrQTnpuWeUzy(context2, tintTypedArrayM20377fZsNJMl, i14));
        }
        if (tintTypedArrayM20377fZsNJMl.m1536zyhKq(i7, -1) != -1) {
            setHintTextAppearance(tintTypedArrayM20377fZsNJMl.m1536zyhKq(i7, 0));
        }
        this.f49584YbLdHgwG = tintTypedArrayM20377fZsNJMl.m1532ixm(AbstractC1294ue.TextInputLayout_cursorColor);
        this.f49536vIEcrQTnpuWeU = tintTypedArrayM20377fZsNJMl.m1532ixm(AbstractC1294ue.TextInputLayout_cursorErrorColor);
        int iM1536zyhKq = tintTypedArrayM20377fZsNJMl.m1536zyhKq(i5, 0);
        CharSequence charSequenceM1526EcrQTnpuWeU = tintTypedArrayM20377fZsNJMl.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_errorContentDescription);
        int iM1535YbLdHgwGPDjtfZsN = tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(AbstractC1294ue.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean zM1534zyhKqkFVOX = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_errorEnabled, false);
        int iM1536zyhKq2 = tintTypedArrayM20377fZsNJMl.m1536zyhKq(i6, 0);
        boolean zM1534zyhKqkFVOX2 = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceM1526EcrQTnpuWeU2 = tintTypedArrayM20377fZsNJMl.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_helperText);
        int iM1536zyhKq3 = tintTypedArrayM20377fZsNJMl.m1536zyhKq(AbstractC1294ue.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceM1526EcrQTnpuWeU3 = tintTypedArrayM20377fZsNJMl.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_placeholderText);
        boolean zM1534zyhKqkFVOX3 = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(AbstractC1294ue.TextInputLayout_counterMaxLength, -1));
        this.f49602VOXoBRSAaYb = tintTypedArrayM20377fZsNJMl.m1536zyhKq(i3, 0);
        this.f49548xb13f1487 = tintTypedArrayM20377fZsNJMl.m1536zyhKq(i4, 0);
        setBoxBackgroundMode(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(AbstractC1294ue.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(charSequenceM1526EcrQTnpuWeU);
        setErrorAccessibilityLiveRegion(iM1535YbLdHgwGPDjtfZsN);
        setCounterOverflowTextAppearance(this.f49548xb13f1487);
        setHelperTextTextAppearance(iM1536zyhKq2);
        setErrorTextAppearance(iM1536zyhKq);
        setCounterTextAppearance(this.f49602VOXoBRSAaYb);
        setPlaceholderText(charSequenceM1526EcrQTnpuWeU3);
        setPlaceholderTextAppearance(iM1536zyhKq3);
        int i15 = AbstractC1294ue.TextInputLayout_errorTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i15)) {
            setErrorTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i15));
        }
        int i16 = AbstractC1294ue.TextInputLayout_helperTextTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i16)) {
            setHelperTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i16));
        }
        int i17 = AbstractC1294ue.TextInputLayout_hintTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i17)) {
            setHintTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i17));
        }
        int i18 = AbstractC1294ue.TextInputLayout_counterTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i18)) {
            setCounterTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i18));
        }
        int i19 = AbstractC1294ue.TextInputLayout_counterOverflowTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i19)) {
            setCounterOverflowTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i19));
        }
        int i20 = AbstractC1294ue.TextInputLayout_placeholderTextColor;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i20)) {
            setPlaceholderTextColor(tintTypedArrayM20377fZsNJMl.m1532ixm(i20));
        }
        com.google.android.material.textfield.zyhKqkFVOX zyhkqkfvox = new com.google.android.material.textfield.zyhKqkFVOX(this, tintTypedArrayM20377fZsNJMl);
        this.f49556VOXoBRSAa = zyhkqkfvox;
        boolean zM1534zyhKqkFVOX4 = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_android_enabled, true);
        setHintMaxLines(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(AbstractC1294ue.TextInputLayout_hintMaxLines, 1));
        tintTypedArrayM20377fZsNJMl.m1537AaYbLdHgwGPDjtfZ();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(zj);
        frameLayout.addView(zyhkqkfvox);
        addView(frameLayout);
        setEnabled(zM1534zyhKqkFVOX4);
        setHelperTextEnabled(zM1534zyhKqkFVOX2);
        setErrorEnabled(zM1534zyhKqkFVOX);
        setCounterEnabled(zM1534zyhKqkFVOX3);
        setHelperText(charSequenceM1526EcrQTnpuWeU2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f49556VOXoBRSAa.m46522sNJMlCixm(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f49556VOXoBRSAa.m46517YbLdHgwGPDjtfZsN(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f49556VOXoBRSAa.m46519Cixm(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f49556VOXoBRSAa.m46542JMlC(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f49556VOXoBRSAa.m46488hKqkFVOXoB(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f49583EcrQTnpuWeUz.m19544OXoBRSAaYbL(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f49583EcrQTnpuWeUz.m19529DjtfZsNJMl(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
