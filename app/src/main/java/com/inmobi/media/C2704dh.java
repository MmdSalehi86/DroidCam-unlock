package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2704dh extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public Map a;
    public int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ SignalsConfig.PublisherConfig d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2704dh(Map map, SignalsConfig.PublisherConfig publisherConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = map;
        this.d = publisherConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2704dh(this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2704dh(this.c, this.d, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x017e, code lost:
    
        if (com.inmobi.media.C2755fh.b(r13, r2, r0, r12) == r1) goto L70;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Map map;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        try {
            if (i != 0) {
                if (i == 1) {
                    map = this.a;
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } else {
                    if (i != 2 && i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Objects.toString(this.c);
            C0239Ib c0239IbB = AbstractC2781gh.b(this.c);
            Map map2 = (Map) c0239IbB.m17687zyhKqkFVOX();
            Map map3 = (Map) c0239IbB.m17684EcrQTnpuWeUzy();
            if (!map2.isEmpty()) {
                C2755fh c2755fh = C2755fh.a;
                JSONObject jSONObjectB = AbstractC2781gh.b(AbstractC2781gh.a(AbstractC2781gh.d(com.dev47apps.obsdroidcam.V4.m19182YbLdHgwGPDjtfZsN(AbstractC2781gh.a(c2755fh.b(), C2755fh.c()), map2), this.d)), this.d);
                if (jSONObjectB != null) {
                    JSONObject jSONObjectA = C2755fh.a(c2755fh);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObjectB, "<this>");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObjectA, "jsonObject");
                    Iterator<String> itKeys = jSONObjectB.keys();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectA.put(next, jSONObjectB.opt(next));
                    }
                    C2755fh c2755fh2 = C2755fh.a;
                    this.a = map3;
                    this.b = 1;
                    if (c2755fh2.a(jSONObjectA, this) == objM18390jtfZsNJMlC) {
                    }
                    return objM18390jtfZsNJMlC;
                }
            }
            map = map3;
            if (!map.isEmpty()) {
                Map map4 = AbstractC2781gh.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "signals");
                Set setKeySet = map.keySet();
                if (!AbstractC0361Ya.m19411zyhKqkFVOX(setKeySet) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (!com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa((String) it.next(), "dir_", false, 2, null)) {
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "signals");
                            Set setKeySet2 = map.keySet();
                            if (!AbstractC0361Ya.m19411zyhKqkFVOX(setKeySet2) || !setKeySet2.isEmpty()) {
                                Iterator it2 = setKeySet2.iterator();
                                while (it2.hasNext()) {
                                    if (!com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa((String) it2.next(), "obj_", false, 2, null)) {
                                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "signals");
                                        Set setKeySet3 = map.keySet();
                                        if (!AbstractC0361Ya.m19411zyhKqkFVOX(setKeySet3) || !setKeySet3.isEmpty()) {
                                            Iterator it3 = setKeySet3.iterator();
                                            while (it3.hasNext()) {
                                                if (!com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa((String) it3.next(), "auto_", false, 2, null)) {
                                                    Xb.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to unsupported or mixed keys = " + map + ". Each call must contain only one type of new flow signals (obj_* or dir_*)");
                                                }
                                            }
                                        }
                                        C2755fh c2755fh3 = C2755fh.a;
                                        SignalsConfig.PublisherConfig publisherConfig = this.d;
                                        this.a = null;
                                        this.b = 4;
                                        if (C2755fh.a(c2755fh3, map, publisherConfig, this) == objM18390jtfZsNJMlC) {
                                            return objM18390jtfZsNJMlC;
                                        }
                                    }
                                }
                            }
                            C2755fh c2755fh4 = C2755fh.a;
                            SignalsConfig.PublisherConfig publisherConfig2 = this.d;
                            this.a = null;
                            this.b = 3;
                            if (C2755fh.c(c2755fh4, map, publisherConfig2, this) == objM18390jtfZsNJMlC) {
                                return objM18390jtfZsNJMlC;
                            }
                        }
                    }
                }
                C2755fh c2755fh5 = C2755fh.a;
                SignalsConfig.PublisherConfig publisherConfig3 = this.d;
                this.a = null;
                this.b = 2;
            }
        } catch (Exception unused) {
            Xb.a((byte) 1, "PubSignals", "Publisher signals could not be saved due to an Internal Error.");
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
