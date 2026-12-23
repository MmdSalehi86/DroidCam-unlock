package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public static boolean f3723MlCixm;

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public int f3724GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public float f3725vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public DesignTool f3726yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public HashMap f3727RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public StopLogic f3728yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public int f3729sNJMl;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean f3730GPDjtfZsNJ;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public float f3731hKqkFVOXoB;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public StateCache f3732lCixm;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public float f3733fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f3734EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f3735;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public float f3736x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public CopyOnWriteArrayList f3737lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public int f3738LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean f3739Cixm;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public int f3740xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public TransitionState f3741xa7fb02d5;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public float f3742kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f3743AaYbLdH;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public float f3744fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public ArrayList f3745JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public MotionScene f3746LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public boolean f3747puWeUzyh;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public int f3748NJMlC;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public ArrayList f3749tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public long f3750kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public int f3751vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f3752SAaYbLdH;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public int f3753npuWeUzy;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public int f3754TnpuWeUzyhK;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public Model f3755fZsNJMlCixm;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public float f3756hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean f3757XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public Runnable f3758xad4fce11;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public boolean f3759zyhKq;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public int[] f3760xb182ba07;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public ArrayList f3761sNJMlCixm;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public int f3762RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f3763Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public DevModeDraw f3764HgwGPDjtf;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public TransitionListener f3765xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean f3766qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public boolean f3767hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public int f3768ZsNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Interpolator f3769YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public float f3770qkFVOXoB;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public long f3771EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f3772zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public long f3773EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public float f3774npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public ArrayList f3775qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f3776sNJMlC;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public Matrix f3777Cixm;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public View f3778fZsNJMlCixm;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f3779MlCixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public int f3780Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public int f3781;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public int f3782HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public int f3783sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public KeyCache f3784sNJMlCi;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public float f3785JMlC;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public boolean f3786oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public DecelerateInterpolator f3787Cixm;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public float f3788DjtfZsNJ;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public int f3789bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public HashMap f3790bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Interpolator f3791tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public RectF f3792hKqkFVOX;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public int f3793VOXoBRSAa;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public int f3794fZsNJMl;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public boolean f3795OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean f3796oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f3797oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public long f3798jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public float f3799x9b5a29ab;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public Rect f3800ixm;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ MotionLayout f3801hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            this.f3801hKqkFVOX.f3732lCixm.m3106zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ MotionLayout f3802hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            this.f3802hKqkFVOX.f3767hKqkFVOXoB = false;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3806zyhKqkFVOX;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f3806zyhKqkFVOX = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3806zyhKqkFVOX[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3806zyhKqkFVOX[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3806zyhKqkFVOX[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class DecelerateInterpolator extends MotionInterpolator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f3807EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ MotionLayout f3808RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f3809ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f3810zyhKqkFVOX;

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.f3810zyhKqkFVOX;
            if (f4 > 0.0f) {
                float f5 = this.f3809ixm;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                this.f3808RSAaYb.f3725vIEcrQTnpuWeU = f4 - (f5 * f);
                f2 = (f4 * f) - (((f5 * f) * f) / 2.0f);
                f3 = this.f3807EcrQTnpuWeUzy;
            } else {
                float f6 = this.f3809ixm;
                if ((-f4) / f6 < f) {
                    f = (-f4) / f6;
                }
                this.f3808RSAaYb.f3725vIEcrQTnpuWeU = (f6 * f) + f4;
                f2 = (f4 * f) + (((f6 * f) * f) / 2.0f);
                f3 = this.f3807EcrQTnpuWeUzy;
            }
            return f2 + f3;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3074EcrQTnpuWeUzy(float f, float f2, float f3) {
            this.f3810zyhKqkFVOX = f;
            this.f3807EcrQTnpuWeUzy = f2;
            this.f3809ixm = f3;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public float mo2904zyhKqkFVOX() {
            return this.f3808RSAaYb.f3725vIEcrQTnpuWeU;
        }
    }

    public class DevModeDraw {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int[] f3811EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Path f3813RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float[] f3814fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public DashPathEffect f3815EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Paint f3816lCixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f3821ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float[] f3822ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Paint f3823puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float[] f3824zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Paint f3827jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Paint f3828qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f3830zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Paint f3831oBRSAaY;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int f3825YbLdHgwGPDjtfZsN = -21965;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final int f3812DjtfZs = -2067046;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final int f3820qkFVOXoB = -13391360;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final int f3826zyhKq = 1996488704;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final int f3819RSAaYbLdHgwGP = 10;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Rect f3829OXoBRSAaYbL = new Rect();

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean f3818DjtfZsNJMl = false;

        public DevModeDraw() {
            this.f3821ixm = 1;
            Paint paint = new Paint();
            this.f3831oBRSAaY = paint;
            paint.setAntiAlias(true);
            this.f3831oBRSAaY.setColor(-21965);
            this.f3831oBRSAaY.setStrokeWidth(2.0f);
            Paint paint2 = this.f3831oBRSAaY;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f3827jtfZsNJMlC = paint3;
            paint3.setAntiAlias(true);
            this.f3827jtfZsNJMlC.setColor(-2067046);
            this.f3827jtfZsNJMlC.setStrokeWidth(2.0f);
            this.f3827jtfZsNJMlC.setStyle(style);
            Paint paint4 = new Paint();
            this.f3828qkFVOXoBRSAaY = paint4;
            paint4.setAntiAlias(true);
            this.f3828qkFVOXoBRSAaY.setColor(-13391360);
            this.f3828qkFVOXoBRSAaY.setStrokeWidth(2.0f);
            this.f3828qkFVOXoBRSAaY.setStyle(style);
            Paint paint5 = new Paint();
            this.f3823puWeUzyhK = paint5;
            paint5.setAntiAlias(true);
            this.f3823puWeUzyhK.setColor(-13391360);
            this.f3823puWeUzyhK.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f3814fZsNJMl = new float[8];
            Paint paint6 = new Paint();
            this.f3816lCixm = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f3815EcrQTnpuWeU = dashPathEffect;
            this.f3828qkFVOXoBRSAaY.setPathEffect(dashPathEffect);
            this.f3822ixm = new float[100];
            this.f3811EcrQTnpuWeUzy = new int[50];
            if (this.f3818DjtfZsNJMl) {
                this.f3831oBRSAaY.setStrokeWidth(8.0f);
                this.f3816lCixm.setStrokeWidth(8.0f);
                this.f3827jtfZsNJMlC.setStrokeWidth(8.0f);
                this.f3821ixm = 4;
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3075EcrQTnpuWeUzy(Canvas canvas, int i, int i2, MotionController motionController) {
            if (i == 4) {
                m3077RSAaYb(canvas);
            }
            if (i == 2) {
                m3085qkFVOXoBRSAaY(canvas);
            }
            if (i == 3) {
                m3086oBRSAaY(canvas);
            }
            m3080ixm(canvas);
            m3083YbLdHgwGPDjtfZsN(canvas, i, i2, motionController);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m3076DjtfZs(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f3829OXoBRSAaYbL);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m3077RSAaYb(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.f3830zyhKqkFVOX; i++) {
                int i2 = this.f3811EcrQTnpuWeUzy[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                m3085qkFVOXoBRSAaY(canvas);
            }
            if (z2) {
                m3086oBRSAaY(canvas);
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m3078fZsNJMl(Canvas canvas, MotionController motionController) {
            this.f3813RSAaYb.reset();
            for (int i = 0; i <= 50; i++) {
                motionController.m2996oBRSAaY(i / 50, this.f3814fZsNJMl, 0);
                Path path = this.f3813RSAaYb;
                float[] fArr = this.f3814fZsNJMl;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f3813RSAaYb;
                float[] fArr2 = this.f3814fZsNJMl;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f3813RSAaYb;
                float[] fArr3 = this.f3814fZsNJMl;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f3813RSAaYb;
                float[] fArr4 = this.f3814fZsNJMl;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f3813RSAaYb.close();
            }
            this.f3831oBRSAaY.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f3813RSAaYb, this.f3831oBRSAaY);
            canvas.translate(-2.0f, -2.0f);
            this.f3831oBRSAaY.setColor(-65536);
            canvas.drawPath(this.f3813RSAaYb, this.f3831oBRSAaY);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m3079lCixm(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) (((double) (((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i))) + 0.5d)) / 100.0f);
            m3076DjtfZs(str, this.f3823puWeUzyhK);
            canvas.drawText(str, ((f / 2.0f) - (this.f3829OXoBRSAaYbL.width() / 2)) + 0.0f, f2 - 20.0f, this.f3823puWeUzyhK);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.f3828qkFVOXoBRSAaY);
            String str2 = "" + (((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2))) + 0.5d)) / 100.0f);
            m3076DjtfZs(str2, this.f3823puWeUzyhK);
            canvas.drawText(str2, 5.0f + f, 0.0f - ((f2 / 2.0f) - (this.f3829OXoBRSAaYbL.height() / 2)), this.f3823puWeUzyhK);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.f3828qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m3080ixm(Canvas canvas) {
            canvas.drawLines(this.f3824zyhKqkFVOX, this.f3831oBRSAaY);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m3081puWeUzyhK(Canvas canvas, float f, float f2) {
            float[] fArr = this.f3824zyhKqkFVOX;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (fHypot * fHypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m3076DjtfZs(str, this.f3823puWeUzyhK);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f3829OXoBRSAaYbL.width() / 2), -20.0f, this.f3823puWeUzyhK);
            canvas.drawLine(f, f2, f10, f11, this.f3828qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3082zyhKqkFVOX(Canvas canvas, HashMap map, int i, int i2) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f3779MlCixm) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f3823puWeUzyhK);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f3831oBRSAaY);
            }
            for (MotionController motionController : map.values()) {
                int iM2980qkFVOXoB = motionController.m2980qkFVOXoB();
                if (i2 > 0 && iM2980qkFVOXoB == 0) {
                    iM2980qkFVOXoB = 1;
                }
                if (iM2980qkFVOXoB != 0) {
                    this.f3830zyhKqkFVOX = motionController.m2983ixm(this.f3822ixm, this.f3811EcrQTnpuWeUzy);
                    if (iM2980qkFVOXoB >= 1) {
                        int i3 = i / 16;
                        float[] fArr = this.f3824zyhKqkFVOX;
                        if (fArr == null || fArr.length != i3 * 2) {
                            this.f3824zyhKqkFVOX = new float[i3 * 2];
                            this.f3813RSAaYb = new Path();
                        }
                        int i4 = this.f3821ixm;
                        canvas.translate(i4, i4);
                        this.f3831oBRSAaY.setColor(1996488704);
                        this.f3816lCixm.setColor(1996488704);
                        this.f3827jtfZsNJMlC.setColor(1996488704);
                        this.f3828qkFVOXoBRSAaY.setColor(1996488704);
                        motionController.m2968RSAaYb(this.f3824zyhKqkFVOX, i3);
                        m3075EcrQTnpuWeUzy(canvas, iM2980qkFVOXoB, this.f3830zyhKqkFVOX, motionController);
                        this.f3831oBRSAaY.setColor(-21965);
                        this.f3827jtfZsNJMlC.setColor(-2067046);
                        this.f3816lCixm.setColor(-2067046);
                        this.f3828qkFVOXoBRSAaY.setColor(-13391360);
                        int i5 = this.f3821ixm;
                        canvas.translate(-i5, -i5);
                        m3075EcrQTnpuWeUzy(canvas, iM2980qkFVOXoB, this.f3830zyhKqkFVOX, motionController);
                        if (iM2980qkFVOXoB == 5) {
                            m3078fZsNJMl(canvas, motionController);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m3083YbLdHgwGPDjtfZsN(Canvas canvas, int i, int i2, MotionController motionController) {
            int width;
            int height;
            View view = motionController.f3681EcrQTnpuWeUzy;
            if (view != null) {
                width = view.getWidth();
                height = motionController.f3681EcrQTnpuWeUzy.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i3 = 1; i3 < i2 - 1; i3++) {
                if (i != 4 || this.f3811EcrQTnpuWeUzy[i3 - 1] != 0) {
                    float[] fArr = this.f3822ixm;
                    int i4 = i3 * 2;
                    float f = fArr[i4];
                    float f2 = fArr[i4 + 1];
                    this.f3813RSAaYb.reset();
                    this.f3813RSAaYb.moveTo(f, f2 + 10.0f);
                    this.f3813RSAaYb.lineTo(f + 10.0f, f2);
                    this.f3813RSAaYb.lineTo(f, f2 - 10.0f);
                    this.f3813RSAaYb.lineTo(f - 10.0f, f2);
                    this.f3813RSAaYb.close();
                    int i5 = i3 - 1;
                    motionController.m2995zyhKqkFVOX(i5);
                    if (i == 4) {
                        int i6 = this.f3811EcrQTnpuWeUzy[i5];
                        if (i6 == 1) {
                            m3081puWeUzyhK(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i6 == 0) {
                            m3084jtfZsNJMlC(canvas, f - 0.0f, f2 - 0.0f);
                        } else if (i6 == 2) {
                            m3079lCixm(canvas, f - 0.0f, f2 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f3813RSAaYb, this.f3816lCixm);
                    }
                    if (i == 2) {
                        m3081puWeUzyhK(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 3) {
                        m3084jtfZsNJMlC(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        m3079lCixm(canvas, f - 0.0f, f2 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f3813RSAaYb, this.f3816lCixm);
                }
            }
            float[] fArr2 = this.f3824zyhKqkFVOX;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f3827jtfZsNJMlC);
                float[] fArr3 = this.f3824zyhKqkFVOX;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f3827jtfZsNJMlC);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m3084jtfZsNJMlC(Canvas canvas, float f, float f2) {
            float[] fArr = this.f3824zyhKqkFVOX;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
            m3076DjtfZs(str, this.f3823puWeUzyhK);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f3829OXoBRSAaYbL.width() / 2)) + fMin, f2 - 20.0f, this.f3823puWeUzyhK);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.f3828qkFVOXoBRSAaY);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
            m3076DjtfZs(str2, this.f3823puWeUzyhK);
            canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f3829OXoBRSAaYbL.height() / 2)), this.f3823puWeUzyhK);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.f3828qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m3085qkFVOXoBRSAaY(Canvas canvas) {
            float[] fArr = this.f3824zyhKqkFVOX;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f3828qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m3086oBRSAaY(Canvas canvas) {
            float[] fArr = this.f3824zyhKqkFVOX;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.f3828qkFVOXoBRSAaY);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.f3828qkFVOXoBRSAaY);
        }
    }

    public class Model {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ConstraintWidgetContainer f3832EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ConstraintSet f3833RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ConstraintSet f3834ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ConstraintWidgetContainer f3835zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f3836jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ MotionLayout f3837qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f3838oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m3087EcrQTnpuWeUzy(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ConstraintWidget helperWidget;
            ArrayList arrayListM2793VOXoBRSAa = constraintWidgetContainer.m2793VOXoBRSAa();
            HashMap map = new HashMap();
            map.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.m2793VOXoBRSAa().clear();
            constraintWidgetContainer2.mo2520qkFVOXoB(constraintWidgetContainer, map);
            int size = arrayListM2793VOXoBRSAa.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM2793VOXoBRSAa.get(i2);
                i2++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                if (constraintWidget instanceof Barrier) {
                    helperWidget = new Barrier();
                } else if (constraintWidget instanceof Guideline) {
                    helperWidget = new Guideline();
                } else if (constraintWidget instanceof Flow) {
                    helperWidget = new Flow();
                } else {
                    helperWidget = constraintWidget instanceof Helper ? new HelperWidget() : new ConstraintWidget();
                }
                constraintWidgetContainer2.m2790EcrQTnpuWeUzy(helperWidget);
                map.put(constraintWidget, helperWidget);
            }
            int size2 = arrayListM2793VOXoBRSAa.size();
            while (i < size2) {
                Object obj2 = arrayListM2793VOXoBRSAa.get(i);
                i++;
                ConstraintWidget constraintWidget2 = (ConstraintWidget) obj2;
                ((ConstraintWidget) map.get(constraintWidget2)).mo2520qkFVOXoB(constraintWidget2, map);
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m3088RSAaYb(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.f3834ixm = constraintSet;
            this.f3833RSAaYb = constraintSet2;
            this.f3835zyhKqkFVOX = new ConstraintWidgetContainer();
            this.f3832EcrQTnpuWeUzy = new ConstraintWidgetContainer();
            this.f3835zyhKqkFVOX.m2664GPDjtfZsN(this.f3837qkFVOXoBRSAaY.f4160VOXoBRSAa.m2693gwGPDjtfZ());
            this.f3832EcrQTnpuWeUzy.m2664GPDjtfZsN(this.f3837qkFVOXoBRSAaY.f4160VOXoBRSAa.m2693gwGPDjtfZ());
            this.f3835zyhKqkFVOX.m2791xa7fb02d5();
            this.f3832EcrQTnpuWeUzy.m2791xa7fb02d5();
            m3087EcrQTnpuWeUzy(this.f3837qkFVOXoBRSAaY.f4160VOXoBRSAa, this.f3835zyhKqkFVOX);
            m3087EcrQTnpuWeUzy(this.f3837qkFVOXoBRSAaY.f4160VOXoBRSAa, this.f3832EcrQTnpuWeUzy);
            if (this.f3837qkFVOXoBRSAaY.f3731hKqkFVOXoB > 0.5d) {
                if (constraintSet != null) {
                    m3089lCixm(this.f3835zyhKqkFVOX, constraintSet);
                }
                m3089lCixm(this.f3832EcrQTnpuWeUzy, constraintSet2);
            } else {
                m3089lCixm(this.f3832EcrQTnpuWeUzy, constraintSet2);
                if (constraintSet != null) {
                    m3089lCixm(this.f3835zyhKqkFVOX, constraintSet);
                }
            }
            this.f3835zyhKqkFVOX.m2680xd142c30e(this.f3837qkFVOXoBRSAaY.m3314OXoBRSAaYbL());
            this.f3835zyhKqkFVOX.m2674Cixm();
            this.f3832EcrQTnpuWeUzy.m2680xd142c30e(this.f3837qkFVOXoBRSAaY.m3314OXoBRSAaYbL());
            this.f3832EcrQTnpuWeUzy.m2674Cixm();
            ViewGroup.LayoutParams layoutParams = this.f3837qkFVOXoBRSAaY.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f3835zyhKqkFVOX;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    constraintWidgetContainer2.m2630qkFVOXoBRSAaY(dimensionBehaviour);
                    this.f3832EcrQTnpuWeUzy.m2630qkFVOXoBRSAaY(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    ConstraintWidgetContainer constraintWidgetContainer3 = this.f3835zyhKqkFVOX;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    constraintWidgetContainer3.m2643sNJMlCi(dimensionBehaviour2);
                    this.f3832EcrQTnpuWeUzy.m2643sNJMlCi(dimensionBehaviour2);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m3089lCixm(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            int i = 0;
            sparseArray.put(0, constraintWidgetContainer);
            sparseArray.put(this.f3837qkFVOXoBRSAaY.getId(), constraintWidgetContainer);
            if (constraintSet != null && constraintSet.f4285ixm != 0) {
                MotionLayout motionLayout = this.f3837qkFVOXoBRSAaY;
                motionLayout.m3312xm(this.f3832EcrQTnpuWeUzy, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(this.f3837qkFVOXoBRSAaY.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3837qkFVOXoBRSAaY.getWidth(), 1073741824));
            }
            ArrayList arrayListM2793VOXoBRSAa = constraintWidgetContainer.m2793VOXoBRSAa();
            int size = arrayListM2793VOXoBRSAa.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM2793VOXoBRSAa.get(i2);
                i2++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                sparseArray.put(((View) constraintWidget.m2617ixm()).getId(), constraintWidget);
            }
            ArrayList arrayListM2793VOXoBRSAa2 = constraintWidgetContainer.m2793VOXoBRSAa();
            int size2 = arrayListM2793VOXoBRSAa2.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM2793VOXoBRSAa2.get(i3);
                View view = (View) constraintWidget2.m2617ixm();
                constraintSet.m3345DjtfZs(view.getId(), layoutParams);
                constraintWidget2.m2607xb182ba07(constraintSet.m3360EcrQTnpuWeUz(view.getId()));
                constraintWidget2.m2625EcrQTnpuWeUzyhK(constraintSet.m3365xm(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.m3346fZsNJMl((ConstraintHelper) view, constraintWidget2, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).m3289sNJMlCixm();
                    }
                }
                layoutParams.resolveLayoutDirection(this.f3837qkFVOXoBRSAaY.getLayoutDirection());
                this.f3837qkFVOXoBRSAaY.m3301RSAaYb(false, view, constraintWidget2, layoutParams, sparseArray);
                if (constraintSet.m3369hKqkFVOX(view.getId()) == 1) {
                    constraintWidget2.m2602xad4fce11(view.getVisibility());
                } else {
                    constraintWidget2.m2602xad4fce11(constraintSet.m3364AaYbLdHgwGPDjtfZ(view.getId()));
                }
                i3 = i4;
            }
            ArrayList arrayListM2793VOXoBRSAa3 = constraintWidgetContainer.m2793VOXoBRSAa();
            int size3 = arrayListM2793VOXoBRSAa3.size();
            while (i < size3) {
                Object obj2 = arrayListM2793VOXoBRSAa3.get(i);
                i++;
                ConstraintWidget constraintWidget3 = (ConstraintWidget) obj2;
                if (constraintWidget3 instanceof VirtualLayout) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.m2617ixm();
                    Helper helper = (Helper) constraintWidget3;
                    constraintHelper.m3288lCixm(constraintWidgetContainer, helper, sparseArray);
                    ((VirtualLayout) helper).m2771xa7fb02d5();
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ConstraintWidget m3090ixm(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.m2617ixm() == view) {
                return constraintWidgetContainer;
            }
            ArrayList arrayListM2793VOXoBRSAa = constraintWidgetContainer.m2793VOXoBRSAa();
            int size = arrayListM2793VOXoBRSAa.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i);
                if (constraintWidget.m2617ixm() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m3091puWeUzyhK(int i, int i2) {
            this.f3838oBRSAaY = i;
            this.f3836jtfZsNJMlC = i2;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00df  */
        /* JADX WARN: Code duplicated, block: B:26:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:29:0x0105  */
        /* JADX WARN: Code duplicated, block: B:40:0x0133 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x0133 A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x0105, please report this as an issue */
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3092zyhKqkFVOX() {
            String str;
            ConstraintWidget constraintWidgetM3090ixm;
            int childCount = this.f3837qkFVOXoBRSAaY.getChildCount();
            this.f3837qkFVOXoBRSAaY.f3727RSAaYbLdHg.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f3837qkFVOXoBRSAaY.getChildAt(i);
                MotionController motionController = new MotionController(childAt);
                int id = childAt.getId();
                iArr[i] = id;
                sparseArray.put(id, motionController);
                this.f3837qkFVOXoBRSAaY.f3727RSAaYbLdHg.put(childAt, motionController);
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = this.f3837qkFVOXoBRSAaY.getChildAt(i2);
                MotionController motionController2 = (MotionController) this.f3837qkFVOXoBRSAaY.f3727RSAaYbLdHg.get(childAt2);
                if (motionController2 != null) {
                    if (this.f3834ixm != null) {
                        ConstraintWidget constraintWidgetM3090ixm2 = m3090ixm(this.f3835zyhKqkFVOX, childAt2);
                        if (constraintWidgetM3090ixm2 != null) {
                            motionController2.m2974zyhKqkFVO(this.f3837qkFVOXoBRSAaY.m3064Cixm(constraintWidgetM3090ixm2), this.f3834ixm, this.f3837qkFVOXoBRSAaY.getWidth(), this.f3837qkFVOXoBRSAaY.getHeight());
                        } else if (this.f3837qkFVOXoBRSAaY.f3776sNJMlC != 0) {
                            Log.e("MotionLayout", Debug.m2921EcrQTnpuWeUzy() + "no widget for  " + Debug.m2922RSAaYb(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    } else {
                        if (this.f3837qkFVOXoBRSAaY.f3767hKqkFVOXoB) {
                            ViewState viewState = (ViewState) this.f3837qkFVOXoBRSAaY.f3790bLdHgwGPDjt.get(childAt2);
                            MotionLayout motionLayout = this.f3837qkFVOXoBRSAaY;
                            str = "MotionLayout";
                            motionController2.m2967lCixm(viewState, childAt2, motionLayout.f3740xb6ca75cb, motionLayout.f3753npuWeUzy, this.f3837qkFVOXoBRSAaY.f3768ZsNJMlCixm);
                        }
                        if (this.f3833RSAaYb == null) {
                            constraintWidgetM3090ixm = m3090ixm(this.f3832EcrQTnpuWeUzy, childAt2);
                            if (constraintWidgetM3090ixm != null) {
                                motionController2.m2973RSAaY(this.f3837qkFVOXoBRSAaY.m3064Cixm(constraintWidgetM3090ixm), this.f3833RSAaYb, this.f3837qkFVOXoBRSAaY.getWidth(), this.f3837qkFVOXoBRSAaY.getHeight());
                            } else if (this.f3837qkFVOXoBRSAaY.f3776sNJMlC != 0) {
                                Log.e(str, Debug.m2921EcrQTnpuWeUzy() + "no widget for  " + Debug.m2922RSAaYb(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    }
                    str = "MotionLayout";
                    if (this.f3833RSAaYb == null) {
                        constraintWidgetM3090ixm = m3090ixm(this.f3832EcrQTnpuWeUzy, childAt2);
                        if (constraintWidgetM3090ixm != null) {
                            motionController2.m2973RSAaY(this.f3837qkFVOXoBRSAaY.m3064Cixm(constraintWidgetM3090ixm), this.f3833RSAaYb, this.f3837qkFVOXoBRSAaY.getWidth(), this.f3837qkFVOXoBRSAaY.getHeight());
                        } else if (this.f3837qkFVOXoBRSAaY.f3776sNJMlC != 0) {
                            Log.e(str, Debug.m2921EcrQTnpuWeUzy() + "no widget for  " + Debug.m2922RSAaYb(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                MotionController motionController3 = (MotionController) sparseArray.get(iArr[i3]);
                int iM2985puWeUzyhK = motionController3.m2985puWeUzyhK();
                if (iM2985puWeUzyhK != -1) {
                    motionController3.m2981Cixm((MotionController) sparseArray.get(iM2985puWeUzyhK));
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m3093jtfZsNJMlC(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = this.f3837qkFVOXoBRSAaY;
            motionLayout.f3748NJMlC = mode;
            motionLayout.f3783sNJMlCixm = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = this.f3837qkFVOXoBRSAaY;
            if (motionLayout2.f3763Cixm == motionLayout2.getStartState()) {
                MotionLayout motionLayout3 = this.f3837qkFVOXoBRSAaY;
                ConstraintWidgetContainer constraintWidgetContainer = this.f3832EcrQTnpuWeUzy;
                ConstraintSet constraintSet = this.f3833RSAaYb;
                motionLayout3.m3312xm(constraintWidgetContainer, optimizationLevel, (constraintSet == null || constraintSet.f4285ixm == 0) ? i : i2, (constraintSet == null || constraintSet.f4285ixm == 0) ? i2 : i);
                ConstraintSet constraintSet2 = this.f3834ixm;
                if (constraintSet2 != null) {
                    MotionLayout motionLayout4 = this.f3837qkFVOXoBRSAaY;
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f3835zyhKqkFVOX;
                    int i3 = constraintSet2.f4285ixm;
                    motionLayout4.m3312xm(constraintWidgetContainer2, optimizationLevel, i3 == 0 ? i : i2, i3 == 0 ? i2 : i);
                }
            } else {
                ConstraintSet constraintSet3 = this.f3834ixm;
                if (constraintSet3 != null) {
                    MotionLayout motionLayout5 = this.f3837qkFVOXoBRSAaY;
                    ConstraintWidgetContainer constraintWidgetContainer3 = this.f3835zyhKqkFVOX;
                    int i4 = constraintSet3.f4285ixm;
                    motionLayout5.m3312xm(constraintWidgetContainer3, optimizationLevel, i4 == 0 ? i : i2, i4 == 0 ? i2 : i);
                }
                MotionLayout motionLayout6 = this.f3837qkFVOXoBRSAaY;
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f3832EcrQTnpuWeUzy;
                ConstraintSet constraintSet4 = this.f3833RSAaYb;
                motionLayout6.m3312xm(constraintWidgetContainer4, optimizationLevel, (constraintSet4 == null || constraintSet4.f4285ixm == 0) ? i : i2, (constraintSet4 == null || constraintSet4.f4285ixm == 0) ? i2 : i);
            }
            if (!(this.f3837qkFVOXoBRSAaY.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                MotionLayout motionLayout7 = this.f3837qkFVOXoBRSAaY;
                motionLayout7.f3748NJMlC = mode;
                motionLayout7.f3783sNJMlCixm = mode2;
                if (motionLayout7.f3763Cixm == motionLayout7.getStartState()) {
                    MotionLayout motionLayout8 = this.f3837qkFVOXoBRSAaY;
                    ConstraintWidgetContainer constraintWidgetContainer5 = this.f3832EcrQTnpuWeUzy;
                    int i5 = this.f3833RSAaYb.f4285ixm;
                    motionLayout8.m3312xm(constraintWidgetContainer5, optimizationLevel, i5 == 0 ? i : i2, i5 == 0 ? i2 : i);
                    ConstraintSet constraintSet5 = this.f3834ixm;
                    if (constraintSet5 != null) {
                        MotionLayout motionLayout9 = this.f3837qkFVOXoBRSAaY;
                        ConstraintWidgetContainer constraintWidgetContainer6 = this.f3835zyhKqkFVOX;
                        int i6 = constraintSet5.f4285ixm;
                        motionLayout9.m3312xm(constraintWidgetContainer6, optimizationLevel, i6 == 0 ? i : i2, i6 == 0 ? i2 : i);
                    }
                } else {
                    ConstraintSet constraintSet6 = this.f3834ixm;
                    if (constraintSet6 != null) {
                        MotionLayout motionLayout10 = this.f3837qkFVOXoBRSAaY;
                        ConstraintWidgetContainer constraintWidgetContainer7 = this.f3835zyhKqkFVOX;
                        int i7 = constraintSet6.f4285ixm;
                        motionLayout10.m3312xm(constraintWidgetContainer7, optimizationLevel, i7 == 0 ? i : i2, i7 == 0 ? i2 : i);
                    }
                    MotionLayout motionLayout11 = this.f3837qkFVOXoBRSAaY;
                    ConstraintWidgetContainer constraintWidgetContainer8 = this.f3832EcrQTnpuWeUzy;
                    int i8 = this.f3833RSAaYb.f4285ixm;
                    motionLayout11.m3312xm(constraintWidgetContainer8, optimizationLevel, i8 == 0 ? i : i2, i8 == 0 ? i2 : i);
                }
                this.f3837qkFVOXoBRSAaY.f3762RSAaYbLdHgwGPDjt = this.f3835zyhKqkFVOX.m2606x6428a58a();
                this.f3837qkFVOXoBRSAaY.f3781 = this.f3835zyhKqkFVOX.m2662hKqkFVOX();
                this.f3837qkFVOXoBRSAaY.f3724GPDjtfZsNJMl = this.f3832EcrQTnpuWeUzy.m2606x6428a58a();
                this.f3837qkFVOXoBRSAaY.f3729sNJMl = this.f3832EcrQTnpuWeUzy.m2662hKqkFVOX();
                MotionLayout motionLayout12 = this.f3837qkFVOXoBRSAaY;
                motionLayout12.f3766qkFVOXoBRSAaY = (motionLayout12.f3762RSAaYbLdHgwGPDjt == motionLayout12.f3724GPDjtfZsNJMl && motionLayout12.f3781 == motionLayout12.f3729sNJMl) ? false : true;
            }
            MotionLayout motionLayout13 = this.f3837qkFVOXoBRSAaY;
            int i9 = motionLayout13.f3762RSAaYbLdHgwGPDjt;
            int i10 = motionLayout13.f3781;
            int i11 = motionLayout13.f3748NJMlC;
            if (i11 == Integer.MIN_VALUE || i11 == 0) {
                i9 = (int) (i9 + (motionLayout13.f3788DjtfZsNJ * (motionLayout13.f3724GPDjtfZsNJMl - i9)));
            }
            int i12 = i9;
            int i13 = motionLayout13.f3783sNJMlCixm;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                i10 = (int) (i10 + (motionLayout13.f3788DjtfZsNJ * (motionLayout13.f3729sNJMl - i10)));
            }
            this.f3837qkFVOXoBRSAaY.m3305lCixm(i, i2, i12, i10, this.f3835zyhKqkFVOX.m2678EcrQTnpuWeU() || this.f3832EcrQTnpuWeUzy.m2678EcrQTnpuWeU(), this.f3835zyhKqkFVOX.m2691hKqkFVOXo() || this.f3832EcrQTnpuWeUzy.m2691hKqkFVOXo());
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m3094qkFVOXoBRSAaY() {
            m3093jtfZsNJMlC(this.f3837qkFVOXoBRSAaY.f3752SAaYbLdH, this.f3837qkFVOXoBRSAaY.f3772zyhK);
            this.f3837qkFVOXoBRSAaY.m3065HgwGPDjtfZsNJMl();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m3095oBRSAaY(int i, int i2) {
            return (i == this.f3838oBRSAaY && i2 == this.f3836jtfZsNJMlC) ? false : true;
        }
    }

    public interface MotionTracker {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo3096EcrQTnpuWeUzy(MotionEvent motionEvent);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        float mo3097RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        float mo3098ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo3099zyhKqkFVOX();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        void mo3100oBRSAaY(int i);
    }

    public static class MyTracker implements MotionTracker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static MyTracker f3839EcrQTnpuWeUzy = new MyTracker();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public VelocityTracker f3840zyhKqkFVOX;

        private MyTracker() {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static MyTracker m3101jtfZsNJMlC() {
            f3839EcrQTnpuWeUzy.f3840zyhKqkFVOX = VelocityTracker.obtain();
            return f3839EcrQTnpuWeUzy;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3096EcrQTnpuWeUzy(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f3840zyhKqkFVOX;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public float mo3097RSAaYb() {
            VelocityTracker velocityTracker = this.f3840zyhKqkFVOX;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public float mo3098ixm() {
            VelocityTracker velocityTracker = this.f3840zyhKqkFVOX;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo3099zyhKqkFVOX() {
            VelocityTracker velocityTracker = this.f3840zyhKqkFVOX;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3840zyhKqkFVOX = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo3100oBRSAaY(int i) {
            VelocityTracker velocityTracker = this.f3840zyhKqkFVOX;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }
    }

    public class StateCache {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f3846zyhKqkFVOX = Float.NaN;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f3841EcrQTnpuWeUzy = Float.NaN;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f3844ixm = -1;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f3842RSAaYb = -1;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final String f3849oBRSAaY = "motion.progress";

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String f3847jtfZsNJMlC = "motion.velocity";

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final String f3848qkFVOXoBRSAaY = "motion.StartState";

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final String f3845puWeUzyhK = "motion.EndState";

        public StateCache() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Bundle m3102EcrQTnpuWeUzy() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f3846zyhKqkFVOX);
            bundle.putFloat("motion.velocity", this.f3841EcrQTnpuWeUzy);
            bundle.putInt("motion.StartState", this.f3844ixm);
            bundle.putInt("motion.EndState", this.f3842RSAaYb);
            return bundle;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m3103RSAaYb(int i) {
            this.f3842RSAaYb = i;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m3104ixm() {
            this.f3842RSAaYb = MotionLayout.this.f3779MlCixm;
            this.f3844ixm = MotionLayout.this.f3735;
            this.f3841EcrQTnpuWeUzy = MotionLayout.this.getVelocity();
            this.f3846zyhKqkFVOX = MotionLayout.this.getProgress();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m3105puWeUzyhK(float f) {
            this.f3841EcrQTnpuWeUzy = f;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3106zyhKqkFVOX() {
            int i = this.f3844ixm;
            if (i != -1 || this.f3842RSAaYb != -1) {
                if (i == -1) {
                    MotionLayout.this.m3073x9b5a29ab(this.f3842RSAaYb);
                } else {
                    int i2 = this.f3842RSAaYb;
                    if (i2 == -1) {
                        MotionLayout.this.m3068bLdHgwGPDjtfZs(i, -1, -1);
                    } else {
                        MotionLayout.this.m3044LdHgwGPDj(i, i2);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f3841EcrQTnpuWeUzy)) {
                if (Float.isNaN(this.f3846zyhKqkFVOX)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f3846zyhKqkFVOX);
            } else {
                MotionLayout.this.m3036yhKqkFVOX(this.f3846zyhKqkFVOX, this.f3841EcrQTnpuWeUzy);
                this.f3846zyhKqkFVOX = Float.NaN;
                this.f3841EcrQTnpuWeUzy = Float.NaN;
                this.f3844ixm = -1;
                this.f3842RSAaYb = -1;
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m3107jtfZsNJMlC(int i) {
            this.f3844ixm = i;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m3108qkFVOXoBRSAaY(Bundle bundle) {
            this.f3846zyhKqkFVOX = bundle.getFloat("motion.progress");
            this.f3841EcrQTnpuWeUzy = bundle.getFloat("motion.velocity");
            this.f3844ixm = bundle.getInt("motion.StartState");
            this.f3842RSAaYb = bundle.getInt("motion.EndState");
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m3109oBRSAaY(float f) {
            this.f3846zyhKqkFVOX = f;
        }
    }

    public interface TransitionListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo2999EcrQTnpuWeUzy(MotionLayout motionLayout, int i, int i2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo2878RSAaYb(MotionLayout motionLayout, int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo3003ixm(MotionLayout motionLayout, int i, boolean z, float f);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo2882zyhKqkFVOX(MotionLayout motionLayout, int i, int i2, float f);
    }

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public static boolean m3028EcrQTnpuWeUzy(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ViewTransitionController viewTransitionController;
        ArrayList arrayList = this.f3749tfZsNJ;
        int i = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((MotionHelper) obj).m3005LdHgwGPDjtfZsNJM(canvas);
            }
        }
        m3051kFVOXoBRSAaY(false);
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null && (viewTransitionController = motionScene.f3892OXoBRSAaYbL) != null) {
            viewTransitionController.m3246EcrQTnpuWeUzy();
        }
        super.dispatchDraw(canvas);
        if (this.f3746LdHgwGPDjtfZ == null) {
            return;
        }
        if ((this.f3776sNJMlC & 1) == 1 && !isInEditMode()) {
            this.f3794fZsNJMl++;
            long nanoTime = getNanoTime();
            long j = this.f3773EcrQTnpuWeUzy;
            if (j != -1) {
                long j2 = nanoTime - j;
                if (j2 > 200000000) {
                    this.f3742kFVOXoB = ((int) ((this.f3794fZsNJMl / (j2 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f3794fZsNJMl = 0;
                    this.f3773EcrQTnpuWeUzy = nanoTime;
                }
            } else {
                this.f3773EcrQTnpuWeUzy = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.f3742kFVOXoB + " fps " + Debug.m2927oBRSAaY(this, this.f3735) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Debug.m2927oBRSAaY(this, this.f3779MlCixm));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i3 = this.f3763Cixm;
            sb.append(i3 == -1 ? "undefined" : Debug.m2927oBRSAaY(this, i3));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f3776sNJMlC > 1) {
            if (this.f3764HgwGPDjtf == null) {
                this.f3764HgwGPDjtf = new DevModeDraw();
            }
            this.f3764HgwGPDjtf.m3082zyhKqkFVOX(canvas, this.f3727RSAaYbLdHg, this.f3746LdHgwGPDjtfZ.m3163zyhKq(), this.f3776sNJMlC);
        }
        ArrayList arrayList2 = this.f3749tfZsNJ;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((MotionHelper) obj2).m3001RSAaY(canvas);
            }
        }
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m3132DjtfZs();
    }

    public int getCurrentState() {
        return this.f3763Cixm;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m3154qkFVOXoB();
    }

    public DesignTool getDesignTool() {
        if (this.f3726yhKqkFVOX == null) {
            this.f3726yhKqkFVOX = new DesignTool(this);
        }
        return this.f3726yhKqkFVOX;
    }

    public int getEndState() {
        return this.f3779MlCixm;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f3731hKqkFVOXoB;
    }

    public int getStartState() {
        return this.f3735;
    }

    public float getTargetPosition() {
        return this.f3736x30d4d93a;
    }

    public Bundle getTransitionState() {
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3104ixm();
        return this.f3732lCixm.m3102EcrQTnpuWeUzy();
    }

    public long getTransitionTimeMs() {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            this.f3785JMlC = motionScene.m3163zyhKq() / 1000.0f;
        }
        return (long) (this.f3785JMlC * 1000.0f);
    }

    public float getVelocity() {
        return this.f3725vIEcrQTnpuWeU;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        MotionScene.Transition transition;
        int i;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f3793VOXoBRSAa = display.getRotation();
        }
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null && (i = this.f3763Cixm) != -1) {
            ConstraintSet constraintSetM3135fZsNJMl = motionScene.m3135fZsNJMl(i);
            this.f3746LdHgwGPDjtfZ.m3151OXoBRSAa(this);
            ArrayList arrayList = this.f3749tfZsNJ;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((MotionHelper) obj).m3000VOXoBRSAa(this);
                }
            }
            if (constraintSetM3135fZsNJMl != null) {
                constraintSetM3135fZsNJMl.m3348lCixm(this);
            }
            this.f3735 = this.f3763Cixm;
        }
        m3070oBRSAaYbLdHgwGPD();
        StateCache stateCache = this.f3732lCixm;
        if (stateCache != null) {
            if (this.f3786oBRSAaYbLdHgwGPDj) {
                post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.4
                    @Override // java.lang.Runnable
                    public void run() {
                        MotionLayout.this.f3732lCixm.m3106zyhKqkFVOX();
                    }
                });
                return;
            } else {
                stateCache.m3106zyhKqkFVOX();
                return;
            }
        }
        MotionScene motionScene2 = this.f3746LdHgwGPDjtfZ;
        if (motionScene2 == null || (transition = motionScene2.f3885ixm) == null || transition.m3196DjtfZsNJMl() != 4) {
            return;
        }
        m3047fZsNJMlCix();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        TouchResponse touchResponseM3195sNJMlCixm;
        int iM3217RSAaYbLdHgwGP;
        RectF rectFM3224zyhKq;
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null && this.f3739Cixm) {
            ViewTransitionController viewTransitionController = motionScene.f3892OXoBRSAaYbL;
            if (viewTransitionController != null) {
                viewTransitionController.m3251jtfZsNJMlC(motionEvent);
            }
            MotionScene.Transition transition = this.f3746LdHgwGPDjtfZ.f3885ixm;
            if (transition != null && transition.m3200AaYbLdHgwGPDjtfZ() && (touchResponseM3195sNJMlCixm = transition.m3195sNJMlCixm()) != null && ((motionEvent.getAction() != 0 || (rectFM3224zyhKq = touchResponseM3195sNJMlCixm.m3224zyhKq(this, new RectF())) == null || rectFM3224zyhKq.contains(motionEvent.getX(), motionEvent.getY())) && (iM3217RSAaYbLdHgwGP = touchResponseM3195sNJMlCixm.m3217RSAaYbLdHgwGP()) != -1)) {
                View view = this.f3778fZsNJMlCixm;
                if (view == null || view.getId() != iM3217RSAaYbLdHgwGP) {
                    this.f3778fZsNJMlCixm = findViewById(iM3217RSAaYbLdHgwGP);
                }
                View view2 = this.f3778fZsNJMlCixm;
                if (view2 != null) {
                    this.f3792hKqkFVOX.set(view2.getLeft(), this.f3778fZsNJMlCixm.getTop(), this.f3778fZsNJMlCixm.getRight(), this.f3778fZsNJMlCixm.getBottom());
                    if (this.f3792hKqkFVOX.contains(motionEvent.getX(), motionEvent.getY()) && !m3040fZsNJMlCixm(this.f3778fZsNJMlCixm.getLeft(), this.f3778fZsNJMlCixm.getTop(), this.f3778fZsNJMlCixm, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Throwable {
        MotionLayout motionLayout;
        this.f3795OXoBRSAaYbLdHg = true;
        try {
            if (this.f3746LdHgwGPDjtfZ == null) {
                super.onLayout(z, i, i2, i3, i4);
                this.f3795OXoBRSAaYbLdHg = false;
                return;
            }
            motionLayout = this;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            try {
                if (motionLayout.f3782HgwGPDjtfZsNJMl != i5 || motionLayout.f3780Cixm != i6) {
                    m3067Cixm();
                    m3051kFVOXoBRSAaY(true);
                }
                motionLayout.f3782HgwGPDjtfZsNJMl = i5;
                motionLayout.f3780Cixm = i6;
                motionLayout.f3789bLdHgwGPDjtfZs = i5;
                motionLayout.f3738LdHgwGPDj = i6;
                motionLayout.f3795OXoBRSAaYbLdHg = false;
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            motionLayout = this;
        }
        Throwable th3 = th;
        motionLayout.f3795OXoBRSAaYbLdHg = false;
        throw th3;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f3746LdHgwGPDjtfZ == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.f3752SAaYbLdH == i && this.f3772zyhK == i2) ? false : true;
        if (this.f3730GPDjtfZsNJ) {
            this.f3730GPDjtfZsNJ = false;
            m3070oBRSAaYbLdHgwGPD();
            m3038yhKqkFVOXoB();
            z2 = true;
        }
        if (this.f4155lCixm) {
            z2 = true;
        }
        this.f3752SAaYbLdH = i;
        this.f3772zyhK = i2;
        int iM3162LdHgwGPDjtfZsNJM = this.f3746LdHgwGPDjtfZ.m3162LdHgwGPDjtfZsNJM();
        int iM3153RSAaYbLdHgwGP = this.f3746LdHgwGPDjtfZ.m3153RSAaYbLdHgwGP();
        if ((z2 || this.f3755fZsNJMlCixm.m3095oBRSAaY(iM3162LdHgwGPDjtfZsNJM, iM3153RSAaYbLdHgwGP)) && this.f3735 != -1) {
            super.onMeasure(i, i2);
            this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(iM3162LdHgwGPDjtfZsNJM), this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(iM3153RSAaYbLdHgwGP));
            this.f3755fZsNJMlCixm.m3094qkFVOXoBRSAaY();
            this.f3755fZsNJMlCixm.m3091puWeUzyhK(iM3162LdHgwGPDjtfZsNJM, iM3153RSAaYbLdHgwGP);
        } else {
            if (z2) {
                super.onMeasure(i, i2);
            }
            z = true;
        }
        if (this.f3766qkFVOXoBRSAaY || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iM2606x6428a58a = this.f4160VOXoBRSAa.m2606x6428a58a() + getPaddingLeft() + getPaddingRight();
            int iM2662hKqkFVOX = this.f4160VOXoBRSAa.m2662hKqkFVOX() + paddingTop;
            int i3 = this.f3748NJMlC;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.f3762RSAaYbLdHgwGPDjt;
                iM2606x6428a58a = (int) (i4 + (this.f3788DjtfZsNJ * (this.f3724GPDjtfZsNJMl - i4)));
                requestLayout();
            }
            int i5 = this.f3783sNJMlCixm;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.f3781;
                iM2662hKqkFVOX = (int) (i6 + (this.f3788DjtfZsNJ * (this.f3729sNJMl - i6)));
                requestLayout();
            }
            setMeasuredDimension(iM2606x6428a58a, iM2662hKqkFVOX);
        }
        m3066JMlC();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            motionScene.m3136xb13f1487(m3314OXoBRSAaYbL());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null || !this.f3739Cixm || !motionScene.m3152YbLdHgwGPDjtfZsN()) {
            return super.onTouchEvent(motionEvent);
        }
        MotionScene.Transition transition = this.f3746LdHgwGPDjtfZ.f3885ixm;
        if (transition != null && !transition.m3200AaYbLdHgwGPDjtfZ()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3746LdHgwGPDjtfZ.m3144XoBRSAaYbLdHgw(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f3737lCixm == null) {
                this.f3737lCixm = new CopyOnWriteArrayList();
            }
            this.f3737lCixm.add(motionHelper);
            if (motionHelper.m3004EcrQTnpuWeUz()) {
                if (this.f3745JMlC == null) {
                    this.f3745JMlC = new ArrayList();
                }
                this.f3745JMlC.add(motionHelper);
            }
            if (motionHelper.m3006hKqkFVOX()) {
                if (this.f3775qkFVOXoBRSAaY == null) {
                    this.f3775qkFVOXoBRSAaY = new ArrayList();
                }
                this.f3775qkFVOXoBRSAaY.add(motionHelper);
            }
            if (motionHelper.mo2899AaYbLdHgwGPDjtfZ()) {
                if (this.f3749tfZsNJ == null) {
                    this.f3749tfZsNJ = new ArrayList();
                }
                this.f3749tfZsNJ.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f3745JMlC;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f3775qkFVOXoBRSAaY;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (this.f3766qkFVOXoBRSAaY || this.f3763Cixm != -1 || (motionScene = this.f3746LdHgwGPDjtfZ) == null || (transition = motionScene.f3885ixm) == null || transition.m3194lCixm() != 0) {
            super.requestLayout();
        }
    }

    public void setDebugMode(int i) {
        this.f3776sNJMlC = i;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.f3786oBRSAaYbLdHgwGPDj = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.f3739Cixm = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f3746LdHgwGPDjtfZ != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorM3137EcrQTnpuWeU = this.f3746LdHgwGPDjtfZ.m3137EcrQTnpuWeU();
            if (interpolatorM3137EcrQTnpuWeU != null) {
                setProgress(interpolatorM3137EcrQTnpuWeU.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.f3775qkFVOXoBRSAaY;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.f3775qkFVOXoBRSAaY.get(i)).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.f3745JMlC;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MotionHelper) this.f3745JMlC.get(i)).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f3732lCixm == null) {
                this.f3732lCixm = new StateCache();
            }
            this.f3732lCixm.m3109oBRSAaY(f);
            return;
        }
        if (f <= 0.0f) {
            if (this.f3731hKqkFVOXoB == 1.0f && this.f3763Cixm == this.f3779MlCixm) {
                setState(TransitionState.MOVING);
            }
            this.f3763Cixm = this.f3735;
            if (this.f3731hKqkFVOXoB == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f >= 1.0f) {
            if (this.f3731hKqkFVOXoB == 0.0f && this.f3763Cixm == this.f3735) {
                setState(TransitionState.MOVING);
            }
            this.f3763Cixm = this.f3779MlCixm;
            if (this.f3731hKqkFVOXoB == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f3763Cixm = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f3746LdHgwGPDjtfZ == null) {
            return;
        }
        this.f3743AaYbLdH = true;
        this.f3736x30d4d93a = f;
        this.f3734EcrQTnpuW = f;
        this.f3798jtfZsNJMl = -1L;
        this.f3750kFVOXoBRSAaY = -1L;
        this.f3791tfZsNJMlCixm = null;
        this.f3797oBRSAaYb = true;
        invalidate();
    }

    public void setScene(MotionScene motionScene) {
        this.f3746LdHgwGPDjtfZ = motionScene;
        motionScene.m3136xb13f1487(m3314OXoBRSAaYbL());
        m3067Cixm();
    }

    public void setStartState(int i) {
        if (isAttachedToWindow()) {
            this.f3763Cixm = i;
            return;
        }
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3107jtfZsNJMlC(i);
        this.f3732lCixm.m3103RSAaYb(i);
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f3763Cixm == -1) {
            return;
        }
        TransitionState transitionState3 = this.f3741xa7fb02d5;
        this.f3741xa7fb02d5 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            m3041EcrQTnpuW();
        }
        int i = AnonymousClass5.f3806zyhKqkFVOX[transitionState3.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 && transitionState == transitionState2) {
                m3039hKqkFVOXoB();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            m3041EcrQTnpuW();
        }
        if (transitionState == transitionState2) {
            m3039hKqkFVOXoB();
        }
    }

    public void setTransition(int i) {
        float f;
        if (this.f3746LdHgwGPDjtfZ != null) {
            MotionScene.Transition transitionM3056xm = m3056xm(i);
            this.f3735 = transitionM3056xm.m3201xm();
            this.f3779MlCixm = transitionM3056xm.m3197ixm();
            if (!isAttachedToWindow()) {
                if (this.f3732lCixm == null) {
                    this.f3732lCixm = new StateCache();
                }
                this.f3732lCixm.m3107jtfZsNJMlC(this.f3735);
                this.f3732lCixm.m3103RSAaYb(this.f3779MlCixm);
                return;
            }
            int i2 = this.f3763Cixm;
            if (i2 == this.f3735) {
                f = 0.0f;
            } else {
                f = i2 == this.f3779MlCixm ? 1.0f : Float.NaN;
            }
            this.f3746LdHgwGPDjtfZ.m3155sNJMlCixm(transitionM3056xm);
            this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3735), this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3779MlCixm));
            m3067Cixm();
            if (this.f3731hKqkFVOXoB != f) {
                if (f == 0.0f) {
                    m3037RSAaYbLdHg(true);
                    this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3735).m3348lCixm(this);
                } else if (f == 1.0f) {
                    m3037RSAaYbLdHg(false);
                    this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3779MlCixm).m3348lCixm(this);
                }
            }
            this.f3731hKqkFVOXoB = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
                return;
            }
            Log.v("MotionLayout", Debug.m2921EcrQTnpuWeUzy() + " transitionToStart ");
            m3059EcrQTnpuWeUzyhK();
        }
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            motionScene.m3138OXoBRS(i);
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.f3765xm = transitionListener;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3108qkFVOXoBRSAaY(bundle);
        if (isAttachedToWindow()) {
            this.f3732lCixm.m3106zyhKqkFVOX();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return Debug.m2923ixm(context, this.f3735) + "->" + Debug.m2923ixm(context, this.f3779MlCixm) + " (pos:" + this.f3731hKqkFVOXoB + " Dpos/Dt:" + this.f3725vIEcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m3036yhKqkFVOX(float f, float f2) {
        if (isAttachedToWindow()) {
            setProgress(f);
            setState(TransitionState.MOVING);
            this.f3725vIEcrQTnpuWeU = f2;
            m3063MlCixm(1.0f);
            return;
        }
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3109oBRSAaY(f);
        this.f3732lCixm.m3105puWeUzyhK(f2);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void m3037RSAaYbLdHg(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i));
            if (motionController != null) {
                motionController.m2991jtfZsNJMlC(z);
            }
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m3038yhKqkFVOXoB() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f3765xm == null && ((copyOnWriteArrayList = this.f3737lCixm) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i = 0;
        this.f3757XoBRSAaYbLdH = false;
        ArrayList arrayList = this.f3761sNJMlCixm;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            TransitionListener transitionListener = this.f3765xm;
            if (transitionListener != null) {
                transitionListener.mo2878RSAaYb(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f3737lCixm;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).mo2878RSAaYb(this, num.intValue());
                }
            }
        }
        this.f3761sNJMlCixm.clear();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo890DjtfZs(View view, View view2, int i, int i2) {
        MotionScene.Transition transition;
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        return (motionScene == null || (transition = motionScene.f3885ixm) == null || transition.m3195sNJMlCixm() == null || (this.f3746LdHgwGPDjtfZ.f3885ixm.m3195sNJMlCixm().m3220ixm() & 2) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void m3039hKqkFVOXoB() {
        int iIntValue;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f3765xm != null || ((copyOnWriteArrayList = this.f3737lCixm) != null && !copyOnWriteArrayList.isEmpty())) && this.f3754TnpuWeUzyhK == -1) {
            this.f3754TnpuWeUzyhK = this.f3763Cixm;
            if (this.f3761sNJMlCixm.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = this.f3761sNJMlCixm;
                iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i = this.f3763Cixm;
            if (iIntValue != i && i != -1) {
                this.f3761sNJMlCixm.add(Integer.valueOf(i));
            }
        }
        m3038yhKqkFVOXoB();
        Runnable runnable = this.f3758xad4fce11;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f3760xb182ba07;
        if (iArr == null || this.f3751vIEcrQTnpuWeUz <= 0) {
            return;
        }
        m3073x9b5a29ab(iArr[0]);
        int[] iArr2 = this.f3760xb182ba07;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f3751vIEcrQTnpuWeUz--;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final boolean m3040fZsNJMlCixm(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (m3040fZsNJMlCixm((childAt.getLeft() + f) - view.getScrollX(), (childAt.getTop() + f2) - view.getScrollY(), childAt, motionEvent)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            this.f3792hKqkFVOX.set(f, f2, (view.getRight() + f) - view.getLeft(), (view.getBottom() + f2) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f3792hKqkFVOX.contains(motionEvent.getX(), motionEvent.getY())) && m3060zyhK(view, motionEvent, -f, -f2)) {
                return true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m3041EcrQTnpuW() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f3765xm == null && ((copyOnWriteArrayList = this.f3737lCixm) == null || copyOnWriteArrayList.isEmpty())) || this.f3774npuWeUzy == this.f3734EcrQTnpuW) {
            return;
        }
        if (this.f3754TnpuWeUzyhK != -1) {
            TransitionListener transitionListener = this.f3765xm;
            if (transitionListener != null) {
                transitionListener.mo2999EcrQTnpuWeUzy(this, this.f3735, this.f3779MlCixm);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f3737lCixm;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).mo2999EcrQTnpuWeUzy(this, this.f3735, this.f3779MlCixm);
                }
            }
            this.f3757XoBRSAaYbLdH = true;
        }
        this.f3754TnpuWeUzyhK = -1;
        float f = this.f3734EcrQTnpuW;
        this.f3774npuWeUzy = f;
        TransitionListener transitionListener2 = this.f3765xm;
        if (transitionListener2 != null) {
            transitionListener2.mo2882zyhKqkFVOX(this, this.f3735, this.f3779MlCixm, f);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.f3737lCixm;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((TransitionListener) it2.next()).mo2882zyhKqkFVOX(this, this.f3735, this.f3779MlCixm, this.f3734EcrQTnpuW);
            }
        }
        this.f3757XoBRSAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public void m3042x30d4d93a(int i, float f, float f2, float f3, float[] fArr) {
        String resourceName;
        HashMap map = this.f3727RSAaYbLdHg;
        View viewM3303lCixm = m3303lCixm(i);
        MotionController motionController = (MotionController) map.get(viewM3303lCixm);
        if (motionController != null) {
            motionController.m2966DjtfZs(f, f2, f3, fArr);
            float y = viewM3303lCixm.getY();
            this.f3770qkFVOXoB = f;
            this.f3733fZsNJMlCixm = y;
            return;
        }
        if (viewM3303lCixm == null) {
            resourceName = "" + i;
        } else {
            resourceName = viewM3303lCixm.getContext().getResources().getResourceName(i);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public void m3043lCixm(int i, ConstraintSet constraintSet) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            motionScene.m3159YbLdHgw(i, constraintSet);
        }
        m3050tfZsNJ();
        if (this.f3763Cixm == i) {
            constraintSet.m3348lCixm(this);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo892fZsNJMl(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.f3747puWeUzyh || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.f3747puWeUzyh = false;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public void m3044LdHgwGPDj(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.f3732lCixm == null) {
                this.f3732lCixm = new StateCache();
            }
            this.f3732lCixm.m3107jtfZsNJMlC(i);
            this.f3732lCixm.m3103RSAaYb(i2);
            return;
        }
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            this.f3735 = i;
            this.f3779MlCixm = i2;
            motionScene.m3171VOXoBRSAaYb(i, i2);
            this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i), this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i2));
            m3067Cixm();
            this.f3731hKqkFVOXoB = 0.0f;
            m3059EcrQTnpuWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m3045Cixm() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(childAt);
            if (motionController != null) {
                motionController.m2997jtfZsNJMlC(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public ConstraintSet m3046AaYbLdH(int i) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m3135fZsNJMl(i);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m3047fZsNJMlCix() {
        m3063MlCixm(1.0f);
        this.f3758xad4fce11 = null;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m3048JMlC(int i, int i2, int i3) {
        m3061qkFVOXoBRSAaY(i, i2, i3, -1);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m3049puWeUzyh(int i, float f, float f2) {
        float f3;
        if (this.f3746LdHgwGPDjtfZ == null || this.f3731hKqkFVOXoB == f) {
            return;
        }
        this.f3796oBRSAaYbLdHgwGPD = true;
        this.f3750kFVOXoBRSAaY = getNanoTime();
        this.f3785JMlC = this.f3746LdHgwGPDjtfZ.m3163zyhKq() / 1000.0f;
        this.f3736x30d4d93a = f;
        this.f3797oBRSAaYb = true;
        if (i == 0 || i == 1 || i == 2) {
            if (i != 1 || i == 7) {
                f3 = 0.0f;
            } else {
                if (i == 2 || i == 6) {
                    f = 1.0f;
                }
                f3 = f;
            }
            if (this.f3746LdHgwGPDjtfZ.m3139lCixm() == 0) {
                this.f3728yhKqkFVOXoB.m2901EcrQTnpuWeUzy(this.f3731hKqkFVOXoB, f3, f2, this.f3785JMlC, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL(), this.f3746LdHgwGPDjtfZ.m3150DjtfZsNJMl());
            } else {
                this.f3728yhKqkFVOXoB.m2902RSAaYb(this.f3731hKqkFVOXoB, f3, f2, this.f3746LdHgwGPDjtfZ.m3174hKqkFVOX(), this.f3746LdHgwGPDjtfZ.m3158EcrQTnpuWeUz(), this.f3746LdHgwGPDjtfZ.m3164AaYbLdHgwGPDjtfZ(), this.f3746LdHgwGPDjtfZ.m3142VOXoBRSAa(), this.f3746LdHgwGPDjtfZ.m3149sNJMlCixm());
            }
            int i2 = this.f3763Cixm;
            this.f3736x30d4d93a = f3;
            this.f3763Cixm = i2;
            this.f3791tfZsNJMlCixm = this.f3728yhKqkFVOXoB;
        } else if (i == 4) {
            this.f3787Cixm.m3074EcrQTnpuWeUzy(f2, this.f3731hKqkFVOXoB, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL());
            this.f3791tfZsNJMlCixm = this.f3787Cixm;
        } else if (i != 5) {
            if (i == 6 || i == 7) {
                if (i != 1) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                if (this.f3746LdHgwGPDjtfZ.m3139lCixm() == 0) {
                    this.f3728yhKqkFVOXoB.m2901EcrQTnpuWeUzy(this.f3731hKqkFVOXoB, f3, f2, this.f3785JMlC, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL(), this.f3746LdHgwGPDjtfZ.m3150DjtfZsNJMl());
                } else {
                    this.f3728yhKqkFVOXoB.m2902RSAaYb(this.f3731hKqkFVOXoB, f3, f2, this.f3746LdHgwGPDjtfZ.m3174hKqkFVOX(), this.f3746LdHgwGPDjtfZ.m3158EcrQTnpuWeUz(), this.f3746LdHgwGPDjtfZ.m3164AaYbLdHgwGPDjtfZ(), this.f3746LdHgwGPDjtfZ.m3142VOXoBRSAa(), this.f3746LdHgwGPDjtfZ.m3149sNJMlCixm());
                }
                int i3 = this.f3763Cixm;
                this.f3736x30d4d93a = f3;
                this.f3763Cixm = i3;
                this.f3791tfZsNJMlCixm = this.f3728yhKqkFVOXoB;
            }
        } else if (m3028EcrQTnpuWeUzy(f2, this.f3731hKqkFVOXoB, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL())) {
            this.f3787Cixm.m3074EcrQTnpuWeUzy(f2, this.f3731hKqkFVOXoB, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL());
            this.f3791tfZsNJMlCixm = this.f3787Cixm;
        } else {
            this.f3728yhKqkFVOXoB.m2901EcrQTnpuWeUzy(this.f3731hKqkFVOXoB, f, f2, this.f3785JMlC, this.f3746LdHgwGPDjtfZ.m3168OXoBRSAaYbL(), this.f3746LdHgwGPDjtfZ.m3150DjtfZsNJMl());
            this.f3725vIEcrQTnpuWeU = 0.0f;
            int i4 = this.f3763Cixm;
            this.f3736x30d4d93a = f;
            this.f3763Cixm = i4;
            this.f3791tfZsNJMlCixm = this.f3728yhKqkFVOXoB;
        }
        this.f3743AaYbLdH = false;
        this.f3750kFVOXoBRSAaY = getNanoTime();
        invalidate();
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public void m3050tfZsNJ() {
        this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3735), this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3779MlCixm));
        m3067Cixm();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:180:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
  0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void m3051kFVOXoBRSAaY(boolean z) {
        boolean z2;
        char c;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        MotionController motionController;
        boolean z3;
        if (this.f3798jtfZsNJMl == -1) {
            this.f3798jtfZsNJMl = getNanoTime();
        }
        float f = this.f3731hKqkFVOXoB;
        if (f > 0.0f && f < 1.0f) {
            this.f3763Cixm = -1;
        }
        boolean z4 = false;
        if (this.f3759zyhKq || (this.f3797oBRSAaYb && (z || this.f3736x30d4d93a != f))) {
            float fSignum = Math.signum(this.f3736x30d4d93a - f);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.f3791tfZsNJMlCixm;
            float f2 = !(interpolator3 instanceof MotionInterpolator) ? (((nanoTime2 - this.f3798jtfZsNJMl) * fSignum) * 1.0E-9f) / this.f3785JMlC : 0.0f;
            float f3 = this.f3731hKqkFVOXoB + f2;
            if (this.f3743AaYbLdH) {
                f3 = this.f3736x30d4d93a;
            }
            if ((fSignum <= 0.0f || f3 < this.f3736x30d4d93a) && (fSignum > 0.0f || f3 > this.f3736x30d4d93a)) {
                z2 = false;
            } else {
                f3 = this.f3736x30d4d93a;
                this.f3797oBRSAaYb = false;
                z2 = true;
            }
            this.f3731hKqkFVOXoB = f3;
            this.f3734EcrQTnpuW = f3;
            this.f3798jtfZsNJMl = nanoTime2;
            if (interpolator3 == null || z2) {
                this.f3725vIEcrQTnpuWeU = f2;
            } else {
                if (this.f3796oBRSAaYbLdHgwGPD) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.f3750kFVOXoBRSAaY) * 1.0E-9f);
                    Interpolator interpolator4 = this.f3791tfZsNJMlCixm;
                    StopLogic stopLogic = this.f3728yhKqkFVOXoB;
                    c = interpolator4 == stopLogic ? stopLogic.m2903ixm() ? (char) 2 : (char) 1 : (char) 0;
                    this.f3731hKqkFVOXoB = interpolation2;
                    this.f3798jtfZsNJMl = nanoTime2;
                    Interpolator interpolator5 = this.f3791tfZsNJMlCixm;
                    if (interpolator5 instanceof MotionInterpolator) {
                        float fMo2904zyhKqkFVOX = ((MotionInterpolator) interpolator5).mo2904zyhKqkFVOX();
                        this.f3725vIEcrQTnpuWeU = fMo2904zyhKqkFVOX;
                        if (Math.abs(fMo2904zyhKqkFVOX) * this.f3785JMlC <= 1.0E-5f && c == 2) {
                            this.f3797oBRSAaYb = false;
                        }
                        if (fMo2904zyhKqkFVOX > 0.0f && interpolation2 >= 1.0f) {
                            this.f3731hKqkFVOXoB = 1.0f;
                            this.f3797oBRSAaYb = false;
                            interpolation2 = 1.0f;
                        }
                        if (fMo2904zyhKqkFVOX >= 0.0f || interpolation2 > 0.0f) {
                            f3 = interpolation2;
                        } else {
                            this.f3731hKqkFVOXoB = 0.0f;
                            this.f3797oBRSAaYb = false;
                            f3 = 0.0f;
                        }
                    } else {
                        f3 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f3);
                    Interpolator interpolator6 = this.f3791tfZsNJMlCixm;
                    if (interpolator6 instanceof MotionInterpolator) {
                        this.f3725vIEcrQTnpuWeU = ((MotionInterpolator) interpolator6).mo2904zyhKqkFVOX();
                    } else {
                        this.f3725vIEcrQTnpuWeU = ((interpolator6.getInterpolation(f3 + f2) - interpolation3) * fSignum) / f2;
                    }
                    f3 = interpolation3;
                }
                if (Math.abs(this.f3725vIEcrQTnpuWeU) > 1.0E-5f) {
                    setState(TransitionState.MOVING);
                }
                if (c != 1) {
                    if ((fSignum <= 0.0f && f3 >= this.f3736x30d4d93a) || (fSignum <= 0.0f && f3 <= this.f3736x30d4d93a)) {
                        f3 = this.f3736x30d4d93a;
                        this.f3797oBRSAaYb = false;
                    }
                    if (f3 < 1.0f || f3 <= 0.0f) {
                        this.f3797oBRSAaYb = false;
                        setState(TransitionState.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.f3759zyhKq = false;
                nanoTime = getNanoTime();
                this.f3788DjtfZsNJ = f3;
                interpolator = this.f3769YbLdHgwG;
                if (interpolator == null) {
                    interpolation = f3;
                } else {
                    interpolation = interpolator.getInterpolation(f3);
                }
                interpolator2 = this.f3769YbLdHgwG;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f3785JMlC) + f3);
                    this.f3725vIEcrQTnpuWeU = interpolation4;
                    this.f3725vIEcrQTnpuWeU = interpolation4 - this.f3769YbLdHgwG.getInterpolation(f3);
                }
                for (i = 0; i < childCount; i++) {
                    childAt = getChildAt(i);
                    motionController = (MotionController) this.f3727RSAaYbLdHg.get(childAt);
                    if (motionController != null) {
                        this.f3759zyhKq |= motionController.m2990AaYbLdHgwGPDjtfZ(childAt, interpolation, nanoTime, this.f3784sNJMlCi);
                    }
                }
                boolean z5 = (fSignum <= 0.0f && f3 >= this.f3736x30d4d93a) || (fSignum <= 0.0f && f3 <= this.f3736x30d4d93a);
                if (!this.f3759zyhKq && !this.f3797oBRSAaYb && z5) {
                    setState(TransitionState.FINISHED);
                }
                if (this.f3766qkFVOXoBRSAaY) {
                    requestLayout();
                }
                this.f3759zyhKq = (!z5) | this.f3759zyhKq;
                if (f3 <= 0.0f && (i4 = this.f3735) != -1 && this.f3763Cixm != i4) {
                    this.f3763Cixm = i4;
                    this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i4).m3366qkFVOXoBRSAaY(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
                if (f3 >= 1.0d) {
                    i2 = this.f3763Cixm;
                    i3 = this.f3779MlCixm;
                    if (i2 != i3) {
                        this.f3763Cixm = i3;
                        this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i3).m3366qkFVOXoBRSAaY(this);
                        setState(TransitionState.FINISHED);
                        z4 = true;
                    }
                }
                if (!this.f3759zyhKq || this.f3797oBRSAaYb) {
                    invalidate();
                } else if ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f)) {
                    setState(TransitionState.FINISHED);
                }
                if (!this.f3759zyhKq && !this.f3797oBRSAaYb && ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f))) {
                    m3070oBRSAaYbLdHgwGPD();
                }
            }
            c = 0;
            if (Math.abs(this.f3725vIEcrQTnpuWeU) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if (c != 1) {
                if (fSignum <= 0.0f) {
                    f3 = this.f3736x30d4d93a;
                    this.f3797oBRSAaYb = false;
                } else {
                    f3 = this.f3736x30d4d93a;
                    this.f3797oBRSAaYb = false;
                }
                if (f3 < 1.0f) {
                    this.f3797oBRSAaYb = false;
                    setState(TransitionState.FINISHED);
                } else {
                    this.f3797oBRSAaYb = false;
                    setState(TransitionState.FINISHED);
                }
            }
            childCount = getChildCount();
            this.f3759zyhKq = false;
            nanoTime = getNanoTime();
            this.f3788DjtfZsNJ = f3;
            interpolator = this.f3769YbLdHgwG;
            if (interpolator == null) {
                interpolation = f3;
            } else {
                interpolation = interpolator.getInterpolation(f3);
            }
            interpolator2 = this.f3769YbLdHgwG;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f3785JMlC) + f3);
                this.f3725vIEcrQTnpuWeU = interpolation5;
                this.f3725vIEcrQTnpuWeU = interpolation5 - this.f3769YbLdHgwG.getInterpolation(f3);
            }
            while (i < childCount) {
                childAt = getChildAt(i);
                motionController = (MotionController) this.f3727RSAaYbLdHg.get(childAt);
                if (motionController != null) {
                    this.f3759zyhKq |= motionController.m2990AaYbLdHgwGPDjtfZ(childAt, interpolation, nanoTime, this.f3784sNJMlCi);
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.f3759zyhKq) {
                setState(TransitionState.FINISHED);
            }
            if (this.f3766qkFVOXoBRSAaY) {
                requestLayout();
            }
            this.f3759zyhKq = (!z5) | this.f3759zyhKq;
            if (f3 <= 0.0f) {
                this.f3763Cixm = i4;
                this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i4).m3366qkFVOXoBRSAaY(this);
                setState(TransitionState.FINISHED);
                z4 = true;
            }
            if (f3 >= 1.0d) {
                i2 = this.f3763Cixm;
                i3 = this.f3779MlCixm;
                if (i2 != i3) {
                    this.f3763Cixm = i3;
                    this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i3).m3366qkFVOXoBRSAaY(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
            }
            if (this.f3759zyhKq) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.f3759zyhKq) {
                m3070oBRSAaYbLdHgwGPD();
            }
        }
        float f4 = this.f3731hKqkFVOXoB;
        if (f4 < 1.0f) {
            if (f4 <= 0.0f) {
                int i5 = this.f3763Cixm;
                int i6 = this.f3735;
                z3 = i5 == i6 ? z4 : true;
                this.f3763Cixm = i6;
            }
            this.f3730GPDjtfZsNJ |= z4;
            if (z4 && !this.f3795OXoBRSAaYbLdHg) {
                requestLayout();
            }
            this.f3734EcrQTnpuW = this.f3731hKqkFVOXoB;
        }
        int i7 = this.f3763Cixm;
        int i8 = this.f3779MlCixm;
        z3 = i7 == i8 ? z4 : true;
        this.f3763Cixm = i8;
        z4 = z3;
        this.f3730GPDjtfZsNJ |= z4;
        if (z4) {
            requestLayout();
        }
        this.f3734EcrQTnpuW = this.f3731hKqkFVOXoB;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean m3052SAaYbLdH(int i, MotionController motionController) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            return motionScene.m3170oBRSAaY(i, motionController);
        }
        return false;
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void m3053hKqkFVO(Runnable runnable) {
        m3063MlCixm(1.0f);
        this.f3758xad4fce11 = runnable;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m3054zyhKq(int i, int i2) {
        if (isAttachedToWindow()) {
            m3061qkFVOXoBRSAaY(i, -1, -1, i2);
            return;
        }
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3103RSAaYb(i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo900RSAaYbLdHgwGP(final View view, int i, int i2, int[] iArr, int i3) {
        MotionScene.Transition transition;
        TouchResponse touchResponseM3195sNJMlCixm;
        int iM3217RSAaYbLdHgwGP;
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null || (transition = motionScene.f3885ixm) == null || !transition.m3200AaYbLdHgwGPDjtfZ()) {
            return;
        }
        int i4 = -1;
        if (!transition.m3200AaYbLdHgwGPDjtfZ() || (touchResponseM3195sNJMlCixm = transition.m3195sNJMlCixm()) == null || (iM3217RSAaYbLdHgwGP = touchResponseM3195sNJMlCixm.m3217RSAaYbLdHgwGP()) == -1 || view.getId() == iM3217RSAaYbLdHgwGP) {
            if (motionScene.m3157ixm()) {
                TouchResponse touchResponseM3195sNJMlCixm2 = transition.m3195sNJMlCixm();
                if (touchResponseM3195sNJMlCixm2 != null && (touchResponseM3195sNJMlCixm2.m3220ixm() & 4) != 0) {
                    i4 = i2;
                }
                float f = this.f3734EcrQTnpuW;
                if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(i4)) {
                    return;
                }
            }
            if (transition.m3195sNJMlCixm() != null && (transition.m3195sNJMlCixm().m3220ixm() & 1) != 0) {
                float fM3146lCixm = motionScene.m3146lCixm(i, i2);
                float f2 = this.f3731hKqkFVOXoB;
                if ((f2 <= 0.0f && fM3146lCixm < 0.0f) || (f2 >= 1.0f && fM3146lCixm > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.3
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setNestedScrollingEnabled(true);
                        }
                    });
                    return;
                }
            }
            float f3 = this.f3734EcrQTnpuW;
            long nanoTime = getNanoTime();
            float f4 = i;
            this.f3744fZsNJMlCix = f4;
            float f5 = i2;
            this.f3756hKqkFVO = f5;
            this.f3799x9b5a29ab = (float) ((nanoTime - this.f3771EcrQTnpuWeUzyhK) * 1.0E-9d);
            this.f3771EcrQTnpuWeUzyhK = nanoTime;
            motionScene.m3141EcrQTnpuWeU(f4, f5);
            if (f3 != this.f3734EcrQTnpuW) {
                iArr[0] = i;
                iArr[1] = i2;
            }
            m3051kFVOXoBRSAaY(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f3747puWeUzyh = true;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo901qkFVOXoB(View view, View view2, int i, int i2) {
        this.f3771EcrQTnpuWeUzyhK = getNanoTime();
        this.f3799x9b5a29ab = 0.0f;
        this.f3744fZsNJMlCix = 0.0f;
        this.f3756hKqkFVO = 0.0f;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public MotionTracker m3055HgwGPDjtf() {
        return MyTracker.m3101jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public MotionScene.Transition m3056xm(int i) {
        return this.f3746LdHgwGPDjtfZ.m3173jtfZsNJMlC(i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void mo3057ixm(int i) {
        this.f4170Cixm = null;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public void m3058qkFVOXoB(View view, float f, float f2, float[] fArr, int i) {
        float interpolation;
        float[] fArr2;
        float fMo2904zyhKqkFVOX = this.f3725vIEcrQTnpuWeU;
        float f3 = this.f3731hKqkFVOXoB;
        if (this.f3791tfZsNJMlCixm != null) {
            float fSignum = Math.signum(this.f3736x30d4d93a - f3);
            float interpolation2 = this.f3791tfZsNJMlCixm.getInterpolation(this.f3731hKqkFVOXoB + 1.0E-5f);
            interpolation = this.f3791tfZsNJMlCixm.getInterpolation(this.f3731hKqkFVOXoB);
            fMo2904zyhKqkFVOX = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.f3785JMlC;
        } else {
            interpolation = f3;
        }
        Interpolator interpolator = this.f3791tfZsNJMlCixm;
        if (interpolator instanceof MotionInterpolator) {
            fMo2904zyhKqkFVOX = ((MotionInterpolator) interpolator).mo2904zyhKqkFVOX();
        }
        MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(view);
        if ((i & 1) == 0) {
            fArr2 = fArr;
            motionController.m2994OXoBRSAaYbL(interpolation, view.getWidth(), view.getHeight(), f, f2, fArr2);
        } else {
            fArr2 = fArr;
            motionController.m2966DjtfZs(interpolation, f, f2, fArr2);
        }
        if (i < 2) {
            fArr2[0] = fArr2[0] * fMo2904zyhKqkFVOX;
            fArr2[1] = fArr2[1] * fMo2904zyhKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m3059EcrQTnpuWeUzyhK() {
        m3063MlCixm(0.0f);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final boolean m3060zyhK(View view, MotionEvent motionEvent, float f, float f2) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f, f2);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f, -f2);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f, f2);
        if (this.f3777Cixm == null) {
            this.f3777Cixm = new Matrix();
        }
        matrix.invert(this.f3777Cixm);
        motionEventObtain.transform(this.f3777Cixm);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo907YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4, int i5) {
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m3061qkFVOXoBRSAaY(int i, int i2, int i3, int i4) {
        StateSet stateSet;
        int iM3402zyhKqkFVOX;
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null && (stateSet = motionScene.f3875EcrQTnpuWeUzy) != null && (iM3402zyhKqkFVOX = stateSet.m3402zyhKqkFVOX(this.f3763Cixm, i, i2, i3)) != -1) {
            i = iM3402zyhKqkFVOX;
        }
        int i5 = this.f3763Cixm;
        if (i5 == i) {
            return;
        }
        if (this.f3735 == i) {
            m3063MlCixm(0.0f);
            if (i4 > 0) {
                this.f3785JMlC = i4 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f3779MlCixm == i) {
            m3063MlCixm(1.0f);
            if (i4 > 0) {
                this.f3785JMlC = i4 / 1000.0f;
                return;
            }
            return;
        }
        this.f3779MlCixm = i;
        if (i5 != -1) {
            m3044LdHgwGPDj(i5, i);
            m3063MlCixm(1.0f);
            this.f3731hKqkFVOXoB = 0.0f;
            m3047fZsNJMlCix();
            if (i4 > 0) {
                this.f3785JMlC = i4 / 1000.0f;
                return;
            }
            return;
        }
        this.f3796oBRSAaYbLdHgwGPD = false;
        this.f3736x30d4d93a = 1.0f;
        this.f3734EcrQTnpuW = 0.0f;
        this.f3731hKqkFVOXoB = 0.0f;
        this.f3798jtfZsNJMl = getNanoTime();
        this.f3750kFVOXoBRSAaY = getNanoTime();
        this.f3743AaYbLdH = false;
        this.f3791tfZsNJMlCixm = null;
        if (i4 == -1) {
            this.f3785JMlC = this.f3746LdHgwGPDjtfZ.m3163zyhKq() / 1000.0f;
        }
        this.f3735 = -1;
        this.f3746LdHgwGPDjtfZ.m3171VOXoBRSAaYb(-1, this.f3779MlCixm);
        SparseArray sparseArray = new SparseArray();
        if (i4 == 0) {
            this.f3785JMlC = this.f3746LdHgwGPDjtfZ.m3163zyhKq() / 1000.0f;
        } else if (i4 > 0) {
            this.f3785JMlC = i4 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f3727RSAaYbLdHg.clear();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            this.f3727RSAaYbLdHg.put(childAt, new MotionController(childAt));
            sparseArray.put(childAt.getId(), (MotionController) this.f3727RSAaYbLdHg.get(childAt));
        }
        this.f3797oBRSAaYb = true;
        this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, null, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(i));
        m3067Cixm();
        this.f3755fZsNJMlCixm.m3092zyhKqkFVOX();
        m3045Cixm();
        int width = getWidth();
        int height = getHeight();
        if (this.f3749tfZsNJ != null) {
            for (int i7 = 0; i7 < childCount; i7++) {
                MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i7));
                if (motionController != null) {
                    this.f3746LdHgwGPDjtfZ.m3169zyhKqkFVOX(motionController);
                }
            }
            ArrayList arrayList = this.f3749tfZsNJ;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((MotionHelper) obj).mo2900jtfZsNJMlC(this, this.f3727RSAaYbLdHg);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                MotionController motionController2 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i9));
                if (motionController2 != null) {
                    motionController2.m2971EcrQTnpuWeU(width, height, this.f3785JMlC, getNanoTime());
                }
            }
        } else {
            for (int i10 = 0; i10 < childCount; i10++) {
                MotionController motionController3 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i10));
                if (motionController3 != null) {
                    this.f3746LdHgwGPDjtfZ.m3169zyhKqkFVOX(motionController3);
                    motionController3.m2971EcrQTnpuWeU(width, height, this.f3785JMlC, getNanoTime());
                }
            }
        }
        float fM3143RSAaY = this.f3746LdHgwGPDjtfZ.m3143RSAaY();
        if (fM3143RSAaY != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i11 = 0; i11 < childCount; i11++) {
                MotionController motionController4 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i11));
                float fM2979RSAaYbLdHgwGP = motionController4.m2979RSAaYbLdHgwGP() + motionController4.m2989zyhKq();
                fMin = Math.min(fMin, fM2979RSAaYbLdHgwGP);
                fMax = Math.max(fMax, fM2979RSAaYbLdHgwGP);
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                MotionController motionController5 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i12));
                float fM2989zyhKq = motionController5.m2989zyhKq();
                float fM2979RSAaYbLdHgwGP2 = motionController5.m2979RSAaYbLdHgwGP();
                motionController5.f3708zyhKq = 1.0f / (1.0f - fM3143RSAaY);
                motionController5.f3699qkFVOXoB = fM3143RSAaY - ((((fM2989zyhKq + fM2979RSAaYbLdHgwGP2) - fMin) * fM3143RSAaY) / (fMax - fMin));
            }
        }
        this.f3734EcrQTnpuW = 0.0f;
        this.f3731hKqkFVOXoB = 0.0f;
        this.f3797oBRSAaYb = true;
        invalidate();
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean m3062sNJMlC() {
        return this.f3739Cixm;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m3063MlCixm(float f) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            return;
        }
        float f2 = this.f3731hKqkFVOXoB;
        float f3 = this.f3734EcrQTnpuW;
        if (f2 != f3 && this.f3743AaYbLdH) {
            this.f3731hKqkFVOXoB = f3;
        }
        float f4 = this.f3731hKqkFVOXoB;
        if (f4 == f) {
            return;
        }
        this.f3796oBRSAaYbLdHgwGPD = false;
        this.f3736x30d4d93a = f;
        this.f3785JMlC = motionScene.m3163zyhKq() / 1000.0f;
        setProgress(this.f3736x30d4d93a);
        this.f3791tfZsNJMlCixm = null;
        this.f3769YbLdHgwG = this.f3746LdHgwGPDjtfZ.m3137EcrQTnpuWeU();
        this.f3743AaYbLdH = false;
        this.f3750kFVOXoBRSAaY = getNanoTime();
        this.f3797oBRSAaYb = true;
        this.f3734EcrQTnpuW = f4;
        this.f3731hKqkFVOXoB = f4;
        invalidate();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo909zyhKq(View view, int i) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            float f = this.f3799x9b5a29ab;
            if (f == 0.0f) {
                return;
            }
            motionScene.m3156Cixm(this.f3744fZsNJMlCix / f, this.f3756hKqkFVO / f);
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final Rect m3064Cixm(ConstraintWidget constraintWidget) {
        this.f3800ixm.top = constraintWidget.m2655Cixm();
        this.f3800ixm.left = constraintWidget.m2634ixm();
        Rect rect = this.f3800ixm;
        int iM2606x6428a58a = constraintWidget.m2606x6428a58a();
        Rect rect2 = this.f3800ixm;
        rect.right = iM2606x6428a58a + rect2.left;
        int iM2662hKqkFVOX = constraintWidget.m2662hKqkFVOX();
        Rect rect3 = this.f3800ixm;
        rect2.bottom = iM2662hKqkFVOX + rect3.top;
        return rect3;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m3065HgwGPDjtfZsNJMl() {
        int childCount = getChildCount();
        this.f3755fZsNJMlCixm.m3092zyhKqkFVOX();
        this.f3797oBRSAaYb = true;
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            sparseArray.put(childAt.getId(), (MotionController) this.f3727RSAaYbLdHg.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iM3160puWeUzyhK = this.f3746LdHgwGPDjtfZ.m3160puWeUzyhK();
        if (iM3160puWeUzyhK != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i3));
                if (motionController != null) {
                    motionController.m2988LdHgwGPDjtfZsNJM(iM3160puWeUzyhK);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f3727RSAaYbLdHg.size()];
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            MotionController motionController2 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i5));
            if (motionController2.m2985puWeUzyhK() != -1) {
                sparseBooleanArray.put(motionController2.m2985puWeUzyhK(), true);
                iArr[i4] = motionController2.m2985puWeUzyhK();
                i4++;
            }
        }
        if (this.f3749tfZsNJ != null) {
            for (int i6 = 0; i6 < i4; i6++) {
                MotionController motionController3 = (MotionController) this.f3727RSAaYbLdHg.get(findViewById(iArr[i6]));
                if (motionController3 != null) {
                    this.f3746LdHgwGPDjtfZ.m3169zyhKqkFVOX(motionController3);
                }
            }
            ArrayList arrayList = this.f3749tfZsNJ;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((MotionHelper) obj).mo2900jtfZsNJMlC(this, this.f3727RSAaYbLdHg);
            }
            for (int i8 = 0; i8 < i4; i8++) {
                MotionController motionController4 = (MotionController) this.f3727RSAaYbLdHg.get(findViewById(iArr[i8]));
                if (motionController4 != null) {
                    motionController4.m2971EcrQTnpuWeU(width, height, this.f3785JMlC, getNanoTime());
                }
            }
        } else {
            for (int i9 = 0; i9 < i4; i9++) {
                MotionController motionController5 = (MotionController) this.f3727RSAaYbLdHg.get(findViewById(iArr[i9]));
                if (motionController5 != null) {
                    this.f3746LdHgwGPDjtfZ.m3169zyhKqkFVOX(motionController5);
                    motionController5.m2971EcrQTnpuWeU(width, height, this.f3785JMlC, getNanoTime());
                }
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = getChildAt(i10);
            MotionController motionController6 = (MotionController) this.f3727RSAaYbLdHg.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && motionController6 != null) {
                this.f3746LdHgwGPDjtfZ.m3169zyhKqkFVOX(motionController6);
                motionController6.m2971EcrQTnpuWeU(width, height, this.f3785JMlC, getNanoTime());
            }
        }
        float fM3143RSAaY = this.f3746LdHgwGPDjtfZ.m3143RSAaY();
        if (fM3143RSAaY != 0.0f) {
            boolean z = ((double) fM3143RSAaY) < 0.0d;
            float fAbs = Math.abs(fM3143RSAaY);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i11 = 0; i11 < childCount; i11++) {
                MotionController motionController7 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i11));
                if (!Float.isNaN(motionController7.f3682DjtfZs)) {
                    for (int i12 = 0; i12 < childCount; i12++) {
                        MotionController motionController8 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i12));
                        if (!Float.isNaN(motionController8.f3682DjtfZs)) {
                            fMin = Math.min(fMin, motionController8.f3682DjtfZs);
                            fMax = Math.max(fMax, motionController8.f3682DjtfZs);
                        }
                    }
                    while (i < childCount) {
                        MotionController motionController9 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i));
                        if (!Float.isNaN(motionController9.f3682DjtfZs)) {
                            motionController9.f3708zyhKq = 1.0f / (1.0f - fAbs);
                            if (z) {
                                motionController9.f3699qkFVOXoB = fAbs - (((fMax - motionController9.f3682DjtfZs) / (fMax - fMin)) * fAbs);
                            } else {
                                motionController9.f3699qkFVOXoB = fAbs - (((motionController9.f3682DjtfZs - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i++;
                    }
                    return;
                }
                float fM2989zyhKq = motionController7.m2989zyhKq();
                float fM2979RSAaYbLdHgwGP = motionController7.m2979RSAaYbLdHgwGP();
                float f = z ? fM2979RSAaYbLdHgwGP - fM2989zyhKq : fM2979RSAaYbLdHgwGP + fM2989zyhKq;
                fMin2 = Math.min(fMin2, f);
                fMax2 = Math.max(fMax2, f);
            }
            while (i < childCount) {
                MotionController motionController10 = (MotionController) this.f3727RSAaYbLdHg.get(getChildAt(i));
                float fM2989zyhKq2 = motionController10.m2989zyhKq();
                float fM2979RSAaYbLdHgwGP2 = motionController10.m2979RSAaYbLdHgwGP();
                float f2 = z ? fM2979RSAaYbLdHgwGP2 - fM2989zyhKq2 : fM2979RSAaYbLdHgwGP2 + fM2989zyhKq2;
                motionController10.f3708zyhKq = 1.0f / (1.0f - fAbs);
                motionController10.f3699qkFVOXoB = fAbs - (((f2 - fMin2) * fAbs) / (fMax2 - fMin2));
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m3066JMlC() {
        boolean z;
        float fSignum = Math.signum(this.f3736x30d4d93a - this.f3731hKqkFVOXoB);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f3791tfZsNJMlCixm;
        float interpolation = this.f3731hKqkFVOXoB + (!(interpolator instanceof StopLogic) ? (((nanoTime - this.f3798jtfZsNJMl) * fSignum) * 1.0E-9f) / this.f3785JMlC : 0.0f);
        if (this.f3743AaYbLdH) {
            interpolation = this.f3736x30d4d93a;
        }
        if ((fSignum <= 0.0f || interpolation < this.f3736x30d4d93a) && (fSignum > 0.0f || interpolation > this.f3736x30d4d93a)) {
            z = false;
        } else {
            interpolation = this.f3736x30d4d93a;
            z = true;
        }
        if (interpolator != null && !z) {
            interpolation = this.f3796oBRSAaYbLdHgwGPD ? interpolator.getInterpolation((nanoTime - this.f3750kFVOXoBRSAaY) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f3736x30d4d93a) || (fSignum <= 0.0f && interpolation <= this.f3736x30d4d93a)) {
            interpolation = this.f3736x30d4d93a;
        }
        this.f3788DjtfZsNJ = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f3769YbLdHgwG;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f = interpolation;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = (MotionController) this.f3727RSAaYbLdHg.get(childAt);
            if (motionController != null) {
                motionController.m2990AaYbLdHgwGPDjtfZ(childAt, f, nanoTime2, this.f3784sNJMlCi);
            }
        }
        if (this.f3766qkFVOXoBRSAaY) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m3067Cixm() {
        this.f3755fZsNJMlCixm.m3094qkFVOXoBRSAaY();
        invalidate();
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public void m3068bLdHgwGPDjtfZs(int i, int i2, int i3) {
        setState(TransitionState.SETUP);
        this.f3763Cixm = i;
        this.f3735 = -1;
        this.f3779MlCixm = -1;
        ConstraintLayoutStates constraintLayoutStates = this.f4170Cixm;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m3324RSAaYb(i, i2, i3);
            return;
        }
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            motionScene.m3135fZsNJMl(i).m3348lCixm(this);
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m3069fZsNJMl(int i, View... viewArr) {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene != null) {
            motionScene.m3172Cixm(i, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public void m3070oBRSAaYbLdHgwGPD() {
        MotionScene motionScene = this.f3746LdHgwGPDjtfZ;
        if (motionScene == null) {
            return;
        }
        if (motionScene.m3165jtfZsNJMlC(this, this.f3763Cixm)) {
            requestLayout();
            return;
        }
        int i = this.f3763Cixm;
        if (i != -1) {
            this.f3746LdHgwGPDjtfZ.m3134RSAaYb(this, i);
        }
        if (this.f3746LdHgwGPDjtfZ.m3152YbLdHgwGPDjtfZsN()) {
            this.f3746LdHgwGPDjtfZ.m3140zyhKq();
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public MotionController m3071oBRSAaYb(int i) {
        return (MotionController) this.f3727RSAaYbLdHg.get(findViewById(i));
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public void m3072jtfZsNJMl(int i, boolean z, float f) {
        TransitionListener transitionListener = this.f3765xm;
        if (transitionListener != null) {
            transitionListener.mo3003ixm(this, i, z, f);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f3737lCixm;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TransitionListener) it.next()).mo3003ixm(this, i, z, f);
            }
        }
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public void m3073x9b5a29ab(int i) {
        if (isAttachedToWindow()) {
            m3048JMlC(i, -1, -1);
            return;
        }
        if (this.f3732lCixm == null) {
            this.f3732lCixm = new StateCache();
        }
        this.f3732lCixm.m3103RSAaYb(i);
    }

    public void setTransition(MotionScene.Transition transition) {
        this.f3746LdHgwGPDjtfZ.m3155sNJMlCixm(transition);
        setState(TransitionState.SETUP);
        if (this.f3763Cixm == this.f3746LdHgwGPDjtfZ.m3153RSAaYbLdHgwGP()) {
            this.f3731hKqkFVOXoB = 1.0f;
            this.f3734EcrQTnpuW = 1.0f;
            this.f3736x30d4d93a = 1.0f;
        } else {
            this.f3731hKqkFVOXoB = 0.0f;
            this.f3734EcrQTnpuW = 0.0f;
            this.f3736x30d4d93a = 0.0f;
        }
        this.f3798jtfZsNJMl = transition.m3204hKqkFVOX(1) ? -1L : getNanoTime();
        int iM3162LdHgwGPDjtfZsNJM = this.f3746LdHgwGPDjtfZ.m3162LdHgwGPDjtfZsNJM();
        int iM3153RSAaYbLdHgwGP = this.f3746LdHgwGPDjtfZ.m3153RSAaYbLdHgwGP();
        if (iM3162LdHgwGPDjtfZsNJM == this.f3735 && iM3153RSAaYbLdHgwGP == this.f3779MlCixm) {
            return;
        }
        this.f3735 = iM3162LdHgwGPDjtfZsNJM;
        this.f3779MlCixm = iM3153RSAaYbLdHgwGP;
        this.f3746LdHgwGPDjtfZ.m3171VOXoBRSAaYb(iM3162LdHgwGPDjtfZsNJM, iM3153RSAaYbLdHgwGP);
        this.f3755fZsNJMlCixm.m3088RSAaYb(this.f4160VOXoBRSAa, this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3735), this.f3746LdHgwGPDjtfZ.m3135fZsNJMl(this.f3779MlCixm));
        this.f3755fZsNJMlCixm.m3091puWeUzyhK(this.f3735, this.f3779MlCixm);
        this.f3755fZsNJMlCixm.m3094qkFVOXoBRSAaY();
        m3067Cixm();
    }
}
