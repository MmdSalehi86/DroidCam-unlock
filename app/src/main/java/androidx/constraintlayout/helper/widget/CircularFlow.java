package androidx.constraintlayout.helper.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static float f3482x6428a58a;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static int f3483Cixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f3484xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f3485OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Float f3486zyhKq;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ConstraintLayout f3487XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f3488eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public float[] f3489OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public Integer f3490YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public String f3491sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int[] f3492YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public String f3493VOXoBRSAaYb;

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.f3484xb13f1487 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m2889hKqkFVOX(str.substring(i).trim());
                return;
            } else {
                m2889hKqkFVOX(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.f3485OXoBRS = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m2888EcrQTnpuWeUz(str.substring(i).trim());
                return;
            } else {
                m2888EcrQTnpuWeUz(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f3489OXoBRSAa, this.f3484xb13f1487);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f3492YbLdHgw, this.f3485OXoBRS);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3493VOXoBRSAaYb;
        if (str != null) {
            this.f3489OXoBRSAa = new float[1];
            setAngles(str);
        }
        String str2 = this.f3491sNJMlCixm;
        if (str2 != null) {
            this.f3492YbLdHgw = new int[1];
            setRadius(str2);
        }
        Float f = this.f3486zyhKq;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.f3490YbLdHgwGPDjtfZsN;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        m2886VOXoBRSAa();
    }

    public void setDefaultAngle(float f) {
        f3482x6428a58a = f;
    }

    public void setDefaultRadius(int i) {
        f3483Cixm = i;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m2886VOXoBRSAa() {
        this.f3487XoBRSAaYbLdHgw = (ConstraintLayout) getParent();
        for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
            View viewM3303lCixm = this.f3487XoBRSAaYbLdHgw.m3303lCixm(this.f4153hKqkFVOX[i]);
            if (viewM3303lCixm != null) {
                int i2 = f3483Cixm;
                float f = f3482x6428a58a;
                int[] iArr = this.f3492YbLdHgw;
                if (iArr == null || i >= iArr.length) {
                    Integer num = this.f3490YbLdHgwGPDjtfZsN;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) this.f4149ZsNJMlCixm.get(Integer.valueOf(viewM3303lCixm.getId()))));
                    } else {
                        this.f3485OXoBRS++;
                        if (this.f3492YbLdHgw == null) {
                            this.f3492YbLdHgw = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f3492YbLdHgw = radius;
                        radius[this.f3485OXoBRS - 1] = i2;
                    }
                } else {
                    i2 = iArr[i];
                }
                float[] fArr = this.f3489OXoBRSAa;
                if (fArr == null || i >= fArr.length) {
                    Float f2 = this.f3486zyhKq;
                    if (f2 == null || f2.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) this.f4149ZsNJMlCixm.get(Integer.valueOf(viewM3303lCixm.getId()))));
                    } else {
                        this.f3484xb13f1487++;
                        if (this.f3489OXoBRSAa == null) {
                            this.f3489OXoBRSAa = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f3489OXoBRSAa = angles;
                        angles[this.f3484xb13f1487 - 1] = f;
                    }
                } else {
                    f = fArr[i];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewM3303lCixm.getLayoutParams();
                layoutParams.f4243zyhKqkFVOX = f;
                layoutParams.f4215RSAaYbLdHgwGP = this.f3488eUzyhK;
                layoutParams.f4193EcrQTnpuWeU = i2;
                viewM3303lCixm.setLayoutParams(layoutParams);
            }
        }
        m3292puWeUzyhK();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo2887RSAaYbLdHgwGP(AttributeSet attributeSet) {
        super.mo2887RSAaYbLdHgwGP(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.f3488eUzyhK = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3493VOXoBRSAaYb = string;
                    setAngles(string);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f3491sNJMlCixm = string2;
                    setRadius(string2);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, f3482x6428a58a));
                    this.f3486zyhKq = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f3483Cixm));
                    this.f3490YbLdHgwGPDjtfZsN = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m2888EcrQTnpuWeUz(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.f4146VOXoBRSAa == null || (iArr = this.f3492YbLdHgw) == null) {
            return;
        }
        if (this.f3485OXoBRS + 1 > iArr.length) {
            this.f3492YbLdHgw = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f3492YbLdHgw[this.f3485OXoBRS] = (int) (Integer.parseInt(str) * this.f4146VOXoBRSAa.getResources().getDisplayMetrics().density);
        this.f3485OXoBRS++;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m2889hKqkFVOX(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f4146VOXoBRSAa == null || (fArr = this.f3489OXoBRSAa) == null) {
            return;
        }
        if (this.f3484xb13f1487 + 1 > fArr.length) {
            this.f3489OXoBRSAa = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f3489OXoBRSAa[this.f3484xb13f1487] = Integer.parseInt(str);
        this.f3484xb13f1487++;
    }
}
