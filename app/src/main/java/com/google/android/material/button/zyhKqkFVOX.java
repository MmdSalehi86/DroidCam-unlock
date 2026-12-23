package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.C0717hk;
import com.dev47apps.obsdroidcam.C0761ik;
import com.dev47apps.obsdroidcam.C0805jk;
import com.dev47apps.obsdroidcam.C1028oi;
import com.dev47apps.obsdroidcam.C2072puWeUzyhK;
import com.dev47apps.obsdroidcam.InterfaceC2307eUzyhKqk;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.zyhKqkFVOX;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.material.button.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zyhKqkFVOX extends LinearLayout {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final int f49170Cixm = AbstractC1249te.Widget_Material3_MaterialButtonGroup;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f49171lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f49172EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final EcrQTnpuWeUzy f49173VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Comparator f49174RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public C0761ik f49175zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public C0805jk f49176ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final List f49177EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Integer[] f49178LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public C0717hk f49179jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f49180hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.button.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements MaterialButton.EcrQTnpuWeUzy {
        public EcrQTnpuWeUzy() {
        }

        @Override // com.google.android.material.button.MaterialButton.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo45872zyhKqkFVOX(MaterialButton materialButton, boolean z) {
            zyhKqkFVOX.this.invalidate();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zyhKqkFVOX(Context context, AttributeSet attributeSet, int i) {
        int i2 = f49170Cixm;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        this.f49180hKqkFVOX = new ArrayList();
        this.f49177EcrQTnpuWeUz = new ArrayList();
        this.f49173VOXoBRSAa = new EcrQTnpuWeUzy();
        this.f49174RSAaY = new Comparator() { // from class: com.dev47apps.obsdroidcam.d5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return zyhKqkFVOX.m45893zyhKqkFVOX(this.f18795hKqkFVOX, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.f49172EcrQTnpuWeU = true;
        Context context2 = getContext();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialButtonGroup, i, i2, new int[0]);
        int i3 = AbstractC1294ue.MaterialButtonGroup_buttonSizeChange;
        if (typedArrayM20378lCixm.hasValue(i3)) {
            this.f49176ZsNJMlCixm = C0805jk.m20588EcrQTnpuWeUzy(context2, typedArrayM20378lCixm, i3);
        }
        int i4 = AbstractC1294ue.MaterialButtonGroup_shapeAppearance;
        if (typedArrayM20378lCixm.hasValue(i4)) {
            C0761ik c0761ikM20477EcrQTnpuWeUzy = C0761ik.m20477EcrQTnpuWeUzy(context2, typedArrayM20378lCixm, i4);
            this.f49175zyhKqkFVO = c0761ikM20477EcrQTnpuWeUzy;
            if (c0761ikM20477EcrQTnpuWeUzy == null) {
                this.f49175zyhKqkFVO = new C0761ik.EcrQTnpuWeUzy(C1028oi.m21028EcrQTnpuWeUzy(context2, typedArrayM20378lCixm.getResourceId(i4, 0), typedArrayM20378lCixm.getResourceId(AbstractC1294ue.MaterialButtonGroup_shapeAppearanceOverlay, 0)).m21078qkFVOXoB()).m20495fZsNJMl();
            }
        }
        int i5 = AbstractC1294ue.MaterialButtonGroup_innerCornerSize;
        if (typedArrayM20378lCixm.hasValue(i5)) {
            this.f49179jtfZsNJMlC = C0717hk.m20426EcrQTnpuWeUzy(context2, typedArrayM20378lCixm, i5, new C2072puWeUzyhK(0.0f));
        }
        this.f49171lCixm = typedArrayM20378lCixm.getDimensionPixelSize(AbstractC1294ue.MaterialButtonGroup_android_spacing, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialButtonGroup_android_enabled, true));
        typedArrayM20378lCixm.recycle();
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m45892fZsNJMl(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m45892fZsNJMl(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    private boolean m45892fZsNJMl(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ int m45893zyhKqkFVOX(zyhKqkFVOX zyhkqkfvox, MaterialButton materialButton, MaterialButton materialButton2) {
        zyhkqkfvox.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(zyhkqkfvox.indexOfChild(materialButton), zyhkqkfvox.indexOfChild(materialButton2));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        m45895DjtfZs();
        this.f49172EcrQTnpuWeU = true;
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.f49173VOXoBRSAa);
        this.f49180hKqkFVOX.add(materialButton.getShapeAppearanceModel());
        this.f49177EcrQTnpuWeUz.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m45903zyhKq();
        super.dispatchDraw(canvas);
    }

    public C0805jk getButtonSizeChange() {
        return this.f49176ZsNJMlCixm;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f49178LdHgwGPDjtfZsNJM;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public InterfaceC2307eUzyhKqk getInnerCornerSize() {
        return this.f49179jtfZsNJMlC.m20434oBRSAaY();
    }

    public C0717hk getInnerCornerSizeStateList() {
        return this.f49179jtfZsNJMlC;
    }

    public C1028oi getShapeAppearance() {
        C0761ik c0761ik = this.f49175zyhKqkFVO;
        if (c0761ik == null) {
            return null;
        }
        return c0761ik.m20483ixm(true);
    }

    public int getSpacing() {
        return this.f49171lCixm;
    }

    public C0761ik getStateListShapeAppearance() {
        return this.f49175zyhKqkFVO;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m45895DjtfZs();
            m45900ixm();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        m45898RSAaYbLdHgwGP();
        m45894EcrQTnpuWeUzy();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f49180hKqkFVOX.remove(iIndexOfChild);
            this.f49177EcrQTnpuWeUz.remove(iIndexOfChild);
        }
        this.f49172EcrQTnpuWeU = true;
        m45898RSAaYbLdHgwGP();
        m45895DjtfZs();
        m45894EcrQTnpuWeUzy();
    }

    public void setButtonSizeChange(C0805jk c0805jk) {
        if (this.f49176ZsNJMlCixm != c0805jk) {
            this.f49176ZsNJMlCixm = c0805jk;
            m45900ixm();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            m45904jtfZsNJMlC(i).setEnabled(z);
        }
    }

    public void setInnerCornerSize(InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        this.f49179jtfZsNJMlC = C0717hk.m20427ixm(interfaceC2307eUzyhKqk);
        this.f49172EcrQTnpuWeU = true;
        m45898RSAaYbLdHgwGP();
        invalidate();
    }

    public void setInnerCornerSizeStateList(C0717hk c0717hk) {
        this.f49179jtfZsNJMlC = c0717hk;
        this.f49172EcrQTnpuWeU = true;
        m45898RSAaYbLdHgwGP();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.f49172EcrQTnpuWeU = true;
        }
        super.setOrientation(i);
    }

    public void setShapeAppearance(C1028oi c1028oi) {
        this.f49175zyhKqkFVO = new C0761ik.EcrQTnpuWeUzy(c1028oi).m20495fZsNJMl();
        this.f49172EcrQTnpuWeU = true;
        m45898RSAaYbLdHgwGP();
        invalidate();
    }

    public void setSpacing(int i) {
        this.f49171lCixm = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(C0761ik c0761ik) {
        this.f49175zyhKqkFVO = c0761ik;
        this.f49172EcrQTnpuWeU = true;
        m45898RSAaYbLdHgwGP();
        invalidate();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45894EcrQTnpuWeUzy() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButtonM45904jtfZsNJMlC = m45904jtfZsNJMlC(i);
            MaterialButton materialButtonM45904jtfZsNJMlC2 = m45904jtfZsNJMlC(i - 1);
            if (this.f49171lCixm <= 0) {
                iMin = Math.min(materialButtonM45904jtfZsNJMlC.getStrokeWidth(), materialButtonM45904jtfZsNJMlC2.getStrokeWidth());
                materialButtonM45904jtfZsNJMlC.setShouldDrawSurfaceColorStroke(true);
                materialButtonM45904jtfZsNJMlC2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButtonM45904jtfZsNJMlC.setShouldDrawSurfaceColorStroke(false);
                materialButtonM45904jtfZsNJMlC2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsM45896RSAaYb = m45896RSAaYb(materialButtonM45904jtfZsNJMlC);
            if (getOrientation() == 0) {
                layoutParamsM45896RSAaYb.setMarginEnd(0);
                layoutParamsM45896RSAaYb.setMarginStart(this.f49171lCixm - iMin);
                layoutParamsM45896RSAaYb.topMargin = 0;
            } else {
                layoutParamsM45896RSAaYb.bottomMargin = 0;
                layoutParamsM45896RSAaYb.topMargin = this.f49171lCixm - iMin;
                layoutParamsM45896RSAaYb.setMarginStart(0);
            }
            materialButtonM45904jtfZsNJMlC.setLayoutParams(layoutParamsM45896RSAaYb);
        }
        m45899qkFVOXoB(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m45895DjtfZs() {
        for (int i = 0; i < getChildCount(); i++) {
            m45904jtfZsNJMlC(i).m45859EcrQTnpuWeU();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public LinearLayout.LayoutParams m45896RSAaYb(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final MaterialButton m45897lCixm(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (m45892fZsNJMl(i2)) {
                return m45904jtfZsNJMlC(i2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m45898RSAaYbLdHgwGP() {
        int iM20478puWeUzyhK;
        if (!(this.f49179jtfZsNJMlC == null && this.f49175zyhKqkFVO == null) && this.f49172EcrQTnpuWeU) {
            this.f49172EcrQTnpuWeU = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i = 0;
            while (i < childCount) {
                MaterialButton materialButtonM45904jtfZsNJMlC = m45904jtfZsNJMlC(i);
                if (materialButtonM45904jtfZsNJMlC.getVisibility() != 8) {
                    boolean z = i == firstVisibleChildIndex;
                    boolean z2 = i == lastVisibleChildIndex;
                    C0761ik.EcrQTnpuWeUzy ecrQTnpuWeUzyM45901puWeUzyhK = m45901puWeUzyhK(z, z2, i);
                    boolean z3 = getOrientation() == 0;
                    boolean zM22048puWeUzyhK = AbstractC1531zq.m22048puWeUzyhK(this);
                    if (z3) {
                        iM20478puWeUzyhK = z ? 5 : 0;
                        if (z2) {
                            iM20478puWeUzyhK |= 10;
                        }
                        if (zM22048puWeUzyhK) {
                            iM20478puWeUzyhK = C0761ik.m20478puWeUzyhK(iM20478puWeUzyhK);
                        }
                    } else {
                        iM20478puWeUzyhK = z ? 3 : 0;
                        if (z2) {
                            iM20478puWeUzyhK |= 12;
                        }
                    }
                    C0761ik c0761ikM20495fZsNJMl = ecrQTnpuWeUzyM45901puWeUzyhK.m20499zyhKq(this.f49179jtfZsNJMlC, ~iM20478puWeUzyhK).m20495fZsNJMl();
                    if (c0761ikM20495fZsNJMl.m20484jtfZsNJMlC()) {
                        materialButtonM45904jtfZsNJMlC.setStateListShapeAppearanceModel(c0761ikM20495fZsNJMl);
                    } else {
                        materialButtonM45904jtfZsNJMlC.setShapeAppearanceModel(c0761ikM20495fZsNJMl.m20483ixm(true));
                    }
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m45899qkFVOXoB(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m45904jtfZsNJMlC(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.setMarginEnd(0);
            layoutParams.setMarginStart(0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45900ixm() {
        if (this.f49176ZsNJMlCixm == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int iMin = Integer.MAX_VALUE;
        for (int i = firstVisibleChildIndex; i <= lastVisibleChildIndex; i++) {
            if (m45892fZsNJMl(i)) {
                int iM45906oBRSAaY = m45906oBRSAaY(i);
                if (i != firstVisibleChildIndex && i != lastVisibleChildIndex) {
                    iM45906oBRSAaY /= 2;
                }
                iMin = Math.min(iMin, iM45906oBRSAaY);
            }
        }
        int i2 = firstVisibleChildIndex;
        while (i2 <= lastVisibleChildIndex) {
            if (m45892fZsNJMl(i2)) {
                m45904jtfZsNJMlC(i2).setSizeChange(this.f49176ZsNJMlCixm);
                m45904jtfZsNJMlC(i2).setWidthChangeMax((i2 == firstVisibleChildIndex || i2 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final C0761ik.EcrQTnpuWeUzy m45901puWeUzyhK(boolean z, boolean z2, int i) {
        C0761ik c0761ik = this.f49175zyhKqkFVO;
        if (c0761ik == null || (!z && !z2)) {
            c0761ik = (C0761ik) this.f49177EcrQTnpuWeUz.get(i);
        }
        return c0761ik == null ? new C0761ik.EcrQTnpuWeUzy((C1028oi) this.f49180hKqkFVOX.get(i)) : c0761ik.m20482lCixm();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m45902YbLdHgwGPDjtfZsN(MaterialButton materialButton, int i) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonM45897lCixm = m45897lCixm(iIndexOfChild);
        MaterialButton materialButtonM45905qkFVOXoBRSAaY = m45905qkFVOXoBRSAaY(iIndexOfChild);
        if (materialButtonM45897lCixm == null && materialButtonM45905qkFVOXoBRSAaY == null) {
            return;
        }
        if (materialButtonM45897lCixm == null) {
            materialButtonM45905qkFVOXoBRSAaY.setDisplayedWidthDecrease(i);
        }
        if (materialButtonM45905qkFVOXoBRSAaY == null) {
            materialButtonM45897lCixm.setDisplayedWidthDecrease(i);
        }
        if (materialButtonM45897lCixm == null || materialButtonM45905qkFVOXoBRSAaY == null) {
            return;
        }
        materialButtonM45897lCixm.setDisplayedWidthDecrease(i / 2);
        materialButtonM45905qkFVOXoBRSAaY.setDisplayedWidthDecrease((i + 1) / 2);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m45903zyhKq() {
        TreeMap treeMap = new TreeMap(this.f49174RSAaY);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m45904jtfZsNJMlC(i), Integer.valueOf(i));
        }
        this.f49178LdHgwGPDjtfZsNJM = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public MaterialButton m45904jtfZsNJMlC(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final MaterialButton m45905qkFVOXoBRSAaY(int i) {
        int childCount = getChildCount();
        do {
            i++;
            if (i >= childCount) {
                return null;
            }
        } while (!m45892fZsNJMl(i));
        return m45904jtfZsNJMlC(i);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m45906oBRSAaY(int i) {
        if (!m45892fZsNJMl(i) || this.f49176ZsNJMlCixm == null) {
            return 0;
        }
        int iMax = Math.max(0, this.f49176ZsNJMlCixm.m20590ixm(m45904jtfZsNJMlC(i).getWidth()));
        MaterialButton materialButtonM45897lCixm = m45897lCixm(i);
        int allowedWidthDecrease = materialButtonM45897lCixm == null ? 0 : materialButtonM45897lCixm.getAllowedWidthDecrease();
        MaterialButton materialButtonM45905qkFVOXoBRSAaY = m45905qkFVOXoBRSAaY(i);
        return Math.min(iMax, allowedWidthDecrease + (materialButtonM45905qkFVOXoBRSAaY != null ? materialButtonM45905qkFVOXoBRSAaY.getAllowedWidthDecrease() : 0));
    }
}
