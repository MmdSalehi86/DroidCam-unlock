package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.IdGenerator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobScheduler implements Scheduler {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final String f15874LdHgwGPDjtfZsNJM = Logger.m15677jtfZsNJMlC("SystemJobScheduler");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WorkManagerImpl f15875VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final SystemJobInfoConverter f15876RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final JobScheduler f15877EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f15878hKqkFVOX;

    public SystemJobScheduler(Context context, WorkManagerImpl workManagerImpl) {
        this(context, workManagerImpl, (JobScheduler) context.getSystemService("jobscheduler"), new SystemJobInfoConverter(context));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m15880EcrQTnpuWeUzy(Context context) {
        List listM15885qkFVOXoBRSAaY;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM15885qkFVOXoBRSAaY = m15885qkFVOXoBRSAaY(context, jobScheduler)) == null || listM15885qkFVOXoBRSAaY.isEmpty()) {
            return;
        }
        Iterator it = listM15885qkFVOXoBRSAaY.iterator();
        while (it.hasNext()) {
            m15881RSAaYb(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15881RSAaYb(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15874LdHgwGPDjtfZsNJM, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m15882lCixm(Context context, WorkManagerImpl workManagerImpl) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM15885qkFVOXoBRSAaY = m15885qkFVOXoBRSAaY(context, jobScheduler);
        List listMo15968zyhKqkFVOX = workManagerImpl.m15798RSAaYbLdHgwGP().mo15766RSAaY().mo15968zyhKqkFVOX();
        boolean z = false;
        HashSet hashSet = new HashSet(listM15885qkFVOXoBRSAaY != null ? listM15885qkFVOXoBRSAaY.size() : 0);
        if (listM15885qkFVOXoBRSAaY != null && !listM15885qkFVOXoBRSAaY.isEmpty()) {
            for (JobInfo jobInfo : listM15885qkFVOXoBRSAaY) {
                String strM15883puWeUzyhK = m15883puWeUzyhK(jobInfo);
                if (TextUtils.isEmpty(strM15883puWeUzyhK)) {
                    m15881RSAaYb(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strM15883puWeUzyhK);
                }
            }
        }
        Iterator it = listMo15968zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                Logger.m15676ixm().mo15682zyhKqkFVOX(f15874LdHgwGPDjtfZsNJM, "Reconciling jobs", new Throwable[0]);
                z = true;
                break;
            }
        }
        if (!z) {
            return z;
        }
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = workManagerImpl.m15798RSAaYbLdHgwGP();
        workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
        try {
            WorkSpecDao workSpecDaoMo15767zyhKqkFVO = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO();
            Iterator it2 = listMo15968zyhKqkFVOX.iterator();
            while (it2.hasNext()) {
                workSpecDaoMo15767zyhKqkFVO.mo15985RSAaYb((String) it2.next(), -1L);
            }
            workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
            return z;
        } finally {
            workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m15883puWeUzyhK(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static List m15884jtfZsNJMlC(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM15885qkFVOXoBRSAaY = m15885qkFVOXoBRSAaY(context, jobScheduler);
        if (listM15885qkFVOXoBRSAaY == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM15885qkFVOXoBRSAaY) {
            if (str.equals(m15883puWeUzyhK(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static List m15885qkFVOXoBRSAaY(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15874LdHgwGPDjtfZsNJM, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m15886fZsNJMl(WorkSpec workSpec, int i) {
        JobInfo jobInfoM15879zyhKqkFVOX = this.f15876RSAaY.m15879zyhKqkFVOX(workSpec, i);
        Logger loggerM15676ixm = Logger.m15676ixm();
        String str = f15874LdHgwGPDjtfZsNJM;
        loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Scheduling work ID %s Job ID %s", workSpec.f15999zyhKqkFVOX, Integer.valueOf(i)), new Throwable[0]);
        try {
            if (this.f15877EcrQTnpuWeUz.schedule(jobInfoM15879zyhKqkFVOX) == 0) {
                Logger.m15676ixm().mo15681puWeUzyhK(str, String.format("Unable to schedule work ID %s", workSpec.f15999zyhKqkFVOX), new Throwable[0]);
                if (workSpec.f16005zyhKqkFVOX && workSpec.f16004OXoBRSAaYbL == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.f16005zyhKqkFVOX = false;
                    Logger.m15676ixm().mo15682zyhKqkFVOX(str, String.format("Scheduling a non-expedited job (work ID %s)", workSpec.f15999zyhKqkFVOX), new Throwable[0]);
                    m15886fZsNJMl(workSpec, i);
                }
            }
        } catch (IllegalStateException e) {
            List listM15885qkFVOXoBRSAaY = m15885qkFVOXoBRSAaY(this.f15878hKqkFVOX, this.f15877EcrQTnpuWeUz);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM15885qkFVOXoBRSAaY != null ? listM15885qkFVOXoBRSAaY.size() : 0), Integer.valueOf(this.f15875VOXoBRSAa.m15798RSAaYbLdHgwGP().mo15767zyhKqkFVO().mo15988lCixm().size()), Integer.valueOf(this.f15875VOXoBRSAa.m15794lCixm().m15612puWeUzyhK()));
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15874LdHgwGPDjtfZsNJM, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e);
        } catch (Throwable th) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15874LdHgwGPDjtfZsNJM, String.format("Unable to schedule %s", workSpec), th);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo15743ixm() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15744zyhKqkFVOX(WorkSpec... workSpecArr) {
        List listM15884jtfZsNJMlC;
        WorkDatabase workDatabaseM15798RSAaYbLdHgwGP = this.f15875VOXoBRSAa.m15798RSAaYbLdHgwGP();
        IdGenerator idGenerator = new IdGenerator(workDatabaseM15798RSAaYbLdHgwGP);
        for (WorkSpec workSpec : workSpecArr) {
            workDatabaseM15798RSAaYbLdHgwGP.m14814ixm();
            try {
                WorkSpec workSpecMo16007zyhKqkFVOX = workDatabaseM15798RSAaYbLdHgwGP.mo15767zyhKqkFVO().mo16007zyhKqkFVOX(workSpec.f15999zyhKqkFVOX);
                if (workSpecMo16007zyhKqkFVOX == null) {
                    Logger.m15676ixm().mo15681puWeUzyhK(f15874LdHgwGPDjtfZsNJM, "Skipping scheduling " + workSpec.f15999zyhKqkFVOX + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                } else if (workSpecMo16007zyhKqkFVOX.f15989EcrQTnpuWeUzy != WorkInfo.State.ENQUEUED) {
                    Logger.m15676ixm().mo15681puWeUzyhK(f15874LdHgwGPDjtfZsNJM, "Skipping scheduling " + workSpec.f15999zyhKqkFVOX + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                } else {
                    SystemIdInfo systemIdInfoMo15967ixm = workDatabaseM15798RSAaYbLdHgwGP.mo15766RSAaY().mo15967ixm(workSpec.f15999zyhKqkFVOX);
                    int iM16060RSAaYb = systemIdInfoMo15967ixm != null ? systemIdInfoMo15967ixm.f15966EcrQTnpuWeUzy : idGenerator.m16060RSAaYb(this.f15875VOXoBRSAa.m15794lCixm().m15609lCixm(), this.f15875VOXoBRSAa.m15794lCixm().m15616qkFVOXoBRSAaY());
                    if (systemIdInfoMo15967ixm == null) {
                        this.f15875VOXoBRSAa.m15798RSAaYbLdHgwGP().mo15766RSAaY().mo15965EcrQTnpuWeUzy(new SystemIdInfo(workSpec.f15999zyhKqkFVOX, iM16060RSAaYb));
                    }
                    m15886fZsNJMl(workSpec, iM16060RSAaYb);
                    if (Build.VERSION.SDK_INT == 23 && (listM15884jtfZsNJMlC = m15884jtfZsNJMlC(this.f15878hKqkFVOX, this.f15877EcrQTnpuWeUz, workSpec.f15999zyhKqkFVOX)) != null) {
                        int iIndexOf = listM15884jtfZsNJMlC.indexOf(Integer.valueOf(iM16060RSAaYb));
                        if (iIndexOf >= 0) {
                            listM15884jtfZsNJMlC.remove(iIndexOf);
                        }
                        m15886fZsNJMl(workSpec, !listM15884jtfZsNJMlC.isEmpty() ? ((Integer) listM15884jtfZsNJMlC.get(0)).intValue() : idGenerator.m16060RSAaYb(this.f15875VOXoBRSAa.m15794lCixm().m15609lCixm(), this.f15875VOXoBRSAa.m15794lCixm().m15616qkFVOXoBRSAaY()));
                    }
                    workDatabaseM15798RSAaYbLdHgwGP.m14813ixm();
                }
                workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
            } catch (Throwable th) {
                workDatabaseM15798RSAaYbLdHgwGP.m14820qkFVOXoBRSAaY();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo15745oBRSAaY(String str) {
        List listM15884jtfZsNJMlC = m15884jtfZsNJMlC(this.f15878hKqkFVOX, this.f15877EcrQTnpuWeUz, str);
        if (listM15884jtfZsNJMlC == null || listM15884jtfZsNJMlC.isEmpty()) {
            return;
        }
        Iterator it = listM15884jtfZsNJMlC.iterator();
        while (it.hasNext()) {
            m15881RSAaYb(this.f15877EcrQTnpuWeUz, ((Integer) it.next()).intValue());
        }
        this.f15875VOXoBRSAa.m15798RSAaYbLdHgwGP().mo15766RSAaY().mo15966RSAaYb(str);
    }

    public SystemJobScheduler(Context context, WorkManagerImpl workManagerImpl, JobScheduler jobScheduler, SystemJobInfoConverter systemJobInfoConverter) {
        this.f15878hKqkFVOX = context;
        this.f15875VOXoBRSAa = workManagerImpl;
        this.f15877EcrQTnpuWeUz = jobScheduler;
        this.f15876RSAaY = systemJobInfoConverter;
    }
}
