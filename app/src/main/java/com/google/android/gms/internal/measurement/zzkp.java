package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
public enum zzkp implements zzmi {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f46516hKqkFVOX;

    zzkp(int i) {
        this.f46516hKqkFVOX = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f46516hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo43115zyhKqkFVOX() {
        if (this != UNRECOGNIZED) {
            return this.f46516hKqkFVOX;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
