package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3256z0 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public AdConfig a;
    public B0 b;
    public Iterator c;
    public AdQualityResult d;
    public int e;
    public final /* synthetic */ B0 f;
    public final /* synthetic */ AdConfig g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3256z0(B0 b0, AdConfig adConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f = b0;
        this.g = adConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3256z0(this.f, this.g, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3256z0(this.f, this.g, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:18|80|19|(2:78|21)|24|(1:26)|27|28|74|29|(1:31)|32) */
    /* JADX WARN: Can't wrap try/catch for region: R(2:78|21) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:70|41|76|42|(1:44)|45|46) */
    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2 A[Catch: all -> 0x00a9, FileNotFoundException -> 0x00dd, TryCatch #7 {FileNotFoundException -> 0x00dd, all -> 0x00a9, blocks: (B:21:0x009d, B:24:0x00ac, B:26:0x00b2, B:27:0x00bb), top: B:78:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r3 == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00aa, code lost:
    
        r13 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ce, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(r12, "<this>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d3, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d6, code lost:
    
        if (r13 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d8, code lost:
    
        r13.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dc, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dd, code lost:
    
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(r12, "<this>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e0, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e3, code lost:
    
        if (r15 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e5, code lost:
    
        r15.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011f, code lost:
    
        if (r5 == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0121, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x011f -> B:49:0x0122). Please report as a decompilation issue!!! */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        B0 b0;
        AdConfig adConfig;
        Iterator it;
        AdQualityResult adQualityResult;
        JSONObject jSONObject;
        Na na;
        Object objA2;
        oBRSAaYbLdH obrsaaybldh;
        Bitmap bitmapDecodeFile;
        C2808hi c2808hi;
        C2808hi c2808hi2;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.e;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                objA = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adQualityResult = this.d;
                it = this.c;
                b0 = this.b;
                adConfig = this.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                objA2 = obj;
            }
            InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objA2;
            C2770g6 c2770g6 = EnumC2822i6.b;
            if (interfaceC2650bf.c() == 0) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            b0.getClass();
            if (Fl.a(interfaceC2650bf)) {
                WeakReference weakReference = (WeakReference) b0.c.get(adQualityResult.getBeaconUrl());
                if (weakReference != null && (c2808hi2 = (C2808hi) weakReference.get()) != null) {
                    c2808hi2.a.h("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) b0.c.get(adQualityResult.getBeaconUrl());
                if (weakReference2 != null && (c2808hi = (C2808hi) weakReference2.get()) != null) {
                    c2808hi.a.h("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            B0.a(adQualityResult);
            if (it.hasNext()) {
                this.f.b.set(true);
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            adQualityResult = (AdQualityResult) it.next();
            F9 f9 = (F9) Ve.e.getValue();
            AdConfig.AdQualityConfig adQuality = adConfig.getAdQuality();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult, "result");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQuality, "config");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult.getBeaconUrl(), "url");
            String beaconUrl = adQualityResult.getBeaconUrl();
            jSONObject = new JSONObject();
            if (adQualityResult.getImageLocation().length() > 0) {
                obrsaaybldh = new oBRSAaYbLdH();
                bitmapDecodeFile = BitmapFactory.decodeFile(adQualityResult.getImageLocation());
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, obrsaaybldh.outputStream());
                }
                if (!obrsaaybldh.exhausted()) {
                    jSONObject.put("screenshotImageByte", N3.a(obrsaaybldh));
                }
                Na na2 = new Na(jSONObject);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
                obrsaaybldh.close();
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.recycle();
                }
                na = na2;
            } else {
                na = null;
            }
            Ze ze = new Ze(beaconUrl, null, new Ok(2000L, 2000L, 5000L), na, new Vi(adQuality.getRetryInterval(), adQuality.getMaxRetries()), 2);
            this.a = adConfig;
            this.b = b0;
            this.c = it;
            this.d = adQualityResult;
            this.e = 2;
            objA2 = f9.a.a(ze, this);
        } else {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            I0 i0 = (I0) F0.a.getValue();
            this.e = 1;
            objA = i0.a(this);
        }
        AdConfig adConfig2 = this.g;
        b0 = this.f;
        adConfig = adConfig2;
        it = ((List) objA).iterator();
        if (it.hasNext()) {
            this.f.b.set(true);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        adQualityResult = (AdQualityResult) it.next();
        F9 f10 = (F9) Ve.e.getValue();
        AdConfig.AdQualityConfig adQuality2 = adConfig.getAdQuality();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult, "result");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQuality2, "config");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult.getBeaconUrl(), "url");
        String beaconUrl2 = adQualityResult.getBeaconUrl();
        jSONObject = new JSONObject();
        if (adQualityResult.getImageLocation().length() > 0) {
            obrsaaybldh = new oBRSAaYbLdH();
            bitmapDecodeFile = BitmapFactory.decodeFile(adQualityResult.getImageLocation());
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, obrsaaybldh.outputStream());
            }
            if (!obrsaaybldh.exhausted()) {
                jSONObject.put("screenshotImageByte", N3.a(obrsaaybldh));
            }
            Na na3 = new Na(jSONObject);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
            obrsaaybldh.close();
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
            na = na3;
        } else {
            na = null;
        }
        Ze ze2 = new Ze(beaconUrl2, null, new Ok(2000L, 2000L, 5000L), na, new Vi(adQuality2.getRetryInterval(), adQuality2.getMaxRetries()), 2);
        this.a = adConfig;
        this.b = b0;
        this.c = it;
        this.d = adQualityResult;
        this.e = 2;
        objA2 = f10.a.a(ze2, this);
    }
}
