package com.dev47apps.obsdroidcam;

import androidx.media3.database.KFkI.NSeizlmZ;

/* JADX INFO: loaded from: classes3.dex */
public enum Em {
    f16793VOXoBRSAa("TLSv1.3"),
    TLS_1_2(NSeizlmZ.oHIRWUQQgw),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zyhKqkFVOX f16796EcrQTnpuWeUz = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f16799hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Em$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Em m17382zyhKqkFVOX(String str) {
            N.m18278jtfZsNJMlC(str, "javaName");
            int iHashCode = str.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return Em.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return Em.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return Em.f16793VOXoBRSAa;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return Em.TLS_1_0;
                }
            } else if (str.equals("SSLv3")) {
                return Em.SSL_3_0;
            }
            throw new IllegalArgumentException(N.m18266DjtfZs("Unexpected TLS version: ", str));
        }

        public zyhKqkFVOX() {
        }
    }

    Em(String str) {
        this.f16799hKqkFVOX = str;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m17381oBRSAaY() {
        return this.f16799hKqkFVOX;
    }
}
