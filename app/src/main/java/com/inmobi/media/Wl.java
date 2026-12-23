package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class Wl extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ XmlPullParser b;
    public final /* synthetic */ C0344Ve c;
    public final /* synthetic */ C2734em d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wl(C2734em c2734em, vIEcrQTn viecrqtn, C0344Ve c0344Ve, XmlPullParser xmlPullParser) {
        super(1, viecrqtn);
        this.b = xmlPullParser;
        this.c = c0344Ve;
        this.d = c2734em;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        XmlPullParser xmlPullParser = this.b;
        return new Wl(this.d, viecrqtn, this.c, xmlPullParser);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((Wl) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            String name = this.b.getName();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "InLine")) {
                C0344Ve c0344Ve = this.c;
                if (!c0344Ve.f18051hKqkFVOX) {
                    c0344Ve.f18051hKqkFVOX = true;
                    this.d.g(this.b);
                }
            } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(name, "Wrapper")) {
                C0344Ve c0344Ve2 = this.c;
                if (!c0344Ve2.f18051hKqkFVOX) {
                    c0344Ve2.f18051hKqkFVOX = true;
                    C2734em c2734em = this.d;
                    XmlPullParser xmlPullParser = this.b;
                    this.a = 1;
                    if (C2734em.c(c2734em, xmlPullParser, this) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                }
            } else {
                C2734em c2734em2 = this.d;
                XmlPullParser xmlPullParser2 = this.b;
                c2734em2.getClass();
                C2734em.w(xmlPullParser2);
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
