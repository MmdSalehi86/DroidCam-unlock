package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.flv.ME.GTuSOo;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tfZsNJMlCixm implements S1 {
    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objM22722EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        InterfaceC0213Eh descriptor = getDescriptor();
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(descriptor);
        C0365Ye c0365Ye = new C0365Ye();
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objM22722EcrQTnpuWeUzy = m22722EcrQTnpuWeUzy(interfaceC1660CixmMo21333EcrQTnpuWeUzy);
        } else {
            Object objM22789ixm = null;
            while (true) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(getDescriptor());
                if (iMo17986DjtfZsNJMl == -1) {
                    if (objM22789ixm != null) {
                        N.m18267RSAaYb(objM22789ixm, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
                        objM22722EcrQTnpuWeUzy = objM22789ixm;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) c0365Ye.f18220hKqkFVOX)).toString());
                }
                if (iMo17986DjtfZsNJMl == 0) {
                    c0365Ye.f18220hKqkFVOX = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(getDescriptor(), iMo17986DjtfZsNJMl);
                } else {
                    if (iMo17986DjtfZsNJMl != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) c0365Ye.f18220hKqkFVOX;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb.append(str);
                        sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb.append(iMo17986DjtfZsNJMl);
                        throw new C0301Ph(sb.toString());
                    }
                    Object obj = c0365Ye.f18220hKqkFVOX;
                    if (obj == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    c0365Ye.f18220hKqkFVOX = obj;
                    objM22789ixm = InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660CixmMo21333EcrQTnpuWeUzy, getDescriptor(), iMo17986DjtfZsNJMl, AbstractC0192Cc.m17176zyhKqkFVOX(this, interfaceC1660CixmMo21333EcrQTnpuWeUzy, (String) obj), null, 8, null);
                }
            }
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(descriptor);
        return objM22722EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(obj, "value");
        InterfaceC0309Qh interfaceC0309QhM17175EcrQTnpuWeUzy = AbstractC0192Cc.m17175EcrQTnpuWeUzy(this, interfaceC2499zyhKqkFVOX, obj);
        InterfaceC0213Eh descriptor = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(descriptor);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17510jtfZsNJMlC(getDescriptor(), 0, interfaceC0309QhM17175EcrQTnpuWeUzy.getDescriptor().mo17156zyhKqkFVOX());
        InterfaceC0213Eh descriptor2 = getDescriptor();
        N.m18267RSAaYb(interfaceC0309QhM17175EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17500ixm(descriptor2, 1, interfaceC0309QhM17175EcrQTnpuWeUzy, obj);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(descriptor);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object m22722EcrQTnpuWeUzy(InterfaceC1660Cixm interfaceC1660Cixm) {
        return InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660Cixm, getDescriptor(), 1, AbstractC0192Cc.m17176zyhKqkFVOX(this, interfaceC1660Cixm, interfaceC1660Cixm.mo17341lCixm(getDescriptor(), 0)), null, 8, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public InterfaceC2287lCixm m22724ixm(InterfaceC1660Cixm interfaceC1660Cixm, String str) {
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        return interfaceC1660Cixm.mo17987zyhKqkFVOX().mo18038RSAaYb(mo17004oBRSAaY(), str);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract F1 mo17004oBRSAaY();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC0309Qh m22723RSAaYb(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, GTuSOo.MmbJr);
        N.m18278jtfZsNJMlC(obj, "value");
        return interfaceC2499zyhKqkFVOX.mo19997zyhKqkFVOX().mo18040oBRSAaY(mo17004oBRSAaY(), obj);
    }
}
