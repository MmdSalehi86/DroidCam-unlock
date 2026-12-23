package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0957n0 extends CancellationException {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final transient InterfaceC0912m0 f19580hKqkFVOX;

    public C0957n0(String str, Throwable th, InterfaceC0912m0 interfaceC0912m0) {
        super(str);
        this.f19580hKqkFVOX = interfaceC0912m0;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0957n0)) {
            return false;
        }
        C0957n0 c0957n0 = (C0957n0) obj;
        return N.m18265EcrQTnpuWeUzy(c0957n0.getMessage(), getMessage()) && N.m18265EcrQTnpuWeUzy(c0957n0.m20815zyhKqkFVOX(), m20815zyhKqkFVOX()) && N.m18265EcrQTnpuWeUzy(c0957n0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        N.m18273ixm(message);
        int iHashCode = message.hashCode() * 31;
        InterfaceC0912m0 interfaceC0912m0M20815zyhKqkFVOX = m20815zyhKqkFVOX();
        int iHashCode2 = (iHashCode + (interfaceC0912m0M20815zyhKqkFVOX != null ? interfaceC0912m0M20815zyhKqkFVOX.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + m20815zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC0912m0 m20815zyhKqkFVOX() {
        InterfaceC0912m0 interfaceC0912m0 = this.f19580hKqkFVOX;
        return interfaceC0912m0 == null ? C0662ga.f19050hKqkFVOX : interfaceC0912m0;
    }
}
