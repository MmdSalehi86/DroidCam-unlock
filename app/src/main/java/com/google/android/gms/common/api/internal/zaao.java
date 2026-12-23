package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zaao extends zaav {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zaaw f25379VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f25380EcrQTnpuWeUz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaao(zaaw zaawVar, Map map) {
        super(zaawVar, null);
        this.f25379VOXoBRSAa = zaawVar;
        this.f25380EcrQTnpuWeUz = map;
    }

    @Override // com.google.android.gms.common.api.internal.zaav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28160zyhKqkFVOX() {
        com.google.android.gms.common.internal.zal zalVar = new com.google.android.gms.common.internal.zal(this.f25379VOXoBRSAa.f25390RSAaYb);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Api.Client client : this.f25380EcrQTnpuWeUz.keySet()) {
            if (!client.mo27892DjtfZs() || ((zaal) this.f25380EcrQTnpuWeUz.get(client)).f25374ixm) {
                arrayList2.add(client);
            } else {
                arrayList.add(client);
            }
        }
        int i = 0;
        int iM28609EcrQTnpuWeUzy = -1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                iM28609EcrQTnpuWeUzy = zalVar.m28609EcrQTnpuWeUzy(this.f25379VOXoBRSAa.f25399ixm, (Api.Client) arrayList.get(i));
                i++;
                if (iM28609EcrQTnpuWeUzy != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i < size2) {
                iM28609EcrQTnpuWeUzy = zalVar.m28609EcrQTnpuWeUzy(this.f25379VOXoBRSAa.f25399ixm, (Api.Client) arrayList2.get(i));
                i++;
                if (iM28609EcrQTnpuWeUzy == 0) {
                    break;
                }
            }
        }
        if (iM28609EcrQTnpuWeUzy != 0) {
            ConnectionResult connectionResult = new ConnectionResult(iM28609EcrQTnpuWeUzy, null);
            zaaw zaawVar = this.f25379VOXoBRSAa;
            zaawVar.f25401zyhKqkFVOX.m28210DjtfZs(new zaam(this, zaawVar, connectionResult));
            return;
        }
        zaaw zaawVar2 = this.f25379VOXoBRSAa;
        if (zaawVar2.f25397qkFVOXoB && zaawVar2.f25402YbLdHgwGPDjtfZsN != null) {
            zaawVar2.f25402YbLdHgwGPDjtfZsN.mo45674lCixm();
        }
        for (Api.Client client2 : this.f25380EcrQTnpuWeUz.keySet()) {
            BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks = (BaseGmsClient.ConnectionProgressReportCallbacks) this.f25380EcrQTnpuWeUz.get(client2);
            if (!client2.mo27892DjtfZs() || zalVar.m28609EcrQTnpuWeUzy(this.f25379VOXoBRSAa.f25399ixm, client2) == 0) {
                client2.mo27900puWeUzyhK(connectionProgressReportCallbacks);
            } else {
                zaaw zaawVar3 = this.f25379VOXoBRSAa;
                zaawVar3.f25401zyhKqkFVOX.m28210DjtfZs(new zaan(this, zaawVar3, connectionProgressReportCallbacks));
            }
        }
    }
}
