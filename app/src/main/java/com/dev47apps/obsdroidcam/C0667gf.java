package com.dev47apps.obsdroidcam;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0667gf implements InterfaceC2307eUzyhKqk {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f19065zyhKqkFVOX;

    public C0667gf(float f) {
        this.f19065zyhKqkFVOX = f;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static float m20361EcrQTnpuWeUzy(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0667gf) && this.f19065zyhKqkFVOX == ((C0667gf) obj).f19065zyhKqkFVOX;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f19065zyhKqkFVOX)});
    }

    public String toString() {
        return ((int) (m20362ixm() * 100.0f)) + "%";
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float m20362ixm() {
        return this.f19065zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2307eUzyhKqk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float mo20363zyhKqkFVOX(RectF rectF) {
        return this.f19065zyhKqkFVOX * m20361EcrQTnpuWeUzy(rectF);
    }
}
