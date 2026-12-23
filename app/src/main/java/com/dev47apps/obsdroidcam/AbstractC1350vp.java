package com.dev47apps.obsdroidcam;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1350vp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static AtomicReference f20187zyhKqkFVOX = new AtomicReference();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static DateFormat m21673EcrQTnpuWeUzy(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m21676fZsNJMl());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Calendar m21674DjtfZs(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m21680puWeUzyhK());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static java.text.DateFormat m21675RSAaYb(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m21680puWeUzyhK());
        return dateInstance;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static TimeZone m21676fZsNJMl() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Calendar m21677lCixm() {
        Calendar calendarM21733zyhKqkFVOX = m21685qkFVOXoBRSAaY().m21733zyhKqkFVOX();
        calendarM21733zyhKqkFVOX.set(11, 0);
        calendarM21733zyhKqkFVOX.set(12, 0);
        calendarM21733zyhKqkFVOX.set(13, 0);
        calendarM21733zyhKqkFVOX.set(14, 0);
        calendarM21733zyhKqkFVOX.setTimeZone(m21680puWeUzyhK());
        return calendarM21733zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Calendar m21679ixm(Calendar calendar) {
        Calendar calendarM21674DjtfZs = m21674DjtfZs(calendar);
        Calendar calendarM21682YbLdHgwGPDjtfZsN = m21682YbLdHgwGPDjtfZsN();
        calendarM21682YbLdHgwGPDjtfZsN.set(calendarM21674DjtfZs.get(1), calendarM21674DjtfZs.get(2), calendarM21674DjtfZs.get(5));
        return calendarM21682YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static java.util.TimeZone m21680puWeUzyhK() {
        return java.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static long m21681zyhKqkFVOX(long j) {
        Calendar calendarM21682YbLdHgwGPDjtfZsN = m21682YbLdHgwGPDjtfZsN();
        calendarM21682YbLdHgwGPDjtfZsN.setTimeInMillis(j);
        return m21679ixm(calendarM21682YbLdHgwGPDjtfZsN).getTimeInMillis();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Calendar m21682YbLdHgwGPDjtfZsN() {
        return m21674DjtfZs(null);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static DateFormat m21683zyhKq(Locale locale) {
        return m21673EcrQTnpuWeUzy("yMMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static DateFormat m21684jtfZsNJMlC(Locale locale) {
        return m21673EcrQTnpuWeUzy("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static C1392wm m21685qkFVOXoBRSAaY() {
        C1392wm c1392wm = (C1392wm) f20187zyhKqkFVOX.get();
        return c1392wm == null ? C1392wm.m21731ixm() : c1392wm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static java.text.DateFormat m21686oBRSAaY(Locale locale) {
        return m21675RSAaYb(0, locale);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static DateFormat m21678qkFVOXoB(Locale locale) {
        return m21673EcrQTnpuWeUzy(WjRk.qwUjDUQmS, locale);
    }
}
