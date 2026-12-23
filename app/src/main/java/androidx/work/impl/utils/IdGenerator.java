package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

/* JADX INFO: loaded from: classes.dex */
public class IdGenerator {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WorkDatabase f16071zyhKqkFVOX;

    public IdGenerator(WorkDatabase workDatabase) {
        this.f16071zyhKqkFVOX = workDatabase;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m16059EcrQTnpuWeUzy() {
        int iM16061ixm;
        synchronized (IdGenerator.class) {
            iM16061ixm = m16061ixm("next_alarm_manager_id");
        }
        return iM16061ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m16060RSAaYb(int i, int i2) {
        synchronized (IdGenerator.class) {
            int iM16061ixm = m16061ixm("next_job_scheduler_id");
            if (iM16061ixm < i || iM16061ixm > i2) {
                m16062oBRSAaY("next_job_scheduler_id", i + 1);
            } else {
                i = iM16061ixm;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m16061ixm(String str) {
        this.f16071zyhKqkFVOX.m14814ixm();
        try {
            Long lMo15954zyhKqkFVOX = this.f16071zyhKqkFVOX.mo15768EcrQTnpuWeUz().mo15954zyhKqkFVOX(str);
            int i = 0;
            int iIntValue = lMo15954zyhKqkFVOX != null ? lMo15954zyhKqkFVOX.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i = iIntValue + 1;
            }
            m16062oBRSAaY(str, i);
            this.f16071zyhKqkFVOX.m14813ixm();
            return iIntValue;
        } finally {
            this.f16071zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m16062oBRSAaY(String str, int i) {
        this.f16071zyhKqkFVOX.mo15768EcrQTnpuWeUz().mo15953EcrQTnpuWeUzy(new Preference(str, i));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m16058zyhKqkFVOX(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        String str = WjRk.qjppSnj;
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i2 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            supportSQLiteDatabase.mo14935qkFVOXoBRSAaY();
            try {
                supportSQLiteDatabase.mo14928zyhKqkFVO(str, new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                supportSQLiteDatabase.mo14928zyhKqkFVO(str, new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                supportSQLiteDatabase.mo14936jtfZsNJMlC();
            } finally {
                supportSQLiteDatabase.mo14927XoBRSAaYbLdHgw();
            }
        }
    }
}
