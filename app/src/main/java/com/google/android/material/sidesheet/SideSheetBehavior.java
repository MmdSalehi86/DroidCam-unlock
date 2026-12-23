package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1523zi;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.Ai;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0315Rf;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1028oi;
import com.dev47apps.obsdroidcam.C1097q5;
import com.dev47apps.obsdroidcam.E2;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.inmobi.ads.core.JI.hMPwF;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float f49474EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f49475DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ColorStateList f49476RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f49477fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f49478EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f49479lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public VelocityTracker f49480lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f49481sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public WeakReference f49482DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f49483RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f49484qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f49485ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public C1007o5 f49486ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f49487puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AbstractC1523zi f49488zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ViewDragHelper f49489YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f49490zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Set f49491AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ixm f49492jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public C1097q5 f49493xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f49494qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public WeakReference f49495OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f49496zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public C1028oi f49497oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ViewDragHelper.Callback f49498hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final int f49473EcrQTnpuWeUz = AbstractC1159re.side_sheet_accessibility_pane_title;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final int f49472VOXoBRSAa = AbstractC1249te.Widget_Material3_SideSheet;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f49500EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Runnable f49502ixm = new Runnable() { // from class: com.dev47apps.obsdroidcam.Hi
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.ixm.m46373zyhKqkFVOX(this.f16988hKqkFVOX);
            }
        };

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f49503zyhKqkFVOX;

        public ixm() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m46373zyhKqkFVOX(ixm ixmVar) {
            ixmVar.f49500EcrQTnpuWeUzy = false;
            if (SideSheetBehavior.this.f49489YbLdHgwGPDjtfZsN != null && SideSheetBehavior.this.f49489YbLdHgwGPDjtfZsN.m5795qkFVOXoB(true)) {
                ixmVar.m46374EcrQTnpuWeUzy(ixmVar.f49503zyhKqkFVOX);
            } else if (SideSheetBehavior.this.f49479lCixm == 2) {
                SideSheetBehavior.this.m46362bLdHgwGPDjtfZs(ixmVar.f49503zyhKqkFVOX);
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m46374EcrQTnpuWeUzy(int i) {
            if (SideSheetBehavior.this.f49495OXoBRSAaYbL == null || SideSheetBehavior.this.f49495OXoBRSAaYbL.get() == null) {
                return;
            }
            this.f49503zyhKqkFVOX = i;
            if (this.f49500EcrQTnpuWeUzy) {
                return;
            }
            ((View) SideSheetBehavior.this.f49495OXoBRSAaYbL.get()).postOnAnimation(this.f49502ixm);
            this.f49500EcrQTnpuWeUzy = true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends ViewDragHelper.Callback {
        public zyhKqkFVOX() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo5815EcrQTnpuWeUzy(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo5816DjtfZs(View view, float f, float f2) {
            int iM46344zyhKq = SideSheetBehavior.this.m46344zyhKq(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m46319fZsNJMlCix(view, iM46344zyhKq, sideSheetBehavior.m46345puWeUzyh());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo5817RSAaYb(View view) {
            return SideSheetBehavior.this.f49490zyhKq + SideSheetBehavior.this.m46356MlCixm();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo5818fZsNJMl(int i) {
            if (i == 1 && SideSheetBehavior.this.f49487puWeUzyhK) {
                SideSheetBehavior.this.m46362bLdHgwGPDjtfZs(1);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public boolean mo5820qkFVOXoB(View view, int i) {
            return (SideSheetBehavior.this.f49479lCixm == 1 || SideSheetBehavior.this.f49495OXoBRSAaYbL == null || SideSheetBehavior.this.f49495OXoBRSAaYbL.get() != view) ? false : true;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo5823zyhKqkFVOX(View view, int i, int i2) {
            return MathUtils.m4519EcrQTnpuWeUzy(i, SideSheetBehavior.this.f49488zyhKqkFVOX.mo17305jtfZsNJMlC(), SideSheetBehavior.this.f49488zyhKqkFVOX.mo17307oBRSAaY());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo5824YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM46353YbLdHgwG = SideSheetBehavior.this.m46353YbLdHgwG();
            if (viewM46353YbLdHgwG != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM46353YbLdHgwG.getLayoutParams()) != null) {
                SideSheetBehavior.this.f49488zyhKqkFVOX.mo17304zyhKq(marginLayoutParams, view.getLeft(), view.getRight());
                viewM46353YbLdHgwG.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m46357ixm(view, i);
        }
    }

    public SideSheetBehavior() {
        this.f49492jtfZsNJMlC = new ixm();
        this.f49487puWeUzyhK = true;
        this.f49479lCixm = 5;
        this.f49477fZsNJMl = 5;
        this.f49484qkFVOXoB = 0.1f;
        this.f49485ixm = -1;
        this.f49491AaYbLdHgwGPDjtfZ = new LinkedHashSet();
        this.f49498hKqkFVOX = new zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static /* synthetic */ void m46314lCixm(SideSheetBehavior sideSheetBehavior, int i) {
        View view = (View) sideSheetBehavior.f49495OXoBRSAaYbL.get();
        if (view != null) {
            sideSheetBehavior.m46319fZsNJMlCix(view, i, false);
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    private boolean m46316LdHgwGPDj() {
        if (this.f49489YbLdHgwGPDjtfZsN != null) {
            return this.f49487puWeUzyhK || this.f49479lCixm == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m46319fZsNJMlCix(View view, int i, boolean z) {
        if (!m46367oBRSAaYb(view, i, z)) {
            m46362bLdHgwGPDjtfZs(i);
        } else {
            m46362bLdHgwGPDjtfZs(2);
            this.f49492jtfZsNJMlC.m46374EcrQTnpuWeUzy(i);
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    private int m46320LdHgwGPDjtfZ(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static /* synthetic */ boolean m46322zyhKqkFVO(SideSheetBehavior sideSheetBehavior, int i, View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        sideSheetBehavior.m46334yhKqkFVOX(i);
        return true;
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    private void m46325hKqkFVO() {
        View view;
        WeakReference weakReference = this.f49495OXoBRSAaYbL;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.m4966Cixm(view, 262144);
        ViewCompat.m4966Cixm(view, 1048576);
        if (this.f49479lCixm != 5) {
            m46329qkFVOXoB(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5563hKqkFVOX, 5);
        }
        if (this.f49479lCixm != 3) {
            m46329qkFVOXoB(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5536sNJMlCixm, 3);
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    private void m46326x6428a58a(Context context) {
        if (this.f49497oBRSAaY == null) {
            return;
        }
        C1007o5 c1007o5 = new C1007o5(this.f49497oBRSAaY);
        this.f49486ixm = c1007o5;
        c1007o5.m20955zyhKq(context);
        ColorStateList colorStateList = this.f49476RSAaYb;
        if (colorStateList != null) {
            this.f49486ixm.m20973Cixm(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f49486ixm.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    private void m46329qkFVOXoB(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i) {
        ViewCompat.m4958SAaYbLdH(view, accessibilityActionCompat, null, m46332Cixm(i));
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    private void m46331sNJMlC(View view, Runnable runnable) {
        if (m46343AaYbLdH(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    private AccessibilityViewCommand m46332Cixm(final int i) {
        return new AccessibilityViewCommand() { // from class: com.dev47apps.obsdroidcam.Fi
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                return SideSheetBehavior.m46322zyhKqkFVO(this.f16868zyhKqkFVOX, i, view, commandArguments);
            }
        };
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int m46333vIEcrQTnpuWeU() {
        return this.f49488zyhKqkFVOX.mo17300ixm();
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m46334yhKqkFVOX(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.f49495OXoBRSAaYbL;
        if (weakReference == null || weakReference.get() == null) {
            m46362bLdHgwGPDjtfZs(i);
        } else {
            m46331sNJMlC((View) this.f49495OXoBRSAaYbL.get(), new Runnable() { // from class: com.dev47apps.obsdroidcam.Gi
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m46314lCixm(this.f16936hKqkFVOX, i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public int m46335RSAaYbLdHg() {
        return Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f49495OXoBRSAaYbL == null) {
            this.f49495OXoBRSAaYbL = new WeakReference(view);
            this.f49493xm = new C1097q5(view);
            C1007o5 c1007o5 = this.f49486ixm;
            if (c1007o5 != null) {
                view.setBackground(c1007o5);
                C1007o5 c1007o6 = this.f49486ixm;
                float elevation = this.f49494qkFVOXoBRSAaY;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c1007o6.m20947(elevation);
            } else {
                ColorStateList colorStateList = this.f49476RSAaYb;
                if (colorStateList != null) {
                    ViewCompat.m4933hKqkFVOXoB(view, colorStateList);
                }
            }
            m46369x9b5a29ab(view);
            m46325hKqkFVO();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            m46364Cixm(view);
        }
        m46361Cixm(view, i);
        if (this.f49489YbLdHgwGPDjtfZsN == null) {
            this.f49489YbLdHgwGPDjtfZsN = ViewDragHelper.m5773RSAaYbLdHgwGP(coordinatorLayout, this.f49498hKqkFVOX);
        }
        int iMo17306qkFVOXoBRSAaY = this.f49488zyhKqkFVOX.mo17306qkFVOXoBRSAaY(view);
        coordinatorLayout.m3426ZsNJMlCixm(view, i);
        this.f49483RSAaYbLdHgwGP = coordinatorLayout.getWidth();
        this.f49478EcrQTnpuWeU = this.f49488zyhKqkFVOX.mo17301puWeUzyhK(coordinatorLayout);
        this.f49490zyhKq = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f49496zyhKqkFVOX = marginLayoutParams != null ? this.f49488zyhKqkFVOX.mo17302zyhKqkFVOX(marginLayoutParams) : 0;
        ViewCompat.m4964YbLdHgwGPDjtfZsN(view, m46363VOXoBRSAaYb(iMo17306qkFVOXoBRSAaY, view));
        m46352xm(coordinatorLayout);
        Iterator it = this.f49491AaYbLdHgwGPDjtfZ.iterator();
        while (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
        }
        return true;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m46337hKqkFVOXoB() {
        CoordinatorLayout.LayoutParams layoutParamsM46360JMlC = m46360JMlC();
        return layoutParamsM46360JMlC != null && ((ViewGroup.MarginLayoutParams) layoutParamsM46360JMlC).rightMargin > 0;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m46338fZsNJMlCixm() {
        VelocityTracker velocityTracker = this.f49480lCixm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f49480lCixm = null;
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m46339EcrQTnpuW() {
        CoordinatorLayout.LayoutParams layoutParamsM46360JMlC = m46360JMlC();
        return layoutParamsM46360JMlC != null && ((ViewGroup.MarginLayoutParams) layoutParamsM46360JMlC).leftMargin > 0;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public float m46340() {
        return this.f49484qkFVOXoB;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final boolean m46341x30d4d93a(float f) {
        return this.f49488zyhKqkFVOX.mo17297fZsNJMl(f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo3451fZsNJMl() {
        super.mo3451fZsNJMl();
        this.f49495OXoBRSAaYbL = null;
        this.f49489YbLdHgwGPDjtfZsN = null;
        this.f49493xm = null;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int m46342Cixm() {
        return this.f49483RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m46343AaYbLdH(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final int m46344zyhKq(View view, float f, float f2) {
        if (m46341x30d4d93a(f)) {
            return 3;
        }
        if (m46359HgwGPDjtfZsNJMl(view, f)) {
            return (this.f49488zyhKqkFVOX.mo17295DjtfZs(f, f2) || this.f49488zyhKqkFVOX.mo17303YbLdHgwGPDjtfZsN(view)) ? 5 : 3;
        }
        if (f != 0.0f && Ai.m16957zyhKqkFVOX(f, f2)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m46333vIEcrQTnpuWeU()) < Math.abs(left - this.f49488zyhKqkFVOX.mo17296RSAaYb()) ? 3 : 5;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public boolean m46345puWeUzyh() {
        return true;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public ViewDragHelper m46346kFVOXoBRSAaY() {
        return this.f49489YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int m46347SAaYbLdH(int i) {
        if (i == 3) {
            return m46333vIEcrQTnpuWeU();
        }
        if (i == 5) {
            return this.f49488zyhKqkFVOX.mo17296RSAaYb();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m46348YbLdHgwGPDjtfZsN() {
        WeakReference weakReference = this.f49482DjtfZsNJMl;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f49482DjtfZsNJMl = null;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public float m46349Cixm() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m46320LdHgwGPDjtfZ(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), m46320LdHgwGPDjtfZ(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public void m46350HgwGPDjtf(int i) {
        this.f49485ixm = i;
        m46348YbLdHgwGPDjtfZsN();
        WeakReference weakReference = this.f49495OXoBRSAaYbL;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i == -1 || !view.isLaidOut()) {
                return;
            }
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final float m46351sNJMlCixm(float f, float f2) {
        return Math.abs(f - f2);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m46352xm(CoordinatorLayout coordinatorLayout) {
        int i;
        View viewFindViewById;
        if (this.f49482DjtfZsNJMl != null || (i = this.f49485ixm) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.f49482DjtfZsNJMl = new WeakReference(viewFindViewById);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public View m46353YbLdHgwG() {
        WeakReference weakReference = this.f49482DjtfZsNJMl;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m46354EcrQTnpuWeUzyhK(C1028oi c1028oi) {
        C1007o5 c1007o5 = this.f49486ixm;
        if (c1007o5 != null) {
            c1007o5.setShapeAppearanceModel(c1028oi);
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int m46355zyhK() {
        return this.f49478EcrQTnpuWeU;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        if (!m46358Cixm(view)) {
            this.f49475DjtfZs = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m46338fZsNJMlCixm();
        }
        if (this.f49480lCixm == null) {
            this.f49480lCixm = VelocityTracker.obtain();
        }
        this.f49480lCixm.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f49481sNJMlCixm = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f49475DjtfZs) {
            this.f49475DjtfZs = false;
            return false;
        }
        return (this.f49475DjtfZs || (viewDragHelper = this.f49489YbLdHgwGPDjtfZsN) == null || !viewDragHelper.m5782OXoBRS(motionEvent)) ? false : true;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int m46356MlCixm() {
        return this.f49496zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m46357ixm(View view, int i) {
        if (this.f49491AaYbLdHgwGPDjtfZ.isEmpty()) {
            return;
        }
        this.f49488zyhKqkFVOX.mo17294EcrQTnpuWeUzy(i);
        Iterator it = this.f49491AaYbLdHgwGPDjtfZ.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final boolean m46358Cixm(View view) {
        return (view.isShown() || ViewCompat.m4965RSAaYbLdHgwGP(view) != null) && this.f49487puWeUzyhK;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public void mo3469AaYbLdHgwGPDjtfZ(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = (EcrQTnpuWeUzy) parcelable;
        if (ecrQTnpuWeUzy.m5711zyhKqkFVOX() != null) {
            super.mo3469AaYbLdHgwGPDjtfZ(coordinatorLayout, view, ecrQTnpuWeUzy.m5711zyhKqkFVOX());
        }
        int i = ecrQTnpuWeUzy.f49499VOXoBRSAa;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.f49479lCixm = i;
        this.f49477fZsNJMl = i;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean m46359HgwGPDjtfZsNJMl(View view, float f) {
        return this.f49488zyhKqkFVOX.mo17299qkFVOXoB(view, f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo3472qkFVOXoBRSAaY(CoordinatorLayout.LayoutParams layoutParams) {
        super.mo3472qkFVOXoBRSAaY(layoutParams);
        this.f49495OXoBRSAaYbL = null;
        this.f49489YbLdHgwGPDjtfZsN = null;
        this.f49493xm = null;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final CoordinatorLayout.LayoutParams m46360JMlC() {
        View view;
        WeakReference weakReference = this.f49495OXoBRSAaYbL;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            return null;
        }
        return (CoordinatorLayout.LayoutParams) view.getLayoutParams();
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m46361Cixm(View view, int i) {
        m46336yhKqkFVOXoB(Gravity.getAbsoluteGravity(((CoordinatorLayout.LayoutParams) view.getLayoutParams()).f4482ixm, i) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public void m46362bLdHgwGPDjtfZs(int i) {
        View view;
        if (this.f49479lCixm == i) {
            return;
        }
        this.f49479lCixm = i;
        if (i == 3 || i == 5) {
            this.f49477fZsNJMl = i;
        }
        WeakReference weakReference = this.f49495OXoBRSAaYbL;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m46369x9b5a29ab(view);
        Iterator it = this.f49491AaYbLdHgwGPDjtfZ.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
        m46325hKqkFVO();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m46363VOXoBRSAaYb(int i, View view) {
        int i2 = this.f49479lCixm;
        if (i2 == 1 || i2 == 2) {
            return i - this.f49488zyhKqkFVOX.mo17306qkFVOXoBRSAaY(view);
        }
        if (i2 == 3) {
            return 0;
        }
        if (i2 == 5) {
            return this.f49488zyhKqkFVOX.mo17296RSAaYb();
        }
        throw new IllegalStateException("Unexpected value: " + this.f49479lCixm);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f49479lCixm == 1 && actionMasked == 0) {
            return true;
        }
        if (m46316LdHgwGPDj()) {
            this.f49489YbLdHgwGPDjtfZsN.m5777lCixm(motionEvent);
        }
        if (actionMasked == 0) {
            m46338fZsNJMlCixm();
        }
        if (this.f49480lCixm == null) {
            this.f49480lCixm = VelocityTracker.obtain();
        }
        this.f49480lCixm.addMovement(motionEvent);
        if (m46316LdHgwGPDj() && actionMasked == 2 && !this.f49475DjtfZs && m46368jtfZsNJMl(motionEvent)) {
            this.f49489YbLdHgwGPDjtfZsN.m5775EcrQTnpuWeUzy(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f49475DjtfZs;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m46364Cixm(View view) {
        if (ViewCompat.m4965RSAaYbLdHgwGP(view) == null) {
            ViewCompat.m4936EcrQTnpuW(view, view.getResources().getString(f49473EcrQTnpuWeUz));
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int m46365tfZsNJMlCixm() {
        return this.f49490zyhKq;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public void m46366oBRSAaYbLdHgwGPD(boolean z) {
        this.f49487puWeUzyhK = z;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m46367oBRSAaYb(View view, int i, boolean z) {
        int iM46347SAaYbLdH = m46347SAaYbLdH(i);
        ViewDragHelper viewDragHelperM46346kFVOXoBRSAaY = m46346kFVOXoBRSAaY();
        if (viewDragHelperM46346kFVOXoBRSAaY == null) {
            return false;
        }
        if (z) {
            return viewDragHelperM46346kFVOXoBRSAaY.m5800YbLdHgw(iM46347SAaYbLdH, view.getTop());
        }
        return viewDragHelperM46346kFVOXoBRSAaY.m5780xb13f1487(view, iM46347SAaYbLdH, view.getTop());
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final boolean m46368jtfZsNJMl(MotionEvent motionEvent) {
        return m46316LdHgwGPDj() && m46351sNJMlCixm((float) this.f49481sNJMlCixm, motionEvent.getX()) > ((float) this.f49489YbLdHgwGPDjtfZsN.m5799EcrQTnpuWeUz());
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m46369x9b5a29ab(View view) {
        int i = this.f49479lCixm == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public Parcelable mo3477hKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
        return new EcrQTnpuWeUzy(super.mo3477hKqkFVOX(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends AbsSavedState {
        public static final Parcelable.Creator<EcrQTnpuWeUzy> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f49499VOXoBRSAa;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new EcrQTnpuWeUzy(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy[] newArray(int i) {
                return new EcrQTnpuWeUzy[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy createFromParcel(Parcel parcel) {
                return new EcrQTnpuWeUzy(parcel, (ClassLoader) null);
            }
        }

        public EcrQTnpuWeUzy(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f49499VOXoBRSAa = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f49499VOXoBRSAa);
        }

        public EcrQTnpuWeUzy(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f49499VOXoBRSAa = sideSheetBehavior.f49479lCixm;
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m46336yhKqkFVOXoB(int i) {
        AbstractC1523zi abstractC1523zi = this.f49488zyhKqkFVOX;
        if (abstractC1523zi == null || abstractC1523zi.mo17298lCixm() != i) {
            if (i == 0) {
                this.f49488zyhKqkFVOX = new C0315Rf(this);
                if (this.f49497oBRSAaY == null || m46337hKqkFVOXoB()) {
                    return;
                }
                C1028oi.EcrQTnpuWeUzy ecrQTnpuWeUzyM21041sNJMlCixm = this.f49497oBRSAaY.m21041sNJMlCixm();
                ecrQTnpuWeUzyM21041sNJMlCixm.m21069EcrQTnpuWeU(0.0f).m21081EcrQTnpuWeUz(0.0f);
                m46354EcrQTnpuWeUzyhK(ecrQTnpuWeUzyM21041sNJMlCixm.m21078qkFVOXoB());
                return;
            }
            if (i == 1) {
                this.f49488zyhKqkFVOX = new E2(this);
                if (this.f49497oBRSAaY == null || m46339EcrQTnpuW()) {
                    return;
                }
                C1028oi.EcrQTnpuWeUzy ecrQTnpuWeUzyM21041sNJMlCixm2 = this.f49497oBRSAaY.m21041sNJMlCixm();
                ecrQTnpuWeUzyM21041sNJMlCixm2.m21087jtfZsNJMlC(0.0f).m21084xm(0.0f);
                m46354EcrQTnpuWeUzyhK(ecrQTnpuWeUzyM21041sNJMlCixm2.m21078qkFVOXoB());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + hMPwF.ynZMesC + "0 or 1.");
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49492jtfZsNJMlC = new ixm();
        this.f49487puWeUzyhK = true;
        this.f49479lCixm = 5;
        this.f49477fZsNJMl = 5;
        this.f49484qkFVOXoB = 0.1f;
        this.f49485ixm = -1;
        this.f49491AaYbLdHgwGPDjtfZ = new LinkedHashSet();
        this.f49498hKqkFVOX = new zyhKqkFVOX();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.SideSheetBehavior_Layout);
        int i = AbstractC1294ue.SideSheetBehavior_Layout_backgroundTint;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            this.f49476RSAaYb = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1294ue.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f49497oBRSAaY = C1028oi.m21035oBRSAaY(context, attributeSet, 0, f49472VOXoBRSAa).m21078qkFVOXoB();
        }
        int i2 = AbstractC1294ue.SideSheetBehavior_Layout_coplanarSiblingViewId;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            m46350HgwGPDjtf(typedArrayObtainStyledAttributes.getResourceId(i2, -1));
        }
        m46326x6428a58a(context);
        this.f49494qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getDimension(AbstractC1294ue.SideSheetBehavior_Layout_android_elevation, -1.0f);
        m46366oBRSAaYbLdHgwGPD(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f49474EcrQTnpuWeUzy = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
