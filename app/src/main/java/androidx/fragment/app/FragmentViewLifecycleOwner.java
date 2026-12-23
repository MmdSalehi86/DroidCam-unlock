package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p002lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleRegistry;
import androidx.p002lifecycle.SavedStateHandleSupport;
import androidx.p002lifecycle.ViewModelProvider;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.ViewModelStoreOwner;
import androidx.p002lifecycle.viewmodel.CreationExtras;
import androidx.p002lifecycle.viewmodel.MutableCreationExtras;
import androidx.p003savedstate.SavedStateRegistry;
import androidx.p003savedstate.SavedStateRegistryController;
import androidx.p003savedstate.SavedStateRegistryOwner;

/* JADX INFO: loaded from: classes.dex */
class FragmentViewLifecycleOwner implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public LifecycleRegistry f6716VOXoBRSAa = null;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public SavedStateRegistryController f6717RSAaY = null;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ViewModelStore f6718EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Fragment f6719hKqkFVOX;

    public FragmentViewLifecycleOwner(Fragment fragment, ViewModelStore viewModelStore) {
        this.f6719hKqkFVOX = fragment;
        this.f6718EcrQTnpuWeUz = viewModelStore;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m6956EcrQTnpuWeUzy(Lifecycle.Event event) {
        this.f6716VOXoBRSAa.m7103puWeUzyhK(event);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6957RSAaYb() {
        if (this.f6716VOXoBRSAa == null) {
            this.f6716VOXoBRSAa = new LifecycleRegistry(this);
            SavedStateRegistryController savedStateRegistryControllerM14915zyhKqkFVOX = SavedStateRegistryController.m14915zyhKqkFVOX(this);
            this.f6717RSAaY = savedStateRegistryControllerM14915zyhKqkFVOX;
            savedStateRegistryControllerM14915zyhKqkFVOX.m14918ixm();
            SavedStateHandleSupport.m7187ixm(this);
        }
    }

    @Override // androidx.p002lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public ViewModelStore mo14EcrQTnpuWeU() {
        m6957RSAaYb();
        return this.f6718EcrQTnpuWeUz;
    }

    @Override // androidx.p003savedstate.SavedStateRegistryOwner
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public SavedStateRegistry mo23DjtfZsNJMl() {
        m6957RSAaYb();
        return this.f6717RSAaY.getSavedStateRegistry();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6958puWeUzyhK(Lifecycle.State state) {
        this.f6716VOXoBRSAa.m7102qkFVOXoB(state);
    }

    @Override // androidx.p002lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Lifecycle mo30zyhKqkFVOX() {
        m6957RSAaYb();
        return this.f6716VOXoBRSAa;
    }

    @Override // androidx.p002lifecycle.HasDefaultViewModelProviderFactory
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public CreationExtras mo31YbLdHgwGPDjtfZsN() {
        Application application;
        Context applicationContext = this.f6719hKqkFVOX.m6505gwGPDjtfZsNJ().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.m7240ixm(ViewModelProvider.AndroidViewModelFactory.f7013jtfZsNJMlC, application);
        }
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6964zyhKqkFVOX, this);
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6962EcrQTnpuWeUzy, this);
        if (this.f6719hKqkFVOX.m6573OXoBRSAaYbL() != null) {
            mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6963ixm, this.f6719hKqkFVOX.m6573OXoBRSAaYbL());
        }
        return mutableCreationExtras;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6959jtfZsNJMlC(Bundle bundle) {
        this.f6717RSAaY.m14917RSAaYb(bundle);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m6960qkFVOXoBRSAaY(Bundle bundle) {
        this.f6717RSAaY.m14919oBRSAaY(bundle);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m6961oBRSAaY() {
        return this.f6716VOXoBRSAa != null;
    }
}
