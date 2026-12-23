package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.SubUiVisibilityListener {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final PopupPresenterCallback f992vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f993;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f994xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f995OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f996zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public ActionButtonSubmenu f997LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Drawable f998XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f999eUzyhK;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f1000x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f1001OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f1002YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f1003sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public OverflowMenuButton f1004Cixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ActionMenuPopupCallback f1005YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f1006YbLdHgw;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final SparseBooleanArray f1007ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f1008VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f1009Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public OverflowPopup f1010Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public OpenOverflowRunnable f1011tfZsNJMlCixm;

    public class ActionButtonSubmenu extends MenuPopupHelper {
        public ActionButtonSubmenu(Context context, SubMenuBuilder subMenuBuilder, View view) {
            super(context, subMenuBuilder, view, false, R.attr.actionOverflowMenuStyle);
            if (!((MenuItemImpl) subMenuBuilder.getItem()).m814DjtfZs()) {
                View view2 = ActionMenuPresenter.this.f1004Cixm;
                m866jtfZsNJMlC(view2 == null ? (View) ActionMenuPresenter.this.f721ZsNJMlCixm : view2);
            }
            m858fZsNJMl(ActionMenuPresenter.this.f992vIEcrQTnpuWeU);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo868oBRSAaY() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f997LdHgwGPDjtfZ = null;
            actionMenuPresenter.f993 = 0;
            super.mo868oBRSAaY();
        }
    }

    public class ActionMenuPopupCallback extends ActionMenuItemView.PopupCallback {
        public ActionMenuPopupCallback() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public ShowableListMenu mo694zyhKqkFVOX() {
            ActionButtonSubmenu actionButtonSubmenu = ActionMenuPresenter.this.f997LdHgwGPDjtfZ;
            if (actionButtonSubmenu != null) {
                return actionButtonSubmenu.m861ixm();
            }
            return null;
        }
    }

    public class OpenOverflowRunnable implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public OverflowPopup f1015hKqkFVOX;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.f1015hKqkFVOX = overflowPopup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f718VOXoBRSAa != null) {
                ActionMenuPresenter.this.f718VOXoBRSAa.m760RSAaYb();
            }
            View view = (View) ActionMenuPresenter.this.f721ZsNJMlCixm;
            if (view != null && view.getWindowToken() != null && this.f1015hKqkFVOX.m860qkFVOXoB()) {
                ActionMenuPresenter.this.f1010Cixm = this.f1015hKqkFVOX;
            }
            ActionMenuPresenter.this.f1011tfZsNJMlCixm = null;
        }
    }

    public class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
        public OverflowMenuButton(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m1610zyhKqkFVOX(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1
                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public ShowableListMenu mo692EcrQTnpuWeUzy() {
                    OverflowPopup overflowPopup = ActionMenuPresenter.this.f1010Cixm;
                    if (overflowPopup == null) {
                        return null;
                    }
                    return overflowPopup.m861ixm();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                public boolean mo939RSAaYb() {
                    ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                    if (actionMenuPresenter.f1011tfZsNJMlCixm != null) {
                        return false;
                    }
                    actionMenuPresenter.m937LdHgwGPDjtfZsNJM();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public boolean mo693ixm() {
                    ActionMenuPresenter.this.m933OXoBRSAa();
                    return true;
                }
            });
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m933OXoBRSAa();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.m4331DjtfZs(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo685EcrQTnpuWeUzy() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo690zyhKqkFVOX() {
            return false;
        }
    }

    public class OverflowPopup extends MenuPopupHelper {
        public OverflowPopup(Context context, MenuBuilder menuBuilder, View view, boolean z) {
            super(context, menuBuilder, view, z, R.attr.actionOverflowMenuStyle);
            m862puWeUzyhK(8388613);
            m858fZsNJMl(ActionMenuPresenter.this.f992vIEcrQTnpuWeU);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo868oBRSAaY() {
            if (ActionMenuPresenter.this.f718VOXoBRSAa != null) {
                ActionMenuPresenter.this.f718VOXoBRSAa.close();
            }
            ActionMenuPresenter.this.f1010Cixm = null;
            super.mo868oBRSAaY();
        }
    }

    public class PopupPresenterCallback implements MenuPresenter.Callback {
        public PopupPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo430EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
            if (menuBuilder instanceof SubMenuBuilder) {
                menuBuilder.mo807jtfZsNJMlC().m804oBRSAaY(false);
            }
            MenuPresenter.Callback callbackM706zyhKq = ActionMenuPresenter.this.m706zyhKq();
            if (callbackM706zyhKq != null) {
                callbackM706zyhKq.mo430EcrQTnpuWeUzy(menuBuilder, z);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo431ixm(MenuBuilder menuBuilder) {
            if (menuBuilder == ActionMenuPresenter.this.f718VOXoBRSAa) {
                return false;
            }
            ActionMenuPresenter.this.f993 = ((SubMenuBuilder) menuBuilder).getItem().getItemId();
            MenuPresenter.Callback callbackM706zyhKq = ActionMenuPresenter.this.m706zyhKq();
            if (callbackM706zyhKq != null) {
                return callbackM706zyhKq.mo431ixm(menuBuilder);
            }
            return false;
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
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
        public int f1021hKqkFVOX;

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1021hKqkFVOX);
        }

        public SavedState(Parcel parcel) {
            this.f1021hKqkFVOX = parcel.readInt();
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.f1007ixm = new SparseBooleanArray();
        this.f992vIEcrQTnpuWeU = new PopupPresenterCallback();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo695EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        m935EcrQTnpuWeUz();
        super.mo695EcrQTnpuWeUzy(menuBuilder, z);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m925lCixm() {
        OverflowPopup overflowPopup = this.f1010Cixm;
        return overflowPopup != null && overflowPopup.m857RSAaYb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.MenuItemImpl] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo697RSAaYb() {
        ArrayList arrayListM772zyhKqkFVO;
        int size;
        int i;
        int iM942OXoBRSAa;
        ?? r0;
        ActionMenuPresenter actionMenuPresenter = this;
        MenuBuilder menuBuilder = actionMenuPresenter.f718VOXoBRSAa;
        View view = null;
        ?? r3 = 0;
        if (menuBuilder != null) {
            arrayListM772zyhKqkFVO = menuBuilder.m772zyhKqkFVO();
            size = arrayListM772zyhKqkFVO.size();
        } else {
            arrayListM772zyhKqkFVO = null;
            size = 0;
        }
        int i2 = actionMenuPresenter.f1008VOXoBRSAaYb;
        int i3 = actionMenuPresenter.f994xb13f1487;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f721ZsNJMlCixm;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) arrayListM772zyhKqkFVO.get(i6);
            if (menuItemImpl.m823RSAaYbLdHgwGP()) {
                i4++;
            } else if (menuItemImpl.m830zyhKq()) {
                i5++;
            } else {
                z = true;
            }
            if (actionMenuPresenter.f1009Cixm && menuItemImpl.isActionViewExpanded()) {
                i2 = 0;
            }
        }
        if (actionMenuPresenter.f1001OXoBRSAa && (z || i5 + i4 > i2)) {
            i2--;
        }
        int i7 = i2 - i4;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f1007ixm;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f996zyhKq) {
            int i8 = actionMenuPresenter.f1000x6428a58a;
            iM942OXoBRSAa = i3 / i8;
            i = i8 + ((i3 % i8) / iM942OXoBRSAa);
        } else {
            i = 0;
            iM942OXoBRSAa = 0;
        }
        int i9 = 0;
        int i10 = 0;
        ?? r1 = actionMenuPresenter;
        while (i9 < size) {
            ?? r15 = (MenuItemImpl) arrayListM772zyhKqkFVO.get(i9);
            if (r15.m823RSAaYbLdHgwGP()) {
                View viewMo701RSAaYbLdHgwGP = r1.mo701RSAaYbLdHgwGP(r15, view, viewGroup);
                if (r1.f996zyhKq) {
                    iM942OXoBRSAa -= ActionMenuView.m942OXoBRSAa(viewMo701RSAaYbLdHgwGP, i, iM942OXoBRSAa, iMakeMeasureSpec, r3);
                } else {
                    viewMo701RSAaYbLdHgwGP.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo701RSAaYbLdHgwGP.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.m820lCixm(true);
                r0 = r3;
            } else if (r15.m830zyhKq()) {
                int groupId2 = r15.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i7 > 0 || z2) && i3 > 0 && (!r1.f996zyhKq || iM942OXoBRSAa > 0);
                boolean z4 = z3;
                if (z3) {
                    View viewMo701RSAaYbLdHgwGP2 = r1.mo701RSAaYbLdHgwGP(r15, null, viewGroup);
                    if (r1.f996zyhKq) {
                        int iM942OXoBRSAa2 = ActionMenuView.m942OXoBRSAa(viewMo701RSAaYbLdHgwGP2, i, iM942OXoBRSAa, iMakeMeasureSpec, 0);
                        iM942OXoBRSAa -= iM942OXoBRSAa2;
                        if (iM942OXoBRSAa2 == 0) {
                            z4 = false;
                        }
                    } else {
                        viewMo701RSAaYbLdHgwGP2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = viewMo701RSAaYbLdHgwGP2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z3 = z5 & (!r1.f996zyhKq ? i3 + i10 <= 0 : i3 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i11 = 0; i11 < i9; i11++) {
                        MenuItemImpl menuItemImpl2 = (MenuItemImpl) arrayListM772zyhKqkFVO.get(i11);
                        if (menuItemImpl2.getGroupId() == groupId2) {
                            if (menuItemImpl2.m814DjtfZs()) {
                                i7++;
                            }
                            menuItemImpl2.m820lCixm(false);
                        }
                    }
                }
                if (z3) {
                    i7--;
                }
                r15.m820lCixm(z3);
                r0 = 0;
            } else {
                r0 = r3;
                r15.m820lCixm(r0);
            }
            i9++;
            r3 = r0;
            size = size;
            view = null;
            r1 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo698fZsNJMl(SubMenuBuilder subMenuBuilder) {
        boolean z = false;
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        while (subMenuBuilder2.m870zyhK() != this.f718VOXoBRSAa) {
            subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.m870zyhK();
        }
        View viewM927VOXoBRSAa = m927VOXoBRSAa(subMenuBuilder2.getItem());
        if (viewM927VOXoBRSAa == null) {
            return false;
        }
        this.f993 = subMenuBuilder.getItem().getItemId();
        int size = subMenuBuilder.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = subMenuBuilder.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        ActionButtonSubmenu actionButtonSubmenu = new ActionButtonSubmenu(this.f722EcrQTnpuWeUz, subMenuBuilder, viewM927VOXoBRSAa);
        this.f997LdHgwGPDjtfZ = actionButtonSubmenu;
        actionButtonSubmenu.m867qkFVOXoBRSAaY(z);
        this.f997LdHgwGPDjtfZ.m864YbLdHgwGPDjtfZsN();
        super.mo698fZsNJMl(subMenuBuilder);
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public MenuView mo699EcrQTnpuWeU(ViewGroup viewGroup) {
        MenuView menuView = this.f721ZsNJMlCixm;
        MenuView menuViewMo699EcrQTnpuWeU = super.mo699EcrQTnpuWeU(viewGroup);
        if (menuView != menuViewMo699EcrQTnpuWeU) {
            ((ActionMenuView) menuViewMo699EcrQTnpuWeU).setPresenter(this);
        }
        return menuViewMo699EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m926EcrQTnpuWeU(boolean z) {
        this.f1009Cixm = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final View m927VOXoBRSAa(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f721ZsNJMlCixm;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Drawable m928RSAaY() {
        OverflowMenuButton overflowMenuButton = this.f1004Cixm;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.f999eUzyhK) {
            return this.f998XoBRSAaYbLdHgw;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m929XoBRSAaYbLdHgw(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.f1004Cixm;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            this.f999eUzyhK = true;
            this.f998XoBRSAaYbLdHgw = drawable;
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m930zyhKqkFVO() {
        return this.f1011tfZsNJMlCixm != null || m925lCixm();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m931eUzyhK(boolean z) {
        this.f1001OXoBRSAa = z;
        this.f1006YbLdHgw = true;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m932ZsNJMlCixm(Configuration configuration) {
        if (!this.f1003sNJMlCixm) {
            this.f1008VOXoBRSAaYb = ActionBarPolicy.m634EcrQTnpuWeUzy(this.f722EcrQTnpuWeUz).m635RSAaYb();
        }
        MenuBuilder menuBuilder = this.f718VOXoBRSAa;
        if (menuBuilder != null) {
            menuBuilder.m780OXoBRSAa(true);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean m933OXoBRSAa() {
        MenuBuilder menuBuilder;
        if (!this.f1001OXoBRSAa || m925lCixm() || (menuBuilder = this.f718VOXoBRSAa) == null || this.f721ZsNJMlCixm == null || this.f1011tfZsNJMlCixm != null || menuBuilder.m789EcrQTnpuWeUz().isEmpty()) {
            return false;
        }
        OpenOverflowRunnable openOverflowRunnable = new OpenOverflowRunnable(new OverflowPopup(this.f722EcrQTnpuWeUz, this.f718VOXoBRSAa, this.f1004Cixm, true));
        this.f1011tfZsNJMlCixm = openOverflowRunnable;
        ((View) this.f721ZsNJMlCixm).post(openOverflowRunnable);
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public View mo701RSAaYbLdHgwGP(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.m815fZsNJMl()) {
            actionView = super.mo701RSAaYbLdHgwGP(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo702qkFVOXoB(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f1004Cixm) {
            return false;
        }
        return super.mo702qkFVOXoB(viewGroup, i);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m934Cixm(ActionMenuView actionMenuView) {
        this.f721ZsNJMlCixm = actionMenuView;
        actionMenuView.mo738EcrQTnpuWeUzy(this.f718VOXoBRSAa);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo703ixm(boolean z) {
        super.mo703ixm(z);
        ((View) this.f721ZsNJMlCixm).requestLayout();
        MenuBuilder menuBuilder = this.f718VOXoBRSAa;
        boolean z2 = false;
        if (menuBuilder != null) {
            ArrayList arrayListM778DjtfZsNJMl = menuBuilder.m778DjtfZsNJMl();
            int size = arrayListM778DjtfZsNJMl.size();
            for (int i = 0; i < size; i++) {
                ActionProvider actionProviderMo679EcrQTnpuWeUzy = ((MenuItemImpl) arrayListM778DjtfZsNJMl.get(i)).mo679EcrQTnpuWeUzy();
                if (actionProviderMo679EcrQTnpuWeUzy != null) {
                    actionProviderMo679EcrQTnpuWeUzy.m4780lCixm(this);
                }
            }
        }
        MenuBuilder menuBuilder2 = this.f718VOXoBRSAa;
        ArrayList arrayListM789EcrQTnpuWeUz = menuBuilder2 != null ? menuBuilder2.m789EcrQTnpuWeUz() : null;
        if (this.f1001OXoBRSAa && arrayListM789EcrQTnpuWeUz != null) {
            int size2 = arrayListM789EcrQTnpuWeUz.size();
            if (size2 == 1) {
                z2 = !((MenuItemImpl) arrayListM789EcrQTnpuWeUz.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f1004Cixm == null) {
                this.f1004Cixm = new OverflowMenuButton(this.f725hKqkFVOX);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1004Cixm.getParent();
            if (viewGroup != this.f721ZsNJMlCixm) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1004Cixm);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f721ZsNJMlCixm;
                actionMenuView.addView(this.f1004Cixm, actionMenuView.m944lCixm());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.f1004Cixm;
            if (overflowMenuButton != null) {
                Object parent = overflowMenuButton.getParent();
                Object obj = this.f721ZsNJMlCixm;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1004Cixm);
                }
            }
        }
        ((ActionMenuView) this.f721ZsNJMlCixm).setOverflowReserved(this.f1001OXoBRSAa);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m935EcrQTnpuWeUz() {
        return m937LdHgwGPDjtfZsNJM() | m938jtfZsNJMlC();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo704puWeUzyhK(Context context, MenuBuilder menuBuilder) {
        super.mo704puWeUzyhK(context, menuBuilder);
        Resources resources = context.getResources();
        ActionBarPolicy actionBarPolicyM634EcrQTnpuWeUzy = ActionBarPolicy.m634EcrQTnpuWeUzy(context);
        if (!this.f1006YbLdHgw) {
            this.f1001OXoBRSAa = actionBarPolicyM634EcrQTnpuWeUzy.m637puWeUzyhK();
        }
        if (!this.f1002YbLdHgwGPDjtfZsN) {
            this.f995OXoBRS = actionBarPolicyM634EcrQTnpuWeUzy.m636ixm();
        }
        if (!this.f1003sNJMlCixm) {
            this.f1008VOXoBRSAaYb = actionBarPolicyM634EcrQTnpuWeUzy.m635RSAaYb();
        }
        int measuredWidth = this.f995OXoBRS;
        if (this.f1001OXoBRSAa) {
            if (this.f1004Cixm == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.f725hKqkFVOX);
                this.f1004Cixm = overflowMenuButton;
                if (this.f999eUzyhK) {
                    overflowMenuButton.setImageDrawable(this.f998XoBRSAaYbLdHgw);
                    this.f998XoBRSAaYbLdHgw = null;
                    this.f999eUzyhK = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1004Cixm.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1004Cixm.getMeasuredWidth();
        } else {
            this.f1004Cixm = null;
        }
        this.f994xb13f1487 = measuredWidth;
        this.f1000x6428a58a = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.core.view.ActionProvider.SubUiVisibilityListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo936zyhKqkFVOX(boolean z) {
        if (z) {
            super.mo698fZsNJMl(null);
            return;
        }
        MenuBuilder menuBuilder = this.f718VOXoBRSAa;
        if (menuBuilder != null) {
            menuBuilder.m804oBRSAaY(false);
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo705YbLdHgwGPDjtfZsN(MenuItemImpl menuItemImpl, MenuView.ItemView itemView) {
        itemView.mo686RSAaYb(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f721ZsNJMlCixm);
        if (this.f1005YbLdHgwG == null) {
            this.f1005YbLdHgwG = new ActionMenuPopupCallback();
        }
        actionMenuItemView.setPopupCallback(this.f1005YbLdHgwG);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m937LdHgwGPDjtfZsNJM() {
        Object obj;
        OpenOverflowRunnable openOverflowRunnable = this.f1011tfZsNJMlCixm;
        if (openOverflowRunnable != null && (obj = this.f721ZsNJMlCixm) != null) {
            ((View) obj).removeCallbacks(openOverflowRunnable);
            this.f1011tfZsNJMlCixm = null;
            return true;
        }
        OverflowPopup overflowPopup = this.f1010Cixm;
        if (overflowPopup == null) {
            return false;
        }
        overflowPopup.m855EcrQTnpuWeUzy();
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public boolean mo709OXoBRSAaYbL(int i, MenuItemImpl menuItemImpl) {
        return menuItemImpl.m814DjtfZs();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m938jtfZsNJMlC() {
        ActionButtonSubmenu actionButtonSubmenu = this.f997LdHgwGPDjtfZ;
        if (actionButtonSubmenu == null) {
            return false;
        }
        actionButtonSubmenu.m855EcrQTnpuWeUzy();
        return true;
    }
}
