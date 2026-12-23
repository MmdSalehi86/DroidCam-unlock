package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.util.Preconditions;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㕲zᡓûᙏyᡈÅ㰉ÃℿÄἋïⳒÝ㥨hᙓôᗀK㐜Ï㻹Â㙥qᘺÍ㣀k㒆F㻶VᱰçⲼO, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2122zyhKqkFVO {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ColorStateList f22595EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ColorStateList f22596RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ColorStateList f22597ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Rect f22598zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final C1028oi f22599jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f22600oBRSAaY;

    public C2122zyhKqkFVO(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C1028oi c1028oi, Rect rect) {
        Preconditions.m4752oBRSAaY(rect.left);
        Preconditions.m4752oBRSAaY(rect.top);
        Preconditions.m4752oBRSAaY(rect.right);
        Preconditions.m4752oBRSAaY(rect.bottom);
        this.f22598zyhKqkFVOX = rect;
        this.f22595EcrQTnpuWeUzy = colorStateList2;
        this.f22597ixm = colorStateList;
        this.f22596RSAaYb = colorStateList3;
        this.f22600oBRSAaY = i;
        this.f22599jtfZsNJMlC = c1028oi;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static C2122zyhKqkFVO m24883zyhKqkFVOX(Context context, int i) {
        Preconditions.m4742EcrQTnpuWeUzy(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC1294ue.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1294ue.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1294ue.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1294ue.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1294ue.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListM20824zyhKqkFVOX = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListM20824zyhKqkFVOX2 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListM20824zyhKqkFVOX3 = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.MaterialCalendarItem_itemStrokeWidth, 0);
        C1028oi c1028oiM21078qkFVOXoB = C1028oi.m21028EcrQTnpuWeUzy(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m21078qkFVOXoB();
        typedArrayObtainStyledAttributes.recycle();
        return new C2122zyhKqkFVO(colorStateListM20824zyhKqkFVOX, colorStateListM20824zyhKqkFVOX2, colorStateListM20824zyhKqkFVOX3, dimensionPixelSize, c1028oiM21078qkFVOXoB, rect);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m24884EcrQTnpuWeUzy(TextView textView) {
        m24885ixm(textView, null, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m24885ixm(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        C1007o5 c1007o5 = new C1007o5();
        C1007o5 c1007o6 = new C1007o5();
        c1007o5.setShapeAppearanceModel(this.f22599jtfZsNJMlC);
        c1007o6.setShapeAppearanceModel(this.f22599jtfZsNJMlC);
        if (colorStateList == null) {
            colorStateList = this.f22597ixm;
        }
        c1007o5.m20973Cixm(colorStateList);
        c1007o5.m20946EcrQTnpuW(this.f22600oBRSAaY, this.f22596RSAaYb);
        if (colorStateList2 == null) {
            colorStateList2 = this.f22595EcrQTnpuWeUzy;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f22595EcrQTnpuWeUzy.withAlpha(30), c1007o5, c1007o6);
        Rect rect = this.f22598zyhKqkFVOX;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
