package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.X2;
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/vungle/ads/fpd/FirstPartyData.$serializer", "Lcom/dev47apps/obsdroidcam/ⲕF㯷V㭅ç㥙OḮÕᖀØᆬXㅒÞᎷö㾂ÒⰉä㩯o㸴BᴽíⶎüჍÎᗲÔᇸýⲳRភS;", "Lcom/vungle/ads/fpd/FirstPartyData;", "", "Lcom/dev47apps/obsdroidcam/S1;", "childSerializers", "()[Lcom/dev47apps/obsdroidcam/S1;", "Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;", "decoder", "deserialize", "(Lcom/dev47apps/obsdroidcam/ᏟÌ㯩pᥱuẻW㸲õ㣥eᑵU㘹ÈᲧÉᖁÚᙋz㒪û㣝y㾊Å㓒ÃばÄ㖢ï㠽Ýᙍh;)Lcom/vungle/ads/fpd/FirstPartyData;", "Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;", "encoder", "value", "Lcom/dev47apps/obsdroidcam/Ho;", "serialize", "(Lcom/dev47apps/obsdroidcam/㷢ÉᒡÚᨵz㰚ûᅁy㭍Å㝸ÃⳣÄẳï㥍ÝㇾhᶏôဦKᚭÏ㶝Â㹶q㚤Í㺡k㰥FᝃV㶔ç㓆OጘÕⰡØဒXᑕÞቷö;Lcom/vungle/ads/fpd/FirstPartyData;)V", "Lcom/dev47apps/obsdroidcam/Eh;", "getDescriptor", "()Lcom/dev47apps/obsdroidcam/Eh;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class FirstPartyData$$serializer implements FVOXoBRS {
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ InterfaceC0213Eh descriptor;

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 6);
        c1337vc.m21650DjtfZs("model_version", true);
        c1337vc.m21650DjtfZs("session_context", true);
        c1337vc.m21650DjtfZs("demographic", true);
        c1337vc.m21650DjtfZs("location", true);
        c1337vc.m21650DjtfZs("revenue", true);
        c1337vc.m21650DjtfZs("custom_data", true);
        descriptor = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{ak, vIEcrQTnpu.m22610DjtfZsNJMl(SessionContext$$serializer.INSTANCE), vIEcrQTnpu.m22610DjtfZsNJMl(Demographic$$serializer.INSTANCE), vIEcrQTnpu.m22610DjtfZsNJMl(Location$$serializer.INSTANCE), vIEcrQTnpu.m22610DjtfZsNJMl(Revenue$$serializer.INSTANCE), vIEcrQTnpu.m22610DjtfZsNJMl(new X2(ak, ak))};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public FirstPartyData deserialize(puWeUzyh decoder) {
        int i;
        String str;
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        Object objMo17346RSAaY5;
        N.m18278jtfZsNJMlC(decoder, "decoder");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = decoder.mo21333EcrQTnpuWeUzy(descriptor2);
        boolean z = true;
        String strMo17341lCixm = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            String strMo17341lCixm2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(descriptor2, 0);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 1, SessionContext$$serializer.INSTANCE, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 2, Demographic$$serializer.INSTANCE, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 3, Location$$serializer.INSTANCE, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 4, Revenue$$serializer.INSTANCE, null);
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 5, new X2(ak, ak), null);
            str = strMo17341lCixm2;
            i = 63;
        } else {
            boolean z2 = true;
            int i2 = 0;
            Object objMo17346RSAaY6 = null;
            Object objMo17346RSAaY7 = null;
            Object objMo17346RSAaY8 = null;
            Object objMo17346RSAaY9 = null;
            Object objMo17346RSAaY10 = null;
            while (z2) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(descriptor2);
                switch (iMo17986DjtfZsNJMl) {
                    case -1:
                        z2 = false;
                        z = z;
                        break;
                    case 0:
                        strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(descriptor2, 0);
                        i2 |= 1;
                        z = z;
                        break;
                    case 1:
                        objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 1, SessionContext$$serializer.INSTANCE, objMo17346RSAaY6);
                        i2 |= 2;
                        z = true;
                        break;
                    case 2:
                        objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 2, Demographic$$serializer.INSTANCE, objMo17346RSAaY7);
                        i2 |= 4;
                        z = true;
                        break;
                    case 3:
                        objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 3, Location$$serializer.INSTANCE, objMo17346RSAaY8);
                        i2 |= 8;
                        z = true;
                        break;
                    case 4:
                        objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 4, Revenue$$serializer.INSTANCE, objMo17346RSAaY9);
                        i2 |= 16;
                        z = true;
                        break;
                    case 5:
                        Ak ak2 = Ak.f16505zyhKqkFVOX;
                        objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(descriptor2, 5, new X2(ak2, ak2), objMo17346RSAaY10);
                        i2 |= 32;
                        z = true;
                        break;
                    default:
                        throw new Jo(iMo17986DjtfZsNJMl);
                }
            }
            i = i2;
            str = strMo17341lCixm;
            objMo17346RSAaY = objMo17346RSAaY6;
            objMo17346RSAaY2 = objMo17346RSAaY7;
            objMo17346RSAaY3 = objMo17346RSAaY8;
            objMo17346RSAaY4 = objMo17346RSAaY9;
            objMo17346RSAaY5 = objMo17346RSAaY10;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(descriptor2);
        return new FirstPartyData(i, str, (SessionContext) objMo17346RSAaY, (Demographic) objMo17346RSAaY2, (Location) objMo17346RSAaY3, (Revenue) objMo17346RSAaY4, (Map) objMo17346RSAaY5, null);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return descriptor;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX encoder, FirstPartyData value) {
        N.m18278jtfZsNJMlC(encoder, "encoder");
        N.m18278jtfZsNJMlC(value, "value");
        InterfaceC0213Eh descriptor2 = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = encoder.mo21535EcrQTnpuWeUzy(descriptor2);
        FirstPartyData.write$Self(value, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, descriptor2);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(descriptor2);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
