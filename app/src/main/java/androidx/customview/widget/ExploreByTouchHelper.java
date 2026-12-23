package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MyNodeProvider f5700fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final View f5701lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final AccessibilityManager f5703puWeUzyhK;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final Rect f5697zyhKq = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final FocusStrategy.BoundsAdapter f5696RSAaYbLdHgwGP = new FocusStrategy.BoundsAdapter<AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.1
        @Override // androidx.customview.widget.FocusStrategy.BoundsAdapter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo5753zyhKqkFVOX(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, Rect rect) {
            accessibilityNodeInfoCompat.m5368qkFVOXoB(rect);
        }
    };

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final FocusStrategy.CollectionAdapter f5695EcrQTnpuWeU = new FocusStrategy.CollectionAdapter<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.2
        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int mo5754EcrQTnpuWeUzy(SparseArrayCompat sparseArrayCompat) {
            return sparseArrayCompat.m2213DjtfZs();
        }

        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AccessibilityNodeInfoCompat mo5757zyhKqkFVOX(SparseArrayCompat sparseArrayCompat, int i) {
            return (AccessibilityNodeInfoCompat) sparseArrayCompat.m2216qkFVOXoB(i);
        }
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Rect f5699RSAaYb = new Rect();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Rect f5707oBRSAaY = new Rect();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Rect f5705jtfZsNJMlC = new Rect();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int[] f5706qkFVOXoBRSAaY = new int[2];

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f5704YbLdHgwGPDjtfZsN = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f5698DjtfZs = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f5702qkFVOXoB = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    public class MyNodeProvider extends AccessibilityNodeProviderCompat {
        public MyNodeProvider() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public AccessibilityNodeInfoCompat mo5445EcrQTnpuWeUzy(int i) {
            return AccessibilityNodeInfoCompat.m5317(ExploreByTouchHelper.this.m5725XoBRSAaYbLdHgw(i));
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public AccessibilityNodeInfoCompat mo5446RSAaYb(int i) {
            int i2 = i == 2 ? ExploreByTouchHelper.this.f5704YbLdHgwGPDjtfZsN : ExploreByTouchHelper.this.f5698DjtfZs;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return mo5445EcrQTnpuWeUzy(i2);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public boolean mo5449jtfZsNJMlC(int i, int i2, Bundle bundle) {
            return ExploreByTouchHelper.this.m5721zyhKq(i, i2, bundle);
        }
    }

    public ExploreByTouchHelper(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f5701lCixm = view;
        this.f5703puWeUzyhK = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (ViewCompat.m4987AaYbLdHgwGPDjtfZ(view) == 0) {
            ViewCompat.m4947AaYbLdH(view, 1);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int m5715EcrQTnpuWeU(int i) {
        if (i == 19) {
            return 33;
        }
        if (i == 21) {
            return 17;
        }
        if (i != 22) {
            return Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        }
        return 66;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static Rect m5716jtfZsNJMlC(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public AccessibilityNodeProviderCompat mo4768EcrQTnpuWeUzy(View view) {
        if (this.f5700fZsNJMl == null) {
            this.f5700fZsNJMl = new MyNodeProvider();
        }
        return this.f5700fZsNJMl;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m5717lCixm(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5703puWeUzyhK.isEnabled() || (parent = this.f5701lCixm.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM5747zyhKqkFVOX = m5747zyhKqkFVOX(i, 2048);
        AccessibilityEventCompat.m5311EcrQTnpuWeUzy(accessibilityEventM5747zyhKqkFVOX, i2);
        parent.requestSendAccessibilityEvent(this.f5701lCixm, accessibilityEventM5747zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void mo5718xb13f1487(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m5719EcrQTnpuWeU() {
        int i = this.f5698DjtfZs;
        return i != Integer.MIN_VALUE && mo5733OXoBRSAa(i, 16, null);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m5720OXoBRS(int i, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean m5721zyhKq(int i, int i2, Bundle bundle) {
        return i != -1 ? m5734YbLdHgwGPDjtfZsN(i, i2, bundle) : m5749Cixm(i2, bundle);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int m5722VOXoBRSAa() {
        return this.f5698DjtfZs;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m5723LdHgwGPDjtfZ(int i) {
        int i2 = this.f5702qkFVOXoB;
        if (i2 == i) {
            return;
        }
        this.f5702qkFVOXoB = i;
        m5750Cixm(i, 128);
        m5750Cixm(i2, 256);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public abstract int mo5724RSAaY(float f, float f2);

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public AccessibilityNodeInfoCompat m5725XoBRSAaYbLdHgw(int i) {
        return i == -1 ? m5727lCixm() : m5738ixm(i);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m5726zyhKqkFVO(int i) {
        m5717lCixm(i, 0);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final AccessibilityNodeInfoCompat m5727lCixm() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5316vIEcrQTnpuWeU = AccessibilityNodeInfoCompat.m5316vIEcrQTnpuWeU(this.f5701lCixm);
        ViewCompat.m4985ixm(this.f5701lCixm, accessibilityNodeInfoCompatM5316vIEcrQTnpuWeU);
        ArrayList arrayList = new ArrayList();
        mo5741LdHgwGPDjtfZsNJM(arrayList);
        if (accessibilityNodeInfoCompatM5316vIEcrQTnpuWeU.m5336EcrQTnpuWeU() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            accessibilityNodeInfoCompatM5316vIEcrQTnpuWeU.m5332RSAaYb(this.f5701lCixm, ((Integer) arrayList.get(i)).intValue());
        }
        return accessibilityNodeInfoCompatM5316vIEcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m5728eUzyhK(boolean z, int i, Rect rect) {
        int i2 = this.f5698DjtfZs;
        if (i2 != Integer.MIN_VALUE) {
            m5735RSAaYbLdHgwGP(i2);
        }
        if (z) {
            m5737Cixm(i, rect);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m5729ZsNJMlCixm(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f5701lCixm.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f5701lCixm.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m5730sNJMlCixm(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iM5715EcrQTnpuWeU = m5715EcrQTnpuWeU(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i < repeatCount && m5737Cixm(iM5715EcrQTnpuWeU, null)) {
                                    i++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                m5719EcrQTnpuWeU();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m5719EcrQTnpuWeU();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m5737Cixm(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m5737Cixm(1, null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final AccessibilityEvent m5731DjtfZsNJMl(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.f5701lCixm.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean m5732x6428a58a(int i) {
        int i2;
        if (!this.f5703puWeUzyhK.isEnabled() || !this.f5703puWeUzyhK.isTouchExplorationEnabled() || (i2 = this.f5704YbLdHgwGPDjtfZsN) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m5743zyhKq(i2);
        }
        this.f5704YbLdHgwGPDjtfZsN = i;
        this.f5701lCixm.invalidate();
        m5750Cixm(i, 32768);
        return true;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public abstract boolean mo5733OXoBRSAa(int i, int i2, Bundle bundle);

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m5734YbLdHgwGPDjtfZsN(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return m5742ixm(i);
        }
        if (i2 == 2) {
            return m5735RSAaYbLdHgwGP(i);
        }
        if (i2 != 64) {
            return i2 != 128 ? mo5733OXoBRSAa(i, i2, bundle) : m5743zyhKq(i);
        }
        return m5732x6428a58a(i);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m5735RSAaYbLdHgwGP(int i) {
        if (this.f5698DjtfZs != i) {
            return false;
        }
        this.f5698DjtfZs = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        mo5736sNJMlCixm(i, false);
        m5750Cixm(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void mo5736sNJMlCixm(int i, boolean z) {
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m5737Cixm(int i, Rect rect) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        SparseArrayCompat sparseArrayCompatM5751hKqkFVOX = m5751hKqkFVOX();
        int i2 = this.f5698DjtfZs;
        int iM2218puWeUzyhK = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = i2 == Integer.MIN_VALUE ? null : (AccessibilityNodeInfoCompat) sparseArrayCompatM5751hKqkFVOX.m2214RSAaYb(i2);
        if (i == 1 || i == 2) {
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m5760RSAaYb(sparseArrayCompatM5751hKqkFVOX, f5695EcrQTnpuWeU, f5696RSAaYbLdHgwGP, accessibilityNodeInfoCompat2, i, ViewCompat.m4974EcrQTnpuWeUz(this.f5701lCixm) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.f5698DjtfZs;
            if (i3 != Integer.MIN_VALUE) {
                m5739EcrQTnpuWeUz(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m5716jtfZsNJMlC(this.f5701lCixm, i, rect2);
            }
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m5765ixm(sparseArrayCompatM5751hKqkFVOX, f5695EcrQTnpuWeU, f5696RSAaYbLdHgwGP, accessibilityNodeInfoCompat2, rect2, i);
        }
        if (accessibilityNodeInfoCompat != null) {
            iM2218puWeUzyhK = sparseArrayCompatM5751hKqkFVOX.m2218puWeUzyhK(sparseArrayCompatM5751hKqkFVOX.m2221qkFVOXoBRSAaY(accessibilityNodeInfoCompat));
        }
        return m5742ixm(iM2218puWeUzyhK);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final AccessibilityNodeInfoCompat m5738ixm(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5320YbLdHgwG = AccessibilityNodeInfoCompat.m5320YbLdHgwG();
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5329fZsNJMlCixm(true);
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5369HgwGPDjtf(true);
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5333x30d4d93a("android.view.View");
        Rect rect = f5697zyhKq;
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5354kFVOXoBRSAaY(rect);
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5396JMlC(rect);
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5390Cixm(this.f5701lCixm);
        mo5748VOXoBRSAaYb(i, accessibilityNodeInfoCompatM5320YbLdHgwG);
        if (accessibilityNodeInfoCompatM5320YbLdHgwG.m5350RSAaY() == null && accessibilityNodeInfoCompatM5320YbLdHgwG.m5373ixm() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5368qkFVOXoB(this.f5707oBRSAaY);
        if (this.f5707oBRSAaY.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM5383YbLdHgwGPDjtfZsN = accessibilityNodeInfoCompatM5320YbLdHgwG.m5383YbLdHgwGPDjtfZsN();
        if ((iM5383YbLdHgwGPDjtfZsN & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM5383YbLdHgwGPDjtfZsN & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5337LdHgwGPDj(this.f5701lCixm.getContext().getPackageName());
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5384qkFVOXoBRSAaY(this.f5701lCixm, i);
        if (this.f5704YbLdHgwGPDjtfZsN == i) {
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5338Cixm(true);
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5380zyhKqkFVOX(128);
        } else {
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5338Cixm(false);
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5380zyhKqkFVOX(64);
        }
        boolean z = this.f5698DjtfZs == i;
        if (z) {
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5380zyhKqkFVOX(2);
        } else if (accessibilityNodeInfoCompatM5320YbLdHgwG.m5335xb13f1487()) {
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5380zyhKqkFVOX(1);
        }
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5407oBRSAaYbLdHgwGPD(z);
        this.f5701lCixm.getLocationOnScreen(this.f5706qkFVOXoBRSAaY);
        accessibilityNodeInfoCompatM5320YbLdHgwG.m5389zyhKq(this.f5699RSAaYb);
        if (this.f5699RSAaYb.equals(rect)) {
            accessibilityNodeInfoCompatM5320YbLdHgwG.m5368qkFVOXoB(this.f5699RSAaYb);
            if (accessibilityNodeInfoCompatM5320YbLdHgwG.f5517EcrQTnpuWeUzy != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5320YbLdHgwG2 = AccessibilityNodeInfoCompat.m5320YbLdHgwG();
                for (int i2 = accessibilityNodeInfoCompatM5320YbLdHgwG.f5517EcrQTnpuWeUzy; i2 != -1; i2 = accessibilityNodeInfoCompatM5320YbLdHgwG2.f5517EcrQTnpuWeUzy) {
                    accessibilityNodeInfoCompatM5320YbLdHgwG2.m5349puWeUzyh(this.f5701lCixm, -1);
                    accessibilityNodeInfoCompatM5320YbLdHgwG2.m5354kFVOXoBRSAaY(f5697zyhKq);
                    mo5748VOXoBRSAaYb(i2, accessibilityNodeInfoCompatM5320YbLdHgwG2);
                    accessibilityNodeInfoCompatM5320YbLdHgwG2.m5368qkFVOXoB(this.f5707oBRSAaY);
                    Rect rect2 = this.f5699RSAaYb;
                    Rect rect3 = this.f5707oBRSAaY;
                    rect2.offset(rect3.left, rect3.top);
                }
                accessibilityNodeInfoCompatM5320YbLdHgwG2.m5387MlCixm();
            }
            this.f5699RSAaYb.offset(this.f5706qkFVOXoBRSAaY[0] - this.f5701lCixm.getScrollX(), this.f5706qkFVOXoBRSAaY[1] - this.f5701lCixm.getScrollY());
        }
        if (this.f5701lCixm.getLocalVisibleRect(this.f5705jtfZsNJMlC)) {
            this.f5705jtfZsNJMlC.offset(this.f5706qkFVOXoBRSAaY[0] - this.f5701lCixm.getScrollX(), this.f5706qkFVOXoBRSAaY[1] - this.f5701lCixm.getScrollY());
            if (this.f5699RSAaYb.intersect(this.f5705jtfZsNJMlC)) {
                accessibilityNodeInfoCompatM5320YbLdHgwG.m5396JMlC(this.f5699RSAaYb);
                if (m5729ZsNJMlCixm(this.f5699RSAaYb)) {
                    accessibilityNodeInfoCompatM5320YbLdHgwG.m5382EcrQTnpuWeUzy(true);
                }
            }
        }
        return accessibilityNodeInfoCompatM5320YbLdHgwG;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m5739EcrQTnpuWeUz(int i, Rect rect) {
        m5725XoBRSAaYbLdHgw(i).m5368qkFVOXoB(rect);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m5740YbLdHgw(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public abstract void mo5741LdHgwGPDjtfZsNJM(List list);

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean m5742ixm(int i) {
        int i2;
        if ((!this.f5701lCixm.isFocused() && !this.f5701lCixm.requestFocus()) || (i2 = this.f5698DjtfZs) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m5735RSAaYbLdHgwGP(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.f5698DjtfZs = i;
        mo5736sNJMlCixm(i, true);
        m5750Cixm(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m5743zyhKq(int i) {
        if (this.f5704YbLdHgwGPDjtfZsN != i) {
            return false;
        }
        this.f5704YbLdHgwGPDjtfZsN = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f5701lCixm.invalidate();
        m5750Cixm(i, 65536);
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m5744AaYbLdHgwGPDjtfZ() {
        return this.f5704YbLdHgwGPDjtfZsN;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
        super.mo4777jtfZsNJMlC(view, accessibilityEvent);
        m5740YbLdHgw(accessibilityEvent);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m5745xm(MotionEvent motionEvent) {
        if (this.f5703puWeUzyhK.isEnabled() && this.f5703puWeUzyhK.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f5702qkFVOXoB == Integer.MIN_VALUE) {
                    return false;
                }
                m5723LdHgwGPDjtfZ(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
                return true;
            }
            int iMo5724RSAaY = mo5724RSAaY(motionEvent.getX(), motionEvent.getY());
            m5723LdHgwGPDjtfZ(iMo5724RSAaY);
            if (iMo5724RSAaY != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
        mo5718xb13f1487(accessibilityNodeInfoCompat);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final AccessibilityEvent m5746OXoBRSAaYbL(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw = m5725XoBRSAaYbLdHgw(i);
        accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5350RSAaY());
        accessibilityEventObtain.setContentDescription(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5373ixm());
        accessibilityEventObtain.setScrollable(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5363x6428a58a());
        accessibilityEventObtain.setPassword(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5402Cixm());
        accessibilityEventObtain.setEnabled(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5339OXoBRS());
        accessibilityEventObtain.setChecked(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5356eUzyhK());
        m5720OXoBRS(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(accessibilityNodeInfoCompatM5725XoBRSAaYbLdHgw.m5399zyhKqkFVOX());
        AccessibilityRecordCompat.m5452ixm(accessibilityEventObtain, this.f5701lCixm, i);
        accessibilityEventObtain.setPackageName(this.f5701lCixm.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final AccessibilityEvent m5747zyhKqkFVOX(int i, int i2) {
        return i != -1 ? m5746OXoBRSAaYbL(i, i2) : m5731DjtfZsNJMl(i2);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public abstract void mo5748VOXoBRSAaYb(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean m5749Cixm(int i, Bundle bundle) {
        return ViewCompat.m4951LdHgwGPDjtfZ(this.f5701lCixm, i, bundle);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m5750Cixm(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.f5703puWeUzyhK.isEnabled() || (parent = this.f5701lCixm.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f5701lCixm, m5747zyhKqkFVOX(i, i2));
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SparseArrayCompat m5751hKqkFVOX() {
        ArrayList arrayList = new ArrayList();
        mo5741LdHgwGPDjtfZsNJM(arrayList);
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        for (int i = 0; i < arrayList.size(); i++) {
            sparseArrayCompat.m2215lCixm(((Integer) arrayList.get(i)).intValue(), m5738ixm(((Integer) arrayList.get(i)).intValue()));
        }
        return sparseArrayCompat;
    }
}
