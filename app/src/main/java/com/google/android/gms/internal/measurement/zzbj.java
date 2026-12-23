package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbj extends zzav {
    public zzbj() {
        this.f46144zyhKqkFVOX.add(zzbk.ASSIGN);
        this.f46144zyhKqkFVOX.add(zzbk.CONST);
        this.f46144zyhKqkFVOX.add(zzbk.CREATE_ARRAY);
        this.f46144zyhKqkFVOX.add(zzbk.CREATE_OBJECT);
        this.f46144zyhKqkFVOX.add(zzbk.EXPRESSION_LIST);
        this.f46144zyhKqkFVOX.add(zzbk.GET);
        this.f46144zyhKqkFVOX.add(zzbk.GET_INDEX);
        this.f46144zyhKqkFVOX.add(zzbk.GET_PROPERTY);
        this.f46144zyhKqkFVOX.add(zzbk.NULL);
        this.f46144zyhKqkFVOX.add(zzbk.SET_PROPERTY);
        this.f46144zyhKqkFVOX.add(zzbk.TYPEOF);
        this.f46144zyhKqkFVOX.add(zzbk.UNDEFINED);
        this.f46144zyhKqkFVOX.add(zzbk.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        String str2;
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            zzh.m42596zyhKqkFVOX(zzbk.ASSIGN.name(), 2, list);
            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            if (!(zzaoVarM42492zyhKqkFVOX instanceof zzas)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", zzaoVarM42492zyhKqkFVOX.getClass().getCanonicalName()));
            }
            if (!zzgVar.m42489RSAaYb(zzaoVarM42492zyhKqkFVOX.zzc())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", zzaoVarM42492zyhKqkFVOX.zzc()));
            }
            zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            zzgVar.m42495oBRSAaY(zzaoVarM42492zyhKqkFVOX.zzc(), zzaoVarM42492zyhKqkFVOX2);
            return zzaoVarM42492zyhKqkFVOX2;
        }
        if (iOrdinal == 14) {
            zzh.m42589EcrQTnpuWeUzy(zzbk.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                zzao zzaoVarM42492zyhKqkFVOX3 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(i2));
                if (!(zzaoVarM42492zyhKqkFVOX3 instanceof zzas)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", zzaoVarM42492zyhKqkFVOX3.getClass().getCanonicalName()));
                }
                zzgVar.m42494qkFVOXoBRSAaY(zzaoVarM42492zyhKqkFVOX3.zzc(), zzgVar.m42492zyhKqkFVOX((zzao) list.get(i2 + 1)));
            }
            return zzao.f46136zyhKqkFVOX;
        }
        if (iOrdinal == 24) {
            zzh.m42589EcrQTnpuWeUzy(zzbk.EXPRESSION_LIST.name(), 1, list);
            zzao zzaoVarM42492zyhKqkFVOX4 = zzao.f46136zyhKqkFVOX;
            while (i < list.size()) {
                zzaoVarM42492zyhKqkFVOX4 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(i));
                if (zzaoVarM42492zyhKqkFVOX4 instanceof zzag) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return zzaoVarM42492zyhKqkFVOX4;
        }
        if (iOrdinal == 33) {
            zzh.m42596zyhKqkFVOX(zzbk.GET.name(), 1, list);
            zzao zzaoVarM42492zyhKqkFVOX5 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            if (zzaoVarM42492zyhKqkFVOX5 instanceof zzas) {
                return zzgVar.m42491puWeUzyhK(zzaoVarM42492zyhKqkFVOX5.zzc());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", zzaoVarM42492zyhKqkFVOX5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            zzh.m42596zyhKqkFVOX(zzbk.NULL.name(), 0, list);
            return zzao.f46135OXoBRSAaYbL;
        }
        if (iOrdinal == 58) {
            zzh.m42596zyhKqkFVOX(zzbk.SET_PROPERTY.name(), 3, list);
            zzao zzaoVarM42492zyhKqkFVOX6 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            zzao zzaoVarM42492zyhKqkFVOX7 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            zzao zzaoVarM42492zyhKqkFVOX8 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
            if (zzaoVarM42492zyhKqkFVOX6 == zzao.f46136zyhKqkFVOX || zzaoVarM42492zyhKqkFVOX6 == zzao.f46135OXoBRSAaYbL) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", zzaoVarM42492zyhKqkFVOX7.zzc(), zzaoVarM42492zyhKqkFVOX6.zzc()));
            }
            if ((zzaoVarM42492zyhKqkFVOX6 instanceof zzae) && (zzaoVarM42492zyhKqkFVOX7 instanceof zzah)) {
                ((zzae) zzaoVarM42492zyhKqkFVOX6).m42273DjtfZsNJMl(zzaoVarM42492zyhKqkFVOX7.mo42284qkFVOXoBRSAaY().intValue(), zzaoVarM42492zyhKqkFVOX8);
                return zzaoVarM42492zyhKqkFVOX8;
            }
            if (!(zzaoVarM42492zyhKqkFVOX6 instanceof zzak)) {
                return zzaoVarM42492zyhKqkFVOX8;
            }
            ((zzak) zzaoVarM42492zyhKqkFVOX6).mo42282jtfZsNJMlC(zzaoVarM42492zyhKqkFVOX7.zzc(), zzaoVarM42492zyhKqkFVOX8);
            return zzaoVarM42492zyhKqkFVOX8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new zzae();
            }
            zzae zzaeVar = new zzae();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzao zzaoVarM42492zyhKqkFVOX9 = zzgVar.m42492zyhKqkFVOX((zzao) it.next());
                if (zzaoVarM42492zyhKqkFVOX9 instanceof zzag) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                zzaeVar.m42273DjtfZsNJMl(i, zzaoVarM42492zyhKqkFVOX9);
                i++;
            }
            return zzaeVar;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new zzal();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            zzal zzalVar = new zzal();
            while (i < list.size() - 1) {
                zzao zzaoVarM42492zyhKqkFVOX10 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(i));
                zzao zzaoVarM42492zyhKqkFVOX11 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(i + 1));
                if ((zzaoVarM42492zyhKqkFVOX10 instanceof zzag) || (zzaoVarM42492zyhKqkFVOX11 instanceof zzag)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                zzalVar.mo42282jtfZsNJMlC(zzaoVarM42492zyhKqkFVOX10.zzc(), zzaoVarM42492zyhKqkFVOX11);
                i += 2;
            }
            return zzalVar;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            zzh.m42596zyhKqkFVOX(zzbk.GET_PROPERTY.name(), 2, list);
            zzao zzaoVarM42492zyhKqkFVOX12 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            zzao zzaoVarM42492zyhKqkFVOX13 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            if ((zzaoVarM42492zyhKqkFVOX12 instanceof zzae) && zzh.m42591RSAaYb(zzaoVarM42492zyhKqkFVOX13)) {
                return ((zzae) zzaoVarM42492zyhKqkFVOX12).m42285OXoBRSAaYbL(zzaoVarM42492zyhKqkFVOX13.mo42284qkFVOXoBRSAaY().intValue());
            }
            if (zzaoVarM42492zyhKqkFVOX12 instanceof zzak) {
                return ((zzak) zzaoVarM42492zyhKqkFVOX12).mo42279MlCixm(zzaoVarM42492zyhKqkFVOX13.zzc());
            }
            if (zzaoVarM42492zyhKqkFVOX12 instanceof zzas) {
                if ("length".equals(zzaoVarM42492zyhKqkFVOX13.zzc())) {
                    return new zzah(Double.valueOf(zzaoVarM42492zyhKqkFVOX12.zzc().length()));
                }
                if (zzh.m42591RSAaYb(zzaoVarM42492zyhKqkFVOX13) && zzaoVarM42492zyhKqkFVOX13.mo42284qkFVOXoBRSAaY().doubleValue() < zzaoVarM42492zyhKqkFVOX12.zzc().length()) {
                    return new zzas(String.valueOf(zzaoVarM42492zyhKqkFVOX12.zzc().charAt(zzaoVarM42492zyhKqkFVOX13.mo42284qkFVOXoBRSAaY().intValue())));
                }
            }
            return zzao.f46136zyhKqkFVOX;
        }
        switch (iOrdinal) {
            case 62:
                zzh.m42596zyhKqkFVOX(zzbk.TYPEOF.name(), 1, list);
                zzao zzaoVarM42492zyhKqkFVOX14 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                if (zzaoVarM42492zyhKqkFVOX14 instanceof zzat) {
                    str2 = "undefined";
                } else if (zzaoVarM42492zyhKqkFVOX14 instanceof zzaf) {
                    str2 = "boolean";
                } else if (zzaoVarM42492zyhKqkFVOX14 instanceof zzah) {
                    str2 = "number";
                } else if (zzaoVarM42492zyhKqkFVOX14 instanceof zzas) {
                    str2 = "string";
                } else if (zzaoVarM42492zyhKqkFVOX14 instanceof zzan) {
                    str2 = "function";
                } else {
                    if ((zzaoVarM42492zyhKqkFVOX14 instanceof zzap) || (zzaoVarM42492zyhKqkFVOX14 instanceof zzag)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", zzaoVarM42492zyhKqkFVOX14));
                    }
                    str2 = "object";
                }
                return new zzas(str2);
            case 63:
                zzh.m42596zyhKqkFVOX(zzbk.UNDEFINED.name(), 0, list);
                return zzao.f46136zyhKqkFVOX;
            case 64:
                zzh.m42589EcrQTnpuWeUzy(zzbk.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    zzao zzaoVarM42492zyhKqkFVOX15 = zzgVar.m42492zyhKqkFVOX((zzao) it2.next());
                    if (!(zzaoVarM42492zyhKqkFVOX15 instanceof zzas)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", zzaoVarM42492zyhKqkFVOX15.getClass().getCanonicalName()));
                    }
                    zzgVar.m42493jtfZsNJMlC(zzaoVarM42492zyhKqkFVOX15.zzc(), zzao.f46136zyhKqkFVOX);
                }
                return zzao.f46136zyhKqkFVOX;
            default:
                return super.m42296EcrQTnpuWeUzy(str);
        }
    }
}
