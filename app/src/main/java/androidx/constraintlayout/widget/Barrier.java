package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f4124EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public androidx.constraintlayout.core.widgets.Barrier f4125XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f4126Cixm;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f4125XoBRSAaYbLdHgw.m2517xa7fb02d5();
    }

    public int getMargin() {
        return this.f4125XoBRSAaYbLdHgw.m2515GPDjtfZsNJ();
    }

    public int getType() {
        return this.f4124EcrQTnpuWeU;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f4125XoBRSAaYbLdHgw.m2523Cixm(z);
    }

    public void setDpMargin(int i) {
        this.f4125XoBRSAaYbLdHgw.m2521MlCixm((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.f4125XoBRSAaYbLdHgw.m2521MlCixm(i);
    }

    public void setType(int i) {
        this.f4124EcrQTnpuWeU = i;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo2890EcrQTnpuWeU(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo2890EcrQTnpuWeU(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            androidx.constraintlayout.core.widgets.Barrier barrier = (androidx.constraintlayout.core.widgets.Barrier) helperWidget;
            m3273AaYbLdHgwGPDjtfZ(barrier, constraint.f4296oBRSAaY.f4323Cixm, ((ConstraintWidgetContainer) helperWidget.m2608OXoBRSAa()).m2689oBRSAaYbLdHgw());
            barrier.m2523Cixm(constraint.f4296oBRSAaY.f4326AaYbLdH);
            barrier.m2521MlCixm(constraint.f4296oBRSAaY.f4312RSAaYbLdHg);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo2887RSAaYbLdHgwGP(AttributeSet attributeSet) {
        super.mo2887RSAaYbLdHgwGP(attributeSet);
        this.f4125XoBRSAaYbLdHgw = new androidx.constraintlayout.core.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f4125XoBRSAaYbLdHgw.m2523Cixm(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f4125XoBRSAaYbLdHgw.m2521MlCixm(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f4147RSAaY = this.f4125XoBRSAaYbLdHgw;
        m3289sNJMlCixm();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m3273AaYbLdHgwGPDjtfZ(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f4126Cixm = i;
        if (z) {
            int i2 = this.f4124EcrQTnpuWeU;
            if (i2 == 5) {
                this.f4126Cixm = 1;
            } else if (i2 == 6) {
                this.f4126Cixm = 0;
            }
        } else {
            int i3 = this.f4124EcrQTnpuWeU;
            if (i3 == 5) {
                this.f4126Cixm = 0;
            } else if (i3 == 6) {
                this.f4126Cixm = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            ((androidx.constraintlayout.core.widgets.Barrier) constraintWidget).m2519sNJMlCixm(this.f4126Cixm);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo2892zyhKqkFVOX(ConstraintWidget constraintWidget, boolean z) {
        m3273AaYbLdHgwGPDjtfZ(constraintWidget, this.f4124EcrQTnpuWeU, z);
    }
}
