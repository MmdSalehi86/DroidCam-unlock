package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3174vm extends E6 {
    public final Rc c;
    public final String d;
    public final NativeVideo e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3174vm(Rc rc, AbstractC2739f1 abstractC2739f1) {
        super(rc, abstractC2739f1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        this.c = rc;
        JsonAssetObject assetsObject = rc.b.getAssetsObject();
        NativeMedia media = assetsObject != null ? assetsObject.getMedia() : null;
        this.d = media != null ? media.getType() : null;
        this.e = media != null ? media.getVideo() : null;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x021c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0165 A[SYNTHETIC] */
    @Override // com.inmobi.media.E6
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3096sm c3096sm;
        Pl pl;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        JsonAssetObject assetsObject;
        NativeMedia media;
        List<TrackingInfo> listM24801fZsNJMl;
        Object objA;
        NativeVideo video;
        Object obj;
        if (viecrqtn instanceof C3096sm) {
            c3096sm = (C3096sm) viecrqtn;
            int i = c3096sm.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3096sm.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3096sm = new C3096sm(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            c3096sm = new C3096sm(this, (AbstractC1771ixm) viecrqtn);
        }
        Object objA2 = c3096sm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3096sm.d;
        int i3 = 0;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            InterfaceC3213x9 interfaceC3213x9A = a();
            if (interfaceC3213x9A != null) {
                ((C3239y9) interfaceC3213x9A).a("VideoExperienceLoader", "load called - mediaType: " + this.d);
            }
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, "video")) {
                InterfaceC3213x9 interfaceC3213x9A2 = a();
                if (interfaceC3213x9A2 != null) {
                    ((C3239y9) interfaceC3213x9A2).b("VideoExperienceLoader", "Invalid Media Type - expected VIDEO, got: " + this.d);
                }
                return new J6();
            }
            NativeVideo nativeVideo = this.e;
            if (nativeVideo == null) {
                InterfaceC3213x9 interfaceC3213x9A3 = a();
                if (interfaceC3213x9A3 != null) {
                    ((C3239y9) interfaceC3213x9A3).b("VideoExperienceLoader", "Invalid Native Video - nativeVideo is null");
                }
                return new H6((short) 2361);
            }
            ArrayList arrayListA = H4.a("error", nativeVideo.getTrackers());
            String vastTag = this.e.getVastTag();
            c3096sm.d = 1;
            objA2 = a(vastTag, arrayListA, c3096sm);
            if (objA2 != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
                return objA2;
            }
            pl = c3096sm.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
        }
        String str = pl.a;
        String str2 = pl.b;
        int iA = AbstractC2837im.a(pl.e);
        arrayList = pl.c;
        arrayList2 = new ArrayList();
        size = arrayList.size();
        while (i3 < size) {
            obj = arrayList.get(i3);
            i3++;
            if (!(((Je) obj) instanceof Nf)) {
                arrayList2.add(obj);
            }
        }
        Jl jl = new Jl(str, str2, iA, arrayList2);
        String str3 = pl.e;
        ArrayList arrayList3 = pl.f;
        ArrayList arrayList4 = pl.g;
        AdConfig.VastVideoConfig vastVideo = this.c.a.b.a.b.getVastVideo();
        VideoExperience experience = this.e.getExperience();
        C3024q1 c3024q1 = this.c.a.b.a;
        C3020pn c3020pn = new C3020pn(c3024q1.a.g, experience, c3024q1.b.getNative());
        Rc rc = this.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jl, "vastBeaconData");
        C2661c0 c2661c0 = rc.a.a.d;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        assetsObject = rc.b.getAssetsObject();
        if (assetsObject != null) {
            media = assetsObject.getMedia();
        } else {
            media = null;
        }
        if (media != null || (video = media.getVideo()) == null || (listM24801fZsNJMl = video.getTrackers()) == null) {
            listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        Om om = new Om(str3, arrayList3, arrayList4, vastVideo, c3020pn, new C2915lm(jl, c2661c0, new Fn(listM24801fZsNJMl)), new Pn(this.c.a.b), new C2691d4(this.c.a.b));
        c3096sm.a = null;
        c3096sm.d = 3;
        objA = a(jl, om, c3096sm);
        if (objA != objM18390jtfZsNJMlC) {
            return objM18390jtfZsNJMlC;
        }
        return objA;
        pl = (Pl) objA2;
        if (pl == null) {
            NativeVideo nativeVideo2 = this.e;
            if (!(nativeVideo2 != null ? nativeVideo2.getRequired() : false)) {
                return new J6();
            }
            InterfaceC3213x9 interfaceC3213x9A4 = a();
            if (interfaceC3213x9A4 != null) {
                ((C3239y9) interfaceC3213x9A4).b("VideoExperienceLoader", "Vast Parse Failure - Video Required");
            }
            return new H6((short) 2360);
        }
        Rc rc2 = this.c;
        String str4 = pl.d;
        ArrayList arrayList5 = pl.c;
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList5.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList5.get(i4);
            i4++;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj2).b, "click")) {
                arrayList6.add(obj2);
            }
        }
        rc2.e = new Kl(str4, arrayList6);
        ArrayList arrayList7 = pl.c;
        ArrayList arrayList8 = new ArrayList();
        int size3 = arrayList7.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList7.get(i5);
            i5++;
            if (obj3 instanceof Nf) {
                arrayList8.add(obj3);
            }
        }
        c3096sm.a = pl;
        c3096sm.d = 2;
        if (a(arrayList8, c3096sm) != objM18390jtfZsNJMlC) {
            String str5 = pl.a;
            String str6 = pl.b;
            int iA2 = AbstractC2837im.a(pl.e);
            arrayList = pl.c;
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i3 < size) {
                obj = arrayList.get(i3);
                i3++;
                if (!(((Je) obj) instanceof Nf)) {
                    arrayList2.add(obj);
                }
            }
            Jl jl2 = new Jl(str5, str6, iA2, arrayList2);
            String str7 = pl.e;
            ArrayList arrayList9 = pl.f;
            ArrayList arrayList10 = pl.g;
            AdConfig.VastVideoConfig vastVideo2 = this.c.a.b.a.b.getVastVideo();
            VideoExperience experience2 = this.e.getExperience();
            C3024q1 c3024q2 = this.c.a.b.a;
            C3020pn c3020pn2 = new C3020pn(c3024q2.a.g, experience2, c3024q2.b.getNative());
            Rc rc3 = this.c;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc3, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jl2, "vastBeaconData");
            C2661c0 c2661c1 = rc3.a.a.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc3, "<this>");
            assetsObject = rc3.b.getAssetsObject();
            if (assetsObject != null) {
                media = assetsObject.getMedia();
            } else {
                media = null;
            }
            if (media != null) {
                listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            } else {
                listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            Om om2 = new Om(str7, arrayList9, arrayList10, vastVideo2, c3020pn2, new C2915lm(jl2, c2661c1, new Fn(listM24801fZsNJMl)), new Pn(this.c.a.b), new C2691d4(this.c.a.b));
            c3096sm.a = null;
            c3096sm.d = 3;
            objA = a(jl2, om2, c3096sm);
            if (objA != objM18390jtfZsNJMlC) {
                return objA;
            }
        }
        return objM18390jtfZsNJMlC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ArrayList arrayList, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3148um c3148um;
        if (abstractC1771ixm instanceof C3148um) {
            c3148um = (C3148um) abstractC1771ixm;
            int i = c3148um.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3148um.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3148um = new C3148um(this, abstractC1771ixm);
            }
        } else {
            c3148um = new C3148um(this, abstractC1771ixm);
        }
        Object objA = c3148um.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3148um.c;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                InterfaceC3213x9 interfaceC3213x9A = a();
                if (interfaceC3213x9A != null) {
                    ((C3239y9) interfaceC3213x9A).a("VideoExperienceLoader", "parseVastTag - processing VAST tag with " + arrayList.size() + " error URLs");
                }
                C2812hm c2812hm = C2812hm.a;
                C3203x c3203x = this.c.a;
                c3148um.c = 1;
                objA = c2812hm.a(str, c3203x, arrayList, c3148um);
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            }
            return (Pl) objA;
        } catch (Sl e) {
            InterfaceC3213x9 interfaceC3213x9A2 = a();
            if (interfaceC3213x9A2 == null) {
                return null;
            }
            ((C3239y9) interfaceC3213x9A2).b("VideoExperienceLoader", "parseVastTag - VAST parse exception: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Jl jl, Om om, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3122tm c3122tm;
        if (abstractC1771ixm instanceof C3122tm) {
            c3122tm = (C3122tm) abstractC1771ixm;
            int i = c3122tm.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3122tm.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3122tm = new C3122tm(this, abstractC1771ixm);
            }
        } else {
            c3122tm = new C3122tm(this, abstractC1771ixm);
        }
        Object objA = c3122tm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3122tm.d;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                C3242yc c3242yc = (C3242yc) this.c.g.getValue();
                InterfaceC3213x9 interfaceC3213x9A = a();
                if (interfaceC3213x9A != null) {
                    ((C3239y9) interfaceC3213x9A).a("VideoExperienceLoader", "onPrepareExperienceModelSuccess - loading video experience");
                }
                c3122tm.a = jl;
                c3122tm.d = 1;
                objA = c3242yc.a(om, c3122tm);
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jl = c3122tm.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            }
            return new I6((MediaView) objA, jl);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x9A2 = a();
            if (interfaceC3213x9A2 != null) {
                ((C3239y9) interfaceC3213x9A2).b("VideoExperienceLoader", "onPrepareExperienceModelSuccess - exception during media load: " + e.getMessage());
            }
            return a(e, jl);
        }
    }

    public final K6 a(Exception exc, Jl jl) {
        NativeVideo nativeVideo = this.e;
        if (nativeVideo != null ? nativeVideo.getRequired() : false) {
            InterfaceC3213x9 interfaceC3213x9A = a();
            if (interfaceC3213x9A != null) {
                ((C3239y9) interfaceC3213x9A).b("VideoExperienceLoader", "Media Load Failure: " + exc);
            }
            return new H6((short) 2362);
        }
        return new J6(jl);
    }
}
