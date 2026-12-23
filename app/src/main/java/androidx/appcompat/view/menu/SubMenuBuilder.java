package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MenuBuilder f914RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public MenuItemImpl f915LdHgwGPDjtfZsNJM;

    public SubMenuBuilder(Context context, MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        super(context);
        this.f914RSAaY = menuBuilder;
        this.f915LdHgwGPDjtfZsNJM = menuItemImpl;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f915LdHgwGPDjtfZsNJM;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f914RSAaY.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m808Cixm(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m790YbLdHgwG(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m757vIEcrQTnpuWeU(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f915LdHgwGPDjtfZsNJM.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f914RSAaY.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public boolean mo768EcrQTnpuWeU() {
        return this.f914RSAaY.mo768EcrQTnpuWeU();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public boolean mo776ZsNJMlCixm() {
        return this.f914RSAaY.mo776ZsNJMlCixm();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo781YbLdHgwGPDjtfZsN(MenuBuilder.Callback callback) {
        this.f914RSAaY.mo781YbLdHgwGPDjtfZsN(callback);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public boolean mo786Cixm() {
        return this.f914RSAaY.mo786Cixm();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public String mo787ixm() {
        MenuItemImpl menuItemImpl = this.f915LdHgwGPDjtfZsNJM;
        int itemId = menuItemImpl != null ? menuItemImpl.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo787ixm() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo792puWeUzyhK(MenuBuilder menuBuilder, MenuItem menuItem) {
        return super.mo792puWeUzyhK(menuBuilder, menuItem) || this.f914RSAaY.mo792puWeUzyhK(menuBuilder, menuItem);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public Menu m870zyhK() {
        return this.f914RSAaY;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo794YbLdHgwGPDjtfZsN(MenuItemImpl menuItemImpl) {
        return this.f914RSAaY.mo794YbLdHgwGPDjtfZsN(menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo799jtfZsNJMlC(MenuItemImpl menuItemImpl) {
        return this.f914RSAaY.mo799jtfZsNJMlC(menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public MenuBuilder mo807jtfZsNJMlC() {
        return this.f914RSAaY.mo807jtfZsNJMlC();
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m797ixm(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m809tfZsNJMlCixm(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f915LdHgwGPDjtfZsNJM.setIcon(i);
        return this;
    }
}
