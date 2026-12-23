package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzan extends zzai implements zzak {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final List f46126VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final List f46127RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzg f46128LdHgwGPDjtfZsNJM;

    public zzan(zzan zzanVar) {
        super(zzanVar.f46123hKqkFVOX);
        ArrayList arrayList = new ArrayList(zzanVar.f46126VOXoBRSAa.size());
        this.f46126VOXoBRSAa = arrayList;
        arrayList.addAll(zzanVar.f46126VOXoBRSAa);
        ArrayList arrayList2 = new ArrayList(zzanVar.f46127RSAaY.size());
        this.f46127RSAaY = arrayList2;
        arrayList2.addAll(zzanVar.f46127RSAaY);
        this.f46128LdHgwGPDjtfZsNJM = zzanVar.f46128LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        zzg zzgVarM42490ixm = this.f46128LdHgwGPDjtfZsNJM.m42490ixm();
        int i = 0;
        while (true) {
            List list2 = this.f46126VOXoBRSAa;
            if (i >= list2.size()) {
                break;
            }
            if (i < list.size()) {
                zzgVarM42490ixm.m42493jtfZsNJMlC((String) list2.get(i), zzgVar.m42492zyhKqkFVOX((zzao) list.get(i)));
            } else {
                zzgVarM42490ixm.m42493jtfZsNJMlC((String) list2.get(i), zzao.f46136zyhKqkFVOX);
            }
            i++;
        }
        for (zzao zzaoVar : this.f46127RSAaY) {
            zzao zzaoVarM42492zyhKqkFVOX = zzgVarM42490ixm.m42492zyhKqkFVOX(zzaoVar);
            if (zzaoVarM42492zyhKqkFVOX instanceof zzap) {
                zzaoVarM42492zyhKqkFVOX = zzgVarM42490ixm.m42492zyhKqkFVOX(zzaoVar);
            }
            if (zzaoVarM42492zyhKqkFVOX instanceof zzag) {
                return ((zzag) zzaoVarM42492zyhKqkFVOX).m42288zyhKqkFVOX();
            }
        }
        return zzao.f46136zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final zzao mo42286zyhKqkFVOX() {
        return new zzan(this);
    }

    public zzan(String str, List list, List list2, zzg zzgVar) {
        super(str);
        this.f46126VOXoBRSAa = new ArrayList();
        this.f46128LdHgwGPDjtfZsNJM = zzgVar;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f46126VOXoBRSAa.add(((zzao) it.next()).zzc());
            }
        }
        this.f46127RSAaY = new ArrayList(list2);
    }
}
