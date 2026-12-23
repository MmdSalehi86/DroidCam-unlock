package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.core.app.ActivityCompat;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.p000activity.ComponentActivity;
import androidx.p000activity.OnBackPressedDispatcher;
import androidx.p000activity.OnBackPressedDispatcherOwner;
import androidx.p000activity.contextaware.OnContextAvailableListener;
import androidx.p000activity.result.ActivityResultRegistry;
import androidx.p000activity.result.ActivityResultRegistryOwner;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleRegistry;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.ViewModelStoreOwner;
import androidx.p003savedstate.SavedStateRegistry;
import androidx.p003savedstate.SavedStateRegistryOwner;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements ActivityCompat.OnRequestPermissionsResultCallback, ActivityCompat.RequestPermissionsRequestCodeValidator {

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f6494x6428a58a;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f6496ixm;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final FragmentController f6495YbLdHgwGPDjtfZsN = FragmentController.m6636EcrQTnpuWeUzy(new HostCallbacks());

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final LifecycleRegistry f6497Cixm = new LifecycleRegistry(this);

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f6498Cixm = true;

    public class HostCallbacks extends FragmentHostCallback<FragmentActivity> implements OnConfigurationChangedProvider, OnTrimMemoryProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, ViewModelStoreOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, SavedStateRegistryOwner, FragmentOnAttachListener, MenuHost {
        public HostCallbacks() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.FragmentOnAttachListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo6622EcrQTnpuWeUzy(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.m6621Cixm(fragment);
        }

        @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo10DjtfZs(Consumer consumer) {
            FragmentActivity.this.mo10DjtfZs(consumer);
        }

        @Override // androidx.core.view.MenuHost
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo12RSAaYb(MenuProvider menuProvider) {
            FragmentActivity.this.mo12RSAaYb(menuProvider);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo6470fZsNJMl() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.p002lifecycle.ViewModelStoreOwner
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public ViewModelStore mo14EcrQTnpuWeU() {
            return FragmentActivity.this.mo14EcrQTnpuWeU();
        }

        @Override // androidx.core.content.OnTrimMemoryProvider
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo15lCixm(Consumer consumer) {
            FragmentActivity.this.mo15lCixm(consumer);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void mo6623VOXoBRSAa() {
            m6624RSAaY();
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void m6624RSAaY() {
            FragmentActivity.this.invalidateOptionsMenu();
        }

        @Override // androidx.core.content.OnTrimMemoryProvider
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public void mo19lCixm(Consumer consumer) {
            FragmentActivity.this.mo19lCixm(consumer);
        }

        @Override // androidx.core.app.OnMultiWindowModeChangedProvider
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
        public void mo22sNJMlCixm(Consumer consumer) {
            FragmentActivity.this.mo22sNJMlCixm(consumer);
        }

        @Override // androidx.p003savedstate.SavedStateRegistryOwner
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public SavedStateRegistry mo23DjtfZsNJMl() {
            return FragmentActivity.this.mo23DjtfZsNJMl();
        }

        @Override // androidx.p000activity.result.ActivityResultRegistryOwner
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public ActivityResultRegistry mo25qkFVOXoB() {
            return FragmentActivity.this.mo25qkFVOXoB();
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void mo6625ixm(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.p000activity.OnBackPressedDispatcherOwner
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo29puWeUzyhK(Consumer consumer) {
            FragmentActivity.this.mo29puWeUzyhK(consumer);
        }

        @Override // androidx.p002lifecycle.LifecycleOwner
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Lifecycle mo30zyhKqkFVOX() {
            return FragmentActivity.this.f6497Cixm;
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FragmentActivity mo6627AaYbLdHgwGPDjtfZ() {
            return FragmentActivity.this;
        }

        @Override // androidx.core.app.OnMultiWindowModeChangedProvider
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo32zyhKq(Consumer consumer) {
            FragmentActivity.this.mo32zyhKq(consumer);
        }

        @Override // androidx.core.view.MenuHost
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public void mo33xm(MenuProvider menuProvider) {
            FragmentActivity.this.mo33xm(menuProvider);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public View mo6471qkFVOXoBRSAaY(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // androidx.core.content.OnConfigurationChangedProvider
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public void mo34OXoBRSAaYbL(Consumer consumer) {
            FragmentActivity.this.mo34OXoBRSAaYbL(consumer);
        }

        @Override // androidx.core.content.OnConfigurationChangedProvider
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo35oBRSAaY(Consumer consumer) {
            FragmentActivity.this.mo35oBRSAaY(consumer);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public LayoutInflater mo6628hKqkFVOX() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }
    }

    public FragmentActivity() {
        m6620Cixm();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static boolean m6614ixm(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zM6614ixm = false;
        for (Fragment fragment : fragmentManager.m6789bLdHgwGPDjtfZs()) {
            if (fragment != null) {
                if (fragment.m6558LdHgwGPDjtfZsNJM() != null) {
                    zM6614ixm |= m6614ixm(fragment.m6544ixm(), state);
                }
                FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.f6438qkFVOXoB;
                if (fragmentViewLifecycleOwner != null && fragmentViewLifecycleOwner.mo30zyhKqkFVOX().getState().m7087oBRSAaY(Lifecycle.State.STARTED)) {
                    fragment.f6438qkFVOXoB.m6958puWeUzyhK(state);
                    zM6614ixm = true;
                }
                if (fragment.f6435xm.getState().m7087oBRSAaY(Lifecycle.State.STARTED)) {
                    fragment.f6435xm.m7102qkFVOXoB(state);
                    zM6614ixm = true;
                }
            }
        }
        return zM6614ixm;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static /* synthetic */ Bundle m6615VOXoBRSAaYb(FragmentActivity fragmentActivity) {
        fragmentActivity.m6618x6428a58a();
        fragmentActivity.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.p000activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_CREATE);
        this.f6495YbLdHgwGPDjtfZsN.m6649oBRSAaY();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewM6616zyhKq = m6616zyhKq(view, str, context, attributeSet);
        return viewM6616zyhKq == null ? super.onCreateView(view, str, context, attributeSet) : viewM6616zyhKq;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f6495YbLdHgwGPDjtfZsN.m6647jtfZsNJMlC();
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.f6495YbLdHgwGPDjtfZsN.m6638RSAaYb(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f6496ixm = false;
        this.f6495YbLdHgwGPDjtfZsN.m6648qkFVOXoBRSAaY();
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m6617LdHgwGPDjtfZ();
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
        super.onResume();
        this.f6496ixm = true;
        this.f6495YbLdHgwGPDjtfZsN.m6645YbLdHgwGPDjtfZsN();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
        super.onStart();
        this.f6498Cixm = false;
        if (!this.f6494x6428a58a) {
            this.f6494x6428a58a = true;
            this.f6495YbLdHgwGPDjtfZsN.m6642ixm();
        }
        this.f6495YbLdHgwGPDjtfZsN.m6645YbLdHgwGPDjtfZsN();
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_START);
        this.f6495YbLdHgwGPDjtfZsN.m6640lCixm();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f6498Cixm = true;
        m6618x6428a58a();
        this.f6495YbLdHgwGPDjtfZsN.m6639fZsNJMl();
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_STOP);
    }

    @Override // androidx.core.app.ActivityCompat.RequestPermissionsRequestCodeValidator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo3542EcrQTnpuWeUzy(int i) {
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final View m6616zyhKq(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f6495YbLdHgwGPDjtfZsN.m6646zyhKq(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m6617LdHgwGPDjtfZ() {
        this.f6497Cixm.m7103puWeUzyhK(Lifecycle.Event.ON_RESUME);
        this.f6495YbLdHgwGPDjtfZsN.m6643puWeUzyhK();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m6618x6428a58a() {
        while (m6614ixm(m6619YbLdHgwGPDjtfZsN(), Lifecycle.State.CREATED)) {
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public FragmentManager m6619YbLdHgwGPDjtfZsN() {
        return this.f6495YbLdHgwGPDjtfZsN.m6637DjtfZs();
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m6620Cixm() {
        mo23DjtfZsNJMl().m14911puWeUzyhK("android:support:lifecycle", new SavedStateRegistry.SavedStateProvider() { // from class: com.dev47apps.obsdroidcam.ᣐHᡀìⱵg㕊wヹá㪦GᾲPᄠDᤎjṹÇⴲt㢟âㆈÛⰰf㥧Áᮗà〴Z㮱èᔖÙḙs㴮N㣙JኦÀ㔢ð㭲Mᅕéᑬúᘼlድþ㮽ùዑòⴟÿ
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Bundle mo309zyhKqkFVOX() {
                return FragmentActivity.m6615VOXoBRSAaYb(this.f21364zyhKqkFVOX);
            }
        });
        mo35oBRSAaY(new Consumer() { // from class: com.dev47apps.obsdroidcam.㾖þẑù㜅òယÿ㶂Cッµᄱñ㱒åᵏiᡁxᵋmᢴË㲚ëሕኧ㫢㧲
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f23582hKqkFVOX.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
            }
        });
        m11lCixm(new Consumer() { // from class: com.dev47apps.obsdroidcam.㔢Ã㭲ÄᅕïᑬÝᘼhድô㮽KዑÏⴟÂ㯴qᴛÍ㘬kㄽF㬆VⴧçᯎO㪃Õ㑂ØᄵXㄟÞፘö㪜Ò㜚äⰗo㙢B㾡íᝥü㛭Î
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f22538hKqkFVOX.f6495YbLdHgwGPDjtfZsN.m6641qkFVOXoB();
            }
        });
        m18zyhKqkFVO(new OnContextAvailableListener() { // from class: com.dev47apps.obsdroidcam.㡘ÜᑣÆ㪕ªㆺºㄝEḧc㹟r㰎îሜQ㒬ø㰧TᓻnẹÌᚹpᔄu㲗Wㄓõ㧮eㅎUㄖÈミÉᐹÚᏇzㄎûắy㢜Å㛄ÃაÄ㞼ï㮔Ý㺜h㘴ô
            @Override // androidx.p000activity.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo119zyhKqkFVOX(Context context) {
                this.f23015zyhKqkFVOX.f6495YbLdHgwGPDjtfZsN.m6644zyhKqkFVOX(null);
            }
        });
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m6621Cixm(Fragment fragment) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (!m3587AaYbLdHgwGPDjtfZ(strArr)) {
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(GbCuehJmsKna.kPdafKz);
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f6494x6428a58a);
        printWriter.print(" mResumed=");
        printWriter.print(this.f6496ixm);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6498Cixm);
        if (getApplication() != null) {
            LoaderManager.m7243EcrQTnpuWeUzy(this).mo7245zyhKqkFVOX(str2, fileDescriptor, printWriter, strArr);
        }
        this.f6495YbLdHgwGPDjtfZsN.m6637DjtfZs().m6761YbLdHgwG(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewM6616zyhKq = m6616zyhKq(null, str, context, attributeSet);
        return viewM6616zyhKq == null ? super.onCreateView(str, context, attributeSet) : viewM6616zyhKq;
    }
}
