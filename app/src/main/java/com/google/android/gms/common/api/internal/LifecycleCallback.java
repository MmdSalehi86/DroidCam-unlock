package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class LifecycleCallback {
    protected final LifecycleFragment mLifecycleFragment;

    public LifecycleCallback(LifecycleFragment lifecycleFragment) {
        this.mLifecycleFragment = lifecycleFragment;
    }

    public static LifecycleFragment getFragment(Activity activity) {
        return getFragment(new LifecycleActivity(activity));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity getActivity() {
        Activity activityMo28065oBRSAaY = this.mLifecycleFragment.mo28065oBRSAaY();
        Preconditions.m28484qkFVOXoB(activityMo28065oBRSAaY);
        return activityMo28065oBRSAaY;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public static LifecycleFragment getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public static LifecycleFragment getFragment(LifecycleActivity lifecycleActivity) {
        if (lifecycleActivity.m28062zyhKqkFVOX()) {
            return zzd.m28331oBRSAaYbL(lifecycleActivity.m28060RSAaYb());
        }
        if (lifecycleActivity.m28059EcrQTnpuWeUzy()) {
            return zza.m28318zyhKqkFVOX(lifecycleActivity.m28061ixm());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }
}
