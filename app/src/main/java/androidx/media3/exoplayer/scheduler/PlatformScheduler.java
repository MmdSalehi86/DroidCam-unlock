package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformScheduler implements Scheduler {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int f10186RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ComponentName f10187EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final JobScheduler f10188ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f10189zyhKqkFVOX;

    static {
        f10186RSAaYb = (Util.f8239zyhKqkFVOX >= 26 ? 16 : 0) | 15;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static JobInfo m10701ixm(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsM10711zyhKqkFVOX = requirements.m10711zyhKqkFVOX(f10186RSAaYb);
        if (!requirementsM10711zyhKqkFVOX.equals(requirements)) {
            Log.m8166puWeUzyhK("PlatformScheduler", "Ignoring unsupported requirements: " + (requirementsM10711zyhKqkFVOX.m10716oBRSAaY() ^ requirements.m10716oBRSAaY()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        if (requirements.m10713zyhKq()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.m10712YbLdHgwGPDjtfZsN()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.m10707lCixm());
        builder.setRequiresCharging(requirements.m10714jtfZsNJMlC());
        if (Util.f8239zyhKqkFVOX >= 26 && requirements.m10708qkFVOXoB()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.m10716oBRSAaY());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    public boolean cancel() {
        this.f10188ixm.cancel(this.f10189zyhKqkFVOX);
        return true;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean mo10702EcrQTnpuWeUzy(Requirements requirements, String str, String str2) {
        return this.f10188ixm.schedule(m10701ixm(this.f10189zyhKqkFVOX, this.f10187EcrQTnpuWeUzy, requirements, str2, str)) == 1;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Requirements mo10703zyhKqkFVOX(Requirements requirements) {
        return requirements.m10711zyhKqkFVOX(f10186RSAaYb);
    }

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iM10709ixm = new Requirements(extras.getInt("requirements")).m10709ixm(this);
            if (iM10709ixm == 0) {
                Util.m8322lCixm(this, new Intent((String) Assertions.m8066oBRSAaY(extras.getString(SnuEYR.cADwyXiBl))).setPackage((String) Assertions.m8066oBRSAaY(extras.getString("service_package"))));
                return false;
            }
            Log.m8166puWeUzyhK("PlatformScheduler", "Requirements not met: " + iM10709ixm);
            jobFinished(jobParameters, true);
            return false;
        }
    }
}
