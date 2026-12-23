package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.common.model.AdVerification;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Oj extends E6 {
    public final Rc c;
    public final String d;
    public final NativeImage e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oj(Rc rc, AbstractC2739f1 abstractC2739f1) {
        NativeMedia media;
        NativeMedia media2;
        super(rc, abstractC2739f1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        this.c = rc;
        JsonAssetObject assetsObject = rc.b.getAssetsObject();
        NativeImage image = null;
        this.d = (assetsObject == null || (media2 = assetsObject.getMedia()) == null) ? null : media2.getType();
        JsonAssetObject assetsObject2 = rc.b.getAssetsObject();
        if (assetsObject2 != null && (media = assetsObject2.getMedia()) != null) {
            image = media.getImage();
        }
        this.e = image;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013c, code lost:
    
        if (r11 == r1) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    @Override // com.inmobi.media.E6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        Nj nj;
        List listM24801fZsNJMl;
        OmSdkInfo omsdkInfo;
        List<AdVerification> adVerifications;
        if (viecrqtn instanceof Nj) {
            nj = (Nj) viecrqtn;
            int i = nj.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                nj.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                nj = new Nj(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            nj = new Nj(this, (AbstractC1771ixm) viecrqtn);
        }
        Object objA = nj.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = nj.c;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                }
                return new I6((MediaView) objA, null);
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            InterfaceC3213x9 interfaceC3213x9A = a();
            if (interfaceC3213x9A != null) {
                ((C3239y9) interfaceC3213x9A).a("StaticExperienceLoader", "load called - mediaType: " + this.d);
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, "static")) {
                InterfaceC3213x9 interfaceC3213x9A2 = a();
                if (interfaceC3213x9A2 != null) {
                    ((C3239y9) interfaceC3213x9A2).b("StaticExperienceLoader", "Invalid Media Type - expected STATIC, got: " + this.d);
                }
                return new J6();
            }
            if (this.e == null) {
                InterfaceC3213x9 interfaceC3213x9A3 = a();
                if (interfaceC3213x9A3 != null) {
                    ((C3239y9) interfaceC3213x9A3).b("StaticExperienceLoader", "Invalid Native Image - nativeImage is null");
                }
                return new H6((short) 2361);
            }
            nj.c = 1;
            MetaInfo metaInfo = this.c.a.b.d;
            if (metaInfo == null || (omsdkInfo = metaInfo.getOmsdkInfo()) == null || (adVerifications = omsdkInfo.getAdVerifications()) == null) {
                listM24801fZsNJMl = 0;
            } else {
                listM24801fZsNJMl = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(adVerifications, 10));
                for (AdVerification adVerification : adVerifications) {
                    listM24801fZsNJMl.add(new Nf(adVerification.getVendor(), adVerification.getVerificationParams(), adVerification.getJavascriptResource()));
                }
            }
            if (listM24801fZsNJMl == 0) {
                listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            Object objA2 = a(listM24801fZsNJMl, nj);
            if (objA2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA2 != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
            Wj wj = new Wj(this.e.getAssets(), new C2681ck(this.c.a.b));
            C3242yc c3242yc = (C3242yc) this.c.g.getValue();
            InterfaceC3213x9 interfaceC3213x9A4 = a();
            if (interfaceC3213x9A4 != null) {
                ((C3239y9) interfaceC3213x9A4).a("StaticExperienceLoader", "load - loading static experience via MediaViewManager");
            }
            nj.c = 2;
            objA = c3242yc.a(wj, nj);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x9A5 = a();
            if (interfaceC3213x9A5 != null) {
                ((C3239y9) interfaceC3213x9A5).b("StaticExperienceLoader", hMPwF.jLhgHVzu + e.getMessage());
            }
            return a(e);
        }
    }

    public final K6 a(Exception exc) {
        NativeImage nativeImage = this.e;
        if (nativeImage != null && nativeImage.getRequired()) {
            InterfaceC3213x9 interfaceC3213x9A = a();
            if (interfaceC3213x9A != null) {
                ((C3239y9) interfaceC3213x9A).b("StaticExperienceLoader", "Static Load Failure: " + exc);
            }
            return new H6((short) 2362);
        }
        return new J6();
    }
}
