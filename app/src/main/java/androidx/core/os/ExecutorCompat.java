package androidx.core.os;

import android.os.Handler;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class ExecutorCompat {

    public static class HandlerExecutor implements Executor {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Handler f5103hKqkFVOX;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f5103hKqkFVOX.post((Runnable) Preconditions.m4747puWeUzyhK(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f5103hKqkFVOX + " is shutting down");
        }
    }

    private ExecutorCompat() {
    }
}
