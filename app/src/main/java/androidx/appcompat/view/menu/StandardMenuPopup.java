package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: loaded from: classes.dex */
final class StandardMenuPopup extends MenuPopup implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, MenuPresenter, View.OnKeyListener {

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final int f891Cixm = R.layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int f892lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f893xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public ViewTreeObserver f894OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final MenuBuilder f897VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final MenuAdapter f898RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f899XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f900zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public View f901eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final MenuPopupWindow f902ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public View f903OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f904YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f905sNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f907EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public MenuPresenter.Callback f908YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f909LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f910VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f911jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final ViewTreeObserver.OnGlobalLayoutListener f896EcrQTnpuWeU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!StandardMenuPopup.this.mo727zyhKqkFVOX() || StandardMenuPopup.this.f902ZsNJMlCixm.m1325VOXoBRSAa()) {
                return;
            }
            View view = StandardMenuPopup.this.f903OXoBRSAa;
            if (view == null || !view.isShown()) {
                StandardMenuPopup.this.dismiss();
            } else {
                StandardMenuPopup.this.f902ZsNJMlCixm.show();
            }
        }
    };

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final View.OnAttachStateChangeListener f906Cixm = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.StandardMenuPopup.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = StandardMenuPopup.this.f894OXoBRS;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    StandardMenuPopup.this.f894OXoBRS = view.getViewTreeObserver();
                }
                StandardMenuPopup standardMenuPopup = StandardMenuPopup.this;
                standardMenuPopup.f894OXoBRS.removeGlobalOnLayoutListener(standardMenuPopup.f896EcrQTnpuWeU);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f895zyhKq = 0;

    public StandardMenuPopup(Context context, MenuBuilder menuBuilder, View view, int i, int i2, boolean z) {
        this.f907EcrQTnpuWeUz = context;
        this.f897VOXoBRSAa = menuBuilder;
        this.f909LdHgwGPDjtfZsNJM = z;
        this.f898RSAaY = new MenuAdapter(menuBuilder, LayoutInflater.from(context), z, f891Cixm);
        this.f900zyhKqkFVO = i;
        this.f892lCixm = i2;
        Resources resources = context.getResources();
        this.f911jtfZsNJMlC = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f901eUzyhK = view;
        this.f902ZsNJMlCixm = new MenuPopupWindow(context, null, i, i2);
        menuBuilder.m788ixm(this, context);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        if (mo727zyhKqkFVOX()) {
            this.f902ZsNJMlCixm.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f893xb13f1487 = true;
        this.f897VOXoBRSAa.close();
        ViewTreeObserver viewTreeObserver = this.f894OXoBRS;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f894OXoBRS = this.f903OXoBRSAa.getViewTreeObserver();
            }
            this.f894OXoBRS.removeGlobalOnLayoutListener(this.f896EcrQTnpuWeU);
            this.f894OXoBRS = null;
        }
        this.f903OXoBRSAa.removeOnAttachStateChangeListener(this.f906Cixm);
        PopupWindow.OnDismissListener onDismissListener = this.f899XoBRSAaYbLdHgw;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        if (!m869hKqkFVOX()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo695EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        if (menuBuilder != this.f897VOXoBRSAa) {
            return;
        }
        dismiss();
        MenuPresenter.Callback callback = this.f908YbLdHgw;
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
        if (subMenuBuilder.hasVisibleItems()) {
            MenuPopupHelper menuPopupHelper = new MenuPopupHelper(this.f907EcrQTnpuWeUz, subMenuBuilder, this.f903OXoBRSAa, this.f909LdHgwGPDjtfZsNJM, this.f900zyhKqkFVO, this.f892lCixm);
            menuPopupHelper.m858fZsNJMl(this.f908YbLdHgw);
            menuPopupHelper.m867qkFVOXoBRSAaY(MenuPopup.m850sNJMlCixm(subMenuBuilder));
            menuPopupHelper.m859lCixm(this.f899XoBRSAaYbLdHgw);
            this.f899XoBRSAaYbLdHgw = null;
            this.f897VOXoBRSAa.m804oBRSAaY(false);
            int iM1317EcrQTnpuWeUzy = this.f902ZsNJMlCixm.m1317EcrQTnpuWeUzy();
            int iM1342zyhKq = this.f902ZsNJMlCixm.m1342zyhKq();
            if ((Gravity.getAbsoluteGravity(this.f895zyhKq, this.f901eUzyhK.getLayoutDirection()) & 7) == 5) {
                iM1317EcrQTnpuWeUzy += this.f901eUzyhK.getWidth();
            }
            if (menuPopupHelper.m865zyhKq(iM1317EcrQTnpuWeUzy, iM1342zyhKq)) {
                MenuPresenter.Callback callback = this.f908YbLdHgw;
                if (callback == null) {
                    return true;
                }
                callback.mo431ixm(subMenuBuilder);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public ListView mo718lCixm() {
        return this.f902ZsNJMlCixm.mo718lCixm();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo722lCixm(boolean z) {
        this.f904YbLdHgwGPDjtfZsN = z;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo723DjtfZsNJMl(int i) {
        this.f902ZsNJMlCixm.m1319RSAaYb(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo724RSAaYbLdHgwGP(View view) {
        this.f901eUzyhK = view;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo725ixm(PopupWindow.OnDismissListener onDismissListener) {
        this.f899XoBRSAaYbLdHgw = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo703ixm(boolean z) {
        this.f910VOXoBRSAaYb = false;
        MenuAdapter menuAdapter = this.f898RSAaY;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo727zyhKqkFVOX() {
        return !this.f893xb13f1487 && this.f902ZsNJMlCixm.mo727zyhKqkFVOX();
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo728YbLdHgwGPDjtfZsN(MenuBuilder menuBuilder) {
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo730xm(int i) {
        this.f902ZsNJMlCixm.m1340YbLdHgwGPDjtfZsN(i);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo708qkFVOXoBRSAaY(MenuPresenter.Callback callback) {
        this.f908YbLdHgw = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo731OXoBRSAaYbL(int i) {
        this.f895zyhKq = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPopup
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo732zyhKqkFVOX(boolean z) {
        this.f898RSAaY.m751RSAaYb(z);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m869hKqkFVOX() {
        View view;
        if (mo727zyhKqkFVOX()) {
            return true;
        }
        if (this.f893xb13f1487 || (view = this.f901eUzyhK) == null) {
            return false;
        }
        this.f903OXoBRSAa = view;
        this.f902ZsNJMlCixm.m1327XoBRSAaYbLdHgw(this);
        this.f902ZsNJMlCixm.m1330eUzyhK(this);
        this.f902ZsNJMlCixm.m1336Cixm(true);
        View view2 = this.f903OXoBRSAa;
        boolean z = this.f894OXoBRS == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f894OXoBRS = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f896EcrQTnpuWeU);
        }
        view2.addOnAttachStateChangeListener(this.f906Cixm);
        this.f902ZsNJMlCixm.m1341LdHgwGPDjtfZsNJM(view2);
        this.f902ZsNJMlCixm.m1318lCixm(this.f895zyhKq);
        if (!this.f910VOXoBRSAaYb) {
            this.f905sNJMlCixm = MenuPopup.m851zyhKq(this.f898RSAaY, null, this.f907EcrQTnpuWeUz, this.f911jtfZsNJMlC);
            this.f910VOXoBRSAaYb = true;
        }
        this.f902ZsNJMlCixm.m1328zyhKqkFVO(this.f905sNJMlCixm);
        this.f902ZsNJMlCixm.m1324EcrQTnpuWeU(2);
        this.f902ZsNJMlCixm.m1331ZsNJMlCixm(m854qkFVOXoB());
        this.f902ZsNJMlCixm.show();
        ListView listViewMo718lCixm = this.f902ZsNJMlCixm.mo718lCixm();
        listViewMo718lCixm.setOnKeyListener(this);
        if (this.f904YbLdHgwGPDjtfZsN && this.f897VOXoBRSAa.m798AaYbLdHgwGPDjtfZ() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f907EcrQTnpuWeUz).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo718lCixm, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            if (textView != null) {
                textView.setText(this.f897VOXoBRSAa.m798AaYbLdHgwGPDjtfZ());
            }
            frameLayout.setEnabled(false);
            listViewMo718lCixm.addHeaderView(frameLayout, null, false);
        }
        this.f902ZsNJMlCixm.mo1114RSAaYbLdHgwGP(this.f898RSAaY);
        this.f902ZsNJMlCixm.show();
        return true;
    }
}
