package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0979ne;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1833lCixm;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends AbstractC1833lCixm implements MenuView.ItemView {

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final int[] f49457SAaYbLdH = {R.attr.state_checked};

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public ColorStateList f49458vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f49459;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final CheckedTextView f49460LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f49461x6428a58a;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public Drawable f49462Cixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public MenuItemImpl f49463YbLdHgwG;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final AccessibilityDelegateCompat f49464MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f49465ixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f49466Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f49467Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public FrameLayout f49468tfZsNJMlCixm;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AccessibilityDelegateCompat {
        public zyhKqkFVOX() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5328hKqkFVOXoB(NavigationMenuItemView.this.f49465ixm);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f49468tfZsNJMlCixm == null) {
                this.f49468tfZsNJMlCixm = (FrameLayout) ((ViewStub) findViewById(AbstractC1024oe.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f49468tfZsNJMlCixm.removeAllViews();
            this.f49468tfZsNJMlCixm.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f49463YbLdHgwG;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.f49463YbLdHgwG;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f49463YbLdHgwG.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f49457SAaYbLdH);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f49465ixm != z) {
            this.f49465ixm = z;
            this.f49464MlCixm.mo4769DjtfZs(this.f49460LdHgwGPDjtfZ, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f49460LdHgwGPDjtfZ.setChecked(z);
        CheckedTextView checkedTextView = this.f49460LdHgwGPDjtfZ;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.f49467Cixm) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f49459) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                drawable.setTintList(this.f49458vIEcrQTnpuWeU);
            }
            int i = this.f49466Cixm;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f49461x6428a58a) {
            if (this.f49462Cixm == null) {
                Drawable drawableM4179oBRSAaY = ResourcesCompat.m4179oBRSAaY(getResources(), AbstractC0979ne.navigation_empty_icon, getContext().getTheme());
                this.f49462Cixm = drawableM4179oBRSAaY;
                if (drawableM4179oBRSAaY != null) {
                    int i2 = this.f49466Cixm;
                    drawableM4179oBRSAaY.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f49462Cixm;
        }
        this.f49460LdHgwGPDjtfZ.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f49460LdHgwGPDjtfZ.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f49466Cixm = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f49458vIEcrQTnpuWeU = colorStateList;
        this.f49459 = colorStateList != null;
        MenuItemImpl menuItemImpl = this.f49463YbLdHgwG;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f49460LdHgwGPDjtfZ.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f49461x6428a58a = z;
    }

    public void setTextAppearance(int i) {
        TextViewCompat.m5664zyhKq(this.f49460LdHgwGPDjtfZ, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f49460LdHgwGPDjtfZ.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f49460LdHgwGPDjtfZ.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo686RSAaYb(MenuItemImpl menuItemImpl, int i) {
        this.f49463YbLdHgwG = menuItemImpl;
        if (menuItemImpl.getItemId() > 0) {
            setId(menuItemImpl.getItemId());
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(m46311LdHgwGPDjtfZsNJM());
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.m1610zyhKqkFVOX(this, menuItemImpl.getTooltipText());
        m46310RSAaY();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m46310RSAaY() {
        if (m46312jtfZsNJMlC()) {
            this.f49460LdHgwGPDjtfZ.setVisibility(8);
            FrameLayout frameLayout = this.f49468tfZsNJMlCixm;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.f49468tfZsNJMlCixm.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f49460LdHgwGPDjtfZ.setVisibility(0);
        FrameLayout frameLayout2 = this.f49468tfZsNJMlCixm;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.f49468tfZsNJMlCixm.setLayoutParams(layoutParams2);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo689ixm() {
        return false;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final StateListDrawable m46311LdHgwGPDjtfZsNJM() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f49457SAaYbLdH, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m46312jtfZsNJMlC() {
        return this.f49463YbLdHgwG.getTitle() == null && this.f49463YbLdHgwG.getIcon() == null && this.f49463YbLdHgwG.getActionView() != null;
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f49467Cixm = true;
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX();
        this.f49464MlCixm = zyhkqkfvox;
        setOrientation(0);
        LayoutInflater.from(context).inflate(AbstractC1114qe.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(AbstractC0934me.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(AbstractC1024oe.design_menu_item_text);
        this.f49460LdHgwGPDjtfZ = checkedTextView;
        ViewCompat.m4955kFVOXoBRSAaY(checkedTextView, zyhkqkfvox);
    }
}
