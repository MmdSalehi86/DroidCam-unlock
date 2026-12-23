package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewConfigurationCompat;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final int[] f803VOXoBRSAa = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Resources f804EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f806RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public View f808EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Drawable f813RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ContextMenu.ContextMenuInfo f814qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f816ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f817EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f819zyhKqkFVOX;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public CharSequence f821zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public MenuItemImpl f822AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Callback f828oBRSAaY;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f805DjtfZs = 0;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f827zyhKqkFVOX = false;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f826OXoBRSAaYbL = false;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f812DjtfZsNJMl = false;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f815ixm = false;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f810lCixm = false;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public ArrayList f824xm = new ArrayList();

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public CopyOnWriteArrayList f811sNJMlCixm = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f829hKqkFVOX = false;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ArrayList f823jtfZsNJMlC = new ArrayList();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ArrayList f825qkFVOXoBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f818puWeUzyhK = true;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ArrayList f809lCixm = new ArrayList();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ArrayList f807fZsNJMl = new ArrayList();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f820YbLdHgwGPDjtfZsN = true;

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem);
    }

    public interface ItemInvoker {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        boolean mo739zyhKqkFVOX(MenuItemImpl menuItemImpl);
    }

    public MenuBuilder(Context context) {
        this.f819zyhKqkFVOX = context;
        this.f804EcrQTnpuWeUzy = context.getResources();
        m783Cixm(true);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int m754RSAaY(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f803VOXoBRSAa;
            if (i2 < iArr.length) {
                return (i & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m755zyhKq(ArrayList arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((MenuItemImpl) arrayList.get(size)).m832jtfZsNJMlC() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m793zyhKqkFVOX(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f819zyhKqkFVOX.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl menuItemImpl = this.f822AaYbLdHgwGPDjtfZ;
        if (menuItemImpl != null) {
            mo799jtfZsNJMlC(menuItemImpl);
        }
        this.f823jtfZsNJMlC.clear();
        m780OXoBRSAa(true);
    }

    public void clearHeader() {
        this.f813RSAaYbLdHgwGP = null;
        this.f821zyhKq = null;
        this.f808EcrQTnpuWeU = null;
        m780OXoBRSAa(false);
    }

    @Override // android.view.Menu
    public void close() {
        m804oBRSAaY(true);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i2);
            if (menuItemImpl.getItemId() == i) {
                return menuItemImpl;
            }
            if (menuItemImpl.hasSubMenu() && (menuItemFindItem = menuItemImpl.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return (MenuItem) this.f823jtfZsNJMlC.get(i);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f817EcrQTnpuWeUz) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (((MenuItemImpl) this.f823jtfZsNJMlC.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m764EcrQTnpuWeU(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m791YbLdHgw(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl menuItemImplM764EcrQTnpuWeU = m764EcrQTnpuWeU(i, keyEvent);
        boolean zM791YbLdHgw = menuItemImplM764EcrQTnpuWeU != null ? m791YbLdHgw(menuItemImplM764EcrQTnpuWeU, i2) : false;
        if ((i2 & 2) != 0) {
            m804oBRSAaY(true);
        }
        return zM791YbLdHgw;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iM758DjtfZs = m758DjtfZs(i);
        if (iM758DjtfZs >= 0) {
            int size = this.f823jtfZsNJMlC.size() - iM758DjtfZs;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || ((MenuItemImpl) this.f823jtfZsNJMlC.get(iM758DjtfZs)).getGroupId() != i) {
                    break;
                }
                m763xb13f1487(iM758DjtfZs, false);
                i2 = i3;
            }
            m780OXoBRSAa(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m763xb13f1487(m782RSAaYbLdHgwGP(i), true);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f823jtfZsNJMlC.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i2);
            if (menuItemImpl.getGroupId() == i) {
                menuItemImpl.m825ixm(z2);
                menuItemImpl.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f829hKqkFVOX = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f823jtfZsNJMlC.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i2);
            if (menuItemImpl.getGroupId() == i) {
                menuItemImpl.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f823jtfZsNJMlC.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i2);
            if (menuItemImpl.getGroupId() == i && menuItemImpl.m838hKqkFVOX(z)) {
                z2 = true;
            }
        }
        if (z2) {
            m780OXoBRSAa(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f816ixm = z;
        m780OXoBRSAa(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f823jtfZsNJMlC.size();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m756EcrQTnpuWeUzy(MenuPresenter menuPresenter) {
        m788ixm(menuPresenter, this.f819zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public MenuBuilder m757vIEcrQTnpuWeU(View view) {
        m770LdHgwGPDjtfZ(0, null, 0, null, view);
        return this;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m758DjtfZs(int i) {
        return m784qkFVOXoB(i, 0);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m759lCixm() {
        return !this.f827zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m760RSAaYb() {
        Callback callback = this.f828oBRSAaY;
        if (callback != null) {
            callback.mo355EcrQTnpuWeUzy(this);
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m761(boolean z) {
        this.f817EcrQTnpuWeUz = z;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m762fZsNJMl(SubMenuBuilder subMenuBuilder, MenuPresenter menuPresenter) {
        if (this.f811sNJMlCixm.isEmpty()) {
            return false;
        }
        boolean zMo698fZsNJMl = menuPresenter != null ? menuPresenter.mo698fZsNJMl(subMenuBuilder) : false;
        for (WeakReference weakReference : this.f811sNJMlCixm) {
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null) {
                this.f811sNJMlCixm.remove(weakReference);
            } else if (!zMo698fZsNJMl) {
                zMo698fZsNJMl = menuPresenter2.mo698fZsNJMl(subMenuBuilder);
            }
        }
        return zMo698fZsNJMl;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m763xb13f1487(int i, boolean z) {
        if (i < 0 || i >= this.f823jtfZsNJMlC.size()) {
            return;
        }
        this.f823jtfZsNJMlC.remove(i);
        if (z) {
            m780OXoBRSAa(true);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public MenuItemImpl m764EcrQTnpuWeU(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f824xm;
        arrayList.clear();
        m803zyhKqkFVOX(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemImpl) arrayList.get(0);
        }
        boolean zMo768EcrQTnpuWeU = mo768EcrQTnpuWeU();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) arrayList.get(i2);
            char alphabeticShortcut = zMo768EcrQTnpuWeU ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo768EcrQTnpuWeU && alphabeticShortcut == '\b' && i == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean m765OXoBRS(MenuItem menuItem, MenuPresenter menuPresenter, int i) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        boolean zM829YbLdHgwGPDjtfZsN = menuItemImpl.m829YbLdHgwGPDjtfZsN();
        ActionProvider actionProviderMo679EcrQTnpuWeUzy = menuItemImpl.mo679EcrQTnpuWeUzy();
        boolean z = actionProviderMo679EcrQTnpuWeUzy != null && actionProviderMo679EcrQTnpuWeUzy.mo845zyhKqkFVOX();
        if (menuItemImpl.m815fZsNJMl()) {
            boolean zExpandActionView = menuItemImpl.expandActionView() | zM829YbLdHgwGPDjtfZsN;
            if (zExpandActionView) {
                m804oBRSAaY(true);
            }
            return zExpandActionView;
        }
        if (!menuItemImpl.hasSubMenu() && !z) {
            if ((i & 1) == 0) {
                m804oBRSAaY(true);
            }
            return zM829YbLdHgwGPDjtfZsN;
        }
        if ((i & 4) == 0) {
            m804oBRSAaY(false);
        }
        if (!menuItemImpl.hasSubMenu()) {
            menuItemImpl.m831AaYbLdHgwGPDjtfZ(new SubMenuBuilder(m773lCixm(), this, menuItemImpl));
        }
        SubMenuBuilder subMenuBuilder = (SubMenuBuilder) menuItemImpl.getSubMenu();
        if (z) {
            actionProviderMo679EcrQTnpuWeUzy.mo846jtfZsNJMlC(subMenuBuilder);
        }
        boolean zM762fZsNJMl = m762fZsNJMl(subMenuBuilder, menuPresenter) | zM829YbLdHgwGPDjtfZsN;
        if (!zM762fZsNJMl) {
            m804oBRSAaY(true);
        }
        return zM762fZsNJMl;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m766lCixm(boolean z) {
        if (this.f811sNJMlCixm.isEmpty()) {
            return;
        }
        m775SAaYbLdH();
        for (WeakReference weakReference : this.f811sNJMlCixm) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f811sNJMlCixm.remove(weakReference);
            } else {
                menuPresenter.mo703ixm(z);
            }
        }
        m796MlCixm();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m767zyhKq(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m767zyhKq(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo787ixm(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean mo768EcrQTnpuWeU() {
        return this.f816ixm;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m769VOXoBRSAa() {
        return this.f815ixm;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m770LdHgwGPDjtfZ(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resourcesM795LdHgwGPDjtfZsNJM = m795LdHgwGPDjtfZsNJM();
        if (view != null) {
            this.f808EcrQTnpuWeU = view;
            this.f821zyhKq = null;
            this.f813RSAaYbLdHgwGP = null;
        } else {
            if (i > 0) {
                this.f821zyhKq = resourcesM795LdHgwGPDjtfZsNJM.getText(i);
            } else if (charSequence != null) {
                this.f821zyhKq = charSequence;
            }
            if (i2 > 0) {
                this.f813RSAaYbLdHgwGP = ContextCompat.m4036oBRSAaY(m773lCixm(), i2);
            } else if (drawable != null) {
                this.f813RSAaYbLdHgwGP = drawable;
            }
            this.f808EcrQTnpuWeU = null;
        }
        m780OXoBRSAa(false);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m771XoBRSAaYbLdHgw(MenuItemImpl menuItemImpl) {
        this.f820YbLdHgwGPDjtfZsN = true;
        m780OXoBRSAa(true);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ArrayList m772zyhKqkFVO() {
        if (!this.f818puWeUzyhK) {
            return this.f825qkFVOXoBRSAaY;
        }
        this.f825qkFVOXoBRSAaY.clear();
        int size = this.f823jtfZsNJMlC.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i);
            if (menuItemImpl.isVisible()) {
                this.f825qkFVOXoBRSAaY.add(menuItemImpl);
            }
        }
        this.f818puWeUzyhK = false;
        this.f820YbLdHgwGPDjtfZsN = true;
        return this.f825qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Context m773lCixm() {
        return this.f819zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m774eUzyhK(MenuItemImpl menuItemImpl) {
        this.f818puWeUzyhK = true;
        m780OXoBRSAa(true);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m775SAaYbLdH() {
        if (this.f827zyhKqkFVOX) {
            return;
        }
        this.f827zyhKqkFVOX = true;
        this.f826OXoBRSAaYbL = false;
        this.f812DjtfZsNJMl = false;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean mo776ZsNJMlCixm() {
        return this.f829hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Drawable m777sNJMlCixm() {
        return this.f813RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public ArrayList m778DjtfZsNJMl() {
        m802OXoBRSAaYbL();
        return this.f809lCixm;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m779x6428a58a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f823jtfZsNJMlC.size();
        m775SAaYbLdH();
        for (int i = 0; i < size; i++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i);
            if (menuItemImpl.getGroupId() == groupId && menuItemImpl.m824qkFVOXoB() && menuItemImpl.isCheckable()) {
                menuItemImpl.m822DjtfZsNJMl(menuItemImpl == menuItem);
            }
        }
        m796MlCixm();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m780OXoBRSAa(boolean z) {
        if (this.f827zyhKqkFVOX) {
            this.f826OXoBRSAaYbL = true;
            if (z) {
                this.f812DjtfZsNJMl = true;
                return;
            }
            return;
        }
        if (z) {
            this.f818puWeUzyhK = true;
            this.f820YbLdHgwGPDjtfZsN = true;
        }
        m766lCixm(z);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void mo781YbLdHgwGPDjtfZsN(Callback callback) {
        this.f828oBRSAaY = callback;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int m782RSAaYbLdHgwGP(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((MenuItemImpl) this.f823jtfZsNJMlC.get(i2)).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m783Cixm(boolean z) {
        boolean z2;
        if (z) {
            z2 = this.f804EcrQTnpuWeUzy.getConfiguration().keyboard != 1 && ViewConfigurationCompat.m5118DjtfZs(ViewConfiguration.get(this.f819zyhKqkFVOX), this.f819zyhKqkFVOX);
        }
        this.f806RSAaYb = z2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m784qkFVOXoB(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (((MenuItemImpl) this.f823jtfZsNJMlC.get(i2)).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m785sNJMlCixm(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo787ixm());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m785sNJMlCixm(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean mo786Cixm() {
        return this.f806RSAaYb;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public String mo787ixm() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m788ixm(MenuPresenter menuPresenter, Context context) {
        this.f811sNJMlCixm.add(new WeakReference(menuPresenter));
        menuPresenter.mo704puWeUzyhK(context, this);
        this.f820YbLdHgwGPDjtfZsN = true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ArrayList m789EcrQTnpuWeUz() {
        m802OXoBRSAaYbL();
        return this.f807fZsNJMl;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public MenuBuilder m790YbLdHgwG(CharSequence charSequence) {
        m770LdHgwGPDjtfZ(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean m791YbLdHgw(MenuItem menuItem, int i) {
        return m765OXoBRS(menuItem, null, i);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean mo792puWeUzyhK(MenuBuilder menuBuilder, MenuItem menuItem) {
        Callback callback = this.f828oBRSAaY;
        return callback != null && callback.mo396zyhKqkFVOX(menuBuilder, menuItem);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public MenuItem m793zyhKqkFVOX(int i, int i2, int i3, CharSequence charSequence) {
        int iM754RSAaY = m754RSAaY(i3);
        MenuItemImpl menuItemImplM801qkFVOXoBRSAaY = m801qkFVOXoBRSAaY(i, i2, i3, iM754RSAaY, charSequence, this.f805DjtfZs);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f814qkFVOXoB;
        if (contextMenuInfo != null) {
            menuItemImplM801qkFVOXoBRSAaY.m833xm(contextMenuInfo);
        }
        ArrayList arrayList = this.f823jtfZsNJMlC;
        arrayList.add(m755zyhKq(arrayList, iM754RSAaY), menuItemImplM801qkFVOXoBRSAaY);
        m780OXoBRSAa(true);
        return menuItemImplM801qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo794YbLdHgwGPDjtfZsN(MenuItemImpl menuItemImpl) {
        boolean zMo707jtfZsNJMlC = false;
        if (this.f811sNJMlCixm.isEmpty()) {
            return false;
        }
        m775SAaYbLdH();
        for (WeakReference weakReference : this.f811sNJMlCixm) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter != null) {
                zMo707jtfZsNJMlC = menuPresenter.mo707jtfZsNJMlC(this, menuItemImpl);
                if (zMo707jtfZsNJMlC) {
                    break;
                }
            } else {
                this.f811sNJMlCixm.remove(weakReference);
            }
        }
        m796MlCixm();
        if (zMo707jtfZsNJMlC) {
            this.f822AaYbLdHgwGPDjtfZ = menuItemImpl;
        }
        return zMo707jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Resources m795LdHgwGPDjtfZsNJM() {
        return this.f804EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m796MlCixm() {
        this.f827zyhKqkFVOX = false;
        if (this.f826OXoBRSAaYbL) {
            this.f826OXoBRSAaYbL = false;
            m780OXoBRSAa(this.f812DjtfZsNJMl);
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public MenuBuilder m797ixm(int i) {
        m770LdHgwGPDjtfZ(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public CharSequence m798AaYbLdHgwGPDjtfZ() {
        return this.f821zyhKq;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean mo799jtfZsNJMlC(MenuItemImpl menuItemImpl) {
        boolean zMo711oBRSAaY = false;
        if (!this.f811sNJMlCixm.isEmpty() && this.f822AaYbLdHgwGPDjtfZ == menuItemImpl) {
            m775SAaYbLdH();
            for (WeakReference weakReference : this.f811sNJMlCixm) {
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter != null) {
                    zMo711oBRSAaY = menuPresenter.mo711oBRSAaY(this, menuItemImpl);
                    if (zMo711oBRSAaY) {
                        break;
                    }
                } else {
                    this.f811sNJMlCixm.remove(weakReference);
                }
            }
            m796MlCixm();
            if (zMo711oBRSAaY) {
                this.f822AaYbLdHgwGPDjtfZ = null;
            }
        }
        return zMo711oBRSAaY;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public MenuItemImpl m800xm() {
        return this.f822AaYbLdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final MenuItemImpl m801qkFVOXoBRSAaY(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new MenuItemImpl(this, i, i2, i3, i4, charSequence, i5);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m802OXoBRSAaYbL() {
        ArrayList arrayListM772zyhKqkFVO = m772zyhKqkFVO();
        if (this.f820YbLdHgwGPDjtfZsN) {
            boolean zMo697RSAaYb = false;
            for (WeakReference weakReference : this.f811sNJMlCixm) {
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter == null) {
                    this.f811sNJMlCixm.remove(weakReference);
                } else {
                    zMo697RSAaYb |= menuPresenter.mo697RSAaYb();
                }
            }
            if (zMo697RSAaYb) {
                this.f809lCixm.clear();
                this.f807fZsNJMl.clear();
                int size = arrayListM772zyhKqkFVO.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl menuItemImpl = (MenuItemImpl) arrayListM772zyhKqkFVO.get(i);
                    if (menuItemImpl.m814DjtfZs()) {
                        this.f809lCixm.add(menuItemImpl);
                    } else {
                        this.f807fZsNJMl.add(menuItemImpl);
                    }
                }
            } else {
                this.f809lCixm.clear();
                this.f807fZsNJMl.clear();
                this.f807fZsNJMl.addAll(m772zyhKqkFVO());
            }
            this.f820YbLdHgwGPDjtfZsN = false;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m803zyhKqkFVOX(List list, int i, KeyEvent keyEvent) {
        boolean zMo768EcrQTnpuWeU = mo768EcrQTnpuWeU();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f823jtfZsNJMlC.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemImpl menuItemImpl = (MenuItemImpl) this.f823jtfZsNJMlC.get(i2);
                if (menuItemImpl.hasSubMenu()) {
                    ((MenuBuilder) menuItemImpl.getSubMenu()).m803zyhKqkFVOX(list, i, keyEvent);
                }
                char alphabeticShortcut = zMo768EcrQTnpuWeU ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo768EcrQTnpuWeU ? menuItemImpl.getAlphabeticModifiers() : menuItemImpl.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo768EcrQTnpuWeU && alphabeticShortcut == '\b' && i == 67)) && menuItemImpl.isEnabled()) {
                        list.add(menuItemImpl);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m804oBRSAaY(boolean z) {
        if (this.f810lCixm) {
            return;
        }
        this.f810lCixm = true;
        for (WeakReference weakReference : this.f811sNJMlCixm) {
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f811sNJMlCixm.remove(weakReference);
            } else {
                menuPresenter.mo695EcrQTnpuWeUzy(this, z);
            }
        }
        this.f810lCixm = false;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m805VOXoBRSAaYb(MenuPresenter menuPresenter) {
        for (WeakReference weakReference : this.f811sNJMlCixm) {
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                this.f811sNJMlCixm.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public MenuBuilder m806Cixm(int i) {
        this.f805DjtfZs = i;
        return this;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public MenuBuilder mo807jtfZsNJMlC() {
        return this;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public MenuBuilder m808Cixm(Drawable drawable) {
        m770LdHgwGPDjtfZ(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public MenuBuilder m809tfZsNJMlCixm(int i) {
        m770LdHgwGPDjtfZ(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public View m810hKqkFVOX() {
        return this.f808EcrQTnpuWeU;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m793zyhKqkFVOX(0, 0, 0, this.f804EcrQTnpuWeUzy.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f804EcrQTnpuWeUzy.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m793zyhKqkFVOX(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) m793zyhKqkFVOX(i, i2, i3, charSequence);
        SubMenuBuilder subMenuBuilder = new SubMenuBuilder(this.f819zyhKqkFVOX, this, menuItemImpl);
        menuItemImpl.m831AaYbLdHgwGPDjtfZ(subMenuBuilder);
        return subMenuBuilder;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m793zyhKqkFVOX(i, i2, i3, this.f804EcrQTnpuWeUzy.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f804EcrQTnpuWeUzy.getString(i4));
    }
}
