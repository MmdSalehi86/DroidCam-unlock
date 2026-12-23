package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdt;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbuy;

/* JADX INFO: loaded from: classes2.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzdt zzdtVarM26544puWeUzyhK = zzay.m26556EcrQTnpuWeUzy().m26544puWeUzyhK(this, new zzbuy());
        if (zzdtVarM26544puWeUzyhK == null) {
            finish();
            return;
        }
        setContentView(R.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            zzdtVarM26544puWeUzyhK.mo26708LdHgwGPDjtfZsNJMl(stringExtra, ObjectWrapper.m28858xa7fb02d5(this), ObjectWrapper.m28858xa7fb02d5(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
