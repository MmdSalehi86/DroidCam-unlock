package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v3 com.inmobi.media.Zm[], still in use, count: 1, list:
  (r10v3 com.inmobi.media.Zm[]) from 0x0057: INVOKE (r10v3 com.inmobi.media.Zm[]) STATIC call: com.dev47apps.obsdroidcam.㾺Á㻅à㓢ZᡡèჩÙᨰsᏎN㤚JᡷÀᵞðᏓMḍé㖏úㅋlᆺþᮓù㦵òᗴÿᚤC.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f A[MD:(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f (m)] (LINE:88)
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
/* JADX INFO: loaded from: classes3.dex */
public final class Zm {
    UNKNOWN(EnumC2772g8.UNDEFINED_ERROR),
    MALFORMED_URL(EnumC2772g8.d),
    /* JADX INFO: Fake field, exist only in values array */
    TIMEOUT(EnumC2772g8.TIMEOUT),
    NETWORK(EnumC2772g8.NETWORK),
    NO_URL_FOUND(EnumC2772g8.NO_URL_FOUND),
    INVALID_STATE(EnumC2772g8.INVALID_STATE);

    public final EnumC2772g8 a;

    static {
        AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(zmArr);
    }

    public Zm(EnumC2772g8 enumC2772g8) {
        super(str, i);
        this.a = enumC2772g8;
    }

    public static Zm valueOf(String str) {
        return (Zm) Enum.valueOf(Zm.class, str);
    }

    public static Zm[] values() {
        return (Zm[]) g.clone();
    }
}
