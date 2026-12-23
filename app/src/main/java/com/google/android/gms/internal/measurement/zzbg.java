package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbg extends zzav {
    public zzbg() {
        this.f46144zyhKqkFVOX.add(zzbk.FOR_IN);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_IN_CONST);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_IN_LET);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_LET);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_OF);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_OF_CONST);
        this.f46144zyhKqkFVOX.add(zzbk.FOR_OF_LET);
        this.f46144zyhKqkFVOX.add(zzbk.WHILE);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzao m42307RSAaYb(zzbe zzbeVar, zzao zzaoVar, zzao zzaoVar2) {
        if (zzaoVar instanceof Iterable) {
            return m42309oBRSAaY(zzbeVar, ((Iterable) zzaoVar).iterator(), zzaoVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzao m42308ixm(zzbe zzbeVar, zzao zzaoVar, zzao zzaoVar2) {
        return m42309oBRSAaY(zzbeVar, zzaoVar.mo42269RSAaYb(), zzaoVar2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzao m42309oBRSAaY(zzbe zzbeVar, Iterator it, zzao zzaoVar) {
        if (it != null) {
            while (it.hasNext()) {
                zzao zzaoVarM42488EcrQTnpuWeUzy = zzbeVar.mo42306zyhKqkFVOX((zzao) it.next()).m42488EcrQTnpuWeUzy((zzae) zzaoVar);
                if (zzaoVarM42488EcrQTnpuWeUzy instanceof zzag) {
                    zzag zzagVar = (zzag) zzaoVarM42488EcrQTnpuWeUzy;
                    if ("break".equals(zzagVar.m42287EcrQTnpuWeUzy())) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    if ("return".equals(zzagVar.m42287EcrQTnpuWeUzy())) {
                        return zzagVar;
                    }
                }
            }
        }
        return zzao.f46136zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        if (iOrdinal == 65) {
            zzh.m42596zyhKqkFVOX(zzbk.WHILE.name(), 4, list);
            zzao zzaoVar = (zzao) list.get(0);
            zzao zzaoVar2 = (zzao) list.get(1);
            zzao zzaoVar3 = (zzao) list.get(2);
            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(3));
            if (zzgVar.m42492zyhKqkFVOX(zzaoVar3).mo42278ixm().booleanValue()) {
                zzao zzaoVarM42488EcrQTnpuWeUzy = zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX);
                if (zzaoVarM42488EcrQTnpuWeUzy instanceof zzag) {
                    zzag zzagVar = (zzag) zzaoVarM42488EcrQTnpuWeUzy;
                    if ("break".equals(zzagVar.m42287EcrQTnpuWeUzy())) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    if ("return".equals(zzagVar.m42287EcrQTnpuWeUzy())) {
                        return zzagVar;
                    }
                }
            }
            while (zzgVar.m42492zyhKqkFVOX(zzaoVar).mo42278ixm().booleanValue()) {
                zzao zzaoVarM42488EcrQTnpuWeUzy2 = zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX);
                if (zzaoVarM42488EcrQTnpuWeUzy2 instanceof zzag) {
                    zzag zzagVar2 = (zzag) zzaoVarM42488EcrQTnpuWeUzy2;
                    if ("break".equals(zzagVar2.m42287EcrQTnpuWeUzy())) {
                        return zzao.f46136zyhKqkFVOX;
                    }
                    if ("return".equals(zzagVar2.m42287EcrQTnpuWeUzy())) {
                        return zzagVar2;
                    }
                }
                zzgVar.m42492zyhKqkFVOX(zzaoVar2);
            }
            return zzao.f46136zyhKqkFVOX;
        }
        switch (iOrdinal) {
            case 26:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return m42308ixm(new zzbf(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            case 27:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return m42308ixm(new zzbc(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            case 28:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return m42308ixm(new zzbd(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            case 29:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_LET.name(), 4, list);
                zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                if (!(zzaoVarM42492zyhKqkFVOX2 instanceof zzae)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                zzae zzaeVar = (zzae) zzaoVarM42492zyhKqkFVOX2;
                zzao zzaoVar4 = (zzao) list.get(1);
                zzao zzaoVar5 = (zzao) list.get(2);
                zzao zzaoVarM42492zyhKqkFVOX3 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(3));
                zzg zzgVarM42490ixm = zzgVar.m42490ixm();
                for (int i = 0; i < zzaeVar.m42274RSAaYbLdHgwGP(); i++) {
                    String strZzc = zzaeVar.m42285OXoBRSAaYbL(i).zzc();
                    zzgVarM42490ixm.m42495oBRSAaY(strZzc, zzgVar.m42491puWeUzyhK(strZzc));
                }
                while (zzgVar.m42492zyhKqkFVOX(zzaoVar4).mo42278ixm().booleanValue()) {
                    zzao zzaoVarM42488EcrQTnpuWeUzy3 = zzgVar.m42488EcrQTnpuWeUzy((zzae) zzaoVarM42492zyhKqkFVOX3);
                    if (zzaoVarM42488EcrQTnpuWeUzy3 instanceof zzag) {
                        zzag zzagVar3 = (zzag) zzaoVarM42488EcrQTnpuWeUzy3;
                        if ("break".equals(zzagVar3.m42287EcrQTnpuWeUzy())) {
                            return zzao.f46136zyhKqkFVOX;
                        }
                        if ("return".equals(zzagVar3.m42287EcrQTnpuWeUzy())) {
                            return zzagVar3;
                        }
                    }
                    zzg zzgVarM42490ixm2 = zzgVar.m42490ixm();
                    for (int i2 = 0; i2 < zzaeVar.m42274RSAaYbLdHgwGP(); i2++) {
                        String strZzc2 = zzaeVar.m42285OXoBRSAaYbL(i2).zzc();
                        zzgVarM42490ixm2.m42495oBRSAaY(strZzc2, zzgVarM42490ixm.m42491puWeUzyhK(strZzc2));
                    }
                    zzgVarM42490ixm2.m42492zyhKqkFVOX(zzaoVar5);
                    zzgVarM42490ixm = zzgVarM42490ixm2;
                }
                return zzao.f46136zyhKqkFVOX;
            case 30:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return m42307RSAaYb(new zzbf(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            case 31:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return m42307RSAaYb(new zzbc(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            case 32:
                zzh.m42596zyhKqkFVOX(zzbk.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return m42307RSAaYb(new zzbd(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)), zzgVar.m42492zyhKqkFVOX((zzao) list.get(2)));
            default:
                return super.m42296EcrQTnpuWeUzy(str);
        }
    }
}
