package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⅸÛᑜf㹄ÁᕿàᅃZᝇèኂÙ㠿sℰNᙻJ㷲À㤓ðΏM㓇éគúᣃlỨþⲒù㿥ò㚘ÿベCႱµ㸷ñ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1940fZsNJMlC extends AbstractC1306uq {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Rect f21992RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f21993jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f21994qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Rect f21995oBRSAaY;

    public AbstractC1940fZsNJMlC() {
        this.f21992RSAaYb = new Rect();
        this.f21995oBRSAaY = new Rect();
        this.f21993jtfZsNJMlC = 0;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static int m24184OXoBRSAa(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1306uq
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public void mo21619lCixm(CoordinatorLayout coordinatorLayout, View view, int i) {
        View viewMo24189ZsNJMlCixm = mo24189ZsNJMlCixm(coordinatorLayout.m3442zyhKqkFVOX(view));
        if (viewMo24189ZsNJMlCixm == null) {
            super.mo21619lCixm(coordinatorLayout, view, i);
            this.f21993jtfZsNJMlC = 0;
            return;
        }
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        Rect rect = this.f21992RSAaYb;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, viewMo24189ZsNJMlCixm.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((coordinatorLayout.getHeight() + viewMo24189ZsNJMlCixm.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left += lastWindowInsets.m5229fZsNJMl();
            rect.right -= lastWindowInsets.m5240YbLdHgwGPDjtfZsN();
        }
        Rect rect2 = this.f21995oBRSAaY;
        Gravity.apply(m24184OXoBRSAa(layoutParams.f4482ixm), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
        int iM24186EcrQTnpuWeU = m24186EcrQTnpuWeU(viewMo24189ZsNJMlCixm);
        view.layout(rect2.left, rect2.top - iM24186EcrQTnpuWeU, rect2.right, rect2.bottom - iM24186EcrQTnpuWeU);
        this.f21993jtfZsNJMlC = rect2.top - viewMo24189ZsNJMlCixm.getBottom();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean mo24185OXoBRS() {
        return false;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int m24186EcrQTnpuWeU(View view) {
        if (this.f21994qkFVOXoBRSAaY == 0) {
            return 0;
        }
        float fMo24190Cixm = mo24190Cixm(view);
        int i = this.f21994qkFVOXoBRSAaY;
        return MathUtils.m4519EcrQTnpuWeUzy((int) (fMo24190Cixm * i), 0, i);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int mo24187XoBRSAaYbLdHgw(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int m24188eUzyhK() {
        return this.f21993jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public abstract View mo24189ZsNJMlCixm(List list);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View viewMo24189ZsNJMlCixm;
        WindowInsetsCompat lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewMo24189ZsNJMlCixm = mo24189ZsNJMlCixm(coordinatorLayout.m3442zyhKqkFVOX(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewMo24189ZsNJMlCixm.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m5227DjtfZs() + lastWindowInsets.m5231lCixm();
        }
        int iMo24187XoBRSAaYbLdHgw = size + mo24187XoBRSAaYbLdHgw(viewMo24189ZsNJMlCixm);
        int measuredHeight = viewMo24189ZsNJMlCixm.getMeasuredHeight();
        if (mo24185OXoBRS()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo24187XoBRSAaYbLdHgw -= measuredHeight;
        }
        coordinatorLayout.m3419EcrQTnpuWeU(view, i, i2, View.MeasureSpec.makeMeasureSpec(iMo24187XoBRSAaYbLdHgw, i5 == -1 ? 1073741824 : BRSAaYbLdHgw.MUTABLE_FLAG_MASK), i4);
        return true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public abstract float mo24190Cixm(View view);

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m24191YbLdHgw(int i) {
        this.f21994qkFVOXoBRSAaY = i;
    }

    public AbstractC1940fZsNJMlC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21992RSAaYb = new Rect();
        this.f21995oBRSAaY = new Rect();
        this.f21993jtfZsNJMlC = 0;
    }
}
