package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2447jtfZsNJMlC {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ String m25780zyhKqkFVOX(long j, int i) {
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i);
        }
        if (i < 2 || i > 36) {
            i = 10;
        }
        int i2 = 64;
        char[] cArr = new char[64];
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i2--;
                cArr[i2] = Character.forDigit(((int) j) & i3, i);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jM19773zyhKqkFVOX = (i & 1) == 0 ? (j >>> 1) / ((long) (i >>> 1)) : AbstractC0497co.m19773zyhKqkFVOX(j, i);
            long j2 = i;
            cArr[63] = Character.forDigit((int) (j - (jM19773zyhKqkFVOX * j2)), i);
            i2 = 63;
            while (jM19773zyhKqkFVOX > 0) {
                i2--;
                cArr[i2] = Character.forDigit((int) (jM19773zyhKqkFVOX % j2), i);
                jM19773zyhKqkFVOX /= j2;
            }
        }
        return new String(cArr, i2, 64 - i2);
    }
}
