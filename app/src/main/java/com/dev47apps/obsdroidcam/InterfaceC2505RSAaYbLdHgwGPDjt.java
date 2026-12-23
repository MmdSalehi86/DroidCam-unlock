package com.dev47apps.obsdroidcam;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㷼R㭢SጳAᙎÑ㨿aጣê㥰ãᦕæ㬪Y㙶Ðₛb㾬Ó㣴L㠴dἺHṾìቡg㤋w㹧áⱂGᠹPᙂDℭjỎÇ㗇t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2505RSAaYbLdHgwGPDjt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zyhKqkFVOX f23485zyhKqkFVOX = zyhKqkFVOX.f23486zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC2505RSAaYbLdHgwGPDjt f23484EcrQTnpuWeUzy = new zyhKqkFVOX.C0104zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㷼R㭢SጳAᙎÑ㨿aጣê㥰ãᦕæ㬪Y㙶Ðₛb㾬Ó㣴L㠴dἺHṾìቡg㤋w㹧áⱂGᠹPᙂDℭjỎÇ㗇t$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ zyhKqkFVOX f23486zyhKqkFVOX = new zyhKqkFVOX();

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㷼R㭢SጳAᙎÑ㨿aጣê㥰ãᦕæ㬪Y㙶Ðₛb㾬Ó㣴L㠴dἺHṾìቡg㤋w㹧áⱂGᠹPᙂDℭjỎÇ㗇t$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static final class C0104zyhKqkFVOX implements InterfaceC2505RSAaYbLdHgwGPDjt {
            @Override // com.dev47apps.obsdroidcam.InterfaceC2505RSAaYbLdHgwGPDjt
            public List lookup(String str) throws UnknownHostException {
                N.m18278jtfZsNJMlC(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    N.m18281oBRSAaY(allByName, "getAllByName(hostname)");
                    return AbstractC1803YbLdHgwGPDjtf.m23624YbLdHgwGPDjtfZsN(allByName);
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException(N.m18266DjtfZs("Broken system behaviour for dns lookup of ", str));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }
    }

    List lookup(String str);
}
