package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ToolbarActionBar extends ActionBar {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Window.Callback f456EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f457RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f458ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DecorToolbar f459zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ArrayList f460jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Runnable f461qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f462oBRSAaY;

    /* JADX INFO: renamed from: androidx.appcompat.app.ToolbarActionBar$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ ToolbarActionBar f463hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            this.f463hKqkFVOX.m507sNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ToolbarActionBar$2, reason: invalid class name */
    public class AnonymousClass2 implements Toolbar.OnMenuItemClickListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ToolbarActionBar f464zyhKqkFVOX;

        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f464zyhKqkFVOX.f456EcrQTnpuWeUzy.onMenuItemSelected(0, menuItem);
        }
    }

    public final class ActionMenuPresenterCallback implements MenuPresenter.Callback {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f466hKqkFVOX;

        public ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo430EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
            if (this.f466hKqkFVOX) {
                return;
            }
            this.f466hKqkFVOX = true;
            ToolbarActionBar.this.f459zyhKqkFVOX.mo1246puWeUzyhK();
            ToolbarActionBar.this.f456EcrQTnpuWeUzy.onPanelClosed(108, menuBuilder);
            this.f466hKqkFVOX = false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo431ixm(MenuBuilder menuBuilder) {
            ToolbarActionBar.this.f456EcrQTnpuWeUzy.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    public final class MenuBuilderCallback implements MenuBuilder.Callback {
        public MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder) {
            if (ToolbarActionBar.this.f459zyhKqkFVOX.mo1233EcrQTnpuWeUzy()) {
                ToolbarActionBar.this.f456EcrQTnpuWeUzy.onPanelClosed(108, menuBuilder);
            } else if (ToolbarActionBar.this.f456EcrQTnpuWeUzy.onPreparePanel(0, null, menuBuilder)) {
                ToolbarActionBar.this.f456EcrQTnpuWeUzy.onMenuOpened(108, menuBuilder);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem) {
            return false;
        }
    }

    public class ToolbarMenuCallback implements AppCompatDelegateImpl.ActionBarMenuCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ToolbarActionBar f468zyhKqkFVOX;

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(this.f468zyhKqkFVOX.f459zyhKqkFVOX.getContext());
            }
            return null;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo429zyhKqkFVOX(int i) {
            if (i != 0) {
                return false;
            }
            ToolbarActionBar toolbarActionBar = this.f468zyhKqkFVOX;
            if (toolbarActionBar.f458ixm) {
                return false;
            }
            toolbarActionBar.f459zyhKqkFVOX.mo1245ixm();
            this.f468zyhKqkFVOX.f458ixm = true;
            return false;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo218DjtfZs(Configuration configuration) {
        super.mo218DjtfZs(configuration);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public Context mo219fZsNJMl() {
        return this.f459zyhKqkFVOX.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public boolean mo220EcrQTnpuWeU() {
        return this.f459zyhKqkFVOX.mo1252qkFVOXoBRSAaY();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo221lCixm() {
        return this.f459zyhKqkFVOX.mo1241DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m507sNJMlCixm() {
        Menu menuM508xm = m508xm();
        MenuBuilder menuBuilder = menuM508xm instanceof MenuBuilder ? (MenuBuilder) menuM508xm : null;
        if (menuBuilder != null) {
            menuBuilder.m775SAaYbLdH();
        }
        try {
            menuM508xm.clear();
            if (!this.f456EcrQTnpuWeUzy.onCreatePanelMenu(0, menuM508xm) || !this.f456EcrQTnpuWeUzy.onPreparePanel(0, null, menuM508xm)) {
                menuM508xm.clear();
            }
        } finally {
            if (menuBuilder != null) {
                menuBuilder.m796MlCixm();
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo223DjtfZsNJMl(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public boolean mo224RSAaYbLdHgwGP(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo220EcrQTnpuWeU();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo225qkFVOXoB() {
        this.f459zyhKqkFVOX.mo1254zyhKqkFVOX().removeCallbacks(this.f461qkFVOXoBRSAaY);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo226ixm(CharSequence charSequence) {
        this.f459zyhKqkFVOX.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo227puWeUzyhK(boolean z) {
        if (z == this.f462oBRSAaY) {
            return;
        }
        this.f462oBRSAaY = z;
        int size = this.f460jtfZsNJMlC.size();
        for (int i = 0; i < size; i++) {
            ((ActionBar.OnMenuVisibilityListener) this.f460jtfZsNJMlC.get(i)).onMenuVisibilityChanged(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo228YbLdHgwGPDjtfZsN() {
        this.f459zyhKqkFVOX.mo1254zyhKqkFVOX().removeCallbacks(this.f461qkFVOXoBRSAaY);
        ViewCompat.m4928vIEcrQTnpuWeU(this.f459zyhKqkFVOX.mo1254zyhKqkFVOX(), this.f461qkFVOXoBRSAaY);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public boolean mo229zyhKq(int i, KeyEvent keyEvent) {
        Menu menuM508xm = m508xm();
        if (menuM508xm == null) {
            return false;
        }
        menuM508xm.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM508xm.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo230jtfZsNJMlC() {
        return this.f459zyhKqkFVOX.mo1250jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Menu m508xm() {
        if (!this.f457RSAaYb) {
            this.f459zyhKqkFVOX.mo1237EcrQTnpuWeU(new ActionMenuPresenterCallback(), new MenuBuilderCallback());
            this.f457RSAaYb = true;
        }
        return this.f459zyhKqkFVOX.mo1234DjtfZs();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo231qkFVOXoBRSAaY() {
        if (!this.f459zyhKqkFVOX.mo1236fZsNJMl()) {
            return false;
        }
        this.f459zyhKqkFVOX.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo232OXoBRSAaYbL(int i) {
        this.f459zyhKqkFVOX.mo1244ixm(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo233zyhKqkFVOX(boolean z) {
    }
}
