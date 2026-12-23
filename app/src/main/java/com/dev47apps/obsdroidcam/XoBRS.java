package com.dev47apps.obsdroidcam;

import android.graphics.RectF;
import androidx.core.math.MathUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㦩ÕᜢØᯔX㽇Þ㺝ö㴞ÒỳäᜧoⱦBⰐíℛü㶞ÎᒌÔᇲý㻊RᖹS, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class XoBRS implements InterfaceC2307eUzyhKqk {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f23071zyhKqkFVOX;

    public XoBRS(float f) {
        this.f23071zyhKqkFVOX = f;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static float m25519EcrQTnpuWeUzy(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XoBRS) && this.f23071zyhKqkFVOX == ((XoBRS) obj).f23071zyhKqkFVOX;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f23071zyhKqkFVOX)});
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2307eUzyhKqk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public float mo20363zyhKqkFVOX(RectF rectF) {
        return MathUtils.m4521zyhKqkFVOX(this.f23071zyhKqkFVOX, 0.0f, m25519EcrQTnpuWeUzy(rectF));
    }
}
