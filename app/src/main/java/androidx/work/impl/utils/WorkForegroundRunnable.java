package androidx.work.impl.utils;

import android.content.Context;
import androidx.core.os.BuildCompat;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes.dex */
public class WorkForegroundRunnable implements Runnable {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String f16110zyhKqkFVO = Logger.m15677jtfZsNJMlC("WorkForegroundRunnable");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WorkSpec f16111VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ListenableWorker f16112RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f16113EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ForegroundUpdater f16114LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final TaskExecutor f16115jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SettableFuture f16116hKqkFVOX = SettableFuture.m16113lCixm();

    public WorkForegroundRunnable(Context context, WorkSpec workSpec, ListenableWorker listenableWorker, ForegroundUpdater foregroundUpdater, TaskExecutor taskExecutor) {
        this.f16113EcrQTnpuWeUz = context;
        this.f16111VOXoBRSAa = workSpec;
        this.f16112RSAaY = listenableWorker;
        this.f16114LdHgwGPDjtfZsNJM = foregroundUpdater;
        this.f16115jtfZsNJMlC = taskExecutor;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f16111VOXoBRSAa.f16005zyhKqkFVOX || BuildCompat.m4526EcrQTnpuWeUzy()) {
            this.f16116hKqkFVOX.mo16104zyhKqkFVOX(null);
            return;
        }
        final SettableFuture settableFutureM16113lCixm = SettableFuture.m16113lCixm();
        this.f16115jtfZsNJMlC.mo16116zyhKqkFVOX().execute(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                settableFutureM16113lCixm.mo16100DjtfZsNJMl(WorkForegroundRunnable.this.f16112RSAaY.getForegroundInfoAsync());
            }
        });
        settableFutureM16113lCixm.mo2251qkFVOXoB(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundRunnable.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ForegroundInfo foregroundInfo = (ForegroundInfo) settableFutureM16113lCixm.get();
                    if (foregroundInfo == null) {
                        throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", WorkForegroundRunnable.this.f16111VOXoBRSAa.f15997ixm));
                    }
                    Logger.m15676ixm().mo15682zyhKqkFVOX(WorkForegroundRunnable.f16110zyhKqkFVO, String.format("Updating notification for %s", WorkForegroundRunnable.this.f16111VOXoBRSAa.f15997ixm), new Throwable[0]);
                    WorkForegroundRunnable.this.f16112RSAaY.setRunInForeground(true);
                    WorkForegroundRunnable workForegroundRunnable = WorkForegroundRunnable.this;
                    workForegroundRunnable.f16116hKqkFVOX.mo16100DjtfZsNJMl(workForegroundRunnable.f16114LdHgwGPDjtfZsNJM.mo15664zyhKqkFVOX(workForegroundRunnable.f16113EcrQTnpuWeUz, workForegroundRunnable.f16112RSAaY.getId(), foregroundInfo));
                } catch (Throwable th) {
                    WorkForegroundRunnable.this.f16116hKqkFVOX.mo16103OXoBRSAaYbL(th);
                }
            }
        }, this.f16115jtfZsNJMlC.mo16116zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m16084zyhKqkFVOX() {
        return this.f16116hKqkFVOX;
    }
}
