package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SupportActionModeWrapper extends android.view.ActionMode {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ActionMode f627EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f628zyhKqkFVOX;

    public static class CallbackWrapper implements ActionMode.Callback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Context f629EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final android.view.ActionMode.Callback f632zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ArrayList f631ixm = new ArrayList();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final SimpleArrayMap f630RSAaYb = new SimpleArrayMap();

        public CallbackWrapper(Context context, android.view.ActionMode.Callback callback) {
            this.f629EcrQTnpuWeUzy = context;
            this.f632zyhKqkFVOX = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo432EcrQTnpuWeUzy(ActionMode actionMode, Menu menu) {
            return this.f632zyhKqkFVOX.onCreateActionMode(m652oBRSAaY(actionMode), m651jtfZsNJMlC(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public boolean mo433RSAaYb(ActionMode actionMode, MenuItem menuItem) {
            return this.f632zyhKqkFVOX.onActionItemClicked(m652oBRSAaY(actionMode), new MenuItemWrapperICS(this.f629EcrQTnpuWeUzy, (SupportMenuItem) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo434ixm(ActionMode actionMode, Menu menu) {
            return this.f632zyhKqkFVOX.onPrepareActionMode(m652oBRSAaY(actionMode), m651jtfZsNJMlC(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo435zyhKqkFVOX(ActionMode actionMode) {
            this.f632zyhKqkFVOX.onDestroyActionMode(m652oBRSAaY(actionMode));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Menu m651jtfZsNJMlC(Menu menu) {
            Menu menu2 = (Menu) this.f630RSAaYb.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS menuWrapperICS = new MenuWrapperICS(this.f629EcrQTnpuWeUzy, (SupportMenu) menu);
            this.f630RSAaYb.put(menu, menuWrapperICS);
            return menuWrapperICS;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public android.view.ActionMode m652oBRSAaY(ActionMode actionMode) {
            int size = this.f631ixm.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper supportActionModeWrapper = (SupportActionModeWrapper) this.f631ixm.get(i);
                if (supportActionModeWrapper != null && supportActionModeWrapper.f627EcrQTnpuWeUzy == actionMode) {
                    return supportActionModeWrapper;
                }
            }
            SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper(this.f629EcrQTnpuWeUzy, actionMode);
            this.f631ixm.add(supportActionModeWrapper2);
            return supportActionModeWrapper2;
        }
    }

    public SupportActionModeWrapper(Context context, ActionMode actionMode) {
        this.f628zyhKqkFVOX = context;
        this.f627EcrQTnpuWeUzy = actionMode;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f627EcrQTnpuWeUzy.mo549ixm();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f627EcrQTnpuWeUzy.mo543RSAaYb();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f628zyhKqkFVOX, (SupportMenu) this.f627EcrQTnpuWeUzy.mo556oBRSAaY());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f627EcrQTnpuWeUzy.mo552jtfZsNJMlC();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f627EcrQTnpuWeUzy.mo553qkFVOXoBRSAaY();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f627EcrQTnpuWeUzy.m644puWeUzyhK();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f627EcrQTnpuWeUzy.mo544lCixm();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f627EcrQTnpuWeUzy.m642fZsNJMl();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f627EcrQTnpuWeUzy.mo550YbLdHgwGPDjtfZsN();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f627EcrQTnpuWeUzy.mo542DjtfZs();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f627EcrQTnpuWeUzy.mo547qkFVOXoB(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f627EcrQTnpuWeUzy.mo546RSAaYbLdHgwGP(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f627EcrQTnpuWeUzy.m643EcrQTnpuWeU(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f627EcrQTnpuWeUzy.mo554OXoBRSAaYbL(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f627EcrQTnpuWeUzy.mo545DjtfZsNJMl(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f627EcrQTnpuWeUzy.mo551zyhKq(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f627EcrQTnpuWeUzy.mo555zyhKqkFVOX(i);
    }
}
