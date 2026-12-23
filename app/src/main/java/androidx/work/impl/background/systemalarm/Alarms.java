package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.utils.IdGenerator;

/* JADX INFO: loaded from: classes.dex */
class Alarms {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15823zyhKqkFVOX = Logger.m15677jtfZsNJMlC("Alarms");

    private Alarms() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m15835EcrQTnpuWeUzy(Context context, String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m15839EcrQTnpuWeUzy(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15823zyhKqkFVOX, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15836RSAaYb(Context context, String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.m15839EcrQTnpuWeUzy(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m15837ixm(Context context, WorkManagerImpl workManagerImpl, String str, long j) {
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
        SystemIdInfoDao systemIdInfoDaoMo15766RSAaY = workDatabaseM15798RSAaYbLdHgwGP.mo15766RSAaY();
        SystemIdInfo systemIdInfoMo15967ixm = systemIdInfoDaoMo15766RSAaY.mo15967ixm(str);
        if (systemIdInfoMo15967ixm != null) {
            m15835EcrQTnpuWeUzy(context, str, systemIdInfoMo15967ixm.f15966EcrQTnpuWeUzy);
            m15836RSAaYb(context, str, systemIdInfoMo15967ixm.f15966EcrQTnpuWeUzy, j);
        } else {
            int iM16059EcrQTnpuWeUzy = new IdGenerator(workDatabaseM15798RSAaYbLdHgwGP).m16059EcrQTnpuWeUzy();
            systemIdInfoDaoMo15766RSAaY.mo15965EcrQTnpuWeUzy(new SystemIdInfo(str, iM16059EcrQTnpuWeUzy));
            m15836RSAaYb(context, str, iM16059EcrQTnpuWeUzy, j);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m15838zyhKqkFVOX(Context context, WorkManagerImpl workManagerImpl, String str) {
        SystemIdInfoDao systemIdInfoDaoMo15766RSAaY = workManagerImpl.m15798RSAaYbLdHgwGP().mo15766RSAaY();
        SystemIdInfo systemIdInfoMo15967ixm = systemIdInfoDaoMo15766RSAaY.mo15967ixm(str);
        if (systemIdInfoMo15967ixm != null) {
            m15835EcrQTnpuWeUzy(context, str, systemIdInfoMo15967ixm.f15966EcrQTnpuWeUzy);
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15823zyhKqkFVOX, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            systemIdInfoDaoMo15766RSAaY.mo15966RSAaYb(str);
        }
    }
}
