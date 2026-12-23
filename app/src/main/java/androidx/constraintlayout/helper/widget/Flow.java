package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public androidx.constraintlayout.core.widgets.Flow f3494XoBRSAaYbLdHgw;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i, int i2) {
        mo2891AaYbLdHgwGPDjtfZ(this.f3494XoBRSAaYbLdHgw, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.f3494XoBRSAaYbLdHgw.m2740Cixm(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f3494XoBRSAaYbLdHgw.m2735npuWeUzy(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f3494XoBRSAaYbLdHgw.m2736RSAaYbLdHgw(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f3494XoBRSAaYbLdHgw.m2727HgwGPDjtfZsNJM(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f3494XoBRSAaYbLdHgw.m2725QTnpuWeUzyhK(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f3494XoBRSAaYbLdHgw.m2732ixm(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f3494XoBRSAaYbLdHgw.m2721ZsNJMl(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f3494XoBRSAaYbLdHgw.m2718xm(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f3494XoBRSAaYbLdHgw.m2733xd714511d(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f3494XoBRSAaYbLdHgw.m2730XoB(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.f3494XoBRSAaYbLdHgw.m2788gwGPDjtfZ(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f3494XoBRSAaYbLdHgw.m2772EcrQTnpuWeUzy(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f3494XoBRSAaYbLdHgw.m2770x6321fc81(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f3494XoBRSAaYbLdHgw.m2784bLdHgwGPDj(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f3494XoBRSAaYbLdHgw.m2786hKqkFVOXo(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f3494XoBRSAaYbLdHgw.m2737(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f3494XoBRSAaYbLdHgw.m2720VOXoBRSAa(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f3494XoBRSAaYbLdHgw.m2731puWeUzyhKqkFV(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f3494XoBRSAaYbLdHgw.m2717x2c73e2ee(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f3494XoBRSAaYbLdHgw.m2734m(i);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void mo2890EcrQTnpuWeU(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo2890EcrQTnpuWeU(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Flow) {
            androidx.constraintlayout.core.widgets.Flow flow = (androidx.constraintlayout.core.widgets.Flow) helperWidget;
            int i = layoutParams.f4249tfZsNJMlCixm;
            if (i != -1) {
                flow.m2730XoB(i);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo2887RSAaYbLdHgwGP(AttributeSet attributeSet) {
        super.mo2887RSAaYbLdHgwGP(attributeSet);
        this.f3494XoBRSAaYbLdHgw = new androidx.constraintlayout.core.widgets.Flow();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f3494XoBRSAaYbLdHgw.m2730XoB(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_padding) {
                    this.f3494XoBRSAaYbLdHgw.m2788gwGPDjtfZ(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.f3494XoBRSAaYbLdHgw.m2778bLdHgwGPD(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f3494XoBRSAaYbLdHgw.m2774Cixm(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f3494XoBRSAaYbLdHgw.m2770x6321fc81(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f3494XoBRSAaYbLdHgw.m2786hKqkFVOXo(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f3494XoBRSAaYbLdHgw.m2784bLdHgwGPDj(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f3494XoBRSAaYbLdHgw.m2772EcrQTnpuWeUzy(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f3494XoBRSAaYbLdHgw.m2734m(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2718xm(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2717x2c73e2ee(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2735npuWeUzy(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2738Cixm(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2727HgwGPDjtfZsNJM(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f3494XoBRSAaYbLdHgw.m2741x6fab2f24(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2732ixm(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2740Cixm(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2729GPDjtfZsNJ(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2736RSAaYbLdHgw(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2739NJMlCixm(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f3494XoBRSAaYbLdHgw.m2720VOXoBRSAa(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f3494XoBRSAaYbLdHgw.m2725QTnpuWeUzyhK(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f3494XoBRSAaYbLdHgw.m2737(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f3494XoBRSAaYbLdHgw.m2721ZsNJMl(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f3494XoBRSAaYbLdHgw.m2731puWeUzyhKqkFV(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f3494XoBRSAaYbLdHgw.m2733xd714511d(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f4147RSAaY = this.f3494XoBRSAaYbLdHgw;
        m3289sNJMlCixm();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void mo2891AaYbLdHgwGPDjtfZ(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (virtualLayout == null) {
            setMeasuredDimension(0, 0);
        } else {
            virtualLayout.mo2719RSAaYbLdHg(mode, size, mode2, size2);
            setMeasuredDimension(virtualLayout.m2785hKqkFVOX(), virtualLayout.m2769GPDjtfZsNJ());
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo2892zyhKqkFVOX(ConstraintWidget constraintWidget, boolean z) {
        this.f3494XoBRSAaYbLdHgw.m2783oBRSAaYbLdHgwGPDj(z);
    }
}
