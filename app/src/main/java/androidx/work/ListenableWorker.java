package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile boolean f15638VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f15639RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public WorkerParameters f15640EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f15641LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f15642hKqkFVOX;

    public static abstract class Result {

        public static final class Failure extends Result {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Data f15643zyhKqkFVOX;

            public Failure() {
                this(Data.f15621ixm);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || Failure.class != obj.getClass()) {
                    return false;
                }
                return this.f15643zyhKqkFVOX.equals(((Failure) obj).f15643zyhKqkFVOX);
            }

            public int hashCode() {
                return (Failure.class.getName().hashCode() * 31) + this.f15643zyhKqkFVOX.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f15643zyhKqkFVOX + '}';
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public Data m15674oBRSAaY() {
                return this.f15643zyhKqkFVOX;
            }

            public Failure(Data data) {
                this.f15643zyhKqkFVOX = data;
            }
        }

        public static final class Retry extends Result {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && Retry.class == obj.getClass();
            }

            public int hashCode() {
                return Retry.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        public static final class Success extends Result {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Data f15644zyhKqkFVOX;

            public Success() {
                this(Data.f15621ixm);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || Success.class != obj.getClass()) {
                    return false;
                }
                return this.f15644zyhKqkFVOX.equals(((Success) obj).f15644zyhKqkFVOX);
            }

            public int hashCode() {
                return (Success.class.getName().hashCode() * 31) + this.f15644zyhKqkFVOX.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f15644zyhKqkFVOX + '}';
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public Data m15675oBRSAaY() {
                return this.f15644zyhKqkFVOX;
            }

            public Success(Data data) {
                this.f15644zyhKqkFVOX = data;
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Result m15670EcrQTnpuWeUzy() {
            return new Retry();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Result m15671RSAaYb(Data data) {
            return new Success(data);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Result m15672ixm() {
            return new Success();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Result m15673zyhKqkFVOX() {
            return new Failure();
        }
    }

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f15642hKqkFVOX = context;
        this.f15640EcrQTnpuWeUz = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.f15642hKqkFVOX;
    }

    public Executor getBackgroundExecutor() {
        return this.f15640EcrQTnpuWeUz.m15722zyhKqkFVOX();
    }

    public InterfaceFutureC0647g3 getForegroundInfoAsync() {
        SettableFuture settableFutureM16113lCixm = SettableFuture.m16113lCixm();
        settableFutureM16113lCixm.mo16103OXoBRSAaYbL(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return settableFutureM16113lCixm;
    }

    public final UUID getId() {
        return this.f15640EcrQTnpuWeUz.m15720ixm();
    }

    public final Data getInputData() {
        return this.f15640EcrQTnpuWeUz.m15717RSAaYb();
    }

    public final Network getNetwork() {
        return this.f15640EcrQTnpuWeUz.m15726oBRSAaY();
    }

    public final int getRunAttemptCount() {
        return this.f15640EcrQTnpuWeUz.m15725qkFVOXoBRSAaY();
    }

    public final Set<String> getTags() {
        return this.f15640EcrQTnpuWeUz.m15721puWeUzyhK();
    }

    public TaskExecutor getTaskExecutor() {
        return this.f15640EcrQTnpuWeUz.m15719lCixm();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.f15640EcrQTnpuWeUz.m15718fZsNJMl();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.f15640EcrQTnpuWeUz.m15723YbLdHgwGPDjtfZsN();
    }

    public WorkerFactory getWorkerFactory() {
        return this.f15640EcrQTnpuWeUz.m15716DjtfZs();
    }

    public boolean isRunInForeground() {
        return this.f15641LdHgwGPDjtfZsNJM;
    }

    public final boolean isStopped() {
        return this.f15638VOXoBRSAa;
    }

    public final boolean isUsed() {
        return this.f15639RSAaY;
    }

    public void onStopped() {
    }

    public final InterfaceFutureC0647g3 setForegroundAsync(ForegroundInfo foregroundInfo) {
        this.f15641LdHgwGPDjtfZsNJM = true;
        return this.f15640EcrQTnpuWeUz.m15715EcrQTnpuWeUzy().mo15664zyhKqkFVOX(getApplicationContext(), getId(), foregroundInfo);
    }

    public InterfaceFutureC0647g3 setProgressAsync(Data data) {
        return this.f15640EcrQTnpuWeUz.m15724jtfZsNJMlC().mo15692zyhKqkFVOX(getApplicationContext(), getId(), data);
    }

    public void setRunInForeground(boolean z) {
        this.f15641LdHgwGPDjtfZsNJM = z;
    }

    public final void setUsed() {
        this.f15639RSAaY = true;
    }

    public abstract InterfaceFutureC0647g3 startWork();

    public final void stop() {
        this.f15638VOXoBRSAa = true;
        onStopped();
    }
}
