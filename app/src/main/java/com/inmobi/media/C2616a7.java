package com.inmobi.media;

import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.inmobi.media.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2616a7 extends Pi {
    public final String a;

    public C2616a7(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "fileName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("application/json", "contentType");
        this.a = str;
    }

    @Override // com.inmobi.media.Pi
    public final void a(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) throws IllegalAccessException, IOException, InvocationTargetException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "bufferedSink");
        String str = this.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "filePath");
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            obrsaaybldh.m24325LdHgwGPDjtfZ(fileInputStream);
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileInputStream, null);
            try {
                try {
                    try {
                        interfaceC2087eUzyhKqkFVOX.mo18305hKqkFVOXoB(obrsaaybldh);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(obrsaaybldh, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    throw e;
                } catch (Exception unused) {
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
                }
                try {
                    obrsaaybldh.close();
                } catch (IOException unused2) {
                }
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(obrsaaybldh, null);
            } catch (Throwable th3) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
                try {
                    obrsaaybldh.close();
                } catch (IOException unused3) {
                }
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileInputStream, th4);
                throw th5;
            }
        }
    }

    @Override // com.inmobi.media.Pi
    public final String a() {
        return "application/json";
    }
}
