package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class M0 {
    public final AdConfig.AdQualityConfig a;
    public final InterfaceC3213x9 b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final CopyOnWriteArrayList f;
    public AdQualityControl g;
    public EnumC2814ho h;
    public AdQualityResult i;
    public String j;
    public JSONObject k;
    public final AtomicBoolean l;

    public M0(AdConfig.AdQualityConfig adQualityConfig, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityConfig, "adQualityConfig");
        this.a = adQualityConfig;
        this.b = interfaceC3213x9;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new CopyOnWriteArrayList();
        this.h = EnumC2814ho.UNKNOWN;
        this.j = "";
        this.k = new JSONObject();
        this.l = new AtomicBoolean(false);
    }

    public final void a(String str, byte[] bArr, boolean z) {
        Context context = AbstractC2757fj.a;
        if (context != null) {
            C2707dk c2707dk = new C2707dk(context.getFilesDir().getAbsolutePath() + "/adQuality/screenshots", bArr);
            if (!z) {
                this.f.add(c2707dk);
            }
            AbstractC2711e.a(c2707dk, new K0(this, z, c2707dk, str), null, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002e: INVOKE 
                  (r1v1 'c2707dk' com.inmobi.media.dk)
                  (wrap com.inmobi.media.K0:0x002b: CONSTRUCTOR 
                  (r2v0 'this' com.inmobi.media.M0 A[IMMUTABLE_TYPE, THIS])
                  (r5v0 'z' boolean)
                  (r1v1 'c2707dk' com.inmobi.media.dk)
                  (r3v0 'str' java.lang.String)
                 A[MD:(com.inmobi.media.M0, boolean, com.inmobi.media.dk, java.lang.String):void (m), WRAPPED] (LINE:5) call: com.inmobi.media.K0.<init>(com.inmobi.media.M0, boolean, com.inmobi.media.dk, java.lang.String):void type: CONSTRUCTOR)
                  (null java.lang.Long)
                  (wrap com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: com.dev47apps.obsdroidcam.lv.<init>():void type: CONSTRUCTOR)
                 STATIC call: com.inmobi.media.e.a(com.inmobi.media.N0, com.inmobi.media.Vg, java.lang.Long, com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ):void A[MD:(com.inmobi.media.N0, com.inmobi.media.Vg, java.lang.Long, com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ):void (m)] (LINE:3) in method: com.inmobi.media.M0.a(java.lang.String, byte[], boolean):void, file: classes3.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.dev47apps.obsdroidcam.lv, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                	... 23 more
                */
            /*
                this = this;
                android.content.Context r0 = com.inmobi.media.AbstractC2757fj.a
                if (r0 == 0) goto L31
                java.io.File r0 = r0.getFilesDir()
                java.lang.String r0 = r0.getAbsolutePath()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r0 = "/adQuality/screenshots"
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                com.inmobi.media.dk r1 = new com.inmobi.media.dk
                r1.<init>(r0, r4)
                if (r5 != 0) goto L29
                java.util.concurrent.CopyOnWriteArrayList r4 = r2.f
                r4.add(r1)
            L29:
                com.inmobi.media.K0 r4 = new com.inmobi.media.K0
                r4.<init>(r2, r5, r1, r3)
                com.inmobi.media.AbstractC2711e.a(r1, r4)
            L31:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.M0.a(java.lang.String, byte[], boolean):void");
        }

        public final void a(Activity activity, String str, boolean z, JSONObject jSONObject, C2808hi c2808hi) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "extras");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
            if (jSONObject.length() > 0 && str.length() > 0) {
                this.j = str;
                this.k = jSONObject;
                a("report ad starting");
                if (z) {
                    a("report ad capture");
                    a(activity, 0L, true, c2808hi);
                    return;
                } else {
                    a("report ad report");
                    a(new AdQualityResult("", null, str, jSONObject.toString()), false);
                    return;
                }
            }
            c2808hi.a.h("window.mraidview.broadcastEvent('AdReportFailed')");
            a("Incorrect parameters for reporting. url - " + str + SqRlGGiSd.YcDDNyf + jSONObject, (Exception) null);
        }

        public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, boolean z, JSONObject jSONObject, C2808hi c2808hi) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "view");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "extras");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
            if (jSONObject.length() > 0 && str.length() > 0) {
                this.j = str;
                this.k = jSONObject;
                if (z) {
                    a(gestureDetectorOnGestureListenerC3222xi, 0L, true, c2808hi);
                    return;
                } else {
                    a(new AdQualityResult("", null, str, jSONObject.toString()), false);
                    return;
                }
            }
            c2808hi.a.h("window.mraidview.broadcastEvent('AdReportFailed')");
            a("Incorrect parameters for reporting. url - " + str + " , extras - " + jSONObject, (Exception) null);
        }

        public final boolean a() {
            if (this.c.get()) {
                a("ad quality session is already in progress. skipping...");
                return false;
            }
            if (!this.a.getEnabled()) {
                a("config kill switch while state check - false. ad quality will skip");
                return false;
            }
            if (this.g == null) {
                a("setup not done. skipping");
                return false;
            }
            EnumC2814ho enumC2814ho = this.h;
            if (enumC2814ho != EnumC2814ho.UNKNOWN && enumC2814ho != EnumC2814ho.HIDDEN) {
                return true;
            }
            a("ad view is not visible. skipping");
            return false;
        }

        public final void a(AdQualityResult adQualityResult, boolean z) {
            if (adQualityResult.getBeaconUrl().length() != 0) {
                AbstractC2711e.a(new Ch(adQualityResult), new J0(this, z), null, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001a: INVOKE 
                      (wrap com.inmobi.media.Ch:0x0012: CONSTRUCTOR (r2v0 'adQualityResult' com.inmobi.adquality.models.AdQualityResult) A[MD:(com.inmobi.adquality.models.AdQualityResult):void (m), WRAPPED] (LINE:38) call: com.inmobi.media.Ch.<init>(com.inmobi.adquality.models.AdQualityResult):void type: CONSTRUCTOR)
                      (wrap com.inmobi.media.J0:0x0017: CONSTRUCTOR (r1v0 'this' com.inmobi.media.M0 A[IMMUTABLE_TYPE, THIS]), (r3v0 'z' boolean) A[MD:(com.inmobi.media.M0, boolean):void (m), WRAPPED] (LINE:39) call: com.inmobi.media.J0.<init>(com.inmobi.media.M0, boolean):void type: CONSTRUCTOR)
                      (null java.lang.Long)
                      (wrap com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: com.dev47apps.obsdroidcam.lv.<init>():void type: CONSTRUCTOR)
                     STATIC call: com.inmobi.media.e.a(com.inmobi.media.N0, com.inmobi.media.Vg, java.lang.Long, com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ):void A[MD:(com.inmobi.media.N0, com.inmobi.media.Vg, java.lang.Long, com.dev47apps.obsdroidcam.￡ﾢﾷￃﾬ￣ﾻﾓg￣ﾭﾗw￣ﾞﾽￃﾡ￣ﾔﾅG￡ﾌﾎP￡ﾲﾹD￣ﾕﾶj￣ﾐﾢￃﾇ￡ﾶﾥt￣ﾂﾝￃﾢ￢ﾶﾂￃﾛ￣ﾟﾧf￣ﾐﾑￃﾁ￡ﾎﾂￃﾠ￣ﾘﾯZ￣ﾒﾡￃﾨ￣ﾑﾾￃﾙ):void (m)] (LINE:3) in method: com.inmobi.media.M0.a(com.inmobi.adquality.models.AdQualityResult, boolean):void, file: classes3.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.dev47apps.obsdroidcam.lv, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                    	... 21 more
                    */
                /*
                    this = this;
                    java.lang.String r0 = r2.getBeaconUrl()
                    int r0 = r0.length()
                    if (r0 != 0) goto L10
                    java.lang.String r2 = "beacon is empty"
                    r1.a(r2)
                    return
                L10:
                    com.inmobi.media.Ch r0 = new com.inmobi.media.Ch
                    r0.<init>(r2)
                    com.inmobi.media.J0 r2 = new com.inmobi.media.J0
                    r2.<init>(r1, r3)
                    com.inmobi.media.AbstractC2711e.a(r0, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.M0.a(com.inmobi.adquality.models.AdQualityResult, boolean):void");
            }

            public final void a(final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, final long j, final boolean z, final C2808hi c2808hi) {
                a("isCapture started - " + this.l.get() + JmghxPSwNM.hXjiqPGKWSsiJzz + z);
                if (this.l.get() && !z) {
                    a("Screenshot process already in progress... skipping...", (Exception) null);
                } else {
                    gestureDetectorOnGestureListenerC3222xi.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.W3
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.inmobi.media.M0.a(this.f18084hKqkFVOX, gestureDetectorOnGestureListenerC3222xi, j, z, c2808hi);
                        }
                    });
                }
            }

            public static final void a(M0 m0, View view, long j, boolean z, C2808hi c2808hi) {
                m0.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
                m0.a(new C2706dj(view, m0.a), j, z, c2808hi);
                m0.l.set(!z);
            }

            public final void a(final Activity activity, final long j, final boolean z, final C2808hi c2808hi) {
                a("isCapture started - " + this.l.get() + ", isReporting - " + z);
                if (this.l.get() && !z) {
                    a("Screenshot process already in progress... skipping...", (Exception) null);
                } else {
                    activity.getWindow().getDecorView().post(new Runnable() { // from class: com.dev47apps.obsdroidcam.X3
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.inmobi.media.M0.a(this.f18138hKqkFVOX, activity, j, z, c2808hi);
                        }
                    });
                }
            }

            public static final void a(M0 m0, Activity activity, long j, boolean z, C2808hi c2808hi) {
                m0.a(NIUmUeJA.LqF);
                Window window = activity.getWindow();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(window, "getWindow(...)");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "window");
                m0.a(new Hg(window, m0.a), j, z, c2808hi);
                m0.l.set(!z);
            }

            public final void a(AbstractC3232y2 abstractC3232y2, long j, boolean z, C2808hi c2808hi) {
                if (!z) {
                    this.f.add(abstractC3232y2);
                }
                AbstractC2711e.a(abstractC3232y2, new L0(this, abstractC3232y2, z, c2808hi), Long.valueOf(j), new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Y3
                    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                    public final Object invoke() {
                        return Boolean.valueOf(com.inmobi.media.M0.a(this.f18193hKqkFVOX));
                    }
                });
            }

            public static final boolean a(M0 m0) {
                return m0.h == EnumC2814ho.VISIBLE;
            }

            public final void a(Bitmap bitmap, N0 n0, boolean z, C2808hi c2808hi) {
                String beacon;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n0, "process");
                a("Screen shot result received - isReporting - " + z);
                this.f.remove(n0);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmap != null) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (bitmap != null && c2808hi != null) {
                    c2808hi.a.h("window.mraidview.broadcastEvent('ScreenshotSuccess')");
                }
                if (!z) {
                    AdQualityControl adQualityControl = this.g;
                    if (adQualityControl != null && (beacon = adQualityControl.getBeacon()) != null) {
                        a("saving to file - beacon - " + beacon);
                        com.dev47apps.obsdroidcam.N.m18273ixm(byteArray);
                        a(beacon, byteArray, false);
                    }
                } else {
                    String str = this.j;
                    com.dev47apps.obsdroidcam.N.m18273ixm(byteArray);
                    a(str, byteArray, true);
                }
                this.l.set(false);
            }

            public final void a(Exception exc, N0 n0) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n0, "process");
                a("error in running process - " + n0.getClass().getSimpleName(), exc);
                this.f.remove(n0);
                a(true);
            }

            public final void a(String str, N0 n0, String str2, boolean z) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "result");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n0, "process");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "beacon");
                if (z) {
                    a(new AdQualityResult(str, null, str2, this.k.toString()), false);
                    return;
                }
                this.f.remove(n0);
                AdQualityResult adQualityResult = this.i;
                if (adQualityResult != null) {
                    adQualityResult.setImageLocation(str);
                } else {
                    this.i = new AdQualityResult(str, null, str2, null, 8, null);
                }
                a("file is saved. result - " + this.i);
                a(true);
            }

            public final void a(boolean z) {
                String beacon;
                AdQualityControl adQualityControl = this.g;
                if (adQualityControl == null || (beacon = adQualityControl.getBeacon()) == null) {
                    return;
                }
                if (this.f.isEmpty() && this.d.get() && !this.e.get()) {
                    this.e.set(true);
                    a("session end - queuing result");
                    AdQualityResult adQualityResult = this.i;
                    if (adQualityResult == null) {
                        adQualityResult = new AdQualityResult("null", null, beacon, null, 8, null);
                    }
                    a(adQualityResult, true);
                    return;
                }
                if (this.d.get() && !z && !this.e.get()) {
                    this.e.set(true);
                    a("session stop - queuing result");
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = F0.e;
                    if (interfaceC2206gwGPDjtfZsNJM != null) {
                        AbstractC2145VOXoBRSAa.m25056EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, new CancellationException("Shutdown"));
                    }
                    F0.e = null;
                    AdQualityResult adQualityResult2 = this.i;
                    if (adQualityResult2 == null) {
                        adQualityResult2 = new AdQualityResult("null", null, beacon, null, 8, null);
                    }
                    a(adQualityResult2, true);
                    return;
                }
                this.f.size();
                this.d.get();
                Objects.toString(this.e);
            }

            public final void a(String str) {
                InterfaceC3213x9 interfaceC3213x9 = this.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("AdQualityManager", str);
                }
            }

            public final void a(String str, Exception exc) {
                com.dev47apps.obsdroidcam.Ho ho;
                if (exc != null) {
                    InterfaceC3213x9 interfaceC3213x9 = this.b;
                    if (interfaceC3213x9 != null) {
                        ((C3239y9) interfaceC3213x9).a("AdQualityManager", str, exc);
                        ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    } else {
                        ho = null;
                    }
                    if (ho != null) {
                        return;
                    }
                }
                InterfaceC3213x9 interfaceC3213x10 = this.b;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).b("AdQualityManager", "Error with null exception : " + str);
                    com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
