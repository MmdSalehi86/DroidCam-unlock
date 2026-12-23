package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.dev47apps.obsdroidcam.AbstractC0178Ae;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0889le;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends AbstractC0178Ae implements ClockHandView.EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final ClockHandView f49658vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final float[] f49659RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final int f49660hKqkFVOXoB;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final int f49661EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final Rect f49662;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public float f49663x30d4d93a;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final int[] f49664Cixm;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final ColorStateList f49665AaYbLdH;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final int f49666kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final SparseArray f49667SAaYbLdH;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final RectF f49668Cixm;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final AccessibilityDelegateCompat f49669zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final Rect f49670MlCixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final int f49671JMlC;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public String[] f49672jtfZsNJMl;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AccessibilityDelegateCompat {
        public EcrQTnpuWeUzy() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.mo4771fZsNJMl(view, i, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f49662);
            float fCenterX = ClockFaceView.this.f49662.centerX();
            float fCenterY = ClockFaceView.this.f49662.centerY();
            ClockFaceView.this.f49658vIEcrQTnpuWeU.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f49658vIEcrQTnpuWeU.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            int iIntValue = ((Integer) view.getTag(AbstractC1024oe.material_value_index)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfoCompat.m5406fZsNJMl((View) ClockFaceView.this.f49667SAaYbLdH.get(iIntValue - 1));
            }
            accessibilityNodeInfoCompat.m5372xm(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m5443zyhKqkFVOX(0, 1, iIntValue, 1, false, view.isSelected()));
            accessibilityNodeInfoCompat.m5342AaYbLdH(true);
            accessibilityNodeInfoCompat.m5323EcrQTnpuWeUzy(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5526lCixm);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements ViewTreeObserver.OnPreDrawListener {
        public zyhKqkFVOX() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo16950lCixm(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f49658vIEcrQTnpuWeU.m46578lCixm()) - ClockFaceView.this.f49666kFVOXoBRSAaY);
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0844ke.materialClockStyle);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static float m46564sNJMlCixm(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m5319TnpuWeUzyhK(accessibilityNodeInfo).m5408oBRSAaYb(AccessibilityNodeInfoCompat.CollectionInfoCompat.m5442zyhKqkFVOX(1, this.f49672jtfZsNJMl.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m46567OXoBRS();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM46564sNJMlCixm = (int) (this.f49660hKqkFVOXoB / m46564sNJMlCixm(this.f49671JMlC / displayMetrics.heightPixels, this.f49661EcrQTnpuW / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM46564sNJMlCixm, 1073741824);
        setMeasuredDimension(iM46564sNJMlCixm, iM46564sNJMlCixm);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0178Ae
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public void mo16950lCixm(int i) {
        if (i != m16953zyhKqkFVO()) {
            super.mo16950lCixm(i);
            this.f49658vIEcrQTnpuWeU.m46580qkFVOXoB(m16953zyhKqkFVO());
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final RadialGradient m46566xb13f1487(RectF rectF, TextView textView) {
        textView.getHitRect(this.f49662);
        this.f49668Cixm.set(this.f49662);
        textView.getLineBounds(0, this.f49670MlCixm);
        RectF rectF2 = this.f49668Cixm;
        Rect rect = this.f49670MlCixm;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f49668Cixm)) {
            return new RadialGradient(rectF.centerX() - this.f49668Cixm.left, rectF.centerY() - this.f49668Cixm.top, rectF.width() * 0.5f, this.f49664Cixm, this.f49659RSAaYbLdHg, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m46567OXoBRS() {
        RectF rectFM46588oBRSAaY = this.f49658vIEcrQTnpuWeU.m46588oBRSAaY();
        TextView textViewM46571VOXoBRSAaYb = m46571VOXoBRSAaYb(rectFM46588oBRSAaY);
        for (int i = 0; i < this.f49667SAaYbLdH.size(); i++) {
            TextView textView = (TextView) this.f49667SAaYbLdH.get(i);
            if (textView != null) {
                textView.setSelected(textView == textViewM46571VOXoBRSAaYb);
                textView.getPaint().setShader(m46566xb13f1487(rectFM46588oBRSAaY, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m46568zyhKq(String[] strArr, int i) {
        this.f49672jtfZsNJMl = strArr;
        m46569YbLdHgwGPDjtfZsN(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0178Ae
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public void mo16951EcrQTnpuWeU() {
        super.mo16951EcrQTnpuWeU();
        for (int i = 0; i < this.f49667SAaYbLdH.size(); i++) {
            ((TextView) this.f49667SAaYbLdH.get(i)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m46569YbLdHgwGPDjtfZsN(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f49667SAaYbLdH.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.f49672jtfZsNJMl.length, size); i2++) {
            TextView textView = (TextView) this.f49667SAaYbLdH.get(i2);
            if (i2 >= this.f49672jtfZsNJMl.length) {
                removeView(textView);
                this.f49667SAaYbLdH.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(AbstractC1114qe.material_clockface_textview, (ViewGroup) this, false);
                    this.f49667SAaYbLdH.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.f49672jtfZsNJMl[i2]);
                textView.setTag(AbstractC1024oe.material_value_index, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(AbstractC1024oe.material_clock_level, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                ViewCompat.m4955kFVOXoBRSAaY(textView, this.f49669zyhK);
                textView.setTextColor(this.f49665AaYbLdH);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f49672jtfZsNJMl[i2]));
                }
            }
        }
        this.f49658vIEcrQTnpuWeU.m46587zyhKqkFVOX(z);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.EcrQTnpuWeUzy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo46570zyhKqkFVOX(float f, boolean z) {
        if (Math.abs(this.f49663x30d4d93a - f) > 0.001f) {
            this.f49663x30d4d93a = f;
            m46567OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final TextView m46571VOXoBRSAaYb(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.f49667SAaYbLdH.size(); i++) {
            TextView textView2 = (TextView) this.f49667SAaYbLdH.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.f49662);
                this.f49668Cixm.set(this.f49662);
                this.f49668Cixm.union(rectF);
                float fWidth = this.f49668Cixm.width() * this.f49668Cixm.height();
                if (fWidth < f) {
                    textView = textView2;
                    f = fWidth;
                }
            }
        }
        return textView;
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f49662 = new Rect();
        this.f49668Cixm = new RectF();
        this.f49670MlCixm = new Rect();
        this.f49667SAaYbLdH = new SparseArray();
        this.f49659RSAaYbLdHg = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.ClockFaceView, i, AbstractC1249te.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM20824zyhKqkFVOX = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.ClockFaceView_clockNumberTextColor);
        this.f49665AaYbLdH = colorStateListM20824zyhKqkFVOX;
        LayoutInflater.from(context).inflate(AbstractC1114qe.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(AbstractC1024oe.material_clock_hand);
        this.f49658vIEcrQTnpuWeU = clockHandView;
        this.f49666kFVOXoBRSAaY = resources.getDimensionPixelSize(AbstractC0934me.material_clock_hand_padding);
        int colorForState = colorStateListM20824zyhKqkFVOX.getColorForState(new int[]{R.attr.state_selected}, colorStateListM20824zyhKqkFVOX.getDefaultColor());
        this.f49664Cixm = new int[]{colorForState, colorForState, colorStateListM20824zyhKqkFVOX.getDefaultColor()};
        clockHandView.m46573EcrQTnpuWeUzy(this);
        int defaultColor = AppCompatResources.m559zyhKqkFVOX(context, AbstractC0889le.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM20824zyhKqkFVOX2 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListM20824zyhKqkFVOX2 != null ? colorStateListM20824zyhKqkFVOX2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new zyhKqkFVOX());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.f49669zyhK = new EcrQTnpuWeUzy();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m46568zyhKq(strArr, 0);
        this.f49671JMlC = resources.getDimensionPixelSize(AbstractC0934me.material_time_picker_minimum_screen_height);
        this.f49661EcrQTnpuW = resources.getDimensionPixelSize(AbstractC0934me.material_time_picker_minimum_screen_width);
        this.f49660hKqkFVOXoB = resources.getDimensionPixelSize(AbstractC0934me.material_clock_size);
    }
}
