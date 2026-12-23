package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes.dex */
public class ShareActionProvider extends ActionProvider {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f1585RSAaYb;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public OnShareTargetSelectedListener f1586puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Context f1587jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f1588qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ShareMenuItemOnMenuItemClickListener f1589oBRSAaY;

    public interface OnShareTargetSelectedListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean m1468zyhKqkFVOX(ShareActionProvider shareActionProvider, Intent intent);
    }

    public class ShareActivityChooserModelPolicy implements ActivityChooserModel.OnChooseActivityListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ShareActionProvider f1590zyhKqkFVOX;

        @Override // androidx.appcompat.widget.ActivityChooserModel.OnChooseActivityListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo978zyhKqkFVOX(ActivityChooserModel activityChooserModel, Intent intent) {
            ShareActionProvider shareActionProvider = this.f1590zyhKqkFVOX;
            OnShareTargetSelectedListener onShareTargetSelectedListener = shareActionProvider.f1586puWeUzyhK;
            if (onShareTargetSelectedListener == null) {
                return false;
            }
            onShareTargetSelectedListener.m1468zyhKqkFVOX(shareActionProvider, intent);
            return false;
        }
    }

    public class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ShareActionProvider f1591zyhKqkFVOX;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ShareActionProvider shareActionProvider = this.f1591zyhKqkFVOX;
            Intent intentM961EcrQTnpuWeUzy = ActivityChooserModel.m960RSAaYb(shareActionProvider.f1587jtfZsNJMlC, shareActionProvider.f1588qkFVOXoBRSAaY).m961EcrQTnpuWeUzy(menuItem.getItemId());
            if (intentM961EcrQTnpuWeUzy == null) {
                return true;
            }
            String action = intentM961EcrQTnpuWeUzy.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                this.f1591zyhKqkFVOX.m1467DjtfZs(intentM961EcrQTnpuWeUzy);
            }
            this.f1591zyhKqkFVOX.f1587jtfZsNJMlC.startActivity(intentM961EcrQTnpuWeUzy);
            return true;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m1467DjtfZs(Intent intent) {
        intent.addFlags(134742016);
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public View mo844ixm() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1587jtfZsNJMlC);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.m960RSAaYb(this.f1587jtfZsNJMlC, this.f1588qkFVOXoBRSAaY));
        }
        TypedValue typedValue = new TypedValue();
        this.f1587jtfZsNJMlC.getTheme().resolveAttribute(R.attr.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(this.f1587jtfZsNJMlC, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(R.string.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(R.string.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo845zyhKqkFVOX() {
        return true;
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo846jtfZsNJMlC(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel activityChooserModelM960RSAaYb = ActivityChooserModel.m960RSAaYb(this.f1587jtfZsNJMlC, this.f1588qkFVOXoBRSAaY);
        PackageManager packageManager = this.f1587jtfZsNJMlC.getPackageManager();
        int iM973jtfZsNJMlC = activityChooserModelM960RSAaYb.m973jtfZsNJMlC();
        int iMin = Math.min(iM973jtfZsNJMlC, this.f1585RSAaYb);
        for (int i = 0; i < iMin; i++) {
            ResolveInfo resolveInfoM975oBRSAaY = activityChooserModelM960RSAaYb.m975oBRSAaY(i);
            subMenu.add(0, i, i, resolveInfoM975oBRSAaY.loadLabel(packageManager)).setIcon(resolveInfoM975oBRSAaY.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1589oBRSAaY);
        }
        if (iMin < iM973jtfZsNJMlC) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.f1587jtfZsNJMlC.getString(R.string.abc_activity_chooser_view_see_all));
            for (int i2 = 0; i2 < iM973jtfZsNJMlC; i2++) {
                ResolveInfo resolveInfoM975oBRSAaY2 = activityChooserModelM960RSAaYb.m975oBRSAaY(i2);
                subMenuAddSubMenu.add(0, i2, i2, resolveInfoM975oBRSAaY2.loadLabel(packageManager)).setIcon(resolveInfoM975oBRSAaY2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1589oBRSAaY);
            }
        }
    }
}
