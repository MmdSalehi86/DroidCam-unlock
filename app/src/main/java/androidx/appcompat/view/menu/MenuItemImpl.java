package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;
import com.applovin.shadow.okio.internal.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f834EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Drawable f835DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f836RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public char f837fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Runnable f838EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public View f840VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ActionProvider f841RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ContextMenu.ContextMenuInfo f842zyhKqkFVO;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public CharSequence f845DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public SubMenuBuilder f846RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f849ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f850EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public char f851puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f852zyhKqkFVOX;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public MenuItem.OnActionExpandListener f854LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public MenuBuilder f855zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public CharSequence f857jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Intent f859qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public CharSequence f860OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public MenuItem.OnMenuItemClickListener f861zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public CharSequence f862oBRSAaY;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f839lCixm = Buffer.SEGMENTING_THRESHOLD;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f853YbLdHgwGPDjtfZsN = Buffer.SEGMENTING_THRESHOLD;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f847qkFVOXoB = 0;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public ColorStateList f848ixm = null;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public PorterDuff.Mode f843lCixm = null;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f858xm = false;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f844sNJMlCixm = false;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f856AaYbLdHgwGPDjtfZ = false;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f864hKqkFVOX = 16;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f863jtfZsNJMlC = false;

    public MenuItemImpl(MenuBuilder menuBuilder, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f855zyhKq = menuBuilder;
        this.f852zyhKqkFVOX = i2;
        this.f834EcrQTnpuWeUzy = i;
        this.f849ixm = i3;
        this.f836RSAaYb = i4;
        this.f862oBRSAaY = charSequence;
        this.f850EcrQTnpuWeUz = i5;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m813RSAaYb(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f850EcrQTnpuWeUz & 8) == 0) {
            return false;
        }
        if (this.f840VOXoBRSAa == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f854LdHgwGPDjtfZsNJM;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f855zyhKq.mo799jtfZsNJMlC(this);
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m815fZsNJMl()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f854LdHgwGPDjtfZsNJM;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f855zyhKq.mo794YbLdHgwGPDjtfZsN(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f840VOXoBRSAa;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.f841RSAaY;
        if (actionProvider == null) {
            return null;
        }
        View viewMo842RSAaYb = actionProvider.mo842RSAaYb(this);
        this.f840VOXoBRSAa = viewMo842RSAaYb;
        return viewMo842RSAaYb;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f853YbLdHgwGPDjtfZsN;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f837fZsNJMl;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f860OXoBRSAaYbL;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f834EcrQTnpuWeUzy;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f835DjtfZs;
        if (drawable != null) {
            return m837oBRSAaY(drawable);
        }
        if (this.f847qkFVOXoB == 0) {
            return null;
        }
        Drawable drawableM558EcrQTnpuWeUzy = AppCompatResources.m558EcrQTnpuWeUzy(this.f855zyhKq.m773lCixm(), this.f847qkFVOXoB);
        this.f847qkFVOXoB = 0;
        this.f835DjtfZs = drawableM558EcrQTnpuWeUzy;
        return m837oBRSAaY(drawableM558EcrQTnpuWeUzy);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f848ixm;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f843lCixm;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f859qkFVOXoBRSAaY;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f852zyhKqkFVOX;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f842zyhKqkFVO;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f839lCixm;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f851puWeUzyhK;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f849ixm;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f846RSAaYbLdHgwGP;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f862oBRSAaY;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f857jtfZsNJMlC;
        return charSequence != null ? charSequence : this.f862oBRSAaY;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f845DjtfZsNJMl;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f846RSAaYbLdHgwGP != null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f863jtfZsNJMlC;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f864hKqkFVOX & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f864hKqkFVOX & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f864hKqkFVOX & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider actionProvider = this.f841RSAaY;
        if (actionProvider == null || !actionProvider.mo847qkFVOXoBRSAaY()) {
            return (this.f864hKqkFVOX & 8) == 0;
        }
        return (this.f864hKqkFVOX & 8) == 0 && this.f841RSAaY.mo841EcrQTnpuWeUzy();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f837fZsNJMl == c) {
            return this;
        }
        this.f837fZsNJMl = Character.toLowerCase(c);
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f864hKqkFVOX;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f864hKqkFVOX = i2;
        if (i != i2) {
            this.f855zyhKq.m780OXoBRSAa(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f864hKqkFVOX & 4) != 0) {
            this.f855zyhKq.m779x6428a58a(this);
            return this;
        }
        m822DjtfZsNJMl(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f864hKqkFVOX |= 16;
        } else {
            this.f864hKqkFVOX &= -17;
        }
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f847qkFVOXoB = 0;
        this.f835DjtfZs = drawable;
        this.f856AaYbLdHgwGPDjtfZ = true;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f848ixm = colorStateList;
        this.f858xm = true;
        this.f856AaYbLdHgwGPDjtfZ = true;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f843lCixm = mode;
        this.f844sNJMlCixm = true;
        this.f856AaYbLdHgwGPDjtfZ = true;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f859qkFVOXoBRSAaY = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f851puWeUzyhK == c) {
            return this;
        }
        this.f851puWeUzyhK = c;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f854LdHgwGPDjtfZsNJM = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f861zyhKqkFVOX = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f851puWeUzyhK = c;
        this.f837fZsNJMl = Character.toLowerCase(c2);
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f850EcrQTnpuWeUz = i;
        this.f855zyhKq.m771XoBRSAaYbLdHgw(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f862oBRSAaY = charSequence;
        this.f855zyhKq.m780OXoBRSAa(false);
        SubMenuBuilder subMenuBuilder = this.f846RSAaYbLdHgwGP;
        if (subMenuBuilder != null) {
            subMenuBuilder.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f857jtfZsNJMlC = charSequence;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m838hKqkFVOX(z)) {
            this.f855zyhKq.m774eUzyhK(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f862oBRSAaY;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public ActionProvider mo679EcrQTnpuWeUzy() {
        return this.f841RSAaY;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m814DjtfZs() {
        return (this.f864hKqkFVOX & 32) == 32;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m815fZsNJMl() {
        ActionProvider actionProvider;
        if ((this.f850EcrQTnpuWeUz & 8) != 0) {
            if (this.f840VOXoBRSAa == null && (actionProvider = this.f841RSAaY) != null) {
                this.f840VOXoBRSAa = actionProvider.mo842RSAaYb(this);
            }
            if (this.f840VOXoBRSAa != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(int i) {
        Context contextM773lCixm = this.f855zyhKq.m773lCixm();
        setActionView(LayoutInflater.from(contextM773lCixm).inflate(i, (ViewGroup) new LinearLayout(contextM773lCixm), false));
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public CharSequence m817lCixm(MenuView.ItemView itemView) {
        return (itemView == null || !itemView.mo689ixm()) ? getTitle() : getTitleCondensed();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m818VOXoBRSAa() {
        return this.f855zyhKq.mo786Cixm() && m834qkFVOXoBRSAaY() != 0;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean m819RSAaY() {
        return (this.f850EcrQTnpuWeUz & 4) == 4;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m820lCixm(boolean z) {
        if (z) {
            this.f864hKqkFVOX |= 32;
        } else {
            this.f864hKqkFVOX &= -33;
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m822DjtfZsNJMl(boolean z) {
        int i = this.f864hKqkFVOX;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.f864hKqkFVOX = i2;
        if (i != i2) {
            this.f855zyhKq.m780OXoBRSAa(false);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m823RSAaYbLdHgwGP() {
        return (this.f850EcrQTnpuWeUz & 2) == 2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m824qkFVOXoB() {
        return (this.f864hKqkFVOX & 4) != 0;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m825ixm(boolean z) {
        this.f864hKqkFVOX = (z ? 4 : 0) | (this.f864hKqkFVOX & (-5));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m826ixm() {
        this.f855zyhKq.m771XoBRSAaYbLdHgw(this);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m827EcrQTnpuWeUz() {
        return this.f855zyhKq.m769VOXoBRSAa();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String m828puWeUzyhK() {
        char cM834qkFVOXoBRSAaY = m834qkFVOXoBRSAaY();
        if (cM834qkFVOXoBRSAaY == 0) {
            return "";
        }
        Resources resources = this.f855zyhKq.m773lCixm().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f855zyhKq.m773lCixm()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
        }
        int i = this.f855zyhKq.mo768EcrQTnpuWeU() ? this.f853YbLdHgwGPDjtfZsN : this.f839lCixm;
        m813RSAaYb(sb, i, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
        m813RSAaYb(sb, i, Buffer.SEGMENTING_THRESHOLD, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
        m813RSAaYb(sb, i, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
        m813RSAaYb(sb, i, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
        m813RSAaYb(sb, i, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
        m813RSAaYb(sb, i, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
        if (cM834qkFVOXoBRSAaY == '\b') {
            sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
        } else if (cM834qkFVOXoBRSAaY == '\n') {
            sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
        } else if (cM834qkFVOXoBRSAaY != ' ') {
            sb.append(cM834qkFVOXoBRSAaY);
        } else {
            sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public SupportMenuItem mo682zyhKqkFVOX(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.f841RSAaY;
        if (actionProvider2 != null) {
            actionProvider2.m4781puWeUzyhK();
        }
        this.f840VOXoBRSAa = null;
        this.f841RSAaY = actionProvider;
        this.f855zyhKq.m780OXoBRSAa(true);
        ActionProvider actionProvider3 = this.f841RSAaY;
        if (actionProvider3 != null) {
            actionProvider3.mo843fZsNJMl(new ActionProvider.VisibilityListener() { // from class: androidx.appcompat.view.menu.MenuItemImpl.1
                @Override // androidx.core.view.ActionProvider.VisibilityListener
                public void onActionProviderVisibilityChanged(boolean z) {
                    MenuItemImpl menuItemImpl = MenuItemImpl.this;
                    menuItemImpl.f855zyhKq.m774eUzyhK(menuItemImpl);
                }
            });
        }
        return this;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m829YbLdHgwGPDjtfZsN() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f861zyhKqkFVOX;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder menuBuilder = this.f855zyhKq;
        if (menuBuilder.mo792puWeUzyhK(menuBuilder, this)) {
            return true;
        }
        Runnable runnable = this.f838EcrQTnpuWeU;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f859qkFVOXoBRSAaY != null) {
            try {
                this.f855zyhKq.m773lCixm().startActivity(this.f859qkFVOXoBRSAaY);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider actionProvider = this.f841RSAaY;
        return actionProvider != null && actionProvider.mo848oBRSAaY();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m830zyhKq() {
        return (this.f850EcrQTnpuWeUz & 1) == 1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m831AaYbLdHgwGPDjtfZ(SubMenuBuilder subMenuBuilder) {
        this.f846RSAaYbLdHgwGP = subMenuBuilder;
        subMenuBuilder.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m832jtfZsNJMlC() {
        return this.f836RSAaYb;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m833xm(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f842zyhKqkFVO = contextMenuInfo;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public char m834qkFVOXoBRSAaY() {
        return this.f855zyhKq.mo768EcrQTnpuWeU() ? this.f837fZsNJMl : this.f851puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m835OXoBRSAaYbL(boolean z) {
        this.f863jtfZsNJMlC = z;
        this.f855zyhKq.m780OXoBRSAa(false);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f840VOXoBRSAa = view;
        this.f841RSAaY = null;
        if (view != null && view.getId() == -1 && (i = this.f852zyhKqkFVOX) > 0) {
            view.setId(i);
        }
        this.f855zyhKq.m771XoBRSAaYbLdHgw(this);
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Drawable m837oBRSAaY(Drawable drawable) {
        if (drawable != null && this.f856AaYbLdHgwGPDjtfZ && (this.f858xm || this.f844sNJMlCixm)) {
            drawable = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
            if (this.f858xm) {
                DrawableCompat.m4336RSAaYbLdHgwGP(drawable, this.f848ixm);
            }
            if (this.f844sNJMlCixm) {
                DrawableCompat.m4334EcrQTnpuWeU(drawable, this.f843lCixm);
            }
            this.f856AaYbLdHgwGPDjtfZ = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m838hKqkFVOX(boolean z) {
        int i = this.f864hKqkFVOX;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f864hKqkFVOX = i2;
        return i != i2;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f860OXoBRSAaYbL = charSequence;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f845DjtfZsNJMl = charSequence;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f837fZsNJMl == c && this.f853YbLdHgwGPDjtfZsN == i) {
            return this;
        }
        this.f837fZsNJMl = Character.toLowerCase(c);
        this.f853YbLdHgwGPDjtfZsN = KeyEvent.normalizeMetaState(i);
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f851puWeUzyhK == c && this.f839lCixm == i) {
            return this;
        }
        this.f851puWeUzyhK = c;
        this.f839lCixm = KeyEvent.normalizeMetaState(i);
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f851puWeUzyhK = c;
        this.f839lCixm = KeyEvent.normalizeMetaState(i);
        this.f837fZsNJMl = Character.toLowerCase(c2);
        this.f853YbLdHgwGPDjtfZsN = KeyEvent.normalizeMetaState(i2);
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f835DjtfZs = null;
        this.f847qkFVOXoB = i;
        this.f856AaYbLdHgwGPDjtfZ = true;
        this.f855zyhKq.m780OXoBRSAa(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f855zyhKq.m773lCixm().getString(i));
    }
}
