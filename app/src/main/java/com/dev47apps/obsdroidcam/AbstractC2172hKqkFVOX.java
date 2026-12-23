package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㙵Ã㮀Ä㱬ï㚠Ý㪫h㯚ôὔK㷣ÏᛤÂ㮍qⅬÍヰkᔘFጆV㴚ç㱽O㷎Õ㗤ØⰫX, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2172hKqkFVOX {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m25107EcrQTnpuWeUzy(byte[][] bArr) {
        int i;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            i = 0;
            while (networkInterfaces.hasMoreElements()) {
                try {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLoopbackAddress()) {
                            byte[] address = inetAddressNextElement.getAddress();
                            UB.m18949jtfZsNJMlC("found ip", inetAddressNextElement.getHostAddress());
                            if (m25108ixm(address)) {
                                int i2 = i + 1;
                                try {
                                    bArr[i] = address;
                                    if (i2 == bArr.length) {
                                        return bArr.length;
                                    }
                                    i = i2;
                                } catch (Exception e) {
                                    e = e;
                                    i = i2;
                                    UB.m18950qkFVOXoBRSAaY("error getting IP");
                                    UB.m18950qkFVOXoBRSAaY(e.toString());
                                    return i;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return i;
        } catch (Exception e3) {
            e = e3;
            i = 0;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m25108ixm(byte[] bArr) {
        int i = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i2 = bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return i == 10 || (i == 192 && i2 == 168) || ((i == 172 && i2 >= 16 && i2 < 32) || ((i == 169 && i2 == 254) || (i == 100 && i2 >= 64 && i2 < 128)));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m25109zyhKqkFVOX(byte[] bArr, int i) {
        return (bArr[0] & 255) == (i & 255) && (bArr[1] & 255) == ((i >> 8) & 255) && (bArr[2] & 255) == ((i >> 16) & 255) && (bArr[3] & 255) == ((i >> 24) & 255);
    }
}
