package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.inmobi.media.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2631am extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ XmlPullParser b;
    public final /* synthetic */ C2734em c;
    public final /* synthetic */ C0344Ve d;
    public final /* synthetic */ C0344Ve e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2631am(XmlPullParser xmlPullParser, C2734em c2734em, C0344Ve c0344Ve, C0344Ve c0344Ve2, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = xmlPullParser;
        this.c = c2734em;
        this.d = c0344Ve;
        this.e = c0344Ve2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C2631am(this.b, this.c, this.d, this.e, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((C2631am) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            String name = this.b.getName();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "Error")) {
                Je jeA = this.c.a("error", this.b);
                if (jeA != null) {
                    this.c.h.add(jeA);
                }
            } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "Ad")) {
                C2734em c2734em = this.c;
                XmlPullParser xmlPullParser = this.b;
                c2734em.getClass();
                try {
                    z = Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "conditionalAd"));
                } catch (Exception unused) {
                    z = false;
                }
                if (z) {
                    this.d.f18051hKqkFVOX = true;
                    C2734em c2734em2 = this.c;
                    XmlPullParser xmlPullParser2 = this.b;
                    c2734em2.getClass();
                    C2734em.w(xmlPullParser2);
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                C0344Ve c0344Ve = this.e;
                if (c0344Ve.f18051hKqkFVOX) {
                    C2734em c2734em3 = this.c;
                    XmlPullParser xmlPullParser3 = this.b;
                    c2734em3.getClass();
                    C2734em.w(xmlPullParser3);
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                c0344Ve.f18051hKqkFVOX = true;
                C2734em c2734em4 = this.c;
                XmlPullParser xmlPullParser4 = this.b;
                this.a = 1;
                if (C2734em.a(c2734em4, xmlPullParser4, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                C2734em c2734em5 = this.c;
                XmlPullParser xmlPullParser5 = this.b;
                c2734em5.getClass();
                C2734em.w(xmlPullParser5);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
