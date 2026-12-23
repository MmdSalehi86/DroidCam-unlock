package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzax extends zzav {
    public zzax() {
        this.f46144zyhKqkFVOX.add(zzbk.EQUALS);
        this.f46144zyhKqkFVOX.add(zzbk.GREATER_THAN);
        this.f46144zyhKqkFVOX.add(zzbk.GREATER_THAN_EQUALS);
        this.f46144zyhKqkFVOX.add(zzbk.IDENTITY_EQUALS);
        this.f46144zyhKqkFVOX.add(zzbk.IDENTITY_NOT_EQUALS);
        this.f46144zyhKqkFVOX.add(zzbk.LESS_THAN);
        this.f46144zyhKqkFVOX.add(zzbk.LESS_THAN_EQUALS);
        this.f46144zyhKqkFVOX.add(zzbk.NOT_EQUALS);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m42299RSAaYb(zzao zzaoVar, zzao zzaoVar2) {
        if (zzaoVar.getClass().equals(zzaoVar2.getClass())) {
            if ((zzaoVar instanceof zzat) || (zzaoVar instanceof zzam)) {
                return true;
            }
            if (zzaoVar instanceof zzah) {
                return (Double.isNaN(zzaoVar.mo42284qkFVOXoBRSAaY().doubleValue()) || Double.isNaN(zzaoVar2.mo42284qkFVOXoBRSAaY().doubleValue()) || zzaoVar.mo42284qkFVOXoBRSAaY().doubleValue() != zzaoVar2.mo42284qkFVOXoBRSAaY().doubleValue()) ? false : true;
            }
            if (zzaoVar instanceof zzas) {
                return zzaoVar.zzc().equals(zzaoVar2.zzc());
            }
            if (zzaoVar instanceof zzaf) {
                return zzaoVar.mo42278ixm().equals(zzaoVar2.mo42278ixm());
            }
            return zzaoVar == zzaoVar2;
        }
        if (((zzaoVar instanceof zzat) || (zzaoVar instanceof zzam)) && ((zzaoVar2 instanceof zzat) || (zzaoVar2 instanceof zzam))) {
            return true;
        }
        boolean z = zzaoVar instanceof zzah;
        if (z && (zzaoVar2 instanceof zzas)) {
            return m42299RSAaYb(zzaoVar, new zzah(zzaoVar2.mo42284qkFVOXoBRSAaY()));
        }
        boolean z2 = zzaoVar instanceof zzas;
        if (z2 && (zzaoVar2 instanceof zzah)) {
            return m42299RSAaYb(new zzah(zzaoVar.mo42284qkFVOXoBRSAaY()), zzaoVar2);
        }
        if (zzaoVar instanceof zzaf) {
            return m42299RSAaYb(new zzah(zzaoVar.mo42284qkFVOXoBRSAaY()), zzaoVar2);
        }
        if (zzaoVar2 instanceof zzaf) {
            return m42299RSAaYb(zzaoVar, new zzah(zzaoVar2.mo42284qkFVOXoBRSAaY()));
        }
        if ((z2 || z) && (zzaoVar2 instanceof zzak)) {
            return m42299RSAaYb(zzaoVar, new zzas(zzaoVar2.zzc()));
        }
        if ((zzaoVar instanceof zzak) && ((zzaoVar2 instanceof zzas) || (zzaoVar2 instanceof zzah))) {
            return m42299RSAaYb(new zzas(zzaoVar.zzc()), zzaoVar2);
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m42300ixm(zzao zzaoVar, zzao zzaoVar2) {
        if (zzaoVar instanceof zzak) {
            zzaoVar = new zzas(zzaoVar.zzc());
        }
        if (zzaoVar2 instanceof zzak) {
            zzaoVar2 = new zzas(zzaoVar2.zzc());
        }
        if ((zzaoVar instanceof zzas) && (zzaoVar2 instanceof zzas)) {
            return zzaoVar.zzc().compareTo(zzaoVar2.zzc()) < 0;
        }
        double dDoubleValue = zzaoVar.mo42284qkFVOXoBRSAaY().doubleValue();
        double dDoubleValue2 = zzaoVar2.mo42284qkFVOXoBRSAaY().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m42301oBRSAaY(zzao zzaoVar, zzao zzaoVar2) {
        if (zzaoVar instanceof zzak) {
            zzaoVar = new zzas(zzaoVar.zzc());
        }
        if (zzaoVar2 instanceof zzak) {
            zzaoVar2 = new zzas(zzaoVar2.zzc());
        }
        return (((zzaoVar instanceof zzas) && (zzaoVar2 instanceof zzas)) || !(Double.isNaN(zzaoVar.mo42284qkFVOXoBRSAaY().doubleValue()) || Double.isNaN(zzaoVar2.mo42284qkFVOXoBRSAaY().doubleValue()))) && !m42300ixm(zzaoVar2, zzaoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        boolean zM42299RSAaYb;
        boolean zM42299RSAaYb2;
        zzh.m42596zyhKqkFVOX(zzh.m42600oBRSAaY(str).name(), 2, list);
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zM42299RSAaYb2 = m42299RSAaYb(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
            } else if (iOrdinal == 42) {
                zM42299RSAaYb = m42300ixm(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zM42299RSAaYb = m42300ixm(zzaoVarM42492zyhKqkFVOX2, zzaoVarM42492zyhKqkFVOX);
                        break;
                    case 38:
                        zM42299RSAaYb = m42301oBRSAaY(zzaoVarM42492zyhKqkFVOX2, zzaoVarM42492zyhKqkFVOX);
                        break;
                    case 39:
                        zM42299RSAaYb = zzh.m42598jtfZsNJMlC(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
                        break;
                    case 40:
                        zM42299RSAaYb2 = zzh.m42598jtfZsNJMlC(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
                        break;
                    default:
                        return super.m42296EcrQTnpuWeUzy(str);
                }
            } else {
                zM42299RSAaYb = m42301oBRSAaY(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
            }
            zM42299RSAaYb = !zM42299RSAaYb2;
        } else {
            zM42299RSAaYb = m42299RSAaYb(zzaoVarM42492zyhKqkFVOX, zzaoVarM42492zyhKqkFVOX2);
        }
        return zM42299RSAaYb ? zzao.f46134xm : zzao.f46130sNJMlCixm;
    }
}
