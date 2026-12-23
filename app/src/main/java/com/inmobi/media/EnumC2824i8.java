package com.inmobi.media;

import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v3 com.inmobi.media.i8[], still in use, count: 1, list:
  (r8v3 com.inmobi.media.i8[]) from 0x0042: INVOKE (r8v3 com.inmobi.media.i8[]) STATIC call: com.dev47apps.obsdroidcam.㾺Á㻅à㓢ZᡡèჩÙᨰsᏎN㤚JᡷÀᵞðᏓMḍé㖏úㅋlᆺþᮓù㦵òᗴÿᚤC.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f A[MD:(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f (m)] (LINE:68)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.inmobi.media.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2824i8 {
    /* JADX INFO: Fake field, exist only in values array */
    CREATE_VIDEO_PLAYER("createVideoPlayer"),
    /* JADX INFO: Fake field, exist only in values array */
    EXECUTE_VIDEO_PLAYER_ACTION("executeVideoPlayerActions"),
    /* JADX INFO: Fake field, exist only in values array */
    UPDATE_VIDEO_PLAYER_POSITION(DkmxfR.zpgXzNaL),
    /* JADX INFO: Fake field, exist only in values array */
    GET_VIDEO_PLAYER_STATE("getVideoPlayerState"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(AppLovinMediationProvider.UNKNOWN);

    public EnumC2824i8(String str) {
        super(str, i);
    }

    public static EnumC2824i8 valueOf(String str) {
        return (EnumC2824i8) Enum.valueOf(EnumC2824i8.class, str);
    }

    public static EnumC2824i8[] values() {
        return (EnumC2824i8[]) a.clone();
    }

    static {
        AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(enumC2824i8Arr);
    }
}
