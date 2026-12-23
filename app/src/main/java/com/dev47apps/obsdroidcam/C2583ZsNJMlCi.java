package com.dev47apps.obsdroidcam;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2583ZsNJMlCi implements InterfaceC2307eUzyhKqk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f23586EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC2307eUzyhKqk f23587zyhKqkFVOX;

    public C2583ZsNJMlCi(float f, InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        while (interfaceC2307eUzyhKqk instanceof C2583ZsNJMlCi) {
            interfaceC2307eUzyhKqk = ((C2583ZsNJMlCi) interfaceC2307eUzyhKqk).f23587zyhKqkFVOX;
            f += ((C2583ZsNJMlCi) interfaceC2307eUzyhKqk).f23586EcrQTnpuWeUzy;
        }
        this.f23587zyhKqkFVOX = interfaceC2307eUzyhKqk;
        this.f23586EcrQTnpuWeUzy = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2583ZsNJMlCi)) {
            return false;
        }
        C2583ZsNJMlCi c2583ZsNJMlCi = (C2583ZsNJMlCi) obj;
        return this.f23587zyhKqkFVOX.equals(c2583ZsNJMlCi.f23587zyhKqkFVOX) && this.f23586EcrQTnpuWeUzy == c2583ZsNJMlCi.f23586EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23587zyhKqkFVOX, Float.valueOf(this.f23586EcrQTnpuWeUzy)});
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2307eUzyhKqk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public float mo20363zyhKqkFVOX(RectF rectF) {
        return Math.max(0.0f, this.f23587zyhKqkFVOX.mo20363zyhKqkFVOX(rectF) + this.f23586EcrQTnpuWeUzy);
    }
}
