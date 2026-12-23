package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f930lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f931EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public View f932VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public View f933RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Drawable f934zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f935ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public View f936EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Drawable f937LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Drawable f938jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f939hKqkFVOX;

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m883zyhKqkFVOX(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new ActionBarBackgroundDrawable(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBar);
        this.f937LdHgwGPDjtfZsNJM = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_background);
        this.f938jtfZsNJMlC = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundStacked);
        this.f931EcrQTnpuWeU = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ActionBar_height, -1);
        boolean z = true;
        if (getId() == R.id.split_action_bar) {
            this.f930lCixm = true;
            this.f934zyhKqkFVO = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f930lCixm ? this.f937LdHgwGPDjtfZsNJM != null || this.f938jtfZsNJMlC != null : this.f934zyhKqkFVO != null) {
            z = false;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f937LdHgwGPDjtfZsNJM;
        if (drawable != null && drawable.isStateful()) {
            this.f937LdHgwGPDjtfZsNJM.setState(getDrawableState());
        }
        Drawable drawable2 = this.f938jtfZsNJMlC;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f938jtfZsNJMlC.setState(getDrawableState());
        }
        Drawable drawable3 = this.f934zyhKqkFVO;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f934zyhKqkFVO.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f936EcrQTnpuWeUz;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f937LdHgwGPDjtfZsNJM;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f938jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f934zyhKqkFVO;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f932VOXoBRSAa = findViewById(R.id.action_bar);
        this.f933RSAaY = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f939hKqkFVOX || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
  0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f936EcrQTnpuWeUz;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i5 = layoutParams.bottomMargin;
            view.layout(i, measuredHeight2 - i5, i3, measuredHeight - i5);
        }
        if (this.f930lCixm) {
            Drawable drawable2 = this.f934zyhKqkFVO;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = z3;
            }
        } else {
            if (this.f937LdHgwGPDjtfZsNJM != null) {
                if (this.f932VOXoBRSAa.getVisibility() == 0) {
                    this.f937LdHgwGPDjtfZsNJM.setBounds(this.f932VOXoBRSAa.getLeft(), this.f932VOXoBRSAa.getTop(), this.f932VOXoBRSAa.getRight(), this.f932VOXoBRSAa.getBottom());
                } else {
                    View view2 = this.f933RSAaY;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f937LdHgwGPDjtfZsNJM.setBounds(0, 0, 0, 0);
                    } else {
                        this.f937LdHgwGPDjtfZsNJM.setBounds(this.f933RSAaY.getLeft(), this.f933RSAaY.getTop(), this.f933RSAaY.getRight(), this.f933RSAaY.getBottom());
                    }
                }
                z3 = true;
            }
            this.f935ZsNJMlCixm = z4;
            if (!z4 || (drawable = this.f938jtfZsNJMlC) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iM882zyhKqkFVOX;
        int i3;
        if (this.f932VOXoBRSAa == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f931EcrQTnpuWeU) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        }
        super.onMeasure(i, i2);
        if (this.f932VOXoBRSAa == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.f936EcrQTnpuWeUz;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (m881EcrQTnpuWeUzy(this.f932VOXoBRSAa)) {
            iM882zyhKqkFVOX = !m881EcrQTnpuWeUzy(this.f933RSAaY) ? m882zyhKqkFVOX(this.f933RSAaY) : 0;
        } else {
            iM882zyhKqkFVOX = m882zyhKqkFVOX(this.f932VOXoBRSAa);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iM882zyhKqkFVOX + m882zyhKqkFVOX(this.f936EcrQTnpuWeUz), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f937LdHgwGPDjtfZsNJM;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f937LdHgwGPDjtfZsNJM);
        }
        this.f937LdHgwGPDjtfZsNJM = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f932VOXoBRSAa;
            if (view != null) {
                this.f937LdHgwGPDjtfZsNJM.setBounds(view.getLeft(), this.f932VOXoBRSAa.getTop(), this.f932VOXoBRSAa.getRight(), this.f932VOXoBRSAa.getBottom());
            }
        }
        boolean z = false;
        if (!this.f930lCixm ? !(this.f937LdHgwGPDjtfZsNJM != null || this.f938jtfZsNJMlC != null) : this.f934zyhKqkFVO == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        Api21Impl.m883zyhKqkFVOX(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f934zyhKqkFVO;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f934zyhKqkFVO);
        }
        this.f934zyhKqkFVO = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f930lCixm && (drawable2 = this.f934zyhKqkFVO) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f930lCixm ? !(this.f937LdHgwGPDjtfZsNJM != null || this.f938jtfZsNJMlC != null) : this.f934zyhKqkFVO == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        Api21Impl.m883zyhKqkFVOX(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f938jtfZsNJMlC;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f938jtfZsNJMlC);
        }
        this.f938jtfZsNJMlC = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f935ZsNJMlCixm && (drawable2 = this.f938jtfZsNJMlC) != null) {
                drawable2.setBounds(this.f936EcrQTnpuWeUz.getLeft(), this.f936EcrQTnpuWeUz.getTop(), this.f936EcrQTnpuWeUz.getRight(), this.f936EcrQTnpuWeUz.getBottom());
            }
        }
        boolean z = false;
        if (!this.f930lCixm ? !(this.f937LdHgwGPDjtfZsNJM != null || this.f938jtfZsNJMlC != null) : this.f934zyhKqkFVO == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        Api21Impl.m883zyhKqkFVOX(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f936EcrQTnpuWeUz;
        if (view != null) {
            removeView(view);
        }
        this.f936EcrQTnpuWeUz = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f939hKqkFVOX = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f937LdHgwGPDjtfZsNJM;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f938jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f934zyhKqkFVO;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f937LdHgwGPDjtfZsNJM && !this.f930lCixm) {
            return true;
        }
        if (drawable == this.f938jtfZsNJMlC && this.f935ZsNJMlCixm) {
            return true;
        }
        return (drawable == this.f934zyhKqkFVO && this.f930lCixm) || super.verifyDrawable(drawable);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m881EcrQTnpuWeUzy(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m882zyhKqkFVOX(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
