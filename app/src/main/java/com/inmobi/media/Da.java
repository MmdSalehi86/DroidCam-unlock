package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Da extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Ha a;
    public final /* synthetic */ EnumC2994on b;
    public final /* synthetic */ JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Da(Ha ha, EnumC2994on enumC2994on, JSONObject jSONObject, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = ha;
        this.b = enumC2994on;
        this.c = jSONObject;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Da(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Da) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a.a;
        EnumC2994on enumC2994on = this.b;
        JSONObject jSONObject = this.c;
        gestureDetectorOnGestureListenerC3222xi.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2994on, "action");
        D8 d8 = gestureDetectorOnGestureListenerC3222xi.Z0;
        if (d8 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2994on, "action");
            switch (enumC2994on.ordinal()) {
                case 0:
                    d8.b(true);
                    break;
                case 1:
                    d8.b(false);
                    break;
                case 2:
                    if (!d8.g.get()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("action", MQgzfL.szsxFiBwp);
                        A8 a8 = A8.PLAYING;
                        A8[] a8Arr = {A8.LOADED, A8.f, A8.COMPLETED, a8};
                        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
                        if (d8.a(a8Arr, "executeVideoPlayerActions", jSONObject2.toString(), a8)) {
                            d8.k.d();
                        }
                    }
                    break;
                case 3:
                    if (!d8.g.get()) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("action", "pause");
                        A8 a9 = A8.f;
                        A8[] a8Arr2 = {A8.LOADED, a9, A8.COMPLETED, A8.PLAYING};
                        EnumC2824i8[] enumC2824i8Arr2 = EnumC2824i8.a;
                        if (d8.a(a8Arr2, "executeVideoPlayerActions", jSONObject3.toString(), a9)) {
                            d8.k.c();
                        }
                    }
                    break;
                case 4:
                    d8.a(true);
                    break;
                case 5:
                    d8.a(false);
                    break;
                case 6:
                    if (!d8.g.get()) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("action", "pause");
                        A8 a10 = A8.f;
                        A8[] a8Arr3 = {A8.LOADED, a10, A8.COMPLETED, A8.PLAYING};
                        EnumC2824i8[] enumC2824i8Arr3 = EnumC2824i8.a;
                        if (d8.a(a8Arr3, "executeVideoPlayerActions", jSONObject4.toString(), a10)) {
                            d8.k.c();
                        }
                    }
                    Mf mf = d8.p;
                    if (mf != null) {
                        In in = new In((long) d8.k.a().getTime());
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(in, "videoEvent");
                        Oe oe = mf.e;
                        if (oe != null) {
                            oe.a(in);
                        }
                    }
                    break;
                default:
                    throw new C0572ea();
            }
            gestureDetectorOnGestureListenerC3222xi.a(EnumC3212x8.VIDEO_PLAYER_ACTION_EXECUTED, jSONObject);
        } else {
            EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_COMMAND_ERROR;
            EnumC2824i8[] enumC2824i8Arr4 = EnumC2824i8.a;
            C2746f8 c2746f8 = new C2746f8(jSONObject);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2746f8, "obj");
            gestureDetectorOnGestureListenerC3222xi.a(enumC3212x8, AbstractC3240ya.a(c2746f8, C2746f8.class));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
