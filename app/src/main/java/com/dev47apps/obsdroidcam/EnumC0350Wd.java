package com.dev47apps.obsdroidcam;

import java.io.IOException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0350Wd {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zyhKqkFVOX f18106EcrQTnpuWeUz = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f18109hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Wd$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final EnumC0350Wd m19282zyhKqkFVOX(String str) throws IOException {
            N.m18278jtfZsNJMlC(str, "protocol");
            EnumC0350Wd enumC0350Wd = EnumC0350Wd.HTTP_1_0;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd.f18109hKqkFVOX)) {
                return enumC0350Wd;
            }
            EnumC0350Wd enumC0350Wd2 = EnumC0350Wd.HTTP_1_1;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd2.f18109hKqkFVOX)) {
                return enumC0350Wd2;
            }
            EnumC0350Wd enumC0350Wd3 = EnumC0350Wd.H2_PRIOR_KNOWLEDGE;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd3.f18109hKqkFVOX)) {
                return enumC0350Wd3;
            }
            EnumC0350Wd enumC0350Wd4 = EnumC0350Wd.HTTP_2;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd4.f18109hKqkFVOX)) {
                return enumC0350Wd4;
            }
            EnumC0350Wd enumC0350Wd5 = EnumC0350Wd.SPDY_3;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd5.f18109hKqkFVOX)) {
                return enumC0350Wd5;
            }
            EnumC0350Wd enumC0350Wd6 = EnumC0350Wd.QUIC;
            if (N.m18265EcrQTnpuWeUzy(str, enumC0350Wd6.f18109hKqkFVOX)) {
                return enumC0350Wd6;
            }
            throw new IOException(N.m18266DjtfZs("Unexpected protocol: ", str));
        }

        public zyhKqkFVOX() {
        }
    }

    EnumC0350Wd(String str) {
        this.f18109hKqkFVOX = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f18109hKqkFVOX;
    }
}
