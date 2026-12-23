package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v3 com.inmobi.media.r8[], still in use, count: 1, list:
  (r10v3 com.inmobi.media.r8[]) from 0x004d: INVOKE (r10v3 com.inmobi.media.r8[]) STATIC call: com.dev47apps.obsdroidcam.㾺Á㻅à㓢ZᡡèჩÙᨰsᏎN㤚JᡷÀᵞðᏓMḍé㖏úㅋlᆺþᮓù㦵òᗴÿᚤC.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f A[MD:(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f (m)] (LINE:78)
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
/* JADX INFO: renamed from: com.inmobi.media.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC3056r8 {
    /* JADX INFO: Fake field, exist only in values array */
    LOADING("loading"),
    /* JADX INFO: Fake field, exist only in values array */
    PLAYING("playing"),
    /* JADX INFO: Fake field, exist only in values array */
    PAUSED("paused"),
    /* JADX INFO: Fake field, exist only in values array */
    STOPPED("stopped"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("failed"),
    /* JADX INFO: Fake field, exist only in values array */
    READY("ready");

    static {
        AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(enumC3056r8Arr);
    }

    public EnumC3056r8(String str) {
        super(str, i);
    }

    public static EnumC3056r8 valueOf(String str) {
        return (EnumC3056r8) Enum.valueOf(EnumC3056r8.class, str);
    }

    public static EnumC3056r8[] values() {
        return (EnumC3056r8[]) a.clone();
    }
}
