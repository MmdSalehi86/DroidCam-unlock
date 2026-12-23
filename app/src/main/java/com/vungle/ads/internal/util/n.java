package com.vungle.ads.internal.util;

import android.os.Build;
import android.webkit.URLUtil;
import com.dev47apps.obsdroidcam.AbstractC1599MlCixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C2102zyhKqkFVOXoB;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import com.vungle.ads.AssetFailedToDeleteError;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static m a = new m() { // from class: com.dev47apps.obsdroidcam.Tz
        @Override // com.vungle.ads.internal.util.m
        public final ObjectInputStream a(InputStream inputStream) {
            return com.vungle.ads.internal.util.n.a(inputStream);
        }
    };
    public static final List b = AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class);

    public static final ObjectInputStream a(InputStream inputStream) {
        return new x(inputStream, b);
    }

    public static final void b(File file, Set set) {
        N.m18278jtfZsNJMlC(file, "folder");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            a(file2, set);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0026: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:39), block:B:11:0x0026 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.vungle.ads.internal.util.m] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object c(File file) throws Throwable {
        Closeable closeable;
        Closeable closeable2;
        Exception e;
        ObjectInputStream objectInputStreamA;
        ClassNotFoundException e2;
        IOException e3;
        ?? r1;
        N.m18278jtfZsNJMlC(file, "file");
        ?? Exists = file.exists();
        ?? r2 = 0;
        Closeable closeable3 = null;
        try {
            if (Exists == 0) {
                return null;
            }
            try {
                Exists = new FileInputStream(file);
                try {
                    objectInputStreamA = a.a(Exists);
                    try {
                        Object object = objectInputStreamA.readObject();
                        a((Closeable) objectInputStreamA);
                        a((Closeable) Exists);
                        return object;
                    } catch (IOException e4) {
                        e3 = e4;
                        boolean z = u.a;
                        t.b("FileUtility", "IOException: " + e3.getMessage());
                        r1 = Exists;
                        a((Closeable) objectInputStreamA);
                        a((Closeable) r1);
                        try {
                            a(file, (Set) null);
                        } catch (IOException unused) {
                        }
                        return null;
                    } catch (ClassNotFoundException e5) {
                        e2 = e5;
                        boolean z2 = u.a;
                        t.b("FileUtility", "ClassNotFoundException: " + e2.getMessage());
                        r1 = Exists;
                        a((Closeable) objectInputStreamA);
                        a((Closeable) r1);
                        a(file, (Set) null);
                        return null;
                    } catch (Exception e6) {
                        e = e6;
                        boolean z3 = u.a;
                        t.b("FileUtility", "cannot read serializable " + e.getMessage());
                        r1 = Exists;
                        a((Closeable) objectInputStreamA);
                        a((Closeable) r1);
                        a(file, (Set) null);
                        return null;
                    }
                } catch (IOException e7) {
                    e3 = e7;
                    objectInputStreamA = null;
                } catch (ClassNotFoundException e8) {
                    e2 = e8;
                    objectInputStreamA = null;
                } catch (Exception e9) {
                    e = e9;
                    objectInputStreamA = null;
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable3;
                    r2 = Exists;
                    a(closeable2);
                    a((Closeable) r2);
                    throw th;
                }
            } catch (IOException e10) {
                e3 = e10;
                Exists = 0;
                objectInputStreamA = null;
            } catch (ClassNotFoundException e11) {
                e2 = e11;
                Exists = 0;
                objectInputStreamA = null;
            } catch (Exception e12) {
                e = e12;
                Exists = 0;
                objectInputStreamA = null;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = null;
                a(closeable2);
                a((Closeable) r2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable3 = closeable;
        }
    }

    public static String d(File file) {
        N.m18278jtfZsNJMlC(file, "file");
        if (!file.exists()) {
            return null;
        }
        try {
            return AbstractC1599MlCixm.m22659jtfZsNJMlC(file, null, 1, null);
        } catch (IOException e) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("IOException: ");
            sbA.append(e.getMessage());
            t.b("FileUtility", sbA.toString());
            return null;
        } catch (Exception e2) {
            boolean z2 = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("cannot read string ");
            sbA2.append(e2.getMessage());
            t.b("FileUtility", sbA2.toString());
            return null;
        }
    }

    public static final void a(File file, Set set) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        if (set != null && set.contains(file.getName())) {
                            boolean z = u.a;
                            t.a("FileUtility", "Skipping deletion of directory: " + file.getName());
                            return;
                        }
                        b(file, set);
                    }
                    if (set != null && set.contains(file.getName())) {
                        boolean z2 = u.a;
                        t.a("FileUtility", "Skipping deletion of file: " + file.getName());
                        return;
                    }
                    if (file.delete()) {
                        return;
                    }
                    boolean z3 = u.a;
                    t.a("FileUtility", "Failed to delete file: " + file);
                }
            } catch (Exception e) {
                boolean z4 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to delete file: ");
                sbA.append(e.getLocalizedMessage());
                t.b("FileUtility", sbA.toString());
            }
        }
    }

    public static final void b(File file) {
        N.m18278jtfZsNJMlC(file, "file");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Files.delete(file.toPath());
            } else {
                if (file.delete()) {
                    return;
                }
                new AssetFailedToDeleteError("Cannot delete " + file.getName()).logErrorNoReturnValue$vungle_ads_release();
            }
        } catch (Exception e) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to delete ");
            sbA.append(file.getName());
            sbA.append(" with error :");
            sbA.append(e.getMessage());
            new AssetFailedToDeleteError(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final void a(File file, Serializable serializable) throws Throwable {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        IOException e;
        OutputStream fileOutputStream;
        N.m18278jtfZsNJMlC(file, "file");
        if (file.exists()) {
            b(file);
        }
        if (serializable == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                objectOutputStream = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    objectOutputStream.reset();
                } catch (IOException e2) {
                    e = e2;
                    outputStream = fileOutputStream;
                    try {
                        boolean z = u.a;
                        t.b("FileUtility", String.valueOf(e.getMessage()));
                        fileOutputStream = outputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = outputStream;
                        outputStream = objectOutputStream;
                        a(outputStream);
                        a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = objectOutputStream;
                    a(outputStream);
                    a(fileOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                a(outputStream);
                a(fileOutputStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            objectOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            objectOutputStream = null;
            fileOutputStream = outputStream;
            outputStream = objectOutputStream;
            a(outputStream);
            a(fileOutputStream);
            throw th;
        }
        a(objectOutputStream);
        a(fileOutputStream);
    }

    public static void a(File file, String str) throws IllegalAccessException, InvocationTargetException {
        N.m18278jtfZsNJMlC(file, "file");
        if (str == null) {
            return;
        }
        try {
            AbstractC1599MlCixm.m22660qkFVOXoBRSAaY(file, str, EcrQTnpu.f22756EcrQTnpuWeUzy);
        } catch (IOException e) {
            boolean z = u.a;
            t.b("FileUtility", String.valueOf(e.getMessage()));
        }
    }

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return (Pk.m18528zyhK(str) || C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24756jtfZsNJMlC(str) == null) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "url");
        String strGuessFileName = URLUtil.guessFileName(str, null, str2);
        N.m18281oBRSAaY(strGuessFileName, "guessFileName(url, null, ext)");
        return strGuessFileName;
    }
}
