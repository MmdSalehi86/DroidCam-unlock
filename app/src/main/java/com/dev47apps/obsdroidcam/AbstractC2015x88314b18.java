package com.dev47apps.obsdroidcam;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.がÉᅖÚ㞰zゲûㆶyᳬÅ㖷Ã㵴Äᐞï㝐ÝჷhⷁôᙶK㡺ÏᖩÂὄq㠵Íᐜk㔸FᎧV㿇ç㦒OᛛÕᓒØᣜXᑴÞ㮜ö㨁ÒᢓäእoᲣBᤑíញü㞋ÎⰸÔ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2015x88314b18 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m24458EcrQTnpuWeUzy(Throwable th) {
        N.m18278jtfZsNJMlC(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m24459zyhKqkFVOX(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        N.m18278jtfZsNJMlC(th, "<this>");
        N.m18278jtfZsNJMlC(th2, "exception");
        if (th != th2) {
            AbstractC1022oc.f19725zyhKqkFVOX.mo19446zyhKqkFVOX(th, th2);
        }
    }
}
