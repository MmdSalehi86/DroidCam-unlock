package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController;
import androidx.core.view.DifferentialMotionFlingTarget;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final float f5623 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final AccessibilityDelegate f5624Cixm = new AccessibilityDelegate();

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final int[] f5625MlCixm = {R.attr.fillViewport};

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public DifferentialMotionFlingController f5626vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f5627lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f5628xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f5629OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final int[] f5630zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public View f5631EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Rect f5632VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public float f5633LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public OverScroller f5634RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public VelocityTracker f5635XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f5636zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f5637eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f5638ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public SavedState f5639x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f5640OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f5641YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final int[] f5642sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f5643Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f5644EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final DifferentialMotionFlingTargetImpl f5645YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f5646YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public EdgeEffect f5647LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final NestedScrollingParentHelper f5648ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f5649VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f5650Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public EdgeEffect f5651jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final NestedScrollingChildHelper f5652Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public OnScrollChangeListener f5653tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final float f5654hKqkFVOX;

    public static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
            if (super.mo4771fZsNJMl(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m5639Cixm(0, iMax, true);
                    return true;
                }
                if (i != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m5639Cixm(0, iMin, true);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
            super.mo4777jtfZsNJMlC(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.m5453zyhKqkFVOX(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m5451EcrQTnpuWeUzy(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.m5333x30d4d93a(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(true);
            if (nestedScrollView.getScrollY() > 0) {
                accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5557OXoBRSAaYbL);
                accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5550LdHgwGPDjtfZsNJM);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5558zyhKqkFVOX);
                accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5532zyhKqkFVO);
            }
        }
    }

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m5642zyhKqkFVOX(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public class DifferentialMotionFlingTargetImpl implements DifferentialMotionFlingTarget {
        public DifferentialMotionFlingTargetImpl() {
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo4812EcrQTnpuWeUzy() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo4813ixm() {
            NestedScrollView.this.f5634RSAaY.abortAnimation();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo4814zyhKqkFVOX(float f) {
            if (f == 0.0f) {
                return false;
            }
            mo4813ixm();
            NestedScrollView.this.m5631xm((int) f);
            return true;
        }
    }

    public interface OnScrollChangeListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo277zyhKqkFVOX(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.core.widget.NestedScrollView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f5656hKqkFVOX;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f5656hKqkFVOX + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f5656hKqkFVOX);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f5656hKqkFVOX = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.core.R.attr.nestedScrollViewStyle);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m5597lCixm(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m5597lCixm((View) parent, view2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private static int m5598jtfZsNJMlC(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f5634RSAaY.isFinished()) {
            return;
        }
        this.f5634RSAaY.computeScrollOffset();
        int currY = this.f5634RSAaY.getCurrY();
        int iM5626puWeUzyhK = m5626puWeUzyhK(currY - this.f5650Cixm);
        this.f5650Cixm = currY;
        int[] iArr = this.f5630zyhKq;
        iArr[1] = 0;
        m5603lCixm(0, iM5626puWeUzyhK, iArr, null, 1);
        int i = iM5626puWeUzyhK - this.f5630zyhKq[1];
        int scrollRange = getScrollRange();
        if (i != 0) {
            int scrollY = getScrollY();
            m5609XoBRSAaYbLdHgw(0, i, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i2 = i - scrollY2;
            int[] iArr2 = this.f5630zyhKq;
            iArr2[1] = 0;
            m5601EcrQTnpuWeU(0, scrollY2, 0, i2, this.f5642sNJMlCixm, 1, iArr2);
            i = i2 - this.f5630zyhKq[1];
        }
        if (i != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i < 0) {
                    if (this.f5647LdHgwGPDjtfZsNJM.isFinished()) {
                        this.f5647LdHgwGPDjtfZsNJM.onAbsorb((int) this.f5634RSAaY.getCurrVelocity());
                    }
                } else if (this.f5651jtfZsNJMlC.isFinished()) {
                    this.f5651jtfZsNJMlC.onAbsorb((int) this.f5634RSAaY.getCurrVelocity());
                }
            }
            m5627zyhKqkFVOX();
        }
        if (this.f5634RSAaY.isFinished()) {
            m5624YbLdHgwG(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m5621ixm(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f5652Cixm.m4888zyhKqkFVOX(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f5652Cixm.m4878EcrQTnpuWeUzy(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m5603lCixm(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f5652Cixm.m4891jtfZsNJMlC(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f5647LdHgwGPDjtfZsNJM.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (Api21Impl.m5642zyhKqkFVOX(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (Api21Impl.m5642zyhKqkFVOX(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f5647LdHgwGPDjtfZsNJM.setSize(width, height);
            if (this.f5647LdHgwGPDjtfZsNJM.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f5651jtfZsNJMlC.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (Api21Impl.m5642zyhKqkFVOX(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (Api21Impl.m5642zyhKqkFVOX(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f5651jtfZsNJMlC.setSize(width2, height2);
        if (this.f5651jtfZsNJMlC.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f5648ixm.m4899zyhKqkFVOX();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f5633LdHgwGPDjtfZ == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f5633LdHgwGPDjtfZ = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f5633LdHgwGPDjtfZ;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m5641hKqkFVOX(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f5652Cixm.m4879DjtfZs();
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5638ZsNJMlCixm = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f5643Cixm) {
            if (MotionEventCompat.m4877zyhKqkFVOX(motionEvent, 2)) {
                i = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (MotionEventCompat.m4877zyhKqkFVOX(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i = 26;
                axisValue = axisValue2;
            } else {
                i = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                m5636VOXoBRSAaYb(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, MotionEventCompat.m4877zyhKqkFVOX(motionEvent, 8194));
                if (i != 0) {
                    this.f5626vIEcrQTnpuWeU.m4808qkFVOXoBRSAaY(motionEvent, i);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.f5643Cixm) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            if (m5623EcrQTnpuWeUz((int) motionEvent.getX(), y)) {
                this.f5636zyhKqkFVO = y;
                this.f5649VOXoBRSAaYb = motionEvent.getPointerId(0);
                m5606VOXoBRSAa();
                this.f5635XoBRSAaYbLdHgw.addMovement(motionEvent);
                this.f5634RSAaY.computeScrollOffset();
                if (!m5640tfZsNJMlCixm(motionEvent) && this.f5634RSAaY.isFinished()) {
                    z = false;
                }
                this.f5643Cixm = z;
                m5607LdHgwGPDjtfZ(2, 0);
            } else {
                if (!m5640tfZsNJMlCixm(motionEvent) && this.f5634RSAaY.isFinished()) {
                    z = false;
                }
                this.f5643Cixm = z;
                m5617OXoBRSAa();
            }
        } else if (i == 1) {
            this.f5643Cixm = false;
            this.f5649VOXoBRSAaYb = -1;
            m5617OXoBRSAa();
            if (this.f5634RSAaY.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m5624YbLdHgwG(0);
        } else if (i == 2) {
            int i2 = this.f5649VOXoBRSAaYb;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.f5636zyhKqkFVO) > this.f5646YbLdHgw && (2 & getNestedScrollAxes()) == 0) {
                        this.f5643Cixm = true;
                        this.f5636zyhKqkFVO = y2;
                        m5628LdHgwGPDjtfZsNJM();
                        this.f5635XoBRSAaYbLdHgw.addMovement(motionEvent);
                        this.f5641YbLdHgwGPDjtfZsN = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.f5643Cixm = false;
            this.f5649VOXoBRSAaYb = -1;
            m5617OXoBRSAa();
            if (this.f5634RSAaY.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m5624YbLdHgwG(0);
        } else if (i == 6) {
            m5620Cixm(motionEvent);
        }
        return this.f5643Cixm;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = 0;
        this.f5627lCixm = false;
        View view = this.f5631EcrQTnpuWeU;
        if (view != null && m5597lCixm(view, this)) {
            m5619sNJMlCixm(this.f5631EcrQTnpuWeU);
        }
        this.f5631EcrQTnpuWeU = null;
        if (!this.f5638ZsNJMlCixm) {
            if (this.f5639x6428a58a != null) {
                scrollTo(getScrollX(), this.f5639x6428a58a.f5656hKqkFVOX);
                this.f5639x6428a58a = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM5598jtfZsNJMlC = m5598jtfZsNJMlC(scrollY, paddingTop, measuredHeight);
            if (iM5598jtfZsNJMlC != scrollY) {
                scrollTo(getScrollX(), iM5598jtfZsNJMlC);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f5638ZsNJMlCixm = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f5637eUzyhK && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m5631xm((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo900RSAaYbLdHgwGP(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        m5605EcrQTnpuWeU(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo901qkFVOXoB(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || m5610zyhKqkFVO(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5639x6428a58a = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5656hKqkFVOX = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.f5653tfZsNJMlCixm;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.mo277zyhKqkFVOX(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m5613ZsNJMlCixm(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f5632VOXoBRSAa);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f5632VOXoBRSAa);
        m5634zyhKqkFVOX(m5632qkFVOXoBRSAaY(this.f5632VOXoBRSAa));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo890DjtfZs(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo909zyhKq(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        m5628LdHgwGPDjtfZsNJM();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5641YbLdHgwGPDjtfZsN = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f5641YbLdHgwGPDjtfZsN);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f5635XoBRSAaYbLdHgw;
                velocityTracker.computeCurrentVelocity(1000, this.f5628xb13f1487);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f5649VOXoBRSAaYb);
                if (Math.abs(yVelocity) >= this.f5629OXoBRS) {
                    if (!m5633OXoBRSAaYbL(yVelocity)) {
                        int i = -yVelocity;
                        float f = i;
                        if (!dispatchNestedPreFling(0.0f, f)) {
                            dispatchNestedFling(0.0f, f, true);
                            m5631xm(i);
                        }
                    }
                } else if (this.f5634RSAaY.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m5615DjtfZsNJMl();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f5649VOXoBRSAaYb);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f5649VOXoBRSAaYb + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.f5636zyhKqkFVO - y;
                    int iM5625YbLdHgw = i2 - m5625YbLdHgw(i2, motionEvent.getX(iFindPointerIndex));
                    if (!this.f5643Cixm && Math.abs(iM5625YbLdHgw) > this.f5646YbLdHgw) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f5643Cixm = true;
                        iM5625YbLdHgw = iM5625YbLdHgw > 0 ? iM5625YbLdHgw - this.f5646YbLdHgw : iM5625YbLdHgw + this.f5646YbLdHgw;
                    }
                    if (this.f5643Cixm) {
                        int iM5636VOXoBRSAaYb = m5636VOXoBRSAaYb(iM5625YbLdHgw, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f5636zyhKqkFVO = y - iM5636VOXoBRSAaYb;
                        this.f5641YbLdHgwGPDjtfZsN += iM5636VOXoBRSAaYb;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f5643Cixm && getChildCount() > 0 && this.f5634RSAaY.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m5615DjtfZsNJMl();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f5636zyhKqkFVO = (int) motionEvent.getY(actionIndex);
                this.f5649VOXoBRSAaYb = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m5620Cixm(motionEvent);
                this.f5636zyhKqkFVO = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f5649VOXoBRSAaYb));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f5643Cixm && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f5634RSAaY.isFinished()) {
                m5627zyhKqkFVOX();
            }
            m5638jtfZsNJMlC((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f5635XoBRSAaYbLdHgw;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f5627lCixm) {
            this.f5631EcrQTnpuWeU = view2;
        } else {
            m5619sNJMlCixm(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m5604zyhKq(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m5617OXoBRSAa();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f5627lCixm = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM5598jtfZsNJMlC = m5598jtfZsNJMlC(i, width, width2);
            int iM5598jtfZsNJMlC2 = m5598jtfZsNJMlC(i2, height, height2);
            if (iM5598jtfZsNJMlC == getScrollX() && iM5598jtfZsNJMlC2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM5598jtfZsNJMlC, iM5598jtfZsNJMlC2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f5637eUzyhK) {
            this.f5637eUzyhK = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f5652Cixm.m4885qkFVOXoB(z);
    }

    public void setOnScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
        this.f5653tfZsNJMlCixm = onScrollChangeListener;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f5640OXoBRSAa = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return m5607LdHgwGPDjtfZ(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m5624YbLdHgwG(0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo890DjtfZs(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m5599RSAaYb() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo892fZsNJMl(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m5605EcrQTnpuWeU(i4, i5, iArr);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m5600xb13f1487(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewM5611lCixm = m5611lCixm(z2, i2, i3);
        if (viewM5611lCixm == null) {
            viewM5611lCixm = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m5636VOXoBRSAaYb(z2 ? i2 - scrollY : i3 - i4, 0, 1, true);
            z = true;
        }
        if (viewM5611lCixm != findFocus()) {
            viewM5611lCixm.requestFocus(i);
        }
        return z;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m5601EcrQTnpuWeU(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.f5652Cixm.m4895oBRSAaY(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m5602OXoBRS(boolean z) {
        if (z) {
            m5607LdHgwGPDjtfZ(2, 1);
        } else {
            m5624YbLdHgwG(1);
        }
        this.f5650Cixm = getScrollY();
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m5603lCixm(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f5652Cixm.m4880RSAaYb(i, i2, iArr, iArr2, i3);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m5604zyhKq(Rect rect, boolean z) {
        int iM5632qkFVOXoBRSAaY = m5632qkFVOXoBRSAaY(rect);
        boolean z2 = iM5632qkFVOXoBRSAaY != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iM5632qkFVOXoBRSAaY);
                return z2;
            }
            m5637Cixm(0, iM5632qkFVOXoBRSAaY);
        }
        return z2;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m5605EcrQTnpuWeU(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f5652Cixm.m4895oBRSAaY(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m5606VOXoBRSAa() {
        VelocityTracker velocityTracker = this.f5635XoBRSAaYbLdHgw;
        if (velocityTracker == null) {
            this.f5635XoBRSAaYbLdHgw = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean m5607LdHgwGPDjtfZ(int i, int i2) {
        return this.f5652Cixm.m4882EcrQTnpuWeU(i, i2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m5608RSAaY() {
        this.f5634RSAaY = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f5646YbLdHgw = viewConfiguration.getScaledTouchSlop();
        this.f5629OXoBRS = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5628xb13f1487 = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean m5609XoBRSAaYbLdHgw(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        boolean z3;
        int i9;
        int overScrollMode = getOverScrollMode();
        boolean z4 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z5 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        int i10 = i3 + i;
        int i11 = !z6 ? 0 : i7;
        int i12 = i4 + i2;
        int i13 = !z7 ? 0 : i8;
        int i14 = -i11;
        int i15 = i11 + i5;
        int i16 = -i13;
        int i17 = i13 + i6;
        if (i10 > i15) {
            i10 = i15;
            z2 = true;
        } else if (i10 < i14) {
            z2 = true;
            i10 = i14;
        } else {
            z2 = false;
        }
        if (i12 > i17) {
            i12 = i17;
            z3 = true;
        } else if (i12 < i16) {
            z3 = true;
            i12 = i16;
        } else {
            z3 = false;
        }
        if (!z3 || m5641hKqkFVOX(1)) {
            i9 = i10;
        } else {
            int i18 = i10;
            this.f5634RSAaY.springBack(i18, i12, 0, 0, 0, getScrollRange());
            i9 = i18;
        }
        onOverScrolled(i9, i12, z2, z3);
        return z2 || z3;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m5610zyhKqkFVO(View view) {
        return !m5613ZsNJMlCixm(view, 0, getHeight());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final View m5611lCixm(boolean z, int i, int i2) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = focusables.get(i3);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i < bottom && top < i2) {
                boolean z3 = i < top && bottom < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && top < view.getTop()) || (!z && bottom > view.getBottom());
                    if (z2) {
                        if (z3 && z4) {
                            view = view2;
                        }
                    } else if (z3) {
                        view = view2;
                        z2 = true;
                    } else if (z4) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean m5612eUzyhK(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f5632VOXoBRSAa.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f5632VOXoBRSAa;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f5632VOXoBRSAa.top = getScrollY() - height;
            Rect rect2 = this.f5632VOXoBRSAa;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f5632VOXoBRSAa;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return m5600xb13f1487(i, i2, i3);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m5613ZsNJMlCixm(View view, int i, int i2) {
        view.getDrawingRect(this.f5632VOXoBRSAa);
        offsetDescendantRectToMyCoords(view, this.f5632VOXoBRSAa);
        return this.f5632VOXoBRSAa.bottom + i >= getScrollY() && this.f5632VOXoBRSAa.top - i <= getScrollY() + i2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean m5614sNJMlCixm(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f5632VOXoBRSAa;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f5632VOXoBRSAa.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f5632VOXoBRSAa;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f5632VOXoBRSAa;
        return m5600xb13f1487(i, rect3.top, rect3.bottom);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m5615DjtfZsNJMl() {
        this.f5649VOXoBRSAaYb = -1;
        this.f5643Cixm = false;
        m5617OXoBRSAa();
        m5624YbLdHgwG(0);
        this.f5647LdHgwGPDjtfZsNJM.onRelease();
        this.f5651jtfZsNJMlC.onRelease();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m5616x6428a58a(int i, int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f5644EcrQTnpuWeUz > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f5634RSAaY.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY, i3);
            m5602OXoBRS(z);
        } else {
            if (!this.f5634RSAaY.isFinished()) {
                m5627zyhKqkFVOX();
            }
            scrollBy(i, i2);
        }
        this.f5644EcrQTnpuWeUz = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m5617OXoBRSAa() {
        VelocityTracker velocityTracker = this.f5635XoBRSAaYbLdHgw;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5635XoBRSAaYbLdHgw = null;
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m5618YbLdHgwGPDjtfZsN(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        return m5630AaYbLdHgwGPDjtfZ(-i) < EdgeEffectCompat.m5580EcrQTnpuWeUzy(edgeEffect) * ((float) getHeight());
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo900RSAaYbLdHgwGP(View view, int i, int i2, int[] iArr, int i3) {
        m5603lCixm(i, i2, iArr, null, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo901qkFVOXoB(View view, View view2, int i, int i2) {
        this.f5648ixm.m4898ixm(view, view2, i, i2);
        m5607LdHgwGPDjtfZ(2, i2);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m5619sNJMlCixm(View view) {
        view.getDrawingRect(this.f5632VOXoBRSAa);
        offsetDescendantRectToMyCoords(view, this.f5632VOXoBRSAa);
        int iM5632qkFVOXoBRSAaY = m5632qkFVOXoBRSAaY(this.f5632VOXoBRSAa);
        if (iM5632qkFVOXoBRSAaY != 0) {
            scrollBy(0, iM5632qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m5620Cixm(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5649VOXoBRSAaYb) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f5636zyhKqkFVO = (int) motionEvent.getY(i);
            this.f5649VOXoBRSAaYb = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f5635XoBRSAaYbLdHgw;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m5621ixm(KeyEvent keyEvent) {
        this.f5632VOXoBRSAa.setEmpty();
        boolean zM5635oBRSAaY = m5635oBRSAaY();
        int i = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        if (!zM5635oBRSAaY) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? m5614sNJMlCixm(33) : m5622ixm(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? m5614sNJMlCixm(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE) : m5622ixm(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
            }
            if (keyCode == 62) {
                if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                m5612eUzyhK(i);
                return false;
            }
            if (keyCode == 92) {
                return m5614sNJMlCixm(33);
            }
            if (keyCode == 93) {
                return m5614sNJMlCixm(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
            }
            if (keyCode == 122) {
                m5612eUzyhK(33);
                return false;
            }
            if (keyCode == 123) {
                m5612eUzyhK(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m5622ixm(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m5613ZsNJMlCixm(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m5636VOXoBRSAaYb(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f5632VOXoBRSAa);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f5632VOXoBRSAa);
            m5636VOXoBRSAaYb(m5632qkFVOXoBRSAaY(this.f5632VOXoBRSAa), 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && m5610zyhKqkFVO(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m5623EcrQTnpuWeUz(int i, int i2) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m5624YbLdHgwG(int i) {
        this.f5652Cixm.m4893OXoBRSAaYbL(i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m5625YbLdHgw(int i, float f) {
        float fM5581RSAaYb;
        int iRound;
        float width = f / getWidth();
        float height = i / getHeight();
        float f2 = 0.0f;
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5647LdHgwGPDjtfZsNJM) == 0.0f) {
            if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5651jtfZsNJMlC) != 0.0f) {
                fM5581RSAaYb = EdgeEffectCompat.m5581RSAaYb(this.f5651jtfZsNJMlC, height, 1.0f - width);
                if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5651jtfZsNJMlC) == 0.0f) {
                    this.f5651jtfZsNJMlC.onRelease();
                }
            }
            iRound = Math.round(f2 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fM5581RSAaYb = -EdgeEffectCompat.m5581RSAaYb(this.f5647LdHgwGPDjtfZsNJM, -height, width);
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5647LdHgwGPDjtfZsNJM) == 0.0f) {
            this.f5647LdHgwGPDjtfZsNJM.onRelease();
        }
        f2 = fM5581RSAaYb;
        iRound = Math.round(f2 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m5626puWeUzyhK(int i) {
        int height = getHeight();
        if (i > 0 && EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5647LdHgwGPDjtfZsNJM) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * EdgeEffectCompat.m5581RSAaYb(this.f5647LdHgwGPDjtfZsNJM, ((-i) * 4.0f) / height, 0.5f));
            if (iRound != i) {
                this.f5647LdHgwGPDjtfZsNJM.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5651jtfZsNJMlC) == 0.0f) {
            return i;
        }
        float f = height;
        int iRound2 = Math.round((f / 4.0f) * EdgeEffectCompat.m5581RSAaYb(this.f5651jtfZsNJMlC, (i * 4.0f) / f, 0.5f));
        if (iRound2 != i) {
            this.f5651jtfZsNJMlC.finish();
        }
        return i - iRound2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m5627zyhKqkFVOX() {
        this.f5634RSAaY.abortAnimation();
        m5624YbLdHgwG(1);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo907YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4, int i5) {
        m5605EcrQTnpuWeU(i4, i5, null);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m5628LdHgwGPDjtfZsNJM() {
        if (this.f5635XoBRSAaYbLdHgw == null) {
            this.f5635XoBRSAaYbLdHgw = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m5629ixm(int i, int i2, int i3, boolean z) {
        m5616x6428a58a(i - getScrollX(), i2 - getScrollY(), i3, z);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo909zyhKq(View view, int i) {
        this.f5648ixm.m4897RSAaYb(view, i);
        m5624YbLdHgwG(i);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final float m5630AaYbLdHgwGPDjtfZ(int i) {
        double dLog = Math.log((Math.abs(i) * 0.35f) / (this.f5654hKqkFVOX * 0.015f));
        float f = f5623;
        return (float) (((double) (this.f5654hKqkFVOX * 0.015f)) * Math.exp((((double) f) / (((double) f) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m5631xm(int i) {
        if (getChildCount() > 0) {
            this.f5634RSAaY.fling(getScrollX(), getScrollY(), 0, i, 0, 0, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE, 0, 0);
            m5602OXoBRS(true);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m5632qkFVOXoBRSAaY(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m5633OXoBRSAaYbL(int i) {
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5647LdHgwGPDjtfZsNJM) != 0.0f) {
            if (m5618YbLdHgwGPDjtfZsN(this.f5647LdHgwGPDjtfZsNJM, i)) {
                this.f5647LdHgwGPDjtfZsNJM.onAbsorb(i);
                return true;
            }
            m5631xm(-i);
            return true;
        }
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5651jtfZsNJMlC) == 0.0f) {
            return false;
        }
        int i2 = -i;
        if (m5618YbLdHgwGPDjtfZsN(this.f5651jtfZsNJMlC, i2)) {
            this.f5651jtfZsNJMlC.onAbsorb(i2);
            return true;
        }
        m5631xm(i2);
        return true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m5634zyhKqkFVOX(int i) {
        if (i != 0) {
            if (this.f5640OXoBRSAa) {
                m5637Cixm(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m5635oBRSAaY() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m5636VOXoBRSAaYb(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            m5607LdHgwGPDjtfZ(2, i3);
        }
        boolean z2 = false;
        if (m5603lCixm(0, i, this.f5630zyhKq, this.f5642sNJMlCixm, i3)) {
            int i6 = i - this.f5630zyhKq[1];
            i5 = this.f5642sNJMlCixm[1];
            i4 = i6;
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z3 = m5599RSAaYb() && !z;
        int i7 = i4;
        boolean z4 = m5609XoBRSAaYbLdHgw(0, i4, 0, scrollY, 0, scrollRange, 0, 0, true) && !m5641hKqkFVOX(i3);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f5630zyhKq;
        iArr[1] = 0;
        m5601EcrQTnpuWeU(0, scrollY2, 0, i7 - scrollY2, this.f5642sNJMlCixm, i3, iArr);
        int i8 = i5 + this.f5642sNJMlCixm[1];
        int i9 = i7 - this.f5630zyhKq[1];
        int i10 = scrollY + i9;
        if (i10 < 0) {
            if (z3) {
                EdgeEffectCompat.m5581RSAaYb(this.f5647LdHgwGPDjtfZsNJM, (-i9) / getHeight(), i2 / getWidth());
                if (!this.f5651jtfZsNJMlC.isFinished()) {
                    this.f5651jtfZsNJMlC.onRelease();
                }
            }
        } else if (i10 > scrollRange && z3) {
            EdgeEffectCompat.m5581RSAaYb(this.f5651jtfZsNJMlC, i9 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!this.f5647LdHgwGPDjtfZsNJM.isFinished()) {
                this.f5647LdHgwGPDjtfZsNJM.onRelease();
            }
        }
        if (this.f5647LdHgwGPDjtfZsNJM.isFinished() && this.f5651jtfZsNJMlC.isFinished()) {
            z2 = z4;
        } else {
            postInvalidateOnAnimation();
        }
        if (z2 && i3 == 0 && (velocityTracker = this.f5635XoBRSAaYbLdHgw) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            m5624YbLdHgwG(i3);
            this.f5647LdHgwGPDjtfZsNJM.onRelease();
            this.f5651jtfZsNJMlC.onRelease();
        }
        return i8;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m5637Cixm(int i, int i2) {
        m5616x6428a58a(i, i2, 250, false);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m5638jtfZsNJMlC(int i, int i2) {
        this.f5636zyhKqkFVO = i;
        this.f5649VOXoBRSAaYb = i2;
        m5607LdHgwGPDjtfZ(2, 0);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m5639Cixm(int i, int i2, boolean z) {
        m5629ixm(i, i2, 250, z);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final boolean m5640tfZsNJMlCixm(MotionEvent motionEvent) {
        boolean z;
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5647LdHgwGPDjtfZsNJM) != 0.0f) {
            EdgeEffectCompat.m5581RSAaYb(this.f5647LdHgwGPDjtfZsNJM, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        if (EdgeEffectCompat.m5580EcrQTnpuWeUzy(this.f5651jtfZsNJMlC) == 0.0f) {
            return z;
        }
        EdgeEffectCompat.m5581RSAaYb(this.f5651jtfZsNJMlC, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m5641hKqkFVOX(int i) {
        return this.f5652Cixm.m4889YbLdHgwGPDjtfZsN(i);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5632VOXoBRSAa = new Rect();
        this.f5627lCixm = true;
        this.f5638ZsNJMlCixm = false;
        this.f5631EcrQTnpuWeU = null;
        this.f5643Cixm = false;
        this.f5640OXoBRSAa = true;
        this.f5649VOXoBRSAaYb = -1;
        this.f5642sNJMlCixm = new int[2];
        this.f5630zyhKq = new int[2];
        DifferentialMotionFlingTargetImpl differentialMotionFlingTargetImpl = new DifferentialMotionFlingTargetImpl();
        this.f5645YbLdHgwG = differentialMotionFlingTargetImpl;
        this.f5626vIEcrQTnpuWeU = new DifferentialMotionFlingController(getContext(), differentialMotionFlingTargetImpl);
        this.f5647LdHgwGPDjtfZsNJM = EdgeEffectCompat.m5583zyhKqkFVOX(context, attributeSet);
        this.f5651jtfZsNJMlC = EdgeEffectCompat.m5583zyhKqkFVOX(context, attributeSet);
        this.f5654hKqkFVOX = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        m5608RSAaY();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5625MlCixm, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f5648ixm = new NestedScrollingParentHelper(this);
        this.f5652Cixm = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m4955kFVOXoBRSAaY(this, f5624Cixm);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
