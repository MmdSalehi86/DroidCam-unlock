package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String f16189zyhKqkFVO = Logger.m15677jtfZsNJMlC("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m16122ixm(WorkNameDao workNameDao, WorkTagDao workTagDao, SystemIdInfoDao systemIdInfoDao, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WorkSpec workSpec = (WorkSpec) it.next();
            SystemIdInfo systemIdInfoMo15967ixm = systemIdInfoDao.mo15967ixm(workSpec.f15999zyhKqkFVOX);
            sb.append(m16123zyhKqkFVOX(workSpec, TextUtils.join(",", workNameDao.mo15970EcrQTnpuWeUzy(workSpec.f15999zyhKqkFVOX)), systemIdInfoMo15967ixm != null ? Integer.valueOf(systemIdInfoMo15967ixm.f15966EcrQTnpuWeUzy) : null, TextUtils.join(",", workTagDao.mo16021EcrQTnpuWeUzy(workSpec.f15999zyhKqkFVOX))));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m16123zyhKqkFVOX(WorkSpec workSpec, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", workSpec.f15999zyhKqkFVOX, workSpec.f15997ixm, num, workSpec.f15989EcrQTnpuWeUzy.name(), str, str2);
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(getApplicationContext()).m15798RSAaYbLdHgwGP();
        WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
        WorkNameDao workNameDaoMo15769LdHgwGPDjtfZsNJM = workDatabaseM15798RSAaYbLdHgwGP.mo15769LdHgwGPDjtfZsNJM();
        WorkTagDao workTagDaoMo15764lCixm = workDatabaseM15798RSAaYbLdHgwGP.mo15764lCixm();
        SystemIdInfoDao systemIdInfoDaoMo15766RSAaY = workDatabaseM15798RSAaYbLdHgwGP.mo15766RSAaY();
        List listMo16003jtfZsNJMlC = workSpecDaoMo15767zyhKqkFVO.mo16003jtfZsNJMlC(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listMo16000YbLdHgwGPDjtfZsN = workSpecDaoMo15767zyhKqkFVO.mo16000YbLdHgwGPDjtfZsN();
        List listMo15997EcrQTnpuWeUz = workSpecDaoMo15767zyhKqkFVO.mo15997EcrQTnpuWeUz(200);
        if (listMo16003jtfZsNJMlC != null && !listMo16003jtfZsNJMlC.isEmpty()) {
            Logger loggerM15676ixm = Logger.m15676ixm();
            String str = f16189zyhKqkFVO;
            loggerM15676ixm.mo15680RSAaYb(str, "Recently completed work:\n\n", new Throwable[0]);
            Logger.m15676ixm().mo15680RSAaYb(str, m16122ixm(workNameDaoMo15769LdHgwGPDjtfZsNJM, workTagDaoMo15764lCixm, systemIdInfoDaoMo15766RSAaY, listMo16003jtfZsNJMlC), new Throwable[0]);
        }
        if (listMo16000YbLdHgwGPDjtfZsN != null && !listMo16000YbLdHgwGPDjtfZsN.isEmpty()) {
            Logger loggerM15676ixm2 = Logger.m15676ixm();
            String str2 = f16189zyhKqkFVO;
            loggerM15676ixm2.mo15680RSAaYb(str2, "Running work:\n\n", new Throwable[0]);
            Logger.m15676ixm().mo15680RSAaYb(str2, m16122ixm(workNameDaoMo15769LdHgwGPDjtfZsNJM, workTagDaoMo15764lCixm, systemIdInfoDaoMo15766RSAaY, listMo16000YbLdHgwGPDjtfZsN), new Throwable[0]);
        }
        if (listMo15997EcrQTnpuWeUz != null && !listMo15997EcrQTnpuWeUz.isEmpty()) {
            Logger loggerM15676ixm3 = Logger.m15676ixm();
            String str3 = f16189zyhKqkFVO;
            loggerM15676ixm3.mo15680RSAaYb(str3, "Enqueued work:\n\n", new Throwable[0]);
            Logger.m15676ixm().mo15680RSAaYb(str3, m16122ixm(workNameDaoMo15769LdHgwGPDjtfZsNJM, workTagDaoMo15764lCixm, systemIdInfoDaoMo15766RSAaY, listMo15997EcrQTnpuWeUz), new Throwable[0]);
        }
        return ListenableWorker.Result.m15672ixm();
    }
}
