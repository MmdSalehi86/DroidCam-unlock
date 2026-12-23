package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㪺Vᡪç㡶OዒÕ㭩Ø㫀X㻾ÞᎸöឝÒ㗸äဠoᳩB㴬í㶗üⷍÎᑺÔἴýᠾRጻS㲔A, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2348VOXoBRSA {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f23131EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f23132RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f23133ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f23134zyhKqkFVOX;

    public C2348VOXoBRSA(List list) {
        N.m18278jtfZsNJMlC(list, "connectionSpecs");
        this.f23134zyhKqkFVOX = list;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m25581EcrQTnpuWeUzy(IOException iOException) {
        N.m18278jtfZsNJMlC(iOException, "e");
        this.f23132RSAaYb = true;
        if (!this.f23133ixm || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m25582ixm(SSLSocket sSLSocket) {
        int i = this.f23131EcrQTnpuWeUzy;
        int size = this.f23134zyhKqkFVOX.size();
        while (i < size) {
            int i2 = i + 1;
            if (((C1992oBRSAa) this.f23134zyhKqkFVOX.get(i)).m24418oBRSAaY(sSLSocket)) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1992oBRSAa m25583zyhKqkFVOX(SSLSocket sSLSocket) throws UnknownServiceException {
        C1992oBRSAa c1992oBRSAa;
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        int i = this.f23131EcrQTnpuWeUzy;
        int size = this.f23134zyhKqkFVOX.size();
        while (true) {
            if (i >= size) {
                c1992oBRSAa = null;
                break;
            }
            int i2 = i + 1;
            c1992oBRSAa = (C1992oBRSAa) this.f23134zyhKqkFVOX.get(i);
            if (c1992oBRSAa.m24418oBRSAaY(sSLSocket)) {
                this.f23131EcrQTnpuWeUzy = i2;
                break;
            }
            i = i2;
        }
        if (c1992oBRSAa != null) {
            this.f23133ixm = m25582ixm(sSLSocket);
            c1992oBRSAa.m24414ixm(sSLSocket, this.f23132RSAaYb);
            return c1992oBRSAa;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(heJnkK.jUgHKvmWbSLQZ);
        sb.append(this.f23132RSAaYb);
        sb.append(", modes=");
        sb.append(this.f23134zyhKqkFVOX);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        N.m18273ixm(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        N.m18281oBRSAaY(string, "toString(this)");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }
}
