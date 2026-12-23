package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class zaap extends zaav {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zaaw f25381VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ArrayList f25382EcrQTnpuWeUz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaap(zaaw zaawVar, ArrayList arrayList) {
        super(zaawVar, null);
        this.f25381VOXoBRSAa = zaawVar;
        this.f25382EcrQTnpuWeUz = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.zaav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28160zyhKqkFVOX() {
        zaaw zaawVar = this.f25381VOXoBRSAa;
        zaawVar.f25401zyhKqkFVOX.f25455OXoBRSAa.f25425EcrQTnpuWeU = zaaw.m28174AaYbLdHgwGPDjtfZ(zaawVar);
        ArrayList arrayList = this.f25382EcrQTnpuWeUz;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Api.Client client = (Api.Client) arrayList.get(i);
            zaaw zaawVar2 = this.f25381VOXoBRSAa;
            client.mo27893RSAaYb(zaawVar2.f25396RSAaYbLdHgwGP, zaawVar2.f25401zyhKqkFVOX.f25455OXoBRSAa.f25425EcrQTnpuWeU);
        }
    }
}
