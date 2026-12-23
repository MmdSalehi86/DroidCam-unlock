package com.inmobi.media;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.extractor.flv.ME.GTuSOo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class I9 extends SQLiteOpenHelper {
    public final C3079s5 a;

    public static void a(SQLiteDatabase sQLiteDatabase, C2939mk c2939mk) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + c2939mk.a + " " + c2939mk.b);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final String getDatabaseName() {
        this.a.getClass();
        return "com.im_11.3.0.db";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        if (this.a.c != 2 || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.disableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            ArrayList arrayList = this.a.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a(sQLiteDatabase, (C2939mk) obj);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I9(C3079s5 c3079s5) {
        super(c3079s5.a, GTuSOo.FhsbqzlUtYeKJAB, (SQLiteDatabase.CursorFactory) null, 1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3079s5, "databaseConfig");
        this.a = c3079s5;
    }
}
