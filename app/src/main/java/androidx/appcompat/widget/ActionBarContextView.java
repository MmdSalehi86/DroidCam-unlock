package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f940xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public TextView f941OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f942zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public CharSequence f943EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public View f944XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public View f945eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public CharSequence f946ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public LinearLayout f947OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f948sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public View f949Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public TextView f950YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f951VOXoBRSAaYb;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f943EcrQTnpuWeU;
    }

    public CharSequence getTitle() {
        return this.f946ZsNJMlCixm;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f919RSAaY;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m937LdHgwGPDjtfZsNJM();
            this.f919RSAaY.m938jtfZsNJMlC();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zM1630EcrQTnpuWeUzy = ViewUtils.m1630EcrQTnpuWeUzy(this);
        int paddingRight = zM1630EcrQTnpuWeUzy ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f949Cixm;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f949Cixm.getLayoutParams();
            int i5 = zM1630EcrQTnpuWeUzy ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zM1630EcrQTnpuWeUzy ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM872RSAaYb = AbsActionBarView.m872RSAaYb(paddingRight, i5, zM1630EcrQTnpuWeUzy);
            paddingRight = AbsActionBarView.m872RSAaYb(iM872RSAaYb + m877oBRSAaY(this.f949Cixm, iM872RSAaYb, paddingTop, paddingTop2, zM1630EcrQTnpuWeUzy), i6, zM1630EcrQTnpuWeUzy);
        }
        int iM877oBRSAaY = paddingRight;
        LinearLayout linearLayout = this.f947OXoBRSAa;
        if (linearLayout != null && this.f945eUzyhK == null && linearLayout.getVisibility() != 8) {
            iM877oBRSAaY += m877oBRSAaY(this.f947OXoBRSAa, iM877oBRSAaY, paddingTop, paddingTop2, zM1630EcrQTnpuWeUzy);
        }
        View view2 = this.f945eUzyhK;
        if (view2 != null) {
            m877oBRSAaY(view2, iM877oBRSAaY, paddingTop, paddingTop2, zM1630EcrQTnpuWeUzy);
        }
        int paddingLeft = zM1630EcrQTnpuWeUzy ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f918VOXoBRSAa;
        if (actionMenuView != null) {
            m877oBRSAaY(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM1630EcrQTnpuWeUzy);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f922LdHgwGPDjtfZsNJM;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        View view = this.f949Cixm;
        if (view != null) {
            int iM874ixm = m874ixm(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f949Cixm.getLayoutParams();
            paddingLeft = iM874ixm - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f918VOXoBRSAa;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m874ixm(this.f918VOXoBRSAa, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f947OXoBRSAa;
        if (linearLayout != null && this.f945eUzyhK == null) {
            if (this.f948sNJMlCixm) {
                this.f947OXoBRSAa.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f947OXoBRSAa.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.f947OXoBRSAa.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = m874ixm(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f945eUzyhK;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.f945eUzyhK.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.f922LdHgwGPDjtfZsNJM > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.f922LdHgwGPDjtfZsNJM = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f945eUzyhK;
        if (view2 != null) {
            removeView(view2);
        }
        this.f945eUzyhK = view;
        if (view != null && (linearLayout = this.f947OXoBRSAa) != null) {
            removeView(linearLayout);
            this.f947OXoBRSAa = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f943EcrQTnpuWeU = charSequence;
        m885fZsNJMl();
    }

    public void setTitle(CharSequence charSequence) {
        this.f946ZsNJMlCixm = charSequence;
        m885fZsNJMl();
        ViewCompat.m4936EcrQTnpuW(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f948sNJMlCixm) {
            requestLayout();
        }
        this.f948sNJMlCixm = z;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m884DjtfZs() {
        removeAllViews();
        this.f945eUzyhK = null;
        this.f918VOXoBRSAa = null;
        this.f919RSAaY = null;
        View view = this.f944XoBRSAaYbLdHgw;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m885fZsNJMl() {
        if (this.f947OXoBRSAa == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f947OXoBRSAa = linearLayout;
            this.f950YbLdHgw = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f941OXoBRS = (TextView) this.f947OXoBRSAa.findViewById(R.id.action_bar_subtitle);
            if (this.f940xb13f1487 != 0) {
                this.f950YbLdHgw.setTextAppearance(getContext(), this.f940xb13f1487);
            }
            if (this.f951VOXoBRSAaYb != 0) {
                this.f941OXoBRS.setTextAppearance(getContext(), this.f951VOXoBRSAaYb);
            }
        }
        this.f950YbLdHgw.setText(this.f946ZsNJMlCixm);
        this.f941OXoBRS.setText(this.f943EcrQTnpuWeU);
        boolean zIsEmpty = TextUtils.isEmpty(this.f946ZsNJMlCixm);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f943EcrQTnpuWeU);
        this.f941OXoBRS.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f947OXoBRSAa.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f947OXoBRSAa.getParent() == null) {
            addView(this.f947OXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m886lCixm(final ActionMode actionMode) {
        View view = this.f949Cixm;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f942zyhKq, (ViewGroup) this, false);
            this.f949Cixm = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f949Cixm);
        }
        View viewFindViewById = this.f949Cixm.findViewById(R.id.action_mode_close_button);
        this.f944XoBRSAaYbLdHgw = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                actionMode.mo549ixm();
            }
        });
        MenuBuilder menuBuilder = (MenuBuilder) actionMode.mo556oBRSAaY();
        ActionMenuPresenter actionMenuPresenter = this.f919RSAaY;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m935EcrQTnpuWeUz();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f919RSAaY = actionMenuPresenter2;
        actionMenuPresenter2.m931eUzyhK(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilder.m788ixm(this.f919RSAaY, this.f921EcrQTnpuWeUz);
        ActionMenuView actionMenuView = (ActionMenuView) this.f919RSAaY.mo699EcrQTnpuWeU(this);
        this.f918VOXoBRSAa = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f918VOXoBRSAa, layoutParams);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m887puWeUzyhK() {
        if (this.f949Cixm == null) {
            m884DjtfZs();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m888YbLdHgwGPDjtfZsN() {
        return this.f948sNJMlCixm;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat mo875jtfZsNJMlC(int i, long j) {
        return super.mo875jtfZsNJMlC(i, j);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo876qkFVOXoBRSAaY() {
        ActionMenuPresenter actionMenuPresenter = this.f919RSAaY;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m933OXoBRSAa();
        }
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, R.styleable.ActionMode, i, 0);
        setBackground(tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.ActionMode_background));
        this.f940xb13f1487 = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionMode_titleTextStyle, 0);
        this.f951VOXoBRSAaYb = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f922LdHgwGPDjtfZsNJM = tintTypedArrayM1521xm.m1531qkFVOXoB(R.styleable.ActionMode_height, 0);
        this.f942zyhKq = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionMode_closeItemLayout, R.layout.abc_action_mode_close_item_material);
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
    }
}
