package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/vungle/ads/fpd/Demographic.$serializer", "Lcom/dev47apps/obsdroidcam/ⲕF㯷V㭅ç㥙OḮÕᖀØᆬXㅒÞᎷö㾂ÒⰉä㩯o㸴BᴽíⶎüჍÎᗲÔᇸýⲳRភS;", "Lcom/vungle/ads/fpd/Demographic;", "", "Lcom/dev47apps/obsdroidcam/S1;", "childSerializers", "()[Lcom/dev47apps/obsdroidcam/S1;", "Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;", "decoder", "deserialize", "(Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;)Lcom/vungle/ads/fpd/Demographic;", "Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;", "encoder", "value", "Lcom/dev47apps/obsdroidcam/Ho;", "serialize", "(Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;Lcom/vungle/ads/fpd/Demographic;)V", "Lcom/dev47apps/obsdroidcam/Eh;", "getDescriptor", "()Lcom/dev47apps/obsdroidcam/Eh;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class Demographic$$serializer implements FVOXoBRS {
    public static final Demographic$$serializer INSTANCE;
    public static final /* synthetic */ InterfaceC0213Eh descriptor;

    static {
        Demographic$$serializer demographic$$serializer = new Demographic$$serializer();
        INSTANCE = demographic$$serializer;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.fpd.Demographic", demographic$$serializer, 2);
        c1337vc.m21650DjtfZs("age_range", true);
        c1337vc.m21650DjtfZs("gender", true);
        descriptor = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] childSerializers() {
        C1496z c1496z = C1496z.f20386zyhKqkFVOX;
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(c1496z), vIEcrQTnpu.m22610DjtfZsNJMl(c1496z)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public Demographic deserialize(puWeUzyh decoder) {
        Object objMo17346RSAaY;
        int i;
        Object objMo17346RSAaY2;
        N.m18278jtfZsNJMlC(decoder, "decoder");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = decoder.mo21333EcrQTnpuWeUzy(descriptor2);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            C1496z c1496z = C1496z.f20386zyhKqkFVOX;
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 0, c1496z, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 1, c1496z, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            objMo17346RSAaY = null;
            Object objMo17346RSAaY3 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(descriptor2);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 0, C1496z.f20386zyhKqkFVOX, objMo17346RSAaY3);
                    i2 |= 1;
                } else {
                    if (iMo17986DjtfZsNJMl != 1) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 1, C1496z.f20386zyhKqkFVOX, objMo17346RSAaY);
                    i2 |= 2;
                }
            }
            i = i2;
            objMo17346RSAaY2 = objMo17346RSAaY3;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(descriptor2);
        return new Demographic(i, (Integer) objMo17346RSAaY2, (Integer) objMo17346RSAaY, null);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return descriptor;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX encoder, Demographic value) {
        N.m18278jtfZsNJMlC(encoder, "encoder");
        N.m18278jtfZsNJMlC(value, "value");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = encoder.mo21535EcrQTnpuWeUzy(descriptor2);
        Demographic.write$Self(value, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, descriptor2);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(descriptor2);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
