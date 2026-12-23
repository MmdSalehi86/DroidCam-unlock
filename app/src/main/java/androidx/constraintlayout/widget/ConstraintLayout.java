package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static SharedValues f4154Cixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f4155lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f4156xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f4157OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public SparseArray f4158zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ConstraintSet f4159EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ConstraintWidgetContainer f4160VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f4161RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f4162XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f4163zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public HashMap f4164eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f4165ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f4166x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f4167OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ConstraintsChangedListener f4168YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f4169sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ConstraintLayoutStates f4170Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ArrayList f4171EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f4172YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f4173LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f4174ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f4175VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public Measurer f4176Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f4177jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public SparseArray f4178hKqkFVOX;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f4179zyhKqkFVOX;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f4179zyhKqkFVOX = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4179zyhKqkFVOX[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4179zyhKqkFVOX[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4179zyhKqkFVOX[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class Measurer implements BasicMeasure.Measurer {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4255EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f4256RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f4257ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ConstraintLayout f4259zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4260jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f4261qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4262oBRSAaY;

        public Measurer(ConstraintLayout constraintLayout) {
            this.f4259zyhKqkFVOX = constraintLayout;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final void mo2799EcrQTnpuWeUzy(ConstraintWidget constraintWidget, BasicMeasure.Measure measure) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.m2653Cixm() == 8 && !constraintWidget.m2558RSAaYbLdHg()) {
                measure.f3378oBRSAaY = 0;
                measure.f3376jtfZsNJMlC = 0;
                measure.f3377qkFVOXoBRSAaY = 0;
                return;
            }
            if (constraintWidget.m2608OXoBRSAa() == null) {
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f3375zyhKqkFVOX;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = measure.f3369EcrQTnpuWeUzy;
            int i2 = measure.f3373ixm;
            int i3 = measure.f3370RSAaYb;
            int i4 = this.f4255EcrQTnpuWeUzy + this.f4257ixm;
            int i5 = this.f4256RSAaYb;
            View view = (View) constraintWidget.m2617ixm();
            int[] iArr = AnonymousClass1.f4179zyhKqkFVOX;
            int i6 = iArr[dimensionBehaviour.ordinal()];
            if (i6 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
            } else if (i6 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4260jtfZsNJMlC, i5, -2);
            } else if (i6 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4260jtfZsNJMlC, i5 + constraintWidget.m2632LdHgwGPDjtfZsNJM(), -1);
            } else if (i6 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4260jtfZsNJMlC, i5, -2);
                boolean z = constraintWidget.f3238xm == 1;
                int i7 = measure.f3371fZsNJMl;
                if (i7 == BasicMeasure.Measure.f3366DjtfZs || i7 == BasicMeasure.Measure.f3367qkFVOXoB) {
                    boolean z2 = view.getMeasuredHeight() == constraintWidget.m2662hKqkFVOX();
                    if (measure.f3371fZsNJMl == BasicMeasure.Measure.f3367qkFVOXoB || !z || ((z && z2) || (view instanceof Placeholder) || constraintWidget.mo2516hKqkFVOXoB())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.m2606x6428a58a(), 1073741824);
                    }
                }
            }
            int i8 = iArr[dimensionBehaviour2.ordinal()];
            if (i8 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else if (i8 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4261qkFVOXoBRSAaY, i4, -2);
            } else if (i8 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4261qkFVOXoBRSAaY, i4 + constraintWidget.m2609YbLdHgwGPDjtfZsN(), -1);
            } else if (i8 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4261qkFVOXoBRSAaY, i4, -2);
                boolean z3 = constraintWidget.f3202sNJMlCixm == 1;
                int i9 = measure.f3371fZsNJMl;
                if (i9 == BasicMeasure.Measure.f3366DjtfZs || i9 == BasicMeasure.Measure.f3367qkFVOXoB) {
                    boolean z4 = view.getMeasuredWidth() == constraintWidget.m2606x6428a58a();
                    if (measure.f3371fZsNJMl == BasicMeasure.Measure.f3367qkFVOXoB || !z3 || ((z3 && z4) || (view instanceof Placeholder) || constraintWidget.mo2528jtfZsNJMl())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m2662hKqkFVOX(), 1073741824);
                    }
                }
            }
            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget.m2608OXoBRSAa();
            if (constraintWidgetContainer != null && Optimizer.m2767EcrQTnpuWeUzy(ConstraintLayout.this.f4165ZsNJMlCixm, 256) && view.getMeasuredWidth() == constraintWidget.m2606x6428a58a() && view.getMeasuredWidth() < constraintWidgetContainer.m2606x6428a58a() && view.getMeasuredHeight() == constraintWidget.m2662hKqkFVOX() && view.getMeasuredHeight() < constraintWidgetContainer.m2662hKqkFVOX() && view.getBaseline() == constraintWidget.m2649zyhKqkFVOX() && !constraintWidget.m2565EcrQTnpuW() && m3321RSAaYb(constraintWidget.m2654jtfZsNJMlC(), iMakeMeasureSpec, constraintWidget.m2606x6428a58a()) && m3321RSAaYb(constraintWidget.m2589zyhKqkFVO(), iMakeMeasureSpec2, constraintWidget.m2662hKqkFVOX())) {
                measure.f3378oBRSAaY = constraintWidget.m2606x6428a58a();
                measure.f3376jtfZsNJMlC = constraintWidget.m2662hKqkFVOX();
                measure.f3377qkFVOXoBRSAaY = constraintWidget.m2649zyhKqkFVOX();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z5 = dimensionBehaviour == dimensionBehaviour3;
            boolean z6 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z7 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z8 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z9 = z5 && constraintWidget.f3198SAaYbLdH > 0.0f;
            boolean z10 = z6 && constraintWidget.f3198SAaYbLdH > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i10 = measure.f3371fZsNJMl;
            if (i10 != BasicMeasure.Measure.f3366DjtfZs && i10 != BasicMeasure.Measure.f3367qkFVOXoB && z5 && constraintWidget.f3238xm == 0 && z6 && constraintWidget.f3202sNJMlCixm == 0) {
                i = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof androidx.constraintlayout.core.widgets.VirtualLayout)) {
                    ((VirtualLayout) view).mo2891AaYbLdHgwGPDjtfZ((androidx.constraintlayout.core.widgets.VirtualLayout) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.m2598TnpuWeUzyhK(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i11 = constraintWidget.f3256hKqkFVOX;
                iMax = i11 > 0 ? Math.max(i11, measuredWidth) : measuredWidth;
                int i12 = constraintWidget.f3217EcrQTnpuWeUz;
                if (i12 > 0) {
                    iMax = Math.min(i12, iMax);
                }
                int i13 = constraintWidget.f3191RSAaY;
                iMax2 = i13 > 0 ? Math.max(i13, measuredHeight) : measuredHeight;
                boolean z11 = z8;
                int i14 = constraintWidget.f3230LdHgwGPDjtfZsNJM;
                if (i14 > 0) {
                    iMax2 = Math.min(i14, iMax2);
                }
                if (!Optimizer.m2767EcrQTnpuWeUzy(ConstraintLayout.this.f4165ZsNJMlCixm, 1)) {
                    if (z9 && z7) {
                        iMax = (int) ((iMax2 * constraintWidget.f3198SAaYbLdH) + 0.5f);
                    } else if (z10 && z11) {
                        iMax2 = (int) ((iMax / constraintWidget.f3198SAaYbLdH) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    constraintWidget.m2598TnpuWeUzyhK(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i = -1;
            }
            boolean z12 = baseline != i;
            measure.f3372lCixm = (iMax == measure.f3373ixm && iMax2 == measure.f3370RSAaYb) ? false : true;
            if (layoutParams.f4230zyhK) {
                z12 = true;
            }
            if (z12 && baseline != -1 && constraintWidget.m2649zyhKqkFVOX() != baseline) {
                measure.f3372lCixm = true;
            }
            measure.f3378oBRSAaY = iMax;
            measure.f3376jtfZsNJMlC = iMax2;
            measure.f3374puWeUzyhK = z12;
            measure.f3377qkFVOXoBRSAaY = baseline;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean m3321RSAaYb(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m3322ixm(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f4255EcrQTnpuWeUzy = i3;
            this.f4257ixm = i4;
            this.f4256RSAaYb = i5;
            this.f4262oBRSAaY = i6;
            this.f4260jtfZsNJMlC = i;
            this.f4261qkFVOXoBRSAaY = i2;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final void mo2800zyhKqkFVOX() {
            int childCount = this.f4259zyhKqkFVOX.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f4259zyhKqkFVOX.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m3397zyhKqkFVOX(this.f4259zyhKqkFVOX);
                }
            }
            int size = this.f4259zyhKqkFVOX.f4171EcrQTnpuWeUz.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.f4259zyhKqkFVOX.f4171EcrQTnpuWeUz.get(i2)).m3290DjtfZsNJMl(this.f4259zyhKqkFVOX);
                }
            }
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4178hKqkFVOX = new SparseArray();
        this.f4171EcrQTnpuWeUz = new ArrayList(4);
        this.f4160VOXoBRSAa = new ConstraintWidgetContainer();
        this.f4161RSAaY = 0;
        this.f4173LdHgwGPDjtfZsNJM = 0;
        this.f4177jtfZsNJMlC = Integer.MAX_VALUE;
        this.f4163zyhKqkFVO = Integer.MAX_VALUE;
        this.f4155lCixm = true;
        this.f4165ZsNJMlCixm = 257;
        this.f4159EcrQTnpuWeU = null;
        this.f4170Cixm = null;
        this.f4162XoBRSAaYbLdHgw = -1;
        this.f4164eUzyhK = new HashMap();
        this.f4167OXoBRSAa = -1;
        this.f4172YbLdHgw = -1;
        this.f4157OXoBRS = -1;
        this.f4156xb13f1487 = -1;
        this.f4175VOXoBRSAaYb = 0;
        this.f4169sNJMlCixm = 0;
        this.f4158zyhKq = new SparseArray();
        this.f4176Cixm = new Measurer(this);
        this.f4166x6428a58a = 0;
        this.f4174ixm = 0;
        m3315zyhKqkFVOX(attributeSet, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static SharedValues getSharedValues() {
        if (f4154Cixm == null) {
            f4154Cixm = new SharedValues();
        }
        return f4154Cixm;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f4171EcrQTnpuWeUz;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((ConstraintHelper) this.f4171EcrQTnpuWeUz.get(i)).mo2894ixm(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        m3307DjtfZsNJMl();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f4163zyhKqkFVO;
    }

    public int getMaxWidth() {
        return this.f4177jtfZsNJMlC;
    }

    public int getMinHeight() {
        return this.f4173LdHgwGPDjtfZsNJM;
    }

    public int getMinWidth() {
        return this.f4161RSAaY;
    }

    public int getOptimizationLevel() {
        return this.f4160VOXoBRSAa.m2669EcrQTnpuWeUzy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f4218HgwGPDjtf;
            if ((childAt.getVisibility() != 8 || layoutParams.f4194Cixm || layoutParams.f4182RSAaYbLdHg || layoutParams.f4242JMlC || zIsInEditMode) && !layoutParams.f4205kFVOXoBRSAaY) {
                int iM2634ixm = constraintWidget.m2634ixm();
                int iM2655Cixm = constraintWidget.m2655Cixm();
                int iM2606x6428a58a = constraintWidget.m2606x6428a58a() + iM2634ixm;
                int iM2662hKqkFVOX = constraintWidget.m2662hKqkFVOX() + iM2655Cixm;
                childAt.layout(iM2634ixm, iM2655Cixm, iM2606x6428a58a, iM2662hKqkFVOX);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM2634ixm, iM2655Cixm, iM2606x6428a58a, iM2662hKqkFVOX);
                }
            }
        }
        int size = this.f4171EcrQTnpuWeUz.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((ConstraintHelper) this.f4171EcrQTnpuWeUz.get(i6)).mo2897OXoBRSAaYbL(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f4166x6428a58a == i) {
            int i3 = this.f4174ixm;
        }
        if (!this.f4155lCixm) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).isLayoutRequested()) {
                    this.f4155lCixm = true;
                    break;
                }
            }
        }
        this.f4166x6428a58a = i;
        this.f4174ixm = i2;
        this.f4160VOXoBRSAa.m2680xd142c30e(m3314OXoBRSAaYbL());
        if (this.f4155lCixm) {
            this.f4155lCixm = false;
            if (m3304VOXoBRSAa()) {
                this.f4160VOXoBRSAa.m2674Cixm();
            }
        }
        m3312xm(this.f4160VOXoBRSAa, this.f4165ZsNJMlCixm, i, i2);
        m3305lCixm(i, i2, this.f4160VOXoBRSAa.m2606x6428a58a(), this.f4160VOXoBRSAa.m2662hKqkFVOX(), this.f4160VOXoBRSAa.m2678EcrQTnpuWeU(), this.f4160VOXoBRSAa.m2691hKqkFVOXo());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget constraintWidgetM3302EcrQTnpuWeU = m3302EcrQTnpuWeU(view);
        if ((view instanceof Guideline) && !(constraintWidgetM3302EcrQTnpuWeU instanceof androidx.constraintlayout.core.widgets.Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.Guideline guideline = new androidx.constraintlayout.core.widgets.Guideline();
            layoutParams.f4218HgwGPDjtf = guideline;
            layoutParams.f4194Cixm = true;
            guideline.m2755sNJMlCixm(layoutParams.f4249tfZsNJMlCixm);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m3289sNJMlCixm();
            ((LayoutParams) view.getLayoutParams()).f4182RSAaYbLdHg = true;
            if (!this.f4171EcrQTnpuWeUz.contains(constraintHelper)) {
                this.f4171EcrQTnpuWeUz.add(constraintHelper);
            }
        }
        this.f4178hKqkFVOX.put(view.getId(), view);
        this.f4155lCixm = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f4178hKqkFVOX.remove(view.getId());
        this.f4160VOXoBRSAa.m2792oBRSAaYbLdHgwGPDj(m3302EcrQTnpuWeU(view));
        this.f4171EcrQTnpuWeUz.remove(view);
        this.f4155lCixm = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m3307DjtfZsNJMl();
        super.requestLayout();
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.f4159EcrQTnpuWeU = constraintSet;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f4178hKqkFVOX.remove(getId());
        super.setId(i);
        this.f4178hKqkFVOX.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f4163zyhKqkFVO) {
            return;
        }
        this.f4163zyhKqkFVO = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f4177jtfZsNJMlC) {
            return;
        }
        this.f4177jtfZsNJMlC = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f4173LdHgwGPDjtfZsNJM) {
            return;
        }
        this.f4173LdHgwGPDjtfZsNJM = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f4161RSAaY) {
            return;
        }
        this.f4161RSAaY = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.f4168YbLdHgwGPDjtfZsN = constraintsChangedListener;
        ConstraintLayoutStates constraintLayoutStates = this.f4170Cixm;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m3325ixm(constraintsChangedListener);
        }
    }

    public void setOptimizationLevel(int i) {
        this.f4165ZsNJMlCixm = i;
        this.f4160VOXoBRSAa.m2687xm(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m3301RSAaYb(boolean z, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        LayoutParams layoutParams2;
        ConstraintWidget constraintWidget6;
        float f;
        int i;
        layoutParams.m3319ixm();
        layoutParams.f4250oBRSAaYbLdHgwGPD = false;
        constraintWidget.m2602xad4fce11(view.getVisibility());
        if (layoutParams.f4205kFVOXoBRSAaY) {
            constraintWidget.m2627EcrQTnpuWeUzy(true);
            constraintWidget.m2602xad4fce11(8);
        }
        constraintWidget.m2559yhKqkFVOXoB(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).mo2892zyhKqkFVOX(constraintWidget, this.f4160VOXoBRSAa.m2689oBRSAaYbLdHgw());
        }
        if (layoutParams.f4194Cixm) {
            androidx.constraintlayout.core.widgets.Guideline guideline = (androidx.constraintlayout.core.widgets.Guideline) constraintWidget;
            int i2 = layoutParams.f4226qkFVOXoB;
            int i3 = layoutParams.f4185fZsNJMlCixm;
            float f2 = layoutParams.f4232sNJMlC;
            if (f2 != -1.0f) {
                guideline.m2756Cixm(f2);
                return;
            } else if (i2 != -1) {
                guideline.m2759hKqkFVOX(i2);
                return;
            } else {
                if (i3 != -1) {
                    guideline.m2757fZsNJMlCixm(i3);
                    return;
                }
                return;
            }
        }
        int i4 = layoutParams.f4187EcrQTnpuW;
        int i5 = layoutParams.f4184hKqkFVOXoB;
        int i6 = layoutParams.f4252jtfZsNJMl;
        int i7 = layoutParams.f4190x30d4d93a;
        int i8 = layoutParams.f4197AaYbLdH;
        int i9 = layoutParams.f4251oBRSAaYb;
        float f3 = layoutParams.f4221xm;
        int i10 = layoutParams.f4215RSAaYbLdHgwGP;
        if (i10 != -1) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) sparseArray.get(i10);
            if (constraintWidget7 != null) {
                constraintWidget.m2560DjtfZs(constraintWidget7, layoutParams.f4243zyhKqkFVOX, layoutParams.f4193EcrQTnpuWeU);
            }
            constraintWidget6 = constraintWidget;
            layoutParams2 = layoutParams;
        } else {
            if (i4 != -1) {
                ConstraintWidget constraintWidget8 = (ConstraintWidget) sparseArray.get(i4);
                if (constraintWidget8 != null) {
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                    constraintWidget.m2612Cixm(type, constraintWidget8, type, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i8);
                }
            } else if (i5 != -1 && (constraintWidget2 = (ConstraintWidget) sparseArray.get(i5)) != null) {
                constraintWidget.m2612Cixm(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i8);
            }
            if (i6 != -1) {
                ConstraintWidget constraintWidget9 = (ConstraintWidget) sparseArray.get(i6);
                if (constraintWidget9 != null) {
                    constraintWidget.m2612Cixm(ConstraintAnchor.Type.RIGHT, constraintWidget9, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i9);
                }
            } else if (i7 != -1 && (constraintWidget3 = (ConstraintWidget) sparseArray.get(i7)) != null) {
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.m2612Cixm(type2, constraintWidget3, type2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i9);
            }
            int i11 = layoutParams.f4228puWeUzyhK;
            if (i11 != -1) {
                ConstraintWidget constraintWidget10 = (ConstraintWidget) sparseArray.get(i11);
                if (constraintWidget10 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.m2612Cixm(type3, constraintWidget10, type3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f4210sNJMlCixm);
                }
            } else {
                int i12 = layoutParams.f4196lCixm;
                if (i12 != -1 && (constraintWidget4 = (ConstraintWidget) sparseArray.get(i12)) != null) {
                    constraintWidget.m2612Cixm(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f4210sNJMlCixm);
                }
            }
            int i13 = layoutParams.f4191fZsNJMl;
            if (i13 != -1) {
                ConstraintWidget constraintWidget11 = (ConstraintWidget) sparseArray.get(i13);
                if (constraintWidget11 != null) {
                    constraintWidget.m2612Cixm(ConstraintAnchor.Type.BOTTOM, constraintWidget11, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f4253hKqkFVOX);
                }
            } else {
                int i14 = layoutParams.f4231YbLdHgwGPDjtfZsN;
                if (i14 != -1 && (constraintWidget5 = (ConstraintWidget) sparseArray.get(i14)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.m2612Cixm(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f4253hKqkFVOX);
                }
            }
            int i15 = layoutParams.f4183DjtfZs;
            if (i15 != -1) {
                layoutParams2 = layoutParams;
                m3308EcrQTnpuWeUz(constraintWidget, layoutParams2, sparseArray, i15, ConstraintAnchor.Type.BASELINE);
            } else {
                layoutParams2 = layoutParams;
                int i16 = layoutParams2.f4217qkFVOXoB;
                if (i16 != -1) {
                    m3308EcrQTnpuWeUz(constraintWidget, layoutParams2, sparseArray, i16, ConstraintAnchor.Type.TOP);
                } else {
                    int i17 = layoutParams2.f4236zyhKq;
                    if (i17 != -1) {
                        m3308EcrQTnpuWeUz(constraintWidget, layoutParams2, sparseArray, i17, ConstraintAnchor.Type.BOTTOM);
                        constraintWidget6 = constraintWidget;
                    }
                    if (f3 >= 0.0f) {
                        constraintWidget6.m2661x9b5a29ab(f3);
                    }
                    f = layoutParams2.f4209ZsNJMlCixm;
                    if (f >= 0.0f) {
                        constraintWidget6.m2590NJMlC(f);
                    }
                }
            }
            constraintWidget6 = constraintWidget;
            if (f3 >= 0.0f) {
                constraintWidget6.m2661x9b5a29ab(f3);
            }
            f = layoutParams2.f4209ZsNJMlCixm;
            if (f >= 0.0f) {
                constraintWidget6.m2590NJMlC(f);
            }
        }
        if (z && ((i = layoutParams2.f4248Cixm) != -1 || layoutParams2.f4201LdHgwGPDjtfZ != -1)) {
            constraintWidget6.m2555GPDjtfZsNJMl(i, layoutParams2.f4201LdHgwGPDjtfZ);
        }
        if (layoutParams2.f4234MlCixm) {
            constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.m2607xb182ba07(((ViewGroup.MarginLayoutParams) layoutParams2).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -2) {
                constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -1) {
            if (layoutParams2.f4225YbLdHgwG) {
                constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT).f3147qkFVOXoBRSAaY = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            constraintWidget6.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT).f3147qkFVOXoBRSAaY = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        } else {
            constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.m2607xb182ba07(0);
        }
        if (layoutParams2.f4208SAaYbLdH) {
            constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget6.m2625EcrQTnpuWeUzyhK(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
            if (layoutParams2.f4181vIEcrQTnpuWeU) {
                constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget6.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP).f3147qkFVOXoBRSAaY = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
            constraintWidget6.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).f3147qkFVOXoBRSAaY = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        } else {
            constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget6.m2625EcrQTnpuWeUzyhK(0);
        }
        constraintWidget6.m2557yhKqkFVOX(layoutParams2.f4199EcrQTnpuWeU);
        constraintWidget6.m2569lCixm(layoutParams2.f4207eUzyhK);
        constraintWidget6.m2562lCixm(layoutParams2.f4213OXoBRSAa);
        constraintWidget6.m2604zyhKq(layoutParams2.f4227YbLdHgw);
        constraintWidget6.m2640sNJMlCixm(layoutParams2.f4195OXoBRS);
        constraintWidget6.m2593vIEcrQTnpuWeUz(layoutParams2.f4216Cixm);
        constraintWidget6.m2591tfZsNJ(layoutParams2.f4192xb13f1487, layoutParams2.f4219sNJMlCixm, layoutParams2.f4214YbLdHgwGPDjtfZsN, layoutParams2.f4212x6428a58a);
        constraintWidget6.m2658OXoBRSAaYbLdHg(layoutParams2.f4245VOXoBRSAaYb, layoutParams2.f4198zyhKq, layoutParams2.f4246Cixm, layoutParams2.f4235ixm);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final ConstraintWidget m3302EcrQTnpuWeU(View view) {
        if (view == this) {
            return this.f4160VOXoBRSAa;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f4218HgwGPDjtf;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f4218HgwGPDjtf;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public View m3303lCixm(int i) {
        return (View) this.f4178hKqkFVOX.get(i);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m3304VOXoBRSAa() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            m3306sNJMlCixm();
        }
        return z;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m3305lCixm(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        Measurer measurer = this.f4176Cixm;
        int i5 = measurer.f4262oBRSAaY;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + measurer.f4256RSAaYb, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.f4177jtfZsNJMlC, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f4163zyhKqkFVO, iResolveSizeAndState2);
        if (z) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z2) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f4167OXoBRSAa = iMin;
        this.f4172YbLdHgw = iMin2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m3306sNJMlCixm() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintWidget constraintWidgetM3302EcrQTnpuWeU = m3302EcrQTnpuWeU(getChildAt(i));
            if (constraintWidgetM3302EcrQTnpuWeU != null) {
                constraintWidgetM3302EcrQTnpuWeU.mo2623qkFVOXoB();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m3310AaYbLdHgwGPDjtfZ(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m3309puWeUzyhK(childAt.getId()).m2646Cixm(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f4162XoBRSAaYbLdHgw != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.f4162XoBRSAaYbLdHgw && (childAt2 instanceof Constraints)) {
                    this.f4159EcrQTnpuWeU = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        ConstraintSet constraintSet = this.f4159EcrQTnpuWeU;
        if (constraintSet != null) {
            constraintSet.m3362YbLdHgwGPDjtfZsN(this, true);
        }
        this.f4160VOXoBRSAa.m2791xa7fb02d5();
        int size = this.f4171EcrQTnpuWeUz.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                ((ConstraintHelper) this.f4171EcrQTnpuWeUz.get(i4)).m3296xm(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m3396EcrQTnpuWeUzy(this);
            }
        }
        this.f4158zyhKq.clear();
        this.f4158zyhKq.put(0, this.f4160VOXoBRSAa);
        this.f4158zyhKq.put(getId(), this.f4160VOXoBRSAa);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.f4158zyhKq.put(childAt4.getId(), m3302EcrQTnpuWeU(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            ConstraintWidget constraintWidgetM3302EcrQTnpuWeU2 = m3302EcrQTnpuWeU(childAt5);
            if (constraintWidgetM3302EcrQTnpuWeU2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f4160VOXoBRSAa.m2790EcrQTnpuWeUzy(constraintWidgetM3302EcrQTnpuWeU2);
                m3301RSAaYb(zIsInEditMode, childAt5, constraintWidgetM3302EcrQTnpuWeU2, layoutParams, this.f4158zyhKq);
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m3307DjtfZsNJMl() {
        this.f4155lCixm = true;
        this.f4167OXoBRSAa = -1;
        this.f4172YbLdHgw = -1;
        this.f4157OXoBRS = -1;
        this.f4156xb13f1487 = -1;
        this.f4175VOXoBRSAaYb = 0;
        this.f4169sNJMlCixm = 0;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo3057ixm(int i) {
        this.f4170Cixm = new ConstraintLayoutStates(getContext(), this, i);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m3308EcrQTnpuWeUz(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray, int i, ConstraintAnchor.Type type) {
        View view = (View) this.f4178hKqkFVOX.get(i);
        ConstraintWidget constraintWidget2 = (ConstraintWidget) sparseArray.get(i);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f4230zyhK = true;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f4230zyhK = true;
            layoutParams2.f4218HgwGPDjtf.m2600hKqkFVO(true);
        }
        constraintWidget.mo2572EcrQTnpuWeU(type2).m2534EcrQTnpuWeUzy(constraintWidget2.mo2572EcrQTnpuWeU(type), layoutParams.f4233LdHgwGPDjtfZsNJM, layoutParams.f4202RSAaY, true);
        constraintWidget.m2600hKqkFVO(true);
        constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP).m2553zyhKqkFVOX();
        constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2553zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ConstraintWidget m3309puWeUzyhK(int i) {
        if (i == 0) {
            return this.f4160VOXoBRSAa;
        }
        View viewFindViewById = (View) this.f4178hKqkFVOX.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f4160VOXoBRSAa;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).f4218HgwGPDjtf;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m3310AaYbLdHgwGPDjtfZ(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f4164eUzyhK == null) {
                this.f4164eUzyhK = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f4164eUzyhK.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m3312xm(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i5 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f4176Cixm.m3322ixm(i2, i3, iMax, iMax2, paddingWidth, i5);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (m3314OXoBRSAaYbL()) {
                i4 = iMax4;
            }
            int i6 = size - paddingWidth;
            int i7 = size2 - i5;
            m3317hKqkFVOX(constraintWidgetContainer, mode, i6, mode2, i7);
            constraintWidgetContainer.m2672YbLdHgwGPDjtf(i, mode, i6, mode2, i7, this.f4167OXoBRSAa, this.f4172YbLdHgw, i4, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i4 = iMax3;
        int i8 = size - paddingWidth;
        int i9 = size2 - i5;
        m3317hKqkFVOX(constraintWidgetContainer, mode, i8, mode2, i9);
        constraintWidgetContainer.m2672YbLdHgwGPDjtf(i, mode, i8, mode2, i9, this.f4167OXoBRSAa, this.f4172YbLdHgw, i4, iMax);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Object m3313qkFVOXoBRSAaY(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f4164eUzyhK;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f4164eUzyhK.get(str);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m3314OXoBRSAaYbL() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m3315zyhKqkFVOX(AttributeSet attributeSet, int i, int i2) {
        this.f4160VOXoBRSAa.m2559yhKqkFVOXoB(this);
        this.f4160VOXoBRSAa.m2664GPDjtfZsN(this.f4176Cixm);
        this.f4178hKqkFVOX.put(getId(), this);
        this.f4159EcrQTnpuWeU = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f4161RSAaY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4161RSAaY);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f4173LdHgwGPDjtfZsNJM = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4173LdHgwGPDjtfZsNJM);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f4177jtfZsNJMlC = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4177jtfZsNJMlC);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f4163zyhKqkFVO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4163zyhKqkFVO);
                } else if (index == R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f4165ZsNJMlCixm = typedArrayObtainStyledAttributes.getInt(index, this.f4165ZsNJMlCixm);
                } else if (index == R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo3057ixm(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f4170Cixm = null;
                        }
                    }
                } else if (index == R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.f4159EcrQTnpuWeU = constraintSet;
                        constraintSet.m3349VOXoBRSAa(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f4159EcrQTnpuWeU = null;
                    }
                    this.f4162XoBRSAaYbLdHgw = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f4160VOXoBRSAa.m2687xm(this.f4165ZsNJMlCixm);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r2v3 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
  (r2v0 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m3317hKqkFVOX(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        Measurer measurer = this.f4176Cixm;
        int i5 = measurer.f4262oBRSAaY;
        int i6 = measurer.f4256RSAaYb;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.f4161RSAaY);
            }
        } else if (i == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i2 = childCount == 0 ? Math.max(0, this.f4161RSAaY) : 0;
        } else if (i != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
        } else {
            i2 = Math.min(this.f4177jtfZsNJMlC - i6, i2);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i3 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.f4173LdHgwGPDjtfZsNJM);
            }
        } else if (i3 == 0) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.f4173LdHgwGPDjtfZsNJM);
            } else {
                i4 = 0;
            }
        } else if (i3 != 1073741824) {
            i4 = 0;
        } else {
            i4 = Math.min(this.f4163zyhKqkFVO - i5, i4);
        }
        if (i2 != constraintWidgetContainer.m2606x6428a58a() || i4 != constraintWidgetContainer.m2662hKqkFVOX()) {
            constraintWidgetContainer.m2681bLdHgwGPD();
        }
        constraintWidgetContainer.m2620hKqkFVOXoB(0);
        constraintWidgetContainer.m2575xb6ca75cb(0);
        constraintWidgetContainer.m2601XoBRSAaYbLdH(this.f4177jtfZsNJMlC - i6);
        constraintWidgetContainer.m2628npuWeUzy(this.f4163zyhKqkFVO - i5);
        constraintWidgetContainer.m2637(0);
        constraintWidgetContainer.m2610RSAaYbLdHgwGPDjt(0);
        constraintWidgetContainer.m2630qkFVOXoBRSAaY(dimensionBehaviour);
        constraintWidgetContainer.m2607xb182ba07(i2);
        constraintWidgetContainer.m2643sNJMlCi(dimensionBehaviour2);
        constraintWidgetContainer.m2625EcrQTnpuWeUzyhK(i4);
        constraintWidgetContainer.m2637(this.f4161RSAaY - i6);
        constraintWidgetContainer.m2610RSAaYbLdHgwGPDjt(this.f4173LdHgwGPDjtfZsNJM - i5);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4178hKqkFVOX = new SparseArray();
        this.f4171EcrQTnpuWeUz = new ArrayList(4);
        this.f4160VOXoBRSAa = new ConstraintWidgetContainer();
        this.f4161RSAaY = 0;
        this.f4173LdHgwGPDjtfZsNJM = 0;
        this.f4177jtfZsNJMlC = Integer.MAX_VALUE;
        this.f4163zyhKqkFVO = Integer.MAX_VALUE;
        this.f4155lCixm = true;
        this.f4165ZsNJMlCixm = 257;
        this.f4159EcrQTnpuWeU = null;
        this.f4170Cixm = null;
        this.f4162XoBRSAaYbLdHgw = -1;
        this.f4164eUzyhK = new HashMap();
        this.f4167OXoBRSAa = -1;
        this.f4172YbLdHgw = -1;
        this.f4157OXoBRS = -1;
        this.f4156xb13f1487 = -1;
        this.f4175VOXoBRSAaYb = 0;
        this.f4169sNJMlCixm = 0;
        this.f4158zyhKq = new SparseArray();
        this.f4176Cixm = new Measurer(this);
        this.f4166x6428a58a = 0;
        this.f4174ixm = 0;
        m3315zyhKqkFVOX(attributeSet, i, 0);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4180EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public boolean f4181vIEcrQTnpuWeU;

        /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
        public boolean f4182RSAaYbLdHg;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f4183DjtfZs;

        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
        public int f4184hKqkFVOXoB;

        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
        public int f4185fZsNJMlCixm;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public float f4186lCixm;

        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
        public int f4187EcrQTnpuW;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f4188RSAaYb;

        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
        public String f4189;

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public int f4190x30d4d93a;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f4191fZsNJMl;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public int f4192xb13f1487;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f4193EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
        public boolean f4194Cixm;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public int f4195OXoBRS;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4196lCixm;

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public int f4197AaYbLdH;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public int f4198zyhKq;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public String f4199EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f4200VOXoBRSAa;

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public int f4201LdHgwGPDjtfZ;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f4202RSAaY;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public int f4203XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean f4204zyhKqkFVO;

        /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
        public boolean f4205kFVOXoBRSAaY;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f4206lCixm;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public float f4207eUzyhK;

        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
        public boolean f4208SAaYbLdH;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public float f4209ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public int f4210sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f4211DjtfZsNJMl;

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public float f4212x6428a58a;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public float f4213OXoBRSAa;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public int f4214YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f4215RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public int f4216Cixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f4217qkFVOXoB;

        /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
        public ConstraintWidget f4218HgwGPDjtf;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public int f4219sNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public float f4220Cixm;

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public float f4221xm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f4222ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f4223ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f4224EcrQTnpuWeUz;

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public boolean f4225YbLdHgwG;

        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
        public int f4226qkFVOXoB;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public int f4227YbLdHgw;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f4228puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4229zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
        public boolean f4230zyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f4231YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
        public float f4232sNJMlC;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f4233LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
        public boolean f4234MlCixm;

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public float f4235ixm;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f4236zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public int f4237AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4238jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int f4239xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f4240qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f4241OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public boolean f4242JMlC;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public float f4243zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4244oBRSAaY;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public int f4245VOXoBRSAaYb;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public int f4246Cixm;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public boolean f4247jtfZsNJMlC;

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public int f4248Cixm;

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public int f4249tfZsNJMlCixm;

        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
        public boolean f4250oBRSAaYbLdHgwGPD;

        /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
        public int f4251oBRSAaYb;

        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
        public int f4252jtfZsNJMl;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f4253hKqkFVOX;

        public static class Table {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static final SparseIntArray f4254zyhKqkFVOX;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f4254zyhKqkFVOX = sparseIntArray;
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(R.styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }

            private Table() {
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4229zyhKqkFVOX = -1;
            this.f4180EcrQTnpuWeUzy = -1;
            this.f4223ixm = -1.0f;
            this.f4188RSAaYb = -1;
            this.f4244oBRSAaY = -1;
            this.f4238jtfZsNJMlC = -1;
            this.f4240qkFVOXoBRSAaY = -1;
            this.f4228puWeUzyhK = -1;
            this.f4196lCixm = -1;
            this.f4191fZsNJMl = -1;
            this.f4231YbLdHgwGPDjtfZsN = -1;
            this.f4183DjtfZs = -1;
            this.f4217qkFVOXoB = -1;
            this.f4236zyhKq = -1;
            this.f4215RSAaYbLdHgwGP = -1;
            this.f4193EcrQTnpuWeU = 0;
            this.f4243zyhKqkFVOX = 0.0f;
            this.f4241OXoBRSAaYbL = -1;
            this.f4211DjtfZsNJMl = -1;
            this.f4222ixm = -1;
            this.f4206lCixm = -1;
            this.f4239xm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4210sNJMlCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4237AaYbLdHgwGPDjtfZ = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4253hKqkFVOX = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4224EcrQTnpuWeUz = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4200VOXoBRSAa = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4202RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4233LdHgwGPDjtfZsNJM = 0;
            this.f4247jtfZsNJMlC = true;
            this.f4204zyhKqkFVO = true;
            this.f4186lCixm = 0.5f;
            this.f4209ZsNJMlCixm = 0.5f;
            this.f4199EcrQTnpuWeU = null;
            this.f4220Cixm = 0.0f;
            this.f4203XoBRSAaYbLdHgw = 1;
            this.f4207eUzyhK = -1.0f;
            this.f4213OXoBRSAa = -1.0f;
            this.f4227YbLdHgw = 0;
            this.f4195OXoBRS = 0;
            this.f4192xb13f1487 = 0;
            this.f4245VOXoBRSAaYb = 0;
            this.f4219sNJMlCixm = 0;
            this.f4198zyhKq = 0;
            this.f4214YbLdHgwGPDjtfZsN = 0;
            this.f4246Cixm = 0;
            this.f4212x6428a58a = 1.0f;
            this.f4235ixm = 1.0f;
            this.f4248Cixm = -1;
            this.f4201LdHgwGPDjtfZ = -1;
            this.f4249tfZsNJMlCixm = -1;
            this.f4225YbLdHgwG = false;
            this.f4181vIEcrQTnpuWeU = false;
            this.f4189 = null;
            this.f4216Cixm = 0;
            this.f4234MlCixm = true;
            this.f4208SAaYbLdH = true;
            this.f4230zyhK = false;
            this.f4194Cixm = false;
            this.f4182RSAaYbLdHg = false;
            this.f4205kFVOXoBRSAaY = false;
            this.f4242JMlC = false;
            this.f4187EcrQTnpuW = -1;
            this.f4184hKqkFVOXoB = -1;
            this.f4252jtfZsNJMl = -1;
            this.f4190x30d4d93a = -1;
            this.f4197AaYbLdH = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4251oBRSAaYb = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4221xm = 0.5f;
            this.f4218HgwGPDjtf = new ConstraintWidget();
            this.f4250oBRSAaYbLdHgwGPD = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = Table.f4254zyhKqkFVOX.get(index);
                switch (i2) {
                    case 1:
                        this.f4249tfZsNJMlCixm = typedArrayObtainStyledAttributes.getInt(index, this.f4249tfZsNJMlCixm);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4215RSAaYbLdHgwGP);
                        this.f4215RSAaYbLdHgwGP = resourceId;
                        if (resourceId == -1) {
                            this.f4215RSAaYbLdHgwGP = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f4193EcrQTnpuWeU = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4193EcrQTnpuWeU);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.f4243zyhKqkFVOX) % 360.0f;
                        this.f4243zyhKqkFVOX = f;
                        if (f < 0.0f) {
                            this.f4243zyhKqkFVOX = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f4229zyhKqkFVOX = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4229zyhKqkFVOX);
                        break;
                    case 6:
                        this.f4180EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4180EcrQTnpuWeUzy);
                        break;
                    case 7:
                        this.f4223ixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4223ixm);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4188RSAaYb);
                        this.f4188RSAaYb = resourceId2;
                        if (resourceId2 == -1) {
                            this.f4188RSAaYb = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4244oBRSAaY);
                        this.f4244oBRSAaY = resourceId3;
                        if (resourceId3 == -1) {
                            this.f4244oBRSAaY = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4238jtfZsNJMlC);
                        this.f4238jtfZsNJMlC = resourceId4;
                        if (resourceId4 == -1) {
                            this.f4238jtfZsNJMlC = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4240qkFVOXoBRSAaY);
                        this.f4240qkFVOXoBRSAaY = resourceId5;
                        if (resourceId5 == -1) {
                            this.f4240qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4228puWeUzyhK);
                        this.f4228puWeUzyhK = resourceId6;
                        if (resourceId6 == -1) {
                            this.f4228puWeUzyhK = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4196lCixm);
                        this.f4196lCixm = resourceId7;
                        if (resourceId7 == -1) {
                            this.f4196lCixm = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4191fZsNJMl);
                        this.f4191fZsNJMl = resourceId8;
                        if (resourceId8 == -1) {
                            this.f4191fZsNJMl = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4231YbLdHgwGPDjtfZsN);
                        this.f4231YbLdHgwGPDjtfZsN = resourceId9;
                        if (resourceId9 == -1) {
                            this.f4231YbLdHgwGPDjtfZsN = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4183DjtfZs);
                        this.f4183DjtfZs = resourceId10;
                        if (resourceId10 == -1) {
                            this.f4183DjtfZs = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4241OXoBRSAaYbL);
                        this.f4241OXoBRSAaYbL = resourceId11;
                        if (resourceId11 == -1) {
                            this.f4241OXoBRSAaYbL = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4211DjtfZsNJMl);
                        this.f4211DjtfZsNJMl = resourceId12;
                        if (resourceId12 == -1) {
                            this.f4211DjtfZsNJMl = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4222ixm);
                        this.f4222ixm = resourceId13;
                        if (resourceId13 == -1) {
                            this.f4222ixm = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4206lCixm);
                        this.f4206lCixm = resourceId14;
                        if (resourceId14 == -1) {
                            this.f4206lCixm = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f4239xm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4239xm);
                        break;
                    case 22:
                        this.f4210sNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4210sNJMlCixm);
                        break;
                    case 23:
                        this.f4237AaYbLdHgwGPDjtfZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4237AaYbLdHgwGPDjtfZ);
                        break;
                    case 24:
                        this.f4253hKqkFVOX = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4253hKqkFVOX);
                        break;
                    case 25:
                        this.f4224EcrQTnpuWeUz = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4224EcrQTnpuWeUz);
                        break;
                    case 26:
                        this.f4200VOXoBRSAa = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4200VOXoBRSAa);
                        break;
                    case 27:
                        this.f4225YbLdHgwG = typedArrayObtainStyledAttributes.getBoolean(index, this.f4225YbLdHgwG);
                        break;
                    case 28:
                        this.f4181vIEcrQTnpuWeU = typedArrayObtainStyledAttributes.getBoolean(index, this.f4181vIEcrQTnpuWeU);
                        break;
                    case 29:
                        this.f4186lCixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4186lCixm);
                        break;
                    case 30:
                        this.f4209ZsNJMlCixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4209ZsNJMlCixm);
                        break;
                    case 31:
                        int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f4192xb13f1487 = i3;
                        if (i3 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f4245VOXoBRSAaYb = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f4219sNJMlCixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4219sNJMlCixm);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f4219sNJMlCixm) == -2) {
                                this.f4219sNJMlCixm = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f4214YbLdHgwGPDjtfZsN = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4214YbLdHgwGPDjtfZsN);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f4214YbLdHgwGPDjtfZsN) == -2) {
                                this.f4214YbLdHgwGPDjtfZsN = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f4212x6428a58a = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f4212x6428a58a));
                        this.f4192xb13f1487 = 2;
                        break;
                    case 36:
                        try {
                            this.f4198zyhKq = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4198zyhKq);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f4198zyhKq) == -2) {
                                this.f4198zyhKq = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f4246Cixm = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4246Cixm);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f4246Cixm) == -2) {
                                this.f4246Cixm = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f4235ixm = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f4235ixm));
                        this.f4245VOXoBRSAaYb = 2;
                        break;
                    default:
                        switch (i2) {
                            case 44:
                                ConstraintSet.m3331lCixm(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f4207eUzyhK = typedArrayObtainStyledAttributes.getFloat(index, this.f4207eUzyhK);
                                break;
                            case 46:
                                this.f4213OXoBRSAa = typedArrayObtainStyledAttributes.getFloat(index, this.f4213OXoBRSAa);
                                break;
                            case 47:
                                this.f4227YbLdHgw = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f4195OXoBRS = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f4248Cixm = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4248Cixm);
                                break;
                            case 50:
                                this.f4201LdHgwGPDjtfZ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4201LdHgwGPDjtfZ);
                                break;
                            case 51:
                                this.f4189 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4217qkFVOXoB);
                                this.f4217qkFVOXoB = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f4217qkFVOXoB = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4236zyhKq);
                                this.f4236zyhKq = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f4236zyhKq = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f4233LdHgwGPDjtfZsNJM = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4233LdHgwGPDjtfZsNJM);
                                break;
                            case 55:
                                this.f4202RSAaY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f4202RSAaY);
                                break;
                            default:
                                switch (i2) {
                                    case 64:
                                        ConstraintSet.m3344jtfZsNJMlC(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f4247jtfZsNJMlC = true;
                                        break;
                                    case 65:
                                        ConstraintSet.m3344jtfZsNJMlC(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f4204zyhKqkFVO = true;
                                        break;
                                    case 66:
                                        this.f4216Cixm = typedArrayObtainStyledAttributes.getInt(index, this.f4216Cixm);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m3319ixm();
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:36:0x0076  */
        /* JADX WARN: Code duplicated, block: B:37:0x007e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x0080  */
        /* JADX WARN: Code duplicated, block: B:39:0x0087 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0089  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i);
            boolean z = false;
            boolean z2 = 1 == getLayoutDirection();
            this.f4252jtfZsNJMl = -1;
            this.f4190x30d4d93a = -1;
            this.f4187EcrQTnpuW = -1;
            this.f4184hKqkFVOXoB = -1;
            this.f4197AaYbLdH = this.f4239xm;
            this.f4251oBRSAaYb = this.f4237AaYbLdHgwGPDjtfZ;
            float f = this.f4186lCixm;
            this.f4221xm = f;
            int i8 = this.f4229zyhKqkFVOX;
            this.f4226qkFVOXoB = i8;
            int i9 = this.f4180EcrQTnpuWeUzy;
            this.f4185fZsNJMlCixm = i9;
            float f2 = this.f4223ixm;
            this.f4232sNJMlC = f2;
            if (z2) {
                int i10 = this.f4241OXoBRSAaYbL;
                if (i10 != -1) {
                    this.f4252jtfZsNJMl = i10;
                } else {
                    int i11 = this.f4211DjtfZsNJMl;
                    if (i11 != -1) {
                        this.f4190x30d4d93a = i11;
                    } else {
                        i2 = this.f4222ixm;
                        if (i2 != -1) {
                            this.f4184hKqkFVOXoB = i2;
                            z = true;
                        }
                        i3 = this.f4206lCixm;
                        if (i3 != -1) {
                            this.f4187EcrQTnpuW = i3;
                            z = true;
                        }
                        i4 = this.f4224EcrQTnpuWeUz;
                        if (i4 != Integer.MIN_VALUE) {
                            this.f4251oBRSAaYb = i4;
                        }
                        i5 = this.f4200VOXoBRSAa;
                        if (i5 != Integer.MIN_VALUE) {
                            this.f4197AaYbLdH = i5;
                        }
                        if (z) {
                            this.f4221xm = 1.0f - f;
                        }
                        if (this.f4194Cixm && this.f4249tfZsNJMlCixm == 1) {
                            if (f2 != -1.0f) {
                                this.f4232sNJMlC = 1.0f - f2;
                                this.f4226qkFVOXoB = -1;
                                this.f4185fZsNJMlCixm = -1;
                            } else if (i8 != -1) {
                                this.f4185fZsNJMlCixm = i8;
                                this.f4226qkFVOXoB = -1;
                                this.f4232sNJMlC = -1.0f;
                            } else if (i9 != -1) {
                                this.f4226qkFVOXoB = i9;
                                this.f4185fZsNJMlCixm = -1;
                                this.f4232sNJMlC = -1.0f;
                            }
                        }
                    }
                }
                z = true;
                i2 = this.f4222ixm;
                if (i2 != -1) {
                    this.f4184hKqkFVOXoB = i2;
                    z = true;
                }
                i3 = this.f4206lCixm;
                if (i3 != -1) {
                    this.f4187EcrQTnpuW = i3;
                    z = true;
                }
                i4 = this.f4224EcrQTnpuWeUz;
                if (i4 != Integer.MIN_VALUE) {
                    this.f4251oBRSAaYb = i4;
                }
                i5 = this.f4200VOXoBRSAa;
                if (i5 != Integer.MIN_VALUE) {
                    this.f4197AaYbLdH = i5;
                }
                if (z) {
                    this.f4221xm = 1.0f - f;
                }
                if (this.f4194Cixm) {
                    if (f2 != -1.0f) {
                        this.f4232sNJMlC = 1.0f - f2;
                        this.f4226qkFVOXoB = -1;
                        this.f4185fZsNJMlCixm = -1;
                    } else if (i8 != -1) {
                        this.f4185fZsNJMlCixm = i8;
                        this.f4226qkFVOXoB = -1;
                        this.f4232sNJMlC = -1.0f;
                    } else if (i9 != -1) {
                        this.f4226qkFVOXoB = i9;
                        this.f4185fZsNJMlCixm = -1;
                        this.f4232sNJMlC = -1.0f;
                    }
                }
            } else {
                int i12 = this.f4241OXoBRSAaYbL;
                if (i12 != -1) {
                    this.f4184hKqkFVOXoB = i12;
                }
                int i13 = this.f4211DjtfZsNJMl;
                if (i13 != -1) {
                    this.f4187EcrQTnpuW = i13;
                }
                int i14 = this.f4222ixm;
                if (i14 != -1) {
                    this.f4252jtfZsNJMl = i14;
                }
                int i15 = this.f4206lCixm;
                if (i15 != -1) {
                    this.f4190x30d4d93a = i15;
                }
                int i16 = this.f4224EcrQTnpuWeUz;
                if (i16 != Integer.MIN_VALUE) {
                    this.f4197AaYbLdH = i16;
                }
                int i17 = this.f4200VOXoBRSAa;
                if (i17 != Integer.MIN_VALUE) {
                    this.f4251oBRSAaYb = i17;
                }
            }
            if (this.f4222ixm == -1 && this.f4206lCixm == -1 && this.f4211DjtfZsNJMl == -1 && this.f4241OXoBRSAaYbL == -1) {
                int i18 = this.f4238jtfZsNJMlC;
                if (i18 != -1) {
                    this.f4252jtfZsNJMl = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                } else {
                    int i19 = this.f4240qkFVOXoBRSAaY;
                    if (i19 != -1) {
                        this.f4190x30d4d93a = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                        }
                    }
                }
                int i20 = this.f4188RSAaYb;
                if (i20 != -1) {
                    this.f4187EcrQTnpuW = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                    return;
                }
                int i21 = this.f4244oBRSAaY;
                if (i21 != -1) {
                    this.f4184hKqkFVOXoB = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                }
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ConstraintWidget m3318EcrQTnpuWeUzy() {
            return this.f4218HgwGPDjtf;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m3319ixm() {
            this.f4194Cixm = false;
            this.f4234MlCixm = true;
            this.f4208SAaYbLdH = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.f4225YbLdHgwG) {
                this.f4234MlCixm = false;
                if (this.f4192xb13f1487 == 0) {
                    this.f4192xb13f1487 = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.f4181vIEcrQTnpuWeU) {
                this.f4208SAaYbLdH = false;
                if (this.f4245VOXoBRSAaYb == 0) {
                    this.f4245VOXoBRSAaYb = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.f4234MlCixm = false;
                if (i == 0 && this.f4192xb13f1487 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f4225YbLdHgwG = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f4208SAaYbLdH = false;
                if (i2 == 0 && this.f4245VOXoBRSAaYb == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f4181vIEcrQTnpuWeU = true;
                }
            }
            if (this.f4223ixm == -1.0f && this.f4229zyhKqkFVOX == -1 && this.f4180EcrQTnpuWeUzy == -1) {
                return;
            }
            this.f4194Cixm = true;
            this.f4234MlCixm = true;
            this.f4208SAaYbLdH = true;
            if (!(this.f4218HgwGPDjtf instanceof androidx.constraintlayout.core.widgets.Guideline)) {
                this.f4218HgwGPDjtf = new androidx.constraintlayout.core.widgets.Guideline();
            }
            ((androidx.constraintlayout.core.widgets.Guideline) this.f4218HgwGPDjtf).m2755sNJMlCixm(this.f4249tfZsNJMlCixm);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String m3320zyhKqkFVOX() {
            return this.f4189;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4229zyhKqkFVOX = -1;
            this.f4180EcrQTnpuWeUzy = -1;
            this.f4223ixm = -1.0f;
            this.f4188RSAaYb = -1;
            this.f4244oBRSAaY = -1;
            this.f4238jtfZsNJMlC = -1;
            this.f4240qkFVOXoBRSAaY = -1;
            this.f4228puWeUzyhK = -1;
            this.f4196lCixm = -1;
            this.f4191fZsNJMl = -1;
            this.f4231YbLdHgwGPDjtfZsN = -1;
            this.f4183DjtfZs = -1;
            this.f4217qkFVOXoB = -1;
            this.f4236zyhKq = -1;
            this.f4215RSAaYbLdHgwGP = -1;
            this.f4193EcrQTnpuWeU = 0;
            this.f4243zyhKqkFVOX = 0.0f;
            this.f4241OXoBRSAaYbL = -1;
            this.f4211DjtfZsNJMl = -1;
            this.f4222ixm = -1;
            this.f4206lCixm = -1;
            this.f4239xm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4210sNJMlCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4237AaYbLdHgwGPDjtfZ = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4253hKqkFVOX = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4224EcrQTnpuWeUz = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4200VOXoBRSAa = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4202RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4233LdHgwGPDjtfZsNJM = 0;
            this.f4247jtfZsNJMlC = true;
            this.f4204zyhKqkFVO = true;
            this.f4186lCixm = 0.5f;
            this.f4209ZsNJMlCixm = 0.5f;
            this.f4199EcrQTnpuWeU = null;
            this.f4220Cixm = 0.0f;
            this.f4203XoBRSAaYbLdHgw = 1;
            this.f4207eUzyhK = -1.0f;
            this.f4213OXoBRSAa = -1.0f;
            this.f4227YbLdHgw = 0;
            this.f4195OXoBRS = 0;
            this.f4192xb13f1487 = 0;
            this.f4245VOXoBRSAaYb = 0;
            this.f4219sNJMlCixm = 0;
            this.f4198zyhKq = 0;
            this.f4214YbLdHgwGPDjtfZsN = 0;
            this.f4246Cixm = 0;
            this.f4212x6428a58a = 1.0f;
            this.f4235ixm = 1.0f;
            this.f4248Cixm = -1;
            this.f4201LdHgwGPDjtfZ = -1;
            this.f4249tfZsNJMlCixm = -1;
            this.f4225YbLdHgwG = false;
            this.f4181vIEcrQTnpuWeU = false;
            this.f4189 = null;
            this.f4216Cixm = 0;
            this.f4234MlCixm = true;
            this.f4208SAaYbLdH = true;
            this.f4230zyhK = false;
            this.f4194Cixm = false;
            this.f4182RSAaYbLdHg = false;
            this.f4205kFVOXoBRSAaY = false;
            this.f4242JMlC = false;
            this.f4187EcrQTnpuW = -1;
            this.f4184hKqkFVOXoB = -1;
            this.f4252jtfZsNJMl = -1;
            this.f4190x30d4d93a = -1;
            this.f4197AaYbLdH = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4251oBRSAaYb = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4221xm = 0.5f;
            this.f4218HgwGPDjtf = new ConstraintWidget();
            this.f4250oBRSAaYbLdHgwGPD = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4229zyhKqkFVOX = -1;
            this.f4180EcrQTnpuWeUzy = -1;
            this.f4223ixm = -1.0f;
            this.f4188RSAaYb = -1;
            this.f4244oBRSAaY = -1;
            this.f4238jtfZsNJMlC = -1;
            this.f4240qkFVOXoBRSAaY = -1;
            this.f4228puWeUzyhK = -1;
            this.f4196lCixm = -1;
            this.f4191fZsNJMl = -1;
            this.f4231YbLdHgwGPDjtfZsN = -1;
            this.f4183DjtfZs = -1;
            this.f4217qkFVOXoB = -1;
            this.f4236zyhKq = -1;
            this.f4215RSAaYbLdHgwGP = -1;
            this.f4193EcrQTnpuWeU = 0;
            this.f4243zyhKqkFVOX = 0.0f;
            this.f4241OXoBRSAaYbL = -1;
            this.f4211DjtfZsNJMl = -1;
            this.f4222ixm = -1;
            this.f4206lCixm = -1;
            this.f4239xm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4210sNJMlCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4237AaYbLdHgwGPDjtfZ = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4253hKqkFVOX = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4224EcrQTnpuWeUz = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4200VOXoBRSAa = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4202RSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4233LdHgwGPDjtfZsNJM = 0;
            this.f4247jtfZsNJMlC = true;
            this.f4204zyhKqkFVO = true;
            this.f4186lCixm = 0.5f;
            this.f4209ZsNJMlCixm = 0.5f;
            this.f4199EcrQTnpuWeU = null;
            this.f4220Cixm = 0.0f;
            this.f4203XoBRSAaYbLdHgw = 1;
            this.f4207eUzyhK = -1.0f;
            this.f4213OXoBRSAa = -1.0f;
            this.f4227YbLdHgw = 0;
            this.f4195OXoBRS = 0;
            this.f4192xb13f1487 = 0;
            this.f4245VOXoBRSAaYb = 0;
            this.f4219sNJMlCixm = 0;
            this.f4198zyhKq = 0;
            this.f4214YbLdHgwGPDjtfZsN = 0;
            this.f4246Cixm = 0;
            this.f4212x6428a58a = 1.0f;
            this.f4235ixm = 1.0f;
            this.f4248Cixm = -1;
            this.f4201LdHgwGPDjtfZ = -1;
            this.f4249tfZsNJMlCixm = -1;
            this.f4225YbLdHgwG = false;
            this.f4181vIEcrQTnpuWeU = false;
            this.f4189 = null;
            this.f4216Cixm = 0;
            this.f4234MlCixm = true;
            this.f4208SAaYbLdH = true;
            this.f4230zyhK = false;
            this.f4194Cixm = false;
            this.f4182RSAaYbLdHg = false;
            this.f4205kFVOXoBRSAaY = false;
            this.f4242JMlC = false;
            this.f4187EcrQTnpuW = -1;
            this.f4184hKqkFVOXoB = -1;
            this.f4252jtfZsNJMl = -1;
            this.f4190x30d4d93a = -1;
            this.f4197AaYbLdH = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4251oBRSAaYb = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f4221xm = 0.5f;
            this.f4218HgwGPDjtf = new ConstraintWidget();
            this.f4250oBRSAaYbLdHgwGPD = false;
        }
    }
}
