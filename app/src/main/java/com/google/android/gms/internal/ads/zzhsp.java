package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public enum zzhsp implements zziei {
    UNKNOWN_KEYMATERIAL(0),
    SYMMETRIC(1),
    ASYMMETRIC_PRIVATE(2),
    ASYMMETRIC_PUBLIC(3),
    REMOTE(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f42768hKqkFVOX;

    zzhsp(int i) {
        this.f42768hKqkFVOX = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f42768hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zziei
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo30856zyhKqkFVOX() {
        if (this != UNRECOGNIZED) {
            return this.f42768hKqkFVOX;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
