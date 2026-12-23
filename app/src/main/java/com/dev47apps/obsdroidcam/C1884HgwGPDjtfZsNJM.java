package com.dev47apps.obsdroidcam;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1884HgwGPDjtfZsNJM extends Handler {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C1884HgwGPDjtfZsNJM f21786zyhKqkFVOX = new C1884HgwGPDjtfZsNJM();

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        N.m18278jtfZsNJMlC(logRecord, "record");
        C2347RSAaYbLdHgw c2347RSAaYbLdHgw = C2347RSAaYbLdHgw.f23130zyhKqkFVOX;
        String loggerName = logRecord.getLoggerName();
        N.m18281oBRSAaY(loggerName, "record.loggerName");
        int iM23651EcrQTnpuWeUzy = AbstractC1811QTnpuWeUzyhK.m23651EcrQTnpuWeUzy(logRecord);
        String message = logRecord.getMessage();
        N.m18281oBRSAaY(message, "record.message");
        c2347RSAaYbLdHgw.m25580zyhKqkFVOX(loggerName, iM23651EcrQTnpuWeUzy, message, logRecord.getThrown());
    }
}
