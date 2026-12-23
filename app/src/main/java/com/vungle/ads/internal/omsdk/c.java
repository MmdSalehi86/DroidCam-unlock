package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0584em;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.R;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final Context a;
    public final Handler b;
    public AtomicReference c;
    public AtomicReference d;

    public c(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        this.a = context;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
    }

    public static final void a(c cVar) {
        Object objM17575EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(cVar, "this$0");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            if (!Omid.isActive()) {
                Omid.activate(cVar.a);
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z = u.a;
            StringBuilder sbA = l.a("error: ");
            sbA.append(thM17583oBRSAaY.getLocalizedMessage());
            t.b("OMInjector", sbA.toString());
        }
    }

    public final void b() {
        this.b.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.lu
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.omsdk.c.a(this.f19504hKqkFVOX);
            }
        });
    }

    public final void a(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(file, "dir");
        ArrayList arrayList = new ArrayList();
        File file2 = new File(file, "omsdk.js");
        if (!file2.exists()) {
            boolean z = u.a;
            StringBuilder sbA = l.a("injecting omsdk.js to ");
            sbA.append(file2.getAbsolutePath());
            t.a("OMInjector", sbA.toString());
            String strA = a();
            if (strA != null) {
                FileWriter fileWriter = new FileWriter(file2);
                try {
                    fileWriter.write(strA);
                    fileWriter.flush();
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileWriter, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileWriter, th);
                        throw th2;
                    }
                }
            }
            arrayList.add(file2);
        }
        File file3 = new File(file, "omsdk-session.js");
        if (file3.exists()) {
            return;
        }
        boolean z2 = u.a;
        StringBuilder sbA2 = l.a("injecting omsdk-session.js to ");
        sbA2.append(file3.getAbsolutePath());
        t.a("OMInjector", sbA2.toString());
        String strA2 = (String) this.d.get();
        if (strA2 == null) {
            strA2 = a(R.raw.omid_session_client_v1_6_2);
            this.d.set(strA2);
        }
        if (strA2 != null) {
            FileWriter fileWriter2 = new FileWriter(file3);
            try {
                fileWriter2.write(strA2);
                fileWriter2.flush();
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileWriter2, null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileWriter2, th3);
                    throw th4;
                }
            }
        }
        arrayList.add(file3);
    }

    public final String a() {
        String str = (String) this.c.get();
        if (str != null) {
            return str;
        }
        String strA = a(R.raw.omsdk_v1_6_2);
        this.c.set(strA);
        return strA;
    }

    public final String a(int i) {
        Object objM17575EcrQTnpuWeUzy;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            InputStream inputStreamOpenRawResource = this.a.getResources().openRawResource(i);
            N.m18281oBRSAaY(inputStreamOpenRawResource, "context.resources.openRawResource(resId)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, EcrQTnpu.f22756EcrQTnpuWeUzy), Segment.SIZE);
            try {
                String strM20249ixm = AbstractC0584em.m20249ixm(bufferedReader);
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(bufferedReader, null);
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(strM20249ixm);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3));
        }
        return (String) (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy) ? null : objM17575EcrQTnpuWeUzy);
    }
}
