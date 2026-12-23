package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class Kj extends C1874bLdHgwGPDjtfZsNJ {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Socket f17173RSAaYbLdHgwGP;

    public Kj(Socket socket) {
        N.m18278jtfZsNJMlC(socket, "socket");
        this.f17173RSAaYbLdHgwGP = socket;
    }

    @Override // com.dev47apps.obsdroidcam.C1874bLdHgwGPDjtfZsNJ
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void mo17944RSAaY() {
        try {
            this.f17173RSAaYbLdHgwGP.close();
        } catch (AssertionError e) {
            if (!AbstractC0340Va.m19205oBRSAaY(e)) {
                throw e;
            }
            AbstractC0347Wa.f18100zyhKqkFVOX.log(Level.WARNING, "Failed to close timed out socket " + this.f17173RSAaYbLdHgwGP, (Throwable) e);
        } catch (Exception e2) {
            AbstractC0347Wa.f18100zyhKqkFVOX.log(Level.WARNING, "Failed to close timed out socket " + this.f17173RSAaYbLdHgwGP, (Throwable) e2);
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1874bLdHgwGPDjtfZsNJ
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public IOException mo17945AaYbLdHgwGPDjtfZ(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
