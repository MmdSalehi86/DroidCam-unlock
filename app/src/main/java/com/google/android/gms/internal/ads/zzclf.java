package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class zzclf extends WebViewClient implements zzcms {

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final /* synthetic */ int f32012Cixm = 0;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f32013vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzcmr f32014lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f32015;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f32016xb13f1487;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f32018zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public zzboi f32019EcrQTnpuWeU;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public zzdzl f32021LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f32023XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzcmq f32024zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f32025eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final zzekr f32026SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzbog f32027ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.zzb f32028x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzad f32030YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f32031Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f32032sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zzdky f32033Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbhp f32034EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f32035YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public View.OnAttachStateChangeListener f32037zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zza f32038LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f32041VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public zzbyf f32042Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzr f32043jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public zzcdn f32044Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public zzdbn f32045tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcku f32046hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final HashMap f32020VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Object f32022RSAaY = new Object();

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f32029OXoBRSAa = 0;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public String f32036YbLdHgw = "";

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public String f32017OXoBRS = "";

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public zzbya f32040ixm = null;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final HashSet f32039MlCixm = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29591YbLdHgwGPDjt)).split(",")));

    public zzclf(zzcku zzckuVar, zzbhp zzbhpVar, boolean z, zzbyf zzbyfVar, zzbya zzbyaVar, zzekr zzekrVar) {
        this.f32034EcrQTnpuWeUz = zzbhpVar;
        this.f32046hKqkFVOX = zzckuVar;
        this.f32016xb13f1487 = z;
        this.f32042Cixm = zzbyfVar;
        this.f32026SAaYbLdH = zzekrVar;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static final boolean m32728x30d4d93a(zzcku zzckuVar) {
        return zzckuVar.mo32669eUzyhK() != null && zzckuVar.mo32669eUzyhK().m35605EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static WebResourceResponse m32729XoBRSAaYbLdHgw() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29864sNJMlCixm)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public static final boolean m32730bLdHgwGPDjtfZs(boolean z, zzcku zzckuVar) {
        return (!z || zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY() || zzckuVar.mo32673vIEcrQTnpuWeU().equals("interstitial_mb")) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            mo32784bLdHgwGPDjt(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.f32022RSAaY) {
            try {
                zzcku zzckuVar = this.f32046hKqkFVOX;
                if (zzckuVar.mo32685OXoBRS()) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Blank page loaded, 1...");
                    zzckuVar.mo32704EcrQTnpuWeUz();
                    return;
                }
                this.f32035YbLdHgwG = true;
                zzcmr zzcmrVar = this.f32014lCixm;
                if (zzcmrVar != null) {
                    zzcmrVar.mo31719zyhKqkFVOX();
                    this.f32014lCixm = null;
                }
                m32752XoBRSAaYbLdH();
                zzcku zzckuVar2 = this.f32046hKqkFVOX;
                if (zzckuVar2.mo32720Cixm() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29817QTnpuWeUzyhKq)).booleanValue()) {
                        zzckuVar2.mo32720Cixm().m26947ixm(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f32025eUzyhK = true;
        this.f32029OXoBRSAa = i;
        this.f32036YbLdHgw = str;
        this.f32017OXoBRS = str2;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return m32741lCixm(str, Collections.EMPTY_MAP);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case EMPTY_TPAT_ERROR_VALUE:
                    case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32731EcrQTnpuWeUzy(String str, zzbpq zzbpqVar) {
        synchronized (this.f32022RSAaY) {
            try {
                HashMap map = this.f32020VOXoBRSAa;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(zzbpqVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo32732DjtfZs() {
        zzcdn zzcdnVar = this.f32044Cixm;
        if (zzcdnVar != null) {
            zzcku zzckuVar = this.f32046hKqkFVOX;
            WebView webViewMo32702Cixm = zzckuVar.mo32702Cixm();
            if (ViewCompat.m4941xb13f1487(webViewMo32702Cixm)) {
                m32734lCixm(webViewMo32702Cixm, zzcdnVar, 10);
                return;
            }
            m32742EcrQTnpuWeU();
            zzckv zzckvVar = new zzckv(this, zzcdnVar);
            this.f32037zyhK = zzckvVar;
            ((View) zzckuVar).addOnAttachStateChangeListener(zzckvVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.zzbyu] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m32733lCixm(boolean z, int i, boolean z2) {
        com.google.android.gms.ads.internal.client.zza zzaVar;
        zzdky zzdkyVar;
        zzcku zzckuVar = this.f32046hKqkFVOX;
        boolean zM32730bLdHgwGPDjtfZs = m32730bLdHgwGPDjtfZs(zzckuVar.mo32694ZsNJMlCixm(), zzckuVar);
        boolean z3 = true;
        if (!zM32730bLdHgwGPDjtfZs && z2) {
            z3 = false;
        }
        if (zM32730bLdHgwGPDjtfZs) {
            zzaVar = null;
            zzdkyVar = null;
        } else {
            zzaVar = this.f32038LdHgwGPDjtfZsNJM;
            zzdkyVar = null;
        }
        zzdky zzdkyVar2 = zzdkyVar;
        m32766zyhKqkFVOX(new AdOverlayInfoParcel(zzaVar, this.f32043jtfZsNJMlC, this.f32030YbLdHgwGPDjtfZsN, zzckuVar, z, i, zzckuVar.mo32491RSAaYbLdHgwGP(), z3 ? zzdkyVar2 : this.f32033Cixm, m32728x30d4d93a(zzckuVar) ? this.f32026SAaYbLdH : zzdkyVar2));
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m32734lCixm(final View view, final zzcdn zzcdnVar, final int i) {
        if (!zzcdnVar.zzc() || i <= 0) {
            return;
        }
        zzcdnVar.mo32160EcrQTnpuWeUzy(view);
        if (zzcdnVar.zzc()) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcld
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32009hKqkFVOX.m32773zyhKq(view, zzcdnVar, i);
                }
            }, 100L);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final /* synthetic */ void m32779OXoBRSAaYbL(boolean z, long j) {
        this.f32046hKqkFVOX.mo32489xad4fce11(z, j);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32736RSAaYb(String str) {
        synchronized (this.f32022RSAaY) {
            try {
                List list = (List) this.f32020VOXoBRSAa.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void mo32737lCixm() {
        zzdky zzdkyVar = this.f32033Cixm;
        if (zzdkyVar != null) {
            zzdkyVar.mo32737lCixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean mo32738fZsNJMl() {
        boolean z;
        synchronized (this.f32022RSAaY) {
            z = this.f32016xb13f1487;
        }
        return z;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m32739EcrQTnpuWeU(boolean z, long j) {
        m32779OXoBRSAaYbL(true, j);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final void m32740xa7fb02d5(boolean z, int i, String str, String str2, boolean z2) {
        zzcku zzckuVar = this.f32046hKqkFVOX;
        boolean zMo32694ZsNJMlCixm = zzckuVar.mo32694ZsNJMlCixm();
        boolean zM32730bLdHgwGPDjtfZs = m32730bLdHgwGPDjtfZs(zMo32694ZsNJMlCixm, zzckuVar);
        boolean z3 = true;
        if (!zM32730bLdHgwGPDjtfZs && z2) {
            z3 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zM32730bLdHgwGPDjtfZs ? null : this.f32038LdHgwGPDjtfZsNJM;
        zzcle zzcleVar = zMo32694ZsNJMlCixm ? null : new zzcle(zzckuVar, this.f32043jtfZsNJMlC);
        zzbog zzbogVar = this.f32027ZsNJMlCixm;
        zzekr zzekrVar = null;
        zzboi zzboiVar = this.f32019EcrQTnpuWeU;
        boolean z4 = z3;
        zzcle zzcleVar2 = zzcleVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.f32030YbLdHgwGPDjtfZsN;
        VersionInfoParcel versionInfoParcelMo32491RSAaYbLdHgwGP = zzckuVar.mo32491RSAaYbLdHgwGP();
        zzdky zzdkyVar = z4 ? null : this.f32033Cixm;
        if (m32728x30d4d93a(zzckuVar)) {
            zzekrVar = this.f32026SAaYbLdH;
        }
        m32766zyhKqkFVOX(new AdOverlayInfoParcel(zzaVar, zzcleVar2, zzbogVar, zzboiVar, zzadVar, zzckuVar, z, i, str, str2, versionInfoParcelMo32491RSAaYbLdHgwGP, zzdkyVar, zzekrVar));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02e3 A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #11 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0026, B:12:0x0036, B:14:0x003d, B:16:0x004b, B:18:0x0067, B:20:0x0080, B:22:0x0097, B:23:0x009a, B:25:0x009d, B:28:0x00b9, B:30:0x00cd, B:33:0x00e8, B:78:0x01c8, B:50:0x017c, B:97:0x02cd, B:100:0x02dd, B:102:0x02e3, B:104:0x02f1, B:86:0x024b, B:87:0x027e, B:85:0x0219, B:49:0x014b, B:32:0x00db, B:88:0x027f, B:90:0x0289, B:92:0x028f, B:94:0x02c2), top: B:112:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:83:0x020e A[Catch: all -> 0x01bb, TryCatch #12 {all -> 0x01bb, blocks: (B:71:0x01a0, B:73:0x01b2, B:77:0x01be, B:81:0x01fc, B:83:0x020e, B:84:0x0215), top: B:111:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02cd A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #11 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0026, B:12:0x0036, B:14:0x003d, B:16:0x004b, B:18:0x0067, B:20:0x0080, B:22:0x0097, B:23:0x009a, B:25:0x009d, B:28:0x00b9, B:30:0x00cd, B:33:0x00e8, B:78:0x01c8, B:50:0x017c, B:97:0x02cd, B:100:0x02dd, B:102:0x02e3, B:104:0x02f1, B:86:0x024b, B:87:0x027e, B:85:0x0219, B:49:0x014b, B:32:0x00db, B:88:0x027f, B:90:0x0289, B:92:0x028f, B:94:0x02c2), top: B:112:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final WebResourceResponse m32741lCixm(String str, Map map) throws Throwable {
        WebResourceResponse webResourceResponse;
        int i;
        InputStream inputStream;
        InputStream inputStreamM31048x30d4d93a;
        Long l;
        final boolean z;
        final boolean z2;
        final boolean z3;
        String string;
        try {
            Map map2 = new HashMap();
            zzcku zzckuVar = this.f32046hKqkFVOX;
            if (zzckuVar.mo32669eUzyhK() != null) {
                map2 = zzckuVar.mo32669eUzyhK().f39288yhKqkFVOXoB;
            }
            String strM32222zyhKqkFVOX = zzceb.m32222zyhKqkFVOX(str, zzckuVar.getContext(), this.f32031Cixm, map2);
            if (!strM32222zyhKqkFVOX.equals(str)) {
                return m32785Cixm(strM32222zyhKqkFVOX, map);
            }
            Parcelable.Creator<zzbhb> creator = zzbhb.CREATOR;
            zzbhb zzbhbVarM31057x30d4d93a = zzbhb.m31057x30d4d93a(Uri.parse(str));
            if (zzbhbVarM31057x30d4d93a != null) {
                HashMap map3 = new HashMap();
                map3.put("Access-Control-Allow-Origin", "*");
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listM37404oBRSAaY = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy('-')).m37404oBRSAaY(uri.getQueryParameter("range"));
                    if (listM37404oBRSAaY.size() == 2) {
                        int i2 = Integer.parseInt((String) listM37404oBRSAaY.get(0));
                        int i3 = Integer.parseInt((String) listM37404oBRSAaY.get(1)) + 1;
                        if (i2 > 0) {
                            zzbhbVarM31057x30d4d93a.f29330lCixm = i2;
                        }
                        i = i3 - i2;
                    } else {
                        i = -1;
                    }
                } else {
                    i = -1;
                }
                String str2 = "X-Afma-Gcache-CachedBytes";
                webResourceResponse = null;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29508JMlCi)).booleanValue()) {
                    zzbhbVarM31057x30d4d93a.f29335ZsNJMlCixm = zzgua.m37411zyhKqkFVOX(zzckuVar.mo32497zyhKq());
                    zzbhbVarM31057x30d4d93a.f29331EcrQTnpuWeU = zzckuVar.mo32500OXoBRSAaYbL();
                    if (zzbhbVarM31057x30d4d93a.f29334zyhKqkFVO) {
                        l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30346YbLdHgwGPDjtfZsNJ);
                    } else {
                        l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30036PDjtfZsNJMlCix);
                    }
                    try {
                        long jLongValue = l.longValue();
                        long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
                        com.google.android.gms.ads.internal.zzt.m27420jtfZsNJMlC();
                        Future futureM31067zyhKqkFVOX = zzbhm.m31067zyhKqkFVOX(zzckuVar.getContext(), zzbhbVarM31057x30d4d93a);
                        try {
                            zzbhn zzbhnVar = (zzbhn) futureM31067zyhKqkFVOX.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                try {
                                    map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbhnVar.m31071ixm()));
                                    map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbhnVar.m31070RSAaYb()));
                                    map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbhnVar.m31072jtfZsNJMlC()));
                                    map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbhnVar.m31073oBRSAaY()));
                                    inputStreamM31048x30d4d93a = zzbhnVar.m31069EcrQTnpuWeUzy();
                                    if (i != -1) {
                                        try {
                                            inputStreamM31048x30d4d93a = zzgzm.m37671EcrQTnpuWeUzy(inputStreamM31048x30d4d93a, i);
                                        } catch (InterruptedException e) {
                                            e = e;
                                            z3 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM31067zyhKqkFVOX.cancel(true);
                                            Thread.currentThread().interrupt();
                                            final long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckz
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f31995hKqkFVOX.m32760ixm(z3, jMo28735EcrQTnpuWeUzy2);
                                                }
                                            });
                                            StringBuilder sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy2).length() + 24);
                                            sb.append("Cache connection took ");
                                            sb.append(jMo28735EcrQTnpuWeUzy2);
                                            sb.append("ms");
                                            string = sb.toString();
                                        } catch (ExecutionException e2) {
                                            e = e2;
                                            z2 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM31067zyhKqkFVOX.cancel(true);
                                            final long jMo28735EcrQTnpuWeUzy3 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy3);
                                                }
                                            });
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy3).length() + 24);
                                            sb2.append("Cache connection took ");
                                            sb2.append(jMo28735EcrQTnpuWeUzy3);
                                            sb2.append("ms");
                                            string = sb2.toString();
                                        } catch (TimeoutException e3) {
                                            e = e3;
                                            z2 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM31067zyhKqkFVOX.cancel(true);
                                            final long jMo28735EcrQTnpuWeUzy4 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy4);
                                                }
                                            });
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy4).length() + 24);
                                            sb3.append("Cache connection took ");
                                            sb3.append(jMo28735EcrQTnpuWeUzy4);
                                            sb3.append("ms");
                                            string = sb3.toString();
                                        }
                                    }
                                    final long jMo28735EcrQTnpuWeUzy5 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                    final boolean z4 = true;
                                    com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable(z4, jMo28735EcrQTnpuWeUzy5) { // from class: com.google.android.gms.internal.ads.zzckx

                                        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
                                        public final /* synthetic */ long f31988EcrQTnpuWeUz;

                                        {
                                            this.f31988EcrQTnpuWeUz = jMo28735EcrQTnpuWeUzy5;
                                        }

                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f31989hKqkFVOX.m32739EcrQTnpuWeU(true, this.f31988EcrQTnpuWeUz);
                                        }
                                    });
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy5).length() + 24);
                                    sb4.append("Cache connection took ");
                                    sb4.append(jMo28735EcrQTnpuWeUzy5);
                                    sb4.append("ms");
                                    string = sb4.toString();
                                } catch (Throwable th) {
                                    th = th;
                                    z = 1;
                                    final long jMo28735EcrQTnpuWeUzy6 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcla
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f32003hKqkFVOX.m32776xm(z, jMo28735EcrQTnpuWeUzy6);
                                        }
                                    });
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy6).length() + 24);
                                    sb5.append("Cache connection took ");
                                    sb5.append(jMo28735EcrQTnpuWeUzy6);
                                    sb5.append("ms");
                                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb5.toString());
                                    throw th;
                                }
                            } catch (InterruptedException e4) {
                                e = e4;
                                inputStreamM31048x30d4d93a = null;
                            } catch (ExecutionException e5) {
                                e = e5;
                                inputStreamM31048x30d4d93a = null;
                                z2 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureM31067zyhKqkFVOX.cancel(true);
                                final long jMo28735EcrQTnpuWeUzy7 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy7);
                                    }
                                });
                                StringBuilder sb6 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy7).length() + 24);
                                sb6.append("Cache connection took ");
                                sb6.append(jMo28735EcrQTnpuWeUzy7);
                                sb6.append("ms");
                                string = sb6.toString();
                                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(string);
                                inputStream = inputStreamM31048x30d4d93a;
                                if (inputStream != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl()) {
                                }
                            } catch (TimeoutException e6) {
                                e = e6;
                                inputStreamM31048x30d4d93a = null;
                                z2 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureM31067zyhKqkFVOX.cancel(true);
                                final long jMo28735EcrQTnpuWeUzy8 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy8);
                                    }
                                });
                                StringBuilder sb7 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy8).length() + 24);
                                sb7.append("Cache connection took ");
                                sb7.append(jMo28735EcrQTnpuWeUzy8);
                                sb7.append("ms");
                                string = sb7.toString();
                                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(string);
                                inputStream = inputStreamM31048x30d4d93a;
                                if (inputStream != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl()) {
                                }
                            }
                        } catch (InterruptedException e7) {
                            e = e7;
                            inputStreamM31048x30d4d93a = null;
                            z3 = false;
                        } catch (ExecutionException e8) {
                            e = e8;
                            inputStreamM31048x30d4d93a = null;
                            z2 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureM31067zyhKqkFVOX.cancel(true);
                            final long jMo28735EcrQTnpuWeUzy9 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy9);
                                }
                            });
                            StringBuilder sb8 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy9).length() + 24);
                            sb8.append("Cache connection took ");
                            sb8.append(jMo28735EcrQTnpuWeUzy9);
                            sb8.append("ms");
                            string = sb8.toString();
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(string);
                            inputStream = inputStreamM31048x30d4d93a;
                            if (inputStream != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl()) {
                            }
                        } catch (TimeoutException e9) {
                            e = e9;
                            inputStreamM31048x30d4d93a = null;
                            z2 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30245zyhKqkFVO)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureM31067zyhKqkFVOX.cancel(true);
                            final long jMo28735EcrQTnpuWeUzy10 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcky
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f31992hKqkFVOX.m32779OXoBRSAaYbL(z2, jMo28735EcrQTnpuWeUzy10);
                                }
                            });
                            StringBuilder sb9 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy10).length() + 24);
                            sb9.append("Cache connection took ");
                            sb9.append(jMo28735EcrQTnpuWeUzy10);
                            sb9.append("ms");
                            string = sb9.toString();
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(string);
                            inputStream = inputStreamM31048x30d4d93a;
                            if (inputStream != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = 0;
                        }
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(string);
                    } catch (Throwable th3) {
                        th = th3;
                        z = str2;
                    }
                } else {
                    zzbgy zzbgyVarM31041ixm = com.google.android.gms.ads.internal.zzt.m27412zyhKq().m31041ixm(zzbhbVarM31057x30d4d93a);
                    if (zzbgyVarM31041ixm == null || !zzbgyVarM31041ixm.m31052zyhKqkFVOX()) {
                        inputStream = null;
                    } else {
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbgyVarM31041ixm.m31054oBRSAaYb()));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbgyVarM31041ixm.m31053sNJMlC()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbgyVarM31041ixm.m31050xm()));
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbgyVarM31041ixm.m31051qkFVOXoB()));
                        inputStreamM31048x30d4d93a = zzbgyVarM31041ixm.m31048x30d4d93a();
                        if (i != -1) {
                            inputStreamM31048x30d4d93a = zzgzm.m37671EcrQTnpuWeUzy(inputStreamM31048x30d4d93a, i);
                        }
                    }
                    if (inputStream != null) {
                        return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                    }
                }
                inputStream = inputStreamM31048x30d4d93a;
                if (inputStream != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, inputStream);
                }
            } else {
                webResourceResponse = null;
            }
            return (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl() || !((Boolean) zzbkm.f30509EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) ? webResourceResponse : m32785Cixm(str, map);
        } catch (Exception e10) {
            e = e10;
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest");
            return m32729XoBRSAaYbLdHgw();
        } catch (NoClassDefFoundError e11) {
            e = e11;
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdWebViewClient.interceptRequest");
            return m32729XoBRSAaYbLdHgw();
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m32742EcrQTnpuWeU() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f32037zyhK;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.f32046hKqkFVOX).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final void mo32743fZsNJMlCix(int i, int i2) {
        zzbya zzbyaVar = this.f32040ixm;
        if (zzbyaVar != null) {
            zzbyaVar.m31971DjtfZs(i, i2);
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final boolean m32744JMlC() {
        boolean z;
        synchronized (this.f32022RSAaY) {
            z = this.f32041VOXoBRSAaYb;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void mo32745puWeUzyh(boolean z) {
        synchronized (this.f32022RSAaY) {
            this.f32041VOXoBRSAaYb = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo32746zyhKqkFVO(boolean z) {
        synchronized (this.f32022RSAaY) {
            this.f32032sNJMlCixm = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void mo32747NJMlC(zzctj zzctjVar) {
        m32736RSAaYb("/click");
        m32731EcrQTnpuWeUzy("/click", zzbpp.m31639EcrQTnpuWeUzy(this.f32033Cixm, zzctjVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final void mo32748vIEcrQTnpuWeUz(zzctj zzctjVar, zzekg zzekgVar, zzdzl zzdzlVar) {
        m32736RSAaYb("/open");
        m32731EcrQTnpuWeUzy("/open", new zzbqd(this.f32028x6428a58a, this.f32040ixm, zzekgVar, zzdzlVar, zzctjVar, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo32749lCixm() {
        synchronized (this.f32022RSAaY) {
        }
        this.f32015++;
        m32752XoBRSAaYbLdH();
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final void mo32750npuWeUzy(com.google.android.gms.ads.internal.zzb zzbVar) {
        this.f32028x6428a58a = zzbVar;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final ViewTreeObserver.OnScrollChangedListener m32751TnpuWeUzyhK() {
        synchronized (this.f32022RSAaY) {
        }
        return null;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m32752XoBRSAaYbLdH() {
        if (this.f32024zyhKqkFVO != null && ((this.f32035YbLdHgwG && this.f32015 <= 0) || this.f32013vIEcrQTnpuWeU || this.f32025eUzyhK)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue()) {
                zzcku zzckuVar = this.f32046hKqkFVOX;
                if (zzckuVar.mo32481DjtfZs() != null) {
                    zzbix.m31400zyhKqkFVOX(zzckuVar.mo32481DjtfZs().m31407ixm(), zzckuVar.mo32495YbLdHgwGPDjtfZsN(), "awfllc");
                }
            }
            zzcmq zzcmqVar = this.f32024zyhKqkFVO;
            boolean z = false;
            if (!this.f32013vIEcrQTnpuWeU && !this.f32025eUzyhK) {
                z = true;
            }
            zzcmqVar.mo26928zyhKqkFVOX(z, this.f32029OXoBRSAa, this.f32036YbLdHgw, this.f32017OXoBRS);
            this.f32024zyhKqkFVO = null;
        }
        this.f32046hKqkFVOX.mo32690RSAaY();
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m32753xad4fce11(boolean z, int i, String str, boolean z2, boolean z3) {
        zzcku zzckuVar = this.f32046hKqkFVOX;
        boolean zMo32694ZsNJMlCixm = zzckuVar.mo32694ZsNJMlCixm();
        boolean zM32730bLdHgwGPDjtfZs = m32730bLdHgwGPDjtfZs(zMo32694ZsNJMlCixm, zzckuVar);
        boolean z4 = true;
        if (!zM32730bLdHgwGPDjtfZs && z2) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zM32730bLdHgwGPDjtfZs ? null : this.f32038LdHgwGPDjtfZsNJM;
        zzcle zzcleVar = zMo32694ZsNJMlCixm ? null : new zzcle(zzckuVar, this.f32043jtfZsNJMlC);
        zzbog zzbogVar = this.f32027ZsNJMlCixm;
        zzekr zzekrVar = null;
        zzboi zzboiVar = this.f32019EcrQTnpuWeU;
        boolean z5 = z4;
        zzcle zzcleVar2 = zzcleVar;
        com.google.android.gms.ads.internal.overlay.zzad zzadVar = this.f32030YbLdHgwGPDjtfZsN;
        VersionInfoParcel versionInfoParcelMo32491RSAaYbLdHgwGP = zzckuVar.mo32491RSAaYbLdHgwGP();
        zzdky zzdkyVar = z5 ? null : this.f32033Cixm;
        if (m32728x30d4d93a(zzckuVar)) {
            zzekrVar = this.f32026SAaYbLdH;
        }
        m32766zyhKqkFVOX(new AdOverlayInfoParcel(zzaVar, zzcleVar2, zzbogVar, zzboiVar, zzadVar, zzckuVar, z, i, str, versionInfoParcelMo32491RSAaYbLdHgwGP, zzdkyVar, zzekrVar, z3));
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final void mo26339zyhKq() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.f32038LdHgwGPDjtfZsNJM;
        if (zzaVar != null) {
            zzaVar.mo26339zyhKq();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final void mo32754xb182ba07(zzfkf zzfkfVar) {
        zzcku zzckuVar = this.f32046hKqkFVOX;
        if (com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32206zyhKqkFVOX(zzckuVar.getContext())) {
            m32736RSAaYb("/logScionEvent");
            new HashMap();
            m32731EcrQTnpuWeUzy("/logScionEvent", new zzbpw(zzckuVar.getContext(), zzfkfVar.f39288yhKqkFVOXoB));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void mo32755OXoBRSAa(boolean z) {
        synchronized (this.f32022RSAaY) {
            this.f32018zyhKq = z;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo32756RSAaYbLdHgwGP() {
        this.f32015--;
        m32752XoBRSAaYbLdH();
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m32772LdHgwGPDjtfZsNJM(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbpq) it.next()).mo31636zyhKqkFVOX(this.f32046hKqkFVOX, map);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m32758qkFVOXoB(boolean z) {
        this.f32031Cixm = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final zzdzl mo32759sNJMlCixm() {
        return this.f32021LdHgwGPDjtfZ;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void mo32761qkFVOXoBRSAaY(int i, int i2, boolean z) {
        zzbyf zzbyfVar = this.f32042Cixm;
        if (zzbyfVar != null) {
            zzbyfVar.m31990puWeUzyhK(i, i2);
        }
        zzbya zzbyaVar = this.f32040ixm;
        if (zzbyaVar != null) {
            zzbyaVar.m31972fZsNJMl(i, i2, false);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32762ixm(String str, zzbpq zzbpqVar) {
        synchronized (this.f32022RSAaY) {
            try {
                List list = (List) this.f32020VOXoBRSAa.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbpqVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void mo32763qkFVOXoB(zzctj zzctjVar, zzekg zzekgVar, zzfsc zzfscVar) {
        m32736RSAaYb("/click");
        if (zzekgVar == null || zzfscVar == null) {
            m32731EcrQTnpuWeUzy("/click", zzbpp.m31639EcrQTnpuWeUzy(this.f32033Cixm, zzctjVar));
        } else {
            m32731EcrQTnpuWeUzy("/click", zzflj.m35731zyhKqkFVOX(zzekgVar, zzfscVar, zzctjVar, this.f32033Cixm));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void mo32764YbLdHgw() {
        synchronized (this.f32022RSAaY) {
            this.f32023XoBRSAaYbLdHgw = false;
            this.f32016xb13f1487 = true;
            zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcku zzckuVar = this.f32004hKqkFVOX.f32046hKqkFVOX;
                    zzckuVar.mo32688zyhKq();
                    com.google.android.gms.ads.internal.overlay.zzm zzmVarMo32720Cixm = zzckuVar.mo32720Cixm();
                    if (zzmVarMo32720Cixm != null) {
                        zzmVarMo32720Cixm.m26935VOXoBRSAa();
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void mo32765EcrQTnpuWeUzyhK(com.google.android.gms.ads.internal.client.zza zzaVar, zzbog zzbogVar, com.google.android.gms.ads.internal.overlay.zzr zzrVar, zzboi zzboiVar, com.google.android.gms.ads.internal.overlay.zzad zzadVar, boolean z, zzbpt zzbptVar, com.google.android.gms.ads.internal.zzb zzbVar, zzbyh zzbyhVar, zzcdn zzcdnVar, zzekg zzekgVar, zzfsc zzfscVar, zzdzl zzdzlVar, zzbql zzbqlVar, zzdky zzdkyVar, zzbqk zzbqkVar, zzbqe zzbqeVar, zzbpr zzbprVar, zzctj zzctjVar, zzeao zzeaoVar, zzdbs zzdbsVar, zzdbn zzdbnVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.f32046hKqkFVOX.getContext(), zzcdnVar, null) : zzbVar;
        zzcku zzckuVar = this.f32046hKqkFVOX;
        this.f32040ixm = new zzbya(zzckuVar, zzbyhVar);
        this.f32044Cixm = zzcdnVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29671EcrQTnpuWeUzy)).booleanValue()) {
            m32731EcrQTnpuWeUzy("/adMetadata", new zzbof(zzbogVar));
        }
        if (zzboiVar != null) {
            m32731EcrQTnpuWeUzy("/appEvent", new zzboh(zzboiVar));
        }
        m32731EcrQTnpuWeUzy("/backButton", zzbpp.f30727fZsNJMl);
        m32731EcrQTnpuWeUzy("/refresh", zzbpp.f30742YbLdHgwGPDjtfZsN);
        m32731EcrQTnpuWeUzy("/canOpenApp", zzbpp.f30724EcrQTnpuWeUzy);
        m32731EcrQTnpuWeUzy("/canOpenURLs", zzbpp.f30741zyhKqkFVOX);
        m32731EcrQTnpuWeUzy("/canOpenIntents", zzbpp.f30738ixm);
        m32731EcrQTnpuWeUzy("/close", zzbpp.f30726RSAaYb);
        m32731EcrQTnpuWeUzy("/customClose", zzbpp.f30751oBRSAaY);
        m32731EcrQTnpuWeUzy("/instrument", zzbpp.f30744zyhKq);
        m32731EcrQTnpuWeUzy("/delayPageLoaded", zzbpp.f30728EcrQTnpuWeU);
        m32731EcrQTnpuWeUzy("/delayPageClosed", zzbpp.f30750zyhKqkFVOX);
        m32731EcrQTnpuWeUzy("/getLocationInfo", zzbpp.f30749OXoBRSAaYbL);
        m32731EcrQTnpuWeUzy("/log", zzbpp.f30748qkFVOXoBRSAaY);
        m32731EcrQTnpuWeUzy("/mraid", new zzbpx(zzbVar2, this.f32040ixm, zzbyhVar));
        zzbyf zzbyfVar = this.f32042Cixm;
        if (zzbyfVar != null) {
            m32731EcrQTnpuWeUzy("/mraidLoaded", zzbyfVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        m32731EcrQTnpuWeUzy("/open", new zzbqd(zzbVar3, this.f32040ixm, zzekgVar, zzdzlVar, zzctjVar, zzdbsVar));
        m32731EcrQTnpuWeUzy("/precache", new zzcjb());
        m32731EcrQTnpuWeUzy("/touch", zzbpp.f30729lCixm);
        m32731EcrQTnpuWeUzy("/video", zzbpp.f30725DjtfZs);
        m32731EcrQTnpuWeUzy("/videoMeta", zzbpp.f30736qkFVOXoB);
        if (zzekgVar == null || zzfscVar == null) {
            m32731EcrQTnpuWeUzy("/click", zzbpp.m31639EcrQTnpuWeUzy(zzdkyVar, zzctjVar));
            m32731EcrQTnpuWeUzy("/httpTrack", zzbpp.f30746jtfZsNJMlC);
        } else {
            m32731EcrQTnpuWeUzy("/click", zzflj.m35731zyhKqkFVOX(zzekgVar, zzfscVar, zzctjVar, zzdkyVar));
            m32731EcrQTnpuWeUzy("/httpTrack", zzflj.m35730EcrQTnpuWeUzy(zzekgVar, zzfscVar));
        }
        if (com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32206zyhKqkFVOX(zzckuVar.getContext())) {
            Map map = new HashMap();
            if (zzckuVar.mo32669eUzyhK() != null) {
                map = zzckuVar.mo32669eUzyhK().f39288yhKqkFVOXoB;
            }
            m32731EcrQTnpuWeUzy("/logScionEvent", new zzbpw(zzckuVar.getContext(), map));
        }
        if (zzbptVar != null) {
            m32731EcrQTnpuWeUzy("/setInterstitialProperties", new zzbps(zzbptVar));
        }
        if (zzbqlVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue()) {
                m32731EcrQTnpuWeUzy("/inspectorNetworkExtras", zzbqlVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29948oBRSAa)).booleanValue() && zzbqkVar != null) {
            m32731EcrQTnpuWeUzy("/shareSheet", zzbqkVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29677lCixm)).booleanValue() && zzeaoVar != null) {
            m32731EcrQTnpuWeUzy("/onDeviceStorageEvent", new zzbpy(zzeaoVar));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue() && zzbqeVar != null) {
            m32731EcrQTnpuWeUzy("/inspectorOutOfContextTest", zzbqeVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30321Cixm)).booleanValue() && zzbprVar != null) {
            m32731EcrQTnpuWeUzy("/inspectorStorage", zzbprVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29757EcrQTnpuWeU)).booleanValue()) {
            m32731EcrQTnpuWeUzy("/bindPlayStoreOverlay", zzbpp.f30732lCixm);
            m32731EcrQTnpuWeUzy("/presentPlayStoreOverlay", zzbpp.f30747xm);
            m32731EcrQTnpuWeUzy("/expandPlayStoreOverlay", zzbpp.f30733sNJMlCixm);
            m32731EcrQTnpuWeUzy("/collapsePlayStoreOverlay", zzbpp.f30745AaYbLdHgwGPDjtfZ);
            m32731EcrQTnpuWeUzy("/closePlayStoreOverlay", zzbpp.f30752hKqkFVOX);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29572kFVOXoBRSA)).booleanValue()) {
            m32731EcrQTnpuWeUzy("/setPAIDPersonalizationEnabled", zzbpp.f30730VOXoBRSAa);
            m32731EcrQTnpuWeUzy("/resetPAID", zzbpp.f30739EcrQTnpuWeUz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29966tfZsNJMlCi)).booleanValue() && zzckuVar.mo32669eUzyhK() != null && zzckuVar.mo32669eUzyhK().f39337qkFVOXoB) {
            m32731EcrQTnpuWeUzy("/writeToLocalStorage", zzbpp.f30731RSAaY);
            m32731EcrQTnpuWeUzy("/clearLocalStorageKeys", zzbpp.f30743LdHgwGPDjtfZsNJM);
        }
        this.f32038LdHgwGPDjtfZsNJM = zzaVar;
        this.f32043jtfZsNJMlC = zzrVar;
        this.f32027ZsNJMlCixm = zzbogVar;
        this.f32019EcrQTnpuWeU = zzboiVar;
        this.f32030YbLdHgwGPDjtfZsN = zzadVar;
        this.f32028x6428a58a = zzbVar3;
        this.f32033Cixm = zzdkyVar;
        this.f32021LdHgwGPDjtfZ = zzdzlVar;
        this.f32045tfZsNJMlCixm = zzdbnVar;
        this.f32023XoBRSAaYbLdHgw = z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32766zyhKqkFVOX(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbya zzbyaVar = this.f32040ixm;
        boolean zM31976YbLdHgwGPDjtfZsN = zzbyaVar != null ? zzbyaVar.m31976YbLdHgwGPDjtfZsN() : false;
        com.google.android.gms.ads.internal.zzt.m27414jtfZsNJMlC();
        com.google.android.gms.ads.internal.overlay.zzn.m26949zyhKqkFVOX(this.f32046hKqkFVOX.getContext(), adOverlayInfoParcel, !zM31976YbLdHgwGPDjtfZsN, this.f32021LdHgwGPDjtfZ);
        zzcdn zzcdnVar = this.f32044Cixm;
        if (zzcdnVar != null) {
            String str = adOverlayInfoParcel.f24235XoBRSAaYbLdHgw;
            if (str == null && (zzcVar = adOverlayInfoParcel.f24251hKqkFVOX) != null) {
                str = zzcVar.f24268EcrQTnpuWeUz;
            }
            zzcdnVar.mo32165xm(str);
        }
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final ViewTreeObserver.OnGlobalLayoutListener m32767EcrQTnpuWeUzy() {
        synchronized (this.f32022RSAaY) {
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void mo32768npuWeUzy(zzcdn zzcdnVar) {
        this.f32044Cixm = zzcdnVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m32769YbLdHgwGPDjtfZsN(boolean z) {
        this.f32023XoBRSAaYbLdHgw = false;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final boolean m32770qkFVOXoBRSAaY() {
        boolean z;
        synchronized (this.f32022RSAaY) {
            z = this.f32032sNJMlCixm;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void mo32771sNJMlC(zzcmr zzcmrVar) {
        this.f32014lCixm = zzcmrVar;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m32773zyhKq(View view, zzcdn zzcdnVar, int i) {
        m32734lCixm(view, zzcdnVar, i - 1);
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m32774(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        zzcku zzckuVar = this.f32046hKqkFVOX;
        boolean zMo32694ZsNJMlCixm = zzckuVar.mo32694ZsNJMlCixm();
        boolean z3 = false;
        boolean z4 = m32730bLdHgwGPDjtfZs(zMo32694ZsNJMlCixm, zzckuVar) || z2;
        if (z4 || !z) {
            z3 = true;
        }
        m32766zyhKqkFVOX(new AdOverlayInfoParcel(zzcVar, z4 ? null : this.f32038LdHgwGPDjtfZsNJM, zMo32694ZsNJMlCixm ? null : this.f32043jtfZsNJMlC, this.f32030YbLdHgwGPDjtfZsN, zzckuVar.mo32491RSAaYbLdHgwGP(), zzckuVar, z3 ? null : this.f32033Cixm, str));
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.zzb mo32775jtfZsNJMlC() {
        return this.f32028x6428a58a;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void mo32777sNJMlCi(zzdbn zzdbnVar) {
        this.f32045tfZsNJMlCixm = zzdbnVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32778qkFVOXoBRSAaY() {
        zzcdn zzcdnVar = this.f32044Cixm;
        if (zzcdnVar != null) {
            zzcdnVar.mo32161RSAaYb();
            this.f32044Cixm = null;
        }
        m32742EcrQTnpuWeU();
        synchronized (this.f32022RSAaY) {
            try {
                this.f32020VOXoBRSAa.clear();
                this.f32038LdHgwGPDjtfZsNJM = null;
                this.f32043jtfZsNJMlC = null;
                this.f32024zyhKqkFVO = null;
                this.f32014lCixm = null;
                this.f32027ZsNJMlCixm = null;
                this.f32019EcrQTnpuWeU = null;
                this.f32023XoBRSAaYbLdHgw = false;
                this.f32016xb13f1487 = false;
                this.f32041VOXoBRSAaYb = false;
                this.f32032sNJMlCixm = false;
                this.f32030YbLdHgwGPDjtfZsN = null;
                this.f32028x6428a58a = null;
                this.f32042Cixm = null;
                zzbya zzbyaVar = this.f32040ixm;
                if (zzbyaVar != null) {
                    zzbyaVar.m31973lCixm(true);
                    this.f32040ixm = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void m32780DjtfZsNJ(String str, String str2, int i) {
        zzekr zzekrVar = this.f32026SAaYbLdH;
        zzcku zzckuVar = this.f32046hKqkFVOX;
        m32766zyhKqkFVOX(new AdOverlayInfoParcel(zzckuVar, zzckuVar.mo32491RSAaYbLdHgwGP(), str, str2, 14, zzekrVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo32781zyhKqkFVOX() {
        zzbhp zzbhpVar = this.f32034EcrQTnpuWeUz;
        if (zzbhpVar != null) {
            zzbhpVar.m31078ixm(10005);
        }
        this.f32013vIEcrQTnpuWeU = true;
        this.f32029OXoBRSAa = 10004;
        this.f32036YbLdHgw = "Page loaded delay cancel.";
        m32752XoBRSAaYbLdH();
        this.f32046hKqkFVOX.destroy();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32782oBRSAaY(String str, Predicate predicate) {
        synchronized (this.f32022RSAaY) {
            try {
                List<zzbpq> list = (List) this.f32020VOXoBRSAa.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbpq zzbpqVar : list) {
                    if (predicate.apply(zzbpqVar)) {
                        arrayList.add(zzbpqVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final zzdbn mo32783VOXoBRSAaYb() {
        return this.f32045tfZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final void mo32784bLdHgwGPDjt(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.f32020VOXoBRSAa;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29603QTnpuWeUzyhK)).booleanValue() || com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32264RSAaYb() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    int i = zzclf.f32012Cixm;
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32264RSAaYb().m31398oBRSAaY(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29666Cixm)).booleanValue() && this.f32039MlCixm.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29558kFVOXoBRSAaYbL)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Parsing gmsg query params on BG thread: ".concat(path));
                zzhbw.m37812OXoBRSAaYbL(com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27321sNJMlCixm(uri), new zzckw(this, list, path, uri), zzcfr.f31542jtfZsNJMlC);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        m32772LdHgwGPDjtfZsNJM(com.google.android.gms.ads.internal.util.zzs.m27294ixm(uri), list, path);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final WebResourceResponse m32785Cixm(String str, Map map) throws Throwable {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                if (i > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                int i2 = zzfzr.f40298zyhKqkFVOX;
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                com.google.android.gms.ads.internal.util.zzs zzsVarM27416qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                try {
                    zzcku zzckuVar = this.f32046hKqkFVOX;
                    zzsVarM27416qkFVOXoBRSAaY.m27322YbLdHgw(zzckuVar.getContext(), zzckuVar.mo32491RSAaYbLdHgwGP().f24340hKqkFVOX, false, httpURLConnection, false, 60000);
                    WebResourceResponse webResourceResponseMo27328ixm = null;
                    com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                    zzlVar.m27039zyhKqkFVOX(httpURLConnection, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    zzlVar.m27038ixm(httpURLConnection, responseCode);
                    if (responseCode < 300 || responseCode >= 400) {
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                        String contentType = httpURLConnection.getContentType();
                        String strTrim = "";
                        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                        String contentType2 = httpURLConnection.getContentType();
                        if (!TextUtils.isEmpty(contentType2)) {
                            String[] strArrSplit = contentType2.split(";");
                            if (strArrSplit.length != 1) {
                                for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                                    if (strArrSplit[i3].trim().startsWith("charset")) {
                                        String[] strArrSplit2 = strArrSplit[i3].trim().split("=");
                                        if (strArrSplit2.length > 1) {
                                            strTrim = strArrSplit2[1].trim();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        String str2 = strTrim;
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        HashMap map2 = new HashMap(headerFields.size());
                        for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                            if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                                map2.put(entry2.getKey(), entry2.getValue().get(0));
                            }
                        }
                        webResourceResponseMo27328ixm = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27328ixm(strTrim2, str2, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map2, httpURLConnection.getInputStream());
                    } else {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField == null) {
                            throw new IOException("Missing Location header in redirect");
                        }
                        if (!headerField.startsWith("tel:")) {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol == null) {
                                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Protocol is null");
                                webResourceResponseMo27328ixm = m32729XoBRSAaYbLdHgw();
                            } else if (protocol.equals("http") || protocol.equals("https")) {
                                StringBuilder sb = new StringBuilder(headerField.length() + 15);
                                sb.append("Redirecting to ");
                                sb.append(headerField);
                                String string = sb.toString();
                                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                StringBuilder sb2 = new StringBuilder(protocol.length() + 20);
                                sb2.append("Unsupported scheme: ");
                                sb2.append(protocol);
                                String string2 = sb2.toString();
                                int i6 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string2);
                                webResourceResponseMo27328ixm = m32729XoBRSAaYbLdHgw();
                            }
                        }
                    }
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseMo27328ixm;
                } catch (Throwable th) {
                    th = th;
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final boolean m32786fZsNJMl() {
        boolean z;
        synchronized (this.f32022RSAaY) {
            z = this.f32018zyhKq;
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzcms
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void mo32787x9b5a29ab(zzcmq zzcmqVar) {
        this.f32024zyhKqkFVO = zzcmqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final void mo32788ixm() {
        zzdky zzdkyVar = this.f32033Cixm;
        if (zzdkyVar != null) {
            zzdkyVar.mo32788ixm();
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m32789hKqkFVOX(View view, zzcdn zzcdnVar, int i) {
        m32734lCixm(view, zzcdnVar, 10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriM30684RSAaYb = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriM30684RSAaYb.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriM30684RSAaYb.getHost())) {
            mo32784bLdHgwGPDjt(uriM30684RSAaYb);
        } else {
            if (this.f32023XoBRSAaYbLdHgw && webView == this.f32046hKqkFVOX.mo32702Cixm()) {
                String scheme = uriM30684RSAaYb.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.f32038LdHgwGPDjtfZsNJM;
                    if (zzaVar != null) {
                        zzaVar.mo26339zyhKq();
                        zzcdn zzcdnVar = this.f32044Cixm;
                        if (zzcdnVar != null) {
                            zzcdnVar.mo32165xm(str);
                        }
                        this.f32038LdHgwGPDjtfZsNJM = null;
                    }
                    zzdky zzdkyVar = this.f32033Cixm;
                    if (zzdkyVar != null) {
                        zzdkyVar.mo32737lCixm();
                        this.f32033Cixm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            zzcku zzckuVar = this.f32046hKqkFVOX;
            if (zzckuVar.mo32702Cixm().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzbap zzbapVarMo32696sNJMlCixm = zzckuVar.mo32696sNJMlCixm();
                    zzflc zzflcVarMo32710MlCixm = zzckuVar.mo32710MlCixm();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30362ixm)).booleanValue() || zzflcVarMo32710MlCixm == null) {
                        if (zzbapVarMo32696sNJMlCixm != null && zzbapVarMo32696sNJMlCixm.m30686zyhKqkFVOX(uriM30684RSAaYb)) {
                            uriM30684RSAaYb = zzbapVarMo32696sNJMlCixm.m30684RSAaYb(uriM30684RSAaYb, zzckuVar.getContext(), (View) zzckuVar, zzckuVar.mo32494puWeUzyhK());
                        }
                    } else if (zzbapVarMo32696sNJMlCixm != null && zzbapVarMo32696sNJMlCixm.m30686zyhKqkFVOX(uriM30684RSAaYb)) {
                        uriM30684RSAaYb = zzflcVarMo32710MlCixm.m35726zyhKqkFVOX(uriM30684RSAaYb, zzckuVar.getContext(), (View) zzckuVar, zzckuVar.mo32494puWeUzyhK());
                    }
                } catch (zzbaq unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.f32028x6428a58a;
                if (zzbVar == null || zzbVar.m27341EcrQTnpuWeUzy()) {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriM30684RSAaYb.toString(), null, null, null, null, null, null);
                    zzcku zzckuVar2 = this.f32046hKqkFVOX;
                    m32774(zzcVar, true, false, zzckuVar2 != null ? zzckuVar2.mo32497zyhKq() : GTuSOo.PzQKSKMe);
                } else {
                    zzbVar.m27343ixm(str);
                }
            }
        }
        return true;
    }
}
