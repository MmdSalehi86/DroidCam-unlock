package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkManagerImpl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements ExecutionListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String f15879VOXoBRSAa = Logger.m15677jtfZsNJMlC("SystemJobService");

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f15880EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public WorkManagerImpl f15881hKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m15887zyhKqkFVOX(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            WorkManagerImpl workManagerImplM15790YbLdHgwGPDjtfZsN = WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(getApplicationContext());
            this.f15881hKqkFVOX = workManagerImplM15790YbLdHgwGPDjtfZsN;
            workManagerImplM15790YbLdHgwGPDjtfZsN.m15799qkFVOXoB().m15736ixm(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            Logger.m15676ixm().mo15681puWeUzyhK(f15879VOXoBRSAa, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        WorkManagerImpl workManagerImpl = this.f15881hKqkFVOX;
        if (workManagerImpl != null) {
            workManagerImpl.m15799qkFVOXoB().m15733lCixm(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.RuntimeExtras runtimeExtras;
        if (this.f15881hKqkFVOX == null) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strM15887zyhKqkFVOX = m15887zyhKqkFVOX(jobParameters);
        if (TextUtils.isEmpty(strM15887zyhKqkFVOX)) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15879VOXoBRSAa, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f15880EcrQTnpuWeUz) {
            try {
                if (this.f15880EcrQTnpuWeUz.containsKey(strM15887zyhKqkFVOX)) {
                    Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, String.format("Job is already being executed by SystemJobService: %s", strM15887zyhKqkFVOX), new Throwable[0]);
                    return false;
                }
                Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, String.format("onStartJob for %s", strM15887zyhKqkFVOX), new Throwable[0]);
                this.f15880EcrQTnpuWeUz.put(strM15887zyhKqkFVOX, jobParameters);
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    runtimeExtras = new WorkerParameters.RuntimeExtras();
                    if (jobParameters.getTriggeredContentUris() != null) {
                        runtimeExtras.f15704EcrQTnpuWeUzy = Arrays.asList(jobParameters.getTriggeredContentUris());
                    }
                    if (jobParameters.getTriggeredContentAuthorities() != null) {
                        runtimeExtras.f15706zyhKqkFVOX = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                    }
                    if (i >= 28) {
                        runtimeExtras.f15705ixm = jobParameters.getNetwork();
                    }
                } else {
                    runtimeExtras = null;
                }
                this.f15881hKqkFVOX.m15805xm(strM15887zyhKqkFVOX, runtimeExtras);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f15881hKqkFVOX == null) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strM15887zyhKqkFVOX = m15887zyhKqkFVOX(jobParameters);
        if (TextUtils.isEmpty(strM15887zyhKqkFVOX)) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f15879VOXoBRSAa, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, String.format("onStopJob for %s", strM15887zyhKqkFVOX), new Throwable[0]);
        synchronized (this.f15880EcrQTnpuWeUz) {
            this.f15880EcrQTnpuWeUz.remove(strM15887zyhKqkFVOX);
        }
        this.f15881hKqkFVOX.m15803AaYbLdHgwGPDjtfZ(strM15887zyhKqkFVOX);
        return !this.f15881hKqkFVOX.m15799qkFVOXoB().m15741jtfZsNJMlC(strM15887zyhKqkFVOX);
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15727RSAaYb(String str, boolean z) {
        JobParameters jobParameters;
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15879VOXoBRSAa, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f15880EcrQTnpuWeUz) {
            jobParameters = (JobParameters) this.f15880EcrQTnpuWeUz.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }
}
