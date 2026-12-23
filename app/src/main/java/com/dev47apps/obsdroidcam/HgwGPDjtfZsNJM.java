package com.dev47apps.obsdroidcam;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥱHẻì㸲g㣥wᑵá㘹GᲧPᖁDᙋj㒪Ç㣝t㾊â㓒Ûばf㖢Á㠽àᙍZ㵊èᘡÙᆿsᠻN㴑J㦌ÀᖘðᬖMᧂéᰂú, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class HgwGPDjtfZsNJM {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m23358zyhKqkFVOX(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC2015x88314b18.m24459zyhKqkFVOX(th, th2);
            }
        }
    }
}
