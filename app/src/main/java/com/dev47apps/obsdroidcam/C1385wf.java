package com.dev47apps.obsdroidcam;

import java.net.Proxy;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1385wf {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C1385wf f20229zyhKqkFVOX = new C1385wf();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m21721EcrQTnpuWeUzy(C1250tf c1250tf, Proxy.Type type) {
        return !c1250tf.m21462qkFVOXoBRSAaY() && type == Proxy.Type.HTTP;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m21722ixm(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB) {
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
        String strM24730RSAaYb = c2102zyhKqkFVOXoB.m24730RSAaYb();
        String strM24741jtfZsNJMlC = c2102zyhKqkFVOXoB.m24741jtfZsNJMlC();
        if (strM24741jtfZsNJMlC == null) {
            return strM24730RSAaYb;
        }
        return strM24730RSAaYb + '?' + ((Object) strM24741jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m21723zyhKqkFVOX(C1250tf c1250tf, Proxy.Type type) {
        N.m18278jtfZsNJMlC(c1250tf, "request");
        N.m18278jtfZsNJMlC(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c1250tf.m21458puWeUzyhK());
        sb.append(' ');
        C1385wf c1385wf = f20229zyhKqkFVOX;
        if (c1385wf.m21721EcrQTnpuWeUzy(c1250tf, type)) {
            sb.append(c1250tf.m21453DjtfZs());
        } else {
            sb.append(c1385wf.m21722ixm(c1250tf.m21453DjtfZs()));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
