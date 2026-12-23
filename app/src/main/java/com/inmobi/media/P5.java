package com.inmobi.media;

import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class P5 implements Closeable {
    public static final Pattern p = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final I5 q = new I5();
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final N5 g;
    public final long j;
    public BufferedWriter l;
    public int m;
    public final ThreadPoolExecutor a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final LinkedHashMap i = new LinkedHashMap(0, 0.75f, true);
    public long k = 0;
    public long n = 0;
    public final J5 o = new J5(this);
    public final int f = 1;
    public final int h = 2;

    public P5(File file, long j, N5 n5) {
        this.b = file;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.j = j;
        this.g = n5;
    }

    public final void a() throws IOException {
        File file = this.d;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            M5 m5 = (M5) it.next();
            int i = 0;
            if (m5.d == null) {
                while (i < this.h) {
                    this.k += m5.b[i];
                    i++;
                }
            } else {
                m5.d = null;
                while (i < this.h) {
                    File fileA = m5.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    File fileB = m5.b(i);
                    if (fileB.exists() && !fileB.delete()) {
                        throw new IOException();
                    }
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void b() {
        C2758fk c2758fk = new C2758fk(new FileInputStream(this.c), Al.a);
        try {
            String strA = c2758fk.a();
            String strA2 = c2758fk.a();
            String strA3 = c2758fk.a();
            String strA4 = c2758fk.a();
            String strA5 = c2758fk.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f).equals(strA3) || !Integer.toString(this.h).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c(c2758fk.a());
                    i++;
                } catch (EOFException unused) {
                    this.m = i - this.i.size();
                    Al.a(c2758fk);
                    return;
                }
            }
        } catch (Throwable th) {
            Al.a(c2758fk);
            throw th;
        }
    }

    public final void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.i.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        M5 m5 = (M5) this.i.get(strSubstring);
        if (m5 == null) {
            m5 = new M5(this, strSubstring);
            this.i.put(strSubstring, m5);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                m5.d = new L5(this, m5);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        m5.c = true;
        m5.d = null;
        if (strArrSplit.length != m5.e.h) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                m5.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.l == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.i.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                L5 l5 = ((M5) obj).d;
                if (l5 != null) {
                    l5.d.a(l5, false);
                }
            }
            while (this.k > this.j) {
                d((String) ((Map.Entry) this.i.entrySet().iterator().next()).getKey());
            }
            this.l.close();
            this.l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(String str) {
        if (this.l == null) {
            throw new IllegalStateException("cache is closed");
        }
        if (!p.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
        M5 m5 = (M5) this.i.get(str);
        if (m5 != null && m5.d == null) {
            for (int i = 0; i < this.h; i++) {
                File fileA = m5.a(i);
                if (this.g != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fileA, "file");
                    if (str != null && i == 0) {
                        String str2 = "";
                        try {
                            String strA = Al.a(new InputStreamReader(new FileInputStream(fileA), Al.b));
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strA, "readFully(...)");
                            str2 = strA;
                        } catch (Exception unused) {
                        }
                        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("urlKey", str), AbstractC1393wn.m21734zyhKqkFVOX("url", str2));
                        C3172vk c3172vk = C3172vk.a;
                        C3172vk.b("ResourceDiskCacheFileEvicted", mapM19178lCixm, EnumC3276zk.SDK);
                    }
                }
                if (fileA.exists() && !fileA.delete()) {
                    throw new IOException("failed to delete " + fileA);
                }
                long j = this.k;
                long[] jArr = m5.b;
                this.k = j - jArr[i];
                jArr[i] = 0;
            }
            this.m++;
            this.l.append((CharSequence) ("REMOVE " + str + '\n'));
            this.i.remove(str);
            int i2 = this.m;
            if (i2 >= 2000 && i2 >= this.i.size()) {
                this.a.submit(this.o);
            }
        }
    }

    public final L5 a(String str) {
        synchronized (this) {
            try {
                if (this.l != null) {
                    if (p.matcher(str).matches()) {
                        M5 m5 = (M5) this.i.get(str);
                        if (m5 == null) {
                            m5 = new M5(this, str);
                            this.i.put(str, m5);
                        } else if (m5.d != null) {
                            return null;
                        }
                        L5 l5 = new L5(this, m5);
                        m5.d = l5;
                        this.l.write("DIRTY " + str + '\n');
                        this.l.flush();
                        return l5;
                    }
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
                }
                throw new IllegalStateException("cache is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized O5 b(String str) {
        InputStream inputStream;
        if (this.l != null) {
            if (p.matcher(str).matches()) {
                M5 m5 = (M5) this.i.get(str);
                if (m5 == null) {
                    return null;
                }
                if (!m5.c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.h];
                for (int i = 0; i < this.h; i++) {
                    try {
                        inputStreamArr[i] = new FileInputStream(m5.a(i));
                    } catch (FileNotFoundException unused) {
                        if (this.g != null) {
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
                            Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("urlKey", str));
                            C3172vk c3172vk = C3172vk.a;
                            C3172vk.b("ResourceDiskCacheFileMissing", mapM19178lCixm, EnumC3276zk.SDK);
                        }
                        for (int i2 = 0; i2 < this.h && (inputStream = inputStreamArr[i2]) != null; i2++) {
                            Al.a(inputStream);
                        }
                        return null;
                    }
                }
                this.m++;
                this.l.append((CharSequence) ("READ " + str + '\n'));
                int i3 = this.m;
                if (i3 >= 2000 && i3 >= this.i.size()) {
                    this.a.submit(this.o);
                }
                return new O5(inputStreamArr);
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final synchronized void c() {
        try {
            BufferedWriter bufferedWriter = this.l;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d), Al.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.h));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (M5 m5 : this.i.values()) {
                    if (m5.d != null) {
                        bufferedWriter2.write("DIRTY " + m5.a + '\n');
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("CLEAN ");
                        sb.append(m5.a);
                        StringBuilder sb2 = new StringBuilder();
                        for (long j : m5.b) {
                            sb2.append(' ');
                            sb2.append(j);
                        }
                        sb.append(sb2.toString());
                        sb.append('\n');
                        bufferedWriter2.write(sb.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.c.exists()) {
                    File file = this.c;
                    File file2 = this.e;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (this.d.renameTo(this.c)) {
                    this.e.delete();
                    this.l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c, true), Al.a));
                } else {
                    throw new IOException();
                }
            } catch (Throwable th) {
                bufferedWriter2.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void a(L5 l5, boolean z) {
        int i;
        M5 m5 = l5.a;
        if (m5.d == l5) {
            if (z && !m5.c) {
                for (int i2 = 0; i2 < this.h; i2++) {
                    if (l5.b[i2]) {
                        if (!m5.b(i2).exists()) {
                            l5.d.a(l5, false);
                            return;
                        }
                    } else {
                        l5.d.a(l5, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                }
            }
            for (int i3 = 0; i3 < this.h; i3++) {
                File fileB = m5.b(i3);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = m5.a(i3);
                        fileB.renameTo(fileA);
                        long j = m5.b[i3];
                        long length = fileA.length();
                        m5.b[i3] = length;
                        this.k = (this.k - j) + length;
                    }
                } else if (fileB.exists() && !fileB.delete()) {
                    throw new IOException();
                }
            }
            this.m++;
            m5.d = null;
            if (m5.c | z) {
                m5.c = true;
                BufferedWriter bufferedWriter = this.l;
                StringBuilder sb = new StringBuilder("CLEAN ");
                sb.append(m5.a);
                StringBuilder sb2 = new StringBuilder();
                for (long j2 : m5.b) {
                    sb2.append(' ');
                    sb2.append(j2);
                }
                sb.append(sb2.toString());
                sb.append('\n');
                bufferedWriter.write(sb.toString());
                if (z) {
                    this.n++;
                }
            } else {
                this.i.remove(m5.a);
                this.l.write("REMOVE " + m5.a + '\n');
            }
            this.l.flush();
            if (this.k > this.j || ((i = this.m) >= 2000 && i >= this.i.size())) {
                this.a.submit(this.o);
                return;
            }
            return;
        }
        throw new IllegalStateException(wpHIHuNE.kgpEINSjqMLuDz);
    }
}
