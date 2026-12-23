package com.inmobi.media;

import android.util.SparseArray;
import com.dev47apps.obsdroidcam.AbstractC2589ZsNJMlC;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v2 com.inmobi.media.Z1[], still in use, count: 1, list:
  (r7v2 com.inmobi.media.Z1[]) from 0x0031: INVOKE (r7v2 com.inmobi.media.Z1[]) STATIC call: com.dev47apps.obsdroidcam.㾺Á㻅à㓢ZᡡèჩÙᨰsᏎN㤚JᡷÀᵞðᏓMḍé㖏úㅋlᆺþᮓù㦵òᗴÿᚤC.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f A[MD:(java.lang.Enum[]):com.dev47apps.obsdroidcam.ႽíᝌüᰒÎⳲÔ㤗ýヴRቇSᅗAငÑ㤢a㭠êᗷãዶæတY㩭ÐᇹbᓶÓ㫵L㚝d㦭H㶵ìỏg㛬wㆫá㸫GᰀPᨾD㶩jᒮÇᕢt㧽âᗄÛ㺣f (m)] (LINE:50)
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
public final class Z1 {
    d("UNKNOWN"),
    e("PLAYING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF25("PAUSED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("COMPLETED");

    public static final Y1 b;
    public static final SparseArray c;
    public final int a;

    static {
        AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(new Z1[]{r0, r1, new Z1("PAUSED"), new Z1("COMPLETED")});
        b = new Y1();
        c = new SparseArray();
        for (Z1 z1 : values()) {
            c.put(z1.a, z1);
        }
    }

    public Z1(String str) {
        super(str, i);
        this.a = i;
    }

    public static Z1 valueOf(String str) {
        return (Z1) Enum.valueOf(Z1.class, str);
    }

    public static Z1[] values() {
        return (Z1[]) f.clone();
    }
}
