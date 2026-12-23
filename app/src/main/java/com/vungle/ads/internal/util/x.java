package com.vungle.ads.internal.util;

import com.dev47apps.obsdroidcam.N;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends ObjectInputStream {
    public final List a;

    public x(InputStream inputStream, List list) {
        super(inputStream);
        this.a = list;
    }

    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        N.m18278jtfZsNJMlC(objectStreamClass, "desc");
        Class<?> clsResolveClass = super.resolveClass(objectStreamClass);
        if (this.a == null || Number.class.isAssignableFrom(clsResolveClass) || N.m18265EcrQTnpuWeUzy(String.class, clsResolveClass) || N.m18265EcrQTnpuWeUzy(Boolean.class, clsResolveClass) || clsResolveClass.isArray() || this.a.contains(clsResolveClass)) {
            N.m18281oBRSAaY(clsResolveClass, "c");
            return clsResolveClass;
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Deserialization is not allowed for ");
        sbA.append(objectStreamClass.getName());
        throw new IOException(sbA.toString());
    }
}
