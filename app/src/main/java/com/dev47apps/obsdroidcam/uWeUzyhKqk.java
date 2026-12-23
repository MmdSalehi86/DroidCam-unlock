package com.dev47apps.obsdroidcam;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲨuᒬWᣳõⰤeᦵUᆝÈᘌÉ㭡ÚᕚzᣋûᎹy㘾Å㯧Ã㭮Ä㬹ï㭆Ýㅬh㣸ô㸻KㅫÏ㹿ÂᓙqᱝÍ㘁k, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class uWeUzyhKqk implements Jj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f21565zyhKqkFVOX = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C1964vIEcrQTnpuWeUzy.zyhKqkFVOX f21564EcrQTnpuWeUzy = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲨuᒬWᣳõⰤeᦵUᆝÈᘌÉ㭡ÚᕚzᣋûᎹy㘾Å㯧Ã㭮Ä㬹ï㭆Ýㅬh㣸ô㸻KㅫÏ㹿ÂᓙqᱝÍ㘁k$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1964vIEcrQTnpuWeUzy.zyhKqkFVOX m23639zyhKqkFVOX() {
            return uWeUzyhKqk.f21564EcrQTnpuWeUzy;
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲨuᒬWᣳõⰤeᦵUᆝÈᘌÉ㭡ÚᕚzᣋûᎹy㘾Å㯧Ã㭮Ä㬹ï㭆Ýㅬh㣸ô㸻KㅫÏ㹿ÂᓙqᱝÍ㘁k$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements C1964vIEcrQTnpuWeUzy.zyhKqkFVOX {
        @Override // com.dev47apps.obsdroidcam.C1964vIEcrQTnpuWeUzy.zyhKqkFVOX
        public Jj create(SSLSocket sSLSocket) {
            N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
            return new uWeUzyhKqk();
        }

        @Override // com.dev47apps.obsdroidcam.C1964vIEcrQTnpuWeUzy.zyhKqkFVOX
        public boolean matchesSocket(SSLSocket sSLSocket) {
            N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
            return KqkFVOX.f20968oBRSAaY.m22818ixm() && Conscrypt.isConscrypt(sSLSocket);
        }
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        if (matchesSocket(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean isSupported() {
        return KqkFVOX.f20968oBRSAaY.m22818ixm();
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public boolean matchesSocket(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // com.dev47apps.obsdroidcam.Jj
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        if (matchesSocket(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = C0932mc.f19537zyhKqkFVOX.m20774EcrQTnpuWeUzy(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException(FVRkcAUBdBL.ETkKv);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
