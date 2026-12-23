package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzabe extends zzabh {
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public abstract Pair mo28939YbLdHgwGPDjtfZsN(zzabd zzabdVar, int[][][] iArr, int[] iArr2, zzxk zzxkVar, zzbf zzbfVar);

    @Override // com.google.android.gms.internal.ads.zzabh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo28956jtfZsNJMlC(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzabh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzabi mo28957qkFVOXoBRSAaY(zznc[] zzncVarArr, zzzn zzznVar, zzxk zzxkVar, zzbf zzbfVar) {
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbg[][] zzbgVarArr = new zzbg[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i = 0; i < 3; i++) {
            int i2 = zzznVar.f45290zyhKqkFVOX;
            zzbgVarArr[i] = new zzbg[i2];
            iArr3[i] = new int[i2][];
        }
        int i3 = 2;
        int[] iArr4 = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            iArr4[i4] = zzncVarArr[i4].mo40115DjtfZsNJMl();
        }
        int i5 = 0;
        while (i5 < zzznVar.f45290zyhKqkFVOX) {
            zzbg zzbgVarM41386zyhKqkFVOX = zzznVar.m41386zyhKqkFVOX(i5);
            int i6 = zzbgVarM41386zyhKqkFVOX.f29291ixm;
            int i7 = i3;
            int i8 = 0;
            int i9 = 0;
            boolean z = true;
            while (i8 < i3) {
                zznc zzncVar = zzncVarArr[i8];
                int iMax = 0;
                for (int i10 = 0; i10 < zzbgVarM41386zyhKqkFVOX.f29292zyhKqkFVOX; i10++) {
                    iMax = Math.max(iMax, zzncVar.mo40467ZsNJMlCixm(zzbgVarM41386zyhKqkFVOX.m31014zyhKqkFVOX(i10)) & 7);
                }
                boolean z2 = iArr2[i8] == 0;
                if (iMax > i9) {
                    z = z2;
                    i7 = i8;
                    i9 = iMax;
                } else if (iMax == i9 && i6 == 5 && !z && z2) {
                    i7 = i8;
                    i9 = iMax;
                    z = true;
                }
                i8++;
                i3 = 2;
            }
            if (i7 == i3) {
                iArr = new int[zzbgVarM41386zyhKqkFVOX.f29292zyhKqkFVOX];
            } else {
                zznc zzncVar2 = zzncVarArr[i7];
                int i11 = zzbgVarM41386zyhKqkFVOX.f29292zyhKqkFVOX;
                int[] iArr5 = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr5[i12] = zzncVar2.mo40467ZsNJMlCixm(zzbgVarM41386zyhKqkFVOX.m31014zyhKqkFVOX(i12));
                }
                iArr = iArr5;
            }
            int i13 = iArr2[i7];
            zzbgVarArr[i7][i13] = zzbgVarM41386zyhKqkFVOX;
            iArr3[i7][i13] = iArr;
            iArr2[i7] = i13 + 1;
            i5++;
            i3 = 2;
        }
        zzzn[] zzznVarArr = new zzzn[i3];
        String[] strArr = new String[i3];
        int[] iArr6 = new int[i3];
        int i14 = 0;
        while (i14 < i3) {
            int i15 = iArr2[i14];
            zzznVarArr[i14] = new zzzn((zzbg[]) zzfl.m35681VOXoBRSAa(zzbgVarArr[i14], i15));
            iArr3[i14] = (int[][]) zzfl.m35681VOXoBRSAa(iArr3[i14], i15);
            strArr[i14] = zzncVarArr[i14].mo29115xb13f1487();
            iArr6[i14] = zzncVarArr[i14].mo40123zyhKqkFVOX();
            i14++;
            i3 = 2;
        }
        int i16 = i3;
        zzabd zzabdVar = new zzabd(strArr, iArr6, zzznVarArr, iArr4, iArr3, new zzzn((zzbg[]) zzfl.m35681VOXoBRSAa(zzbgVarArr[i16], iArr2[i16])));
        Pair pairMo28939YbLdHgwGPDjtfZsN = mo28939YbLdHgwGPDjtfZsN(zzabdVar, iArr3, iArr4, zzxkVar, zzbfVar);
        zzabf[] zzabfVarArr = (zzabf[]) pairMo28939YbLdHgwGPDjtfZsN.second;
        int length = zzabfVarArr.length;
        List[] listArr = new List[length];
        for (int i17 = 0; i17 < zzabfVarArr.length; i17++) {
            zzabf zzabfVar = zzabfVarArr[i17];
            listArr[i17] = zzabfVar != null ? zzgwm.m37563zyhKqkFVOX(zzabfVar) : zzgwm.m37552EcrQTnpuWeU();
        }
        zzgwj zzgwjVar = new zzgwj();
        for (int i18 = 0; i18 < 2; i18++) {
            zzzn zzznVarM28951EcrQTnpuWeUzy = zzabdVar.m28951EcrQTnpuWeUzy(i18);
            int i19 = 0;
            while (i19 < zzznVarM28951EcrQTnpuWeUzy.f45290zyhKqkFVOX) {
                zzbg zzbgVarM41386zyhKqkFVOX2 = zzznVarM28951EcrQTnpuWeUzy.m41386zyhKqkFVOX(i19);
                boolean z3 = zzabdVar.m28952RSAaYb(i18, i19, false) != 0;
                int i20 = zzbgVarM41386zyhKqkFVOX2.f29292zyhKqkFVOX;
                int[] iArr7 = new int[i20];
                boolean[] zArr = new boolean[i20];
                for (int i21 = 0; i21 < i20; i21++) {
                    iArr7[i21] = zzabdVar.m28953ixm(i18, i19, i21) & 7;
                    int i22 = 0;
                    boolean z4 = false;
                    while (i22 < length) {
                        List list = listArr[i22];
                        int i23 = length;
                        List[] listArr2 = listArr;
                        int i24 = 0;
                        while (i24 < list.size()) {
                            zzabf zzabfVar2 = (zzabf) list.get(i24);
                            int i25 = i24;
                            if (zzabfVar2.mo28950zyhKqkFVOX().equals(zzbgVarM41386zyhKqkFVOX2) && zzabfVar2.mo28946fZsNJMlCixm(i21) != -1) {
                                z4 = true;
                                break;
                            }
                            i24 = i25 + 1;
                        }
                        i22++;
                        length = i23;
                        listArr = listArr2;
                    }
                    zArr[i21] = z4;
                }
                zzgwjVar.m37550qkFVOXoBRSAaY(new zzbm(zzbgVarM41386zyhKqkFVOX2, z3, iArr7, zArr));
                i19++;
                length = length;
            }
        }
        zzzn zzznVarM28955oBRSAaY = zzabdVar.m28955oBRSAaY();
        for (int i26 = 0; i26 < zzznVarM28955oBRSAaY.f45290zyhKqkFVOX; i26++) {
            zzbg zzbgVarM41386zyhKqkFVOX3 = zzznVarM28955oBRSAaY.m41386zyhKqkFVOX(i26);
            int i27 = zzbgVarM41386zyhKqkFVOX3.f29292zyhKqkFVOX;
            int[] iArr8 = new int[i27];
            Arrays.fill(iArr8, 0);
            zzgwjVar.m37550qkFVOXoBRSAaY(new zzbm(zzbgVarM41386zyhKqkFVOX3, false, iArr8, new boolean[i27]));
        }
        return new zzabi((zznd[]) pairMo28939YbLdHgwGPDjtfZsN.first, (zzaba[]) pairMo28939YbLdHgwGPDjtfZsN.second, new zzbn(zzgwjVar.m37547fZsNJMl()), zzabdVar);
    }
}
