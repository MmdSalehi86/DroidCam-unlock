package com.applovin.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinEventParameters;
import com.dev47apps.obsdroidcam.AbstractC0610fB;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r0 {
    private static final List f = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final com.applovin.impl.sdk.l a;
    private final com.applovin.impl.sdk.p b;
    private final d4 c;
    private d d;
    private final Set e = Collections.synchronizedSet(new HashSet());

    public static class b {
        private long a;
        private long b;

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j) {
            this.b = j;
        }
    }

    public class c implements Consumer {
        private final String a;
        private final com.applovin.impl.sdk.network.a b;
        private final String c;
        private final Object d;
        private final boolean e;
        private final b f;
        private final e g;

        /* JADX WARN: Not initialized variable reg: 6, insn: 0x004d: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:78), block:B:29:0x004c */
        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(d4.d dVar) {
            MalformedURLException malformedURLException;
            int iC;
            int i;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    iC = dVar.c();
                    try {
                        if (iC > 0) {
                            try {
                                if (iC < 200 || iC >= 400) {
                                    this.g.a(this.a, iC, null, null);
                                    return;
                                }
                                try {
                                    b bVar = this.f;
                                    if (bVar != null) {
                                        bVar.a(jE);
                                    }
                                    r0.this.a(this.c, this.a, iC, jE);
                                    byte[] bArrD = dVar.d();
                                    if (q7.h(com.applovin.impl.sdk.l.p()) && (!this.e || w4.b(bArrD) != w4.a.V2)) {
                                        r0.this.a.u().a(bArrD != null ? new String(dVar.d(), Charset.forName("UTF-8")) : "", this.a, this.b.b() != null ? this.b.b().toString() : "");
                                    }
                                    if (bArrD == null) {
                                        this.g.a(this.a, this.d, iC);
                                        return;
                                    }
                                    String str = new String(dVar.d(), Charset.forName("UTF-8"));
                                    b bVar2 = this.f;
                                    if (bVar2 != null) {
                                        bVar2.b(bArrD.length);
                                        if (this.b.r()) {
                                            r0.this.d = new d(this.b.f(), bArrD.length, jE);
                                        }
                                    }
                                    if (this.e) {
                                        String strB = w4.b(bArrD, r0.this.a);
                                        if (strB == null) {
                                            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.a));
                                            if (((Boolean) r0.this.a.a(z4.O5)).booleanValue()) {
                                                CollectionUtils.putStringIfValid("details", str, mapHashMap);
                                            }
                                            r0.this.a.E().d(f2.n1, mapHashMap);
                                        }
                                        str = strB;
                                    }
                                    try {
                                        this.g.a(this.a, r0.this.a(str, this.d), iC);
                                        return;
                                    } catch (Throwable th) {
                                        String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                        com.applovin.impl.sdk.p unused = r0.this.b;
                                        if (com.applovin.impl.sdk.p.a()) {
                                            r0.this.b.a("ConnectionManager", str2, th);
                                        }
                                        r0.this.a.E().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.a)));
                                        this.g.a(this.a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                                        return;
                                    }
                                } catch (MalformedURLException e) {
                                    e = e;
                                }
                            } catch (MalformedURLException e2) {
                                malformedURLException = e2;
                                iC = i;
                            }
                        } else {
                            try {
                                r0.this.a(this.c, this.a, iC, jE, (Throwable) null);
                                this.g.a(this.a, iC, null, null);
                                return;
                            } catch (MalformedURLException e3) {
                                e = e3;
                                iC = iC;
                            }
                        }
                    } catch (MalformedURLException e4) {
                        e = e4;
                    }
                    malformedURLException = e;
                } catch (MalformedURLException e5) {
                    malformedURLException = e5;
                    iC = 0;
                }
            } catch (Throwable th2) {
                int iB = dVar.b();
                try {
                    byte[] bArrF = dVar.f();
                    String str3 = new String(bArrF);
                    if (bArrF != null) {
                        if (this.e) {
                            str3 = w4.b(bArrF, r0.this.a);
                        }
                        objA = r0.this.a(str3, this.d);
                    }
                } catch (Throwable unused2) {
                }
                r0.this.a(this.c, this.a, iB, jE, th2);
                this.g.a(this.a, iB, th2.getMessage(), objA);
                return;
            }
            MalformedURLException malformedURLException2 = malformedURLException;
            if (this.d != null) {
                r0.this.a(this.c, this.a, iC, jE, malformedURLException2);
                this.g.a(this.a, -901, malformedURLException2.getMessage(), null);
            } else {
                r0.this.a(this.c, this.a, iC, jE);
                this.g.a(this.a, this.d, -901);
            }
        }

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.a = str;
            this.b = aVar;
            this.c = str2;
            this.d = obj;
            this.e = z;
            this.f = bVar;
            this.g = eVar;
        }
    }

    public static class d {
        private final long a = System.currentTimeMillis();
        private final String b;
        private final long c;
        private final long d;

        public d(String str, long j, long j2) {
            this.b = str;
            this.c = j;
            this.d = j2;
        }

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public long b() {
            return this.c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public int hashCode() {
            long jC = c();
            long jB = b();
            int i = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            return (((i * 59) + ((int) ((jA >>> 32) ^ jA))) * 59) + (strD == null ? 43 : strD.hashCode());
        }

        public long a() {
            return this.d;
        }

        public String toString() {
            return RUOsaeAVubb.KdAZpIJ + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }
    }

    public interface e {
        void a(String str, int i, String str2, Object obj);

        void a(String str, Object obj, int i);
    }

    public r0(com.applovin.impl.sdk.l lVar) {
        this.a = lVar;
        this.b = lVar.Q();
        d4 d4Var = new d4(lVar);
        this.c = d4Var;
        d4Var.a();
    }

    private String c(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    public void b(String str) {
        if (((Boolean) this.a.a(z4.z3)).booleanValue()) {
            String hostAndPath = StringUtils.getHostAndPath(str);
            if (TextUtils.isEmpty(hostAndPath)) {
                return;
            }
            this.e.add(hostAndPath);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x019d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0215 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:82:0x01fb, B:85:0x020a, B:89:0x021b, B:91:0x0221, B:93:0x0239, B:94:0x0247, B:95:0x025c, B:87:0x0215, B:76:0x01d0, B:80:0x01e9, B:69:0x01b9), top: B:114:0x01b9, inners: #0 }] */
    public void a(com.applovin.impl.sdk.network.a aVar, b bVar, e eVar) {
        String str;
        byte[] bytes;
        byte[] bArrA;
        if (aVar != null) {
            String strF = aVar.f();
            String strH = aVar.h();
            if (strF == null) {
                throw new IllegalArgumentException("No endpoint specified");
            }
            if (strH == null) {
                throw new IllegalArgumentException("No method specified");
            }
            if (eVar != null) {
                if (!strF.toLowerCase().startsWith("http")) {
                    String str2 = "Requested postback submission to non HTTP endpoint " + strF + "; skipping...";
                    com.applovin.impl.sdk.p.h("ConnectionManager", str2);
                    eVar.a(strF, AppLovinErrorCodes.INVALID_URL, str2, null);
                    return;
                }
                String httpsString = StringUtils.toHttpsString(strF);
                HashMap map = new HashMap(2);
                boolean zM = aVar.m();
                w4.a aVarA = ((Boolean) this.a.a(z4.t5)).booleanValue() ? w4.a.a(((Integer) this.a.a(z4.q5)).intValue()) : aVar.e();
                long jA = q7.a(this.a);
                if ((aVar.i() != null && !aVar.i().isEmpty()) || aVar.c() > 0) {
                    Map mapI = aVar.i();
                    Boolean bool = (Boolean) this.a.a(z4.n3);
                    if (mapI != null && aVar.c() > 0) {
                        mapI.put("current_retry_attempt", String.valueOf(aVar.c()));
                    }
                    if (zM) {
                        String strA = q7.a(mapI, bool.booleanValue());
                        String strB = w4.b(strA, jA, aVarA, this.a);
                        if (StringUtils.isValidString(strA) && TextUtils.isEmpty(strB)) {
                            CollectionUtils.putStringIfValid(AppLovinEventParameters.SEARCH_QUERY, strA, map);
                        }
                        httpsString = StringUtils.appendQueryParameter(httpsString, "p", strB);
                    } else {
                        httpsString = StringUtils.appendQueryParameters(httpsString, mapI, bool.booleanValue());
                    }
                }
                String str3 = httpsString;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Boolean boolEndsWith = StringUtils.endsWith(StringUtils.getHostAndPath(str3), f);
                    if (com.applovin.impl.sdk.p.a()) {
                        com.applovin.impl.sdk.p pVar = this.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Sending ");
                        sb.append(strH);
                        sb.append(" request to id=#");
                        sb.append(str3.hashCode());
                        sb.append(" \"");
                        sb.append(boolEndsWith.booleanValue() ? str3 : StringUtils.getHostAndPath(str3));
                        sb.append("\"...");
                        pVar.d("ConnectionManager", sb.toString());
                    }
                    d4.c.a aVarA2 = new d4.c.a().a(str3).b(strH).a(aVar.g()).a(aVar.l());
                    if (aVar.b() != null) {
                        if (zM) {
                            bytes = w4.a(aVar.b().toString(), jA, aVarA, this.a);
                            if (bytes == null) {
                                CollectionUtils.putStringIfValid("body", aVar.b().toString(), map);
                            }
                        } else {
                            bytes = aVar.b().toString().getBytes("UTF-8");
                        }
                        byte[] bArr = bytes;
                        if (!zM || aVarA != w4.a.V2) {
                            if (!aVar.o() || bArr == null || bArr.length <= ((Integer) this.a.a(z4.P5)).intValue()) {
                                strH = strH;
                            } else {
                                try {
                                    try {
                                        bArrA = q7.a(bArr);
                                        strH = strH;
                                    } catch (Throwable th) {
                                        if (com.applovin.impl.sdk.p.a()) {
                                            com.applovin.impl.sdk.p pVar2 = this.b;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("Failed to gzip POST body for request ");
                                            sb2.append(c(str3));
                                            pVar2.a("ConnectionManager", sb2.toString(), th);
                                        }
                                        this.a.E().a("ConnectionManager", "gzip", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(str3)));
                                        bArrA = null;
                                    }
                                    aVarA2.a("Content-Type", "application/json; charset=utf-8");
                                    if (!aVar.o() && bArrA != null) {
                                        aVarA2.a("Content-Encoding", "gzip");
                                        aVarA2.a(bArrA);
                                    } else if (bArr != null) {
                                        aVarA2.a(bArr);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = str3;
                                }
                            }
                            bArrA = null;
                            aVarA2.a("Content-Type", "application/json; charset=utf-8");
                            if (!aVar.o()) {
                                if (bArr != null) {
                                    aVarA2.a(bArr);
                                }
                            } else if (bArr != null) {
                                aVarA2.a(bArr);
                            }
                        } else {
                            strH = strH;
                            bArrA = null;
                            aVarA2.a("Content-Type", "application/json; charset=utf-8");
                            if (!aVar.o()) {
                                if (bArr != null) {
                                    aVarA2.a(bArr);
                                }
                            } else if (bArr != null) {
                                aVarA2.a(bArr);
                            }
                        }
                        Throwable th3 = th;
                        String str4 = str;
                        a(strH, str4, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, th3);
                        eVar.a(str4, 0, th3.getMessage(), null);
                        return;
                    }
                    strH = strH;
                    if (!map.isEmpty()) {
                        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", StringUtils.getHostAndPath(str3));
                        if (((Boolean) this.a.a(z4.O5)).booleanValue()) {
                            CollectionUtils.putStringIfValid("details", new JSONObject(map).toString(), mapHashMap);
                        }
                        this.a.E().a(f2.m1, AbstractC0610fB.m20293zyhKqkFVOX(",", map.keySet()), mapHashMap);
                    }
                    str = str3;
                    String str5 = strH;
                    try {
                        try {
                            this.c.a(aVarA2.a(new c(str, aVar, str5, aVar.d(), zM, bVar, eVar)).a(this.a.s0().c()).a());
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        strH = str5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    strH = strH;
                }
            } else {
                throw new IllegalArgumentException("No callback specified");
            }
        } else {
            throw new IllegalArgumentException("No request specified");
        }
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.e.contains(str);
    }

    public d a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof q8) {
                return r8.a(str, this.a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j) {
        if (com.applovin.impl.sdk.p.a()) {
            this.b.d("ConnectionManager", "Successful " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + s0.g(this.a) + " to " + c(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j, Throwable th) {
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("ConnectionManager", "Failed " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + s0.g(this.a) + " to " + c(str2), th);
        }
    }
}
