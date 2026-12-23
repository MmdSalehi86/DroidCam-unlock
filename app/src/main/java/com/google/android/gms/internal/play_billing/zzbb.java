package com.google.android.gms.internal.play_billing;

import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzba f46948EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzba f46949ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f46950zyhKqkFVOX;

    public /* synthetic */ zzbb(String str, zzbc zzbcVar) {
        zzba zzbaVar = new zzba();
        this.f46948EcrQTnpuWeUzy = zzbaVar;
        this.f46949ixm = zzbaVar;
        str.getClass();
        this.f46950zyhKqkFVOX = str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbb m43937zyhKqkFVOX(Object obj) {
        zzba zzbaVar = new zzba();
        this.f46949ixm.f46946EcrQTnpuWeUzy = zzbaVar;
        this.f46949ixm = zzbaVar;
        zzbaVar.f46947zyhKqkFVOX = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f46950zyhKqkFVOX);
        sb.append('{');
        zzba zzbaVar = this.f46948EcrQTnpuWeUzy.f46946EcrQTnpuWeUzy;
        String str = "";
        while (zzbaVar != null) {
            Object obj = zzbaVar.f46947zyhKqkFVOX;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzbaVar = zzbaVar.f46946EcrQTnpuWeUzy;
            str = Rmgpdv.QfKmsCxXW;
        }
        sb.append('}');
        return sb.toString();
    }
}
