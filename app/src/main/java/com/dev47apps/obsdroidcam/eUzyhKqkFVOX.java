package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᕃõℌe㸰U㻺ÈぴÉᾌÚⰭzᭋû㵩yⱎÅↇÃᴚÄ㲦ïᨉÝᄡhⲉôゔK㡂Ï㾫Â㷧qⵘÍᅏkṿFⴉV㙀ç㞸OፉÕ㛹Ø㤮XᶛÞ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eUzyhKqkFVOX {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m22738EcrQTnpuWeUzy(long j) {
        return m22741ixm(j, Locale.getDefault());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m22739RSAaYb(long j) {
        return m22740lCixm(j) ? m22738EcrQTnpuWeUzy(j) : m22745qkFVOXoBRSAaY(j);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m22740lCixm(long j) {
        Calendar calendarM21677lCixm = AbstractC1350vp.m21677lCixm();
        Calendar calendarM21682YbLdHgwGPDjtfZsN = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();
        calendarM21682YbLdHgwGPDjtfZsN.setTimeInMillis(j);
        return calendarM21677lCixm.get(1) == calendarM21682YbLdHgwGPDjtfZsN.get(1);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m22741ixm(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC1350vp.m21684jtfZsNJMlC(locale).format(new Date(j)) : AbstractC1350vp.m21686oBRSAaY(locale).format(new Date(j));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m22742puWeUzyhK(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC1350vp.m21683zyhKq(locale).format(new Date(j)) : AbstractC1350vp.m21686oBRSAaY(locale).format(new Date(j));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m22743zyhKqkFVOX(Context context, long j, boolean z, boolean z2, boolean z3) {
        String strM22739RSAaYb = m22739RSAaYb(j);
        if (z) {
            strM22739RSAaYb = String.format(context.getString(AbstractC1159re.mtrl_picker_today_description), strM22739RSAaYb);
        }
        if (z2) {
            return String.format(context.getString(AbstractC1159re.mtrl_picker_start_date_description), strM22739RSAaYb);
        }
        return z3 ? String.format(context.getString(AbstractC1159re.mtrl_picker_end_date_description), strM22739RSAaYb) : strM22739RSAaYb;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m22744jtfZsNJMlC(long j) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC1350vp.m21678qkFVOXoB(Locale.getDefault()).format(new Date(j)) : DateUtils.formatDateTime(null, j, 8228);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m22745qkFVOXoBRSAaY(long j) {
        return m22742puWeUzyhK(j, Locale.getDefault());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m22746oBRSAaY(Context context, int i) {
        return AbstractC1350vp.m21677lCixm().get(1) == i ? String.format(context.getString(AbstractC1159re.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i)) : String.format(context.getString(AbstractC1159re.mtrl_picker_navigate_to_year_description), Integer.valueOf(i));
    }
}
