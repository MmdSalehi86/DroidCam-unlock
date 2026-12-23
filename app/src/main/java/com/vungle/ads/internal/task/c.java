package com.vungle.ads.internal.task;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0670gi;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements d {
    public final Context a;
    public final PathProvider b;

    static {
        new a();
    }

    @Override // com.vungle.ads.internal.task.d
    public final int a(Bundle bundle, h hVar) {
        File fileB;
        N.m18278jtfZsNJMlC(bundle, "bundle");
        N.m18278jtfZsNJMlC(hVar, "jobRunner");
        File vmDir = this.b.getVmDir();
        String string = bundle.getString("AD_ID_KEY");
        if (string == null || (fileB = this.b.b(string)) == null) {
            fileB = vmDir;
        }
        boolean z = u.a;
        t.a("CleanupJob", "CleanupJob: Current directory snapshot");
        try {
            if (!N.m18265EcrQTnpuWeUzy(fileB, vmDir)) {
                com.vungle.ads.internal.util.n.a(fileB, (Set) null);
                return 0;
            }
            a();
            com.vungle.ads.internal.util.n.b(fileB, AbstractC0670gi.m20365RSAaYb("omsdk.js", "omsdk-session.js"));
            return 0;
        } catch (IOException unused) {
            return 1;
        }
    }

    public c(Context context, PathProvider pathProvider) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(pathProvider, JmghxPSwNM.OUMdjv);
        this.a = context;
        this.b = pathProvider;
    }

    public final void a() {
        InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new b(this.a));
        int iA = ((FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a("VERSION_CODE", -1);
        if (iA < 70704) {
            if (iA < 70000) {
                boolean z = u.a;
                t.a("CleanupJob", "CleanupJob: drop old files data");
                File file = new File(this.a.getNoBackupFilesDir(), "vungle_db");
                if (file.exists()) {
                    com.vungle.ads.internal.util.n.a(file, (Set) null);
                    com.vungle.ads.internal.util.n.a(new File(file.getPath() + "-journal"), (Set) null);
                } else {
                    this.a.deleteDatabase("vungle_db");
                }
                SharedPreferences sharedPreferences = this.a.getSharedPreferences("com.vungle.sdk", 0);
                String string = sharedPreferences.getString("cache_path", null);
                if (Build.VERSION.SDK_INT >= 24) {
                    this.a.deleteSharedPreferences("com.vungle.sdk");
                } else {
                    N.m18281oBRSAaY(sharedPreferences, "sp");
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    N.m18281oBRSAaY(editorEdit, "editor");
                    editorEdit.clear();
                    editorEdit.apply();
                }
                File noBackupFilesDir = this.a.getNoBackupFilesDir();
                N.m18281oBRSAaY(noBackupFilesDir, "context.noBackupFilesDir");
                com.vungle.ads.internal.util.n.a(new File(noBackupFilesDir, "vungle_settings"), (Set) null);
                if (string != null) {
                    com.vungle.ads.internal.util.n.a(new File(string), (Set) null);
                }
            }
            if (iA < 70100) {
                com.vungle.ads.internal.util.n.a(new File(this.a.getApplicationInfo().dataDir, "vungle"), (Set) null);
            }
            if (iA < 70301) {
                try {
                    com.vungle.ads.internal.util.n.a(new File(this.b.a(), "vungleSettings"), (Set) null);
                    com.vungle.ads.internal.util.n.a(new File(this.b.a(), "failedTpatSet"), (Set) null);
                } catch (Exception e) {
                    boolean z2 = u.a;
                    t.a("CleanupJob", "Failed to delete temp data", e);
                }
            }
            if (iA < 70500) {
                File noBackupFilesDir2 = this.a.getNoBackupFilesDir();
                try {
                    com.vungle.ads.internal.util.n.a(new File(noBackupFilesDir2, "failedTpats"), (Set) null);
                    com.vungle.ads.internal.util.n.a(new File(noBackupFilesDir2, "failedGenericTpats"), (Set) null);
                } catch (Exception e2) {
                    boolean z3 = u.a;
                    t.a("CleanupJob", "Failed to delete 742 tpat data", e2);
                }
            }
            if (iA < 70600) {
                File noBackupFilesDir3 = this.a.getNoBackupFilesDir();
                try {
                    com.vungle.ads.internal.util.n.a(new File(noBackupFilesDir3, "vungle_cache/downloads"), (Set) null);
                    com.vungle.ads.internal.util.n.a(new File(noBackupFilesDir3, "vungle_cache/js"), (Set) null);
                } catch (Exception e3) {
                    boolean z4 = u.a;
                    t.a("CleanupJob", "Failed to delete 750 data", e3);
                }
            }
            ((FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).b("VERSION_CODE", BuildConfig.VERSION_CODE).b();
        }
    }
}
