package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzu extends zzzw {
    public zzzu(zzbg zzbgVar, int[] iArr, int i, zzabq zzabqVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, zzdo zzdoVar) {
        super(zzbgVar, iArr, 0);
        zzgwm.m37560AaYbLdHgwGPDjtfZ(list);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ zzgwm m41388RSAaYb(zzaaz[] zzaazVarArr) {
        int i;
        int i2;
        long[][] jArr;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= 2) {
                break;
            }
            zzaaz zzaazVar = zzaazVarArr[i4];
            if (zzaazVar == null || zzaazVar.f26269EcrQTnpuWeUzy.length <= 1) {
                arrayList.add(null);
            } else {
                zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
                zzgwj zzgwjVar = new zzgwj();
                zzgwjVar.m37550qkFVOXoBRSAaY(new zzzs(0L, 0L));
                arrayList.add(zzgwjVar);
            }
            i4++;
        }
        long[][] jArr2 = new long[2][];
        for (int i5 = 0; i5 < 2; i5++) {
            zzaaz zzaazVar2 = zzaazVarArr[i5];
            if (zzaazVar2 == null) {
                jArr2[i5] = new long[0];
            } else {
                int[] iArr = zzaazVar2.f26269EcrQTnpuWeUzy;
                jArr2[i5] = new long[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    long j = zzaazVar2.f26270zyhKqkFVOX.m31014zyhKqkFVOX(iArr[i6]).f44836fZsNJMl;
                    long[] jArr3 = jArr2[i5];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i6] = j;
                }
                Arrays.sort(jArr2[i5]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr4 = new long[2];
        for (int i7 = 0; i7 < 2; i7++) {
            long[] jArr5 = jArr2[i7];
            jArr4[i7] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        m41389oBRSAaY(arrayList, jArr4);
        zzgxh zzgxhVarMo37620ixm = zzgyb.m37622EcrQTnpuWeUzy(zzgyg.m37628EcrQTnpuWeUzy()).m37621EcrQTnpuWeUzy(2).mo37620ixm();
        int i8 = 0;
        while (i8 < 2) {
            int length = jArr2[i8].length;
            if (length <= i) {
                i2 = i3;
                jArr = jArr2;
            } else {
                double[] dArr = new double[length];
                int i9 = i3;
                while (true) {
                    long[] jArr6 = jArr2[i8];
                    double dLog = 0.0d;
                    if (i9 >= jArr6.length) {
                        break;
                    }
                    int i10 = i3;
                    long[][] jArr7 = jArr2;
                    long j2 = jArr6[i9];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i9] = dLog;
                    i9++;
                    i3 = i10;
                    jArr2 = jArr7;
                }
                i2 = i3;
                jArr = jArr2;
                int i11 = length - 1;
                double d = dArr[i11] - dArr[i2];
                int i12 = i2;
                while (i12 < i11) {
                    double d2 = dArr[i12];
                    i12++;
                    zzgxhVarMo37620ixm.mo37456zyhKqkFVOX(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i12]) * 0.5d) - dArr[i2]) / d), Integer.valueOf(i8));
                    i = i;
                }
            }
            i8++;
            i3 = i2;
            jArr2 = jArr;
            i = i;
        }
        int i13 = i3;
        long[][] jArr8 = jArr2;
        zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(zzgxhVarMo37620ixm.mo37465zyhKqkFVOX());
        for (int i14 = i13; i14 < zzgwmVarM37560AaYbLdHgwGPDjtfZ.size(); i14++) {
            int iIntValue = ((Integer) zzgwmVarM37560AaYbLdHgwGPDjtfZ.get(i14)).intValue();
            int i15 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i15;
            jArr4[iIntValue] = jArr8[iIntValue][i15];
            m41389oBRSAaY(arrayList, jArr4);
        }
        for (int i16 = i13; i16 < 2; i16++) {
            if (arrayList.get(i16) != null) {
                long j3 = jArr4[i16];
                jArr4[i16] = j3 + j3;
            }
        }
        m41389oBRSAaY(arrayList, jArr4);
        zzgwj zzgwjVar2 = new zzgwj();
        while (i13 < arrayList.size()) {
            zzgwj zzgwjVar3 = (zzgwj) arrayList.get(i13);
            zzgwjVar2.m37550qkFVOXoBRSAaY(zzgwjVar3 == null ? zzgwm.m37552EcrQTnpuWeU() : zzgwjVar3.m37547fZsNJMl());
            i13++;
        }
        return zzgwjVar2.m37547fZsNJMl();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m41389oBRSAaY(List list, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzgwj zzgwjVar = (zzgwj) list.get(i2);
            if (zzgwjVar != null) {
                zzgwjVar.m37550qkFVOXoBRSAaY(new zzzs(j, jArr[i2]));
            }
        }
    }
}
