package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public MenuPresenter.Callback f786lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public MenuBuilder f787VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ExpandedMenuView f788RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f789zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public MenuAdapter f790ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public LayoutInflater f791EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f792LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f793jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f794hKqkFVOX;

    public class MenuAdapter extends BaseAdapter {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f796hKqkFVOX = -1;

        public MenuAdapter() {
            m749zyhKqkFVOX();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f787VOXoBRSAa.m789EcrQTnpuWeUz().size() - ListMenuPresenter.this.f792LdHgwGPDjtfZsNJM;
            return this.f796hKqkFVOX < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                ListMenuPresenter listMenuPresenter = ListMenuPresenter.this;
                view = listMenuPresenter.f791EcrQTnpuWeUz.inflate(listMenuPresenter.f789zyhKqkFVO, viewGroup, false);
            }
            ((MenuView.ItemView) view).mo686RSAaYb(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m749zyhKqkFVOX();
            super.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MenuItemImpl getItem(int i) {
            ArrayList arrayListM789EcrQTnpuWeUz = ListMenuPresenter.this.f787VOXoBRSAa.m789EcrQTnpuWeUz();
            int i2 = i + ListMenuPresenter.this.f792LdHgwGPDjtfZsNJM;
            int i3 = this.f796hKqkFVOX;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return (MenuItemImpl) arrayListM789EcrQTnpuWeUz.get(i2);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m749zyhKqkFVOX() {
            MenuItemImpl menuItemImplM800xm = ListMenuPresenter.this.f787VOXoBRSAa.m800xm();
            if (menuItemImplM800xm != null) {
                ArrayList arrayListM789EcrQTnpuWeUz = ListMenuPresenter.this.f787VOXoBRSAa.m789EcrQTnpuWeUz();
                int size = arrayListM789EcrQTnpuWeUz.size();
                for (int i = 0; i < size; i++) {
                    if (((MenuItemImpl) arrayListM789EcrQTnpuWeUz.get(i)) == menuItemImplM800xm) {
                        this.f796hKqkFVOX = i;
                        return;
                    }
                }
            }
            this.f796hKqkFVOX = -1;
        }
    }

    public ListMenuPresenter(Context context, int i) {
        this(i, 0);
        this.f794hKqkFVOX = context;
        this.f791EcrQTnpuWeUz = LayoutInflater.from(context);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f787VOXoBRSAa.m765OXoBRS(this.f790ZsNJMlCixm.getItem(i), this, 0);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo695EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.f786lCixm;
        if (callback != null) {
            callback.mo430EcrQTnpuWeUzy(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo697RSAaYb() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo698fZsNJMl(SubMenuBuilder subMenuBuilder) {
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(subMenuBuilder).m811RSAaYb(null);
        MenuPresenter.Callback callback = this.f786lCixm;
        if (callback == null) {
            return true;
        }
        callback.mo431ixm(subMenuBuilder);
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MenuView m746lCixm(ViewGroup viewGroup) {
        if (this.f788RSAaY == null) {
            this.f788RSAaY = (ExpandedMenuView) this.f791EcrQTnpuWeUz.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f790ZsNJMlCixm == null) {
                this.f790ZsNJMlCixm = new MenuAdapter();
            }
            this.f788RSAaY.setAdapter((ListAdapter) this.f790ZsNJMlCixm);
            this.f788RSAaY.setOnItemClickListener(this);
        }
        return this.f788RSAaY;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo703ixm(boolean z) {
        MenuAdapter menuAdapter = this.f790ZsNJMlCixm;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo704puWeUzyhK(Context context, MenuBuilder menuBuilder) {
        if (this.f793jtfZsNJMlC != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f793jtfZsNJMlC);
            this.f794hKqkFVOX = contextThemeWrapper;
            this.f791EcrQTnpuWeUz = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f794hKqkFVOX != null) {
            this.f794hKqkFVOX = context;
            if (this.f791EcrQTnpuWeUz == null) {
                this.f791EcrQTnpuWeUz = LayoutInflater.from(context);
            }
        }
        this.f787VOXoBRSAa = menuBuilder;
        MenuAdapter menuAdapter = this.f790ZsNJMlCixm;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ListAdapter m747zyhKqkFVOX() {
        if (this.f790ZsNJMlCixm == null) {
            this.f790ZsNJMlCixm = new MenuAdapter();
        }
        return this.f790ZsNJMlCixm;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo707jtfZsNJMlC(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo708qkFVOXoBRSAaY(MenuPresenter.Callback callback) {
        this.f786lCixm = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo711oBRSAaY(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    public ListMenuPresenter(int i, int i2) {
        this.f789zyhKqkFVO = i;
        this.f793jtfZsNJMlC = i2;
    }
}
