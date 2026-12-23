package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.ActionBarVisibilityCallback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Interpolator f479lCixm = new AccelerateInterpolator();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final Interpolator f480ZsNJMlCixm = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Context f481EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ActionBarOverlayLayout f483RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ActionMode.Callback f485EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ScrollingTabContainerView f486lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f487VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f488RSAaY;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f491sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f492DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ActionMode f493RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f494qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Activity f496ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet f497EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public View f498puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Context f499zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public TabImpl f500YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ActionModeImpl f502zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f503AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public DecorToolbar f504jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f505xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ActionBarContextView f506qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f508zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ActionBarContainer f509oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ArrayList f484fZsNJMl = new ArrayList();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f482DjtfZs = -1;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ArrayList f507OXoBRSAaYbL = new ArrayList();

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f495ixm = 0;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f490lCixm = true;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f511hKqkFVOX = true;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ViewPropertyAnimatorListener f501LdHgwGPDjtfZsNJM = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo427EcrQTnpuWeUzy(View view) {
            View view2;
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f490lCixm && (view2 = windowDecorActionBar.f498puWeUzyhK) != null) {
                view2.setTranslationY(0.0f);
                WindowDecorActionBar.this.f509oBRSAaY.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.f509oBRSAaY.setVisibility(8);
            WindowDecorActionBar.this.f509oBRSAaY.setTransitioning(false);
            WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
            windowDecorActionBar2.f497EcrQTnpuWeUz = null;
            windowDecorActionBar2.m536AaYbLdHgwGPDjtfZ();
            ActionBarOverlayLayout actionBarOverlayLayout = WindowDecorActionBar.this.f483RSAaYb;
            if (actionBarOverlayLayout != null) {
                ViewCompat.m4980zyhK(actionBarOverlayLayout);
            }
        }
    };

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ViewPropertyAnimatorListener f510jtfZsNJMlC = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo427EcrQTnpuWeUzy(View view) {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            windowDecorActionBar.f497EcrQTnpuWeUz = null;
            windowDecorActionBar.f509oBRSAaY.requestLayout();
        }
    };

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final ViewPropertyAnimatorUpdateListener f489zyhKqkFVO = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.WindowDecorActionBar.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo541zyhKqkFVOX(View view) {
            ((View) WindowDecorActionBar.this.f509oBRSAaY.getParent()).invalidate();
        }
    };

    public class ActionModeImpl extends ActionMode implements MenuBuilder.Callback {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final Context f515VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final MenuBuilder f516RSAaY;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public ActionMode.Callback f518LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public WeakReference f519jtfZsNJMlC;

        public ActionModeImpl(Context context, ActionMode.Callback callback) {
            this.f515VOXoBRSAa = context;
            this.f518LdHgwGPDjtfZsNJM = callback;
            MenuBuilder menuBuilderM806Cixm = new MenuBuilder(context).m806Cixm(1);
            this.f516RSAaY = menuBuilderM806Cixm;
            menuBuilderM806Cixm.mo781YbLdHgwGPDjtfZsN(this);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder) {
            if (this.f518LdHgwGPDjtfZsNJM == null) {
                return;
            }
            mo550YbLdHgwGPDjtfZsN();
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.mo876qkFVOXoBRSAaY();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean mo542DjtfZs() {
            return WindowDecorActionBar.this.f506qkFVOXoBRSAaY.m888YbLdHgwGPDjtfZsN();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public View mo543RSAaYb() {
            WeakReference weakReference = this.f519jtfZsNJMlC;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public CharSequence mo544lCixm() {
            return WindowDecorActionBar.this.f506qkFVOXoBRSAaY.getTitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void mo545DjtfZsNJMl(boolean z) {
            super.mo545DjtfZsNJMl(z);
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void mo546RSAaYbLdHgwGP(CharSequence charSequence) {
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void mo547qkFVOXoB(View view) {
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.setCustomView(view);
            this.f519jtfZsNJMlC = new WeakReference(view);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public boolean m548ixm() {
            this.f516RSAaY.m775SAaYbLdH();
            try {
                return this.f518LdHgwGPDjtfZsNJM.mo432EcrQTnpuWeUzy(this, this.f516RSAaY);
            } finally {
                this.f516RSAaY.m796MlCixm();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo549ixm() {
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            if (windowDecorActionBar.f502zyhKq != this) {
                return;
            }
            if (WindowDecorActionBar.m517sNJMlCixm(windowDecorActionBar.f505xm, windowDecorActionBar.f491sNJMlCixm, false)) {
                this.f518LdHgwGPDjtfZsNJM.mo435zyhKqkFVOX(this);
            } else {
                WindowDecorActionBar windowDecorActionBar2 = WindowDecorActionBar.this;
                windowDecorActionBar2.f493RSAaYbLdHgwGP = this;
                windowDecorActionBar2.f485EcrQTnpuWeU = this.f518LdHgwGPDjtfZsNJM;
            }
            this.f518LdHgwGPDjtfZsNJM = null;
            WindowDecorActionBar.this.m537xm(false);
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.m887puWeUzyhK();
            WindowDecorActionBar windowDecorActionBar3 = WindowDecorActionBar.this;
            windowDecorActionBar3.f483RSAaYb.setHideOnContentScrollEnabled(windowDecorActionBar3.f488RSAaY);
            WindowDecorActionBar.this.f502zyhKq = null;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem) {
            ActionMode.Callback callback = this.f518LdHgwGPDjtfZsNJM;
            if (callback != null) {
                return callback.mo433RSAaYb(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void mo550YbLdHgwGPDjtfZsN() {
            if (WindowDecorActionBar.this.f502zyhKq != this) {
                return;
            }
            this.f516RSAaY.m775SAaYbLdH();
            try {
                this.f518LdHgwGPDjtfZsNJM.mo434ixm(this, this.f516RSAaY);
            } finally {
                this.f516RSAaY.m796MlCixm();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void mo551zyhKq(int i) {
            mo546RSAaYbLdHgwGP(WindowDecorActionBar.this.f499zyhKqkFVOX.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public MenuInflater mo552jtfZsNJMlC() {
            return new SupportMenuInflater(this.f515VOXoBRSAa);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public CharSequence mo553qkFVOXoBRSAaY() {
            return WindowDecorActionBar.this.f506qkFVOXoBRSAaY.getSubtitle();
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void mo554OXoBRSAaYbL(CharSequence charSequence) {
            WindowDecorActionBar.this.f506qkFVOXoBRSAaY.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo555zyhKqkFVOX(int i) {
            mo554OXoBRSAaYbL(WindowDecorActionBar.this.f499zyhKqkFVOX.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Menu mo556oBRSAaY() {
            return this.f516RSAaY;
        }
    }

    public class TabImpl extends ActionBar.Tab {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Drawable f520EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public CharSequence f521RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CharSequence f522ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ActionBar.TabListener f523zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public View f524jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ WindowDecorActionBar f525qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f526oBRSAaY;

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public View mo234EcrQTnpuWeUzy() {
            return this.f524jtfZsNJMlC;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo235RSAaYb() {
            return this.f526oBRSAaY;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public Drawable mo236ixm() {
            return this.f520EcrQTnpuWeUzy;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public CharSequence mo237zyhKqkFVOX() {
            return this.f521RSAaYb;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo238jtfZsNJMlC() {
            this.f525qkFVOXoBRSAaY.m526zyhKqkFVO(this);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ActionBar.TabListener m557qkFVOXoBRSAaY() {
            return this.f523zyhKqkFVOX;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public CharSequence mo239oBRSAaY() {
            return this.f522ixm;
        }
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.f496ixm = activity;
        View decorView = activity.getWindow().getDecorView();
        m539jtfZsNJMlC(decorView);
        if (z) {
            return;
        }
        this.f498puWeUzyhK = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static boolean m517sNJMlCixm(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public void onWindowVisibilityChanged(int i) {
        this.f495ixm = i;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo518EcrQTnpuWeUzy() {
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo218DjtfZs(Configuration configuration) {
        m530Cixm(ActionBarPolicy.m634EcrQTnpuWeUzy(this.f499zyhKqkFVOX).m640qkFVOXoBRSAaY());
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m519lCixm(boolean z) {
        m528ZsNJMlCixm(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo520RSAaYb() {
        if (this.f491sNJMlCixm) {
            return;
        }
        this.f491sNJMlCixm = true;
        m521OXoBRS(true);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public Context mo219fZsNJMl() {
        if (this.f481EcrQTnpuWeUzy == null) {
            TypedValue typedValue = new TypedValue();
            this.f499zyhKqkFVOX.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f481EcrQTnpuWeUzy = new ContextThemeWrapper(this.f499zyhKqkFVOX, i);
            } else {
                this.f481EcrQTnpuWeUzy = this.f499zyhKqkFVOX;
            }
        }
        return this.f481EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m521OXoBRS(boolean z) {
        if (m517sNJMlCixm(this.f505xm, this.f491sNJMlCixm, this.f503AaYbLdHgwGPDjtfZ)) {
            if (this.f511hKqkFVOX) {
                return;
            }
            this.f511hKqkFVOX = true;
            m532EcrQTnpuWeUz(z);
            return;
        }
        if (this.f511hKqkFVOX) {
            this.f511hKqkFVOX = false;
            m540hKqkFVOX(z);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo221lCixm() {
        return this.f504jtfZsNJMlC.mo1241DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m522EcrQTnpuWeU(float f) {
        ViewCompat.m4939x30d4d93a(this.f509oBRSAaY, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final DecorToolbar m523VOXoBRSAa(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int m524RSAaY() {
        return this.f504jtfZsNJMlC.mo1249zyhKq();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m525XoBRSAaYbLdHgw(boolean z) {
        if (z && !this.f483RSAaYb.m910AaYbLdHgwGPDjtfZ()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f488RSAaY = z;
        this.f483RSAaYb.setHideOnContentScrollEnabled(z);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m526zyhKqkFVO(ActionBar.Tab tab) {
        if (m524RSAaY() != 2) {
            this.f482DjtfZs = tab != null ? tab.mo235RSAaYb() : -1;
            return;
        }
        FragmentTransaction fragmentTransactionM6918qkFVOXoB = (!(this.f496ixm instanceof FragmentActivity) || this.f504jtfZsNJMlC.mo1254zyhKqkFVOX().isInEditMode()) ? null : ((FragmentActivity) this.f496ixm).m6619YbLdHgwGPDjtfZsN().m6706EcrQTnpuWeU().m6918qkFVOXoB();
        TabImpl tabImpl = this.f500YbLdHgwGPDjtfZsN;
        if (tabImpl != tab) {
            this.f486lCixm.setTabSelected(tab != null ? tab.mo235RSAaYb() : -1);
            TabImpl tabImpl2 = this.f500YbLdHgwGPDjtfZsN;
            if (tabImpl2 != null) {
                tabImpl2.m557qkFVOXoBRSAaY().m240EcrQTnpuWeUzy(this.f500YbLdHgwGPDjtfZsN, fragmentTransactionM6918qkFVOXoB);
            }
            TabImpl tabImpl3 = (TabImpl) tab;
            this.f500YbLdHgwGPDjtfZsN = tabImpl3;
            if (tabImpl3 != null) {
                tabImpl3.m557qkFVOXoBRSAaY().m242zyhKqkFVOX(this.f500YbLdHgwGPDjtfZsN, fragmentTransactionM6918qkFVOXoB);
            }
        } else if (tabImpl != null) {
            tabImpl.m557qkFVOXoBRSAaY().m241ixm(this.f500YbLdHgwGPDjtfZsN, fragmentTransactionM6918qkFVOXoB);
            this.f486lCixm.m1404zyhKqkFVOX(tab.mo235RSAaYb());
        }
        if (fragmentTransactionM6918qkFVOXoB == null || fragmentTransactionM6918qkFVOXoB.mo6406RSAaYbLdHgwGP()) {
            return;
        }
        fragmentTransactionM6918qkFVOXoB.mo6408puWeUzyhK();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public ActionMode mo222lCixm(ActionMode.Callback callback) {
        ActionModeImpl actionModeImpl = this.f502zyhKq;
        if (actionModeImpl != null) {
            actionModeImpl.mo549ixm();
        }
        this.f483RSAaYb.setHideOnContentScrollEnabled(false);
        this.f506qkFVOXoBRSAaY.m884DjtfZs();
        ActionModeImpl actionModeImpl2 = new ActionModeImpl(this.f506qkFVOXoBRSAaY.getContext(), callback);
        if (!actionModeImpl2.m548ixm()) {
            return null;
        }
        this.f502zyhKq = actionModeImpl2;
        actionModeImpl2.mo550YbLdHgwGPDjtfZsN();
        this.f506qkFVOXoBRSAaY.m886lCixm(actionModeImpl2);
        m537xm(true);
        return actionModeImpl2;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m527eUzyhK(boolean z) {
        this.f504jtfZsNJMlC.mo1253OXoBRSAaYbL(z);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m528ZsNJMlCixm(int i, int i2) {
        int iMo1241DjtfZsNJMl = this.f504jtfZsNJMlC.mo1241DjtfZsNJMl();
        if ((i2 & 4) != 0) {
            this.f494qkFVOXoB = true;
        }
        this.f504jtfZsNJMlC.mo1248YbLdHgwGPDjtfZsN((i & i2) | ((~i2) & iMo1241DjtfZsNJMl));
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo223DjtfZsNJMl(boolean z) {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet;
        this.f487VOXoBRSAa = z;
        if (z || (viewPropertyAnimatorCompatSet = this.f497EcrQTnpuWeUz) == null) {
            return;
        }
        viewPropertyAnimatorCompatSet.m669zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m529OXoBRSAa() {
        return this.f509oBRSAaY.isLaidOut();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m530Cixm(boolean z) {
        this.f492DjtfZsNJMl = z;
        if (z) {
            this.f509oBRSAaY.setTabContainer(null);
            this.f504jtfZsNJMlC.mo1238lCixm(this.f486lCixm);
        } else {
            this.f504jtfZsNJMlC.mo1238lCixm(null);
            this.f509oBRSAaY.setTabContainer(this.f486lCixm);
        }
        boolean z2 = m524RSAaY() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f486lCixm;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f483RSAaYb;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.m4980zyhK(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f504jtfZsNJMlC.mo1240sNJMlCixm(!this.f492DjtfZsNJMl && z2);
        this.f483RSAaYb.setHasNonEmbeddedTabs(!this.f492DjtfZsNJMl && z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo226ixm(CharSequence charSequence) {
        this.f504jtfZsNJMlC.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo531ixm(boolean z) {
        this.f490lCixm = z;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m532EcrQTnpuWeUz(boolean z) {
        View view;
        View view2;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f497EcrQTnpuWeUz;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m669zyhKqkFVOX();
        }
        this.f509oBRSAaY.setVisibility(0);
        if (this.f495ixm == 0 && (this.f487VOXoBRSAa || z)) {
            this.f509oBRSAaY.setTranslationY(0.0f);
            float f = -this.f509oBRSAaY.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.f509oBRSAaY.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.f509oBRSAaY.setTranslationY(f);
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM5161DjtfZs = ViewCompat.m4996oBRSAaY(this.f509oBRSAaY).m5161DjtfZs(0.0f);
            viewPropertyAnimatorCompatM5161DjtfZs.m5163fZsNJMl(this.f489zyhKqkFVO);
            viewPropertyAnimatorCompatSet2.m667ixm(viewPropertyAnimatorCompatM5161DjtfZs);
            if (this.f490lCixm && (view2 = this.f498puWeUzyhK) != null) {
                view2.setTranslationY(f);
                viewPropertyAnimatorCompatSet2.m667ixm(ViewCompat.m4996oBRSAaY(this.f498puWeUzyhK).m5161DjtfZs(0.0f));
            }
            viewPropertyAnimatorCompatSet2.m670jtfZsNJMlC(f480ZsNJMlCixm);
            viewPropertyAnimatorCompatSet2.m672oBRSAaY(250L);
            viewPropertyAnimatorCompatSet2.m671qkFVOXoBRSAaY(this.f510jtfZsNJMlC);
            this.f497EcrQTnpuWeUz = viewPropertyAnimatorCompatSet2;
            viewPropertyAnimatorCompatSet2.m668puWeUzyhK();
        } else {
            this.f509oBRSAaY.setAlpha(1.0f);
            this.f509oBRSAaY.setTranslationY(0.0f);
            if (this.f490lCixm && (view = this.f498puWeUzyhK) != null) {
                view.setTranslationY(0.0f);
            }
            this.f510jtfZsNJMlC.mo427EcrQTnpuWeUzy(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f483RSAaYb;
        if (actionBarOverlayLayout != null) {
            ViewCompat.m4980zyhK(actionBarOverlayLayout);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m533YbLdHgw() {
        if (this.f503AaYbLdHgwGPDjtfZ) {
            return;
        }
        this.f503AaYbLdHgwGPDjtfZ = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f483RSAaYb;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m521OXoBRS(false);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo227puWeUzyhK(boolean z) {
        if (z == this.f508zyhKqkFVOX) {
            return;
        }
        this.f508zyhKqkFVOX = z;
        int size = this.f507OXoBRSAaYbL.size();
        for (int i = 0; i < size; i++) {
            ((ActionBar.OnMenuVisibilityListener) this.f507OXoBRSAaYbL.get(i)).onMenuVisibilityChanged(z);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo534zyhKqkFVOX() {
        if (this.f491sNJMlCixm) {
            this.f491sNJMlCixm = false;
            m521OXoBRS(true);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m535LdHgwGPDjtfZsNJM() {
        if (this.f503AaYbLdHgwGPDjtfZ) {
            this.f503AaYbLdHgwGPDjtfZ = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f483RSAaYb;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m521OXoBRS(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public boolean mo229zyhKq(int i, KeyEvent keyEvent) {
        Menu menuMo556oBRSAaY;
        ActionModeImpl actionModeImpl = this.f502zyhKq;
        if (actionModeImpl == null || (menuMo556oBRSAaY = actionModeImpl.mo556oBRSAaY()) == null) {
            return false;
        }
        menuMo556oBRSAaY.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo556oBRSAaY.performShortcut(i, keyEvent, 0);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m536AaYbLdHgwGPDjtfZ() {
        ActionMode.Callback callback = this.f485EcrQTnpuWeU;
        if (callback != null) {
            callback.mo435zyhKqkFVOX(this.f493RSAaYbLdHgwGP);
            this.f493RSAaYbLdHgwGP = null;
            this.f485EcrQTnpuWeU = null;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m537xm(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatMo1242RSAaYbLdHgwGP;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatMo875jtfZsNJMlC;
        if (z) {
            m533YbLdHgw();
        } else {
            m535LdHgwGPDjtfZsNJM();
        }
        if (!m529OXoBRSAa()) {
            if (z) {
                this.f504jtfZsNJMlC.setVisibility(4);
                this.f506qkFVOXoBRSAaY.setVisibility(0);
                return;
            } else {
                this.f504jtfZsNJMlC.setVisibility(0);
                this.f506qkFVOXoBRSAaY.setVisibility(8);
                return;
            }
        }
        if (z) {
            viewPropertyAnimatorCompatMo875jtfZsNJMlC = this.f504jtfZsNJMlC.mo1242RSAaYbLdHgwGP(4, 100L);
            viewPropertyAnimatorCompatMo1242RSAaYbLdHgwGP = this.f506qkFVOXoBRSAaY.mo875jtfZsNJMlC(0, 200L);
        } else {
            viewPropertyAnimatorCompatMo1242RSAaYbLdHgwGP = this.f504jtfZsNJMlC.mo1242RSAaYbLdHgwGP(0, 200L);
            viewPropertyAnimatorCompatMo875jtfZsNJMlC = this.f506qkFVOXoBRSAaY.mo875jtfZsNJMlC(8, 100L);
        }
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = new ViewPropertyAnimatorCompatSet();
        viewPropertyAnimatorCompatSet.m666RSAaYb(viewPropertyAnimatorCompatMo875jtfZsNJMlC, viewPropertyAnimatorCompatMo1242RSAaYbLdHgwGP);
        viewPropertyAnimatorCompatSet.m668puWeUzyhK();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo231qkFVOXoBRSAaY() {
        DecorToolbar decorToolbar = this.f504jtfZsNJMlC;
        if (decorToolbar == null || !decorToolbar.mo1236fZsNJMl()) {
            return false;
        }
        this.f504jtfZsNJMlC.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo232OXoBRSAaYbL(int i) {
        this.f504jtfZsNJMlC.mo1244ixm(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo233zyhKqkFVOX(boolean z) {
        if (this.f494qkFVOXoB) {
            return;
        }
        m519lCixm(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo538oBRSAaY() {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f497EcrQTnpuWeUz;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m669zyhKqkFVOX();
            this.f497EcrQTnpuWeUz = null;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m539jtfZsNJMlC(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.R.id.decor_content_parent);
        this.f483RSAaYb = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f504jtfZsNJMlC = m523VOXoBRSAa(view.findViewById(androidx.appcompat.R.id.action_bar));
        this.f506qkFVOXoBRSAaY = (ActionBarContextView) view.findViewById(androidx.appcompat.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.R.id.action_bar_container);
        this.f509oBRSAaY = actionBarContainer;
        DecorToolbar decorToolbar = this.f504jtfZsNJMlC;
        if (decorToolbar == null || this.f506qkFVOXoBRSAaY == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f499zyhKqkFVOX = decorToolbar.getContext();
        boolean z = (this.f504jtfZsNJMlC.mo1241DjtfZsNJMl() & 4) != 0;
        if (z) {
            this.f494qkFVOXoB = true;
        }
        ActionBarPolicy actionBarPolicyM634EcrQTnpuWeUzy = ActionBarPolicy.m634EcrQTnpuWeUzy(this.f499zyhKqkFVOX);
        m527eUzyhK(actionBarPolicyM634EcrQTnpuWeUzy.m638zyhKqkFVOX() || z);
        m530Cixm(actionBarPolicyM634EcrQTnpuWeUzy.m640qkFVOXoBRSAaY());
        TypedArray typedArrayObtainStyledAttributes = this.f499zyhKqkFVOX.obtainStyledAttributes(null, androidx.appcompat.R.styleable.ActionBar, androidx.appcompat.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.ActionBar_hideOnContentScroll, false)) {
            m525XoBRSAaYbLdHgw(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            m522EcrQTnpuWeU(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m540hKqkFVOX(boolean z) {
        View view;
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.f497EcrQTnpuWeUz;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.m669zyhKqkFVOX();
        }
        if (this.f495ixm != 0 || (!this.f487VOXoBRSAa && !z)) {
            this.f501LdHgwGPDjtfZsNJM.mo427EcrQTnpuWeUzy(null);
            return;
        }
        this.f509oBRSAaY.setAlpha(1.0f);
        this.f509oBRSAaY.setTransitioning(true);
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
        float f = -this.f509oBRSAaY.getHeight();
        if (z) {
            int[] iArr = {0, 0};
            this.f509oBRSAaY.getLocationInWindow(iArr);
            f -= iArr[1];
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM5161DjtfZs = ViewCompat.m4996oBRSAaY(this.f509oBRSAaY).m5161DjtfZs(f);
        viewPropertyAnimatorCompatM5161DjtfZs.m5163fZsNJMl(this.f489zyhKqkFVO);
        viewPropertyAnimatorCompatSet2.m667ixm(viewPropertyAnimatorCompatM5161DjtfZs);
        if (this.f490lCixm && (view = this.f498puWeUzyhK) != null) {
            viewPropertyAnimatorCompatSet2.m667ixm(ViewCompat.m4996oBRSAaY(view).m5161DjtfZs(f));
        }
        viewPropertyAnimatorCompatSet2.m670jtfZsNJMlC(f479lCixm);
        viewPropertyAnimatorCompatSet2.m672oBRSAaY(250L);
        viewPropertyAnimatorCompatSet2.m671qkFVOXoBRSAaY(this.f501LdHgwGPDjtfZsNJM);
        this.f497EcrQTnpuWeUz = viewPropertyAnimatorCompatSet2;
        viewPropertyAnimatorCompatSet2.m668puWeUzyhK();
    }

    public WindowDecorActionBar(Dialog dialog) {
        m539jtfZsNJMlC(dialog.getWindow().getDecorView());
    }
}
