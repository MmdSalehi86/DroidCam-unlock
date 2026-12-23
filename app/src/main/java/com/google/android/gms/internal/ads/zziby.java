package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zziby implements CharSequence {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f43277EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public char[] f43278hKqkFVOX;

    private zziby() {
        throw null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f43278hKqkFVOX[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f43278hKqkFVOX.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new String(this.f43278hKqkFVOX, i, i2 - i);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        if (this.f43277EcrQTnpuWeUz == null) {
            this.f43277EcrQTnpuWeUz = new String(this.f43278hKqkFVOX);
        }
        return this.f43277EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m39225zyhKqkFVOX(char[] cArr) {
        this.f43278hKqkFVOX = cArr;
        this.f43277EcrQTnpuWeUz = null;
    }

    public /* synthetic */ zziby(byte[] bArr) {
    }
}
