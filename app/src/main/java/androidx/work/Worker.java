package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.SettableFuture;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public SettableFuture f15691jtfZsNJMlC;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract ListenableWorker.Result doWork();

    @Override // androidx.work.ListenableWorker
    public final InterfaceFutureC0647g3 startWork() {
        this.f15691jtfZsNJMlC = SettableFuture.m16113lCixm();
        getBackgroundExecutor().execute(new Runnable() { // from class: androidx.work.Worker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Worker.this.f15691jtfZsNJMlC.mo16104zyhKqkFVOX(Worker.this.doWork());
                } catch (Throwable th) {
                    Worker.this.f15691jtfZsNJMlC.mo16103OXoBRSAaYbL(th);
                }
            }
        });
        return this.f15691jtfZsNJMlC;
    }
}
