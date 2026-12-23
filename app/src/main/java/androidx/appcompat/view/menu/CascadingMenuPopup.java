package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class CascadingMenuPopup extends MenuPopup implements MenuPresenter, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final int f729YbLdHgwG = R.layout.abc_cascading_menu_item_layout;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public View f732OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f733zyhKq;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f735VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f736LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f737RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Handler f739zyhKqkFVO;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f742x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f744YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f745sNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f747EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public View f748YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f749LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public MenuPresenter.Callback f750ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f751VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean f753jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public ViewTreeObserver f754Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f755tfZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final List f730lCixm = new ArrayList();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final List f741ZsNJMlCixm = new ArrayList();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final ViewTreeObserver.OnGlobalLayoutListener f734EcrQTnpuWeU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!CascadingMenuPopup.this.mo727zyhKqkFVOX() || CascadingMenuPopup.this.f741ZsNJMlCixm.size() <= 0 || ((CascadingMenuInfo) CascadingMenuPopup.this.f741ZsNJMlCixm.get(0)).f765zyhKqkFVOX.m1325VOXoBRSAa()) {
                return;
            }
            View view = CascadingMenuPopup.this.f732OXoBRS;
            if (view == null || !view.isShown()) {
                CascadingMenuPopup.this.dismiss();
                return;
            }
            Iterator it = CascadingMenuPopup.this.f741ZsNJMlCixm.iterator();
            while (it.hasNext()) {
                ((CascadingMenuInfo) it.next()).f765zyhKqkFVOX.show();
            }
        }
    };

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final View.OnAttachStateChangeListener f746Cixm = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f754Cixm;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f754Cixm = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.f754Cixm.removeGlobalOnLayoutListener(cascadingMenuPopup.f734EcrQTnpuWeU);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final MenuItemHoverListener f738XoBRSAaYbLdHgw = new MenuItemHoverListener() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3
        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo735ixm(final MenuBuilder menuBuilder, final MenuItem menuItem) {
            CascadingMenuPopup.this.f739zyhKqkFVO.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.f741ZsNJMlCixm.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (menuBuilder == ((CascadingMenuInfo) CascadingMenuPopup.this.f741ZsNJMlCixm.get(i)).f763EcrQTnpuWeUzy) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            final CascadingMenuInfo cascadingMenuInfo = i2 < CascadingMenuPopup.this.f741ZsNJMlCixm.size() ? (CascadingMenuInfo) CascadingMenuPopup.this.f741ZsNJMlCixm.get(i2) : null;
            CascadingMenuPopup.this.f739zyhKqkFVO.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.CascadingMenuPopup.3.1
                @Override // java.lang.Runnable
                public void run() {
                    CascadingMenuInfo cascadingMenuInfo2 = cascadingMenuInfo;
                    if (cascadingMenuInfo2 != null) {
                        CascadingMenuPopup.this.f755tfZsNJMlCixm = true;
                        cascadingMenuInfo2.f763EcrQTnpuWeUzy.m804oBRSAaY(false);
                        CascadingMenuPopup.this.f755tfZsNJMlCixm = false;
                    }
                    if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                        menuBuilder.m791YbLdHgw(menuItem, 4);
                    }
                }
            }, menuBuilder, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.MenuItemHoverListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo736jtfZsNJMlC(MenuBuilder menuBuilder, MenuItem menuItem) {
            CascadingMenuPopup.this.f739zyhKqkFVO.removeCallbacksAndMessages(menuBuilder);
        }
    };

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f740eUzyhK = 0;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f743OXoBRSAa = 0;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f752Cixm = false;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f731xb13f1487 = m729LdHgwGPDjtfZsNJM();

    public static class CascadingMenuInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MenuBuilder f763EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f764ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MenuPopupWindow f765zyhKqkFVOX;

        public CascadingMenuInfo(MenuPopupWindow menuPopupWindow, MenuBuilder menuBuilder, int i) {
            this.f765zyhKqkFVOX = menuPopupWindow;
            this.f763EcrQTnpuWeUzy = menuBuilder;
            this.f764ixm = i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ListView m737zyhKqkFVOX() {
            return this.f765zyhKqkFVOX.mo718lCixm();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        this.f747EcrQTnpuWeUz = context;
        this.f748YbLdHgw = view;
        this.f737RSAaY = i;
        this.f749LdHgwGPDjtfZsNJM = i2;
        this.f753jtfZsNJMlC = z;
        Resources resources = context.getResources();
        this.f735VOXoBRSAa = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f739zyhKqkFVO = new Handler();
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        int size = this.f741ZsNJMlCixm.size();
        if (size > 0) {
            CascadingMenuInfo[] cascadingMenuInfoArr = (CascadingMenuInfo[]) this.f741ZsNJMlCixm.toArray(new CascadingMenuInfo[size]);
            for (int i = size - 1; i >= 0; i--) {
                CascadingMenuInfo cascadingMenuInfo = cascadingMenuInfoArr[i];
                if (cascadingMenuInfo.f765zyhKqkFVOX.mo727zyhKqkFVOX()) {
                    cascadingMenuInfo.f765zyhKqkFVOX.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        CascadingMenuInfo cascadingMenuInfo;
        int size = this.f741ZsNJMlCixm.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cascadingMenuInfo = null;
                break;
            }
            cascadingMenuInfo = (CascadingMenuInfo) this.f741ZsNJMlCixm.get(i);
            if (!cascadingMenuInfo.f765zyhKqkFVOX.mo727zyhKqkFVOX()) {
                break;
            } else {
                i++;
            }
        }
        if (cascadingMenuInfo != null) {
            cascadingMenuInfo.f763EcrQTnpuWeUzy.m804oBRSAaY(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        if (mo727zyhKqkFVOX()) {
            return;
        }
        Iterator it = this.f730lCixm.iterator();
        while (it.hasNext()) {
            m721zyhKqkFVO((MenuBuilder) it.next());
        }
        this.f730lCixm.clear();
        View view = this.f748YbLdHgw;
        this.f732OXoBRS = view;
        if (view != null) {
            boolean z = this.f754Cixm == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f754Cixm = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f734EcrQTnpuWeU);
            }
            this.f732OXoBRS.addOnAttachStateChangeListener(this.f746Cixm);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo695EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        int iM726EcrQTnpuWeUz = m726EcrQTnpuWeUz(menuBuilder);
        if (iM726EcrQTnpuWeUz < 0) {
            return;
        }
        int i = iM726EcrQTnpuWeUz + 1;
        if (i < this.f741ZsNJMlCixm.size()) {
            ((CascadingMenuInfo) this.f741ZsNJMlCixm.get(i)).f763EcrQTnpuWeUzy.m804oBRSAaY(false);
        }
        CascadingMenuInfo cascadingMenuInfo = (CascadingMenuInfo) this.f741ZsNJMlCixm.remove(iM726EcrQTnpuWeUz);
        cascadingMenuInfo.f763EcrQTnpuWeUzy.m805VOXoBRSAaYb(this);
        if (this.f755tfZsNJMlCixm) {
            cascadingMenuInfo.f765zyhKqkFVOX.m1357YbLdHgwGPDjtfZsN(null);
            cascadingMenuInfo.f765zyhKqkFVOX.m1349jtfZsNJMlC(0);
        }
        cascadingMenuInfo.f765zyhKqkFVOX.dismiss();
        int size = this.f741ZsNJMlCixm.size();
        if (size > 0) {
            this.f731xb13f1487 = ((CascadingMenuInfo) this.f741ZsNJMlCixm.get(size - 1)).f764ixm;
        } else {
            this.f731xb13f1487 = m729LdHgwGPDjtfZsNJM();
        }
        if (size != 0) {
            if (z) {
                ((CascadingMenuInfo) this.f741ZsNJMlCixm.get(0)).f763EcrQTnpuWeUzy.m804oBRSAaY(false);
                return;
            }
            return;
        }
        dismiss();
        MenuPresenter.Callback callback = this.f750ixm;
        if (callback != null) {
            callback.mo430EcrQTnpuWeUzy(menuBuilder, true);
        }
        ViewTreeObserver viewTreeObserver = this.f754Cixm;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f754Cixm.removeGlobalOnLayoutListener(this.f734EcrQTnpuWeU);
            }
            this.f754Cixm = null;
        }
        this.f732OXoBRS.removeOnAttachStateChangeListener(this.f746Cixm);
        this.f736LdHgwGPDjtfZ.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean mo717DjtfZs() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo697RSAaYb() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo698fZsNJMl(SubMenuBuilder subMenuBuilder) {
        for (CascadingMenuInfo cascadingMenuInfo : this.f741ZsNJMlCixm) {
            if (subMenuBuilder == cascadingMenuInfo.f763EcrQTnpuWeUzy) {
                cascadingMenuInfo.m737zyhKqkFVOX().requestFocus();
                return true;
            }
        }
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        mo728YbLdHgwGPDjtfZsN(subMenuBuilder);
        MenuPresenter.Callback callback = this.f750ixm;
        if (callback != null) {
            callback.mo431ixm(subMenuBuilder);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ListView mo718lCixm() {
        if (this.f741ZsNJMlCixm.isEmpty()) {
            return null;
        }
        List list = this.f741ZsNJMlCixm;
        return ((CascadingMenuInfo) list.get(list.size() - 1)).m737zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final MenuItem m719VOXoBRSAa(MenuBuilder menuBuilder, MenuBuilder menuBuilder2) {
        int size = menuBuilder.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menuBuilder.getItem(i);
            if (item.hasSubMenu() && menuBuilder2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final View m720RSAaY(CascadingMenuInfo cascadingMenuInfo, MenuBuilder menuBuilder) {
        MenuAdapter menuAdapter;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM719VOXoBRSAa = m719VOXoBRSAa(cascadingMenuInfo.f763EcrQTnpuWeUzy, menuBuilder);
        if (menuItemM719VOXoBRSAa == null) {
            return null;
        }
        ListView listViewM737zyhKqkFVOX = cascadingMenuInfo.m737zyhKqkFVOX();
        ListAdapter adapter = listViewM737zyhKqkFVOX.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            menuAdapter = (MenuAdapter) adapter;
            headersCount = 0;
        }
        int count = menuAdapter.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemM719VOXoBRSAa == menuAdapter.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewM737zyhKqkFVOX.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM737zyhKqkFVOX.getChildCount()) {
            return listViewM737zyhKqkFVOX.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m721zyhKqkFVO(MenuBuilder menuBuilder) {
        CascadingMenuInfo cascadingMenuInfo;
        View viewM720RSAaY;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f747EcrQTnpuWeUz);
        MenuAdapter menuAdapter = new MenuAdapter(menuBuilder, layoutInflaterFrom, this.f753jtfZsNJMlC, f729YbLdHgwG);
        if (!mo727zyhKqkFVOX() && this.f752Cixm) {
            menuAdapter.m751RSAaYb(true);
        } else if (mo727zyhKqkFVOX()) {
            menuAdapter.m751RSAaYb(MenuPopup.m850sNJMlCixm(menuBuilder));
        }
        int iM851zyhKq = MenuPopup.m851zyhKq(menuAdapter, null, this.f747EcrQTnpuWeUz, this.f735VOXoBRSAa);
        MenuPopupWindow menuPopupWindowM734hKqkFVOX = m734hKqkFVOX();
        menuPopupWindowM734hKqkFVOX.mo1114RSAaYbLdHgwGP(menuAdapter);
        menuPopupWindowM734hKqkFVOX.m1328zyhKqkFVO(iM851zyhKq);
        menuPopupWindowM734hKqkFVOX.m1318lCixm(this.f743OXoBRSAa);
        if (this.f741ZsNJMlCixm.size() > 0) {
            List list = this.f741ZsNJMlCixm;
            cascadingMenuInfo = (CascadingMenuInfo) list.get(list.size() - 1);
            viewM720RSAaY = m720RSAaY(cascadingMenuInfo, menuBuilder);
        } else {
            cascadingMenuInfo = null;
            viewM720RSAaY = null;
        }
        if (viewM720RSAaY != null) {
            menuPopupWindowM734hKqkFVOX.m1356x6428a58a(false);
            menuPopupWindowM734hKqkFVOX.m1355zyhKq(null);
            int iM733jtfZsNJMlC = m733jtfZsNJMlC(iM851zyhKq);
            boolean z = iM733jtfZsNJMlC == 1;
            this.f731xb13f1487 = iM733jtfZsNJMlC;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindowM734hKqkFVOX.m1341LdHgwGPDjtfZsNJM(viewM720RSAaY);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f748YbLdHgw.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM720RSAaY.getLocationOnScreen(iArr2);
                if ((this.f743OXoBRSAa & 7) == 5) {
                    iArr[0] = iArr[0] + this.f748YbLdHgw.getWidth();
                    iArr2[0] = iArr2[0] + viewM720RSAaY.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.f743OXoBRSAa & 5) == 5) {
                if (z) {
                    i3 = i + iM851zyhKq;
                } else {
                    iM851zyhKq = viewM720RSAaY.getWidth();
                    i3 = i - iM851zyhKq;
                }
            } else if (z) {
                iM851zyhKq = viewM720RSAaY.getWidth();
                i3 = i + iM851zyhKq;
            } else {
                i3 = i - iM851zyhKq;
            }
            menuPopupWindowM734hKqkFVOX.m1319RSAaYb(i3);
            menuPopupWindowM734hKqkFVOX.m1339YbLdHgw(true);
            menuPopupWindowM734hKqkFVOX.m1340YbLdHgwGPDjtfZsN(i2);
        } else {
            if (this.f751VOXoBRSAaYb) {
                menuPopupWindowM734hKqkFVOX.m1319RSAaYb(this.f733zyhKq);
            }
            if (this.f745sNJMlCixm) {
                menuPopupWindowM734hKqkFVOX.m1340YbLdHgwGPDjtfZsN(this.f744YbLdHgwGPDjtfZsN);
            }
            menuPopupWindowM734hKqkFVOX.m1331ZsNJMlCixm(m854qkFVOXoB());
        }
        this.f741ZsNJMlCixm.add(new CascadingMenuInfo(menuPopupWindowM734hKqkFVOX, menuBuilder, this.f731xb13f1487));
        menuPopupWindowM734hKqkFVOX.show();
        ListView listViewMo718lCixm = menuPopupWindowM734hKqkFVOX.mo718lCixm();
        listViewMo718lCixm.setOnKeyListener(this);
        if (cascadingMenuInfo == null && this.f742x6428a58a && menuBuilder.m798AaYbLdHgwGPDjtfZ() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo718lCixm, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuBuilder.m798AaYbLdHgwGPDjtfZ());
            listViewMo718lCixm.addHeaderView(frameLayout, null, false);
            menuPopupWindowM734hKqkFVOX.show();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void mo722lCixm(boolean z) {
        this.f742x6428a58a = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void mo723DjtfZsNJMl(int i) {
        this.f751VOXoBRSAaYb = true;
        this.f733zyhKq = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo724RSAaYbLdHgwGP(View view) {
        if (this.f748YbLdHgw != view) {
            this.f748YbLdHgw = view;
            this.f743OXoBRSAa = GravityCompat.m4834EcrQTnpuWeUzy(this.f740eUzyhK, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void mo725ixm(PopupWindow.OnDismissListener onDismissListener) {
        this.f736LdHgwGPDjtfZ = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo703ixm(boolean z) {
        Iterator it = this.f741ZsNJMlCixm.iterator();
        while (it.hasNext()) {
            MenuPopup.m852AaYbLdHgwGPDjtfZ(((CascadingMenuInfo) it.next()).m737zyhKqkFVOX().getAdapter()).notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m726EcrQTnpuWeUz(MenuBuilder menuBuilder) {
        int size = this.f741ZsNJMlCixm.size();
        for (int i = 0; i < size; i++) {
            if (menuBuilder == ((CascadingMenuInfo) this.f741ZsNJMlCixm.get(i)).f763EcrQTnpuWeUzy) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo727zyhKqkFVOX() {
        return this.f741ZsNJMlCixm.size() > 0 && ((CascadingMenuInfo) this.f741ZsNJMlCixm.get(0)).f765zyhKqkFVOX.mo727zyhKqkFVOX();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo728YbLdHgwGPDjtfZsN(MenuBuilder menuBuilder) {
        menuBuilder.m788ixm(this, this.f747EcrQTnpuWeUz);
        if (mo727zyhKqkFVOX()) {
            m721zyhKqkFVO(menuBuilder);
        } else {
            this.f730lCixm.add(menuBuilder);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int m729LdHgwGPDjtfZsNJM() {
        return this.f748YbLdHgw.getLayoutDirection() == 1 ? 0 : 1;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo730xm(int i) {
        this.f745sNJMlCixm = true;
        this.f744YbLdHgwGPDjtfZsN = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo708qkFVOXoBRSAaY(MenuPresenter.Callback callback) {
        this.f750ixm = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void mo731OXoBRSAaYbL(int i) {
        if (this.f740eUzyhK != i) {
            this.f740eUzyhK = i;
            this.f743OXoBRSAa = GravityCompat.m4834EcrQTnpuWeUzy(i, this.f748YbLdHgw.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo732zyhKqkFVOX(boolean z) {
        this.f752Cixm = z;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int m733jtfZsNJMlC(int i) {
        List list = this.f741ZsNJMlCixm;
        ListView listViewM737zyhKqkFVOX = ((CascadingMenuInfo) list.get(list.size() - 1)).m737zyhKqkFVOX();
        int[] iArr = new int[2];
        listViewM737zyhKqkFVOX.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f732OXoBRS.getWindowVisibleDisplayFrame(rect);
        if (this.f731xb13f1487 == 1) {
            return (iArr[0] + listViewM737zyhKqkFVOX.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MenuPopupWindow m734hKqkFVOX() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f747EcrQTnpuWeUz, null, this.f737RSAaY, this.f749LdHgwGPDjtfZsNJM);
        menuPopupWindow.m1358Cixm(this.f738XoBRSAaYbLdHgw);
        menuPopupWindow.m1330eUzyhK(this);
        menuPopupWindow.m1327XoBRSAaYbLdHgw(this);
        menuPopupWindow.m1341LdHgwGPDjtfZsNJM(this.f748YbLdHgw);
        menuPopupWindow.m1318lCixm(this.f743OXoBRSAa);
        menuPopupWindow.m1336Cixm(true);
        menuPopupWindow.m1324EcrQTnpuWeU(2);
        return menuPopupWindow;
    }
}
