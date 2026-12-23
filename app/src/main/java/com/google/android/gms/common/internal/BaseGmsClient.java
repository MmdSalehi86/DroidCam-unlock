package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.wrappers.AttributionSourceWrapper;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseGmsClient<T extends IInterface> {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public volatile zzj f25670vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Context f25671lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public AtomicInteger f25672;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public IInterface f25673xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public ConnectionProgressReportCallbacks f25674OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f25675zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final GmsClientSupervisor f25676EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f25677VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public volatile AttributionSourceWrapper f25678LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f25679RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Handler f25680XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzs f25681zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Object f25682eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Looper f25683ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final int f25684x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Object f25685OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final BaseConnectionCallbacks f25686YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public zze f25687sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final GoogleApiAvailabilityLight f25688Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f25689EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f25690YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public IGmsServiceBroker f25691YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f25692LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final String f25693ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final ArrayList f25694VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final BaseOnConnectionFailedListener f25695Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public volatile String f25696jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public volatile String f25697Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ConnectionResult f25698tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f25699hKqkFVOX;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final Feature[] f25669MlCixm = new Feature[0];

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final String[] f25668Cixm = {"service_esmobile", "service_googleme"};

    public interface BaseConnectionCallbacks {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface BaseOnConnectionFailedListener {
        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        void mo28433Cixm(ConnectionResult connectionResult);
    }

    public interface ConnectionProgressReportCallbacks {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo28159zyhKqkFVOX(ConnectionResult connectionResult);
    }

    public class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ BaseGmsClient f25700zyhKqkFVOX;

        public LegacyClientCallbackAdapter(BaseGmsClient baseGmsClient) {
            java.util.Objects.requireNonNull(baseGmsClient);
            this.f25700zyhKqkFVOX = baseGmsClient;
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final void mo28159zyhKqkFVOX(ConnectionResult connectionResult) {
            if (connectionResult.m27824sNJMlC()) {
                BaseGmsClient baseGmsClient = this.f25700zyhKqkFVOX;
                baseGmsClient.m28382RSAaYb(null, baseGmsClient.mo28390EcrQTnpuWeU());
            } else {
                BaseGmsClient baseGmsClient2 = this.f25700zyhKqkFVOX;
                if (baseGmsClient2.m28424JMlC() != null) {
                    baseGmsClient2.m28424JMlC().mo28433Cixm(connectionResult);
                }
            }
        }
    }

    public interface SignOutCallbacks {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo28217zyhKqkFVOX();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseGmsClient(Context context, Looper looper, int i, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        GmsClientSupervisor gmsClientSupervisorM28459EcrQTnpuWeUzy = GmsClientSupervisor.m28459EcrQTnpuWeUzy(context);
        GoogleApiAvailabilityLight googleApiAvailabilityLightM27849puWeUzyhK = GoogleApiAvailabilityLight.m27849puWeUzyhK();
        Preconditions.m28484qkFVOXoB(baseConnectionCallbacks);
        Preconditions.m28484qkFVOXoB(baseOnConnectionFailedListener);
        this(context, looper, gmsClientSupervisorM28459EcrQTnpuWeUzy, googleApiAvailabilityLightM27849puWeUzyhK, i, baseConnectionCallbacks, baseOnConnectionFailedListener, str);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m28375EcrQTnpuWeUzy() {
        return false;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final /* synthetic */ void m28376vIEcrQTnpuWeU(zzj zzjVar) {
        this.f25670vIEcrQTnpuWeU = zzjVar;
        if (mo28392LdHgwGPDjtfZ()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f25861RSAaY;
            RootTelemetryConfigManager.m28495EcrQTnpuWeUzy().m28496ixm(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.m28454sNJMlC());
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final /* synthetic */ ArrayList m28377RSAaYbLdHg() {
        return this.f25694VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m28378DjtfZs() {
        return true;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final /* synthetic */ void m28379hKqkFVOXoB(ConnectionResult connectionResult) {
        this.f25698tfZsNJMlCixm = connectionResult;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Bundle mo28380lCixm() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final /* synthetic */ ConnectionResult m28381EcrQTnpuW() {
        return this.f25698tfZsNJMlCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m28382RSAaYb(IAccountAccessor iAccountAccessor, Set set) {
        AttributionSource attributionSourceM28787zyhKqkFVOX;
        Bundle bundleMo28380lCixm = mo28380lCixm();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f25678LdHgwGPDjtfZ == null || (attributionSourceM28787zyhKqkFVOX = this.f25678LdHgwGPDjtfZ.m28787zyhKqkFVOX()) == null || attributionSourceM28787zyhKqkFVOX.getAttributionTag() == null) ? this.f25697Cixm : attributionSourceM28787zyhKqkFVOX.getAttributionTag();
        String str = attributionTag;
        int i = this.f25684x6428a58a;
        int i2 = GoogleApiAvailabilityLight.f25144zyhKqkFVOX;
        Scope[] scopeArr = GetServiceRequest.f25728YbLdHgw;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f25727OXoBRS;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f25732RSAaY = this.f25671lCixm.getPackageName();
        getServiceRequest.f25734zyhKqkFVO = bundleMo28380lCixm;
        if (set != null) {
            getServiceRequest.f25741jtfZsNJMlC = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo27898ixm()) {
            Account accountMo28409EcrQTnpuWeUz = mo28409EcrQTnpuWeUz();
            if (accountMo28409EcrQTnpuWeUz == null) {
                accountMo28409EcrQTnpuWeUz = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.f25729lCixm = accountMo28409EcrQTnpuWeUz;
            if (iAccountAccessor != null) {
                getServiceRequest.f25740LdHgwGPDjtfZsNJM = iAccountAccessor.asBinder();
            }
        } else if (m28427Cixm()) {
            getServiceRequest.f25729lCixm = mo28409EcrQTnpuWeUz();
        }
        getServiceRequest.f25736ZsNJMlCixm = f25669MlCixm;
        getServiceRequest.f25730EcrQTnpuWeU = mo28391VOXoBRSAa();
        if (mo28392LdHgwGPDjtfZ()) {
            getServiceRequest.f25735eUzyhK = true;
        }
        try {
            synchronized (this.f25685OXoBRSAa) {
                try {
                    IGmsServiceBroker iGmsServiceBroker = this.f25691YbLdHgw;
                    if (iGmsServiceBroker != null) {
                        iGmsServiceBroker.mo28470oBRS(new zzd(this, this.f25672.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m28418ixm(3);
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m28404YbLdHgwGPDjtfZsN(8, null, null, this.f25672.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m28404YbLdHgwGPDjtfZsN(8, null, null, this.f25672.get());
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final /* synthetic */ void m28383(int i, IInterface iInterface) {
        m28384x30d4d93a(i, null);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m28384x30d4d93a(int i, IInterface iInterface) {
        zzs zzsVar;
        Preconditions.m28487zyhKqkFVOX((i == 4) == (iInterface != null));
        synchronized (this.f25682eUzyhK) {
            try {
                this.f25675zyhKq = i;
                this.f25673xb13f1487 = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    zze zzeVar = this.f25687sNJMlCixm;
                    if (zzeVar != null) {
                        GmsClientSupervisor gmsClientSupervisor = this.f25676EcrQTnpuWeU;
                        String strM28656zyhKqkFVOX = this.f25681zyhKqkFVO.m28656zyhKqkFVOX();
                        Preconditions.m28484qkFVOXoB(strM28656zyhKqkFVOX);
                        gmsClientSupervisor.m28464oBRSAaY(strM28656zyhKqkFVOX, this.f25681zyhKqkFVO.m28654EcrQTnpuWeUzy(), 4225, zzeVar, m28430tfZsNJMlCixm(), this.f25681zyhKqkFVO.m28655ixm());
                        this.f25687sNJMlCixm = null;
                    }
                } else if (i == 2 || i == 3) {
                    zze zzeVar2 = this.f25687sNJMlCixm;
                    if (zzeVar2 != null && (zzsVar = this.f25681zyhKqkFVO) != null) {
                        String strM28656zyhKqkFVOX2 = zzsVar.m28656zyhKqkFVOX();
                        String strM28654EcrQTnpuWeUzy = zzsVar.m28654EcrQTnpuWeUzy();
                        StringBuilder sb = new StringBuilder(String.valueOf(strM28656zyhKqkFVOX2).length() + 70 + String.valueOf(strM28654EcrQTnpuWeUzy).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(strM28656zyhKqkFVOX2);
                        sb.append(" on ");
                        sb.append(strM28654EcrQTnpuWeUzy);
                        Log.e("GmsClient", sb.toString());
                        GmsClientSupervisor gmsClientSupervisor2 = this.f25676EcrQTnpuWeU;
                        String strM28656zyhKqkFVOX3 = this.f25681zyhKqkFVO.m28656zyhKqkFVOX();
                        Preconditions.m28484qkFVOXoB(strM28656zyhKqkFVOX3);
                        gmsClientSupervisor2.m28464oBRSAaY(strM28656zyhKqkFVOX3, this.f25681zyhKqkFVO.m28654EcrQTnpuWeUzy(), 4225, zzeVar2, m28430tfZsNJMlCixm(), this.f25681zyhKqkFVO.m28655ixm());
                        this.f25672.incrementAndGet();
                    }
                    zze zzeVar3 = new zze(this, this.f25672.get());
                    this.f25687sNJMlCixm = zzeVar3;
                    zzs zzsVar2 = (this.f25675zyhKq != 3 || m28399ZsNJMlCixm() == null) ? new zzs(m28403OXoBRSAa(), mo28397eUzyhK(), false, 4225, mo28388OXoBRS()) : new zzs(m28428jtfZsNJMlC().getPackageName(), m28399ZsNJMlCixm(), true, 4225, false);
                    this.f25681zyhKqkFVO = zzsVar2;
                    if (zzsVar2.m28655ixm() && mo27903zyhKq() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f25681zyhKqkFVO.m28656zyhKqkFVOX())));
                    }
                    GmsClientSupervisor gmsClientSupervisor3 = this.f25676EcrQTnpuWeU;
                    String strM28656zyhKqkFVOX4 = this.f25681zyhKqkFVO.m28656zyhKqkFVOX();
                    Preconditions.m28484qkFVOXoB(strM28656zyhKqkFVOX4);
                    ConnectionResult connectionResultMo28462RSAaYb = gmsClientSupervisor3.mo28462RSAaYb(new zzn(strM28656zyhKqkFVOX4, this.f25681zyhKqkFVO.m28654EcrQTnpuWeUzy(), 4225, this.f25681zyhKqkFVO.m28655ixm()), zzeVar3, m28430tfZsNJMlCixm(), mo28393RSAaY());
                    if (!connectionResultMo28462RSAaYb.m27824sNJMlC()) {
                        String strM28656zyhKqkFVOX5 = this.f25681zyhKqkFVO.m28656zyhKqkFVOX();
                        String strM28654EcrQTnpuWeUzy2 = this.f25681zyhKqkFVO.m28654EcrQTnpuWeUzy();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM28656zyhKqkFVOX5).length() + 34 + String.valueOf(strM28654EcrQTnpuWeUzy2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(strM28656zyhKqkFVOX5);
                        sb2.append(" on ");
                        sb2.append(strM28654EcrQTnpuWeUzy2);
                        Log.w("GmsClient", sb2.toString());
                        int iM27821AaYbLdH = connectionResultMo28462RSAaYb.m27821AaYbLdH() == -1 ? 16 : connectionResultMo28462RSAaYb.m27821AaYbLdH();
                        if (connectionResultMo28462RSAaYb.m27822xm() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable(bSkeQy.PCMw, connectionResultMo28462RSAaYb.m27822xm());
                        }
                        m28410YbLdHgwG(iM27821AaYbLdH, bundle, this.f25672.get());
                    }
                } else if (i == 4) {
                    Preconditions.m28484qkFVOXoB(iInterface);
                    m28426VOXoBRSAaYb(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m28385fZsNJMl(SignOutCallbacks signOutCallbacks) {
        signOutCallbacks.mo28217zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean m28386xb13f1487() {
        return this.f25670vIEcrQTnpuWeU != null;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m28387Cixm(IGmsServiceBroker iGmsServiceBroker) {
        this.f25691YbLdHgw = iGmsServiceBroker;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean mo28388OXoBRS() {
        return mo27903zyhKq() >= 211700000;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo27895lCixm() {
        this.f25672.incrementAndGet();
        ArrayList arrayList = this.f25694VOXoBRSAaYb;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((zzc) arrayList.get(i)).m28632RSAaYb();
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f25685OXoBRSAa) {
            this.f25691YbLdHgw = null;
        }
        m28384x30d4d93a(1, null);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m28389zyhKq(int i) {
        this.f25699hKqkFVOX = i;
        this.f25689EcrQTnpuWeUz = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Set mo28390EcrQTnpuWeU() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Feature[] mo28391VOXoBRSAa() {
        return f25669MlCixm;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean mo28392LdHgwGPDjtfZ() {
        return false;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Executor mo28393RSAaY() {
        return null;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public abstract String mo28394XoBRSAaYbLdHgw();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int m28395zyhKqkFVO() {
        return this.f25684x6428a58a;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final /* synthetic */ BaseConnectionCallbacks m28396kFVOXoBRSAaY() {
        return this.f25686YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public abstract String mo28397eUzyhK();

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final /* synthetic */ boolean m28398SAaYbLdH() {
        if (this.f25690YbLdHgwG || TextUtils.isEmpty(mo28394XoBRSAaYbLdHgw()) || TextUtils.isEmpty(m28399ZsNJMlCixm())) {
            return false;
        }
        try {
            Class.forName(mo28394XoBRSAaYbLdHgw());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public String m28399ZsNJMlCixm() {
        return null;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m28400sNJMlCixm() {
        if (!m28413zyhKqkFVOX()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Intent m28401DjtfZsNJMl() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m28402x6428a58a(String str) {
        this.f25697Cixm = str;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public String m28403OXoBRSAa() {
        return "com.google.android.gms";
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m28404YbLdHgwGPDjtfZsN(int i, IBinder iBinder, Bundle bundle, int i2) {
        zzf zzfVar = new zzf(this, i, iBinder, bundle);
        Handler handler = this.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, zzfVar));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Feature[] m28405RSAaYbLdHgwGP() {
        zzj zzjVar = this.f25670vIEcrQTnpuWeU;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f25862EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final /* synthetic */ boolean m28406Cixm(int i, int i2, IInterface iInterface) {
        synchronized (this.f25682eUzyhK) {
            try {
                if (this.f25675zyhKq != i) {
                    return false;
                }
                m28384x30d4d93a(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m28407sNJMlCixm(ConnectionResult connectionResult) {
        this.f25679RSAaY = connectionResult.m27821AaYbLdH();
        this.f25692LdHgwGPDjtfZsNJM = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final IInterface m28408Cixm() {
        IInterface iInterface;
        synchronized (this.f25682eUzyhK) {
            try {
                if (this.f25675zyhKq == 5) {
                    throw new DeadObjectException();
                }
                m28400sNJMlCixm();
                iInterface = this.f25673xb13f1487;
                Preconditions.m28489zyhKq(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public boolean mo27898ixm() {
        return false;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Account mo28409EcrQTnpuWeUz() {
        return null;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m28410YbLdHgwG(int i, Bundle bundle, int i2) {
        zzg zzgVar = new zzg(this, i, bundle);
        Handler handler = this.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, zzgVar));
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ConnectionTelemetryConfiguration m28411YbLdHgw() {
        zzj zzjVar = this.f25670vIEcrQTnpuWeU;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f25861RSAaY;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m28412puWeUzyhK(ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        Preconditions.m28489zyhKq(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f25674OXoBRS = connectionProgressReportCallbacks;
        m28384x30d4d93a(2, null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m28413zyhKqkFVOX() {
        boolean z;
        synchronized (this.f25682eUzyhK) {
            z = this.f25675zyhKq == 4;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ Object m28414zyhK() {
        return this.f25685OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m28415YbLdHgwGPDjtfZsN(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        IGmsServiceBroker iGmsServiceBroker;
        synchronized (this.f25682eUzyhK) {
            i = this.f25675zyhKq;
            iInterface = this.f25673xb13f1487;
        }
        synchronized (this.f25685OXoBRSAa) {
            iGmsServiceBroker = this.f25691YbLdHgw;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i == 4) {
            printWriter.print("CONNECTED");
        } else if (i != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) mo28394XoBRSAaYbLdHgw()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iGmsServiceBroker == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iGmsServiceBroker.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f25677VOXoBRSAa > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.f25677VOXoBRSAa;
            String str2 = simpleDateFormat.format(new Date(j));
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 1 + String.valueOf(str2).length());
            sb.append(j);
            sb.append(" ");
            sb.append(str2);
            printWriterAppend.println(sb.toString());
        }
        if (this.f25689EcrQTnpuWeUz > r9) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.f25699hKqkFVOX;
            if (i2 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i2 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i2 != 3) {
                printWriter.append((CharSequence) String.valueOf(i2));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.f25689EcrQTnpuWeUz;
            String str3 = simpleDateFormat.format(new Date(j2));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 1 + String.valueOf(str3).length());
            sb2.append(j2);
            sb2.append(" ");
            sb2.append(str3);
            printWriterAppend2.println(sb2.toString());
        }
        if (this.f25692LdHgwGPDjtfZsNJM > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.m27928zyhKqkFVOX(this.f25679RSAaY));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f25692LdHgwGPDjtfZsNJM;
            String str4 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j3).length() + 1 + String.valueOf(str4).length());
            sb3.append(j3);
            sb3.append(" ");
            sb3.append(str4);
            printWriterAppend3.println(sb3.toString());
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Bundle m28416LdHgwGPDjtfZsNJM() {
        return null;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final /* synthetic */ void m28417MlCixm(int i) {
        int i2;
        int i3;
        synchronized (this.f25682eUzyhK) {
            i2 = this.f25675zyhKq;
        }
        if (i2 == 3) {
            this.f25690YbLdHgwG = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = this.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(i3, this.f25672.get(), 16));
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m28418ixm(int i) {
        int i2 = this.f25672.get();
        Handler handler = this.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(6, i2, i));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public int mo27903zyhKq() {
        return GoogleApiAvailabilityLight.f25144zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public abstract IInterface mo28419AaYbLdHgwGPDjtfZ(IBinder iBinder);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m28420jtfZsNJMlC() {
        boolean z;
        synchronized (this.f25682eUzyhK) {
            int i = this.f25675zyhKq;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m28421xm() {
        int iMo27832fZsNJMl = this.f25688Cixm.mo27832fZsNJMl(this.f25671lCixm, mo27903zyhKq());
        if (iMo27832fZsNJMl == 0) {
            m28412puWeUzyhK(new LegacyClientCallbackAdapter(this));
        } else {
            m28384x30d4d93a(1, null);
            m28429Cixm(new LegacyClientCallbackAdapter(this), iMo27832fZsNJMl, null);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String m28422qkFVOXoBRSAaY() {
        zzs zzsVar;
        if (!m28413zyhKqkFVOX() || (zzsVar = this.f25681zyhKqkFVO) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return zzsVar.m28654EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public String m28423OXoBRSAaYbL() {
        return this.f25696jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ BaseOnConnectionFailedListener m28424JMlC() {
        return this.f25695Cixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m28425oBRSAaY(String str) {
        this.f25696jtfZsNJMlC = str;
        mo27895lCixm();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m28426VOXoBRSAaYb(IInterface iInterface) {
        this.f25677VOXoBRSAa = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean m28427Cixm() {
        return false;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Context m28428jtfZsNJMlC() {
        return this.f25671lCixm;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m28429Cixm(ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i, PendingIntent pendingIntent) {
        Preconditions.m28489zyhKq(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f25674OXoBRS = connectionProgressReportCallbacks;
        int i2 = this.f25672.get();
        Handler handler = this.f25680XoBRSAaYbLdHgw;
        handler.sendMessage(handler.obtainMessage(3, i2, i, pendingIntent));
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final String m28430tfZsNJMlCixm() {
        String str = this.f25693ixm;
        return str == null ? this.f25671lCixm.getClass().getName() : str;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final /* synthetic */ boolean m28431jtfZsNJMl() {
        return this.f25690YbLdHgwG;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m28432hKqkFVOX() {
        return false;
    }

    public BaseGmsClient(Context context, Looper looper, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this.f25696jtfZsNJMlC = null;
        this.f25682eUzyhK = new Object();
        this.f25685OXoBRSAa = new Object();
        this.f25694VOXoBRSAaYb = new ArrayList();
        this.f25675zyhKq = 1;
        this.f25698tfZsNJMlCixm = null;
        this.f25690YbLdHgwG = false;
        this.f25670vIEcrQTnpuWeU = null;
        this.f25672 = new AtomicInteger(0);
        Preconditions.m28489zyhKq(context, "Context must not be null");
        this.f25671lCixm = context;
        Preconditions.m28489zyhKq(looper, "Looper must not be null");
        this.f25683ZsNJMlCixm = looper;
        Preconditions.m28489zyhKq(gmsClientSupervisor, "Supervisor must not be null");
        this.f25676EcrQTnpuWeU = gmsClientSupervisor;
        Preconditions.m28489zyhKq(googleApiAvailabilityLight, "API availability must not be null");
        this.f25688Cixm = googleApiAvailabilityLight;
        this.f25680XoBRSAaYbLdHgw = new zzb(this, looper);
        this.f25684x6428a58a = i;
        this.f25686YbLdHgwGPDjtfZsN = baseConnectionCallbacks;
        this.f25695Cixm = baseOnConnectionFailedListener;
        this.f25693ixm = str;
    }
}
