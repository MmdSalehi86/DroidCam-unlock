package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.dev47apps.obsdroidcam.AbstractC0585en;
import com.dev47apps.obsdroidcam.AbstractC0933md;
import com.dev47apps.obsdroidcam.C0853kn;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        C0853kn.m20659jtfZsNJMlC(getApplicationContext());
        AbstractC0585en.zyhKqkFVOX zyhkqkfvoxMo20258RSAaYb = AbstractC0585en.m20251zyhKqkFVOX().mo20257EcrQTnpuWeUzy(string).mo20258RSAaYb(AbstractC0933md.m20784EcrQTnpuWeUzy(i));
        if (string2 != null) {
            zyhkqkfvoxMo20258RSAaYb.mo20259ixm(Base64.decode(string2, 0));
        }
        C0853kn.m20658ixm().m20662oBRSAaY().m20739qkFVOXoB(zyhkqkfvoxMo20258RSAaYb.mo20260zyhKqkFVOX(), i2, new Runnable() { // from class: com.dev47apps.obsdroidcam.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f19849hKqkFVOX.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
