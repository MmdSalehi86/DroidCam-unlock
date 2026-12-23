package com.google.android.gms.tasks;

import androidx.media3.extractor.flv.ME.GTuSOo;

/* JADX INFO: loaded from: classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException of(Task<?> task) {
        String strConcat;
        if (!task.isComplete()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception exception = task.getException();
        if (exception != null) {
            strConcat = "failure";
        } else if (task.isSuccessful()) {
            strConcat = "result ".concat(String.valueOf(task.getResult()));
        } else if (task.isCanceled()) {
            strConcat = "cancellation";
        } else {
            strConcat = "unknown issue";
        }
        return new DuplicateTaskCompletionException(GTuSOo.kHgesZpUbXUwuWQ.concat(strConcat), exception);
    }
}
