package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzay extends zzav {
    public zzay() {
        this.f46144zyhKqkFVOX.add(zzbk.APPLY);
        this.f46144zyhKqkFVOX.add(zzbk.BLOCK);
        this.f46144zyhKqkFVOX.add(zzbk.BREAK);
        this.f46144zyhKqkFVOX.add(zzbk.CASE);
        this.f46144zyhKqkFVOX.add(zzbk.DEFAULT);
        this.f46144zyhKqkFVOX.add(zzbk.CONTINUE);
        this.f46144zyhKqkFVOX.add(zzbk.f46215Cixm);
        this.f46144zyhKqkFVOX.add(zzbk.FN);
        this.f46144zyhKqkFVOX.add(zzbk.IF);
        this.f46144zyhKqkFVOX.add(zzbk.QUOTE);
        this.f46144zyhKqkFVOX.add(zzbk.RETURN);
        this.f46144zyhKqkFVOX.add(zzbk.SWITCH);
        this.f46144zyhKqkFVOX.add(zzbk.TERNARY);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzao m42302ixm(zzg zzgVar, List list) {
        zzh.m42589EcrQTnpuWeUzy(zzbk.FN.name(), 2, list);
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
        if (!(zzaoVarM42492zyhKqkFVOX2 instanceof zzae)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", zzaoVarM42492zyhKqkFVOX2.getClass().getCanonicalName()));
        }
        List listM42275qkFVOXoB = ((zzae) zzaoVarM42492zyhKqkFVOX2).m42275qkFVOXoB();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new zzan(zzaoVarM42492zyhKqkFVOX.zzc(), listM42275qkFVOXoB, arrayList, zzgVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        if (iOrdinal == 2) {
            zzh.m42596zyhKqkFVOX(zzbk.APPLY.name(), 3, list);
            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            String strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).zzc();
            zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
            if (!(zzaoVarM42492zyhKqkFVOX2 instanceof zzae)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", zzaoVarM42492zyhKqkFVOX2.getClass().getCanonicalName()));
            }
            if (strZzc.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return zzaoVarM42492zyhKqkFVOX.mo42268DjtfZs(strZzc, zzgVar, ((zzae) zzaoVarM42492zyhKqkFVOX2).m42275qkFVOXoB());
        }
        if (iOrdinal == 15) {
            zzh.m42596zyhKqkFVOX(zzbk.BREAK.name(), 0, list);
            return zzao.f46131DjtfZsNJMl;
        }
        if (iOrdinal == 25) {
            return m42302ixm(zzgVar, list);
        }
        if (iOrdinal == 41) {
            zzh.m42589EcrQTnpuWeUzy(zzbk.IF.name(), 2, list);
            zzao zzaoVarM42492zyhKqkFVOX3 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            zzao zzaoVarM42492zyhKqkFVOX4 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            zzao zzaoVarM42492zyhKqkFVOX5 = list.size() > 2 ? zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)) : null;
            zzao zzaoVar = zzao.f46136zyhKqkFVOX;
            zzao zzaoVarM42488EcrQTnpuWeUzy = zzaoVarM42492zyhKqkFVOX3.mo42278ixm().booleanValue() ? zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX4) : zzaoVarM42492zyhKqkFVOX5 != null ? zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX5) : zzaoVar;
            return true != (zzaoVarM42488EcrQTnpuWeUzy instanceof zzag) ? zzaoVar : zzaoVarM42488EcrQTnpuWeUzy;
        }
        if (iOrdinal == 54) {
            return new zzae(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return zzao.f46129lCixm;
            }
            zzh.m42596zyhKqkFVOX(zzbk.RETURN.name(), 1, list);
            return new zzag("return", zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                zzh.m42589EcrQTnpuWeUzy(zzbk.f46215Cixm.name(), 2, list);
                zzan zzanVar = (zzan) m42302ixm(zzgVar, list);
                if (zzanVar.m42289EcrQTnpuWeUzy() == null) {
                    zzgVar.m42495oBRSAaY("", zzanVar);
                    return zzanVar;
                }
                zzgVar.m42495oBRSAaY(zzanVar.m42289EcrQTnpuWeUzy(), zzanVar);
                return zzanVar;
            }
            if (iOrdinal == 60) {
                zzh.m42596zyhKqkFVOX(zzbk.SWITCH.name(), 3, list);
                zzao zzaoVarM42492zyhKqkFVOX6 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                zzao zzaoVarM42492zyhKqkFVOX7 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
                zzao zzaoVarM42492zyhKqkFVOX8 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
                if (!(zzaoVarM42492zyhKqkFVOX7 instanceof zzae)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(zzaoVarM42492zyhKqkFVOX8 instanceof zzae)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                zzae zzaeVar = (zzae) zzaoVarM42492zyhKqkFVOX7;
                zzae zzaeVar2 = (zzae) zzaoVarM42492zyhKqkFVOX8;
                boolean z = false;
                for (int i = 0; i < zzaeVar.m42274RSAaYbLdHgwGP(); i++) {
                    if (z || zzaoVarM42492zyhKqkFVOX6.equals(zzgVar.m42492zyhKqkFVOX(zzaeVar.m42285OXoBRSAaYbL(i)))) {
                        zzao zzaoVarM42492zyhKqkFVOX9 = zzgVar.m42492zyhKqkFVOX(zzaeVar2.m42285OXoBRSAaYbL(i));
                        if (zzaoVarM42492zyhKqkFVOX9 instanceof zzag) {
                            return ((zzag) zzaoVarM42492zyhKqkFVOX9).m42287EcrQTnpuWeUzy().equals("break") ? zzao.f46136zyhKqkFVOX : zzaoVarM42492zyhKqkFVOX9;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (zzaeVar.m42274RSAaYbLdHgwGP() + 1 == zzaeVar2.m42274RSAaYbLdHgwGP()) {
                    zzao zzaoVarM42492zyhKqkFVOX10 = zzgVar.m42492zyhKqkFVOX(zzaeVar2.m42285OXoBRSAaYbL(zzaeVar.m42274RSAaYbLdHgwGP()));
                    if (zzaoVarM42492zyhKqkFVOX10 instanceof zzag) {
                        String strM42287EcrQTnpuWeUzy = ((zzag) zzaoVarM42492zyhKqkFVOX10).m42287EcrQTnpuWeUzy();
                        if (strM42287EcrQTnpuWeUzy.equals("return") || strM42287EcrQTnpuWeUzy.equals("continue")) {
                            return zzaoVarM42492zyhKqkFVOX10;
                        }
                    }
                }
                return zzao.f46136zyhKqkFVOX;
            }
            if (iOrdinal == 61) {
                zzh.m42596zyhKqkFVOX(zzbk.TERNARY.name(), 3, list);
                return zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42278ixm().booleanValue() ? zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)) : zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return zzgVar.m42490ixm().m42488EcrQTnpuWeUzy(new zzae(list));
                case 12:
                    zzh.m42596zyhKqkFVOX(zzbk.BREAK.name(), 0, list);
                    return zzao.f46132ixm;
                case 13:
                    break;
                default:
                    return super.m42296EcrQTnpuWeUzy(str);
            }
        }
        if (list.isEmpty()) {
            return zzao.f46136zyhKqkFVOX;
        }
        zzao zzaoVarM42492zyhKqkFVOX11 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        return zzaoVarM42492zyhKqkFVOX11 instanceof zzae ? zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX11) : zzao.f46136zyhKqkFVOX;
    }
}
