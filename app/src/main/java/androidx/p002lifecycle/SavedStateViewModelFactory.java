package androidx.p002lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.p002lifecycle.viewmodel.CreationExtras;
import androidx.p003savedstate.SavedStateRegistry;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.lang.reflect.Constructor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/lifecycle/SavedStateViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$OnRequeryFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "<init>", "()V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel;", "", "key", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/dev47apps/obsdroidcam/Ho;", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroidx/lifecycle/ViewModel;)V", "Landroid/app/Application;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/savedstate/SavedStateRegistry;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final ViewModelProvider.Factory factory = new ViewModelProvider.AndroidViewModelFactory();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
    public Lifecycle lifecycle;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
    public Bundle defaultArgs;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public Application application;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and from kotlin metadata */
    public SavedStateRegistry savedStateRegistry;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ViewModel m7196RSAaYb(String key, Class modelClass) {
        ViewModel viewModelM7198RSAaYb;
        Application application;
        N.m18278jtfZsNJMlC(key, "key");
        N.m18278jtfZsNJMlC(modelClass, "modelClass");
        Lifecycle lifecycle = this.lifecycle;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
        Constructor constructorM7199ixm = (!zIsAssignableFrom || this.application == null) ? SavedStateViewModelFactoryKt.m7199ixm(modelClass, SavedStateViewModelFactoryKt.f6977EcrQTnpuWeUzy) : SavedStateViewModelFactoryKt.m7199ixm(modelClass, SavedStateViewModelFactoryKt.f6978zyhKqkFVOX);
        if (constructorM7199ixm == null) {
            return this.application != null ? this.factory.mo6845zyhKqkFVOX(modelClass) : ViewModelProvider.NewInstanceFactory.INSTANCE.m7224zyhKqkFVOX().mo6845zyhKqkFVOX(modelClass);
        }
        SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
        N.m18273ixm(savedStateRegistry);
        SavedStateHandleController savedStateHandleControllerM7075EcrQTnpuWeUzy = LegacySavedStateHandleController.m7075EcrQTnpuWeUzy(savedStateRegistry, lifecycle, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            viewModelM7198RSAaYb = SavedStateViewModelFactoryKt.m7198RSAaYb(modelClass, constructorM7199ixm, savedStateHandleControllerM7075EcrQTnpuWeUzy.getHandle());
        } else {
            N.m18273ixm(application);
            viewModelM7198RSAaYb = SavedStateViewModelFactoryKt.m7198RSAaYb(modelClass, constructorM7199ixm, application, savedStateHandleControllerM7075EcrQTnpuWeUzy.getHandle());
        }
        viewModelM7198RSAaYb.m7216oBRSAaY("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerM7075EcrQTnpuWeUzy);
        return viewModelM7198RSAaYb;
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo7047ixm(ViewModel viewModel) {
        N.m18278jtfZsNJMlC(viewModel, "viewModel");
        if (this.lifecycle != null) {
            SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
            N.m18273ixm(savedStateRegistry);
            Lifecycle lifecycle = this.lifecycle;
            N.m18273ixm(lifecycle);
            LegacySavedStateHandleController.m7076zyhKqkFVOX(viewModel, savedStateRegistry, lifecycle);
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public ViewModel mo6845zyhKqkFVOX(Class modelClass) {
        N.m18278jtfZsNJMlC(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return m7196RSAaYb(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public ViewModel mo6844EcrQTnpuWeUzy(Class modelClass, CreationExtras extras) {
        N.m18278jtfZsNJMlC(modelClass, "modelClass");
        N.m18278jtfZsNJMlC(extras, MQgzfL.shFDkNRbNFyv);
        String str = (String) extras.mo7237zyhKqkFVOX(ViewModelProvider.NewInstanceFactory.f7019ixm);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo7237zyhKqkFVOX(SavedStateHandleSupport.f6964zyhKqkFVOX) == null || extras.mo7237zyhKqkFVOX(SavedStateHandleSupport.f6962EcrQTnpuWeUzy) == null) {
            if (this.lifecycle != null) {
                return m7196RSAaYb(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo7237zyhKqkFVOX(ViewModelProvider.AndroidViewModelFactory.f7013jtfZsNJMlC);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
        Constructor constructorM7199ixm = (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactoryKt.m7199ixm(modelClass, SavedStateViewModelFactoryKt.f6977EcrQTnpuWeUzy) : SavedStateViewModelFactoryKt.m7199ixm(modelClass, SavedStateViewModelFactoryKt.f6978zyhKqkFVOX);
        if (constructorM7199ixm == null) {
            return this.factory.mo6844EcrQTnpuWeUzy(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? SavedStateViewModelFactoryKt.m7198RSAaYb(modelClass, constructorM7199ixm, SavedStateHandleSupport.m7188zyhKqkFVOX(extras)) : SavedStateViewModelFactoryKt.m7198RSAaYb(modelClass, constructorM7199ixm, application, SavedStateHandleSupport.m7188zyhKqkFVOX(extras));
    }
}
