package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.applovin.shadow.okio.Segment;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzarb implements zzaqt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SparseArray f28199EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f28200RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SparseIntArray f28201ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzes f28202zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzard f28203oBRSAaY;

    public zzarb(zzard zzardVar, int i) {
        Objects.requireNonNull(zzardVar);
        this.f28203oBRSAaY = zzardVar;
        this.f28202zyhKqkFVOX = new zzes(new byte[5], 5);
        this.f28199EcrQTnpuWeUzy = new SparseArray();
        this.f28201ixm = new SparseIntArray();
        this.f28200RSAaYb = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    @Override // com.google.android.gms.internal.ads.zzaqt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29993EcrQTnpuWeUzy(zzet zzetVar) {
        int i;
        if (zzetVar.m35147zyhKq() != 2) {
            return;
        }
        zzard zzardVar = this.f28203oBRSAaY;
        zzfi zzfiVar = (zzfi) zzardVar.m30029zyhKqkFVOX().get(0);
        if ((zzetVar.m35147zyhKq() & 128) != 0) {
            zzetVar.m35152XoBRSAaYbLdHgw(1);
            int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
            int i2 = 3;
            zzetVar.m35152XoBRSAaYbLdHgw(3);
            zzes zzesVar = this.f28202zyhKqkFVOX;
            zzetVar.m35155eUzyhK(zzesVar, 2);
            zzesVar.m35118puWeUzyhK(3);
            int i3 = 13;
            zzardVar.m30032zyhKqkFVOX(zzesVar.m35112fZsNJMl(13));
            zzetVar.m35155eUzyhK(zzesVar, 2);
            int i4 = 4;
            zzesVar.m35118puWeUzyhK(4);
            int i5 = 12;
            zzetVar.m35152XoBRSAaYbLdHgw(zzesVar.m35112fZsNJMl(12));
            SparseArray sparseArray = this.f28199EcrQTnpuWeUzy;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.f28201ixm;
            sparseIntArray.clear();
            int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
            while (iM35173LdHgwGPDjtfZsNJM > 0) {
                int i6 = 5;
                zzetVar.m35155eUzyhK(zzesVar, 5);
                int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(8);
                zzesVar.m35118puWeUzyhK(i2);
                int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(i3);
                zzesVar.m35118puWeUzyhK(i4);
                int iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(i5);
                int iM35140lCixm = zzetVar.m35140lCixm();
                int i7 = iM35140lCixm + iM35112fZsNJMl3;
                String str = null;
                ArrayList arrayList = null;
                int i8 = -1;
                int iM35147zyhKq = 0;
                while (zzetVar.m35140lCixm() < i7) {
                    int iM35147zyhKq2 = zzetVar.m35147zyhKq();
                    int iM35140lCixm2 = zzetVar.m35140lCixm() + zzetVar.m35147zyhKq();
                    if (iM35140lCixm2 > i7) {
                        break;
                    }
                    if (iM35147zyhKq2 == i6) {
                        long jM35185tfZsNJMlCixm = zzetVar.m35185tfZsNJMlCixm();
                        if (jM35185tfZsNJMlCixm == 1094921523) {
                            zzardVar = zzardVar;
                            i8 = 129;
                        } else if (jM35185tfZsNJMlCixm == 1161904947) {
                            zzardVar = zzardVar;
                            zzesVar = zzesVar;
                            iM35173LdHgwGPDjtfZsNJM = iM35173LdHgwGPDjtfZsNJM;
                            i8 = 135;
                            iM35140lCixm2 = iM35140lCixm2;
                        } else if (jM35185tfZsNJMlCixm == 1094921524) {
                            zzardVar = zzardVar;
                            i8 = 172;
                        } else if (jM35185tfZsNJMlCixm == 1212503619) {
                            i = 36;
                            i8 = i;
                        }
                    } else if (iM35147zyhKq2 == 106) {
                        zzardVar = zzardVar;
                        i8 = 129;
                    } else if (iM35147zyhKq2 == 122) {
                        zzardVar = zzardVar;
                        zzesVar = zzesVar;
                        iM35173LdHgwGPDjtfZsNJM = iM35173LdHgwGPDjtfZsNJM;
                        i8 = 135;
                        iM35140lCixm2 = iM35140lCixm2;
                    } else {
                        if (iM35147zyhKq2 == 127) {
                            int iM35147zyhKq3 = zzetVar.m35147zyhKq();
                            if (iM35147zyhKq3 == 21) {
                                zzardVar = zzardVar;
                                i8 = 172;
                            } else if (iM35147zyhKq3 == 14) {
                                i = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                            } else if (iM35147zyhKq3 == 33) {
                                i = 139;
                            }
                        } else if (iM35147zyhKq2 == 123) {
                            i = Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE;
                        } else if (iM35147zyhKq2 == 10) {
                            String strTrim = zzetVar.m35172YbLdHgwGPDjtfZsN(3, StandardCharsets.UTF_8).trim();
                            iM35147zyhKq = zzetVar.m35147zyhKq();
                            str = strTrim;
                        } else if (iM35147zyhKq2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (zzetVar.m35140lCixm() < iM35140lCixm2) {
                                int i9 = iM35140lCixm2;
                                String strTrim2 = zzetVar.m35172YbLdHgwGPDjtfZsN(3, StandardCharsets.UTF_8).trim();
                                int iM35147zyhKq4 = zzetVar.m35147zyhKq();
                                int i10 = iM35173LdHgwGPDjtfZsNJM;
                                byte[] bArr = new byte[4];
                                zzetVar.m35160OXoBRSAa(bArr, 0, 4);
                                arrayList2.add(new zzare(strTrim2, iM35147zyhKq4, bArr));
                                iM35173LdHgwGPDjtfZsNJM = i10;
                                iM35140lCixm2 = i9;
                                zzesVar = zzesVar;
                                zzardVar = zzardVar;
                            }
                            zzardVar = zzardVar;
                            iM35140lCixm2 = iM35140lCixm2;
                            zzesVar = zzesVar;
                            iM35173LdHgwGPDjtfZsNJM = iM35173LdHgwGPDjtfZsNJM;
                            arrayList = arrayList2;
                            i8 = 89;
                        } else {
                            zzardVar = zzardVar;
                            iM35140lCixm2 = iM35140lCixm2;
                            zzesVar = zzesVar;
                            iM35173LdHgwGPDjtfZsNJM = iM35173LdHgwGPDjtfZsNJM;
                            if (iM35147zyhKq2 == 111) {
                                i8 = 257;
                            }
                        }
                        i8 = i;
                    }
                    zzetVar.m35152XoBRSAaYbLdHgw(iM35140lCixm2 - zzetVar.m35140lCixm());
                    iM35173LdHgwGPDjtfZsNJM = iM35173LdHgwGPDjtfZsNJM;
                    zzesVar = zzesVar;
                    zzardVar = zzardVar;
                    i6 = 5;
                }
                zzard zzardVar2 = zzardVar;
                zzes zzesVar2 = zzesVar;
                int i11 = iM35173LdHgwGPDjtfZsNJM;
                zzetVar.m35156ZsNJMlCixm(i7);
                zzarf zzarfVar = new zzarf(i8, str, iM35147zyhKq, arrayList, Arrays.copyOfRange(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm, i7));
                if (iM35112fZsNJMl == 6 || iM35112fZsNJMl == 5) {
                    iM35112fZsNJMl = zzarfVar.f28227zyhKqkFVOX;
                }
                iM35173LdHgwGPDjtfZsNJM = i11 - (iM35112fZsNJMl3 + 5);
                if (!zzardVar2.m30030YbLdHgwGPDjtfZsN().get(iM35112fZsNJMl2)) {
                    zzari zzariVarMo29945EcrQTnpuWeUzy = zzardVar2.m30028ixm().mo29945EcrQTnpuWeUzy(iM35112fZsNJMl, zzarfVar);
                    sparseIntArray.put(iM35112fZsNJMl2, iM35112fZsNJMl2);
                    sparseArray.put(iM35112fZsNJMl2, zzariVarMo29945EcrQTnpuWeUzy);
                }
                i4 = 4;
                zzesVar = zzesVar2;
                zzardVar = zzardVar2;
                i2 = 3;
                i3 = 13;
                i5 = 12;
            }
            zzard zzardVar3 = zzardVar;
            int size = sparseIntArray.size();
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = sparseIntArray.keyAt(i12);
                int iValueAt = sparseIntArray.valueAt(i12);
                zzardVar3.m30030YbLdHgwGPDjtfZsN().put(iKeyAt, true);
                zzardVar3.m30023DjtfZs().put(iValueAt, true);
                zzari zzariVar = (zzari) sparseArray.valueAt(i12);
                if (zzariVar != null) {
                    zzariVar.mo29998zyhKqkFVOX(zzfiVar, zzardVar3.m30027qkFVOXoB(), new zzarh(iM35161YbLdHgwGPDjtfZsN, iKeyAt, Segment.SIZE));
                    zzardVar3.m30024fZsNJMl().put(iValueAt, zzariVar);
                }
            }
            zzardVar3.m30024fZsNJMl().remove(this.f28200RSAaYb);
            zzardVar3.m30026RSAaYbLdHgwGP(0);
            if (zzardVar3.m30031zyhKq() == 0) {
                zzardVar3.m30027qkFVOXoB().mo29411VOXoBRSAa();
                zzardVar3.m30025EcrQTnpuWeU(true);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29994zyhKqkFVOX(zzfi zzfiVar, zzagb zzagbVar, zzarh zzarhVar) {
    }
}
