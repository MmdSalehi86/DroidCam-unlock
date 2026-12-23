package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String f16180Cixm = Logger.m15677jtfZsNJMlC("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public volatile boolean f16181lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ListenableWorker f16182EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Object f16183zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public SettableFuture f16184ZsNJMlCixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public WorkerParameters f16185jtfZsNJMlC;

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f16185jtfZsNJMlC = workerParameters;
        this.f16183zyhKqkFVO = new Object();
        this.f16181lCixm = false;
        this.f16184ZsNJMlCixm = SettableFuture.m16113lCixm();
    }

    @Override // androidx.work.ListenableWorker
    public TaskExecutor getTaskExecutor() {
        return WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(getApplicationContext()).m15793EcrQTnpuWeU();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f16182EcrQTnpuWeU;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f16182EcrQTnpuWeU;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f16182EcrQTnpuWeU.stop();
    }

    @Override // androidx.work.ListenableWorker
    public InterfaceFutureC0647g3 startWork() {
        getBackgroundExecutor().execute(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.1
            @Override // java.lang.Runnable
            public void run() {
                ConstraintTrackingWorker.this.m16121oBRSAaY();
            }
        });
        return this.f16184ZsNJMlCixm;
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15830EcrQTnpuWeUzy(List list) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f16180Cixm, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f16183zyhKqkFVO) {
            this.f16181lCixm = true;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m16118RSAaYb() {
        this.f16184ZsNJMlCixm.mo16104zyhKqkFVOX(ListenableWorker.Result.m15670EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m16119ixm() {
        this.f16184ZsNJMlCixm.mo16104zyhKqkFVOX(ListenableWorker.Result.m15673zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public WorkDatabase m16120zyhKqkFVOX() {
        return WorkManagerImpl.m15790YbLdHgwGPDjtfZsN(getApplicationContext()).m15798RSAaYbLdHgwGP();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo15833jtfZsNJMlC(List list) {
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m16121oBRSAaY() {
        String strM15653lCixm = getInputData().m15653lCixm("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strM15653lCixm)) {
            Logger.m15676ixm().mo15679EcrQTnpuWeUzy(f16180Cixm, "No worker to delegate to.", new Throwable[0]);
            m16119ixm();
            return;
        }
        ListenableWorker listenableWorkerM15714EcrQTnpuWeUzy = getWorkerFactory().m15714EcrQTnpuWeUzy(getApplicationContext(), strM15653lCixm, this.f16185jtfZsNJMlC);
        this.f16182EcrQTnpuWeU = listenableWorkerM15714EcrQTnpuWeUzy;
        if (listenableWorkerM15714EcrQTnpuWeUzy == null) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16180Cixm, "No worker to delegate to.", new Throwable[0]);
            m16119ixm();
            return;
        }
        WorkSpec workSpecMo16007zyhKqkFVOX = m16120zyhKqkFVOX().mo15767zyhKqkFVO().mo16007zyhKqkFVOX(getId().toString());
        if (workSpecMo16007zyhKqkFVOX == null) {
            m16119ixm();
            return;
        }
        WorkConstraintsTracker workConstraintsTracker = new WorkConstraintsTracker(getApplicationContext(), getTaskExecutor(), this);
        workConstraintsTracker.m15894RSAaYb(Collections.singletonList(workSpecMo16007zyhKqkFVOX));
        if (!workConstraintsTracker.m15895ixm(getId().toString())) {
            Logger.m15676ixm().mo15682zyhKqkFVOX(f16180Cixm, String.format("Constraints not met for delegate %s. Requesting retry.", strM15653lCixm), new Throwable[0]);
            m16118RSAaYb();
            return;
        }
        Logger.m15676ixm().mo15682zyhKqkFVOX(f16180Cixm, String.format("Constraints met for delegate %s", strM15653lCixm), new Throwable[0]);
        try {
            final InterfaceFutureC0647g3 interfaceFutureC0647g3StartWork = this.f16182EcrQTnpuWeU.startWork();
            interfaceFutureC0647g3StartWork.mo2251qkFVOXoB(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ConstraintTrackingWorker.this.f16183zyhKqkFVO) {
                        try {
                            if (ConstraintTrackingWorker.this.f16181lCixm) {
                                ConstraintTrackingWorker.this.m16118RSAaYb();
                            } else {
                                ConstraintTrackingWorker.this.f16184ZsNJMlCixm.mo16100DjtfZsNJMl(interfaceFutureC0647g3StartWork);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, getBackgroundExecutor());
        } catch (Throwable th) {
            Logger loggerM15676ixm = Logger.m15676ixm();
            String str = f16180Cixm;
            loggerM15676ixm.mo15682zyhKqkFVOX(str, String.format("Delegated worker %s threw exception in startWork.", strM15653lCixm), th);
            synchronized (this.f16183zyhKqkFVO) {
                try {
                    if (this.f16181lCixm) {
                        Logger.m15676ixm().mo15682zyhKqkFVOX(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        m16118RSAaYb();
                    } else {
                        m16119ixm();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
