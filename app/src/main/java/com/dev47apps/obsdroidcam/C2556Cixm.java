package com.dev47apps.obsdroidcam;

import android.os.Looper;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2556Cixm implements InterfaceC1501z4 {
    @Override // com.dev47apps.obsdroidcam.InterfaceC1501z4
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public AbstractC1456y4 mo22002EcrQTnpuWeUzy(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C1876hKqkFVOX(oBRSA.m23061zyhKqkFVOX(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1501z4
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo22003ixm() {
        return 1073741823;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1501z4
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo22004zyhKqkFVOX() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
