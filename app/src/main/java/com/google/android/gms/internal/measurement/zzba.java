package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzba {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzao m42303EcrQTnpuWeUzy(zzae zzaeVar, zzg zzgVar, List list, boolean z) {
        zzao zzaoVarMo42290zyhKqkFVOX;
        zzh.m42589EcrQTnpuWeUzy("reduce", 1, list);
        zzh.m42594ixm("reduce", 2, list);
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        if (!(zzaoVarM42492zyhKqkFVOX instanceof zzai)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            zzaoVarMo42290zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            if (zzaoVarMo42290zyhKqkFVOX instanceof zzag) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (zzaeVar.m42274RSAaYbLdHgwGP() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            zzaoVarMo42290zyhKqkFVOX = null;
        }
        zzai zzaiVar = (zzai) zzaoVarM42492zyhKqkFVOX;
        int iM42274RSAaYbLdHgwGP = zzaeVar.m42274RSAaYbLdHgwGP();
        int i = z ? 0 : iM42274RSAaYbLdHgwGP - 1;
        int i2 = z ? iM42274RSAaYbLdHgwGP - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (zzaoVarMo42290zyhKqkFVOX == null) {
            zzaoVarMo42290zyhKqkFVOX = zzaeVar.m42285OXoBRSAaYbL(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (zzaeVar.m42276ixm(i)) {
                zzaoVarMo42290zyhKqkFVOX = zzaiVar.mo42290zyhKqkFVOX(zzgVar, Arrays.asList(zzaoVarMo42290zyhKqkFVOX, zzaeVar.m42285OXoBRSAaYbL(i), new zzah(Double.valueOf(i)), zzaeVar));
                if (zzaoVarMo42290zyhKqkFVOX instanceof zzag) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return zzaoVarMo42290zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzae m42304ixm(zzae zzaeVar, zzg zzgVar, zzai zzaiVar, Boolean bool, Boolean bool2) {
        zzae zzaeVar2 = new zzae();
        Iterator itM42280zyhKq = zzaeVar.m42280zyhKq();
        while (itM42280zyhKq.hasNext()) {
            int iIntValue = ((Integer) itM42280zyhKq.next()).intValue();
            if (zzaeVar.m42276ixm(iIntValue)) {
                zzao zzaoVarMo42290zyhKqkFVOX = zzaiVar.mo42290zyhKqkFVOX(zzgVar, Arrays.asList(zzaeVar.m42285OXoBRSAaYbL(iIntValue), new zzah(Double.valueOf(iIntValue)), zzaeVar));
                if (zzaoVarMo42290zyhKqkFVOX.mo42278ixm().equals(bool)) {
                    break;
                }
                if (bool2 == null || zzaoVarMo42290zyhKqkFVOX.mo42278ixm().equals(bool2)) {
                    zzaeVar2.m42273DjtfZsNJMl(iIntValue, zzaoVarMo42290zyhKqkFVOX);
                }
            }
        }
        return zzaeVar2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzao m42305zyhKqkFVOX(String str, zzae zzaeVar, zzg zzgVar, List list) {
        double dM42274RSAaYbLdHgwGP;
        Double dValueOf = Double.valueOf(-1.0d);
        String strZzc = ",";
        double dM42274RSAaYbLdHgwGP2 = 0.0d;
        zzai zzaiVar = null;
        int i = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    zzh.m42596zyhKqkFVOX("toString", 0, list);
                    return new zzas(zzaeVar.m42281AaYbLdHgwGPDjtfZ(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    zzae zzaeVar2 = (zzae) zzaeVar.mo42286zyhKqkFVOX();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) it.next());
                            if (zzaoVarM42492zyhKqkFVOX instanceof zzag) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iM42274RSAaYbLdHgwGP = zzaeVar2.m42274RSAaYbLdHgwGP();
                            if (zzaoVarM42492zyhKqkFVOX instanceof zzae) {
                                zzae zzaeVar3 = (zzae) zzaoVarM42492zyhKqkFVOX;
                                Iterator itM42280zyhKq = zzaeVar3.m42280zyhKq();
                                while (itM42280zyhKq.hasNext()) {
                                    Integer num = (Integer) itM42280zyhKq.next();
                                    zzaeVar2.m42273DjtfZsNJMl(num.intValue() + iM42274RSAaYbLdHgwGP, zzaeVar3.m42285OXoBRSAaYbL(num.intValue()));
                                }
                            } else {
                                zzaeVar2.m42273DjtfZsNJMl(iM42274RSAaYbLdHgwGP, zzaoVarM42492zyhKqkFVOX);
                            }
                        }
                    }
                    return zzaeVar2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals("filter")) {
                    zzh.m42596zyhKqkFVOX("filter", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (!(zzaoVarM42492zyhKqkFVOX2 instanceof zzan)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (zzaeVar.m42270EcrQTnpuWeU() == 0) {
                        return new zzae();
                    }
                    zzae zzaeVar4 = (zzae) zzaeVar.mo42286zyhKqkFVOX();
                    zzae zzaeVarM42304ixm = m42304ixm(zzaeVar, zzgVar, (zzan) zzaoVarM42492zyhKqkFVOX2, null, Boolean.TRUE);
                    zzae zzaeVar5 = new zzae();
                    Iterator itM42280zyhKq2 = zzaeVarM42304ixm.m42280zyhKq();
                    while (itM42280zyhKq2.hasNext()) {
                        zzaeVar5.m42273DjtfZsNJMl(zzaeVar5.m42274RSAaYbLdHgwGP(), zzaeVar4.m42285OXoBRSAaYbL(((Integer) itM42280zyhKq2.next()).intValue()));
                    }
                    return zzaeVar5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return m42303EcrQTnpuWeUzy(zzaeVar, zzgVar, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new zzae();
                    }
                    int iM42593lCixm = (int) zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue());
                    if (iM42593lCixm < 0) {
                        iM42593lCixm = Math.max(0, iM42593lCixm + zzaeVar.m42274RSAaYbLdHgwGP());
                    } else if (iM42593lCixm > zzaeVar.m42274RSAaYbLdHgwGP()) {
                        iM42593lCixm = zzaeVar.m42274RSAaYbLdHgwGP();
                    }
                    int iM42274RSAaYbLdHgwGP2 = zzaeVar.m42274RSAaYbLdHgwGP();
                    zzae zzaeVar6 = new zzae();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()));
                        if (iMax > 0) {
                            for (int i2 = iM42593lCixm; i2 < Math.min(iM42274RSAaYbLdHgwGP2, iM42593lCixm + iMax); i2++) {
                                zzaeVar6.m42273DjtfZsNJMl(zzaeVar6.m42274RSAaYbLdHgwGP(), zzaeVar.m42285OXoBRSAaYbL(iM42593lCixm));
                                zzaeVar.m42272sNJMlCixm(iM42593lCixm);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i3 = 2; i3 < list.size(); i3++) {
                                zzao zzaoVarM42492zyhKqkFVOX3 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(i3));
                                if (zzaoVarM42492zyhKqkFVOX3 instanceof zzag) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                zzaeVar.m42283xm((iM42593lCixm + i3) - 2, zzaoVarM42492zyhKqkFVOX3);
                            }
                        }
                    } else {
                        while (iM42593lCixm < iM42274RSAaYbLdHgwGP2) {
                            zzaeVar6.m42273DjtfZsNJMl(zzaeVar6.m42274RSAaYbLdHgwGP(), zzaeVar.m42285OXoBRSAaYbL(iM42593lCixm));
                            zzaeVar.m42273DjtfZsNJMl(iM42593lCixm, null);
                            iM42593lCixm++;
                        }
                    }
                    return zzaeVar6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    zzh.m42596zyhKqkFVOX("forEach", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX4 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (!(zzaoVarM42492zyhKqkFVOX4 instanceof zzan)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (zzaeVar.m42270EcrQTnpuWeU() == 0) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    m42304ixm(zzaeVar, zzgVar, (zzan) zzaoVarM42492zyhKqkFVOX4, null, null);
                    return zzao.f46136zyhKqkFVOX;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    zzh.m42594ixm("lastIndexOf", 2, list);
                    zzao zzaoVarM42492zyhKqkFVOX5 = zzao.f46136zyhKqkFVOX;
                    if (!list.isEmpty()) {
                        zzaoVarM42492zyhKqkFVOX5 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    }
                    int iM42274RSAaYbLdHgwGP3 = zzaeVar.m42274RSAaYbLdHgwGP() - 1;
                    if (list.size() > 1) {
                        zzao zzaoVarM42492zyhKqkFVOX6 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
                        dM42274RSAaYbLdHgwGP = Double.isNaN(zzaoVarM42492zyhKqkFVOX6.mo42284qkFVOXoBRSAaY().doubleValue()) ? zzaeVar.m42274RSAaYbLdHgwGP() - 1 : zzh.m42593lCixm(zzaoVarM42492zyhKqkFVOX6.mo42284qkFVOXoBRSAaY().doubleValue());
                        if (dM42274RSAaYbLdHgwGP < 0.0d) {
                            dM42274RSAaYbLdHgwGP += (double) zzaeVar.m42274RSAaYbLdHgwGP();
                        }
                    } else {
                        dM42274RSAaYbLdHgwGP = iM42274RSAaYbLdHgwGP3;
                    }
                    if (dM42274RSAaYbLdHgwGP < 0.0d) {
                        return new zzah(dValueOf);
                    }
                    for (int iMin = (int) Math.min(zzaeVar.m42274RSAaYbLdHgwGP(), dM42274RSAaYbLdHgwGP); iMin >= 0; iMin--) {
                        if (zzaeVar.m42276ixm(iMin) && zzh.m42598jtfZsNJMlC(zzaeVar.m42285OXoBRSAaYbL(iMin), zzaoVarM42492zyhKqkFVOX5)) {
                            return new zzah(Double.valueOf(iMin));
                        }
                    }
                    return new zzah(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        zzae zzaeVar7 = new zzae();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            zzao zzaoVarM42492zyhKqkFVOX7 = zzgVar.m42492zyhKqkFVOX((zzao) it2.next());
                            if (zzaoVarM42492zyhKqkFVOX7 instanceof zzag) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            zzaeVar7.m42273DjtfZsNJMl(zzaeVar7.m42274RSAaYbLdHgwGP(), zzaoVarM42492zyhKqkFVOX7);
                        }
                        int iM42274RSAaYbLdHgwGP4 = zzaeVar7.m42274RSAaYbLdHgwGP();
                        Iterator itM42280zyhKq3 = zzaeVar.m42280zyhKq();
                        while (itM42280zyhKq3.hasNext()) {
                            Integer num2 = (Integer) itM42280zyhKq3.next();
                            zzaeVar7.m42273DjtfZsNJMl(num2.intValue() + iM42274RSAaYbLdHgwGP4, zzaeVar.m42285OXoBRSAaYbL(num2.intValue()));
                        }
                        zzaeVar.m42271lCixm();
                        Iterator itM42280zyhKq4 = zzaeVar7.m42280zyhKq();
                        while (itM42280zyhKq4.hasNext()) {
                            Integer num3 = (Integer) itM42280zyhKq4.next();
                            zzaeVar.m42273DjtfZsNJMl(num3.intValue(), zzaeVar7.m42285OXoBRSAaYbL(num3.intValue()));
                        }
                    }
                    return new zzah(Double.valueOf(zzaeVar.m42274RSAaYbLdHgwGP()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    zzh.m42596zyhKqkFVOX("map", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX8 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (zzaoVarM42492zyhKqkFVOX8 instanceof zzan) {
                        return zzaeVar.m42274RSAaYbLdHgwGP() == 0 ? new zzae() : m42304ixm(zzaeVar, zzgVar, (zzan) zzaoVarM42492zyhKqkFVOX8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    zzh.m42596zyhKqkFVOX("pop", 0, list);
                    int iM42274RSAaYbLdHgwGP5 = zzaeVar.m42274RSAaYbLdHgwGP();
                    if (iM42274RSAaYbLdHgwGP5 == 0) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    int i4 = iM42274RSAaYbLdHgwGP5 - 1;
                    zzao zzaoVarM42285OXoBRSAaYbL = zzaeVar.m42285OXoBRSAaYbL(i4);
                    zzaeVar.m42272sNJMlCixm(i4);
                    return zzaoVarM42285OXoBRSAaYbL;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    zzh.m42594ixm("join", 1, list);
                    if (zzaeVar.m42274RSAaYbLdHgwGP() == 0) {
                        return zzao.f46133AaYbLdHgwGPDjtfZ;
                    }
                    if (!list.isEmpty()) {
                        zzao zzaoVarM42492zyhKqkFVOX9 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                        strZzc = ((zzaoVarM42492zyhKqkFVOX9 instanceof zzam) || (zzaoVarM42492zyhKqkFVOX9 instanceof zzat)) ? "" : zzaoVarM42492zyhKqkFVOX9.zzc();
                    }
                    return new zzas(zzaeVar.m42281AaYbLdHgwGPDjtfZ(strZzc));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            zzaeVar.m42273DjtfZsNJMl(zzaeVar.m42274RSAaYbLdHgwGP(), zzgVar.m42492zyhKqkFVOX((zzao) it3.next()));
                        }
                    }
                    return new zzah(Double.valueOf(zzaeVar.m42274RSAaYbLdHgwGP()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    zzh.m42596zyhKqkFVOX("some", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX10 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (!(zzaoVarM42492zyhKqkFVOX10 instanceof zzai)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (zzaeVar.m42274RSAaYbLdHgwGP() == 0) {
                        return zzao.f46130sNJMlCixm;
                    }
                    zzai zzaiVar2 = (zzai) zzaoVarM42492zyhKqkFVOX10;
                    Iterator itM42280zyhKq5 = zzaeVar.m42280zyhKq();
                    while (itM42280zyhKq5.hasNext()) {
                        int iIntValue = ((Integer) itM42280zyhKq5.next()).intValue();
                        if (zzaeVar.m42276ixm(iIntValue) && zzaiVar2.mo42290zyhKqkFVOX(zzgVar, Arrays.asList(zzaeVar.m42285OXoBRSAaYbL(iIntValue), new zzah(Double.valueOf(iIntValue)), zzaeVar)).mo42278ixm().booleanValue()) {
                            return zzao.f46134xm;
                        }
                    }
                    return zzao.f46130sNJMlCixm;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    zzh.m42594ixm("sort", 1, list);
                    if (zzaeVar.m42274RSAaYbLdHgwGP() >= 2) {
                        List listM42275qkFVOXoB = zzaeVar.m42275qkFVOXoB();
                        if (!list.isEmpty()) {
                            zzao zzaoVarM42492zyhKqkFVOX11 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                            if (!(zzaoVarM42492zyhKqkFVOX11 instanceof zzai)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            zzaiVar = (zzai) zzaoVarM42492zyhKqkFVOX11;
                        }
                        Collections.sort(listM42275qkFVOXoB, new zzaz(zzaiVar, zzgVar));
                        zzaeVar.m42271lCixm();
                        Iterator it4 = listM42275qkFVOXoB.iterator();
                        while (it4.hasNext()) {
                            zzaeVar.m42273DjtfZsNJMl(i, (zzao) it4.next());
                            i++;
                        }
                    }
                    return zzaeVar;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    zzh.m42596zyhKqkFVOX("every", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX12 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (!(zzaoVarM42492zyhKqkFVOX12 instanceof zzan)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (zzaeVar.m42274RSAaYbLdHgwGP() == 0) {
                        return zzao.f46134xm;
                    }
                    return m42304ixm(zzaeVar, zzgVar, (zzan) zzaoVarM42492zyhKqkFVOX12, Boolean.FALSE, Boolean.TRUE).m42274RSAaYbLdHgwGP() != zzaeVar.m42274RSAaYbLdHgwGP() ? zzao.f46130sNJMlCixm : zzao.f46134xm;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    zzh.m42596zyhKqkFVOX("shift", 0, list);
                    if (zzaeVar.m42274RSAaYbLdHgwGP() == 0) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    zzao zzaoVarM42285OXoBRSAaYbL2 = zzaeVar.m42285OXoBRSAaYbL(0);
                    zzaeVar.m42272sNJMlCixm(0);
                    return zzaoVarM42285OXoBRSAaYbL2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    zzh.m42594ixm("slice", 2, list);
                    if (list.isEmpty()) {
                        return zzaeVar.mo42286zyhKqkFVOX();
                    }
                    double dM42274RSAaYbLdHgwGP3 = zzaeVar.m42274RSAaYbLdHgwGP();
                    double dM42593lCixm = zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue());
                    double dMax = dM42593lCixm < 0.0d ? Math.max(dM42593lCixm + dM42274RSAaYbLdHgwGP3, 0.0d) : Math.min(dM42593lCixm, dM42274RSAaYbLdHgwGP3);
                    if (list.size() == 2) {
                        double dM42593lCixm2 = zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue());
                        dM42274RSAaYbLdHgwGP3 = dM42593lCixm2 < 0.0d ? Math.max(dM42274RSAaYbLdHgwGP3 + dM42593lCixm2, 0.0d) : Math.min(dM42274RSAaYbLdHgwGP3, dM42593lCixm2);
                    }
                    zzae zzaeVar8 = new zzae();
                    for (int i5 = (int) dMax; i5 < dM42274RSAaYbLdHgwGP3; i5++) {
                        zzaeVar8.m42273DjtfZsNJMl(zzaeVar8.m42274RSAaYbLdHgwGP(), zzaeVar.m42285OXoBRSAaYbL(i5));
                    }
                    return zzaeVar8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return m42303EcrQTnpuWeUzy(zzaeVar, zzgVar, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    zzh.m42596zyhKqkFVOX("reverse", 0, list);
                    int iM42274RSAaYbLdHgwGP6 = zzaeVar.m42274RSAaYbLdHgwGP();
                    if (iM42274RSAaYbLdHgwGP6 != 0) {
                        while (i < iM42274RSAaYbLdHgwGP6 / 2) {
                            if (zzaeVar.m42276ixm(i)) {
                                zzao zzaoVarM42285OXoBRSAaYbL3 = zzaeVar.m42285OXoBRSAaYbL(i);
                                zzaeVar.m42273DjtfZsNJMl(i, null);
                                int i6 = (iM42274RSAaYbLdHgwGP6 - 1) - i;
                                if (zzaeVar.m42276ixm(i6)) {
                                    zzaeVar.m42273DjtfZsNJMl(i, zzaeVar.m42285OXoBRSAaYbL(i6));
                                }
                                zzaeVar.m42273DjtfZsNJMl(i6, zzaoVarM42285OXoBRSAaYbL3);
                            }
                            i++;
                        }
                    }
                    return zzaeVar;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    zzh.m42594ixm("indexOf", 2, list);
                    zzao zzaoVarM42492zyhKqkFVOX13 = zzao.f46136zyhKqkFVOX;
                    if (!list.isEmpty()) {
                        zzaoVarM42492zyhKqkFVOX13 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dM42593lCixm3 = zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue());
                        if (dM42593lCixm3 >= zzaeVar.m42274RSAaYbLdHgwGP()) {
                            return new zzah(dValueOf);
                        }
                        dM42274RSAaYbLdHgwGP2 = dM42593lCixm3 < 0.0d ? ((double) zzaeVar.m42274RSAaYbLdHgwGP()) + dM42593lCixm3 : dM42593lCixm3;
                    }
                    Iterator itM42280zyhKq6 = zzaeVar.m42280zyhKq();
                    while (itM42280zyhKq6.hasNext()) {
                        int iIntValue2 = ((Integer) itM42280zyhKq6.next()).intValue();
                        double d = iIntValue2;
                        if (d >= dM42274RSAaYbLdHgwGP2 && zzh.m42598jtfZsNJMlC(zzaeVar.m42285OXoBRSAaYbL(iIntValue2), zzaoVarM42492zyhKqkFVOX13)) {
                            return new zzah(Double.valueOf(d));
                        }
                    }
                    return new zzah(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }
}
