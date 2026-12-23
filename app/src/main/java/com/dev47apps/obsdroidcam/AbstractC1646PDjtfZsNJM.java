package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᖌPㄩD㲊jⱑÇ㐳tᒶâ㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1646PDjtfZsNJM {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m22767zyhKqkFVOX(InterfaceC0337Ue interfaceC0337Ue, Throwable th) {
        CancellationException cancellationExceptionM24365zyhKqkFVOX = null;
        if (th != null) {
            cancellationExceptionM24365zyhKqkFVOX = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM24365zyhKqkFVOX == null) {
                cancellationExceptionM24365zyhKqkFVOX = AbstractC1984EcrQTnpuWeUzy.m24365zyhKqkFVOX("Channel was consumed, consumer had failed", th);
            }
        }
        interfaceC0337Ue.mo19051oBRSAaY(cancellationExceptionM24365zyhKqkFVOX);
    }
}
