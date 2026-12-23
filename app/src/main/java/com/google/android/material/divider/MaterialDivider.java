package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.C1007o5;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final int f49438jtfZsNJMlC = AbstractC1249te.Widget_MaterialComponents_MaterialDivider;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f49439VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f49440RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f49441EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f49442LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C1007o5 f49443hKqkFVOX;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.materialDividerStyle);
    }

    public int getDividerColor() {
        return this.f49439VOXoBRSAa;
    }

    public int getDividerInsetEnd() {
        return this.f49442LdHgwGPDjtfZsNJM;
    }

    public int getDividerInsetStart() {
        return this.f49440RSAaY;
    }

    public int getDividerThickness() {
        return this.f49441EcrQTnpuWeUz;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = getLayoutDirection() == 1;
        int i2 = z ? this.f49442LdHgwGPDjtfZsNJM : this.f49440RSAaY;
        if (z) {
            width = getWidth();
            i = this.f49440RSAaY;
        } else {
            width = getWidth();
            i = this.f49442LdHgwGPDjtfZsNJM;
        }
        this.f49443hKqkFVOX.setBounds(i2, 0, width - i, getBottom() - getTop());
        this.f49443hKqkFVOX.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f49441EcrQTnpuWeUz;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i) {
        if (this.f49439VOXoBRSAa != i) {
            this.f49439VOXoBRSAa = i;
            this.f49443hKqkFVOX.m20973Cixm(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(int i) {
        setDividerColor(ContextCompat.m4029ixm(getContext(), i));
    }

    public void setDividerInsetEnd(int i) {
        this.f49442LdHgwGPDjtfZsNJM = i;
    }

    public void setDividerInsetEndResource(int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(int i) {
        this.f49440RSAaY = i;
    }

    public void setDividerInsetStartResource(int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(int i) {
        if (this.f49441EcrQTnpuWeUz != i) {
            this.f49441EcrQTnpuWeUz = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i) {
        int i2 = f49438jtfZsNJMlC;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.f49443hKqkFVOX = new C1007o5();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialDivider, i, i2, new int[0]);
        this.f49441EcrQTnpuWeUz = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.MaterialDivider_dividerThickness, getResources().getDimensionPixelSize(AbstractC0934me.material_divider_thickness));
        this.f49440RSAaY = typedArrayM20378lCixm.getDimensionPixelOffset(AbstractC1294ue.MaterialDivider_dividerInsetStart, 0);
        this.f49442LdHgwGPDjtfZsNJM = typedArrayM20378lCixm.getDimensionPixelOffset(AbstractC1294ue.MaterialDivider_dividerInsetEnd, 0);
        setDividerColor(AbstractC0962n5.m20824zyhKqkFVOX(context2, typedArrayM20378lCixm, AbstractC1294ue.MaterialDivider_dividerColor).getDefaultColor());
        typedArrayM20378lCixm.recycle();
    }
}
