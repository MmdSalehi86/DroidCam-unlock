package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Schedulers {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15725zyhKqkFVOX = Logger.m15677jtfZsNJMlC("Schedulers");

    private Schedulers() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m15746EcrQTnpuWeUzy(Configuration configuration, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabase.mo15767zyhKqkFVO();
        workDatabase.m14814ixm();
        try {
            List listMo16005qkFVOXoBRSAaY = workSpecDaoMo15767zyhKqkFVO.mo16005qkFVOXoBRSAaY(configuration.m15612puWeUzyhK());
            List listMo15997EcrQTnpuWeUz = workSpecDaoMo15767zyhKqkFVO.mo15997EcrQTnpuWeUz(200);
            if (listMo16005qkFVOXoBRSAaY != null && listMo16005qkFVOXoBRSAaY.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listMo16005qkFVOXoBRSAaY.iterator();
                while (it.hasNext()) {
                    workSpecDaoMo15767zyhKqkFVO.mo15985RSAaYb(((WorkSpec) it.next()).f15999zyhKqkFVOX, jCurrentTimeMillis);
                }
            }
            workDatabase.m14813ixm();
            workDatabase.m14820qkFVOXoBRSAaY();
            if (listMo16005qkFVOXoBRSAaY != null && listMo16005qkFVOXoBRSAaY.size() > 0) {
                WorkSpec[] workSpecArr = (WorkSpec[]) listMo16005qkFVOXoBRSAaY.toArray(new WorkSpec[listMo16005qkFVOXoBRSAaY.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Scheduler scheduler = (Scheduler) it2.next();
                    if (scheduler.mo15743ixm()) {
                        scheduler.mo15744zyhKqkFVOX(workSpecArr);
                    }
                }
            }
            if (listMo15997EcrQTnpuWeUz == null || listMo15997EcrQTnpuWeUz.size() <= 0) {
                return;
            }
            WorkSpec[] workSpecArr2 = (WorkSpec[]) listMo15997EcrQTnpuWeUz.toArray(new WorkSpec[listMo15997EcrQTnpuWeUz.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                Scheduler scheduler2 = (Scheduler) it3.next();
                if (!scheduler2.mo15743ixm()) {
                    scheduler2.mo15744zyhKqkFVOX(workSpecArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.m14820qkFVOXoBRSAaY();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Scheduler m15747zyhKqkFVOX(Context context, WorkManagerImpl workManagerImpl) {
        SystemJobScheduler systemJobScheduler = new SystemJobScheduler(context, workManagerImpl);
        PackageManagerHelper.m16063zyhKqkFVOX(context, SystemJobService.class, true);
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15725zyhKqkFVOX, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return systemJobScheduler;
    }
}
