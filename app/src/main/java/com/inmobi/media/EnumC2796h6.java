package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v3 com.inmobi.media.h6[], still in use, count: 1, list:
  (r7v3 com.inmobi.media.h6[]) from 0x007c: INVOKE (r7v3 com.inmobi.media.h6[]) STATIC call: com.dev47apps.obsdroidcam.㾺Á㻅à㓢ZᡡèჩÙᨰsᏎN㤚JᡷÀᵞðᏓMḍé㖏úㅋlᆺþᮓù㦵òᗴÿᚤC.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f A[MD:(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f (m)] (LINE:125)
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
/* JADX INFO: renamed from: com.inmobi.media.h6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2796h6 {
    /* JADX INFO: Fake field, exist only in values array */
    EF9("PING_V2_DISABLED", "Ping V2 is disabled from SDK config"),
    /* JADX INFO: Fake field, exist only in values array */
    EF21("PING_ID_MISSING", "Ping ID is missing"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("PING_URL_INVALID", "Ping url is invalid"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("PING_URL_MISSING", "Ping URL is missing"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("PING_JSON_INVALID", "Ping JSON is invalid"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("PING_ARRAY_EMPTY", "Ping array is empty"),
    /* JADX INFO: Fake field, exist only in values array */
    EF83("PING_UNKNOWN_RESPONSE", "Ping response is unknown"),
    /* JADX INFO: Fake field, exist only in values array */
    EF99("PING_EXCEPTION", "Ping exception occurred");

    static {
        AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(enumC2796h6Arr);
    }

    public EnumC2796h6(String str, String str2) {
        super(str, i);
    }

    public static EnumC2796h6 valueOf(String str) {
        return (EnumC2796h6) Enum.valueOf(EnumC2796h6.class, str);
    }

    public static EnumC2796h6[] values() {
        return (EnumC2796h6[]) a.clone();
    }
}
