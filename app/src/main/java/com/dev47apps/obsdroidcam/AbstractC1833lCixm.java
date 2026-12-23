package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᵽé㒍úኪl㚏þ㶾ùᗪò㓭ÿᄢCᮿµ㒝ñᡔå㭄iᲷxዀmቮË, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1833lCixm extends LinearLayoutCompat {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Rect f21650xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Drawable f21651OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f21652zyhKq;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f21653YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f21654sNJMlCixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Rect f21655VOXoBRSAaYb;

    public AbstractC1833lCixm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f21650xb13f1487 = new Rect();
        this.f21655VOXoBRSAaYb = new Rect();
        this.f21654sNJMlCixm = 119;
        this.f21652zyhKq = true;
        this.f21653YbLdHgwGPDjtfZsN = false;
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context, attributeSet, AbstractC1294ue.ForegroundLinearLayout, i, 0, new int[0]);
        this.f21654sNJMlCixm = typedArrayM20378lCixm.getInt(AbstractC1294ue.ForegroundLinearLayout_android_foregroundGravity, this.f21654sNJMlCixm);
        Drawable drawable = typedArrayM20378lCixm.getDrawable(AbstractC1294ue.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f21652zyhKq = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.ForegroundLinearLayout_foregroundInsidePadding, true);
        typedArrayM20378lCixm.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f21651OXoBRS;
        if (drawable != null) {
            if (this.f21653YbLdHgwGPDjtfZsN) {
                this.f21653YbLdHgwGPDjtfZsN = false;
                Rect rect = this.f21650xb13f1487;
                Rect rect2 = this.f21655VOXoBRSAaYb;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f21652zyhKq) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f21654sNJMlCixm, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f21651OXoBRS;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f21651OXoBRS;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f21651OXoBRS.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f21651OXoBRS;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f21654sNJMlCixm;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21651OXoBRS;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f21653YbLdHgwGPDjtfZsN = z | this.f21653YbLdHgwGPDjtfZsN;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f21653YbLdHgwGPDjtfZsN = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f21651OXoBRS;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f21651OXoBRS);
            }
            this.f21651OXoBRS = drawable;
            this.f21653YbLdHgwGPDjtfZsN = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f21654sNJMlCixm == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f21654sNJMlCixm != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f21654sNJMlCixm = i;
            if (i == 119 && this.f21651OXoBRS != null) {
                this.f21651OXoBRS.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21651OXoBRS;
    }
}
