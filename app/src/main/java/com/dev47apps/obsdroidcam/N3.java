package com.dev47apps.obsdroidcam;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class N3 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m18283EcrQTnpuWeUzy(String str, String str2, Object obj) {
        String strM18289oBRSAaY = m18289oBRSAaY(str);
        if (Log.isLoggable(strM18289oBRSAaY, 3)) {
            Log.d(strM18289oBRSAaY, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m18284RSAaYb(String str, String str2, Throwable th) {
        String strM18289oBRSAaY = m18289oBRSAaY(str);
        if (Log.isLoggable(strM18289oBRSAaY, 6)) {
            Log.e(strM18289oBRSAaY, str2, th);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m18285ixm(String str, String str2, Object... objArr) {
        String strM18289oBRSAaY = m18289oBRSAaY(str);
        if (Log.isLoggable(strM18289oBRSAaY, 3)) {
            Log.d(strM18289oBRSAaY, String.format(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m18286zyhKqkFVOX(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m18287jtfZsNJMlC(String str, String str2, Object obj) {
        String strM18289oBRSAaY = m18289oBRSAaY(str);
        if (Log.isLoggable(strM18289oBRSAaY, 4)) {
            Log.i(strM18289oBRSAaY, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m18288qkFVOXoBRSAaY(String str, String str2, Object obj) {
        String strM18289oBRSAaY = m18289oBRSAaY(str);
        if (Log.isLoggable(strM18289oBRSAaY, 5)) {
            Log.w(strM18289oBRSAaY, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m18289oBRSAaY(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return m18286zyhKqkFVOX("TRuntime.", str);
        }
        return "TRuntime." + str;
    }
}
