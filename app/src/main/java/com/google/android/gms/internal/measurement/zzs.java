package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzs extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f46913VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f46914RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzt f46915LdHgwGPDjtfZsNJM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzt zztVar, boolean z, boolean z2) {
        super("log");
        Objects.requireNonNull(zztVar);
        this.f46915LdHgwGPDjtfZsNJM = zztVar;
        this.f46913VOXoBRSAa = z;
        this.f46914RSAaY = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[LOOP:0: B:23:0x0085->B:25:0x008f, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        int i;
        int i2;
        String strZzc;
        ArrayList arrayList;
        zzh.m42589EcrQTnpuWeUzy("log", 1, list);
        if (list.size() == 1) {
            zzt zztVar = this.f46915LdHgwGPDjtfZsNJM;
            zztVar.m43900oBRSAaY().mo43883zyhKqkFVOX(3, zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc(), Collections.EMPTY_LIST, this.f46913VOXoBRSAa, this.f46914RSAaY);
            return zzao.f46136zyhKqkFVOX;
        }
        int iM42599qkFVOXoBRSAaY = zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue());
        if (iM42599qkFVOXoBRSAaY != 2) {
            i = 3;
            if (iM42599qkFVOXoBRSAaY == 3) {
                i2 = 1;
            } else if (iM42599qkFVOXoBRSAaY == 5) {
                i2 = 5;
            } else if (iM42599qkFVOXoBRSAaY == 6) {
                i2 = 2;
            }
            strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).zzc();
            if (list.size() == 2) {
                zzt zztVar2 = this.f46915LdHgwGPDjtfZsNJM;
                zztVar2.m43900oBRSAaY().mo43883zyhKqkFVOX(i2, strZzc, Collections.EMPTY_LIST, this.f46913VOXoBRSAa, this.f46914RSAaY);
                return zzao.f46136zyhKqkFVOX;
            }
            arrayList = new ArrayList();
            for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
                arrayList.add(zzgVar.m42492zyhKqkFVOX((zzao) list.get(i3)).zzc());
            }
            this.f46915LdHgwGPDjtfZsNJM.m43900oBRSAaY().mo43883zyhKqkFVOX(i2, strZzc, arrayList, this.f46913VOXoBRSAa, this.f46914RSAaY);
            return zzao.f46136zyhKqkFVOX;
        }
        i = 4;
        i2 = i;
        strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).zzc();
        if (list.size() == 2) {
            zzt zztVar3 = this.f46915LdHgwGPDjtfZsNJM;
            zztVar3.m43900oBRSAaY().mo43883zyhKqkFVOX(i2, strZzc, Collections.EMPTY_LIST, this.f46913VOXoBRSAa, this.f46914RSAaY);
            return zzao.f46136zyhKqkFVOX;
        }
        arrayList = new ArrayList();
        while (i3 < Math.min(list.size(), 5)) {
            arrayList.add(zzgVar.m42492zyhKqkFVOX((zzao) list.get(i3)).zzc());
        }
        this.f46915LdHgwGPDjtfZsNJM.m43900oBRSAaY().mo43883zyhKqkFVOX(i2, strZzc, arrayList, this.f46913VOXoBRSAa, this.f46914RSAaY);
        return zzao.f46136zyhKqkFVOX;
    }
}
