package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseMenuWrapper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SimpleArrayMap f726EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SimpleArrayMap f727ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f728zyhKqkFVOX;

    public BaseMenuWrapper(Context context) {
        this.f728zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SubMenu m712RSAaYb(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
        if (this.f727ixm == null) {
            this.f727ixm = new SimpleArrayMap();
        }
        SubMenu subMenu2 = (SubMenu) this.f727ixm.get(supportSubMenu);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS subMenuWrapperICS = new SubMenuWrapperICS(this.f728zyhKqkFVOX, supportSubMenu);
        this.f727ixm.put(supportSubMenu, subMenuWrapperICS);
        return subMenuWrapperICS;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final MenuItem m713ixm(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
        if (this.f726EcrQTnpuWeUzy == null) {
            this.f726EcrQTnpuWeUzy = new SimpleArrayMap();
        }
        MenuItem menuItem2 = (MenuItem) this.f726EcrQTnpuWeUzy.get(supportMenuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f728zyhKqkFVOX, supportMenuItem);
        this.f726EcrQTnpuWeUzy.put(supportMenuItem, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m714jtfZsNJMlC(int i) {
        if (this.f726EcrQTnpuWeUzy == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f726EcrQTnpuWeUzy.getSize()) {
            if (((SupportMenuItem) this.f726EcrQTnpuWeUzy.m2209jtfZsNJMlC(i2)).getGroupId() == i) {
                this.f726EcrQTnpuWeUzy.m2207puWeUzyhK(i2);
                i2--;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m715qkFVOXoBRSAaY(int i) {
        if (this.f726EcrQTnpuWeUzy == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f726EcrQTnpuWeUzy.getSize(); i2++) {
            if (((SupportMenuItem) this.f726EcrQTnpuWeUzy.m2209jtfZsNJMlC(i2)).getItemId() == i) {
                this.f726EcrQTnpuWeUzy.m2207puWeUzyhK(i2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m716oBRSAaY() {
        SimpleArrayMap simpleArrayMap = this.f726EcrQTnpuWeUzy;
        if (simpleArrayMap != null) {
            simpleArrayMap.clear();
        }
        SimpleArrayMap simpleArrayMap2 = this.f727ixm;
        if (simpleArrayMap2 != null) {
            simpleArrayMap2.clear();
        }
    }
}
