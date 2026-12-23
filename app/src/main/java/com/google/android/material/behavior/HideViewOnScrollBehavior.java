package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC1666hKqkFVOX;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.C1741GPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C2280WeUzyhKqkFV;
import com.dev47apps.obsdroidcam.C2406NJMlCixm;
import com.dev47apps.obsdroidcam.F8;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AccessibilityManager f49003EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f49004DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f49005RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f49006fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public TimeInterpolator f49007lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ViewPropertyAnimator f49008qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AccessibilityManager.TouchExplorationStateChangeListener f49009ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public TimeInterpolator f49010puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AbstractC1666hKqkFVOX f49011zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f49012YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f49013zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f49014jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f49015qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final LinkedHashSet f49016oBRSAaY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final int f49001RSAaYbLdHgwGP = AbstractC0844ke.motionDurationLong2;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final int f49000EcrQTnpuWeU = AbstractC0844ke.motionDurationMedium4;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final int f49002zyhKqkFVOX = AbstractC0844ke.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AnimatorListenerAdapter {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f49008qkFVOXoB = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideViewOnScrollBehavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements View.OnAttachStateChangeListener {
        public zyhKqkFVOX() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideViewOnScrollBehavior.this.f49009ixm == null || HideViewOnScrollBehavior.this.f49003EcrQTnpuWeUzy == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f49003EcrQTnpuWeUzy.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f49009ixm);
            HideViewOnScrollBehavior.this.f49009ixm = null;
        }
    }

    public HideViewOnScrollBehavior() {
        this.f49005RSAaYb = true;
        this.f49016oBRSAaY = new LinkedHashSet();
        this.f49006fZsNJMl = 0;
        this.f49012YbLdHgwGPDjtfZsN = 2;
        this.f49004DjtfZs = 0;
        this.f49013zyhKq = false;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    private void m45734XoBRSAaYbLdHgw(View view, int i, long j, TimeInterpolator timeInterpolator) {
        this.f49008qkFVOXoB = this.f49011zyhKqkFVOX.mo22802RSAaYb(view, i).setInterpolator(timeInterpolator).setDuration(j).setListener(new EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static /* synthetic */ void m45735zyhKqkFVO(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z) {
        if (hideViewOnScrollBehavior.f49005RSAaYb && z && hideViewOnScrollBehavior.m45740xb13f1487()) {
            hideViewOnScrollBehavior.m45742zyhKq(view);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    private void m45736eUzyhK(final View view) {
        if (this.f49003EcrQTnpuWeUzy == null) {
            this.f49003EcrQTnpuWeUzy = (AccessibilityManager) ContextCompat.m4030puWeUzyhK(view.getContext(), AccessibilityManager.class);
        }
        if (this.f49003EcrQTnpuWeUzy == null || this.f49009ixm != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.dev47apps.obsdroidcam.㷘IℝóィÊ㷯ÜဍÆㇸª㚃º㯾E㜱cᛅr㩉î㻐Qᤁø㹮T㟬nឌÌ㝺pᗍuᯌWᯢõ㬈e㾦U㷜ÈኾÉᰘÚᇔzởûቪyᆶÅ
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                HideViewOnScrollBehavior.m45735zyhKqkFVO(this.f23463zyhKqkFVOX, view, z);
            }
        };
        this.f49009ixm = touchExplorationStateChangeListener;
        this.f49003EcrQTnpuWeUzy.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    private void m45739ixm(View view, int i) {
        this.f49012YbLdHgwGPDjtfZsN = i;
        Iterator it = this.f49016oBRSAaY.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
        m45736eUzyhK(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        m45748VOXoBRSAaYb(view, i);
        this.f49006fZsNJMl = this.f49011zyhKqkFVOX.mo22804zyhKqkFVOX(view, marginLayoutParams);
        this.f49014jtfZsNJMlC = F8.m17442jtfZsNJMlC(view.getContext(), f49001RSAaYbLdHgwGP, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE);
        this.f49015qkFVOXoBRSAaY = F8.m17442jtfZsNJMlC(view.getContext(), f49000EcrQTnpuWeU, 175);
        Context context = view.getContext();
        int i2 = f49002zyhKqkFVOX;
        this.f49010puWeUzyhK = F8.m17443qkFVOXoBRSAaY(context, i2, AbstractC2237xd714511d.f22986RSAaYb);
        this.f49007lCixm = F8.m17443qkFVOXoBRSAaY(view.getContext(), i2, AbstractC2237xd714511d.f22987ixm);
        return super.mo3449DjtfZs(coordinatorLayout, view, i);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean m45740xb13f1487() {
        return this.f49012YbLdHgwGPDjtfZsN == 1;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean m45741OXoBRS() {
        return this.f49012YbLdHgwGPDjtfZsN == 2;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m45742zyhKq(View view) {
        m45745YbLdHgwGPDjtfZsN(view, true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public boolean mo3454VOXoBRSAa(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return i == 2;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m45743x6428a58a(View view, boolean z) {
        AccessibilityManager accessibilityManager;
        if (m45740xb13f1487()) {
            return;
        }
        if (this.f49005RSAaYb && (accessibilityManager = this.f49003EcrQTnpuWeUzy) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f49008qkFVOXoB;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m45739ixm(view, 1);
        int i = this.f49006fZsNJMl + this.f49004DjtfZs;
        if (z) {
            m45734XoBRSAaYbLdHgw(view, i, this.f49015qkFVOXoBRSAaY, this.f49007lCixm);
        } else {
            this.f49011zyhKqkFVOX.mo22805oBRSAaY(view, i);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m45744OXoBRSAa(int i) {
        return i == 80 || i == 81;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m45745YbLdHgwGPDjtfZsN(View view, boolean z) {
        if (m45741OXoBRS()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f49008qkFVOXoB;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m45739ixm(view, 2);
        int iMo22801EcrQTnpuWeUzy = this.f49011zyhKqkFVOX.mo22801EcrQTnpuWeUzy();
        if (z) {
            m45734XoBRSAaYbLdHgw(view, iMo22801EcrQTnpuWeUzy, this.f49014jtfZsNJMlC, this.f49010puWeUzyhK);
        } else {
            this.f49011zyhKqkFVOX.mo22805oBRSAaY(view, iMo22801EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m45746sNJMlCixm(int i) {
        AbstractC1666hKqkFVOX abstractC1666hKqkFVOX = this.f49011zyhKqkFVOX;
        if (abstractC1666hKqkFVOX == null || abstractC1666hKqkFVOX.mo22803ixm() != i) {
            if (i == 0) {
                this.f49011zyhKqkFVOX = new C1741GPDjtfZsNJMl();
                return;
            }
            if (i == 1) {
                this.f49011zyhKqkFVOX = new C2280WeUzyhKqkFV();
                return;
            }
            if (i == 2) {
                this.f49011zyhKqkFVOX = new C2406NJMlCixm();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i + ". Must be 0, 1 or 2.");
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo3461ixm(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            m45749Cixm(view);
        } else if (i2 < 0) {
            m45742zyhKq(view);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean m45747YbLdHgw(int i) {
        return i == 3 || i == 19;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m45748VOXoBRSAaYb(View view, int i) {
        if (this.f49013zyhKq) {
            return;
        }
        int i2 = ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).f4482ixm;
        if (m45744OXoBRSAa(i2)) {
            m45746sNJMlCixm(1);
        } else {
            m45746sNJMlCixm(m45747YbLdHgw(Gravity.getAbsoluteGravity(i2, i)) ? 2 : 0);
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m45749Cixm(View view) {
        m45743x6428a58a(view, true);
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49005RSAaYb = true;
        this.f49016oBRSAaY = new LinkedHashSet();
        this.f49006fZsNJMl = 0;
        this.f49012YbLdHgwGPDjtfZsN = 2;
        this.f49004DjtfZs = 0;
        this.f49013zyhKq = false;
    }
}
