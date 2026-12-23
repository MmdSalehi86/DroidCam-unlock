package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public class zzatt implements zzasx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzatv f28387EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzats f28388zyhKqkFVOX;

    public zzatt(zzats zzatsVar) {
        zzatv zzatvVar = new zzatv(Buffer.SEGMENTING_THRESHOLD);
        this.f28388zyhKqkFVOX = zzatsVar;
        this.f28387EcrQTnpuWeUzy = zzatvVar;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:122:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0204  */
    /* JADX WARN: Code duplicated, block: B:125:0x021d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0252  */
    /* JADX WARN: Code duplicated, block: B:175:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x028e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzasx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public zzata mo27122zyhKqkFVOX(zzate zzateVar) throws Throwable {
        char c;
        zzauc zzaucVar;
        byte[] bArr;
        int iM30195zyhKqkFVOX;
        zzatn zzaszVar;
        String str;
        zzata zzataVar;
        int iM30138lCixm;
        Map map;
        byte[] byteArray;
        byte[] bArrM30171zyhKqkFVOX;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            char c2 = 0;
            try {
                zzasn zzasnVarM30148zyhKqkFVOX = zzateVar.m30148zyhKqkFVOX();
                if (zzasnVarM30148zyhKqkFVOX == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str2 = zzasnVarM30148zyhKqkFVOX.f28306EcrQTnpuWeUzy;
                    if (str2 != null) {
                        map2.put("If-None-Match", str2);
                    }
                    long j = zzasnVarM30148zyhKqkFVOX.f28307RSAaYb;
                    if (j > 0) {
                        map2.put("If-Modified-Since", zzaub.m30190ixm(j));
                    }
                    map = map2;
                }
                zzauc zzaucVarMo30168zyhKqkFVOX = this.f28388zyhKqkFVOX.mo30168zyhKqkFVOX(zzateVar, map);
                try {
                    int iM30195zyhKqkFVOX2 = zzaucVarMo30168zyhKqkFVOX.m30195zyhKqkFVOX();
                    List listM30192EcrQTnpuWeUzy = zzaucVarMo30168zyhKqkFVOX.m30192EcrQTnpuWeUzy();
                    if (iM30195zyhKqkFVOX2 == 304) {
                        try {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            zzasn zzasnVarM30148zyhKqkFVOX2 = zzateVar.m30148zyhKqkFVOX();
                            if (zzasnVarM30148zyhKqkFVOX2 == null) {
                                return new zzata(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, (byte[]) null, true, jElapsedRealtime2, listM30192EcrQTnpuWeUzy);
                            }
                            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                            if (!listM30192EcrQTnpuWeUzy.isEmpty()) {
                                Iterator it = listM30192EcrQTnpuWeUzy.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((zzasw) it.next()).m30121zyhKqkFVOX());
                                }
                            }
                            ArrayList arrayList = new ArrayList(listM30192EcrQTnpuWeUzy);
                            List list = zzasnVarM30148zyhKqkFVOX2.f28309puWeUzyhK;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (zzasw zzaswVar : zzasnVarM30148zyhKqkFVOX2.f28309puWeUzyhK) {
                                        if (!treeSet.contains(zzaswVar.m30121zyhKqkFVOX())) {
                                            arrayList.add(zzaswVar);
                                        }
                                    }
                                }
                            } else if (!zzasnVarM30148zyhKqkFVOX2.f28312qkFVOXoBRSAaY.isEmpty()) {
                                for (Map.Entry entry : zzasnVarM30148zyhKqkFVOX2.f28312qkFVOXoBRSAaY.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        c = 1;
                                        try {
                                            arrayList.add(new zzasw((String) entry.getKey(), (String) entry.getValue()));
                                        } catch (IOException e) {
                                            e = e;
                                        }
                                    }
                                }
                            }
                            return new zzata(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, zzasnVarM30148zyhKqkFVOX2.f28310zyhKqkFVOX, true, jElapsedRealtime2, (List) arrayList);
                        } catch (IOException e2) {
                            e = e2;
                            c = 1;
                        }
                    } else {
                        c = 1;
                        InputStream inputStreamM30193RSAaYb = zzaucVarMo30168zyhKqkFVOX.m30193RSAaYb();
                        if (inputStreamM30193RSAaYb != null) {
                            int iM30194ixm = zzaucVarMo30168zyhKqkFVOX.m30194ixm();
                            zzatv zzatvVar = this.f28387EcrQTnpuWeUzy;
                            zzaug zzaugVar = new zzaug(zzatvVar, iM30194ixm);
                            try {
                                bArrM30171zyhKqkFVOX = zzatvVar.m30171zyhKqkFVOX(Segment.SHARE_MINIMUM);
                                while (true) {
                                    try {
                                        int i = inputStreamM30193RSAaYb.read(bArrM30171zyhKqkFVOX);
                                        if (i == -1) {
                                            break;
                                        }
                                        zzaugVar.write(bArrM30171zyhKqkFVOX, 0, i);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            inputStreamM30193RSAaYb.close();
                                        } catch (IOException unused) {
                                            zzatq.m30165zyhKqkFVOX("Error occurred when closing InputStream", new Object[0]);
                                        }
                                        zzatvVar.m30169EcrQTnpuWeUzy(bArrM30171zyhKqkFVOX);
                                        zzaugVar.close();
                                        throw th;
                                    }
                                }
                                byteArray = zzaugVar.toByteArray();
                                try {
                                    inputStreamM30193RSAaYb.close();
                                } catch (IOException unused2) {
                                    zzatq.m30165zyhKqkFVOX("Error occurred when closing InputStream", new Object[0]);
                                }
                                zzatvVar.m30169EcrQTnpuWeUzy(bArrM30171zyhKqkFVOX);
                                zzaugVar.close();
                            } catch (Throwable th2) {
                                th = th2;
                                bArrM30171zyhKqkFVOX = null;
                            }
                        } else {
                            byteArray = new byte[0];
                        }
                        byte[] bArr2 = byteArray;
                        try {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (zzatq.f28380EcrQTnpuWeUzy || jElapsedRealtime3 > 3000) {
                                c2 = 0;
                                try {
                                    zzatq.m30162EcrQTnpuWeUzy("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzateVar, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iM30195zyhKqkFVOX2), Integer.valueOf(zzateVar.m30137zyhKqkFVO().m30115EcrQTnpuWeUzy()));
                                } catch (IOException e3) {
                                    e = e3;
                                    zzaucVar = zzaucVarMo30168zyhKqkFVOX;
                                    bArr = bArr2;
                                    if (e instanceof SocketTimeoutException) {
                                        zzaszVar = new zzatm();
                                        str = "socket";
                                    } else {
                                        if (!(e instanceof MalformedURLException)) {
                                            throw new RuntimeException("Bad URL ".concat(String.valueOf(zzateVar.m30130DjtfZs())), e);
                                        }
                                        if (zzaucVar != null) {
                                            throw new zzatb(e);
                                        }
                                        iM30195zyhKqkFVOX = zzaucVar.m30195zyhKqkFVOX();
                                        Integer numValueOf = Integer.valueOf(iM30195zyhKqkFVOX);
                                        String strM30130DjtfZs = zzateVar.m30130DjtfZs();
                                        Object[] objArr = new Object[2];
                                        objArr[c2] = numValueOf;
                                        objArr[c] = strM30130DjtfZs;
                                        zzatq.m30164ixm("Unexpected response code %d for %s", objArr);
                                        if (bArr != null) {
                                            zzataVar = new zzata(iM30195zyhKqkFVOX, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaucVar.m30192EcrQTnpuWeUzy());
                                            if (iM30195zyhKqkFVOX == 401) {
                                            }
                                            zzaszVar = new zzasm(zzataVar);
                                            str = "auth";
                                        } else {
                                            zzaszVar = new zzasz();
                                            str = "network";
                                        }
                                    }
                                    zzass zzassVarM30137zyhKqkFVO = zzateVar.m30137zyhKqkFVO();
                                    iM30138lCixm = zzateVar.m30138lCixm();
                                    zzassVarM30137zyhKqkFVO.m30116ixm(zzaszVar);
                                    Integer numValueOf2 = Integer.valueOf(iM30138lCixm);
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c2] = str;
                                    objArr2[c] = numValueOf2;
                                    zzateVar.m30149oBRSAaY(String.format("%s-retry [timeout=%s]", objArr2));
                                }
                            }
                            if (iM30195zyhKqkFVOX2 < 200 || iM30195zyhKqkFVOX2 > 299) {
                                throw new IOException();
                            }
                            return new zzata(iM30195zyhKqkFVOX2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listM30192EcrQTnpuWeUzy);
                        } catch (IOException e4) {
                            e = e4;
                            c2 = 0;
                        }
                    }
                    e = e;
                } catch (IOException e5) {
                    e = e5;
                    c = 1;
                }
                zzaucVar = zzaucVarMo30168zyhKqkFVOX;
            } catch (IOException e6) {
                e = e6;
                c2 = 0;
                c = 1;
                zzaucVar = null;
            }
            bArr = null;
            if (e instanceof SocketTimeoutException) {
                zzaszVar = new zzatm();
                str = "socket";
            } else {
                if (!(e instanceof MalformedURLException)) {
                    throw new RuntimeException("Bad URL ".concat(String.valueOf(zzateVar.m30130DjtfZs())), e);
                }
                if (zzaucVar != null) {
                    throw new zzatb(e);
                }
                iM30195zyhKqkFVOX = zzaucVar.m30195zyhKqkFVOX();
                Integer numValueOf3 = Integer.valueOf(iM30195zyhKqkFVOX);
                String strM30130DjtfZs2 = zzateVar.m30130DjtfZs();
                Object[] objArr3 = new Object[2];
                objArr3[c2] = numValueOf3;
                objArr3[c] = strM30130DjtfZs2;
                zzatq.m30164ixm("Unexpected response code %d for %s", objArr3);
                if (bArr != null) {
                    zzataVar = new zzata(iM30195zyhKqkFVOX, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaucVar.m30192EcrQTnpuWeUzy());
                    if (iM30195zyhKqkFVOX == 401 && iM30195zyhKqkFVOX != 403) {
                        if (iM30195zyhKqkFVOX < 400 || iM30195zyhKqkFVOX > 499) {
                            throw new zzatl(zzataVar);
                        }
                        throw new zzasr(zzataVar);
                    }
                    zzaszVar = new zzasm(zzataVar);
                    str = "auth";
                } else {
                    zzaszVar = new zzasz();
                    str = "network";
                }
            }
            zzass zzassVarM30137zyhKqkFVO2 = zzateVar.m30137zyhKqkFVO();
            iM30138lCixm = zzateVar.m30138lCixm();
            try {
                zzassVarM30137zyhKqkFVO2.m30116ixm(zzaszVar);
                Integer numValueOf4 = Integer.valueOf(iM30138lCixm);
                Object[] objArr4 = new Object[2];
                objArr4[c2] = str;
                objArr4[c] = numValueOf4;
                zzateVar.m30149oBRSAaY(String.format("%s-retry [timeout=%s]", objArr4));
            } catch (zzatn e7) {
                Integer numValueOf5 = Integer.valueOf(iM30138lCixm);
                Object[] objArr5 = new Object[2];
                objArr5[c2] = str;
                objArr5[c] = numValueOf5;
                zzateVar.m30149oBRSAaY(String.format("%s-timeout-giveup [timeout=%s]", objArr5));
                throw e7;
            }
        }
    }
}
