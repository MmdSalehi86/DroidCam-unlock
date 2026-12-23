package com.applovin.shadow.okhttp3.internal.concurrent;

import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.dev47apps.obsdroidcam.AbstractC0776j;
import com.dev47apps.obsdroidcam.C1345vk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lcom/applovin/shadow/okhttp3/internal/concurrent/Task;", "task", "Lcom/applovin/shadow/okhttp3/internal/concurrent/TaskQueue;", "queue", "Lkotlin/Function0;", "", "messageBlock", "Lcom/dev47apps/obsdroidcam/Ho;", "taskLog", "(Lcom/applovin/shadow/okhttp3/internal/concurrent/Task;Lcom/applovin/shadow/okhttp3/internal/concurrent/TaskQueue;Lcom/dev47apps/obsdroidcam/ᢷì㻓g㭗w㞽á㔅GጎPᲹD㕶j㐢ÇᶥtゝâⶂÛ㟧f㐑Áᎂà㘯Z㒡è㑾Ù;)V", "message", "log", "(Lcom/applovin/shadow/okhttp3/internal/concurrent/Task;Lcom/applovin/shadow/okhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V", "", "ns", "formatDuration", "(J)Ljava/lang/String;", "T", "block", "logElapsed", "(Lcom/dev47apps/obsdroidcam/Gl;Lcom/dev47apps/obsdroidcam/Ll;Lcom/dev47apps/obsdroidcam/ᢷì㻓g㭗w㞽á㔅GጎPᲹD㕶j㐢ÇᶥtゝâⶂÛ㟧f㐑Áᎂà㘯Z㒡è㑾Ù;)Ljava/lang/Object;", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TaskLoggerKt {
    public static final String formatDuration(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        } else if (j <= -999500) {
            str = ((j - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j <= 0) {
            str = ((j - ((long) Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE)) / ((long) 1000)) + " µs";
        } else if (j < 999500) {
            str = ((j + ((long) Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE)) / ((long) 1000)) + " µs";
        } else if (j < 999500000) {
            str = ((j + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j + ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        }
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        N.m18281oBRSAaY(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.INSTANCE.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName());
        sb.append(' ');
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        N.m18281oBRSAaY(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(Task task, TaskQueue taskQueue, gwGPDjtfZ gwgpdjtfz) {
        long jNanoTime;
        N.m18278jtfZsNJMlC(task, "task");
        N.m18278jtfZsNJMlC(taskQueue, "queue");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "block");
        boolean zIsLoggable = TaskRunner.INSTANCE.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = taskQueue.getTaskRunner().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T t = (T) gwgpdjtfz.invoke();
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            if (zIsLoggable) {
                long jNanoTime2 = taskQueue.getTaskRunner().getBackend().nanoTime() - jNanoTime;
                new StringBuilder().append("finished run in ");
            }
            return t;
        } finally {
            AbstractC0776j.m20545EcrQTnpuWeUzy(1);
            if (zIsLoggable) {
                log(task, taskQueue, "failed a run in " + formatDuration(taskQueue.getTaskRunner().getBackend().nanoTime() - jNanoTime));
            }
            AbstractC0776j.m20547zyhKqkFVOX(1);
        }
    }

    public static final void taskLog(Task task, TaskQueue taskQueue, gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(task, "task");
        N.m18278jtfZsNJMlC(taskQueue, "queue");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "messageBlock");
        if (TaskRunner.INSTANCE.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, (String) gwgpdjtfz.invoke());
        }
    }
}
