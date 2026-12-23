package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Qa {
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public final SharedPreferences a;

    public Qa(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public static void a(Qa qa, String str, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        SharedPreferences.Editor editorEdit = qa.a.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final void b(Set set) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("reported_events", "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putStringSet("reported_events", set);
        editorEdit.apply();
    }

    public final boolean a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        if (!this.a.contains(str)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        editorEdit.apply();
        return true;
    }

    public final void a(String str, String str2, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public final Set a(Set set) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("reported_events", "key");
        return this.a.getStringSet("reported_events", set);
    }

    public final void a(String str, int i, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putInt(str, i);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public final void a(String str, long j, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putLong(str, j);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
