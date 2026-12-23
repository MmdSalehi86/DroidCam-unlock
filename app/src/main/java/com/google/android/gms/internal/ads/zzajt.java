package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajt extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27042EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwm f27043ixm;

    public zzajt(String str, String str2, List list) {
        super(str);
        zzgtj.m37387zyhKqkFVOX(!list.isEmpty());
        this.f27042EcrQTnpuWeUzy = str2;
        zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(list);
        this.f27043ixm = zzgwmVarM37560AaYbLdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static List m29531EcrQTnpuWeUzy(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajt.class == obj.getClass()) {
            zzajt zzajtVar = (zzajt) obj;
            if (Objects.equals(this.f27030zyhKqkFVOX, zzajtVar.f27030zyhKqkFVOX) && Objects.equals(this.f27042EcrQTnpuWeUzy, zzajtVar.f27042EcrQTnpuWeUzy) && this.f27043ixm.equals(zzajtVar.f27043ixm)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f27030zyhKqkFVOX.hashCode() + 527;
        String str = this.f27042EcrQTnpuWeUzy;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.f27043ixm.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        String strValueOf = String.valueOf(this.f27043ixm);
        String str = this.f27030zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27042EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 14 + String.valueOf(str2).length() + 9 + strValueOf.length());
        sb.append(str);
        sb.append(": description=");
        sb.append(str2);
        sb.append(": values=");
        sb.append(strValueOf);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0181 A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x0203, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x0203, blocks: (B:69:0x0123, B:82:0x0178, B:84:0x0181, B:86:0x018d, B:102:0x01dc), top: B:113:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x018c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzajo, com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29511zyhKqkFVOX(zzam zzamVar) {
        String[] strArrSplit;
        Integer numValueOf;
        String str = this.f27030zyhKqkFVOX;
        try {
            switch (str.hashCode()) {
                case 82815:
                    if (!str.equals("TAL")) {
                    }
                    zzamVar.m29696EcrQTnpuWeUz((CharSequence) this.f27043ixm.get(0));
                    break;
                case 82878:
                    if (!str.equals("TCM")) {
                    }
                    zzamVar.m29697YbLdHgw((CharSequence) this.f27043ixm.get(0));
                    break;
                case 82897:
                    if (!str.equals("TDA")) {
                    }
                    String str2 = (String) this.f27043ixm.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    zzamVar.m29684ZsNJMlCixm(Integer.valueOf(i));
                    zzamVar.m29677EcrQTnpuWeU(Integer.valueOf(i2));
                    break;
                case 83253:
                    if (!str.equals("TP1")) {
                    }
                    zzamVar.m29715hKqkFVOX((CharSequence) this.f27043ixm.get(0));
                    break;
                case 83254:
                    if (!str.equals("TP2")) {
                    }
                    zzamVar.m29678VOXoBRSAa((CharSequence) this.f27043ixm.get(0));
                    break;
                case 83255:
                    if (!str.equals("TP3")) {
                    }
                    zzamVar.m29674OXoBRS((CharSequence) this.f27043ixm.get(0));
                    break;
                case 83341:
                    if (!str.equals("TRK")) {
                    }
                    String str3 = (String) this.f27043ixm.get(0);
                    String str4 = zzfl.f39469zyhKqkFVOX;
                    strArrSplit = str3.split("/", -1);
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    if (strArrSplit.length > 1) {
                        numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                    } else {
                        numValueOf = null;
                    }
                    zzamVar.m29713jtfZsNJMlC(Integer.valueOf(i3));
                    zzamVar.m29681zyhKqkFVO(numValueOf);
                    break;
                case 83378:
                    if (!str.equals("TT2")) {
                    }
                    zzamVar.m29704AaYbLdHgwGPDjtfZ((CharSequence) this.f27043ixm.get(0));
                    break;
                case 83536:
                    if (!str.equals("TXT")) {
                    }
                    zzamVar.m29688OXoBRSAa((CharSequence) this.f27043ixm.get(0));
                    break;
                case 83552:
                    if (!str.equals("TYE")) {
                    }
                    zzamVar.m29669lCixm(Integer.valueOf(Integer.parseInt((String) this.f27043ixm.get(0))));
                    break;
                case 2567331:
                    if (!str.equals("TALB")) {
                    }
                    zzamVar.m29696EcrQTnpuWeUz((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2569357:
                    if (!str.equals("TCOM")) {
                    }
                    zzamVar.m29697YbLdHgw((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2569358:
                    if (str.equals("TCON")) {
                        zzgwm zzgwmVar = this.f27043ixm;
                        Integer numM37722puWeUzyhK = zzhah.m37722puWeUzyhK((String) zzgwmVar.get(0), 10);
                        if (numM37722puWeUzyhK != null) {
                            String strM29530zyhKqkFVOX = zzajp.m29530zyhKqkFVOX(numM37722puWeUzyhK.intValue());
                            if (strM29530zyhKqkFVOX != null) {
                                zzamVar.m29692sNJMlCixm(strM29530zyhKqkFVOX);
                            }
                        } else {
                            zzamVar.m29692sNJMlCixm((CharSequence) zzgwmVar.get(0));
                        }
                    }
                    break;
                case 2569891:
                    if (!str.equals("TDAT")) {
                    }
                    String str5 = (String) this.f27043ixm.get(0);
                    int i4 = Integer.parseInt(str5.substring(2, 4));
                    int i5 = Integer.parseInt(str5.substring(0, 2));
                    zzamVar.m29684ZsNJMlCixm(Integer.valueOf(i4));
                    zzamVar.m29677EcrQTnpuWeU(Integer.valueOf(i5));
                    break;
                case 2570401:
                    if (str.equals("TDRC")) {
                        List listM29531EcrQTnpuWeUzy = m29531EcrQTnpuWeUzy((String) this.f27043ixm.get(0));
                        int size = listM29531EcrQTnpuWeUzy.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    zzamVar.m29677EcrQTnpuWeU((Integer) listM29531EcrQTnpuWeUzy.get(2));
                                }
                            }
                            zzamVar.m29684ZsNJMlCixm((Integer) listM29531EcrQTnpuWeUzy.get(1));
                        }
                        zzamVar.m29669lCixm((Integer) listM29531EcrQTnpuWeUzy.get(0));
                    }
                    break;
                case 2570410:
                    if (str.equals("TDRL")) {
                        List listM29531EcrQTnpuWeUzy2 = m29531EcrQTnpuWeUzy((String) this.f27043ixm.get(0));
                        int size2 = listM29531EcrQTnpuWeUzy2.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    zzamVar.m29683eUzyhK((Integer) listM29531EcrQTnpuWeUzy2.get(2));
                                }
                            }
                            zzamVar.m29680XoBRSAaYbLdHgw((Integer) listM29531EcrQTnpuWeUzy2.get(1));
                        }
                        zzamVar.m29693Cixm((Integer) listM29531EcrQTnpuWeUzy2.get(0));
                    }
                    break;
                case 2571565:
                    if (!str.equals("TEXT")) {
                    }
                    zzamVar.m29688OXoBRSAa((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2575251:
                    if (!str.equals("TIT2")) {
                    }
                    zzamVar.m29704AaYbLdHgwGPDjtfZ((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2581512:
                    if (!str.equals("TPE1")) {
                    }
                    zzamVar.m29715hKqkFVOX((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2581513:
                    if (!str.equals("TPE2")) {
                    }
                    zzamVar.m29678VOXoBRSAa((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2581514:
                    if (!str.equals("TPE3")) {
                    }
                    zzamVar.m29674OXoBRS((CharSequence) this.f27043ixm.get(0));
                    break;
                case 2583398:
                    if (!str.equals("TRCK")) {
                    }
                    String str6 = (String) this.f27043ixm.get(0);
                    String str7 = zzfl.f39469zyhKqkFVOX;
                    strArrSplit = str6.split("/", -1);
                    int i6 = Integer.parseInt(strArrSplit[0]);
                    if (strArrSplit.length > 1) {
                        numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                    } else {
                        numValueOf = null;
                    }
                    zzamVar.m29713jtfZsNJMlC(Integer.valueOf(i6));
                    zzamVar.m29681zyhKqkFVO(numValueOf);
                    break;
                case 2590194:
                    if (!str.equals("TYER")) {
                    }
                    zzamVar.m29669lCixm(Integer.valueOf(Integer.parseInt((String) this.f27043ixm.get(0))));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }
}
