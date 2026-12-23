package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.app.TaskStackBuilder;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p000activity.C0143ViewTreeOnBackPressedDispatcherOwner;
import androidx.p000activity.contextaware.OnContextAvailableListener;
import androidx.p002lifecycle.C0149ViewTreeViewModelStoreOwner;
import androidx.p003savedstate.SavedStateRegistry;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements AppCompatCallback, TaskStackBuilder.SupportParentable, ActionBarDrawerToggle.DelegateProvider {

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public AppCompatDelegate f310LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Resources f311tfZsNJMlCixm;

    public AppCompatActivity() {
        m292vIEcrQTnpuWeU();
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m295();
        m308tfZsNJMlCixm().mo346oBRSAaY(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(m308tfZsNJMlCixm().mo344qkFVOXoBRSAaY(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar actionBarM301YbLdHgwG = m301YbLdHgwG();
        if (getWindow().hasFeature(0)) {
            if (actionBarM301YbLdHgwG == null || !actionBarM301YbLdHgwG.mo230jtfZsNJMlC()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar actionBarM301YbLdHgwG = m301YbLdHgwG();
        if (keyCode == 82 && actionBarM301YbLdHgwG != null && actionBarM301YbLdHgwG.mo224RSAaYbLdHgwGP(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public View findViewById(int i) {
        return m308tfZsNJMlCixm().mo325fZsNJMl(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m308tfZsNJMlCixm().mo326EcrQTnpuWeU();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f311tfZsNJMlCixm == null && VectorEnabledTintResources.m1627ixm()) {
            this.f311tfZsNJMlCixm = new VectorEnabledTintResources(this, super.getResources());
        }
        Resources resources = this.f311tfZsNJMlCixm;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m308tfZsNJMlCixm().mo337ixm();
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m308tfZsNJMlCixm().mo343xm(configuration);
        if (this.f311tfZsNJMlCixm != null) {
            this.f311tfZsNJMlCixm.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m296Cixm();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m308tfZsNJMlCixm().mo341AaYbLdHgwGPDjtfZ();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (m297kFVOXoBRSAaY(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p000activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar actionBarM301YbLdHgwG = m301YbLdHgwG();
        if (menuItem.getItemId() != 16908332 || actionBarM301YbLdHgwG == null || (actionBarM301YbLdHgwG.mo221lCixm() & 4) == 0) {
            return false;
        }
        return m293RSAaYbLdHg();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m308tfZsNJMlCixm().mo347hKqkFVOX(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m308tfZsNJMlCixm().mo338EcrQTnpuWeUz();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m308tfZsNJMlCixm().mo329RSAaY();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m308tfZsNJMlCixm().mo339LdHgwGPDjtfZsNJM();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m308tfZsNJMlCixm().mo335OXoBRSAa(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar actionBarM301YbLdHgwG = m301YbLdHgwG();
        if (getWindow().hasFeature(0)) {
            if (actionBarM301YbLdHgwG == null || !actionBarM301YbLdHgwG.mo220EcrQTnpuWeU()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        m295();
        m308tfZsNJMlCixm().mo332ZsNJMlCixm(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        m308tfZsNJMlCixm().mo331eUzyhK(i);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m292vIEcrQTnpuWeU() {
        mo23DjtfZsNJMl().m14911puWeUzyhK("androidx:appcompat", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.appcompat.app.AppCompatActivity.1
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Bundle mo309zyhKqkFVOX() {
                Bundle bundle = new Bundle();
                AppCompatActivity.this.m308tfZsNJMlCixm().mo328VOXoBRSAa(bundle);
                return bundle;
            }
        });
        m18zyhKqkFVO(new OnContextAvailableListener() { // from class: androidx.appcompat.app.AppCompatActivity.2
            @Override // androidx.p000activity.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo119zyhKqkFVOX(Context context) {
                AppCompatDelegate appCompatDelegateM308tfZsNJMlCixm = AppCompatActivity.this.m308tfZsNJMlCixm();
                appCompatDelegateM308tfZsNJMlCixm.mo334DjtfZsNJMl();
                appCompatDelegateM308tfZsNJMlCixm.mo333sNJMlCixm(AppCompatActivity.this.mo23DjtfZsNJMl().m14908EcrQTnpuWeUzy("androidx:appcompat"));
            }
        });
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean m293RSAaYbLdHg() {
        Intent intentMo299RSAaYbLdHgwGP = mo299RSAaYbLdHgwGP();
        if (intentMo299RSAaYbLdHgwGP == null) {
            return false;
        }
        if (!m294EcrQTnpuW(intentMo299RSAaYbLdHgwGP)) {
            m306JMlC(intentMo299RSAaYbLdHgwGP);
            return true;
        }
        TaskStackBuilder taskStackBuilderM4010qkFVOXoBRSAaY = TaskStackBuilder.m4010qkFVOXoBRSAaY(this);
        m300Cixm(taskStackBuilderM4010qkFVOXoBRSAaY);
        m302zyhK(taskStackBuilderM4010qkFVOXoBRSAaY);
        taskStackBuilderM4010qkFVOXoBRSAaY.m4011DjtfZs();
        try {
            ActivityCompat.m3520EcrQTnpuWeU(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public boolean m294EcrQTnpuW(Intent intent) {
        return NavUtils.m3622jtfZsNJMlC(this, intent);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m295() {
        androidx.p002lifecycle.View.m7230zyhKqkFVOX(getWindow().getDecorView(), this);
        C0149ViewTreeViewModelStoreOwner.m7233zyhKqkFVOX(getWindow().getDecorView(), this);
        androidx.p003savedstate.View.m14921zyhKqkFVOX(getWindow().getDecorView(), this);
        C0143ViewTreeOnBackPressedDispatcherOwner.m111zyhKqkFVOX(getWindow().getDecorView(), this);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m296Cixm() {
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m297kFVOXoBRSAaY(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m298SAaYbLdH(int i) {
    }

    @Override // androidx.core.app.TaskStackBuilder.SupportParentable
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Intent mo299RSAaYbLdHgwGP() {
        return NavUtils.m3621zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m300Cixm(TaskStackBuilder taskStackBuilder) {
        taskStackBuilder.m4012RSAaYb(this);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ActionBar m301YbLdHgwG() {
        return m308tfZsNJMlCixm().mo345OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public void m302zyhK(TaskStackBuilder taskStackBuilder) {
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m303MlCixm(LocaleListCompat localeListCompat) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo304jtfZsNJMlC(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo305qkFVOXoBRSAaY(ActionMode actionMode) {
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m306JMlC(Intent intent) {
        NavUtils.m3623oBRSAaY(this, intent);
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ActionMode mo307zyhKqkFVOX(ActionMode.Callback callback) {
        return null;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public AppCompatDelegate m308tfZsNJMlCixm() {
        if (this.f310LdHgwGPDjtfZ == null) {
            this.f310LdHgwGPDjtfZ = AppCompatDelegate.m319puWeUzyhK(this, this);
        }
        return this.f310LdHgwGPDjtfZ;
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m295();
        m308tfZsNJMlCixm().mo327EcrQTnpuWeU(view);
    }

    @Override // androidx.p000activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m295();
        m308tfZsNJMlCixm().mo336Cixm(view, layoutParams);
    }
}
