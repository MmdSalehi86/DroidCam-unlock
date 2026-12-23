package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.widget.PopupWindowCompat;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements ShowableListMenu {

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static Method f1412Cixm;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static Method f1413SAaYbLdH;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static Method f1414zyhK;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final Rect f1415vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f1416lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Rect f1417;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f1418xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public View f1419OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Drawable f1420zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f1421EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public DropDownListView f1422VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final ListSelectorHider f1423LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f1424RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f1425XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f1426zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f1427eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f1428ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final ResizePopupRunnable f1429x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f1430OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public AdapterView.OnItemClickListener f1431YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f1432Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public View f1433sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f1434Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ListAdapter f1435EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final Handler f1436YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f1437YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f1438LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public PopupWindow f1439MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final PopupTouchInterceptor f1440ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public DataSetObserver f1441VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public AdapterView.OnItemSelectedListener f1442Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f1443jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final PopupScrollListener f1444Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Runnable f1445tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f1446hKqkFVOX;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ListPopupWindow$1, reason: invalid class name */
    class AnonymousClass1 extends ForwardingListener {

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final /* synthetic */ ListPopupWindow f1447EcrQTnpuWeU;

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ListPopupWindow mo692EcrQTnpuWeUzy() {
            return this.f1447EcrQTnpuWeU;
        }
    }

    public static class Api24Impl {
        private Api24Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m1352zyhKqkFVOX(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m1353EcrQTnpuWeUzy(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m1354zyhKqkFVOX(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }
    }

    public class ListSelectorHider implements Runnable {
        public ListSelectorHider() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m1347zyhKqkFVOX();
        }
    }

    public class PopupDataSetObserver extends DataSetObserver {
        public PopupDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo727zyhKqkFVOX()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    public class PopupScrollListener implements AbsListView.OnScrollListener {
        public PopupScrollListener() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || ListPopupWindow.this.m1338EcrQTnpuWeUz() || ListPopupWindow.this.f1439MlCixm.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f1436YbLdHgwG.removeCallbacks(listPopupWindow.f1429x6428a58a);
            ListPopupWindow.this.f1429x6428a58a.run();
        }
    }

    public class PopupTouchInterceptor implements View.OnTouchListener {
        public PopupTouchInterceptor() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f1439MlCixm) != null && popupWindow.isShowing() && x >= 0 && x < ListPopupWindow.this.f1439MlCixm.getWidth() && y >= 0 && y < ListPopupWindow.this.f1439MlCixm.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1436YbLdHgwG.postDelayed(listPopupWindow.f1429x6428a58a, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f1436YbLdHgwG.removeCallbacks(listPopupWindow2.f1429x6428a58a);
            return false;
        }
    }

    public class ResizePopupRunnable implements Runnable {
        public ResizePopupRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = ListPopupWindow.this.f1422VOXoBRSAa;
            if (dropDownListView == null || !dropDownListView.isAttachedToWindow() || ListPopupWindow.this.f1422VOXoBRSAa.getCount() <= ListPopupWindow.this.f1422VOXoBRSAa.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f1422VOXoBRSAa.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f1437YbLdHgw) {
                listPopupWindow.f1439MlCixm.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i <= 28) {
            try {
                f1413SAaYbLdH = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1412Cixm = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1414zyhK = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        this.f1439MlCixm.dismiss();
        m1326RSAaY();
        this.f1439MlCixm.setContentView(null);
        this.f1422VOXoBRSAa = null;
        this.f1436YbLdHgwG.removeCallbacks(this.f1429x6428a58a);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        int iM1322EcrQTnpuWeU = m1322EcrQTnpuWeU();
        boolean zM1338EcrQTnpuWeUz = m1338EcrQTnpuWeUz();
        PopupWindowCompat.m5645EcrQTnpuWeUzy(this.f1439MlCixm, this.f1416lCixm);
        if (this.f1439MlCixm.isShowing()) {
            if (m1333DjtfZsNJMl().isAttachedToWindow()) {
                int width = this.f1438LdHgwGPDjtfZsNJM;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m1333DjtfZsNJMl().getWidth();
                }
                int i = this.f1424RSAaY;
                if (i == -1) {
                    if (!zM1338EcrQTnpuWeUz) {
                        iM1322EcrQTnpuWeU = -1;
                    }
                    if (zM1338EcrQTnpuWeUz) {
                        this.f1439MlCixm.setWidth(this.f1438LdHgwGPDjtfZsNJM == -1 ? -1 : 0);
                        this.f1439MlCixm.setHeight(0);
                    } else {
                        this.f1439MlCixm.setWidth(this.f1438LdHgwGPDjtfZsNJM == -1 ? -1 : 0);
                        this.f1439MlCixm.setHeight(-1);
                    }
                } else if (i != -2) {
                    iM1322EcrQTnpuWeU = i;
                }
                this.f1439MlCixm.setOutsideTouchable((this.f1430OXoBRSAa || this.f1427eUzyhK) ? false : true);
                this.f1439MlCixm.update(m1333DjtfZsNJMl(), this.f1443jtfZsNJMlC, this.f1426zyhKqkFVO, width < 0 ? -1 : width, iM1322EcrQTnpuWeU < 0 ? -1 : iM1322EcrQTnpuWeU);
                return;
            }
            return;
        }
        int width2 = this.f1438LdHgwGPDjtfZsNJM;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m1333DjtfZsNJMl().getWidth();
        }
        int i2 = this.f1424RSAaY;
        if (i2 == -1) {
            iM1322EcrQTnpuWeU = -1;
        } else if (i2 != -2) {
            iM1322EcrQTnpuWeU = i2;
        }
        this.f1439MlCixm.setWidth(width2);
        this.f1439MlCixm.setHeight(iM1322EcrQTnpuWeU);
        m1323OXoBRS(true);
        this.f1439MlCixm.setOutsideTouchable((this.f1430OXoBRSAa || this.f1427eUzyhK) ? false : true);
        this.f1439MlCixm.setTouchInterceptor(this.f1440ixm);
        if (this.f1434Cixm) {
            PopupWindowCompat.m5647zyhKqkFVOX(this.f1439MlCixm, this.f1421EcrQTnpuWeU);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1412Cixm;
            if (method != null) {
                try {
                    method.invoke(this.f1439MlCixm, this.f1417);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            Api29Impl.m1354zyhKqkFVOX(this.f1439MlCixm, this.f1417);
        }
        PopupWindowCompat.m5646ixm(this.f1439MlCixm, m1333DjtfZsNJMl(), this.f1443jtfZsNJMlC, this.f1426zyhKqkFVO, this.f1425XoBRSAaYbLdHgw);
        this.f1422VOXoBRSAa.setSelection(-1);
        if (!this.f1432Cixm || this.f1422VOXoBRSAa.isInTouchMode()) {
            m1347zyhKqkFVOX();
        }
        if (this.f1432Cixm) {
            return;
        }
        this.f1436YbLdHgwG.post(this.f1423LdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m1317EcrQTnpuWeUzy() {
        return this.f1443jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m1318lCixm(int i) {
        this.f1425XoBRSAaYbLdHgw = i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m1319RSAaYb(int i) {
        this.f1443jtfZsNJMlC = i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m1320fZsNJMl(Drawable drawable) {
        this.f1439MlCixm.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m1321xb13f1487(int i) {
        this.f1418xb13f1487 = i;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m1322EcrQTnpuWeU() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.f1422VOXoBRSAa == null) {
            Context context = this.f1446hKqkFVOX;
            this.f1445tfZsNJMlCixm = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View viewM1333DjtfZsNJMl = ListPopupWindow.this.m1333DjtfZsNJMl();
                    if (viewM1333DjtfZsNJMl == null || viewM1333DjtfZsNJMl.getWindowToken() == null) {
                        return;
                    }
                    ListPopupWindow.this.show();
                }
            };
            DropDownListView dropDownListViewMo1346OXoBRSAaYbL = mo1346OXoBRSAaYbL(context, !this.f1432Cixm);
            this.f1422VOXoBRSAa = dropDownListViewMo1346OXoBRSAaYbL;
            Drawable drawable = this.f1420zyhKq;
            if (drawable != null) {
                dropDownListViewMo1346OXoBRSAaYbL.setSelector(drawable);
            }
            this.f1422VOXoBRSAa.setAdapter(this.f1435EcrQTnpuWeUz);
            this.f1422VOXoBRSAa.setOnItemClickListener(this.f1431YbLdHgwGPDjtfZsN);
            this.f1422VOXoBRSAa.setFocusable(true);
            this.f1422VOXoBRSAa.setFocusableInTouchMode(true);
            this.f1422VOXoBRSAa.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView adapterView, View view2, int i3, long j) {
                    DropDownListView dropDownListView;
                    if (i3 == -1 || (dropDownListView = ListPopupWindow.this.f1422VOXoBRSAa) == null) {
                        return;
                    }
                    dropDownListView.setListSelectionHidden(false);
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView adapterView) {
                }
            });
            this.f1422VOXoBRSAa.setOnScrollListener(this.f1444Cixm);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1442Cixm;
            if (onItemSelectedListener != null) {
                this.f1422VOXoBRSAa.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f1422VOXoBRSAa;
            View view2 = this.f1419OXoBRS;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.f1418xb13f1487;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1418xb13f1487);
                } else {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.f1438LdHgwGPDjtfZsNJM;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = dropDownListView;
            }
            this.f1439MlCixm.setContentView(view);
        } else {
            View view3 = this.f1419OXoBRS;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f1439MlCixm.getBackground();
        if (background != null) {
            background.getPadding(this.f1415vIEcrQTnpuWeU);
            Rect rect = this.f1415vIEcrQTnpuWeU;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.f1428ZsNJMlCixm) {
                this.f1426zyhKqkFVO = -i5;
            }
        } else {
            this.f1415vIEcrQTnpuWeU.setEmpty();
            i = 0;
        }
        int iM1337ixm = m1337ixm(m1333DjtfZsNJMl(), this.f1426zyhKqkFVO, this.f1439MlCixm.getInputMethodMode() == 2);
        if (this.f1427eUzyhK || this.f1424RSAaY == -1) {
            return iM1337ixm + i;
        }
        int i6 = this.f1438LdHgwGPDjtfZsNJM;
        if (i6 == -2) {
            int i7 = this.f1446hKqkFVOX.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f1415vIEcrQTnpuWeU;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else {
            int i8 = this.f1446hKqkFVOX.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f1415vIEcrQTnpuWeU;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo1265RSAaYb = this.f1422VOXoBRSAa.mo1265RSAaYb(iMakeMeasureSpec, 0, -1, iM1337ixm - measuredHeight, -1);
        if (iMo1265RSAaYb > 0) {
            measuredHeight += i + this.f1422VOXoBRSAa.getPaddingTop() + this.f1422VOXoBRSAa.getPaddingBottom();
        }
        return iMo1265RSAaYb + measuredHeight;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m1323OXoBRS(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            Api29Impl.m1353EcrQTnpuWeUzy(this.f1439MlCixm, z);
            return;
        }
        Method method = f1413SAaYbLdH;
        if (method != null) {
            try {
                method.invoke(this.f1439MlCixm, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public ListView mo718lCixm() {
        return this.f1422VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m1324EcrQTnpuWeU(int i) {
        this.f1439MlCixm.setInputMethodMode(i);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m1325VOXoBRSAa() {
        return this.f1432Cixm;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m1326RSAaY() {
        View view = this.f1419OXoBRS;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1419OXoBRS);
            }
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m1327XoBRSAaYbLdHgw(PopupWindow.OnDismissListener onDismissListener) {
        this.f1439MlCixm.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m1328zyhKqkFVO(int i) {
        Drawable background = this.f1439MlCixm.getBackground();
        if (background == null) {
            m1335sNJMlCixm(i);
            return;
        }
        background.getPadding(this.f1415vIEcrQTnpuWeU);
        Rect rect = this.f1415vIEcrQTnpuWeU;
        this.f1438LdHgwGPDjtfZsNJM = rect.left + rect.right + i;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Object m1329lCixm() {
        if (mo727zyhKqkFVOX()) {
            return this.f1422VOXoBRSAa.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m1330eUzyhK(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1431YbLdHgwGPDjtfZsN = onItemClickListener;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m1331ZsNJMlCixm(Rect rect) {
        this.f1417 = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m1332sNJMlCixm() {
        if (mo727zyhKqkFVOX()) {
            return this.f1422VOXoBRSAa.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public View m1333DjtfZsNJMl() {
        return this.f1433sNJMlCixm;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m1334OXoBRSAa(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1442Cixm = onItemSelectedListener;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo1114RSAaYbLdHgwGP(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1441VOXoBRSAaYb;
        if (dataSetObserver == null) {
            this.f1441VOXoBRSAaYb = new PopupDataSetObserver();
        } else {
            ListAdapter listAdapter2 = this.f1435EcrQTnpuWeUz;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1435EcrQTnpuWeUz = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1441VOXoBRSAaYb);
        }
        DropDownListView dropDownListView = this.f1422VOXoBRSAa;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f1435EcrQTnpuWeUz);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m1335sNJMlCixm(int i) {
        this.f1438LdHgwGPDjtfZsNJM = i;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m1336Cixm(boolean z) {
        this.f1432Cixm = z;
        this.f1439MlCixm.setFocusable(z);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m1337ixm(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return Api24Impl.m1352zyhKqkFVOX(this.f1439MlCixm, view, i, z);
        }
        Method method = f1414zyhK;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1439MlCixm, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1439MlCixm.getMaxAvailableHeight(view, i);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m1338EcrQTnpuWeUz() {
        return this.f1439MlCixm.getInputMethodMode() == 2;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m1339YbLdHgw(boolean z) {
        this.f1434Cixm = true;
        this.f1421EcrQTnpuWeU = z;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo727zyhKqkFVOX() {
        return this.f1439MlCixm.isShowing();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m1340YbLdHgwGPDjtfZsN(int i) {
        this.f1426zyhKqkFVO = i;
        this.f1428ZsNJMlCixm = true;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m1341LdHgwGPDjtfZsNJM(View view) {
        this.f1433sNJMlCixm = view;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m1342zyhKq() {
        if (this.f1428ZsNJMlCixm) {
            return this.f1426zyhKqkFVO;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public View m1343AaYbLdHgwGPDjtfZ() {
        if (mo727zyhKqkFVOX()) {
            return this.f1422VOXoBRSAa.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long m1344xm() {
        if (mo727zyhKqkFVOX()) {
            return this.f1422VOXoBRSAa.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Drawable m1345qkFVOXoBRSAaY() {
        return this.f1439MlCixm.getBackground();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public DropDownListView mo1346OXoBRSAaYbL(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m1347zyhKqkFVOX() {
        DropDownListView dropDownListView = this.f1422VOXoBRSAa;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m1348VOXoBRSAaYb(int i) {
        DropDownListView dropDownListView = this.f1422VOXoBRSAa;
        if (!mo727zyhKqkFVOX() || dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
        dropDownListView.setSelection(i);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i, true);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m1349jtfZsNJMlC(int i) {
        this.f1439MlCixm.setAnimationStyle(i);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m1350hKqkFVOX() {
        return this.f1438LdHgwGPDjtfZsNJM;
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f1424RSAaY = -2;
        this.f1438LdHgwGPDjtfZsNJM = -2;
        this.f1416lCixm = 1002;
        this.f1425XoBRSAaYbLdHgw = 0;
        this.f1427eUzyhK = false;
        this.f1430OXoBRSAa = false;
        this.f1437YbLdHgw = Integer.MAX_VALUE;
        this.f1418xb13f1487 = 0;
        this.f1429x6428a58a = new ResizePopupRunnable();
        this.f1440ixm = new PopupTouchInterceptor();
        this.f1444Cixm = new PopupScrollListener();
        this.f1423LdHgwGPDjtfZ = new ListSelectorHider();
        this.f1415vIEcrQTnpuWeU = new Rect();
        this.f1446hKqkFVOX = context;
        this.f1436YbLdHgwG = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ListPopupWindow, i, i2);
        this.f1443jtfZsNJMlC = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1426zyhKqkFVO = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1428ZsNJMlCixm = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.f1439MlCixm = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }
}
