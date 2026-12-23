package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzclx extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzcku {

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public static final /* synthetic */ int f32092Cixm = 0;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f32093vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final zzbjc f32094RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public boolean f32095yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzm f32096hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f32097fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final DisplayMetrics f32098lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public int f32099EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public zzblr f32100;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzci f32101x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public zzell f32102xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public zzbjc f32103Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public zzeln f32104OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f32105AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f32106zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public zzfkf f32107EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzflc f32108VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final String f32109LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzbjx f32110RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f32111XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.zza f32112zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public zzbjc f32113kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f32114eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f32115SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final float f32116ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f32117x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public zzclf f32118OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f32119YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public zzblo f32120Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final WindowManager f32121HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final String f32122sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zzfki f32123Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f32124xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbap f32125EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f32126YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f32127qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzm f32128YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f32129zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public Map f32130sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final VersionInfoParcel f32131LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public zzbgd f32132MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Boolean f32133ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final zzbjd f32134JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public zzcne f32135VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f32136Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.zzn f32137jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f32138Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public zzcma f32139tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final zzbhp f32140oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f32141oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f32142jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcmw f32143hKqkFVOX;

    public zzclx(zzcmw zzcmwVar, zzcne zzcneVar, String str, boolean z, boolean z2, zzbap zzbapVar, zzbjx zzbjxVar, VersionInfoParcel versionInfoParcel, zzbjf zzbjfVar, com.google.android.gms.ads.internal.zzn zznVar, com.google.android.gms.ads.internal.zza zzaVar, zzbhp zzbhpVar, zzfkf zzfkfVar, zzfki zzfkiVar, zzflc zzflcVar) {
        zzfki zzfkiVar2;
        super(zzcmwVar);
        this.f32111XoBRSAaYbLdHgw = false;
        this.f32114eUzyhK = false;
        this.f32138Cixm = true;
        this.f32109LdHgwGPDjtfZ = "";
        this.f32105AaYbLdH = -1;
        this.f32141oBRSAaYb = -1;
        this.f32124xm = -1;
        this.f32127qkFVOXoB = -1;
        this.f32097fZsNJMlCixm = -1;
        this.f32143hKqkFVOX = zzcmwVar;
        this.f32135VOXoBRSAaYb = zzcneVar;
        this.f32122sNJMlCixm = str;
        this.f32136Cixm = z;
        this.f32125EcrQTnpuWeUz = zzbapVar;
        this.f32108VOXoBRSAa = zzflcVar;
        this.f32110RSAaY = zzbjxVar;
        this.f32131LdHgwGPDjtfZsNJM = versionInfoParcel;
        this.f32137jtfZsNJMlC = zznVar;
        this.f32112zyhKqkFVO = zzaVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f32121HgwGPDjtf = windowManager;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        DisplayMetrics displayMetricsM27274Cixm = com.google.android.gms.ads.internal.util.zzs.m27274Cixm(windowManager);
        this.f32098lCixm = displayMetricsM27274Cixm;
        this.f32116ZsNJMlCixm = displayMetricsM27274Cixm.density;
        this.f32140oBRSAaYbLdHgwGPD = zzbhpVar;
        this.f32107EcrQTnpuWeU = zzfkfVar;
        this.f32123Cixm = zzfkiVar;
        this.f32101x30d4d93a = new com.google.android.gms.ads.internal.util.zzci(zzcmwVar.m32839EcrQTnpuWeUzy(), this, this, null);
        this.f32095yhKqkFVOXoB = false;
        setBackgroundColor(0);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29537x81d9a3e3)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to enable Javascript.", e);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30052hKqkFVOXoB)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29994hKqkFVO)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        settings.setUserAgentString(com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(zzcmwVar, versionInfoParcel.f24340hKqkFVOX));
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        com.google.android.gms.ads.internal.util.zzs.m27265vIEcrQTnpuWeU(getContext(), settings);
        setDownloadListener(this);
        m32801x6321fc81();
        addJavascriptInterface(new zzcmf(this, new zzcme() { // from class: com.google.android.gms.internal.ads.zzcmd
            @Override // com.google.android.gms.internal.ads.zzcme
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ void mo32831zyhKqkFVOX(Uri uri) {
                zzclf zzclfVarM32809MlCixm = ((zzclx) this).m32809MlCixm();
                if (zzclfVarM32809MlCixm != null) {
                    zzclfVarM32809MlCixm.mo32784bLdHgwGPDjt(uri);
                } else {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                }
            }
        }), pMSxj.nTl);
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        m32808EcrQTnpuWeU();
        zzbjd zzbjdVar = new zzbjd(new zzbjf(true, "make_wv", this.f32122sNJMlCixm));
        this.f32134JMlC = zzbjdVar;
        zzbjdVar.m31407ixm().m31415zyhKqkFVOX(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue() && (zzfkiVar2 = this.f32123Cixm) != null && zzfkiVar2.f39375EcrQTnpuWeUzy != null) {
            zzbjdVar.m31407ixm().m31413RSAaYb("gqi", this.f32123Cixm.f39375EcrQTnpuWeUzy);
        }
        zzbjdVar.m31407ixm();
        zzbjc zzbjcVarM31411jtfZsNJMlC = zzbjf.m31411jtfZsNJMlC();
        this.f32094RSAaYbLdHg = zzbjcVarM31411jtfZsNJMlC;
        zzbjdVar.m31408zyhKqkFVOX("native:view_create", zzbjcVarM31411jtfZsNJMlC);
        this.f32113kFVOXoBRSAaY = null;
        this.f32103Cixm = null;
        com.google.android.gms.ads.internal.util.zzce.m27188zyhKqkFVOX().m27189EcrQTnpuWeUzy(zzcmwVar);
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32274qkFVOXoB();
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final synchronized void destroy() {
        try {
            m32808EcrQTnpuWeU();
            this.f32101x30d4d93a.m27201ixm();
            com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f32128YbLdHgw;
            if (zzmVar != null) {
                zzmVar.m26931EcrQTnpuWeUzy();
                this.f32128YbLdHgw.mo26911DjtfZs();
                this.f32128YbLdHgw = null;
            }
            this.f32104OXoBRS = null;
            this.f32102xb13f1487 = null;
            this.f32118OXoBRSAa.m32778qkFVOXoBRSAaY();
            this.f32132MlCixm = null;
            this.f32137jtfZsNJMlC = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.f32119YbLdHgwGPDjtfZsN) {
                return;
            }
            com.google.android.gms.ads.internal.zzt.m27392EcrQTnpuWeUzy().m32561ixm(this);
            m32816oBRSAaYbLdHgw();
            this.f32119YbLdHgwGPDjtfZsN = true;
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29641zyhKqkFVO)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Destroying the WebView immediately...");
                mo32704EcrQTnpuWeUz();
                return;
            }
            Activity activityM32839EcrQTnpuWeUzy = this.f32143hKqkFVOX.m32839EcrQTnpuWeUzy();
            if (activityM32839EcrQTnpuWeUzy != null && activityM32839EcrQTnpuWeUzy.isDestroyed()) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Destroying the WebView immediately...");
                mo32704EcrQTnpuWeUz();
            } else {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Initiating WebView self destruct sequence in 3...");
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Loading blank page in WebView, 2...");
                m32820gwGPDjtfZ("about:blank");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(final String str, final ValueCallback valueCallback) {
        if (mo32685OXoBRS()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29724zyhKqkFVOX)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            zzcfr.f31542jtfZsNJMlC.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32091hKqkFVOX.m32821ZsNJMlCi(str, valueCallback);
                }
            });
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.f32119YbLdHgwGPDjtfZsN) {
                        this.f32118OXoBRSAa.m32778qkFVOXoBRSAaY();
                        com.google.android.gms.ads.internal.zzt.m27392EcrQTnpuWeUzy().m32561ixm(this);
                        m32816oBRSAaYbLdHgw();
                        m32818hKqkFVOXo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!mo32685OXoBRS()) {
            super.loadData(str, str2, str3);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) throws Throwable {
        try {
            try {
                if (!mo32685OXoBRS()) {
                    super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } else {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final synchronized void loadUrl(final String str) {
        if (mo32685OXoBRS()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32084hKqkFVOX.m32813vIEcr(str);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "AdWebViewImpl.loadUrl");
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not call loadUrl. ", th);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            if (!mo32685OXoBRS()) {
                this.f32101x30d4d93a.m27200RSAaYb();
            }
            if (this.f32095yhKqkFVOXoB) {
                onResume();
                this.f32095yhKqkFVOXoB = false;
            }
            boolean z = this.f32126YbLdHgwG;
            zzclf zzclfVar = this.f32118OXoBRSAa;
            if (zzclfVar != null && zzclfVar.m32744JMlC()) {
                if (!this.f32093vIEcrQTnpuWeU) {
                    this.f32118OXoBRSAa.m32767EcrQTnpuWeUzy();
                    this.f32118OXoBRSAa.m32751TnpuWeUzyhK();
                    this.f32093vIEcrQTnpuWeU = true;
                }
                m32806fZsNJMlCixm();
                z = true;
            }
            m32804YbLdHgwGPDjtf(z);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        zzclf zzclfVar;
        synchronized (this) {
            try {
                if (!mo32685OXoBRS()) {
                    this.f32101x30d4d93a.m27205oBRSAaY();
                }
                super.onDetachedFromWindow();
                if (this.f32093vIEcrQTnpuWeU && (zzclfVar = this.f32118OXoBRSAa) != null && zzclfVar.m32744JMlC() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.f32118OXoBRSAa.m32767EcrQTnpuWeUzy();
                    this.f32118OXoBRSAa.m32751TnpuWeUzyhK();
                    this.f32093vIEcrQTnpuWeU = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m32804YbLdHgwGPDjtf(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29607hKqkFVOXoB)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27315hKqkFVOX(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length());
            sb.append("Couldn't find an Activity to view url/mimetype: ");
            sb.append(str);
            sb.append(" / ");
            sb.append(str4);
            String string = sb.toString();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (mo32685OXoBRS()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zM32806fZsNJMlCixm = m32806fZsNJMlCixm();
        com.google.android.gms.ads.internal.overlay.zzm zzmVarMo32720Cixm = mo32720Cixm();
        if (zzmVarMo32720Cixm == null || !zM32806fZsNJMlCixm) {
            return;
        }
        zzmVarMo32720Cixm.m26937eUzyhK();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0010, B:12:0x0016, B:14:0x001a, B:17:0x0024, B:19:0x002c, B:22:0x0031, B:24:0x0039, B:26:0x004b, B:29:0x0050, B:31:0x0057, B:35:0x0061, B:38:0x0066, B:41:0x0077, B:49:0x008f, B:43:0x007e, B:46:0x0083, B:52:0x009c, B:54:0x00a4, B:56:0x00b6, B:59:0x00bb, B:61:0x00d7, B:63:0x00df, B:62:0x00db, B:66:0x00e4, B:68:0x00ec, B:71:0x00f7, B:80:0x011b, B:82:0x0122, B:86:0x0129, B:88:0x013b, B:90:0x0149, B:94:0x0156, B:97:0x015b, B:99:0x01d0, B:100:0x01d3, B:102:0x01da, B:107:0x01e7, B:109:0x01ed, B:110:0x01f0, B:112:0x01f4, B:113:0x01fd, B:116:0x0208), top: B:121:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (mo32685OXoBRS()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.f32136Cixm && !this.f32135VOXoBRSAaYb.m32855puWeUzyhK()) {
            if (this.f32135VOXoBRSAaYb.m32853fZsNJMl()) {
                super.onMeasure(i, i2);
                return;
            }
            if (this.f32135VOXoBRSAaYb.m32854lCixm()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29636fZsNJMlCixm)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                zzcma zzcmaVarMo32498jtfZsNJMlC = mo32498jtfZsNJMlC();
                float fMo26719qkFVOXoB = zzcmaVarMo32498jtfZsNJMlC != null ? zzcmaVarMo32498jtfZsNJMlC.mo26719qkFVOXoB() : 0.0f;
                if (fMo26719qkFVOXoB == 0.0f) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float f = size2 * fMo26719qkFVOXoB;
                int i7 = (int) (size / fMo26719qkFVOXoB);
                if (size2 != 0) {
                    i3 = (int) f;
                    if (size == 0) {
                        i6 = size;
                    } else if (i3 != 0) {
                        i7 = (int) (i3 / fMo26719qkFVOXoB);
                        i4 = size2;
                        i5 = i3;
                        i6 = i5;
                    }
                    i4 = size2;
                    i5 = i3;
                } else if (i7 != 0) {
                    i5 = (int) (i7 * fMo26719qkFVOXoB);
                    i6 = size;
                    i4 = i7;
                } else {
                    size2 = 0;
                    i3 = (int) f;
                    if (size == 0) {
                        i6 = size;
                    } else if (i3 != 0) {
                        i7 = (int) (i3 / fMo26719qkFVOXoB);
                        i4 = size2;
                        i5 = i3;
                        i6 = i5;
                    }
                    i4 = size2;
                    i5 = i3;
                }
                setMeasuredDimension(Math.min(i5, i6), Math.min(i7, i4));
                return;
            }
            if (this.f32135VOXoBRSAaYb.m32856jtfZsNJMlC()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29806yhKqkFVOX)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                mo32714HgwGPDjtfZsNJMl("/contentHeight", new zzclr(this));
                m32812fZsNJMlCixm("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f2 = this.f32098lCixm.density;
                int size3 = View.MeasureSpec.getSize(i);
                int i8 = this.f32129zyhK;
                setMeasuredDimension(size3, i8 != -1 ? (int) (i8 * f2) : View.MeasureSpec.getSize(i2));
                return;
            }
            if (this.f32135VOXoBRSAaYb.m32857qkFVOXoBRSAaY()) {
                DisplayMetrics displayMetrics = this.f32098lCixm;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i);
            int size4 = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size5 = View.MeasureSpec.getSize(i2);
            int i9 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i10 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            zzcne zzcneVar = this.f32135VOXoBRSAaYb;
            boolean z = zzcneVar.f32194ixm > i9 || zzcneVar.f32193EcrQTnpuWeUzy > i10;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30098HgwGPDjtfZsNJMl)).booleanValue()) {
                zzcne zzcneVar2 = this.f32135VOXoBRSAaYb;
                float f3 = zzcneVar2.f32194ixm;
                float f4 = this.f32116ZsNJMlCixm;
                z &= f3 / f4 <= ((float) i9) / f4 && ((float) zzcneVar2.f32193EcrQTnpuWeUzy) / f4 <= ((float) i10) / f4;
            }
            if (!z) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.f32114eUzyhK) {
                    this.f32140oBRSAaYbLdHgwGPD.m31078ixm(Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE);
                    this.f32114eUzyhK = true;
                }
                zzcne zzcneVar3 = this.f32135VOXoBRSAaYb;
                setMeasuredDimension(zzcneVar3.f32194ixm, zzcneVar3.f32193EcrQTnpuWeUzy);
                return;
            }
            zzcne zzcneVar4 = this.f32135VOXoBRSAaYb;
            float f5 = zzcneVar4.f32194ixm;
            float f6 = this.f32116ZsNJMlCixm;
            int i11 = (int) (f5 / f6);
            int i12 = (int) (zzcneVar4.f32193EcrQTnpuWeUzy / f6);
            int i13 = (int) (size4 / f6);
            int i14 = (int) (size5 / f6);
            StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 36 + String.valueOf(i12).length() + 18 + String.valueOf(i13).length() + 1 + String.valueOf(i14).length() + 4);
            sb.append("Not enough space to show ad. Needs ");
            sb.append(i11);
            sb.append("x");
            sb.append(i12);
            sb.append(" dp, but only has ");
            sb.append(i13);
            sb.append("x");
            sb.append(i14);
            sb.append(" dp.");
            String string = sb.toString();
            int i15 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.f32111XoBRSAaYbLdHgw) {
                return;
            }
            this.f32140oBRSAaYbLdHgwGPD.m31078ixm(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            this.f32111XoBRSAaYbLdHgw = true;
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final void onPause() {
        if (mo32685OXoBRS()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30118OXoBRSAaYb)).booleanValue() && WebViewFeature.m15540zyhKqkFVOX("MUTE_AUDIO")) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Muting webview");
                WebViewCompat.m15531qkFVOXoB(this, true);
            }
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Could not pause webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29969oBRSAaY)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewImpl.onPause");
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final void onResume() {
        if (mo32685OXoBRS()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30118OXoBRSAaYb)).booleanValue() && WebViewFeature.m15540zyhKqkFVOX("MUTE_AUDIO")) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Unmuting webview");
                WebViewCompat.m15531qkFVOXoB(this, false);
            }
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Could not resume webview.", e);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29969oBRSAaY)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewImpl.onResume");
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30119RSAaYbLdH)).booleanValue() && this.f32118OXoBRSAa.m32770qkFVOXoBRSAaY();
        if ((!this.f32118OXoBRSAa.m32744JMlC() || this.f32118OXoBRSAa.m32786fZsNJMl()) && !z) {
            zzbap zzbapVar = this.f32125EcrQTnpuWeUz;
            if (zzbapVar != null) {
                zzbapVar.m30685ixm(motionEvent);
            }
            zzbjx zzbjxVar = this.f32110RSAaY;
            if (zzbjxVar != null) {
                zzbjxVar.m31452zyhKqkFVOX(motionEvent);
            }
        } else {
            synchronized (this) {
                try {
                    zzblr zzblrVar = this.f32100;
                    if (zzblrVar != null) {
                        zzblrVar.mo31503EcrQTnpuWeUzy(motionEvent);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (mo32685OXoBRS()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzcku
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof zzclf) {
            this.f32118OXoBRSAa = (zzclf) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (mo32685OXoBRS()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Could not stop loading webview.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final void mo32672GPDjtfZsNJMl(boolean z) {
        this.f32095yhKqkFVOXoB = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo31708EcrQTnpuWeUzy(String str) {
        m32812fZsNJMlCixm(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public final synchronized String mo32673vIEcrQTnpuWeU() {
        return this.f32122sNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public final void mo32674yhKqkFVOX(Context context) {
        zzcmw zzcmwVar = this.f32143hKqkFVOX;
        zzcmwVar.setBaseContext(context);
        this.f32101x30d4d93a.m27202zyhKqkFVOX(zzcmwVar.m32839EcrQTnpuWeUzy());
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public final WebViewClient mo32675RSAaYbLdHg() {
        return this.f32118OXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public final synchronized void mo32676yhKqkFVOXoB(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f32128YbLdHgw;
        if (zzmVar != null) {
            zzmVar.m26941xdf894851(this.f32118OXoBRSAa.mo32738fZsNJMl(), z);
        } else {
            this.f32106zyhKq = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final zzbjd mo32481DjtfZs() {
        return this.f32134JMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public final void mo32677sNJMl(int i) {
        if (i == 0) {
            zzbjd zzbjdVar = this.f32134JMlC;
            zzbix.m31400zyhKqkFVOX(zzbjdVar.m31407ixm(), this.f32094RSAaYbLdHg, "aebb2");
        }
        m32805Cixm();
        zzbjd zzbjdVar2 = this.f32134JMlC;
        zzbjdVar2.m31407ixm();
        zzbjdVar2.m31407ixm().m31413RSAaYb("close_type", String.valueOf(i));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i));
        map.put("version", this.f32131LdHgwGPDjtfZsNJM.f24340hKqkFVOX);
        mo31706XoBRSAaYbLdH("onhide", map);
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final synchronized void m32800GPDjtfZsNJ(String str) {
        if (!mo32685OXoBRS()) {
            loadUrl(str);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public final synchronized void mo32678hKqkFVOXoB(zzell zzellVar) {
        this.f32102xb13f1487 = zzellVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
    public final synchronized void mo32482lCixm(int i) {
        this.f32099EcrQTnpuW = i;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public final synchronized boolean mo32679fZsNJMlCixm() {
        return this.f32106zyhKq;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final int mo32483lCixm() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcmk
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public final void mo32793EcrQTnpuW(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        this.f32118OXoBRSAa.m32774(zzcVar, z, z2, str);
    }

    @Override // com.google.android.gms.internal.ads.zzcmk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo32794RSAaYb(boolean z, int i, String str, String str2, boolean z2) {
        this.f32118OXoBRSAa.m32740xa7fb02d5(z, i, str, str2, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public final void mo32680() {
        m32805Cixm();
        HashMap map = new HashMap(1);
        map.put("version", this.f32131LdHgwGPDjtfZsNJM.f24340hKqkFVOX);
        mo31706XoBRSAaYbLdH("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final void mo32737lCixm() {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.mo32737lCixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final com.google.android.gms.ads.internal.zza mo32484fZsNJMl() {
        return this.f32112zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public final synchronized void m32801x6321fc81() {
        zzfkf zzfkfVar = this.f32107EcrQTnpuWeU;
        if (zzfkfVar != null && zzfkfVar.f39368jtfZsNJMl) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Disabling hardware acceleration on an overlay.");
            m32815bLdHgwGPDj();
            return;
        }
        if (!this.f32136Cixm && !this.f32135VOXoBRSAaYb.m32857qkFVOXoBRSAaY()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Enabling hardware acceleration on an AdView.");
            m32810bLdHgwGPD();
            return;
        }
        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Enabling hardware acceleration on an overlay.");
        m32810bLdHgwGPD();
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final synchronized zzeln mo32681xb13f1487() {
        return this.f32104OXoBRS;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public final synchronized void mo32682LdHgwGPDj(zzcne zzcneVar) {
        this.f32135VOXoBRSAaYb = zzcneVar;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public final synchronized zzblr mo32683Cixm() {
        return this.f32100;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
    public final void mo32684xb6ca75cb(String str, Predicate predicate) {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.m32782oBRSAaY(str, predicate);
        }
    }

    @Override // com.google.android.gms.ads.internal.zzn
    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s */
    public final synchronized void mo27377xa7fb02d5() {
        com.google.android.gms.ads.internal.zzn zznVar = this.f32137jtfZsNJMlC;
        if (zznVar != null) {
            zznVar.mo27377xa7fb02d5();
        }
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public final synchronized void m32802EcrQTnpuWeUzy() {
        Boolean boolM32284jtfZsNJMlC = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32284jtfZsNJMlC();
        this.f32133ixm = boolM32284jtfZsNJMlC;
        if (boolM32284jtfZsNJMlC == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                m32811Cixm(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                m32811Cixm(Boolean.FALSE);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final synchronized boolean mo32685OXoBRS() {
        return this.f32119YbLdHgwGPDjtfZsN;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public final void mo32686kFVOXoB(zzfkf zzfkfVar, zzfki zzfkiVar) {
        this.f32107EcrQTnpuWeU = zzfkfVar;
        this.f32123Cixm = zzfkiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo32485lCixm() {
        com.google.android.gms.ads.internal.overlay.zzm zzmVarMo32720Cixm = mo32720Cixm();
        if (zzmVarMo32720Cixm != null) {
            zzmVarMo32720Cixm.m26945ixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final synchronized void mo32687AaYbLdH(zzblr zzblrVar) {
        this.f32100 = zzblrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public final void mo32688zyhKq() {
        this.f32101x30d4d93a.m27199EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final int mo32486EcrQTnpuWeU() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final synchronized void mo32487VOXoBRSAa(zzcma zzcmaVar) {
        if (this.f32139tfZsNJMlCixm == null) {
            this.f32139tfZsNJMlCixm = zzcmaVar;
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final /* synthetic */ void m32803gwGPDjtfZsNJ(String str) {
        super.loadUrl("about:blank");
    }

    @Override // com.google.android.gms.internal.ads.zzcmk
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public final void mo32795JMlC(String str, String str2, int i) {
        this.f32118OXoBRSAa.m32780DjtfZsNJ(str, str2, 14);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public final void mo32689LdHgwGPDjtfZ() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final void mo32690RSAaY() {
        if (this.f32113kFVOXoBRSAaY == null) {
            zzbjd zzbjdVar = this.f32134JMlC;
            zzbjdVar.m31407ixm();
            zzbjc zzbjcVarM31411jtfZsNJMlC = zzbjf.m31411jtfZsNJMlC();
            this.f32113kFVOXoBRSAaY = zzbjcVarM31411jtfZsNJMlC;
            zzbjdVar.m31408zyhKqkFVOX("native:view_load", zzbjcVarM31411jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public final void m32804YbLdHgwGPDjtf(boolean z) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z ? "0" : "1");
        mo31706XoBRSAaYbLdH("onAdVisibilityChanged", map);
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final void mo32488XoBRSAaYbLdHgw(boolean z) {
        this.f32118OXoBRSAa.m32769YbLdHgwGPDjtfZsN(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
    public final synchronized void mo32691tfZsNJ(String str, String str2, String str3) throws Throwable {
        Throwable th;
        String str4;
        try {
            try {
                if (mo32685OXoBRS()) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                String str5 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30134Cixm);
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("version", str5);
                        jSONObject.put("sdk", "Google Mobile Ads");
                        jSONObject.put("sdkVersion", "12.4.51-000");
                        str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (JSONException e) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Unable to build MRAID_ENV", e);
                    str4 = null;
                }
                super.loadDataWithBaseURL(str, zzcml.m32835zyhKqkFVOX(str2, str4), "text/html", "UTF-8", null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public final synchronized boolean mo32692kFVOXoBRSAaY() {
        return this.f32138Cixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzckl
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final zzfkf mo32669eUzyhK() {
        return this.f32107EcrQTnpuWeU;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public final synchronized zzell mo32693SAaYbLdH() {
        return this.f32102xb13f1487;
    }

    @Override // com.google.android.gms.ads.internal.zzn
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK */
    public final synchronized void mo27378TnpuWeUzyhK() {
        com.google.android.gms.ads.internal.zzn zznVar = this.f32137jtfZsNJMlC;
        if (zznVar != null) {
            zznVar.mo27378TnpuWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public final void m32805Cixm() {
        zzbix.m31400zyhKqkFVOX(this.f32134JMlC.m31407ixm(), this.f32094RSAaYbLdHg, "aeh2");
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public final synchronized boolean mo32694ZsNJMlCixm() {
        return this.f32136Cixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public final synchronized void mo32695hKqkFVO(boolean z) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar;
        int i = this.f32115SAaYbLdH + (true != z ? -1 : 1);
        this.f32115SAaYbLdH = i;
        if (i > 0 || (zzmVar = this.f32128YbLdHgw) == null) {
            return;
        }
        zzmVar.m26942XoBRSAaYbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo31706XoBRSAaYbLdH(String str, Map map) {
        try {
            mo31707zyhKqkFVOX(str, com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27017sNJMlCixm(map));
        } catch (JSONException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmn
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final zzbap mo32696sNJMlCixm() {
        return this.f32125EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final void mo26339zyhKq() {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.mo26339zyhKq();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final synchronized void mo32490DjtfZsNJMl(String str, zzcja zzcjaVar) {
        try {
            if (this.f32130sNJMlC == null) {
                this.f32130sNJMlC = new HashMap();
            }
            this.f32130sNJMlC.put(str, zzcjaVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final void mo32697x6428a58a() {
        HashMap map = new HashMap(3);
        map.put("app_muted", String.valueOf(com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27076RSAaYb()));
        map.put("app_volume", String.valueOf(com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27075EcrQTnpuWeUzy()));
        map.put("device_volume", String.valueOf(com.google.android.gms.ads.internal.util.zzaa.m27074oBRSAaY(getContext())));
        mo31706XoBRSAaYbLdH("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmb
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public final zzfki mo32698YbLdHgwGPDjtfZsN() {
        return this.f32123Cixm;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final synchronized Boolean m32807sNJMlCixm() {
        return this.f32133ixm;
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public final void m32808EcrQTnpuWeU() {
        zzbjd zzbjdVar = this.f32134JMlC;
        if (zzbjdVar == null) {
            return;
        }
        zzbjf zzbjfVarM31407ixm = zzbjdVar.m31407ixm();
        zzbiv zzbivVarM32264RSAaYb = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32264RSAaYb();
        if (zzbivVarM32264RSAaYb != null) {
            zzbivVarM32264RSAaYb.m31392EcrQTnpuWeUzy(zzbjfVarM31407ixm);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final synchronized void mo32699RSAaYbLdHgwGPDjt(zzblo zzbloVar) {
        this.f32120Cixm = zzbloVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmo, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final VersionInfoParcel mo32491RSAaYbLdHgwGP() {
        return this.f32131LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public final void mo32492Cixm(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final synchronized String mo32493qkFVOXoB() {
        return this.f32109LdHgwGPDjtfZ;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public final void mo32700HgwGPDjtf(String str, zzbpq zzbpqVar) {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.m32762ixm(str, zzbpqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public final void mo32701sNJMlCixm() {
        if (this.f32103Cixm == null) {
            zzbjd zzbjdVar = this.f32134JMlC;
            zzbix.m31400zyhKqkFVOX(zzbjdVar.m31407ixm(), this.f32094RSAaYbLdHg, "aes2");
            zzbjdVar.m31407ixm();
            zzbjc zzbjcVarM31411jtfZsNJMlC = zzbjf.m31411jtfZsNJMlC();
            this.f32103Cixm = zzbjcVarM31411jtfZsNJMlC;
            zzbjdVar.m31408zyhKqkFVOX("native:view_show", zzbjcVarM31411jtfZsNJMlC);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f32131LdHgwGPDjtfZsNJM.f24340hKqkFVOX);
        mo31706XoBRSAaYbLdH("onshow", map);
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public final zzclf m32809MlCixm() {
        return this.f32118OXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final WebView mo32702Cixm() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ */
    public final InterfaceFutureC0647g3 mo32703xm() {
        zzbjx zzbjxVar = this.f32110RSAaY;
        return zzbjxVar == null ? zzhbw.m37807zyhKqkFVOX(null) : zzbjxVar.m31451EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo31725ixm(String str, JSONObject jSONObject) {
        mo31709qkFVOXoBRSAaY(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final synchronized void mo32704EcrQTnpuWeUz() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Destroying WebView!");
        m32818hKqkFVOXo();
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzcls(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í */
    public final boolean mo32705hKqkFVOXoB(final boolean z, final int i) {
        destroy();
        zzbho zzbhoVar = new zzbho() { // from class: com.google.android.gms.internal.ads.zzclv
            @Override // com.google.android.gms.internal.ads.zzbho
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31074zyhKqkFVOX(zzbhv.zzt.zza zzaVar) {
                int i2 = zzclx.f32092Cixm;
                zzbhv.zzbl.zza zzaVarM31260Cixm = zzbhv.zzbl.m31260Cixm();
                boolean zM31268Cixm = zzaVarM31260Cixm.m31268Cixm();
                boolean z2 = z;
                if (zM31268Cixm != z2) {
                    zzaVarM31260Cixm.m31266XoBRSAaYbLdHgw(z2);
                }
                zzaVarM31260Cixm.m31267eUzyhK(i);
                zzaVar.m31326sNJMlCixm((zzbhv.zzbl) zzaVarM31260Cixm.m39587LdHgwGPDjtfZsNJM());
            }
        };
        zzbhp zzbhpVar = this.f32140oBRSAaYbLdHgwGPD;
        zzbhpVar.m31076EcrQTnpuWeUzy(zzbhoVar);
        zzbhpVar.m31078ixm(10003);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥 */
    public final synchronized void mo32706ZsNJMlCixm(boolean z) {
        if (z) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f32128YbLdHgw;
        if (zzmVar != null) {
            zzmVar.m26933yhKqkFVOXoB(z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm mo32707YbLdHgwG() {
        return this.f32096hKqkFVOXoB;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmm
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final synchronized zzcne mo32708YbLdHgw() {
        return this.f32135VOXoBRSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmg, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Activity mo32494puWeUzyhK() {
        return this.f32143hKqkFVOX.m32839EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31707zyhKqkFVOX(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(string);
        sb.append(");");
        String string2 = sb.toString();
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Dispatching AFMA event: ".concat(string2));
        m32812fZsNJMlCixm(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public final void mo32709zyhK() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcmk
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
    public final void mo32797EcrQTnpuWeUzy(boolean z, int i, String str, boolean z2, boolean z3) {
        this.f32118OXoBRSAa.m32753xad4fce11(z, i, str, z2, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzbjc mo32495YbLdHgwGPDjtfZsN() {
        return this.f32094RSAaYbLdHg;
    }

    @Override // com.google.android.gms.internal.ads.zzcmk
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo32798qkFVOXoBRSAaY(boolean z, int i, boolean z2) {
        this.f32118OXoBRSAa.m32733lCixm(z, i, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo32496LdHgwGPDjtfZsNJM(int i) {
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public final synchronized void m32810bLdHgwGPD() {
        try {
            if (this.f32117x6428a58a) {
                setLayerType(0, null);
            }
            this.f32117x6428a58a = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final void m32811Cixm(Boolean bool) {
        synchronized (this) {
            this.f32133ixm = bool;
        }
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32289oBRSAaY(bool);
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final void m32812fZsNJMlCixm(String str) {
        if (m32807sNJMlCixm() == null) {
            m32802EcrQTnpuWeUzy();
        }
        if (m32807sNJMlCixm().booleanValue()) {
            m32817hKqkFVOX(str, null);
        } else {
            m32800GPDjtfZsNJ("javascript:".concat(str));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public final zzflc mo32710MlCixm() {
        return this.f32108VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzcmp
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public final View mo32711ixm() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final synchronized String mo32497zyhKq() {
        zzfki zzfkiVar = this.f32123Cixm;
        if (zzfkiVar == null) {
            return null;
        }
        return zzfkiVar.f39375EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final synchronized void mo32712Cixm(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.f32096hKqkFVOXoB = zzmVar;
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public final /* synthetic */ void m32813vIEcr(String str) {
        super.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final synchronized boolean mo32713AaYbLdHgwGPDjtfZ() {
        return this.f32115SAaYbLdH > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ */
    public final void mo32714HgwGPDjtfZsNJMl(String str, zzbpq zzbpqVar) {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.m32731EcrQTnpuWeUzy(str, zzbpqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public final boolean mo32715sNJMlCixm() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcku, com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final synchronized zzcma mo32498jtfZsNJMlC() {
        return this.f32139tfZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final synchronized zzcja mo32499xm(String str) {
        Map map = this.f32130sNJMlC;
        if (map == null) {
            return null;
        }
        return (zzcja) map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo31709qkFVOXoBRSAaY(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length() + 2);
        sb.append(str);
        sb.append("(");
        sb.append(str2);
        sb.append(");");
        m32812fZsNJMlCixm(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final synchronized int mo32500OXoBRSAaYbL() {
        return this.f32099EcrQTnpuW;
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final /* synthetic */ int m32814Cixm() {
        return this.f32129zyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public final synchronized void mo32716JMlC(int i) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f32128YbLdHgw;
        if (zzmVar != null) {
            zzmVar.m26938xd324ba0f(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ */
    public final synchronized void mo32717oBRSAaYbLdHgwGPDj(boolean z) {
        this.f32138Cixm = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public final synchronized void mo32718Cixm(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.f32128YbLdHgw = zzmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final zzchc mo32501DjtfZsNJ() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public final void mo32502bLdHgwGPDjtfZs(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final Context mo32719VOXoBRSAaYb() {
        return this.f32143hKqkFVOX.m32840ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm mo32720Cixm() {
        return this.f32128YbLdHgw;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final List mo32721jtfZsNJMlC() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public final synchronized void m32815bLdHgwGPDj() {
        try {
            if (!this.f32117x6428a58a) {
                setLayerType(1, null);
            }
            this.f32117x6428a58a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public final synchronized void m32816oBRSAaYbLdHgw() {
        try {
            Map map = this.f32130sNJMlC;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((zzcja) it.next()).mo27935ixm();
                }
            }
            this.f32130sNJMlC = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public final /* synthetic */ zzcms mo32722tfZsNJMlCixm() {
        return this.f32118OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final synchronized void m32817hKqkFVOX(String str, ValueCallback valueCallback) {
        if (!mo32685OXoBRS()) {
            evaluateJavascript(str, null);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ */
    public final synchronized void mo32723VOXoBRSAa(boolean z) {
        try {
            boolean z2 = this.f32136Cixm;
            this.f32136Cixm = z;
            m32801x6321fc81();
            if (z != z2) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29723puWeUzyh)).booleanValue()) {
                    if (!this.f32135VOXoBRSAaYb.m32857qkFVOXoBRSAaY()) {
                    }
                }
                new zzbyg(this, "").m31994jtfZsNJMlC(true != z ? "default" : "expanded");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public final synchronized void m32818hKqkFVOXo() {
        if (this.f32142jtfZsNJMl) {
            return;
        }
        this.f32142jtfZsNJMl = true;
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32282zyhKq();
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final void mo30929fZsNJMl(zzbep zzbepVar) {
        boolean z;
        synchronized (this) {
            z = zzbepVar.f29171fZsNJMl;
            this.f32126YbLdHgwG = z;
        }
        m32804YbLdHgwGPDjtf(z);
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public final /* synthetic */ void m32819qkFVOXoBRS(int i) {
        this.f32129zyhK = i;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g */
    public final void mo32724OXoBRSAaYbLdHg(boolean z) {
        this.f32118OXoBRSAa.m32758qkFVOXoB(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public final synchronized void mo32725oBRSAaYbLdHgwGPD(zzbgd zzbgdVar) {
        this.f32132MlCixm = zzbgdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public final synchronized void mo32726oBRSAaYb(zzeln zzelnVar) {
        this.f32104OXoBRS = zzelnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcku
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public final synchronized zzbgd mo32727jtfZsNJMl() {
        return this.f32132MlCixm;
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final synchronized void m32820gwGPDjtfZ(String str) {
        final String str2 = "about:blank";
        try {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable(str2) { // from class: com.google.android.gms.internal.ads.zzclu

                /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
                public final /* synthetic */ String f32085EcrQTnpuWeUz = "about:blank";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32086hKqkFVOX.m32803gwGPDjtfZsNJ(this.f32085EcrQTnpuWeUz);
                }
            });
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "AdWebViewImpl.loadUrlUnsafe");
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not call loadUrl in destroy(). ", th);
        }
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final /* synthetic */ void m32821ZsNJMlCi(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚 */
    public final void mo32788ixm() {
        zzclf zzclfVar = this.f32118OXoBRSAa;
        if (zzclfVar != null) {
            zzclfVar.mo32788ixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final synchronized void mo32503hKqkFVOX() {
        zzblo zzbloVar = this.f32120Cixm;
        if (zzbloVar != null) {
            zzbloVar.mo31497zyhKqkFVOX();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r10.f32097fZsNJMlCixm != r9) goto L28;
     */
    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m32806fZsNJMlCixm() {
        int iM27003ixm;
        int iM27003ixm2;
        boolean z = false;
        if (this.f32118OXoBRSAa.mo32738fZsNJMl() || this.f32118OXoBRSAa.m32744JMlC()) {
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            DisplayMetrics displayMetrics = this.f32098lCixm;
            int iM27003ixm3 = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics, displayMetrics.widthPixels);
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            int iM27003ixm4 = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics, displayMetrics.heightPixels);
            Activity activityM32839EcrQTnpuWeUzy = this.f32143hKqkFVOX.m32839EcrQTnpuWeUzy();
            if (activityM32839EcrQTnpuWeUzy == null || activityM32839EcrQTnpuWeUzy.getWindow() == null) {
                iM27003ixm = iM27003ixm3;
                iM27003ixm2 = iM27003ixm4;
            } else {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                int[] iArrM27308xm = com.google.android.gms.ads.internal.util.zzs.m27308xm(activityM32839EcrQTnpuWeUzy);
                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                iM27003ixm = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics, iArrM27308xm[0]);
                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                iM27003ixm2 = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics, iArrM27308xm[1]);
            }
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            int rotation = this.f32121HgwGPDjtf.getDefaultDisplay().getRotation();
            if (this.f32141oBRSAaYb == iM27003ixm3 && this.f32105AaYbLdH == iM27003ixm4 && this.f32124xm == iM27003ixm && this.f32127qkFVOXoB == iM27003ixm2) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29820hKqkFVO)).booleanValue()) {
                }
            }
            if (this.f32141oBRSAaYb == iM27003ixm3 && this.f32105AaYbLdH == iM27003ixm4) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29820hKqkFVO)).booleanValue() && this.f32097fZsNJMlCixm != rotation) {
                    z = true;
                }
            } else {
                z = true;
            }
            this.f32141oBRSAaYb = iM27003ixm3;
            this.f32105AaYbLdH = iM27003ixm4;
            this.f32124xm = iM27003ixm;
            this.f32127qkFVOXoB = iM27003ixm2;
            this.f32097fZsNJMlCixm = rotation;
            new zzbyg(this, pMSxj.Cyzj).m31995qkFVOXoBRSAaY(iM27003ixm3, iM27003ixm4, iM27003ixm, iM27003ixm2, displayMetrics.density, rotation);
            return z;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzchn
    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á */
    public final void mo32489xad4fce11(boolean z, long j) {
        HashMap map = new HashMap(2);
        map.put("success", true != z ? OinyKsWeRKQE.aYMZiygPtQudL : "1");
        map.put("duration", Long.toString(j));
        mo31706XoBRSAaYbLdH("onCacheAccessComplete", map);
    }
}
