package com.dev47apps.obsdroidcam;

import android.app.KeyguardManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.interpolator.view.animation.fW.mrAGnRyiK;
import androidx.media3.exoplayer.scheduler.NPr.gjAQHubsYQ;
import com.dev47apps.obsdroidcam.core.Server;
import com.dev47apps.obsdroidcam.core.lCixm;
import com.dev47apps.obsdroidcam.core.oBRSAaY;
import com.dev47apps.obsdroidcam.core.qkFVOXoBRSAaY;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends F4 implements View.OnClickListener {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public SurfaceView f17274vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public TextView f17276RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public float f17277yhKqkFVOXoB;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Button f17281;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public TextView f17284Cixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public KeyguardManager f17287zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public View f17288LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public String f17289kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public TextView f17290SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public TextView f17291x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public C2584Cixm f17292YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public TextView f17293Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public C2461bLdHgwGPDj f17295sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Button f17297YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public TextView f17299zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public TextView f17301MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public View f17302ixm;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public float f17304Cixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public SeekBar f17307Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public View f17308Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public View f17309tfZsNJMlCixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final C1966sNJMlC f17285OXoBRS = new C1966sNJMlC(this);

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final ServiceConnectionC0536di f17283xb13f1487 = new ServiceConnectionC0536di(this.f16843ZsNJMlCixm);

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final HgwGPDjtfZsNJMl f17306VOXoBRSAaYb = new HgwGPDjtfZsNJMl(this);

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean f17303JMlC = false;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public boolean f17280EcrQTnpuW = false;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f17278hKqkFVOXoB = false;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f17312jtfZsNJMl = false;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int f17282x30d4d93a = 0;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f17286AaYbLdH = 0;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f17311oBRSAaYb = 0;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f17296xm = 0;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final SeekBar.OnSeekBarChangeListener f17298qkFVOXoB = new zyhKqkFVOX();

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public Runnable f17279fZsNJMlCixm = new Runnable() { // from class: com.dev47apps.obsdroidcam.w4
        @Override // java.lang.Runnable
        public final void run() {
            this.f20214hKqkFVOX.m18176MlCixm(true);
        }
    };

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public Runnable f17300sNJMlC = new Runnable() { // from class: com.dev47apps.obsdroidcam.x4
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.m18152EcrQTnpuWeUz(this.f20279hKqkFVOX);
        }
    };

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public C1966sNJMlC.zyhKqkFVOX f17294HgwGPDjtf = new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.b4
        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void mo19696zyhKqkFVOX(int i) {
            MainActivity.m18149sNJMlCixm(this.f18451zyhKqkFVOX, i);
        }
    };

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public C1966sNJMlC.zyhKqkFVOX f17310oBRSAaYbLdHgwGPD = new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.c4
        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final void mo19696zyhKqkFVOX(int i) {
            MainActivity.m18143ZsNJMlCixm(this.f18506zyhKqkFVOX, i);
        }
    };

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f17275yhKqkFVOX = 0;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public Runnable f17305bLdHgwGPDjtfZs = new Runnable() { // from class: com.dev47apps.obsdroidcam.d4
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.m18132lCixm(this.f18794hKqkFVOX);
        }
    };

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.MainActivity$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f17316zyhKqkFVOX = 0;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f17313EcrQTnpuWeUzy = 0;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f17315ixm = false;

        public zyhKqkFVOX() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.f17316zyhKqkFVOX = i;
            if (this.f17315ixm && i > 0 && z) {
                this.f17313EcrQTnpuWeUzy = i;
                this.f17315ixm = false;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (this.f17316zyhKqkFVOX <= 80 || this.f17313EcrQTnpuWeUzy >= 16) {
                seekBar.setProgress(0);
            } else {
                MainActivity.this.m18167Cixm();
                MainActivity mainActivity = MainActivity.this;
                if (mainActivity.f17303JMlC) {
                    mainActivity.m18180tfZsNJMlCixm();
                    MainActivity.this.m18163RSAaYbLdHg();
                }
            }
            this.f17313EcrQTnpuWeUzy = 0;
            this.f17315ixm = true;
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static double m18131hKqkFVOXoB(MotionEvent motionEvent) {
        try {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return Math.sqrt((x * x) + (y * y));
        } catch (Exception unused) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            return Math.sqrt((x2 * x2) + (y2 * y2));
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static /* synthetic */ void m18132lCixm(MainActivity mainActivity) {
        mainActivity.f17281.setText(R.string.need_help);
        mainActivity.f17281.setVisibility(0);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ void m18137VOXoBRSAa(MainActivity mainActivity, int i) {
        if (i == 1) {
            mainActivity.m18173Cixm(R.id.btn_pro);
        } else {
            mainActivity.f16843ZsNJMlCixm.sendEmptyMessage(8);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static /* synthetic */ boolean m18139XoBRSAaYbLdHgw(MainActivity mainActivity, View view, MotionEvent motionEvent) {
        if (mainActivity.f17296xm != 2) {
            return false;
        }
        mainActivity.m18179Cixm(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static /* synthetic */ void m18140zyhKqkFVO(MainActivity mainActivity, int i) {
        mainActivity.m18178JMlC();
        if (i == 1) {
            mainActivity.f17312jtfZsNJMl = true;
            mainActivity.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static /* synthetic */ void m18143ZsNJMlCixm(MainActivity mainActivity, int i) {
        if (i == 0) {
            mainActivity.m18178JMlC();
        } else {
            mainActivity.f17283xb13f1487.m20063Cixm(16, 10, 0, null);
            mainActivity.m18171SAaYbLdH(R.id.action_settings);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static /* synthetic */ void m18149sNJMlCixm(MainActivity mainActivity, int i) {
        if (i == 0) {
            mainActivity.m18178JMlC();
        } else {
            mainActivity.f17283xb13f1487.m20063Cixm(16, 10, 0, null);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static /* synthetic */ void m18150Cixm(MainActivity mainActivity, int i) {
        if (i == 1) {
            mainActivity.f17295sNJMlCixm.m25809YbLdHgwGPDjtfZsN(4);
        } else if (i == 2) {
            mainActivity.m18173Cixm(R.id.btn_pro);
        } else {
            mainActivity.m18178JMlC();
            mainActivity.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(false);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* synthetic */ void m18152EcrQTnpuWeUz(MainActivity mainActivity) {
        if (mainActivity.f17303JMlC) {
            return;
        }
        if (mainActivity.f17286AaYbLdH != 0) {
            mainActivity.m18180tfZsNJMlCixm();
            return;
        }
        mainActivity.f17288LdHgwGPDjtfZ.setVisibility(4);
        mainActivity.f17309tfZsNJMlCixm.setVisibility(4);
        if (mainActivity.f17276RSAaYbLdHg.getVisibility() != 0) {
            mainActivity.f17308Cixm.setVisibility(4);
        } else {
            mainActivity.f17299zyhK.setVisibility(4);
            if (mainActivity.f17284Cixm.getVisibility() == 0) {
                mainActivity.f17284Cixm.setVisibility(8);
            }
            mainActivity.f17308Cixm.requestLayout();
        }
        mainActivity.f17306VOXoBRSAaYb.m22224zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static /* synthetic */ void m18154YbLdHgw(MainActivity mainActivity, int i) {
        if (i != 1) {
            mainActivity.f16843ZsNJMlCixm.sendEmptyMessage(8);
        } else {
            Settings.m18815DjtfZsNJMl(mainActivity.f16847hKqkFVOX, "rate_time", 9999999999000L);
            InfoActivity.m17717DjtfZs(mainActivity.f16847hKqkFVOX, mainActivity.f17289kFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static /* synthetic */ boolean m18160jtfZsNJMlC(final MainActivity mainActivity, View view) {
        if (mainActivity.f17283xb13f1487.m20027lCixm() == 0) {
            return false;
        }
        mainActivity.f17285OXoBRS.m24276xm(R.string.app_name, R.array.optionList, null, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.f4
            @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo19696zyhKqkFVOX(int i) {
                MainActivity.m18140zyhKqkFVO(this.f18992zyhKqkFVOX, i);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* synthetic */ void m18161hKqkFVOX(MainActivity mainActivity, int i) {
        Settings.m18826zyhKqkFVOX(mainActivity.f16847hKqkFVOX, "confirm_dim_0", true);
        mainActivity.m18178JMlC();
        mainActivity.m18180tfZsNJMlCixm();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        super.onActivityResult(i, i2, intent);
        if (i == 0 || i == 1) {
            if (i2 == 8) {
                m18173Cixm(R.id.btn_pro);
            }
            if (i2 == 5) {
                this.f17295sNJMlCixm.m25809YbLdHgwGPDjtfZsN(200);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            m18178JMlC();
            this.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(false);
            if (i2 == R.id.btn_load_reward_ad) {
                this.f16843ZsNJMlCixm.obtainMessage(201, 1, 0).sendToTarget();
                return;
            } else {
                if (i2 != 0) {
                    this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(i2);
                    return;
                }
                return;
            }
        }
        if (intent == null || (stringExtra = intent.getStringExtra("authAccount")) == null || stringExtra.length() <= 0) {
            this.f16843ZsNJMlCixm.sendEmptyMessage(7);
            this.f17283xb13f1487.m20063Cixm(16, 10, 0, null);
            return;
        }
        int iIndexOf = stringExtra.indexOf(32);
        if (iIndexOf > 0) {
            stringExtra = stringExtra.substring(0, iIndexOf);
        }
        Settings.m18818ixm(this, "acc8", stringExtra);
        m18169LdHgwGPDjtfZ(stringExtra);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m18173Cixm(view.getId());
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f17311oBRSAaYb != 3) {
            this.f16843ZsNJMlCixm.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.e4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18876hKqkFVOX.f17295sNJMlCixm.m25808ixm();
                }
            }, 50L);
            m17433xm();
        }
    }

    @Override // com.dev47apps.obsdroidcam.F4, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InvocationTargetException {
        gjAQHubsYQ.SALcerXARjFpJI.invoke(null, this, bundle);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.f17296xm == 2) {
            getMenuInflater().inflate(R.menu.menu2, menu);
        } else {
            getMenuInflater().inflate(R.menu.menu, menu);
            menu.findItem(R.id.action_hd_reward).setVisible(this.f17311oBRSAaYb == 0 && this.f17295sNJMlCixm.f23389zyhKqkFVOX);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.f17296xm == 2) {
            m18173Cixm(R.id.stop_button);
            return true;
        }
        if (i == 24) {
            if (this.f17296xm == 2) {
                this.f17283xb13f1487.m20064jtfZsNJMlC(1.0f);
                return true;
            }
        } else if (i == 25 && this.f17296xm == 2) {
            this.f17283xb13f1487.m20034zyhKqkFVO(1.0f);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (m18171SAaYbLdH(menuItem.getItemId())) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onPause() throws IllegalAccessException, InvocationTargetException {
        mrAGnRyiK.yXyPSWvsSPnG.invoke(null, this);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            UB.m18949jtfZsNJMlC(strArr[i2], "=", Integer.valueOf(iArr[i2]));
        }
        if (this.f17311oBRSAaYb == 1 && F4.m17423zyhKqkFVOX(this)) {
            UB.m18943fZsNJMl("Notification access missing, turning off Background Streaming");
            Settings.m18826zyhKqkFVOX(this, "bg_stream", false);
        }
        if (F4.m17421DjtfZsNJMl(this, F4.f16837Cixm)) {
            this.f17301MlCixm.setVisibility(8);
            this.f17311oBRSAaYb = 3;
            m17427sNJMlCixm();
        }
    }

    @Override // android.app.Activity
    public void onResume() throws IllegalAccessException, InvocationTargetException {
        gjAQHubsYQ.coms.invoke(null, this);
    }

    @Override // android.app.Activity
    public void onStart() throws IllegalAccessException, InvocationTargetException {
        gjAQHubsYQ.WrQOPfc.invoke(null, this);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m18162vIEcrQTnpuWeU(String str, String str2, String str3, String str4) {
        lCixm.m19843jtfZsNJMlC("https://dev47apps.com/" + new String(UB.f17866qkFVOXoB), this.f17283xb13f1487.f18839zyhKqkFVO, new String(UB.f17865RSAaYbLdHgwGP) + str3 + '&' + new String(UB.f17862EcrQTnpuWeU) + str4 + '&' + new String(UB.f17864DjtfZsNJMl) + str + '&' + new String(UB.f17875zyhKqkFVOX) + str2 + '&' + new String(UB.f17874OXoBRSAaYbL) + this.f16844EcrQTnpuWeUz.packageName, new lCixm.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.m4
            @Override // com.dev47apps.obsdroidcam.core.lCixm.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo17162zyhKqkFVOX(int i, String str5, String str6) {
                MainActivity mainActivity = this.f19516zyhKqkFVOX;
                mainActivity.f16843ZsNJMlCixm.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.o4
                    @Override // java.lang.Runnable
                    public final void run() {
                        mainActivity.m18172x6428a58a(i, str5, str6);
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void m18163RSAaYbLdHg() {
        this.f16843ZsNJMlCixm.removeCallbacks(this.f17300sNJMlC);
        if (this.f17303JMlC) {
            return;
        }
        Handler handler = this.f16843ZsNJMlCixm;
        Runnable runnable = this.f17300sNJMlC;
        int i = this.f17286AaYbLdH;
        handler.postDelayed(runnable, i > 0 ? i : 96000L);
    }

    @Override // com.dev47apps.obsdroidcam.F4
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo17424DjtfZs(Message message) {
        int i = message.what;
        if (i == 2) {
            this.f17276RSAaYbLdHg.setCompoundDrawablesRelativeWithIntrinsicBounds(F4.f16833EcrQTnpuWeU[this.f17283xb13f1487.m20045sNJMlCixm()], 0, 0, 0);
        } else if (i == 12) {
            if (this.f17283xb13f1487.m20027lCixm() == 0) {
                if (Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "lldI") == 0) {
                    this.f17292YbLdHgwGPDjtfZsN.m26066DjtfZs();
                }
                if (Settings.m18813lCixm(this.f16847hKqkFVOX, "iiiL", false)) {
                    this.f17297YbLdHgwG.setText(R.string.verify);
                } else {
                    this.f17295sNJMlCixm.m25806RSAaYbLdHgwGP(200);
                }
                this.f17297YbLdHgwG.setVisibility(0);
            } else {
                this.f17297YbLdHgwG.setVisibility(8);
                this.f17295sNJMlCixm.f23389zyhKqkFVOX = false;
            }
            invalidateOptionsMenu();
            m18178JMlC();
            if (this.f17311oBRSAaYb == 1) {
                this.f17311oBRSAaYb = 5;
            }
        } else if (i == 15) {
            int i2 = message.arg1;
            if (i2 == C2584Cixm.f23596YbLdHgwGPDjtfZsN) {
                this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
            } else if (i2 == C2584Cixm.f23588DjtfZs) {
                C2584Cixm.RSAaYb rSAaYb = (C2584Cixm.RSAaYb) message.obj;
                if (rSAaYb.f23609ixm) {
                    this.f17285OXoBRS.m24272qkFVOXoB(R.string.restore_fail_title, R.string.restore_fail_text_ios, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.h4
                        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final void mo19696zyhKqkFVOX(int i3) {
                            InfoActivity.m17717DjtfZs(this.f19103zyhKqkFVOX.f16847hKqkFVOX, "https://play.google.com/store/account/orderhistory");
                        }
                    });
                } else {
                    String[] strArr = C2584Cixm.f23598OXoBRSAaYbL;
                    int i3 = message.arg2;
                    m18162vIEcrQTnpuWeU(strArr[i3], rSAaYb.f23608EcrQTnpuWeUzy, rSAaYb.f23610zyhKqkFVOX, C2584Cixm.f23592DjtfZsNJMl[i3]);
                }
            } else if (i2 == C2584Cixm.f23589fZsNJMl) {
                int i4 = message.arg2;
                m18165(200, "not-null");
                if (i4 == C2584Cixm.f23593RSAaYbLdHgwGP) {
                    this.f17285OXoBRS.m24269lCixm(new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.i4
                        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final void mo19696zyhKqkFVOX(int i5) {
                            this.f19175zyhKqkFVOX.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23599zyhKqkFVOX);
                        }
                    });
                } else if (i4 == C2584Cixm.f23597zyhKq) {
                    m18173Cixm(R.id.btn_pro);
                } else if (this.f17297YbLdHgwG.getText().equals(this.f16847hKqkFVOX.getString(R.string.verify))) {
                    this.f17285OXoBRS.m24267DjtfZs(R.string.license_warn_title, R.string.license_warn_text);
                }
            }
        } else if (i != 25) {
            if (i == 32) {
                this.f16843ZsNJMlCixm.removeMessages(32);
                this.f16843ZsNJMlCixm.removeMessages(36);
                if (this.f17296xm == 2) {
                    this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
                    this.f17306VOXoBRSAaYb.m22222AaYbLdHgwGPDjtfZ();
                }
            } else if (i == 36) {
                this.f16843ZsNJMlCixm.removeMessages(36);
                if (this.f17296xm == 2) {
                    if (message.arg2 != 1) {
                        this.f17306VOXoBRSAaYb.m22227hKqkFVOX();
                    } else if (this.f17306VOXoBRSAaYb.m22225VOXoBRSAaYb()) {
                        this.f17283xb13f1487.m20058qkFVOXoBRSAaY();
                    }
                }
            } else if (i != 64) {
                if (i == 4) {
                    this.f17283xb13f1487.m20037ZsNJMlCixm(new Intent(this, (Class<?>) DroidcamService.class), this.f16847hKqkFVOX);
                } else if (i == 5) {
                    int i5 = message.arg1;
                    int i6 = message.arg2;
                    this.f17285OXoBRS.m24275zyhKq(i5, i6, (String) message.obj, i6 == R.string.e_legacy_app ? new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.g4
                        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final void mo19696zyhKqkFVOX(int i7) {
                            MainActivity mainActivity = this.f19033zyhKqkFVOX;
                            InfoActivity.m17717DjtfZs(mainActivity.f16847hKqkFVOX, mainActivity.f17289kFVOXoBRSAaY);
                        }
                    } : null);
                } else if (i == 7) {
                    finish();
                } else if (i != 8) {
                    switch (i) {
                        case 200:
                            if (message.arg1 == 0 && this.f17311oBRSAaYb == 0 && this.f17296xm == 1) {
                                this.f17295sNJMlCixm.m25813zyhKqkFVOX(true);
                                this.f17295sNJMlCixm.m25802EcrQTnpuWeU();
                            }
                            break;
                        case 201:
                            m18164EcrQTnpuW(message.arg1);
                            break;
                        case AD_CONSUMED_VALUE:
                            this.f16843ZsNJMlCixm.sendEmptyMessage(4);
                            break;
                        default:
                            return false;
                    }
                } else {
                    this.f16843ZsNJMlCixm.removeMessages(8);
                    if (this.f17303JMlC) {
                        m18180tfZsNJMlCixm();
                    }
                    m18177ixm();
                }
            } else if (this.f17303JMlC) {
                m18180tfZsNJMlCixm();
            } else if (this.f17306VOXoBRSAaYb.m22225VOXoBRSAaYb()) {
                this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
            } else if (this.f17288LdHgwGPDjtfZ.getVisibility() != 0) {
                this.f17288LdHgwGPDjtfZ.setVisibility(0);
                this.f17309tfZsNJMlCixm.setVisibility(0);
                if (this.f17276RSAaYbLdHg.getVisibility() != 0) {
                    this.f17308Cixm.setVisibility(0);
                } else {
                    if (this.f17299zyhK.getVisibility() == 4) {
                        this.f17299zyhK.setVisibility(0);
                    }
                    this.f17308Cixm.requestLayout();
                }
            } else {
                UB.m18949jtfZsNJMlC("auto focus");
                this.f17283xb13f1487.m20056jtfZsNJMlC(false);
            }
        } else if (!UB.m18944lCixm().equals(message.obj)) {
            this.f16839lCixm = this.f16842zyhKqkFVO;
        }
        return true;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public void m18164EcrQTnpuW(int i) {
        this.f17285OXoBRS.m24268EcrQTnpuWeU();
        if (i == -1) {
            Toast.makeText(this.f16847hKqkFVOX, R.string.e_ad_request, 0).show();
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 4) {
                    this.f17295sNJMlCixm.m25801DjtfZs();
                    this.f17283xb13f1487.m20063Cixm(16, 12, 0, null);
                    return;
                }
                if (this.f17296xm == 2) {
                    this.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(false);
                    m18178JMlC();
                }
                if (C2461bLdHgwGPDj.m25796puWeUzyhK(this.f16847hKqkFVOX) <= 0 || this.f17311oBRSAaYb != 0) {
                    return;
                }
                this.f17311oBRSAaYb = 6;
                return;
            }
            if (!Settings.m18821zyhKqkFVOX(this.f16847hKqkFVOX, true)) {
                this.f17295sNJMlCixm.m25809YbLdHgwGPDjtfZsN(201);
                return;
            }
        }
        if (!Settings.m18821zyhKqkFVOX(this.f16847hKqkFVOX, true)) {
            this.f17285OXoBRS.m24267DjtfZs(R.string.e_ad_request, R.string.e_insufficient_consent);
            return;
        }
        if (this.f17295sNJMlCixm.m25805DjtfZsNJMl()) {
            this.f17285OXoBRS.m24273ixm(this.f16847hKqkFVOX);
            this.f17295sNJMlCixm.m25806RSAaYbLdHgwGP(201);
        } else {
            if (!this.f17295sNJMlCixm.m25811xm()) {
                this.f17285OXoBRS.m24273ixm(this.f16847hKqkFVOX);
                this.f17295sNJMlCixm.m25812OXoBRSAaYbL();
                return;
            }
            this.f17295sNJMlCixm.m25807qkFVOXoB();
            Bundle bundle = new Bundle();
            bundle.putString("ad_format", "rewarded");
            this.f17283xb13f1487.m20046Cixm("ad_impression", bundle);
            this.f17278hKqkFVOXoB = true;
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m18165(int i, String str) {
        long j;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 0 || i > 299) {
            int iM18811fZsNJMl = Settings.m18811fZsNJMl(this.f16847hKqkFVOX, "op2232");
            long jM18822YbLdHgwGPDjtfZsN = jCurrentTimeMillis - Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "a_time");
            if (iM18811fZsNJMl > 1) {
                j = 604000088;
                this.f17297YbLdHgwG.setVisibility(0);
                this.f17285OXoBRS.m24267DjtfZs(R.string.license_warn_title, R.string.license_warn_text);
            } else {
                j = 604000088;
            }
            if (iM18811fZsNJMl < 3 || jM18822YbLdHgwGPDjtfZsN < j) {
                if (iM18811fZsNJMl == 0) {
                    Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + 180800176);
                    this.f17283xb13f1487.m20042YbLdHgwGPDjtfZsN(12);
                }
                Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, "op2232", iM18811fZsNJMl + 1);
                this.f16843ZsNJMlCixm.sendEmptyMessageDelayed(12, 500L);
                return;
            }
            str2 = null;
        } else {
            str2 = str;
            j = 604000088;
        }
        int iM17428RSAaYbLdHgwGP = m17428RSAaYbLdHgwGP(str2);
        if (iM17428RSAaYbLdHgwGP > 0) {
            long jM20027lCixm = this.f17283xb13f1487.m20027lCixm();
            long j2 = jCurrentTimeMillis - jM20027lCixm;
            Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, "op2232", 0);
            if (jM20027lCixm > 0 && this.f17312jtfZsNJMl && j2 > 90400088) {
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + 124416002000L);
                this.f17281.setVisibility(4);
                Toast.makeText(this.f16847hKqkFVOX, R.string.ok, 0).show();
            } else if (jM20027lCixm <= 0 || j2 <= 2619260888L || iM17428RSAaYbLdHgwGP == C2584Cixm.f23591lCixm || iM17428RSAaYbLdHgwGP == C2584Cixm.f23595puWeUzyhK) {
                if (jM20027lCixm == 0) {
                    Settings.m18827oBRSAaY(this.f16847hKqkFVOX, jCurrentTimeMillis);
                    Toast.makeText(this.f16847hKqkFVOX, R.string.ok, 0).show();
                }
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + j);
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "rate_time", jCurrentTimeMillis);
                this.f17295sNJMlCixm.m25813zyhKqkFVOX(false);
                this.f17295sNJMlCixm.f23389zyhKqkFVOX = false;
            } else {
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + 31104000500L);
            }
        } else {
            Settings.m18820puWeUzyhK(this.f16847hKqkFVOX);
            if (str2 != null) {
                Settings.m18826zyhKqkFVOX(this.f16847hKqkFVOX, "iiiL", false);
                if (i == 201) {
                    this.f17292YbLdHgwGPDjtfZsN.m26067fZsNJMl(str2);
                }
            }
        }
        this.f17283xb13f1487.m20042YbLdHgwGPDjtfZsN(12);
        this.f16843ZsNJMlCixm.sendEmptyMessageDelayed(12, 500L);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public void m18166x30d4d93a() {
        int i;
        String str;
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzyM20026OXoBRS = this.f17283xb13f1487.m20026OXoBRS();
        StringBuilder sb = new StringBuilder();
        int paintFlags = this.f17299zyhK.getPaintFlags();
        int iM20065Cixm = this.f17283xb13f1487.m20065Cixm();
        if (iM20065Cixm != 0) {
            i = paintFlags | 8;
            this.f17299zyhK.setOnClickListener(this);
            sb.append(String.format(Locale.US, "http://%1$d.%2$d.%3$d.%4$d:%5$s", Integer.valueOf(iM20065Cixm & 255), Integer.valueOf((iM20065Cixm >> 8) & 255), Integer.valueOf((iM20065Cixm >> 16) & 255), Integer.valueOf((iM20065Cixm >> 24) & 255), Settings.m18817qkFVOXoB(this.f16847hKqkFVOX, "app_port", "4747")));
        } else if (ecrQTnpuWeUzyM20026OXoBRS == null || ecrQTnpuWeUzyM20026OXoBRS.f18714LdHgwGPDjtfZsNJM <= 0) {
            i = paintFlags & (-9);
            this.f17299zyhK.setOnClickListener(null);
            sb.append(this.f16847hKqkFVOX.getString(R.string.no_network));
        } else {
            i = paintFlags | 8;
            this.f17299zyhK.setOnClickListener(this);
            sb.append(String.format(Locale.US, "http://127.0.0.1:%1$d", Integer.valueOf(ecrQTnpuWeUzyM20026OXoBRS.f18714LdHgwGPDjtfZsNJM)));
        }
        this.f17299zyhK.setPaintFlags(i);
        this.f17299zyhK.setText(sb.toString());
        this.f17299zyhK.setVisibility(0);
        if (ecrQTnpuWeUzyM20026OXoBRS == null || (str = ecrQTnpuWeUzyM20026OXoBRS.f18700zyhKqkFVO) == null) {
            this.f17290SAaYbLdH.setVisibility(4);
        } else {
            this.f17290SAaYbLdH.setText(str);
            this.f17290SAaYbLdH.setVisibility(0);
        }
        if (Settings.m18813lCixm(this.f16847hKqkFVOX, "iiiiT", false)) {
            this.f17276RSAaYbLdHg.setCompoundDrawablesRelativeWithIntrinsicBounds(F4.f16833EcrQTnpuWeU[this.f17283xb13f1487.m20045sNJMlCixm()], 0, 0, 0);
            this.f17276RSAaYbLdHg.setVisibility(0);
        } else {
            this.f17276RSAaYbLdHg.setVisibility(8);
        }
        m18181jtfZsNJMl();
        this.f17281.setVisibility(4);
        oBRSAaY obrsaayM20033XoBRSAaYbLdHgw = this.f17283xb13f1487.m20033XoBRSAaYbLdHgw();
        if (obrsaayM20033XoBRSAaYbLdHgw == null || this.f17296xm != 1) {
            this.f17293Cixm.setVisibility(8);
        } else {
            this.f17293Cixm.setText("Video: " + obrsaayM20033XoBRSAaYbLdHgw.f18732RSAaYb + "x" + obrsaayM20033XoBRSAaYbLdHgw.f18747oBRSAaY + "\nFormat: " + this.f17283xb13f1487.m20041OXoBRSAa() + "\nAE FPS: " + obrsaayM20033XoBRSAaYbLdHgw.f18743jtfZsNJMlC + " - " + obrsaayM20033XoBRSAaYbLdHgw.f18744qkFVOXoBRSAaY);
            this.f17293Cixm.setVisibility(0);
            this.f16843ZsNJMlCixm.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.n4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19583hKqkFVOX.f17293Cixm.setVisibility(8);
                }
            }, 6700L);
        }
        this.f17308Cixm.setVisibility(0);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m18167Cixm() {
        this.f16843ZsNJMlCixm.removeCallbacks(this.f17279fZsNJMlCixm);
        this.f17291x6428a58a.setVisibility(8);
        this.f17307Cixm.setVisibility(8);
        this.f17302ixm.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public void m18168AaYbLdH() {
        char c;
        char c2;
        int i;
        byte[][] bArr = new byte[8][];
        StringBuilder sb = new StringBuilder();
        ServiceConnectionC0536di serviceConnectionC0536di = this.f17283xb13f1487;
        Server server = serviceConnectionC0536di.f18838RSAaY.f16715RSAaY;
        int i2 = server.f18567EcrQTnpuWeUz;
        if (i2 != 0) {
            this.f17301MlCixm.setText(this.f16847hKqkFVOX.getString(i2));
            return;
        }
        if (server.f18569LdHgwGPDjtfZsNJM) {
            sb.append(this.f16847hKqkFVOX.getString(R.string.app_stopped));
            sb.append("\n");
            this.f17281.setText(R.string.re_start);
            this.f17281.setVisibility(0);
            this.f16843ZsNJMlCixm.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.l4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19394hKqkFVOX.m18175zyhK();
                }
            }, 128L);
        } else {
            int iM20065Cixm = serviceConnectionC0536di.m20065Cixm();
            int iM25107EcrQTnpuWeUzy = AbstractC2172hKqkFVOX.m25107EcrQTnpuWeUzy(bArr);
            if (iM25107EcrQTnpuWeUzy == 0) {
                sb.append(this.f16847hKqkFVOX.getString(R.string.usb_only));
                sb.append("\n");
            } else {
                char c3 = 2;
                char c4 = 1;
                if (iM20065Cixm == 0) {
                    sb.append("WiFi: -\n");
                } else {
                    int i3 = 0;
                    while (i3 < iM25107EcrQTnpuWeUzy) {
                        byte[] bArr2 = bArr[i3];
                        if (AbstractC2172hKqkFVOX.m25109zyhKqkFVOX(bArr2, iM20065Cixm)) {
                            Locale locale = Locale.US;
                            Integer numValueOf = Integer.valueOf(bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            Integer numValueOf2 = Integer.valueOf(bArr2[c4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            Integer numValueOf3 = Integer.valueOf(bArr2[c3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            c = c3;
                            Integer numValueOf4 = Integer.valueOf(bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                            c2 = c4;
                            Object[] objArr = new Object[4];
                            objArr[0] = numValueOf;
                            objArr[c2] = numValueOf2;
                            objArr[c] = numValueOf3;
                            objArr[3] = numValueOf4;
                            sb.append(String.format(locale, "WiFi IP: %1$d.%2$d.%3$d.%4$d\n", objArr));
                            bArr2[0] = 0;
                        } else {
                            c = c3;
                            c2 = c4;
                        }
                        i3++;
                        c3 = c;
                        c4 = c2;
                    }
                }
                char c5 = c3;
                char c6 = c4;
                for (int i4 = 0; i4 < iM25107EcrQTnpuWeUzy; i4++) {
                    byte[] bArr3 = bArr[i4];
                    byte b = bArr3[0];
                    if (b != 0) {
                        Locale locale2 = Locale.US;
                        Integer numValueOf5 = Integer.valueOf(b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        Integer numValueOf6 = Integer.valueOf(bArr3[c6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        Integer numValueOf7 = Integer.valueOf(bArr3[c5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        Integer numValueOf8 = Integer.valueOf(bArr3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        Object[] objArr2 = new Object[4];
                        objArr2[0] = numValueOf5;
                        objArr2[c6] = numValueOf6;
                        objArr2[c5] = numValueOf7;
                        objArr2[3] = numValueOf8;
                        sb.append(String.format(locale2, "Device IP: %1$d.%2$d.%3$d.%4$d", objArr2));
                        sb.append("\n");
                    }
                }
            }
            if (iM20065Cixm != 0) {
                i = 0;
            } else if (!Settings.m18810RSAaYb(this.f16847hKqkFVOX)) {
                i = R.string.usb_setup;
            } else if (this.f17283xb13f1487.m20027lCixm() > 0) {
                i = R.string.settings_wifi;
            } else {
                i = 0;
            }
            if (i != 0) {
                this.f17281.setText(i);
                this.f17281.setVisibility(0);
            } else {
                this.f17281.setVisibility(4);
            }
            ServiceConnectionC0536di serviceConnectionC0536di2 = this.f17283xb13f1487;
            if (serviceConnectionC0536di2.f18838RSAaY.f16715RSAaY.f18571jtfZsNJMlC) {
                serviceConnectionC0536di2.m20042YbLdHgwGPDjtfZsN(7);
            }
        }
        sb.append(this.f16847hKqkFVOX.getResources().getString(R.string.app_port));
        sb.append(": ");
        sb.append(Settings.m18817qkFVOXoB(this.f16847hKqkFVOX, "app_port", "4747"));
        this.f17301MlCixm.setText(sb.toString());
        this.f17301MlCixm.setVisibility(0);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m18169LdHgwGPDjtfZ(String str) {
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void m18170kFVOXoBRSAaY(int i) {
        Window window = getWindow();
        if (i != 2) {
            if (!this.f17287zyhKq.isKeyguardLocked()) {
                if (Build.VERSION.SDK_INT >= 27) {
                    setTurnScreenOn(false);
                    setShowWhenLocked(false);
                } else {
                    window.clearFlags(2621440);
                }
            }
            window.clearFlags(128);
            return;
        }
        if (Build.VERSION.SDK_INT >= 27) {
            setTurnScreenOn(true);
            setShowWhenLocked(true);
        } else {
            window.addFlags(2621440);
        }
        if (Settings.m18813lCixm(this.f16847hKqkFVOX, "screen_on", true)) {
            window.addFlags(128);
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean m18171SAaYbLdH(int i) {
        switch (i) {
            case R.id.action_camera /* 2131296314 */:
                this.f17306VOXoBRSAaYb.m22217ixm(R.id.camera_swap_button);
                return true;
            case R.id.action_hd_reward /* 2131296319 */:
                m18173Cixm(R.id.upgrade_link);
                return true;
            case R.id.action_info /* 2131296321 */:
                Intent intent = new Intent(this, (Class<?>) InfoActivity.class);
                if (this.f17283xb13f1487.m20027lCixm() != 0) {
                    intent.putExtra("dev47apps:obsdroidcam:ctl1", -1);
                }
                startActivityForResult(intent, 1);
                return true;
            case R.id.action_settings /* 2131296327 */:
                Intent intent2 = new Intent(this, (Class<?>) Settings.class);
                intent2.putExtra("update_check", this.f16844EcrQTnpuWeUz.versionCode);
                if (this.f17283xb13f1487.m20027lCixm() != 0) {
                    intent2.putExtra("dev47apps:obsdroidcam:ctl1", -1);
                }
                startActivityForResult(intent2, 0);
                return true;
            case R.id.action_stop /* 2131296329 */:
                m18173Cixm(R.id.stop_button);
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m18172x6428a58a(int i, String str, String str2) {
        if (str == null || !(str.contains("wsidchk-form") || str.contains("spinner") || str.contains("window.location.reload"))) {
            m18165(i, str);
        } else {
            this.f16843ZsNJMlCixm.removeMessages(5);
            this.f17285OXoBRS.m24272qkFVOXoB(R.string.app_name, R.string.license_warn_text, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.p4
                @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19696zyhKqkFVOX(int i2) {
                    InfoActivity.m17717DjtfZs(this.f19778zyhKqkFVOX.f16847hKqkFVOX, "https://dev47apps.com/obs/connect-check.html");
                }
            });
        }
        this.f17312jtfZsNJMl = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m18173Cixm(int i) {
        switch (i) {
            case R.id.btn_app_settings /* 2131296401 */:
                this.f17281.setVisibility(4);
                if (this.f17281.getText().equals(this.f16847hKqkFVOX.getString(R.string.usb_setup))) {
                    Intent intent = new Intent(this, (Class<?>) InfoActivity.class);
                    intent.putExtra("usb:setup", 1);
                    startActivityForResult(intent, 1);
                } else if (this.f17281.getText().equals(this.f16847hKqkFVOX.getString(R.string.settings_wifi))) {
                    startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                } else if (this.f17281.getText().equals(this.f16847hKqkFVOX.getString(R.string.re_start))) {
                    this.f17283xb13f1487.m20063Cixm(16, 6, 0, null);
                } else if (this.f17281.getText().equals(this.f16847hKqkFVOX.getString(R.string.need_help))) {
                    Intent intent2 = new Intent(this.f16847hKqkFVOX, (Class<?>) InfoActivity.class);
                    intent2.putExtra("app:setup", 1);
                    startActivity(intent2);
                }
                break;
            case R.id.btn_perm_error /* 2131296413 */:
                Intent intent3 = new Intent(this, (Class<?>) IntroActivity.class);
                intent3.putExtra("perms:page", 1);
                startActivity(intent3);
                if (this.f17311oBRSAaYb == 3) {
                    this.f17311oBRSAaYb = 0;
                }
                break;
            case R.id.btn_pro /* 2131296414 */:
                this.f17278hKqkFVOXoB = true;
                this.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(true);
                Intent intent4 = new Intent(this, (Class<?>) IntroActivity.class);
                intent4.putExtra("getpro:page", 1);
                startActivityForResult(intent4, 3);
                break;
            case R.id.client_outdated_info /* 2131296442 */:
                this.f17285OXoBRS.m24274YbLdHgwGPDjtfZsN(this.f17284Cixm.getText().equals(this.f16847hKqkFVOX.getString(R.string.client_outdated)) ? R.string.e_legacy_client : R.string.e_legacy_plugin);
                break;
            case R.id.dim_button /* 2131296484 */:
                if (this.f17303JMlC || this.f17286AaYbLdH > 0 || Settings.m18813lCixm(this.f16847hKqkFVOX, "confirm_dim_0", false)) {
                    m18180tfZsNJMlCixm();
                } else {
                    this.f17285OXoBRS.m24272qkFVOXoB(R.string.app_name, R.string.dim_info, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.t4
                        @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public final void mo19696zyhKqkFVOX(int i2) {
                            MainActivity.m18161hKqkFVOX(this.f20026zyhKqkFVOX, i2);
                        }
                    });
                }
                break;
            case R.id.screen_lock_overlay /* 2131296768 */:
                m18176MlCixm(false);
                break;
            case R.id.settings_button /* 2131296790 */:
                if (!Settings.m18813lCixm(this.f16847hKqkFVOX, "confirm_stop", true)) {
                    this.f17310oBRSAaYbLdHgwGPD.mo19696zyhKqkFVOX(1);
                } else {
                    this.f17285OXoBRS.m24278zyhKqkFVOX(R.string.app_name, R.string.conn_stop, this.f17310oBRSAaYbLdHgwGPD);
                }
                break;
            case R.id.stop_button /* 2131296830 */:
                if (!Settings.m18813lCixm(this.f16847hKqkFVOX, "confirm_stop", true)) {
                    this.f17294HgwGPDjtf.mo19696zyhKqkFVOX(1);
                } else {
                    this.f17285OXoBRS.m24278zyhKqkFVOX(R.string.are_u_sure, R.string.conn_stop, this.f17294HgwGPDjtf);
                }
                break;
            case R.id.upgrade_link /* 2131296893 */:
                if (this.f17297YbLdHgwG.getVisibility() == 0 && this.f17297YbLdHgwG.getText().equals(this.f16847hKqkFVOX.getString(R.string.verify))) {
                    this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23597zyhKq);
                    this.f17297YbLdHgwG.setVisibility(4);
                } else {
                    this.f17278hKqkFVOXoB = true;
                    this.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(true);
                    Intent intent5 = new Intent(this, (Class<?>) IntroActivity.class);
                    intent5.putExtra("getpro:page", 1);
                    startActivityForResult(intent5, 3);
                }
                break;
            case R.id.wifi_remote_info /* 2131296910 */:
                InfoActivity.m17721jtfZsNJMlC(this.f16847hKqkFVOX, "DroidCam remote controls: " + this.f17299zyhK.getText().toString());
                break;
        }
        if (this.f17296xm == 2) {
            m18163RSAaYbLdHg();
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean m18174YbLdHgwG() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "x_time") > 260100030) {
            if (AbstractC0664gc.m20355zyhKqkFVOX(this.f16847hKqkFVOX.getPackageManager())) {
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "x_time", 260100030L);
                this.f17285OXoBRS.m24272qkFVOXoB(R.string.app_name, R.string.lp_detect, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.q4
                    @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo19696zyhKqkFVOX(int i) {
                        this.f19855zyhKqkFVOX.f16843ZsNJMlCixm.sendEmptyMessage(7);
                    }
                });
                this.f17283xb13f1487.m20037ZsNJMlCixm(null, this.f16847hKqkFVOX);
                this.f17283xb13f1487.m20046Cixm("lp_detect", null);
                return true;
            }
            Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "x_time", jCurrentTimeMillis);
        }
        if (jCurrentTimeMillis < this.f16846jtfZsNJMlC || jCurrentTimeMillis > this.f16839lCixm) {
            Settings.m18826zyhKqkFVOX(this.f16847hKqkFVOX, "client", true);
        }
        this.f17286AaYbLdH = Settings.f17736sNJMlCixm[Settings.m18809DjtfZs(this.f16847hKqkFVOX, "adII", 0)];
        this.f17282x30d4d93a = Settings.m18809DjtfZs(this.f16847hKqkFVOX, "ttAA", Settings.f17735YbLdHgwGPDjtfZsN);
        long jM18822YbLdHgwGPDjtfZsN = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "llugz");
        if (jM18822YbLdHgwGPDjtfZsN > 0) {
            this.f17285OXoBRS.m24272qkFVOXoB(R.string.app_name, R.string.update_warn, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.r4
                @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19696zyhKqkFVOX(int i) {
                    MainActivity mainActivity = this.f19937zyhKqkFVOX;
                    InfoActivity.m17717DjtfZs(mainActivity.f16847hKqkFVOX, mainActivity.f17289kFVOXoBRSAaY);
                }
            });
            if (jCurrentTimeMillis > jM18822YbLdHgwGPDjtfZsN) {
                return true;
            }
        }
        if (Settings.m18813lCixm(this.f16847hKqkFVOX, "iiiL", false)) {
            return false;
        }
        if (!Settings.m18821zyhKqkFVOX(this.f16847hKqkFVOX, true)) {
            long jM18822YbLdHgwGPDjtfZsN2 = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "c_time");
            long jM18822YbLdHgwGPDjtfZsN3 = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "dcxSCP");
            if (jM18822YbLdHgwGPDjtfZsN2 == 0) {
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "c_time", jCurrentTimeMillis);
                this.f17295sNJMlCixm.m25809YbLdHgwGPDjtfZsN(4);
                return true;
            }
            if (jM18822YbLdHgwGPDjtfZsN3 == 0) {
                jM18822YbLdHgwGPDjtfZsN3 = 90400088;
            }
            if (this.f17311oBRSAaYb == 0 && this.f17280EcrQTnpuW && jCurrentTimeMillis > jM18822YbLdHgwGPDjtfZsN2 + jM18822YbLdHgwGPDjtfZsN3) {
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "rate_time", jCurrentTimeMillis);
                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "c_time", jCurrentTimeMillis);
                this.f17285OXoBRS.m24277OXoBRSAaYbL(new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.s4
                    @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo19696zyhKqkFVOX(int i) {
                        MainActivity.m18150Cixm(this.f19980zyhKqkFVOX, i);
                    }
                });
                return true;
            }
        } else if (this.f17280EcrQTnpuW && this.f17295sNJMlCixm.m25804lCixm(jCurrentTimeMillis)) {
            Bundle bundle = new Bundle();
            bundle.putString("ad_format", "app-open");
            this.f17283xb13f1487.m20046Cixm("ad_impression", bundle);
            this.f17278hKqkFVOXoB = true;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean m18175zyhK() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM18822YbLdHgwGPDjtfZsN = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "rate_time");
        boolean zM18813lCixm = Settings.m18813lCixm(this.f16847hKqkFVOX, "iiiL", false);
        long jM18822YbLdHgwGPDjtfZsN2 = zM18813lCixm ? 2619260888L : Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "uuIIt");
        if (jM18822YbLdHgwGPDjtfZsN == 0) {
            Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "rate_time", jCurrentTimeMillis);
            return false;
        }
        if (jM18822YbLdHgwGPDjtfZsN2 < 90400088) {
            jM18822YbLdHgwGPDjtfZsN2 = 1208000176;
        }
        if (jCurrentTimeMillis < jM18822YbLdHgwGPDjtfZsN + jM18822YbLdHgwGPDjtfZsN2) {
            return false;
        }
        if (zM18813lCixm && this.f17297YbLdHgwG.getVisibility() != 8) {
            return false;
        }
        Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "rate_time", jCurrentTimeMillis);
        if (zM18813lCixm) {
            this.f17285OXoBRS.m24278zyhKqkFVOX(R.string.thanks_for_using, R.string.rate_prompt, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.j4
                @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19696zyhKqkFVOX(int i) {
                    MainActivity.m18154YbLdHgw(this.f19273zyhKqkFVOX, i);
                }
            });
            return true;
        }
        this.f17285OXoBRS.m24278zyhKqkFVOX(R.string.thanks_for_using, R.string.upgrade_pro, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.k4
            @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo19696zyhKqkFVOX(int i) {
                MainActivity.m18137VOXoBRSAa(this.f19331zyhKqkFVOX, i);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m18176MlCixm(boolean z) {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (z) {
            attributes.screenBrightness = 0.0f;
            this.f17291x6428a58a.setVisibility(4);
            this.f17307Cixm.setVisibility(4);
            this.f16843ZsNJMlCixm.removeCallbacks(this.f17279fZsNJMlCixm);
        } else if (attributes.screenBrightness == 0.0f) {
            attributes.screenBrightness = -1.0f;
            this.f17291x6428a58a.setVisibility(0);
            this.f17307Cixm.setVisibility(0);
            this.f16843ZsNJMlCixm.removeCallbacks(this.f17279fZsNJMlCixm);
            this.f16843ZsNJMlCixm.postDelayed(this.f17279fZsNJMlCixm, 2200L);
        }
        window.setAttributes(attributes);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0125  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0133  */
    /* JADX WARN: Code duplicated, block: B:42:0x0140  */
    /* JADX WARN: Code duplicated, block: B:43:0x0146  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0152  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a3  */
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m18177ixm() {
        long jCurrentTimeMillis;
        long jM18822YbLdHgwGPDjtfZsN;
        long jM18822YbLdHgwGPDjtfZsN2;
        int i;
        long j;
        int iM20049YbLdHgw = this.f17283xb13f1487.m20049YbLdHgw();
        UB.m18949jtfZsNJMlC("syncing: service state = " + iM20049YbLdHgw + " last state = " + this.f17296xm);
        if (iM20049YbLdHgw != 0) {
            if (iM20049YbLdHgw == 1) {
                this.f17283xb13f1487.f18838RSAaY.m17272EcrQTnpuWeUzy();
                this.f17274vIEcrQTnpuWeU.setVisibility(4);
                this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
                this.f17308Cixm.setVisibility(4);
                this.f17288LdHgwGPDjtfZ.setVisibility(4);
                this.f17309tfZsNJMlCixm.setVisibility(4);
                this.f16843ZsNJMlCixm.removeCallbacks(this.f17300sNJMlC);
                m17431AaYbLdHgwGPDjtfZ(-1);
                m18168AaYbLdH();
                if (this.f17296xm == 2) {
                    m18170kFVOXoBRSAaY(iM20049YbLdHgw);
                    this.f17295sNJMlCixm.m25813zyhKqkFVOX(true);
                }
            } else if (iM20049YbLdHgw == 2) {
                m17426lCixm();
                this.f17295sNJMlCixm.m25813zyhKqkFVOX(false);
                this.f17301MlCixm.setVisibility(8);
                this.f16840VOXoBRSAa.setVisibility(8);
                this.f17283xb13f1487.m20060zyhKqkFVOX(this.f17274vIEcrQTnpuWeU);
                this.f17274vIEcrQTnpuWeU.setVisibility(0);
                this.f17306VOXoBRSAaYb.m22222AaYbLdHgwGPDjtfZ();
                this.f17288LdHgwGPDjtfZ.setVisibility(0);
                this.f17309tfZsNJMlCixm.setVisibility(0);
                m18166x30d4d93a();
                m18163RSAaYbLdHg();
                m18178JMlC();
                m18170kFVOXoBRSAaY(iM20049YbLdHgw);
                this.f16843ZsNJMlCixm.removeCallbacks(this.f17305bLdHgwGPDjtfZs);
                if (this.f17296xm == 0) {
                    this.f16843ZsNJMlCixm.sendEmptyMessage(12);
                }
                if (this.f17286AaYbLdH > 0 && !this.f17303JMlC && this.f17287zyhKq.isKeyguardLocked()) {
                    this.f16843ZsNJMlCixm.postDelayed(this.f17300sNJMlC, 4080L);
                }
            } else if (iM20049YbLdHgw == 4) {
                this.f16843ZsNJMlCixm.sendEmptyMessage(7);
            } else if (iM20049YbLdHgw == 5) {
                this.f17283xb13f1487.f18838RSAaY.m17285qkFVOXoBRSAaY(this.f16844EcrQTnpuWeUz.signatures[0].toByteArray(), this.f16844EcrQTnpuWeUz.signatures[0].hashCode());
                if (this.f17283xb13f1487.m20049YbLdHgw() == 1) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jM18822YbLdHgwGPDjtfZsN = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "a_time");
                    jM18822YbLdHgwGPDjtfZsN2 = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "lldI");
                    if (this.f17283xb13f1487.m20027lCixm() > 2000000000000L) {
                        Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + 124416002000L);
                    }
                    if (this.f17283xb13f1487.m20027lCixm() < 90400088) {
                        if (jM18822YbLdHgwGPDjtfZsN2 == 0) {
                            this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
                        } else {
                            this.f16843ZsNJMlCixm.sendEmptyMessage(12);
                            if (jCurrentTimeMillis - jM18822YbLdHgwGPDjtfZsN2 > 604000088) {
                                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "lldI", 0L);
                            }
                        }
                    } else if (jCurrentTimeMillis > jM18822YbLdHgwGPDjtfZsN) {
                        this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
                    } else {
                        this.f16843ZsNJMlCixm.sendEmptyMessage(12);
                    }
                    m17433xm();
                    Handler handler = this.f16843ZsNJMlCixm;
                    Runnable runnable = this.f17305bLdHgwGPDjtfZs;
                    i = this.f17311oBRSAaYb;
                    if (i != 1 || i == 5) {
                        j = 5555;
                    } else {
                        j = 9008;
                    }
                    handler.postDelayed(runnable, j);
                    this.f17296xm = 0;
                    this.f17283xb13f1487.f18838RSAaY.m17272EcrQTnpuWeUzy();
                    this.f17274vIEcrQTnpuWeU.setVisibility(4);
                    this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
                    this.f17308Cixm.setVisibility(4);
                    this.f17288LdHgwGPDjtfZ.setVisibility(4);
                    this.f17309tfZsNJMlCixm.setVisibility(4);
                    this.f16843ZsNJMlCixm.removeCallbacks(this.f17300sNJMlC);
                    m17431AaYbLdHgwGPDjtfZ(-1);
                    m18168AaYbLdH();
                    if (this.f17296xm == 2) {
                        m18170kFVOXoBRSAaY(iM20049YbLdHgw);
                        this.f17295sNJMlCixm.m25813zyhKqkFVOX(true);
                    }
                }
            } else if (iM20049YbLdHgw == 6) {
                UB.m18949jtfZsNJMlC("waiting for stream start...");
                return;
            }
        } else if (!this.f17280EcrQTnpuW || !m18175zyhK()) {
            this.f17283xb13f1487.f18838RSAaY.m17285qkFVOXoBRSAaY(this.f16844EcrQTnpuWeUz.signatures[0].toByteArray(), this.f16844EcrQTnpuWeUz.signatures[0].hashCode());
            if (this.f17283xb13f1487.m20049YbLdHgw() == 1) {
                jCurrentTimeMillis = System.currentTimeMillis();
                jM18822YbLdHgwGPDjtfZsN = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "a_time");
                jM18822YbLdHgwGPDjtfZsN2 = Settings.m18822YbLdHgwGPDjtfZsN(this.f16847hKqkFVOX, "lldI");
                if (this.f17283xb13f1487.m20027lCixm() > 2000000000000L) {
                    Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "a_time", jCurrentTimeMillis + 124416002000L);
                }
                if (this.f17283xb13f1487.m20027lCixm() < 90400088) {
                    if (jM18822YbLdHgwGPDjtfZsN2 == 0) {
                        this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
                    } else {
                        this.f16843ZsNJMlCixm.sendEmptyMessage(12);
                        if (jCurrentTimeMillis - jM18822YbLdHgwGPDjtfZsN2 > 604000088) {
                            Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "lldI", 0L);
                        }
                    }
                } else if (jCurrentTimeMillis > jM18822YbLdHgwGPDjtfZsN) {
                    this.f17292YbLdHgwGPDjtfZsN.m26069RSAaYbLdHgwGP(C2584Cixm.f23594qkFVOXoB);
                } else {
                    this.f16843ZsNJMlCixm.sendEmptyMessage(12);
                }
                m17433xm();
                Handler handler2 = this.f16843ZsNJMlCixm;
                Runnable runnable2 = this.f17305bLdHgwGPDjtfZs;
                i = this.f17311oBRSAaYb;
                if (i != 1) {
                    j = 5555;
                } else {
                    j = 5555;
                }
                handler2.postDelayed(runnable2, j);
                this.f17296xm = 0;
                this.f17283xb13f1487.f18838RSAaY.m17272EcrQTnpuWeUzy();
                this.f17274vIEcrQTnpuWeU.setVisibility(4);
                this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
                this.f17308Cixm.setVisibility(4);
                this.f17288LdHgwGPDjtfZ.setVisibility(4);
                this.f17309tfZsNJMlCixm.setVisibility(4);
                this.f16843ZsNJMlCixm.removeCallbacks(this.f17300sNJMlC);
                m17431AaYbLdHgwGPDjtfZ(-1);
                m18168AaYbLdH();
                if (this.f17296xm == 2) {
                    m18170kFVOXoBRSAaY(iM20049YbLdHgw);
                    this.f17295sNJMlCixm.m25813zyhKqkFVOX(true);
                }
            }
        }
        int iM20049YbLdHgw2 = this.f17283xb13f1487.m20049YbLdHgw();
        if (iM20049YbLdHgw2 != this.f17296xm) {
            this.f17296xm = iM20049YbLdHgw2;
            ((MainActivity) this.f16847hKqkFVOX).invalidateOptionsMenu();
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m18178JMlC() {
        if (this.f17301MlCixm.getVisibility() != 0) {
            m17431AaYbLdHgwGPDjtfZ(0);
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m18179Cixm(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f17277yhKqkFVOXoB = motionEvent.getRawX();
            this.f17304Cixm = motionEvent.getRawY();
            this.f17275yhKqkFVOX = 0;
            return;
        }
        if (action == 2) {
            if (this.f17275yhKqkFVOX == 1) {
                float fM18131hKqkFVOXoB = (float) m18131hKqkFVOXoB(motionEvent);
                float f = this.f17277yhKqkFVOXoB;
                if (fM18131hKqkFVOXoB > f) {
                    this.f17283xb13f1487.m20064jtfZsNJMlC((fM18131hKqkFVOXoB - f) / 8.0f);
                } else if (fM18131hKqkFVOXoB < f) {
                    this.f17283xb13f1487.m20034zyhKqkFVO((f - fM18131hKqkFVOXoB) / 8.0f);
                }
                this.f17277yhKqkFVOXoB = fM18131hKqkFVOXoB;
                this.f16843ZsNJMlCixm.sendEmptyMessageDelayed(32, 64L);
                return;
            }
            return;
        }
        if (action != 1) {
            if (action != 5) {
                if (action == 6) {
                    this.f17275yhKqkFVOX = 2;
                    return;
                }
                return;
            } else {
                float fM18131hKqkFVOXoB2 = (float) m18131hKqkFVOXoB(motionEvent);
                if (fM18131hKqkFVOXoB2 > 8.0f) {
                    this.f17277yhKqkFVOXoB = fM18131hKqkFVOXoB2;
                    this.f17275yhKqkFVOX = 1;
                    return;
                }
                return;
            }
        }
        m18163RSAaYbLdHg();
        if (this.f17275yhKqkFVOX > 0) {
            return;
        }
        if (!this.f16843ZsNJMlCixm.hasMessages(64)) {
            this.f16843ZsNJMlCixm.sendEmptyMessageDelayed(64, 256L);
            return;
        }
        this.f16843ZsNJMlCixm.removeMessages(64);
        this.f17306VOXoBRSAaYb.m22215RSAaYbLdHgwGP();
        int i = this.f17282x30d4d93a;
        if (i == Settings.f17735YbLdHgwGPDjtfZsN) {
            this.f17283xb13f1487.m20040x6428a58a(-1);
        } else if (i == Settings.f17740Cixm && this.f17283xb13f1487.m20031LdHgwGPDjtfZ()) {
            this.f17306VOXoBRSAaYb.m22213DjtfZsNJMl();
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void m18180tfZsNJMlCixm() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.f17303JMlC) {
            this.f17303JMlC = false;
            if (attributes.screenBrightness == 0.0f) {
                attributes.screenBrightness = -1.0f;
            }
            if (this.f17274vIEcrQTnpuWeU.getVisibility() == 0) {
                this.f17288LdHgwGPDjtfZ.setVisibility(0);
                this.f17309tfZsNJMlCixm.setVisibility(0);
                this.f17308Cixm.setVisibility(0);
            }
        } else {
            if (attributes.screenBrightness != 0.0f) {
                attributes.screenBrightness = 0.0f;
            }
            this.f17288LdHgwGPDjtfZ.setVisibility(4);
            this.f17309tfZsNJMlCixm.setVisibility(4);
            this.f17308Cixm.setVisibility(4);
            this.f17306VOXoBRSAaYb.m22224zyhKqkFVOX();
            this.f17285OXoBRS.m24268EcrQTnpuWeU();
            this.f17303JMlC = true;
        }
        window.setAttributes(attributes);
        this.f17283xb13f1487.m20051YbLdHgwGPDjtfZsN(this.f17303JMlC);
        if (this.f17303JMlC && Settings.m18813lCixm(this.f16847hKqkFVOX, "lsas100", false)) {
            this.f17307Cixm.setProgress(0);
            this.f17302ixm.setVisibility(0);
        } else if (this.f17302ixm.getVisibility() != 8) {
            m18167Cixm();
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m18181jtfZsNJMl() {
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzyM20026OXoBRS = this.f17283xb13f1487.m20026OXoBRS();
        int i = ecrQTnpuWeUzyM20026OXoBRS != null ? ecrQTnpuWeUzyM20026OXoBRS.f18723jtfZsNJMlC : 0;
        if (i > 700) {
            if (i < Settings.m18811fZsNJMl(this.f16847hKqkFVOX, "LC70X3")) {
                this.f17284Cixm.setText(R.string.client_outdated);
                this.f17284Cixm.setVisibility(0);
                return;
            }
        } else if (i > 100 && i < 600) {
            String str = ecrQTnpuWeUzyM20026OXoBRS.f18702ZsNJMlCixm;
            String str2 = "LPV230_" + str;
            if (str.length() > 0 && i < Settings.m18811fZsNJMl(this.f16847hKqkFVOX, str2)) {
                this.f17284Cixm.setText(R.string.plugin_outdated);
                this.f17284Cixm.setVisibility(0);
                return;
            }
        }
        this.f17284Cixm.setVisibility(8);
    }
}
