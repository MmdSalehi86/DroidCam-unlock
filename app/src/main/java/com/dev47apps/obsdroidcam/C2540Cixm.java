package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㺬ÿᎌC㩻µᱣñᾡåἂi㜋x㷃m㞡Ëᬊëへ㠈㧄ᙾᒴ㮊ᜆᅯᰊᘄ㢦㺷ኍồㇻ㗺ᵸᦇ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2540Cixm implements InterfaceC1342vh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicReference f23530zyhKqkFVOX;

    public C2540Cixm(InterfaceC1342vh interfaceC1342vh) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "sequence");
        this.f23530zyhKqkFVOX = new AtomicReference(interfaceC1342vh);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
    public Iterator iterator() {
        InterfaceC1342vh interfaceC1342vh = (InterfaceC1342vh) this.f23530zyhKqkFVOX.getAndSet(null);
        if (interfaceC1342vh != null) {
            return interfaceC1342vh.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
