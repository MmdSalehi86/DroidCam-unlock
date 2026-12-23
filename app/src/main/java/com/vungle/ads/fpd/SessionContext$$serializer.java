package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/vungle/ads/fpd/SessionContext.$serializer", "Lcom/dev47apps/obsdroidcam/ⲕF㯷V㭅ç㥙OḮÕᖀØᆬXㅒÞᎷö㾂ÒⰉä㩯o㸴BᴽíⶎüჍÎᗲÔᇸýⲳRភS;", "Lcom/vungle/ads/fpd/SessionContext;", "", "Lcom/dev47apps/obsdroidcam/S1;", "childSerializers", "()[Lcom/dev47apps/obsdroidcam/S1;", "Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;", "decoder", "deserialize", "(Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;)Lcom/vungle/ads/fpd/SessionContext;", "Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;", "encoder", "value", "Lcom/dev47apps/obsdroidcam/Ho;", "serialize", "(Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;Lcom/vungle/ads/fpd/SessionContext;)V", "Lcom/dev47apps/obsdroidcam/Eh;", "getDescriptor", "()Lcom/dev47apps/obsdroidcam/Eh;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class SessionContext$$serializer implements FVOXoBRS {
    public static final SessionContext$$serializer INSTANCE;
    public static final /* synthetic */ InterfaceC0213Eh descriptor;

    static {
        SessionContext$$serializer sessionContext$$serializer = new SessionContext$$serializer();
        INSTANCE = sessionContext$$serializer;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.fpd.SessionContext", sessionContext$$serializer, 1);
        c1337vc.m21650DjtfZs("level_percentile", true);
        descriptor = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] childSerializers() {
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(bLdHgwGPDjt.f21673zyhKqkFVOX)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public SessionContext deserialize(puWeUzyh decoder) {
        Object objMo17346RSAaY;
        N.m18278jtfZsNJMlC(decoder, "decoder");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = decoder.mo21333EcrQTnpuWeUzy(descriptor2);
        int i = 1;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 0, bLdHgwGPDjt.f21673zyhKqkFVOX, null);
        } else {
            boolean z = true;
            int i2 = 0;
            objMo17346RSAaY = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(descriptor2);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else {
                    if (iMo17986DjtfZsNJMl != 0) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 0, bLdHgwGPDjt.f21673zyhKqkFVOX, objMo17346RSAaY);
                    i2 = 1;
                }
            }
            i = i2;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(descriptor2);
        return new SessionContext(i, (Float) objMo17346RSAaY, null);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return descriptor;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX encoder, SessionContext value) {
        N.m18278jtfZsNJMlC(encoder, "encoder");
        N.m18278jtfZsNJMlC(value, "value");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = encoder.mo21535EcrQTnpuWeUzy(descriptor2);
        SessionContext.write$Self(value, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, descriptor2);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(descriptor2);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
