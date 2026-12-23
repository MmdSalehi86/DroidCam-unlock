package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.inmobi.media.dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2709dm extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ XmlPullParser b;
    public final /* synthetic */ C2734em c;
    public final /* synthetic */ C0344Ve d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2709dm(C2734em c2734em, vIEcrQTn viecrqtn, C0344Ve c0344Ve, XmlPullParser xmlPullParser) {
        super(1, viecrqtn);
        this.b = xmlPullParser;
        this.c = c2734em;
        this.d = c0344Ve;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C2709dm(this.c, viecrqtn, this.d, this.b);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((C2709dm) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
    
        if (r1.a((java.lang.String) r5, r4) == r0) goto L41;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C2734em c2734em = this.c;
                this.a = 2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        String name = this.b.getName();
        if (name != null) {
            switch (name) {
                case "AdVerifications":
                    this.c.c(this.b);
                    break;
                case "Creatives":
                    this.c.t(this.b);
                    break;
                case "VASTAdTagURI":
                    this.d.f18051hKqkFVOX = true;
                    C2734em c2734em2 = this.c;
                    XmlPullParser xmlPullParser = this.b;
                    this.a = 1;
                    if (c2734em2.n(xmlPullParser) != 4) {
                        throw new Sl((short) 1109);
                    }
                    String strB = Nl.b(xmlPullParser.getText());
                    if (strB.length() == 0) {
                        throw new Sl((short) 1108);
                    }
                    obj = Rl.a.a(strB, this);
                    if (obj != objM18390jtfZsNJMlC) {
                        C2734em c2734em3 = this.c;
                        this.a = 2;
                        break;
                    }
                    return objM18390jtfZsNJMlC;
                case "Error":
                    Je jeA = this.c.a("error", this.b);
                    if (jeA != null) {
                        this.c.i.add(jeA);
                    }
                    break;
                case "Extensions":
                    this.c.e(this.b);
                    break;
                case "Impression":
                    this.c.f(this.b);
                    break;
                default:
                    C2734em c2734em4 = this.c;
                    XmlPullParser xmlPullParser2 = this.b;
                    c2734em4.getClass();
                    C2734em.w(xmlPullParser2);
                    break;
            }
        } else {
            C2734em c2734em5 = this.c;
            XmlPullParser xmlPullParser3 = this.b;
            c2734em5.getClass();
            C2734em.w(xmlPullParser3);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
