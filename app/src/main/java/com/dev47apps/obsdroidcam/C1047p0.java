package com.dev47apps.obsdroidcam;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1047p0 implements InterfaceC0635fs {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1580xm f19775EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AbstractC0292Og f19776ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f19777zyhKqkFVOX;

    public C1047p0(Context context, InterfaceC1580xm interfaceC1580xm, AbstractC0292Og abstractC0292Og) {
        this.f19777zyhKqkFVOX = context;
        this.f19775EcrQTnpuWeUzy = interfaceC1580xm;
        this.f19776ixm = abstractC0292Og;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0635fs
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo20311EcrQTnpuWeUzy(AbstractC0585en abstractC0585en, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f19777zyhKqkFVOX, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f19777zyhKqkFVOX.getSystemService("jobscheduler");
        int iM21112ixm = m21112ixm(abstractC0585en);
        if (!z && m21111RSAaYb(jobScheduler, iM21112ixm, i)) {
            N3.m18283EcrQTnpuWeUzy("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC0585en);
            return;
        }
        long jMo17102SAaYbLdH = this.f19775EcrQTnpuWeUzy.mo17102SAaYbLdH(abstractC0585en);
        JobInfo.Builder builderM18365ixm = this.f19776ixm.m18365ixm(new JobInfo.Builder(iM21112ixm, componentName), abstractC0585en.mo20253RSAaYb(), jMo17102SAaYbLdH, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", abstractC0585en.mo20252EcrQTnpuWeUzy());
        persistableBundle.putInt("priority", AbstractC0933md.m20785zyhKqkFVOX(abstractC0585en.mo20253RSAaYb()));
        if (abstractC0585en.mo20254ixm() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC0585en.mo20254ixm(), 0));
        }
        builderM18365ixm.setExtras(persistableBundle);
        N3.m18285ixm("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC0585en, Integer.valueOf(iM21112ixm), Long.valueOf(this.f19776ixm.m18368qkFVOXoBRSAaY(abstractC0585en.mo20253RSAaYb(), jMo17102SAaYbLdH, i)), Long.valueOf(jMo17102SAaYbLdH), Integer.valueOf(i));
        jobScheduler.schedule(builderM18365ixm.build());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m21111RSAaYb(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m21112ixm(AbstractC0585en abstractC0585en) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f19777zyhKqkFVOX.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC0585en.mo20252EcrQTnpuWeUzy().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC0933md.m20785zyhKqkFVOX(abstractC0585en.mo20253RSAaYb())).array());
        if (abstractC0585en.mo20254ixm() != null) {
            adler32.update(abstractC0585en.mo20254ixm());
        }
        return (int) adler32.getValue();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0635fs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo20312zyhKqkFVOX(AbstractC0585en abstractC0585en, int i) {
        mo20311EcrQTnpuWeUzy(abstractC0585en, i, false);
    }
}
