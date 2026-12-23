package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Objects;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzcjk extends SSLSocketFactory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzcjl f31850EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SSLSocketFactory f31851zyhKqkFVOX;

    public zzcjk(zzcjl zzcjlVar) {
        Objects.requireNonNull(zzcjlVar);
        this.f31850EcrQTnpuWeUzy = zzcjlVar;
        this.f31851zyhKqkFVOX = (SSLSocketFactory) SSLSocketFactory.getDefault();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) throws IOException {
        Socket socketCreateSocket = this.f31851zyhKqkFVOX.createSocket(str, i);
        m32596zyhKqkFVOX(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f31851zyhKqkFVOX.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f31851zyhKqkFVOX.getSupportedCipherSuites();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Socket m32596zyhKqkFVOX(Socket socket) throws SocketException {
        zzcjl zzcjlVar = this.f31850EcrQTnpuWeUzy;
        if (zzcjlVar.m32600YbLdHgwGPDjtfZsN() > 0) {
            socket.setReceiveBufferSize(zzcjlVar.m32600YbLdHgwGPDjtfZsN());
        }
        zzcjlVar.m32598fZsNJMl(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        Socket socketCreateSocket = this.f31851zyhKqkFVOX.createSocket(str, i, inetAddress, i2);
        m32596zyhKqkFVOX(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        Socket socketCreateSocket = this.f31851zyhKqkFVOX.createSocket(inetAddress, i);
        m32596zyhKqkFVOX(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        Socket socketCreateSocket = this.f31851zyhKqkFVOX.createSocket(inetAddress, i, inetAddress2, i2);
        m32596zyhKqkFVOX(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        Socket socketCreateSocket = this.f31851zyhKqkFVOX.createSocket(socket, str, i, z);
        m32596zyhKqkFVOX(socketCreateSocket);
        return socketCreateSocket;
    }
}
