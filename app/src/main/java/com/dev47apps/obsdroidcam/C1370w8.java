package com.dev47apps.obsdroidcam;

import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1370w8 extends C0301Ph {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f20215hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1370w8(List list, String str, Throwable th) {
        super(str, th);
        N.m18278jtfZsNJMlC(list, "missingFields");
        this.f20215hKqkFVOX = list;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m21713zyhKqkFVOX() {
        return this.f20215hKqkFVOX;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1370w8(List list, String str) {
        String str2;
        N.m18278jtfZsNJMlC(list, "missingFields");
        N.m18278jtfZsNJMlC(str, "serialName");
        if (list.size() == 1) {
            str2 = "Field '" + ((String) list.get(0)) + "' is required for type with serial name '" + str + "', but it was missing";
        } else {
            str2 = "Fields " + list + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(list, str2, null);
    }
}
