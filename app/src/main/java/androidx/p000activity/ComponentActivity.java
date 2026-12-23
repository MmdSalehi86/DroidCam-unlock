package androidx.p000activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnNewIntentProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.p000activity.ComponentActivity;
import androidx.p000activity.contextaware.ContextAware;
import androidx.p000activity.contextaware.ContextAwareHelper;
import androidx.p000activity.contextaware.OnContextAvailableListener;
import androidx.p000activity.result.ActivityResultCallback;
import androidx.p000activity.result.ActivityResultCaller;
import androidx.p000activity.result.ActivityResultLauncher;
import androidx.p000activity.result.ActivityResultRegistry;
import androidx.p000activity.result.ActivityResultRegistryOwner;
import androidx.p000activity.result.IntentSenderRequest;
import androidx.p000activity.result.contract.ActivityResultContract;
import androidx.p002lifecycle.C0149ViewTreeViewModelStoreOwner;
import androidx.p002lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleEventObserver;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.LifecycleRegistry;
import androidx.p002lifecycle.ReportFragment;
import androidx.p002lifecycle.SavedStateHandleSupport;
import androidx.p002lifecycle.ViewModelProvider;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.ViewModelStoreOwner;
import androidx.p002lifecycle.viewmodel.CreationExtras;
import androidx.p002lifecycle.viewmodel.MutableCreationExtras;
import androidx.p003savedstate.SavedStateRegistry;
import androidx.p003savedstate.SavedStateRegistryController;
import androidx.p003savedstate.SavedStateRegistryOwner;
import androidx.tracing.Trace;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements ContextAware, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, ActivityResultCaller, OnConfigurationChangedProvider, OnTrimMemoryProvider, OnNewIntentProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, MenuHost, FullyDrawnReporterOwner {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public OnBackPressedDispatcher f6lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f7xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final CopyOnWriteArrayList f8OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f9zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final FullyDrawnReporter f10EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final AtomicInteger f13XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ViewModelStore f14zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final ActivityResultRegistry f15eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ReportFullyDrawnExecutor f16ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final CopyOnWriteArrayList f17OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f18sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f19Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final CopyOnWriteArrayList f20YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final CopyOnWriteArrayList f22VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final SavedStateRegistryController f23jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ContextAwareHelper f11VOXoBRSAa = new ContextAwareHelper();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final MenuHostHelper f12RSAaY = new MenuHostHelper(new Runnable() { // from class: com.dev47apps.obsdroidcam.㷚O㟂Õ㳟Ø㗵X㞱Þ㑋ö㱈ÒⳠä㠰oᥘBᾒí㢓üᕂÎㅐÔᘕý㼋RᣎS㓶AᛉÑ㚈a㜍ê㶷ãሞæᢽYḬÐ
        @Override // java.lang.Runnable
        public final void run() {
            this.f23464hKqkFVOX.m17XoBRSAaYbLdHgw();
        }
    });

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final LifecycleRegistry f21LdHgwGPDjtfZsNJM = new LifecycleRegistry(this);

    public static class Api19Impl {
        private Api19Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m38zyhKqkFVOX(View view) {
            view.cancelPendingInputEvents();
        }
    }

    public static class Api33Impl {
        private Api33Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static OnBackInvokedDispatcher m39zyhKqkFVOX(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    public static final class NonConfigurationInstances {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ViewModelStore f36EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object f37zyhKqkFVOX;
    }

    public interface ReportFullyDrawnExecutor extends Executor {
        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        void mo40xb13f1487(View view);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        void mo41lCixm();
    }

    public static class ReportFullyDrawnExecutorApi1 implements ReportFullyDrawnExecutor {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Handler f38hKqkFVOX = m42EcrQTnpuWeUzy();

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f38hKqkFVOX.postAtFrontOfQueue(runnable);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Handler m42EcrQTnpuWeUzy() {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            return new Handler(looperMyLooper);
        }

        @Override // androidx.activity.ComponentActivity.ReportFullyDrawnExecutor
        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
        public void mo40xb13f1487(View view) {
        }

        @Override // androidx.activity.ComponentActivity.ReportFullyDrawnExecutor
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo41lCixm() {
        }
    }

    public class ReportFullyDrawnExecutorApi16Impl implements ReportFullyDrawnExecutor, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Runnable f41EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long f42hKqkFVOX = SystemClock.uptimeMillis() + 10000;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f39VOXoBRSAa = false;

        public ReportFullyDrawnExecutorApi16Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m43EcrQTnpuWeUzy(ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl) {
            Runnable runnable = reportFullyDrawnExecutorApi16Impl.f41EcrQTnpuWeUz;
            if (runnable != null) {
                runnable.run();
                reportFullyDrawnExecutorApi16Impl.f41EcrQTnpuWeUz = null;
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f41EcrQTnpuWeUz = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.f39VOXoBRSAa) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.ReportFullyDrawnExecutorApi16Impl.m43EcrQTnpuWeUzy(this.f157hKqkFVOX);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f41EcrQTnpuWeUz;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f42hKqkFVOX) {
                    this.f39VOXoBRSAa = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f41EcrQTnpuWeUz = null;
            if (ComponentActivity.this.f10EcrQTnpuWeU.m55RSAaYb()) {
                this.f39VOXoBRSAa = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.ReportFullyDrawnExecutor
        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
        public void mo40xb13f1487(View view) {
            if (this.f39VOXoBRSAa) {
                return;
            }
            this.f39VOXoBRSAa = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.ReportFullyDrawnExecutor
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo41lCixm() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        SavedStateRegistryController savedStateRegistryControllerM14915zyhKqkFVOX = SavedStateRegistryController.m14915zyhKqkFVOX(this);
        this.f23jtfZsNJMlC = savedStateRegistryControllerM14915zyhKqkFVOX;
        this.f6lCixm = null;
        ReportFullyDrawnExecutor reportFullyDrawnExecutorM21ZsNJMlCixm = m21ZsNJMlCixm();
        this.f16ZsNJMlCixm = reportFullyDrawnExecutorM21ZsNJMlCixm;
        this.f10EcrQTnpuWeU = new FullyDrawnReporter(reportFullyDrawnExecutorM21ZsNJMlCixm, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㞌v㽖I㚬ó㻭Ê㾤ÜነÆᬫªᓄºᨊE㔲cᡕr㠱î㐆QᮎøᄹTᵛn㺓ÌኛpᢈuᡨW
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return ComponentActivity.m6RSAaY(this.f22947hKqkFVOX);
            }
        });
        this.f13XoBRSAaYbLdHgw = new AtomicInteger();
        this.f15eUzyhK = new ActivityResultRegistry() { // from class: androidx.activity.ComponentActivity.1
            @Override // androidx.p000activity.result.ActivityResultRegistry
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public void mo36jtfZsNJMlC(final int i, ActivityResultContract activityResultContract, Object obj, ActivityOptionsCompat activityOptionsCompat) {
                Bundle bundleMo3545EcrQTnpuWeUzy;
                final int i2;
                ComponentActivity componentActivity = ComponentActivity.this;
                final ActivityResultContract.SynchronousResult synchronousResultMo152EcrQTnpuWeUzy = activityResultContract.mo152EcrQTnpuWeUzy(componentActivity, obj);
                if (synchronousResultMo152EcrQTnpuWeUzy != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.ComponentActivity.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            m134ixm(i, synchronousResultMo152EcrQTnpuWeUzy.getValue());
                        }
                    });
                    return;
                }
                Intent intentMo154zyhKqkFVOX = activityResultContract.mo154zyhKqkFVOX(componentActivity, obj);
                if (intentMo154zyhKqkFVOX.getExtras() != null && intentMo154zyhKqkFVOX.getExtras().getClassLoader() == null) {
                    intentMo154zyhKqkFVOX.setExtrasClassLoader(componentActivity.getClassLoader());
                }
                if (intentMo154zyhKqkFVOX.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                    bundleMo3545EcrQTnpuWeUzy = intentMo154zyhKqkFVOX.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    intentMo154zyhKqkFVOX.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                } else {
                    bundleMo3545EcrQTnpuWeUzy = activityOptionsCompat != null ? activityOptionsCompat.mo3545EcrQTnpuWeUzy() : null;
                }
                Bundle bundle = bundleMo3545EcrQTnpuWeUzy;
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo154zyhKqkFVOX.getAction())) {
                    String[] stringArrayExtra = intentMo154zyhKqkFVOX.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    ActivityCompat.m3524OXoBRSAaYbL(componentActivity, stringArrayExtra, i);
                    return;
                }
                if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo154zyhKqkFVOX.getAction())) {
                    ActivityCompat.m3521DjtfZsNJMl(componentActivity, intentMo154zyhKqkFVOX, i, bundle);
                    return;
                }
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentMo154zyhKqkFVOX.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                try {
                    i2 = i;
                    try {
                        ActivityCompat.m3523ixm(componentActivity, intentSenderRequest.getIntentSender(), i2, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
                    } catch (IntentSender.SendIntentException e) {
                        e = e;
                        final IntentSender.SendIntentException sendIntentException = e;
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.ComponentActivity.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                m129EcrQTnpuWeUzy(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                            }
                        });
                    }
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    i2 = i;
                }
            }
        };
        this.f17OXoBRSAa = new CopyOnWriteArrayList();
        this.f20YbLdHgw = new CopyOnWriteArrayList();
        this.f8OXoBRS = new CopyOnWriteArrayList();
        this.f7xb13f1487 = new CopyOnWriteArrayList();
        this.f22VOXoBRSAaYb = new CopyOnWriteArrayList();
        this.f18sNJMlCixm = false;
        this.f9zyhKq = false;
        if (mo30zyhKqkFVOX() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i = Build.VERSION.SDK_INT;
        mo30zyhKqkFVOX().mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        Api19Impl.m38zyhKqkFVOX(viewPeekDecorView);
                    }
                }
            }
        });
        mo30zyhKqkFVOX().mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ComponentActivity.this.f11VOXoBRSAa.m114EcrQTnpuWeUzy();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.mo14EcrQTnpuWeU().m7229zyhKqkFVOX();
                    }
                    ComponentActivity.this.f16ZsNJMlCixm.mo41lCixm();
                }
            }
        });
        mo30zyhKqkFVOX().mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ComponentActivity.this.m16EcrQTnpuWeU();
                ComponentActivity.this.mo30zyhKqkFVOX().mo7080ixm(this);
            }
        });
        savedStateRegistryControllerM14915zyhKqkFVOX.m14918ixm();
        SavedStateHandleSupport.m7187ixm(this);
        if (i <= 23) {
            mo30zyhKqkFVOX().mo7081zyhKqkFVOX(new ImmLeaksCleaner(this));
        }
        mo23DjtfZsNJMl().m14911puWeUzyhK("android:support:activity-result", new SavedStateRegistry.SavedStateProvider() { // from class: com.dev47apps.obsdroidcam.㘲ÿ㢤C㗌µ㛈ñὤå㩁iⱁx㣳m㙼Ë㾵ë㽥ᨥᝆ㺅㫒ት㕻ᨨ㢇ᨄᐐℲᴱᶡᖺᤞ㺇㒃㽸ᔡ㤶
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Bundle mo309zyhKqkFVOX() {
                return ComponentActivity.m5VOXoBRSAa(this.f22748zyhKqkFVOX);
            }
        });
        m18zyhKqkFVO(new OnContextAvailableListener() { // from class: com.dev47apps.obsdroidcam.ᗥé㙷úỪlⰣþ㥹ù㑻òᑗÿ㣿Cᐍµ㮹ñᦲåᗉiᄄx㖄m㨠Ë㭪ëᒅ
            @Override // androidx.p000activity.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo119zyhKqkFVOX(Context context) {
                ComponentActivity.m7EcrQTnpuWeUz(this.f20954zyhKqkFVOX, context);
            }
        });
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ Bundle m5VOXoBRSAa(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.f15eUzyhK.m135puWeUzyhK(bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static /* synthetic */ Ho m6RSAaY(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* synthetic */ void m7EcrQTnpuWeUz(ComponentActivity componentActivity, Context context) {
        Bundle bundleM14908EcrQTnpuWeUzy = componentActivity.mo23DjtfZsNJMl().m14908EcrQTnpuWeUzy("android:support:activity-result");
        if (bundleM14908EcrQTnpuWeUzy != null) {
            componentActivity.f15eUzyhK.m138qkFVOXoBRSAaY(bundleM14908EcrQTnpuWeUzy);
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26Cixm();
        this.f16ZsNJMlCixm.mo40xb13f1487(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.f15eUzyhK.m129EcrQTnpuWeUzy(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().m86YbLdHgwGPDjtfZsN();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f17OXoBRSAa.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f23jtfZsNJMlC.m14917RSAaYb(bundle);
        this.f11VOXoBRSAa.m116ixm(this);
        super.onCreate(bundle);
        ReportFragment.m7163oBRSAaY(this);
        int i = this.f19Cixm;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        this.f12RSAaY.m4844EcrQTnpuWeUzy(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f12RSAaY.m4845RSAaYb(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.f18sNJMlCixm) {
            return;
        }
        Iterator it = this.f7xb13f1487.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(new MultiWindowModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f8OXoBRS.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        this.f12RSAaY.m4846ixm(menu);
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.f9zyhKq) {
            return;
        }
        Iterator it = this.f22VOXoBRSAaYb.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(new PictureInPictureModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.f12RSAaY.m4849oBRSAaY(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.f15eUzyhK.m129EcrQTnpuWeUzy(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        NonConfigurationInstances nonConfigurationInstances;
        Object objM20eUzyhK = m20eUzyhK();
        ViewModelStore viewModelStore = this.f14zyhKqkFVO;
        if (viewModelStore == null && (nonConfigurationInstances = (NonConfigurationInstances) getLastNonConfigurationInstance()) != null) {
            viewModelStore = nonConfigurationInstances.f36EcrQTnpuWeUzy;
        }
        if (viewModelStore == null && objM20eUzyhK == null) {
            return null;
        }
        NonConfigurationInstances nonConfigurationInstances2 = new NonConfigurationInstances();
        nonConfigurationInstances2.f37zyhKqkFVOX = objM20eUzyhK;
        nonConfigurationInstances2.f36EcrQTnpuWeUzy = viewModelStore;
        return nonConfigurationInstances2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Lifecycle lifecycleMo30zyhKqkFVOX = mo30zyhKqkFVOX();
        if (lifecycleMo30zyhKqkFVOX instanceof LifecycleRegistry) {
            ((LifecycleRegistry) lifecycleMo30zyhKqkFVOX).m7102qkFVOXoB(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f23jtfZsNJMlC.m14919oBRSAaY(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.f20YbLdHgw.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (Trace.m14960RSAaYb()) {
                Trace.m14962zyhKqkFVOX("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.f10EcrQTnpuWeU.m56ixm();
        } finally {
            Trace.m14959EcrQTnpuWeUzy();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m26Cixm();
        this.f16ZsNJMlCixm.mo40xb13f1487(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo10DjtfZs(Consumer consumer) {
        this.f22VOXoBRSAaYb.add(consumer);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m11lCixm(Consumer consumer) {
        this.f8OXoBRS.add(consumer);
    }

    @Override // androidx.core.view.MenuHost
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo12RSAaYb(MenuProvider menuProvider) {
        this.f12RSAaY.m4848jtfZsNJMlC(menuProvider);
    }

    @Override // androidx.p000activity.contextaware.ContextAware
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo13fZsNJMl(OnContextAvailableListener onContextAvailableListener) {
        this.f11VOXoBRSAa.m115RSAaYb(onContextAvailableListener);
    }

    @Override // androidx.p002lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ViewModelStore mo14EcrQTnpuWeU() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m16EcrQTnpuWeU();
        return this.f14zyhKqkFVO;
    }

    @Override // androidx.core.content.OnTrimMemoryProvider
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo15lCixm(Consumer consumer) {
        this.f20YbLdHgw.remove(consumer);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m16EcrQTnpuWeU() {
        if (this.f14zyhKqkFVO == null) {
            NonConfigurationInstances nonConfigurationInstances = (NonConfigurationInstances) getLastNonConfigurationInstance();
            if (nonConfigurationInstances != null) {
                this.f14zyhKqkFVO = nonConfigurationInstances.f36EcrQTnpuWeUzy;
            }
            if (this.f14zyhKqkFVO == null) {
                this.f14zyhKqkFVO = new ViewModelStore();
            }
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m17XoBRSAaYbLdHgw() {
        invalidateOptionsMenu();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m18zyhKqkFVO(OnContextAvailableListener onContextAvailableListener) {
        this.f11VOXoBRSAa.m117zyhKqkFVOX(onContextAvailableListener);
    }

    @Override // androidx.core.content.OnTrimMemoryProvider
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo19lCixm(Consumer consumer) {
        this.f20YbLdHgw.add(consumer);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Object m20eUzyhK() {
        return null;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ReportFullyDrawnExecutor m21ZsNJMlCixm() {
        return new ReportFullyDrawnExecutorApi16Impl();
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo22sNJMlCixm(Consumer consumer) {
        this.f7xb13f1487.remove(consumer);
    }

    @Override // androidx.p003savedstate.SavedStateRegistryOwner
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final SavedStateRegistry mo23DjtfZsNJMl() {
        return this.f23jtfZsNJMlC.getSavedStateRegistry();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final ActivityResultLauncher m24OXoBRSAa(ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        return m28YbLdHgw(activityResultContract, this.f15eUzyhK, activityResultCallback);
    }

    @Override // androidx.p000activity.result.ActivityResultRegistryOwner
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final ActivityResultRegistry mo25qkFVOXoB() {
        return this.f15eUzyhK;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m26Cixm() {
        androidx.p002lifecycle.View.m7230zyhKqkFVOX(getWindow().getDecorView(), this);
        C0149ViewTreeViewModelStoreOwner.m7233zyhKqkFVOX(getWindow().getDecorView(), this);
        androidx.p003savedstate.View.m14921zyhKqkFVOX(getWindow().getDecorView(), this);
        C0143ViewTreeOnBackPressedDispatcherOwner.m111zyhKqkFVOX(getWindow().getDecorView(), this);
        View.m108zyhKqkFVOX(getWindow().getDecorView(), this);
    }

    @Override // androidx.p000activity.OnBackPressedDispatcherOwner
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        if (this.f6lCixm == null) {
            this.f6lCixm = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.ComponentActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ComponentActivity.super.onBackPressed();
                    } catch (IllegalStateException e) {
                        if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                            throw e;
                        }
                    } catch (NullPointerException e2) {
                        if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                            throw e2;
                        }
                    }
                }
            });
            mo30zyhKqkFVOX().mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.p002lifecycle.LifecycleEventObserver
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event != Lifecycle.Event.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.f6lCixm.m87zyhKq(Api33Impl.m39zyhKqkFVOX((ComponentActivity) lifecycleOwner));
                }
            });
        }
        return this.f6lCixm;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final ActivityResultLauncher m28YbLdHgw(ActivityResultContract activityResultContract, ActivityResultRegistry activityResultRegistry, ActivityResultCallback activityResultCallback) {
        return activityResultRegistry.m132fZsNJMl("activity_rq#" + this.f13XoBRSAaYbLdHgw.getAndIncrement(), this, activityResultContract, activityResultCallback);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo29puWeUzyhK(Consumer consumer) {
        this.f22VOXoBRSAaYb.remove(consumer);
    }

    @Override // androidx.core.app.ComponentActivity, androidx.p002lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Lifecycle mo30zyhKqkFVOX() {
        return this.f21LdHgwGPDjtfZsNJM;
    }

    @Override // androidx.p002lifecycle.HasDefaultViewModelProviderFactory
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public CreationExtras mo31YbLdHgwGPDjtfZsN() {
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (getApplication() != null) {
            mutableCreationExtras.m7240ixm(ViewModelProvider.AndroidViewModelFactory.f7013jtfZsNJMlC, getApplication());
        }
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6964zyhKqkFVOX, this);
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6962EcrQTnpuWeUzy, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6963ixm, getIntent().getExtras());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo32zyhKq(Consumer consumer) {
        this.f7xb13f1487.add(consumer);
    }

    @Override // androidx.core.view.MenuHost
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo33xm(MenuProvider menuProvider) {
        this.f12RSAaY.m4847zyhKqkFVOX(menuProvider);
    }

    @Override // androidx.core.content.OnConfigurationChangedProvider
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo34OXoBRSAaYbL(Consumer consumer) {
        this.f17OXoBRSAa.remove(consumer);
    }

    @Override // androidx.core.content.OnConfigurationChangedProvider
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo35oBRSAaY(Consumer consumer) {
        this.f17OXoBRSAa.add(consumer);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.f18sNJMlCixm = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.f18sNJMlCixm = false;
            Iterator it = this.f7xb13f1487.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(new MultiWindowModeChangedInfo(z, configuration));
            }
        } catch (Throwable th) {
            this.f18sNJMlCixm = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.f9zyhKq = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.f9zyhKq = false;
            Iterator it = this.f22VOXoBRSAaYb.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(new PictureInPictureModeChangedInfo(z, configuration));
            }
        } catch (Throwable th) {
            this.f9zyhKq = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m26Cixm();
        this.f16ZsNJMlCixm.mo40xb13f1487(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26Cixm();
        this.f16ZsNJMlCixm.mo40xb13f1487(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
