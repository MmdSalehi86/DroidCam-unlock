package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzanb extends zzamz {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f27574EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f27575RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zzana f27576zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public zzhb f27577OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public zzhd f27578zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final long mo29742EcrQTnpuWeUzy(zzet zzetVar) {
        if ((zzetVar.m35148EcrQTnpuWeU()[0] & 1) == 1) {
            return -1L;
        }
        zzana zzanaVar = this.f27576zyhKq;
        zzanaVar.getClass();
        byte b = zzetVar.m35148EcrQTnpuWeU()[0];
        zzhd zzhdVar = zzanaVar.f27573zyhKqkFVOX;
        zzhc[] zzhcVarArr = zzanaVar.f27571RSAaYb;
        int i = zzhcVarArr[(b >> 1) & (255 >>> (8 - zzhe.m37903zyhKqkFVOX(zzhcVarArr.length + (-1))))].f42079zyhKqkFVOX ? zzhdVar.f42107jtfZsNJMlC : zzhdVar.f42109oBRSAaY;
        int i2 = this.f27574EcrQTnpuWeU ? (this.f27575RSAaYbLdHgwGP + i) / 4 : 0;
        if (zzetVar.m35165Cixm() < zzetVar.m35183jtfZsNJMlC() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35183jtfZsNJMlC() + 4);
            zzetVar.m35149VOXoBRSAa(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzetVar.m35153zyhKqkFVO(zzetVar.m35183jtfZsNJMlC() + 4);
        }
        long j = i2;
        byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
        bArrM35148EcrQTnpuWeU[zzetVar.m35183jtfZsNJMlC() - 4] = (byte) (j & 255);
        bArrM35148EcrQTnpuWeU[zzetVar.m35183jtfZsNJMlC() - 3] = (byte) ((j >>> 8) & 255);
        bArrM35148EcrQTnpuWeU[zzetVar.m35183jtfZsNJMlC() - 2] = (byte) ((j >>> 16) & 255);
        bArrM35148EcrQTnpuWeU[zzetVar.m35183jtfZsNJMlC() - 1] = (byte) ((j >>> 24) & 255);
        this.f27574EcrQTnpuWeU = true;
        this.f27575RSAaYbLdHgwGP = i;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo29758lCixm(long j) {
        super.mo29758lCixm(j);
        this.f27574EcrQTnpuWeU = j != 0;
        zzhd zzhdVar = this.f27578zyhKqkFVOX;
        this.f27575RSAaYbLdHgwGP = zzhdVar != null ? zzhdVar.f42109oBRSAaY : 0;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x03ec  */
    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo29743ixm(zzet zzetVar, long j, zzamx zzamxVar) throws zzat {
        zzana zzanaVar;
        int i;
        int iM37696EcrQTnpuWeUzy;
        int i2;
        int[] iArr;
        if (this.f27576zyhKq != null) {
            zzamxVar.f27528zyhKqkFVOX.getClass();
            return false;
        }
        zzhd zzhdVar = this.f27578zyhKqkFVOX;
        int i3 = 1;
        if (zzhdVar != null) {
            int i4 = 4;
            zzhb zzhbVar = this.f27577OXoBRSAaYbL;
            if (zzhbVar == null) {
                this.f27577OXoBRSAaYbL = zzhe.m37901EcrQTnpuWeUzy(zzetVar, true, true);
            } else {
                byte[] bArr = new byte[zzetVar.m35183jtfZsNJMlC()];
                System.arraycopy(zzetVar.m35148EcrQTnpuWeU(), 0, bArr, 0, zzetVar.m35183jtfZsNJMlC());
                int i5 = zzhdVar.f42106zyhKqkFVOX;
                int i6 = 5;
                zzhe.m37902ixm(5, zzetVar, false);
                int iM35147zyhKq = zzetVar.m35147zyhKq() + 1;
                zzha zzhaVar = new zzha(zzetVar.m35148EcrQTnpuWeU());
                zzhaVar.m37698ixm(zzetVar.m35140lCixm() * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    if (i7 >= iM35147zyhKq) {
                        int i10 = i3;
                        int i11 = 6;
                        int iM37696EcrQTnpuWeUzy2 = zzhaVar.m37696EcrQTnpuWeUzy(6) + i10;
                        for (int i12 = 0; i12 < iM37696EcrQTnpuWeUzy2; i12++) {
                            if (zzhaVar.m37696EcrQTnpuWeUzy(16) != 0) {
                                throw zzat.m30124EcrQTnpuWeUzy("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int iM37696EcrQTnpuWeUzy3 = zzhaVar.m37696EcrQTnpuWeUzy(6) + i10;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 >= iM37696EcrQTnpuWeUzy3) {
                                int i15 = 1;
                                int iM37696EcrQTnpuWeUzy4 = zzhaVar.m37696EcrQTnpuWeUzy(i11) + 1;
                                int i16 = 0;
                                while (i16 < iM37696EcrQTnpuWeUzy4) {
                                    if (zzhaVar.m37696EcrQTnpuWeUzy(16) > 2) {
                                        throw zzat.m30124EcrQTnpuWeUzy("residueType greater than 2 is not decodable", null);
                                    }
                                    zzhaVar.m37698ixm(24);
                                    zzhaVar.m37698ixm(24);
                                    zzhaVar.m37698ixm(24);
                                    int iM37696EcrQTnpuWeUzy5 = zzhaVar.m37696EcrQTnpuWeUzy(i11) + i15;
                                    int i17 = 8;
                                    zzhaVar.m37698ixm(8);
                                    int[] iArr2 = new int[iM37696EcrQTnpuWeUzy5];
                                    for (int i18 = 0; i18 < iM37696EcrQTnpuWeUzy5; i18++) {
                                        iArr2[i18] = ((zzhaVar.m37699zyhKqkFVOX() ? zzhaVar.m37696EcrQTnpuWeUzy(5) : 0) * 8) + zzhaVar.m37696EcrQTnpuWeUzy(3);
                                    }
                                    int i19 = 0;
                                    while (i19 < iM37696EcrQTnpuWeUzy5) {
                                        int i20 = 0;
                                        while (i20 < i17) {
                                            if ((iArr2[i19] & (1 << i20)) != 0) {
                                                zzhaVar.m37698ixm(i17);
                                            }
                                            i20++;
                                            i17 = 8;
                                        }
                                        i19++;
                                        i17 = 8;
                                    }
                                    i16++;
                                    i11 = 6;
                                    i15 = 1;
                                }
                                int iM37696EcrQTnpuWeUzy6 = zzhaVar.m37696EcrQTnpuWeUzy(i11) + 1;
                                for (int i21 = 0; i21 < iM37696EcrQTnpuWeUzy6; i21++) {
                                    int iM37696EcrQTnpuWeUzy7 = zzhaVar.m37696EcrQTnpuWeUzy(16);
                                    if (iM37696EcrQTnpuWeUzy7 != 0) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(iM37696EcrQTnpuWeUzy7).length() + 41);
                                        sb.append("mapping type other than 0 not supported: ");
                                        sb.append(iM37696EcrQTnpuWeUzy7);
                                        zzeg.m34742oBRSAaY("VorbisUtil", sb.toString());
                                    } else {
                                        if (zzhaVar.m37699zyhKqkFVOX()) {
                                            i = 1;
                                            iM37696EcrQTnpuWeUzy = zzhaVar.m37696EcrQTnpuWeUzy(4) + 1;
                                        } else {
                                            i = 1;
                                            iM37696EcrQTnpuWeUzy = 1;
                                        }
                                        if (zzhaVar.m37699zyhKqkFVOX()) {
                                            int iM37696EcrQTnpuWeUzy8 = zzhaVar.m37696EcrQTnpuWeUzy(8) + i;
                                            for (int i22 = 0; i22 < iM37696EcrQTnpuWeUzy8; i22++) {
                                                int i23 = i5 - 1;
                                                zzhaVar.m37698ixm(zzhe.m37903zyhKqkFVOX(i23));
                                                zzhaVar.m37698ixm(zzhe.m37903zyhKqkFVOX(i23));
                                            }
                                        }
                                        if (zzhaVar.m37696EcrQTnpuWeUzy(2) != 0) {
                                            throw zzat.m30124EcrQTnpuWeUzy("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iM37696EcrQTnpuWeUzy > 1) {
                                            for (int i24 = 0; i24 < i5; i24++) {
                                                zzhaVar.m37698ixm(4);
                                            }
                                        }
                                        for (int i25 = 0; i25 < iM37696EcrQTnpuWeUzy; i25++) {
                                            zzhaVar.m37698ixm(8);
                                            zzhaVar.m37698ixm(8);
                                            zzhaVar.m37698ixm(8);
                                        }
                                    }
                                }
                                int iM37696EcrQTnpuWeUzy9 = zzhaVar.m37696EcrQTnpuWeUzy(6);
                                int i26 = iM37696EcrQTnpuWeUzy9 + 1;
                                zzhc[] zzhcVarArr = new zzhc[i26];
                                for (int i27 = 0; i27 < i26; i27++) {
                                    zzhcVarArr[i27] = new zzhc(zzhaVar.m37699zyhKqkFVOX(), zzhaVar.m37696EcrQTnpuWeUzy(16), zzhaVar.m37696EcrQTnpuWeUzy(16), zzhaVar.m37696EcrQTnpuWeUzy(8));
                                }
                                if (!zzhaVar.m37699zyhKqkFVOX()) {
                                    throw zzat.m30124EcrQTnpuWeUzy("framing bit after modes not set as expected", null);
                                }
                                zzanaVar = new zzana(zzhdVar, zzhbVar, bArr, zzhcVarArr, zzhe.m37903zyhKqkFVOX(iM37696EcrQTnpuWeUzy9));
                                break;
                            }
                            int iM37696EcrQTnpuWeUzy10 = zzhaVar.m37696EcrQTnpuWeUzy(i9);
                            if (iM37696EcrQTnpuWeUzy10 == 0) {
                                int i28 = 8;
                                zzhaVar.m37698ixm(8);
                                zzhaVar.m37698ixm(16);
                                zzhaVar.m37698ixm(16);
                                zzhaVar.m37698ixm(6);
                                zzhaVar.m37698ixm(8);
                                int iM37696EcrQTnpuWeUzy11 = zzhaVar.m37696EcrQTnpuWeUzy(4) + 1;
                                int i29 = 0;
                                while (i29 < iM37696EcrQTnpuWeUzy11) {
                                    zzhaVar.m37698ixm(i28);
                                    i29++;
                                    i28 = 8;
                                }
                            } else {
                                if (iM37696EcrQTnpuWeUzy10 != i10) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM37696EcrQTnpuWeUzy10).length() + 41);
                                    sb2.append("floor type greater than 1 not decodable: ");
                                    sb2.append(iM37696EcrQTnpuWeUzy10);
                                    throw zzat.m30124EcrQTnpuWeUzy(sb2.toString(), null);
                                }
                                int iM37696EcrQTnpuWeUzy12 = zzhaVar.m37696EcrQTnpuWeUzy(5);
                                int[] iArr3 = new int[iM37696EcrQTnpuWeUzy12];
                                int i30 = -1;
                                for (int i31 = 0; i31 < iM37696EcrQTnpuWeUzy12; i31++) {
                                    int iM37696EcrQTnpuWeUzy13 = zzhaVar.m37696EcrQTnpuWeUzy(4);
                                    iArr3[i31] = iM37696EcrQTnpuWeUzy13;
                                    if (iM37696EcrQTnpuWeUzy13 > i30) {
                                        i30 = iM37696EcrQTnpuWeUzy13;
                                    }
                                }
                                int i32 = i30 + 1;
                                int[] iArr4 = new int[i32];
                                int i33 = 0;
                                while (i33 < i32) {
                                    int i34 = 1;
                                    iArr4[i33] = zzhaVar.m37696EcrQTnpuWeUzy(i14) + 1;
                                    int iM37696EcrQTnpuWeUzy14 = zzhaVar.m37696EcrQTnpuWeUzy(2);
                                    if (iM37696EcrQTnpuWeUzy14 > 0) {
                                        i2 = 8;
                                        zzhaVar.m37698ixm(8);
                                    } else {
                                        i2 = 8;
                                    }
                                    int i35 = i32;
                                    int i36 = 0;
                                    while (true) {
                                        int i37 = i34 << iM37696EcrQTnpuWeUzy14;
                                        iArr = iArr3;
                                        if (i36 < i37) {
                                            zzhaVar.m37698ixm(i2);
                                            i36++;
                                            iArr3 = iArr;
                                            i2 = 8;
                                            i34 = 1;
                                        }
                                    }
                                    i33++;
                                    iArr3 = iArr;
                                    i32 = i35;
                                    i14 = 3;
                                }
                                int[] iArr5 = iArr3;
                                zzhaVar.m37698ixm(2);
                                int iM37696EcrQTnpuWeUzy15 = zzhaVar.m37696EcrQTnpuWeUzy(4);
                                int i38 = 0;
                                int i39 = 0;
                                for (int i40 = 0; i40 < iM37696EcrQTnpuWeUzy12; i40++) {
                                    i38 += iArr4[iArr5[i40]];
                                    while (i39 < i38) {
                                        zzhaVar.m37698ixm(iM37696EcrQTnpuWeUzy15);
                                        i39++;
                                    }
                                }
                            }
                            i13++;
                            i11 = 6;
                            i9 = 16;
                            i10 = 1;
                        }
                    } else {
                        if (zzhaVar.m37696EcrQTnpuWeUzy(24) != 5653314) {
                            int iM37697RSAaYb = zzhaVar.m37697RSAaYb();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iM37697RSAaYb).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(iM37697RSAaYb);
                            throw zzat.m30124EcrQTnpuWeUzy(sb3.toString(), null);
                        }
                        int iM37696EcrQTnpuWeUzy16 = zzhaVar.m37696EcrQTnpuWeUzy(16);
                        int iM37696EcrQTnpuWeUzy17 = zzhaVar.m37696EcrQTnpuWeUzy(24);
                        if (zzhaVar.m37699zyhKqkFVOX()) {
                            zzhaVar.m37698ixm(i6);
                            for (int iM37696EcrQTnpuWeUzy18 = 0; iM37696EcrQTnpuWeUzy18 < iM37696EcrQTnpuWeUzy17; iM37696EcrQTnpuWeUzy18 += zzhaVar.m37696EcrQTnpuWeUzy(zzhe.m37903zyhKqkFVOX(iM37696EcrQTnpuWeUzy17 - iM37696EcrQTnpuWeUzy18))) {
                            }
                        } else {
                            boolean zM37699zyhKqkFVOX = zzhaVar.m37699zyhKqkFVOX();
                            for (int i41 = 0; i41 < iM37696EcrQTnpuWeUzy17; i41++) {
                                if (!zM37699zyhKqkFVOX) {
                                    zzhaVar.m37698ixm(i6);
                                } else if (zzhaVar.m37699zyhKqkFVOX()) {
                                    zzhaVar.m37698ixm(i6);
                                }
                            }
                        }
                        int i42 = i4;
                        int iM37696EcrQTnpuWeUzy19 = zzhaVar.m37696EcrQTnpuWeUzy(i42);
                        if (iM37696EcrQTnpuWeUzy19 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iM37696EcrQTnpuWeUzy19).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(iM37696EcrQTnpuWeUzy19);
                            throw zzat.m30124EcrQTnpuWeUzy(sb4.toString(), null);
                        }
                        if (iM37696EcrQTnpuWeUzy19 != i3) {
                            if (iM37696EcrQTnpuWeUzy19 != 2) {
                                i3 = i3;
                            }
                            i7++;
                            i3 = i3;
                            i4 = 4;
                            i6 = 5;
                        } else {
                            i8 = iM37696EcrQTnpuWeUzy19;
                        }
                        zzhaVar.m37698ixm(32);
                        zzhaVar.m37698ixm(32);
                        int iM37696EcrQTnpuWeUzy20 = zzhaVar.m37696EcrQTnpuWeUzy(i42) + i3;
                        zzhaVar.m37698ixm(i3);
                        zzhaVar.m37698ixm((int) ((i8 == i3 ? iM37696EcrQTnpuWeUzy16 != 0 ? (long) Math.floor(Math.pow(iM37696EcrQTnpuWeUzy17, 1.0d / ((double) iM37696EcrQTnpuWeUzy16))) : 0L : ((long) iM37696EcrQTnpuWeUzy16) * ((long) iM37696EcrQTnpuWeUzy17)) * ((long) iM37696EcrQTnpuWeUzy20)));
                        i7++;
                        i3 = i3;
                        i4 = 4;
                        i6 = 5;
                    }
                }
            }
            this.f27576zyhKq = zzanaVar;
            if (zzanaVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzhd zzhdVar2 = zzanaVar.f27573zyhKqkFVOX;
            arrayList.add(zzhdVar2.f42108qkFVOXoBRSAaY);
            arrayList.add(zzanaVar.f27572ixm);
            zzap zzapVarM29461EcrQTnpuWeUzy = zzahm.m29461EcrQTnpuWeUzy(zzgwm.m37564hKqkFVOX(zzanaVar.f27570EcrQTnpuWeUzy.f42057zyhKqkFVOX));
            zzt zztVar = new zzt();
            zztVar.m40897oBRSAaYb("audio/ogg");
            zztVar.m40864xm("audio/vorbis");
            zztVar.m40829EcrQTnpuW(zzhdVar2.f42104RSAaYb);
            zztVar.m40826hKqkFVOXoB(zzhdVar2.f42105ixm);
            zztVar.m40884qkFVOXoBRSAaY(zzhdVar2.f42106zyhKqkFVOX);
            zztVar.m40871puWeUzyhK(zzhdVar2.f42103EcrQTnpuWeUzy);
            zztVar.m40875sNJMlC(arrayList);
            zztVar.m40832x30d4d93a(zzapVarM29461EcrQTnpuWeUzy);
            zzamxVar.f27528zyhKqkFVOX = zztVar.m40858RSAaYbLdHgwGP();
            return true;
        }
        zzhe.m37902ixm(1, zzetVar, false);
        int iM35146lCixm = zzetVar.m35146lCixm();
        int iM35147zyhKq2 = zzetVar.m35147zyhKq();
        int iM35146lCixm2 = zzetVar.m35146lCixm();
        int iM35167ixm = zzetVar.m35167ixm();
        int i43 = iM35167ixm <= 0 ? -1 : iM35167ixm;
        int iM35167ixm2 = zzetVar.m35167ixm();
        int i44 = iM35167ixm2 <= 0 ? -1 : iM35167ixm2;
        int iM35167ixm3 = zzetVar.m35167ixm();
        int i45 = iM35167ixm3 <= 0 ? -1 : iM35167ixm3;
        int iM35147zyhKq3 = zzetVar.m35147zyhKq();
        this.f27578zyhKqkFVOX = new zzhd(iM35146lCixm, iM35147zyhKq2, iM35146lCixm2, i43, i44, i45, (int) Math.pow(2.0d, iM35147zyhKq3 & 15), (int) Math.pow(2.0d, (iM35147zyhKq3 & 240) >> 4), 1 == (zzetVar.m35147zyhKq() & 1), Arrays.copyOf(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35183jtfZsNJMlC()));
        zzanaVar = null;
        this.f27576zyhKq = zzanaVar;
        if (zzanaVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzhd zzhdVar3 = zzanaVar.f27573zyhKqkFVOX;
        arrayList2.add(zzhdVar3.f42108qkFVOXoBRSAaY);
        arrayList2.add(zzanaVar.f27572ixm);
        zzap zzapVarM29461EcrQTnpuWeUzy2 = zzahm.m29461EcrQTnpuWeUzy(zzgwm.m37564hKqkFVOX(zzanaVar.f27570EcrQTnpuWeUzy.f42057zyhKqkFVOX));
        zzt zztVar2 = new zzt();
        zztVar2.m40897oBRSAaYb("audio/ogg");
        zztVar2.m40864xm("audio/vorbis");
        zztVar2.m40829EcrQTnpuW(zzhdVar3.f42104RSAaYb);
        zztVar2.m40826hKqkFVOXoB(zzhdVar3.f42105ixm);
        zztVar2.m40884qkFVOXoBRSAaY(zzhdVar3.f42106zyhKqkFVOX);
        zztVar2.m40871puWeUzyhK(zzhdVar3.f42103EcrQTnpuWeUzy);
        zztVar2.m40875sNJMlC(arrayList2);
        zztVar2.m40832x30d4d93a(zzapVarM29461EcrQTnpuWeUzy2);
        zzamxVar.f27528zyhKqkFVOX = zztVar2.m40858RSAaYbLdHgwGP();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29744zyhKqkFVOX(boolean z) {
        super.mo29744zyhKqkFVOX(z);
        if (z) {
            this.f27576zyhKq = null;
            this.f27578zyhKqkFVOX = null;
            this.f27577OXoBRSAaYbL = null;
        }
        this.f27575RSAaYbLdHgwGP = 0;
        this.f27574EcrQTnpuWeU = false;
    }
}
