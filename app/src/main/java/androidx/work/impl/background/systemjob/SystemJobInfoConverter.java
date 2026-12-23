package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.os.BuildCompat;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ContentUriTriggers;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import com.dev47apps.obsdroidcam.AbstractC1256tl;
import com.dev47apps.obsdroidcam.AbstractC1301ul;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class SystemJobInfoConverter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String f15871EcrQTnpuWeUzy = Logger.m15677jtfZsNJMlC("SystemJobInfoConverter");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ComponentName f15872zyhKqkFVOX;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobInfoConverter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f15873zyhKqkFVOX;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f15873zyhKqkFVOX = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15873zyhKqkFVOX[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15873zyhKqkFVOX[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15873zyhKqkFVOX[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15873zyhKqkFVOX[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SystemJobInfoConverter(Context context) {
        this.f15872zyhKqkFVOX = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static JobInfo.TriggerContentUri m15876EcrQTnpuWeUzy(ContentUriTriggers.Trigger trigger) {
        boolean zM15642EcrQTnpuWeUzy = trigger.m15642EcrQTnpuWeUzy();
        AbstractC1301ul.m21612zyhKqkFVOX();
        return AbstractC1256tl.m21540zyhKqkFVOX(trigger.m15643zyhKqkFVOX(), zM15642EcrQTnpuWeUzy ? 1 : 0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15877RSAaYb(JobInfo.Builder builder, NetworkType networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m15878ixm(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m15878ixm(NetworkType networkType) {
        int i = AnonymousClass1.f15873zyhKqkFVOX[networkType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i != 4) {
            if (i == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15871EcrQTnpuWeUzy, String.format("API version too low. Cannot convert network type value %s", networkType), new Throwable[0]);
        return 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public JobInfo m15879zyhKqkFVOX(WorkSpec workSpec, int i) {
        Constraints constraints = workSpec.f15992fZsNJMl;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.f15999zyhKqkFVOX);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.m15978RSAaYb());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.f15872zyhKqkFVOX).setRequiresCharging(constraints.m15634qkFVOXoBRSAaY()).setRequiresDeviceIdle(constraints.m15629puWeUzyhK()).setExtras(persistableBundle);
        m15877RSAaYb(extras, constraints.m15620EcrQTnpuWeUzy());
        if (!constraints.m15629puWeUzyhK()) {
            extras.setBackoffCriteria(workSpec.f15996qkFVOXoB, workSpec.f15990DjtfZs == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(workSpec.m15980zyhKqkFVOX() - System.currentTimeMillis(), 0L);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.f16005zyhKqkFVOX) {
            extras.setImportantWhileForeground(true);
        }
        if (i2 >= 24 && constraints.m15636oBRSAaY()) {
            Iterator it = constraints.m15630zyhKqkFVOX().m15639EcrQTnpuWeUzy().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m15876EcrQTnpuWeUzy((ContentUriTriggers.Trigger) it.next()));
            }
            extras.setTriggerContentUpdateDelay(constraints.m15628ixm());
            extras.setTriggerContentMaxDelay(constraints.m15622RSAaYb());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(constraints.m15633jtfZsNJMlC());
            extras.setRequiresStorageNotLow(constraints.m15625lCixm());
        }
        boolean z = workSpec.f16000YbLdHgwGPDjtfZsN > 0;
        if (BuildCompat.m4526EcrQTnpuWeUzy() && workSpec.f16005zyhKqkFVOX && !z) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
