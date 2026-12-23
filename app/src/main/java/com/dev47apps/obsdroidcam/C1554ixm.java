package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.datepicker.ixm;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅰiᕭxᅌmᣮËᦱë㮗ᜠ㱿㘈㺒㮖ᙕ㵷, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1554ixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20543EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20544RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20545ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Paint f20546puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20547zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20548jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20549qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C2122zyhKqkFVO f20550oBRSAaY;

    public C1554ixm(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(X4.m19325jtfZsNJMlC(context, AbstractC0844ke.materialCalendarStyle, ixm.class.getCanonicalName()), AbstractC1294ue.MaterialCalendar);
        this.f20547zyhKqkFVOX = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_dayStyle, 0));
        this.f20549qkFVOXoBRSAaY = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_dayInvalidStyle, 0));
        this.f20543EcrQTnpuWeUzy = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_daySelectedStyle, 0));
        this.f20545ixm = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListM20824zyhKqkFVOX = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialCalendar_rangeFillColor);
        this.f20544RSAaYb = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_yearStyle, 0));
        this.f20550oBRSAaY = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_yearSelectedStyle, 0));
        this.f20548jtfZsNJMlC = C2122zyhKqkFVO.m24883zyhKqkFVOX(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f20546puWeUzyhK = paint;
        paint.setColor(colorStateListM20824zyhKqkFVOX.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
