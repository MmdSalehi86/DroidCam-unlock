package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC3083s9;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.inmobi.media.s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3083s9 {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.FB
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3083s9.a();
        }
    });
    public static final InterfaceC1049p2 b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.GB
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3083s9.c();
        }
    });

    public static final C2799h9 a() {
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("com.im_11.3.0.db", "name");
        ArrayList arrayList = new ArrayList();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ad_quality_db", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)", "tableSchema");
        arrayList.add(new C2939mk("ad_quality_db", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("click", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )", "tableSchema");
        arrayList.add(new C2939mk("click", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("config_db", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(config_type))", "tableSchema");
        arrayList.add(new C2939mk("config_db", "(config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(config_type))"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("c_data", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )", "tableSchema");
        arrayList.add(new C2939mk("c_data", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("crash", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)", "tableSchema");
        arrayList.add(new C2939mk("crash", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("logs_v2", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )", "tableSchema");
        arrayList.add(new C2939mk("logs_v2", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("pings", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id TEXT PRIMARY KEY,url TEXT NOT NULL,headers TEXT,allow_redirects TEXT NOT NULL,priority TEXT NOT NULL,ack_required TEXT NOT NULL,time_created INTEGER NOT NULL,owner TEXT NOT NULL,retry_count INTEGER DEFAULT 0,retryAfter INTEGER DEFAULT 0,telemetry_metadata TEXT)", "tableSchema");
        arrayList.add(new C2939mk("pings", "(id TEXT PRIMARY KEY,url TEXT NOT NULL,headers TEXT,allow_redirects TEXT NOT NULL,priority TEXT NOT NULL,ack_required TEXT NOT NULL,time_created INTEGER NOT NULL,owner TEXT NOT NULL,retry_count INTEGER DEFAULT 0,retryAfter INTEGER DEFAULT 0,telemetry_metadata TEXT)"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("telemetry", "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)", "tableSchema");
        arrayList.add(new C2939mk("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)"));
        Object value = b.getValue();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(value, "getValue(...)");
        ExecutorService executorService = (ExecutorService) value;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(executorService, "transactionExecutor");
        C3079s5 c3079s5 = new C3079s5(context, arrayList, Ma.a(), executorService);
        C2799h9 c2799h9 = new C2799h9(c3079s5);
        I9 i9 = new I9(c3079s5);
        C3057r9 c3057r9 = new C3057r9(i9, c3079s5);
        c2799h9.a = c3057r9;
        try {
            c3057r9.c = i9.getWritableDatabase();
        } catch (Exception unused) {
        }
        try {
            c3057r9.d = c3057r9.a.getReadableDatabase();
        } catch (Exception unused2) {
        }
        ExecutorService executorService2 = c3057r9.b.d;
        if (executorService2 != null) {
            c3057r9.e = AbstractC2290oBRSAaYb.m25460zyhKqkFVOX(executorService2);
        }
        return c2799h9;
    }

    public static final C3057r9 b() {
        C3057r9 c3057r9 = ((C2799h9) a.getValue()).a;
        if (c3057r9 != null) {
            return c3057r9;
        }
        com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("_inmobiDatabaseHelper");
        return null;
    }

    public static final ExecutorService c() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("db.transactionExecutor", "name");
        return Executors.newSingleThreadExecutor(new M9("db.transactionExecutor", false));
    }
}
