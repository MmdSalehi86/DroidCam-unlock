package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new zao();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f25996VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final HashMap f25997EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25998hKqkFVOX;

    public zan(int i, ArrayList arrayList, String str) {
        this.f25998hKqkFVOX = i;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = (zal) arrayList.get(i2);
            String str2 = zalVar.f25991EcrQTnpuWeUz;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) Preconditions.m28484qkFVOXoB(zalVar.f25990VOXoBRSAa)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.f25990VOXoBRSAa.get(i3);
                map2.put(zamVar.f25994EcrQTnpuWeUz, zamVar.f25993VOXoBRSAa);
            }
            map.put(str2, map2);
        }
        this.f25997EcrQTnpuWeUz = map;
        this.f25996VOXoBRSAa = (String) Preconditions.m28484qkFVOXoB(str);
        m28705oBRSAaYb();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f25997EcrQTnpuWeUz.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.f25997EcrQTnpuWeUz.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f25998hKqkFVOX);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f25997EcrQTnpuWeUz.keySet()) {
            arrayList.add(new zal(str, (Map) this.f25997EcrQTnpuWeUz.get(str)));
        }
        SafeParcelWriter.m28582hKqkFVOX(parcel, 2, arrayList, false);
        SafeParcelWriter.m28562lCixm(parcel, 3, this.f25996VOXoBRSAa, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final String m28703x30d4d93a() {
        return this.f25996VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final Map m28704AaYbLdH(String str) {
        return (Map) this.f25997EcrQTnpuWeUz.get(str);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m28705oBRSAaYb() {
        Iterator it = this.f25997EcrQTnpuWeUz.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f25997EcrQTnpuWeUz.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).m28694HgwGPDjtf(this);
            }
        }
    }
}
