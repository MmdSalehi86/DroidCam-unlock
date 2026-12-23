package com.dev47apps.obsdroidcam;

import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.view.WindowManager;
import android.widget.Toast;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.core.Server;
import com.dev47apps.obsdroidcam.core.lCixm;
import com.dev47apps.obsdroidcam.core.oBRSAaY;
import com.dev47apps.obsdroidcam.core.qkFVOXoBRSAaY;
import com.vungle.ads.internal.protos.Sdk;
import java.net.Socket;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DroidcamService extends Service {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public WifiManager.WifiLock f16708lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public PowerManager.WakeLock f16712EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public qkFVOXoBRSAaY f16713VOXoBRSAa;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public C1515za f16716XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public WifiManager f16717zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public WifiManager.MulticastLock f16719ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public WindowManager f16724Cixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public AudioManager f16728LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f16730VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ConnectivityManager f16732jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public DroidcamService f16735hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ServiceConnectionC0536di f16725EcrQTnpuWeUz = null;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Server f16715RSAaY = null;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Handler f16718eUzyhK = null;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f16721OXoBRSAa = 4;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f16727YbLdHgw = 0;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f16710OXoBRS = -1;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f16709xb13f1487 = 0;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f16723sNJMlCixm = true;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f16711zyhKq = false;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f16722YbLdHgwGPDjtfZsN = true;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f16731Cixm = true;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public long f16720x6428a58a = 0;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final IBinder f16729ixm = new RSAaYb();

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final BroadcastReceiver f16733Cixm = new zyhKqkFVOX();

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final ConnectivityManager.NetworkCallback f16714LdHgwGPDjtfZ = new EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final Handler f16734tfZsNJMlCixm = new Handler(new ixm());

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Runnable f16726YbLdHgwG = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᚤÉᐤÚ㜵zᥕûᤕyᖒÅ㰩ÃᵅÄ㸤ïᓱÝㆠhὀô㼮K㜂Ï㑥Âἲq
        @Override // java.lang.Runnable
        public final void run() {
            this.f21147hKqkFVOX.f16713VOXoBRSAa.m19870EcrQTnpuWeUzy();
        }
    };

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.DroidcamService$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends ConnectivityManager.NetworkCallback {
        public EcrQTnpuWeUzy() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m17288zyhKqkFVOX(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
            DroidcamService.this.m17284jtfZsNJMlC();
            DroidcamService.this.m17278RSAaYbLdHgwGP(8, 998);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (Build.VERSION.SDK_INT < 26) {
                m17289EcrQTnpuWeUzy();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            m17289EcrQTnpuWeUzy();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m17289EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m17289EcrQTnpuWeUzy() {
            DroidcamService.this.f16734tfZsNJMlCixm.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ዼáᗾGᔈPぎDნj㗔Ç㾅t㗜âㄱÛჿfႣÁ㾞àᄸZⲥè㓰ÙⶳsმN㗍J㕛Àᔀð㰂M㧩é㽠úᠡlዋþⳟùᔇòⱣÿᤏCᰕµᵖñ㻥åἐi
                @Override // java.lang.Runnable
                public final void run() {
                    DroidcamService.EcrQTnpuWeUzy.m17288zyhKqkFVOX(this.f20746hKqkFVOX);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.DroidcamService$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends Binder {
        public RSAaYb() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public DroidcamService m17290zyhKqkFVOX() {
            return DroidcamService.this;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.DroidcamService$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements Handler.Callback {
        public ixm() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            m17291zyhKqkFVOX(message);
            return true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m17291zyhKqkFVOX(Message message) {
            qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy;
            qkFVOXoBRSAaY qkfvoxobrsaay;
            qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2;
            int i = message.what;
            if (i == 1) {
                DroidcamService.this.f16734tfZsNJMlCixm.removeMessages(1);
                DroidcamService droidcamService = DroidcamService.this;
                if (droidcamService.f16721OXoBRSAa != 2) {
                    return;
                }
                int i2 = message.arg1;
                int i3 = message.arg2;
                if (i3 != 0) {
                    droidcamService.m17278RSAaYbLdHgwGP(32, 33);
                }
                if (DroidcamService.this.m17275EcrQTnpuWeU((Float) message.obj, i2)) {
                    Handler handler = DroidcamService.this.f16734tfZsNJMlCixm;
                    handler.sendMessageDelayed(handler.obtainMessage(1, i2, i3, message.obj), i2);
                    return;
                }
                return;
            }
            if (i == 2) {
                DroidcamService.this.f16734tfZsNJMlCixm.removeMessages(2);
                DroidcamService droidcamService2 = DroidcamService.this;
                droidcamService2.f16713VOXoBRSAa.m19884zyhKqkFVO(droidcamService2.f16734tfZsNJMlCixm);
                DroidcamService droidcamService3 = DroidcamService.this;
                droidcamService3.f16721OXoBRSAa = 3;
                Settings.m18825OXoBRSAaYbL(droidcamService3.f16735hKqkFVOX, "camera_id", droidcamService3.f16713VOXoBRSAa.f18680RSAaYb.f18738ixm);
                DroidcamService droidcamService4 = DroidcamService.this;
                qkFVOXoBRSAaY qkfvoxobrsaay2 = droidcamService4.f16713VOXoBRSAa;
                if (qkfvoxobrsaay2.f18683ixm != null) {
                    Settings.m18825OXoBRSAaYbL(droidcamService4.f16735hKqkFVOX, "fTfL", qkfvoxobrsaay2.m19894qkFVOXoB());
                    DroidcamService droidcamService5 = DroidcamService.this;
                    Settings.m18826zyhKqkFVOX(droidcamService5.f16735hKqkFVOX, "wg001", droidcamService5.f16713VOXoBRSAa.f18683ixm.f18594LdHgwGPDjtfZsNJM);
                    DroidcamService droidcamService6 = DroidcamService.this;
                    Settings.m18826zyhKqkFVOX(droidcamService6.f16735hKqkFVOX, "hzFLTP", droidcamService6.f16713VOXoBRSAa.f18683ixm.f18593EcrQTnpuWeUz);
                    DroidcamService droidcamService7 = DroidcamService.this;
                    Settings.m18826zyhKqkFVOX(droidcamService7.f16735hKqkFVOX, "vspPP2", droidcamService7.f16713VOXoBRSAa.f18683ixm.f18585VOXoBRSAa);
                    return;
                }
                return;
            }
            if (i == 3) {
                DroidcamService droidcamService8 = DroidcamService.this;
                if (droidcamService8.f16721OXoBRSAa != 6) {
                    UB.m18950qkFVOXoBRSAaY("unexpected RUNNING callback while in state " + DroidcamService.this.f16721OXoBRSAa);
                    DroidcamService.this.f16734tfZsNJMlCixm.sendEmptyMessage(2);
                    return;
                }
                if (!droidcamService8.f16712EcrQTnpuWeU.isHeld()) {
                    DroidcamService.this.f16712EcrQTnpuWeU.acquire(90400088L);
                }
                DroidcamService droidcamService9 = DroidcamService.this;
                droidcamService9.f16721OXoBRSAa = 2;
                droidcamService9.m17287zyhKqkFVOX(droidcamService9.f16716XoBRSAaYbLdHgw.f20410zyhKqkFVOX);
                DroidcamService droidcamService10 = DroidcamService.this;
                droidcamService10.f16734tfZsNJMlCixm.postDelayed(droidcamService10.f16726YbLdHgwG, 1200L);
                DroidcamService.this.m17278RSAaYbLdHgwGP(8, 50);
                DroidcamService droidcamService11 = DroidcamService.this;
                if (droidcamService11.f16728LdHgwGPDjtfZsNJM != null && droidcamService11.f16730VOXoBRSAaYb) {
                    droidcamService11.m17281puWeUzyhK();
                }
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy3 = DroidcamService.this.f16713VOXoBRSAa.f18686jtfZsNJMlC;
                if (ecrQTnpuWeUzy3 != null) {
                    ecrQTnpuWeUzy3.f18689EcrQTnpuWeUzy = System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (i == 4) {
                DroidcamService.this.f16734tfZsNJMlCixm.removeMessages(4);
                DroidcamService droidcamService12 = DroidcamService.this;
                if (droidcamService12.f16725EcrQTnpuWeUz != null && (ecrQTnpuWeUzy = droidcamService12.f16713VOXoBRSAa.f18686jtfZsNJMlC) != null && ecrQTnpuWeUzy.f18689EcrQTnpuWeUzy > 0) {
                    droidcamService12.m17286OXoBRSAaYbL(ecrQTnpuWeUzy);
                }
                DroidcamService.this.m17273DjtfZs();
                return;
            }
            if (i == 5) {
                int i4 = message.arg1;
                if (i4 == R.string.e_legacy_client || i4 == R.string.e_legacy_plugin || i4 == R.string.e_legacy_app || i4 == R.string.e_server_start) {
                    DroidcamService.this.m17283zyhKq(null, R.string.app_name, i4, 5);
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    Toast.makeText(DroidcamService.this.f16735hKqkFVOX, (String) obj, 0).show();
                    return;
                } else {
                    if (i4 > 1000) {
                        Toast.makeText(DroidcamService.this.f16735hKqkFVOX, i4, 0).show();
                        return;
                    }
                    return;
                }
            }
            if (i == 7) {
                int foregroundServiceType = Build.VERSION.SDK_INT > 32 ? DroidcamService.this.getForegroundServiceType() : 1;
                UB.m18943fZsNJMl("fgServiceType ->", Integer.valueOf(foregroundServiceType));
                DroidcamService droidcamService13 = DroidcamService.this;
                if (droidcamService13.f16721OXoBRSAa == 2 && droidcamService13.f16731Cixm && foregroundServiceType != 0) {
                    droidcamService13.f16713VOXoBRSAa.m19871DjtfZs(true);
                    return;
                } else {
                    droidcamService13.f16735hKqkFVOX.stopSelf();
                    return;
                }
            }
            if (i != 8) {
                if (i == 16) {
                    DroidcamService.this.m17276lCixm(message.arg1, message.arg2, message.obj);
                    return;
                }
                if (i == 25) {
                    if (Settings.m18813lCixm(DroidcamService.this.f16735hKqkFVOX, "a2af", false)) {
                        DroidcamService.this.m17283zyhKq(message.obj, message.arg1, message.arg2, message.what);
                        return;
                    }
                    return;
                }
                if (i != 32 && i != 36) {
                    if (i == 48) {
                        DroidcamService.this.m17278RSAaYbLdHgwGP(32, 50);
                        DroidcamService droidcamService14 = DroidcamService.this;
                        droidcamService14.f16734tfZsNJMlCixm.postDelayed(droidcamService14.f16726YbLdHgwG, 1200L);
                        return;
                    }
                    switch (i) {
                        case 10:
                            DroidcamService.this.m17274fZsNJMl((Socket) message.obj, message.arg1, message.arg2);
                            break;
                        case 11:
                            DroidcamService.this.m17282YbLdHgwGPDjtfZsN((Server.EcrQTnpuWeUzy) message.obj, message.arg1, message.arg2);
                            break;
                        case 12:
                            DroidcamService droidcamService15 = DroidcamService.this;
                            droidcamService15.f16720x6428a58a = Settings.m18822YbLdHgwGPDjtfZsN(droidcamService15.f16735hKqkFVOX, "update_time");
                            DroidcamService droidcamService16 = DroidcamService.this;
                            if (droidcamService16.f16721OXoBRSAa == 2) {
                                long j = droidcamService16.f16720x6428a58a;
                                if (j != 0 && (ecrQTnpuWeUzy2 = (qkfvoxobrsaay = droidcamService16.f16713VOXoBRSAa).f18686jtfZsNJMlC) != null) {
                                    ecrQTnpuWeUzy2.f18712zyhKqkFVOX = j;
                                    ecrQTnpuWeUzy2.f18703sNJMlCixm = true;
                                    qkfvoxobrsaay.f18683ixm.f18586RSAaY = false;
                                }
                            }
                            Server server = droidcamService16.f16715RSAaY;
                            if (server != null) {
                                server.f18561zyhKqkFVO = droidcamService16.f16720x6428a58a != 0;
                            }
                            break;
                    }
                    return;
                }
            }
            DroidcamService.this.m17279qkFVOXoB(i);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.DroidcamService$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends BroadcastReceiver {
        public zyhKqkFVOX() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent == null ? null : intent.getAction();
            if (action == null) {
                UB.m18949jtfZsNJMlC("");
                return;
            }
            if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                qkFVOXoBRSAaY qkfvoxobrsaay = DroidcamService.this.f16713VOXoBRSAa;
                if (qkfvoxobrsaay != null) {
                    qkfvoxobrsaay.f18684puWeUzyhK = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                    return;
                }
                return;
            }
            if (action.equals("android.net.nsd.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("nsd_state", 0);
                UB.m18943fZsNJMl("ACTION_NSD_STATE_CHANGED:", Integer.valueOf(intExtra));
                Server server = DroidcamService.this.f16715RSAaY;
                if (server == null || !server.isAlive()) {
                    return;
                }
                if (intExtra == 2) {
                    DroidcamService.this.f16715RSAaY.m19782fZsNJMl();
                    return;
                } else {
                    DroidcamService.this.f16715RSAaY.m19780DjtfZs();
                    return;
                }
            }
            if (!action.equals("android.intent.action.SCREEN_OFF")) {
                if (action.equals("android.intent.action.SCREEN_ON")) {
                    DroidcamService.this.f16722YbLdHgwGPDjtfZsN = true;
                }
            } else {
                DroidcamService droidcamService = DroidcamService.this;
                droidcamService.f16722YbLdHgwGPDjtfZsN = false;
                if (droidcamService.f16721OXoBRSAa != 2 || droidcamService.f16723sNJMlCixm) {
                    return;
                }
                droidcamService.f16734tfZsNJMlCixm.sendEmptyMessage(2);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f16729ixm;
    }

    @Override // android.app.Service
    public void onCreate() {
        if ((getApplicationInfo().flags & 2) != 0) {
            return;
        }
        this.f16735hKqkFVOX = this;
        this.f16728LdHgwGPDjtfZsNJM = (AudioManager) getSystemService("audio");
        this.f16724Cixm = (WindowManager) getSystemService("window");
        this.f16732jtfZsNJMlC = (ConnectivityManager) getSystemService("connectivity");
        WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
        this.f16717zyhKqkFVO = wifiManager;
        this.f16708lCixm = wifiManager.createWifiLock(getPackageName() + ":WiFiLock");
        this.f16719ZsNJMlCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, "allow_wifi_nsd", true) ? this.f16717zyhKqkFVO.createMulticastLock("DOBS") : null;
        this.f16712EcrQTnpuWeU = ((PowerManager) getSystemService("power")).newWakeLock(1, getPackageName() + ":WakeLock");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1);
        this.f16732jtfZsNJMlC.registerNetworkCallback(builder.build(), this.f16714LdHgwGPDjtfZ);
        this.f16716XoBRSAaYbLdHgw = new C1515za();
        this.f16713VOXoBRSAa = new qkFVOXoBRSAaY(this, this.f16734tfZsNJMlCixm, this.f16728LdHgwGPDjtfZsNJM, Settings.m18813lCixm(this, "camera2_api", false) ? 2 : 1, Settings.m18813lCixm(this, "bth_sco_link", false));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.net.nsd.STATE_CHANGED");
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        if (Build.VERSION.SDK_INT < 33) {
            registerReceiver(this.f16733Cixm, intentFilter);
        } else {
            registerReceiver(this.f16733Cixm, intentFilter, 4);
        }
        if (Settings.m18811fZsNJMl(this, "run_time") != 0) {
            this.f16721OXoBRSAa = 5;
        } else {
            this.f16721OXoBRSAa = 0;
            Settings.m18825OXoBRSAaYbL(this, "run_time", 1);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Settings.m18825OXoBRSAaYbL(this, "run_time", 0);
        this.f16734tfZsNJMlCixm.removeCallbacksAndMessages(null);
        m17280ixm();
        qkFVOXoBRSAaY qkfvoxobrsaay = this.f16713VOXoBRSAa;
        if (qkfvoxobrsaay != null) {
            qkfvoxobrsaay.m19892YbLdHgwGPDjtfZsN();
        }
        WifiManager.MulticastLock multicastLock = this.f16719ZsNJMlCixm;
        if (multicastLock != null && multicastLock.isHeld()) {
            this.f16719ZsNJMlCixm.release();
        }
        WifiManager.WifiLock wifiLock = this.f16708lCixm;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.f16708lCixm.release();
        }
        PowerManager.WakeLock wakeLock = this.f16712EcrQTnpuWeU;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f16712EcrQTnpuWeU.release();
        }
        Server server = this.f16715RSAaY;
        if (server != null) {
            server.m19785jtfZsNJMlC();
        }
        unregisterReceiver(this.f16733Cixm);
        this.f16732jtfZsNJMlC.unregisterNetworkCallback(this.f16714LdHgwGPDjtfZ);
        this.f16735hKqkFVOX.stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m17272EcrQTnpuWeUzy() {
        if (this.f16712EcrQTnpuWeU.isHeld()) {
            this.f16712EcrQTnpuWeU.release();
        }
        this.f16735hKqkFVOX.stopForeground(true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m17273DjtfZs() {
        m17280ixm();
        if (!this.f16713VOXoBRSAa.m19893RSAaYbLdHgwGP()) {
            UB.m18950qkFVOXoBRSAaY("warning: unclean shutdown !!");
        }
        this.f16721OXoBRSAa = 1;
        if (this.f16718eUzyhK != null) {
            m17278RSAaYbLdHgwGP(8, 10);
            return;
        }
        if (!this.f16711zyhKq) {
            this.f16721OXoBRSAa = 4;
            this.f16734tfZsNJMlCixm.sendEmptyMessage(7);
        } else {
            UB.m18949jtfZsNJMlC("attempt to remain active....");
            if (this.f16712EcrQTnpuWeU.isHeld()) {
                m17287zyhKqkFVOX(this.f16716XoBRSAaYbLdHgw.f20408EcrQTnpuWeUzy);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m17274fZsNJMl(Socket socket, int i, int i2) {
        if (this.f16721OXoBRSAa != 2 || this.f16713VOXoBRSAa.m19873RSAaYb()) {
            UB.m18950qkFVOXoBRSAaY(String.format(Locale.US, "warning: onAudio(%d) bad state: %d; %b", Integer.valueOf(i2), Integer.valueOf(this.f16721OXoBRSAa), Boolean.valueOf(this.f16713VOXoBRSAa.m19873RSAaYb())));
            if (i2 >= 0 && i2 < 12) {
                this.f16734tfZsNJMlCixm.sendMessageDelayed(Message.obtain(this.f16734tfZsNJMlCixm, 10, i, i2 + 1, socket), 100L);
                return;
            } else {
                if (socket != null) {
                    Server.m19778oBRSAaY(socket);
                    return;
                }
                return;
            }
        }
        qkFVOXoBRSAaY.zyhKqkFVOX zyhkqkfvox = new qkFVOXoBRSAaY.zyhKqkFVOX();
        zyhkqkfvox.f18729oBRSAaY = Settings.m18813lCixm(this.f16735hKqkFVOX, "audio_agc", false);
        zyhkqkfvox.f18728zyhKqkFVOX = Settings.f17728xb13f1487[Settings.m18809DjtfZs(this.f16735hKqkFVOX, "audio_rate", 2)];
        zyhkqkfvox.f18727ixm = C2033QTnpuWeUzyhK.f22336puWeUzyhK[Settings.m18809DjtfZs(this.f16735hKqkFVOX, "audio_source", 0)];
        zyhkqkfvox.f18725EcrQTnpuWeUzy = Settings.f17739VOXoBRSAaYb[Settings.m18809DjtfZs(this.f16735hKqkFVOX, "audio_sample_rate", 3)];
        if (i == 2) {
            zyhkqkfvox.f18726RSAaYb = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "chnnnnlz", 0) + 1;
        } else {
            zyhkqkfvox.f18726RSAaYb = 1;
        }
        int iM19882RSAaY = this.f16713VOXoBRSAa.m19878lCixm(zyhkqkfvox) ? this.f16713VOXoBRSAa.m19882RSAaY(socket, this.f16734tfZsNJMlCixm) : R.string.e_encoder_init;
        if (iM19882RSAaY <= 0) {
            m17278RSAaYbLdHgwGP(8, 256);
            return;
        }
        Server.m19778oBRSAaY(socket);
        StringBuilder sb = new StringBuilder();
        if (iM19882RSAaY == R.string.e_encoder_init) {
            sb.append(String.format(this.f16735hKqkFVOX.getString(R.string.e_encoder_init), this.f16735hKqkFVOX.getString(R.string.audio)));
        } else {
            sb.append(this.f16735hKqkFVOX.getString(iM19882RSAaY));
        }
        UB.m18950qkFVOXoBRSAaY(sb.toString());
        sb.append(' ');
        sb.append(this.f16735hKqkFVOX.getString(R.string.e_restart_hint));
        this.f16734tfZsNJMlCixm.obtainMessage(5, sb.toString()).sendToTarget();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m17275EcrQTnpuWeU(Float f, int i) {
        if (i == 0) {
            this.f16713VOXoBRSAa.m19881VOXoBRSAa(f.floatValue());
            return false;
        }
        oBRSAaY.zyhKqkFVOX zyhkqkfvoxM19902zyhKqkFVOX = this.f16713VOXoBRSAa.m19902zyhKqkFVOX();
        if (zyhkqkfvoxM19902zyhKqkFVOX == null) {
            return false;
        }
        float fFloatValue = f.floatValue();
        float f2 = zyhkqkfvoxM19902zyhKqkFVOX.f18760sNJMlCixm;
        if (Math.abs(fFloatValue - f2) > zyhkqkfvoxM19902zyhKqkFVOX.f18770xm / 100.0f) {
            UB.m18949jtfZsNJMlC("smooth zoom", Float.valueOf(f2), "->", f);
            return this.f16713VOXoBRSAa.m19916jtfZsNJMlC(1.0f, fFloatValue > f2);
        }
        UB.m18949jtfZsNJMlC("smooth zoom set", f);
        this.f16713VOXoBRSAa.m19881VOXoBRSAa(fFloatValue);
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m17276lCixm(int i, int i2, Object obj) {
        if (i == 6) {
            Server server = this.f16715RSAaY;
            if (server.f18569LdHgwGPDjtfZsNJM) {
                server.f18569LdHgwGPDjtfZsNJM = false;
                m17279qkFVOXoB(8);
                return;
            }
            return;
        }
        if (i == 8) {
            m17283zyhKq(null, i2, 0, 2);
            return;
        }
        if (i == 10) {
            this.f16715RSAaY.f18569LdHgwGPDjtfZsNJM = true;
            if (this.f16721OXoBRSAa == 2) {
                this.f16734tfZsNJMlCixm.sendEmptyMessage(2);
                return;
            }
            return;
        }
        if (i == 12) {
            if (this.f16713VOXoBRSAa.m19895sNJMlCixm()) {
                this.f16713VOXoBRSAa.f18683ixm.f18586RSAaY = false;
                return;
            }
            return;
        }
        if (this.f16720x6428a58a != 0) {
            if (i == 0) {
                this.f16734tfZsNJMlCixm.removeMessages(1);
                this.f16734tfZsNJMlCixm.obtainMessage(1, Settings.f17730zyhKq[this.f16709xb13f1487], 1, obj).sendToTarget();
                return;
            }
            if (i == 1) {
                this.f16713VOXoBRSAa.m19899EcrQTnpuWeUz(i2);
            } else if (i == 2) {
                this.f16713VOXoBRSAa.m19911OXoBRSAaYbL(i2);
            } else if (i == 3) {
                this.f16713VOXoBRSAa.m19876EcrQTnpuWeU(((Float) obj).intValue());
            } else if (i == 4) {
                this.f16713VOXoBRSAa.m19907AaYbLdHgwGPDjtfZ(i2);
            } else if (i == 5) {
                m17277DjtfZsNJMl(i2);
            } else if (i == 7) {
                this.f16713VOXoBRSAa.m19903YbLdHgwGPDjtfZsN();
            } else if (i == 9) {
                this.f16713VOXoBRSAa.m19908jtfZsNJMlC(true);
            } else if (i == 16) {
                this.f16713VOXoBRSAa.m19888sNJMlCixm(((Float) obj).intValue());
            } else if (i == 24) {
                this.f16713VOXoBRSAa.m19897ixm(((Float) obj).intValue());
            } else if (i != 32) {
                return;
            } else {
                this.f16713VOXoBRSAa.m19912zyhKqkFVOX(((Float) obj).floatValue());
            }
        }
        m17278RSAaYbLdHgwGP(32, 256);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m17277DjtfZsNJMl(int i) {
        int iM19872lCixm = this.f16713VOXoBRSAa.m19872lCixm(i);
        if (iM19872lCixm > 0) {
            this.f16734tfZsNJMlCixm.sendEmptyMessage(this.f16721OXoBRSAa != 2 ? 4 : 2);
            Toast.makeText(this.f16735hKqkFVOX, iM19872lCixm, 0).show();
            return;
        }
        Toast.makeText(this.f16735hKqkFVOX, this.f16735hKqkFVOX.getString(R.string.camera) + ' ' + this.f16713VOXoBRSAa.f18680RSAaYb.f18738ixm, 0).show();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m17278RSAaYbLdHgwGP(int i, int i2) {
        Handler handler = this.f16718eUzyhK;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(i, i2);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m17279qkFVOXoB(int i) {
        Handler handler = this.f16718eUzyhK;
        if (handler != null) {
            handler.sendEmptyMessage(i);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m17280ixm() {
        int i = this.f16710OXoBRS;
        if (i >= 0) {
            UB.m18943fZsNJMl("restoring ringer state to", Integer.valueOf(i));
            try {
                this.f16728LdHgwGPDjtfZsNJM.setRingerMode(this.f16710OXoBRS);
            } catch (Exception unused) {
            }
            this.f16710OXoBRS = -1;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m17281puWeUzyhK() {
        int ringerMode = this.f16728LdHgwGPDjtfZsNJM.getRingerMode();
        if (ringerMode != 0) {
            try {
                this.f16728LdHgwGPDjtfZsNJM.setRingerMode(0);
                this.f16710OXoBRS = ringerMode;
            } catch (Exception e) {
                UB.m18950qkFVOXoBRSAaY(e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m17283zyhKq(Object obj, int i, int i2, int i3) {
        Handler handler = this.f16718eUzyhK;
        if (handler != null) {
            Message.obtain(handler, i3, i, i2, obj).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m17284jtfZsNJMlC() {
        NetworkInfo activeNetworkInfo = this.f16732jtfZsNJMlC.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && this.f16717zyhKqkFVO.isWifiEnabled()) {
            if (!this.f16708lCixm.isHeld()) {
                this.f16708lCixm.acquire();
            }
            WifiManager.MulticastLock multicastLock = this.f16719ZsNJMlCixm;
            if (multicastLock != null && !multicastLock.isHeld()) {
                this.f16719ZsNJMlCixm.acquire();
            }
            this.f16727YbLdHgw = this.f16717zyhKqkFVO.getConnectionInfo().getIpAddress();
            return;
        }
        if (this.f16708lCixm.isHeld()) {
            this.f16708lCixm.release();
        }
        WifiManager.MulticastLock multicastLock2 = this.f16719ZsNJMlCixm;
        if (multicastLock2 != null && multicastLock2.isHeld()) {
            this.f16719ZsNJMlCixm.release();
        }
        this.f16727YbLdHgw = 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m17285qkFVOXoBRSAaY(byte[] bArr, int i) {
        this.f16720x6428a58a = Settings.m18822YbLdHgwGPDjtfZsN(this.f16735hKqkFVOX, "update_time");
        boolean zM18813lCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, "set_ringer", false);
        this.f16730VOXoBRSAaYb = zM18813lCixm;
        if (zM18813lCixm && !this.f16716XoBRSAaYbLdHgw.m22015ixm(this.f16735hKqkFVOX)) {
            this.f16730VOXoBRSAaYb = false;
            Settings.m18826zyhKqkFVOX(this.f16735hKqkFVOX, "set_ringer", false);
            UB.m18943fZsNJMl("DND access missing, turning off 'Mute Phone' option");
        }
        boolean zM18813lCixm2 = Settings.m18813lCixm(this.f16735hKqkFVOX, "bg_stream", true);
        this.f16731Cixm = zM18813lCixm2;
        if (zM18813lCixm2 && F4.m17423zyhKqkFVOX(this.f16735hKqkFVOX)) {
            this.f16731Cixm = false;
            Settings.m18826zyhKqkFVOX(this.f16735hKqkFVOX, "bg_stream", false);
            UB.m18943fZsNJMl("Notification access missing, turning off Background Streaming");
            m17283zyhKq(String.format(this.f16735hKqkFVOX.getString(R.string.e_permission), this.f16735hKqkFVOX.getString(R.string.notifs)), R.string.app_name, 0, 5);
        }
        this.f16723sNJMlCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, "keep_active", true) && this.f16731Cixm;
        this.f16711zyhKq = Settings.m18813lCixm(this.f16735hKqkFVOX, "bg_restarts", false) && this.f16723sNJMlCixm;
        this.f16709xb13f1487 = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "zoomZoom", 1);
        Server server = new Server();
        this.f16715RSAaY = server;
        server.f18561zyhKqkFVO = this.f16720x6428a58a != 0;
        int iM19872lCixm = this.f16713VOXoBRSAa.m19872lCixm(Settings.m18811fZsNJMl(this, "camera_id"));
        if (iM19872lCixm > 0) {
            this.f16715RSAaY.f18567EcrQTnpuWeUz = iM19872lCixm;
            this.f16734tfZsNJMlCixm.obtainMessage(5, R.string.e_camera_open, 0).sendToTarget();
            return;
        }
        try {
            UB.m18945ixm(bArr);
            Server server2 = this.f16715RSAaY;
            server2.f18555xb13f1487 = this.f16713VOXoBRSAa;
            server2.f18562eUzyhK = (BatteryManager) getSystemService("batterymanager");
            this.f16715RSAaY.f18564OXoBRSAa = this.f16719ZsNJMlCixm != null ? (NsdManager) getSystemService("servicediscovery") : null;
            this.f16716XoBRSAaYbLdHgw.m22016zyhKqkFVOX(this.f16735hKqkFVOX);
        } catch (Exception unused) {
        }
        m17284jtfZsNJMlC();
        this.f16715RSAaY.f18568YbLdHgw = Settings.m18817qkFVOXoB(this.f16735hKqkFVOX, "phone_name", Build.MODEL);
        this.f16715RSAaY.f18556OXoBRS = getApplicationInfo().sourceDir;
        try {
            Server server3 = this.f16715RSAaY;
            DroidcamService droidcamService = this.f16735hKqkFVOX;
            server3.m19784YbLdHgwGPDjtfZsN(droidcamService, this.f16734tfZsNJMlCixm, i, Settings.m18809DjtfZs(droidcamService, "app_port", 4747));
        } catch (Exception unused2) {
            this.f16715RSAaY.f18567EcrQTnpuWeUz = R.string.e_server_start;
        }
        this.f16721OXoBRSAa = 1;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m17286OXoBRSAaYbL(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM22787zyhKqkFVOX = npuWeUzy.m22787zyhKqkFVOX((jCurrentTimeMillis - ecrQTnpuWeUzy.f18689EcrQTnpuWeUzy) / 1000);
        long jM18822YbLdHgwGPDjtfZsN = jCurrentTimeMillis - Settings.m18822YbLdHgwGPDjtfZsN(this.f16735hKqkFVOX, "update_time_2");
        if (jM22787zyhKqkFVOX <= 0 || jM18822YbLdHgwGPDjtfZsN <= 90400088) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String str = ecrQTnpuWeUzy.f18709ixm + "x" + ecrQTnpuWeUzy.f18692RSAaYb;
            jSONObject.put("VideoFormat", this.f16713VOXoBRSAa.m19875xb13f1487());
            jSONObject.put("VideoSize", str);
            jSONObject.put("CameraAPI", this.f16713VOXoBRSAa.f18687qkFVOXoBRSAaY);
            jSONObject.put("ClientOS", ecrQTnpuWeUzy.f18691lCixm);
            jSONObject.put("OBS", ecrQTnpuWeUzy.f18702ZsNJMlCixm);
            jSONObject.put("ClientVersion", ecrQTnpuWeUzy.f18723jtfZsNJMlC);
            jSONObject.put("Duration", jM22787zyhKqkFVOX);
            jSONObject.put("WithAudio", this.f16713VOXoBRSAa.f18681fZsNJMl);
            jSONObject.put("LVL", this.f16720x6428a58a > 0);
            jSONObject.put("GMS", true);
            this.f16725EcrQTnpuWeUz.m20028zyhKq("StreamEnd", jSONObject);
            Settings.m18815DjtfZsNJMl(this.f16735hKqkFVOX, "update_time_2", jCurrentTimeMillis);
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("StreamEnd", e.toString());
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m17287zyhKqkFVOX(Notification notification) {
        if (!this.f16731Cixm) {
            UB.m18943fZsNJMl("Foreground Service Disabled");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 30) {
                this.f16735hKqkFVOX.startForeground(1, notification);
            } else {
                this.f16735hKqkFVOX.startForeground(1, notification, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE);
            }
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("Foreground Service failure: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m17282YbLdHgwGPDjtfZsN(Server.EcrQTnpuWeUzy ecrQTnpuWeUzy, int i, int i2) {
        int iM18809DjtfZs;
        int iM18809DjtfZs2;
        int iM18809DjtfZs3;
        UB.m18949jtfZsNJMlC("onVideo:", ecrQTnpuWeUzy.f18577jtfZsNJMlC);
        if (this.f16721OXoBRSAa != 1) {
            Socket socket = ecrQTnpuWeUzy.f18578oBRSAaY;
            if (socket != null) {
                Server.m19778oBRSAaY(socket);
                return;
            }
            return;
        }
        boolean zM18813lCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, "adv_video", false);
        if (Settings.m18809DjtfZs(this.f16735hKqkFVOX, "frame_rate", 0) != 0) {
            iM18809DjtfZs = Settings.f17737Cixm.length - 1;
            Settings.m18818ixm(this.f16735hKqkFVOX, "frame_rate", "0");
        } else {
            iM18809DjtfZs = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "frrrm1", 1);
        }
        int i3 = ecrQTnpuWeUzy.f18576zyhKqkFVOX;
        String str = new String(UB.f17868puWeUzyhK);
        Socket socket2 = ecrQTnpuWeUzy.f18578oBRSAaY;
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = new qkFVOXoBRSAaY.EcrQTnpuWeUzy();
        ecrQTnpuWeUzy2.f18709ixm = ecrQTnpuWeUzy.f18573EcrQTnpuWeUzy;
        ecrQTnpuWeUzy2.f18692RSAaYb = ecrQTnpuWeUzy.f18575ixm;
        ecrQTnpuWeUzy2.f18723jtfZsNJMlC = ecrQTnpuWeUzy.f18574RSAaYb;
        if (zM18813lCixm) {
            iM18809DjtfZs2 = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "jpg_max_q", 1);
            iM18809DjtfZs3 = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "ifs2", 0);
            ecrQTnpuWeUzy2.f18722oBRSAaY = Settings.f17731EcrQTnpuWeU[Settings.m18809DjtfZs(this.f16735hKqkFVOX, "video_rate", 5)];
        } else {
            int iM18809DjtfZs4 = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "vq2", 1);
            int i4 = Settings.f17738YbLdHgw[iM18809DjtfZs4];
            int i5 = Settings.f17734OXoBRSAa[iM18809DjtfZs4];
            ecrQTnpuWeUzy2.f18722oBRSAaY = Settings.m18824jtfZsNJMlC(ecrQTnpuWeUzy2.f18709ixm)[iM18809DjtfZs4].intValue();
            iM18809DjtfZs2 = i4;
            iM18809DjtfZs3 = i5;
        }
        ecrQTnpuWeUzy2.f18717jtfZsNJMlC = Settings.m18824jtfZsNJMlC(ecrQTnpuWeUzy2.f18709ixm)[0].intValue();
        ecrQTnpuWeUzy2.f18696EcrQTnpuWeU = str;
        ecrQTnpuWeUzy2.f18719qkFVOXoBRSAaY = Settings.f17737Cixm[iM18809DjtfZs];
        ecrQTnpuWeUzy2.f18711puWeUzyhK = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "frame_rate_min", 0);
        ecrQTnpuWeUzy2.f18695lCixm = Settings.f17732XoBRSAaYbLdHgw[iM18809DjtfZs3];
        ecrQTnpuWeUzy2.f18713YbLdHgwGPDjtfZsN = Settings.f17733eUzyhK[iM18809DjtfZs2];
        ecrQTnpuWeUzy2.f18706qkFVOXoB = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "anti_flicker", 0);
        ecrQTnpuWeUzy2.f18715zyhKq = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "n2uc7", 0);
        ecrQTnpuWeUzy2.f18718xm = Settings.m18809DjtfZs(this.f16735hKqkFVOX, "ois_eis", 0) == 0;
        ecrQTnpuWeUzy2.f18704DjtfZsNJMl = false;
        ecrQTnpuWeUzy2.f18712zyhKqkFVOX = this.f16720x6428a58a;
        ecrQTnpuWeUzy2.f18693fZsNJMl = i3;
        ecrQTnpuWeUzy2.f18708ixm = C2461bLdHgwGPDj.m25796puWeUzyhK(this.f16735hKqkFVOX) > 0;
        ecrQTnpuWeUzy2.f18716AaYbLdHgwGPDjtfZ = Settings.m18813lCixm(this.f16735hKqkFVOX, "client", false);
        ecrQTnpuWeUzy2.f18694EcrQTnpuWeU = Settings.m18813lCixm(this.f16735hKqkFVOX, "hzFLTP", false);
        ecrQTnpuWeUzy2.f18721zyhKqkFVOX = Settings.m18813lCixm(this.f16735hKqkFVOX, "vspPP2", false);
        ecrQTnpuWeUzy2.f18720OXoBRSAaYbL = Settings.m18813lCixm(this.f16735hKqkFVOX, "wg001", true);
        ecrQTnpuWeUzy2.f18705RSAaYbLdHgwGP = Settings.m18811fZsNJMl(this.f16735hKqkFVOX, "fTfL");
        ecrQTnpuWeUzy2.f18701lCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, "fps_boost", false);
        ecrQTnpuWeUzy2.f18703sNJMlCixm = Settings.m18813lCixm(this.f16735hKqkFVOX, FVRkcAUBdBL.CYQbcfHJkfKqTM, false);
        ecrQTnpuWeUzy2.f18707Cixm = str;
        int i6 = ecrQTnpuWeUzy2.f18723jtfZsNJMlC;
        if (i6 < 100 || i6 == 600) {
            ecrQTnpuWeUzy2.f18690DjtfZs = 0;
            ecrQTnpuWeUzy2.f18714LdHgwGPDjtfZsNJM = 0;
            ecrQTnpuWeUzy2.f18691lCixm = "";
            ecrQTnpuWeUzy2.f18702ZsNJMlCixm = "";
        } else {
            String str2 = ecrQTnpuWeUzy.f18577jtfZsNJMlC;
            if (this.f16715RSAaY.f18558VOXoBRSAa != lCixm.m19834fZsNJMl(str2, "nonce")) {
                VOXoBRSAaYbLdHgw.m24701RSAaYb(socket2);
                Server.m19778oBRSAaY(socket2);
                return;
            }
            String strM19835lCixm = lCixm.m19835lCixm(str2, "/obs");
            if (strM19835lCixm.length() > 0 && strM19835lCixm.split("\\.").length == 3) {
                strM19835lCixm = strM19835lCixm.substring(0, strM19835lCixm.lastIndexOf(46));
            }
            ecrQTnpuWeUzy2.f18702ZsNJMlCixm = strM19835lCixm;
            ecrQTnpuWeUzy2.f18691lCixm = lCixm.m19835lCixm(str2, "/os");
            ecrQTnpuWeUzy2.f18714LdHgwGPDjtfZsNJM = lCixm.m19834fZsNJMl(str2, "port");
            ecrQTnpuWeUzy2.f18690DjtfZs = lCixm.m19834fZsNJMl(str2, "hdr");
        }
        int iAbs = Math.abs(ecrQTnpuWeUzy2.f18709ixm - 1220) / 2;
        int iAbs2 = Math.abs(ecrQTnpuWeUzy2.f18692RSAaYb - 700) / 2;
        int iFloor = (int) Math.floor(Math.random() * 3.0d);
        if (iFloor == 0) {
            ecrQTnpuWeUzy2.f18724hKqkFVOX = iAbs;
            ecrQTnpuWeUzy2.f18710EcrQTnpuWeUz += iAbs2;
        } else if (iFloor != 1) {
            ecrQTnpuWeUzy2.f18724hKqkFVOX += iAbs;
            ecrQTnpuWeUzy2.f18710EcrQTnpuWeUz = (ecrQTnpuWeUzy2.f18692RSAaYb - iAbs2) - 72;
        } else {
            ecrQTnpuWeUzy2.f18724hKqkFVOX += iAbs;
            ecrQTnpuWeUzy2.f18710EcrQTnpuWeUz = iAbs2 + 64;
        }
        int iM19904LdHgwGPDjtfZsNJM = this.f16713VOXoBRSAa.m19874fZsNJMl(ecrQTnpuWeUzy2) ? this.f16713VOXoBRSAa.m19904LdHgwGPDjtfZsNJM(socket2, this.f16734tfZsNJMlCixm) : R.string.e_encoder_init;
        this.f16721OXoBRSAa = 6;
        if (iM19904LdHgwGPDjtfZsNJM <= 0) {
            ecrQTnpuWeUzy2.f18700zyhKqkFVO = socket2.getRemoteSocketAddress().toString().contains("127.0.0.1") ? "USB" : "WIFI/LAN";
            return;
        }
        this.f16734tfZsNJMlCixm.sendEmptyMessage(4);
        StringBuilder sb = new StringBuilder();
        if (iM19904LdHgwGPDjtfZsNJM == R.string.e_encoder_init) {
            sb.append(String.format(this.f16735hKqkFVOX.getString(R.string.e_encoder_init), this.f16735hKqkFVOX.getString(R.string.video)));
        } else {
            sb.append(this.f16735hKqkFVOX.getString(iM19904LdHgwGPDjtfZsNJM));
        }
        UB.m18950qkFVOXoBRSAaY(sb.toString());
        sb.append(' ');
        sb.append(this.f16735hKqkFVOX.getString(R.string.e_restart_hint));
        this.f16734tfZsNJMlCixm.obtainMessage(5, sb.toString()).sendToTarget();
        VOXoBRSAaYbLdHgw.m24701RSAaYb(socket2);
        Server.m19778oBRSAaY(socket2);
    }
}
