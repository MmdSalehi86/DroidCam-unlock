package com.dev47apps.obsdroidcam;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓉQᗚøᕛTᴠn㟎Ì㬚p㔿uᇒWᏑõឰeᨧUᨀÈ㑹ÉᤙÚᓽzᘪûხyᧇÅ㯠ÃᢰÄ㖑ïちÝአh㣫ôᮯK㟴ÏሆÂかq, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class QTnpuWeUzyhKq implements Jj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f20851zyhKqkFVOX = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C1964vIEcrQTnpuWeUzy.zyhKqkFVOX f20850EcrQTnpuWeUzy = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓉQᗚøᕛTᴠn㟎Ì㬚p㔿uᇒWᏑõឰeᨧUᨀÈ㑹ÉᤙÚᓽzᘪûხyᧇÅ㯠ÃᢰÄ㖑ïちÝአh㣫ôᮯK㟴ÏሆÂかq$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1964vIEcrQTnpuWeUzy.zyhKqkFVOX m22709zyhKqkFVOX() {
            return QTnpuWeUzyhKq.f20850EcrQTnpuWeUzy;
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓉQᗚøᕛTᴠn㟎Ì㬚p㔿uᇒWᏑõឰeᨧUᨀÈ㑹ÉᤙÚᓽzᘪûხyᧇÅ㯠ÃᢰÄ㖑ïちÝአh㣫ôᮯK㟴ÏሆÂかq$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements C1964vIEcrQTnpuWeUzy.zyhKqkFVOX {
        @Override // com.dev47apps.obsdroidcam.C1964vIEcrQTnpuWeUzy.zyhKqkFVOX
        public Jj create(SSLSocket sSLSocket) {
            N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
            return new QTnpuWeUzyhKq();
        }

        @Override // com.dev47apps.obsdroidcam.C1964vIEcrQTnpuWeUzy.zyhKqkFVOX
        public boolean matchesSocket(SSLSocket sSLSocket) {
            N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
            C1651yhKqkFVOXoB.f20922oBRSAaY.m22769EcrQTnpuWeUzy();
            return false;
        }
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        if (matchesSocket(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            Object[] array = C0932mc.f19537zyhKqkFVOX.m20774EcrQTnpuWeUzy(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : N.m18265EcrQTnpuWeUzy(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean isSupported() {
        return C1651yhKqkFVOXoB.f20922oBRSAaY.m22769EcrQTnpuWeUzy();
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean matchesSocket(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return false;
    }
}
