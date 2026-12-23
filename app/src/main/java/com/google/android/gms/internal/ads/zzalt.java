package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzalt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m29659EcrQTnpuWeUzy(int i, zzagr zzagrVar, zzt zztVar) {
        if (i == 1 && zzagrVar.m29434EcrQTnpuWeUzy()) {
            zztVar.m40833fZsNJMl(zzagrVar.f26747zyhKqkFVOX);
            zztVar.m40874YbLdHgwGPDjtfZsN(zzagrVar.f26746EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzajt m29660RSAaYb(int i, String str, zzet zzetVar) {
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        if (zzetVar.m35138EcrQTnpuWeUzy() == 1684108385) {
            zzetVar.m35152XoBRSAaYbLdHgw(8);
            return new zzajt(str, null, zzgwm.m37563zyhKqkFVOX(zzetVar.m35139DjtfZs(iM35138EcrQTnpuWeUzy - 16)));
        }
        zzeg.m34738ixm("MetadataUtil", "Failed to parse text attribute: ".concat(zzfz.m36594zyhKqkFVOX(i)));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0281 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:9:0x0030, B:11:0x003b, B:15:0x004a, B:18:0x0056, B:21:0x0063, B:24:0x0070, B:27:0x007d, B:30:0x008b, B:32:0x0097, B:40:0x00b2, B:41:0x00d0, B:42:0x00e2, B:45:0x00ee, B:48:0x00fb, B:51:0x0108, B:54:0x0115, B:57:0x0122, B:60:0x012f, B:63:0x013c, B:66:0x0149, B:69:0x0156, B:72:0x0163, B:76:0x0174, B:78:0x017a, B:80:0x018e, B:81:0x0195, B:83:0x019c, B:88:0x01a7, B:93:0x01b3, B:137:0x0281, B:94:0x01c8, B:96:0x01cf, B:98:0x01db, B:99:0x01ef, B:112:0x0219, B:115:0x0226, B:118:0x0233, B:121:0x0240, B:124:0x024c, B:127:0x0258, B:130:0x0262, B:133:0x026e, B:136:0x027a, B:138:0x029e, B:139:0x02a5), top: B:144:0x0022 }] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzao m29661ixm(zzet zzetVar) {
        String str;
        zzao zzajeVar;
        int iM35140lCixm = zzetVar.m35140lCixm() + zzetVar.m35138EcrQTnpuWeUzy();
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        int i = (iM35138EcrQTnpuWeUzy >> 24) & 255;
        zzao zzaoVarM29660RSAaYb = null;
        try {
            if (i == 169 || i == 253) {
                int i2 = iM35138EcrQTnpuWeUzy & 16777215;
                if (i2 == 6516084) {
                    int iM35138EcrQTnpuWeUzy2 = zzetVar.m35138EcrQTnpuWeUzy();
                    if (zzetVar.m35138EcrQTnpuWeUzy() == 1684108385) {
                        zzetVar.m35152XoBRSAaYbLdHgw(8);
                        String strM35139DjtfZs = zzetVar.m35139DjtfZs(iM35138EcrQTnpuWeUzy2 - 16);
                        zzaoVarM29660RSAaYb = new zzaji("und", strM35139DjtfZs, strM35139DjtfZs);
                    } else {
                        zzeg.m34738ixm("MetadataUtil", "Failed to parse comment attribute: ".concat(zzfz.m36594zyhKqkFVOX(iM35138EcrQTnpuWeUzy)));
                    }
                } else if (i2 == 7233901 || i2 == 7631467) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TIT2", zzetVar);
                } else if (i2 == 6516589 || i2 == 7828084) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TCOM", zzetVar);
                } else if (i2 == 6578553) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TDRC", zzetVar);
                } else if (i2 == 4280916) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TPE1", zzetVar);
                } else if (i2 == 7630703) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TSSE", zzetVar);
                } else if (i2 == 6384738) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TALB", zzetVar);
                } else if (i2 == 7108978) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "USLT", zzetVar);
                } else if (i2 == 6776174) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TCON", zzetVar);
                } else if (i2 == 6779504) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "TIT1", zzetVar);
                } else if (i2 == 7173742) {
                    zzaoVarM29660RSAaYb = m29660RSAaYb(iM35138EcrQTnpuWeUzy, "MVNM", zzetVar);
                } else if (i2 == 7173737) {
                    zzaoVarM29660RSAaYb = m29665oBRSAaY(iM35138EcrQTnpuWeUzy, "MVIN", zzetVar, true, false);
                } else {
                    String strM36594zyhKqkFVOX = zzfz.m36594zyhKqkFVOX(iM35138EcrQTnpuWeUzy);
                    StringBuilder sb = new StringBuilder(strM36594zyhKqkFVOX.length() + 32);
                    sb.append("Skipped unknown metadata entry: ");
                    sb.append(strM36594zyhKqkFVOX);
                    zzeg.m34739zyhKqkFVOX("MetadataUtil", sb.toString());
                }
            } else if (iM35138EcrQTnpuWeUzy == 1735291493) {
                String strM29530zyhKqkFVOX = zzajp.m29530zyhKqkFVOX(m29663jtfZsNJMlC(zzetVar) - 1);
                if (strM29530zyhKqkFVOX != null) {
                    zzajeVar = new zzajt("TCON", null, zzgwm.m37563zyhKqkFVOX(strM29530zyhKqkFVOX));
                    zzaoVarM29660RSAaYb = zzajeVar;
                } else {
                    zzeg.m34738ixm("MetadataUtil", "Failed to parse standard genre code");
                }
            } else if (iM35138EcrQTnpuWeUzy == 1684632427) {
                zzaoVarM29660RSAaYb = m29664qkFVOXoBRSAaY(1684632427, "TPOS", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1953655662) {
                zzaoVarM29660RSAaYb = m29664qkFVOXoBRSAaY(1953655662, "TRCK", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1953329263) {
                zzaoVarM29660RSAaYb = m29665oBRSAaY(1953329263, "TBPM", zzetVar, true, false);
            } else if (iM35138EcrQTnpuWeUzy == 1668311404) {
                zzaoVarM29660RSAaYb = m29665oBRSAaY(1668311404, "TCMP", zzetVar, true, true);
            } else if (iM35138EcrQTnpuWeUzy == 1668249202) {
                int iM35138EcrQTnpuWeUzy3 = zzetVar.m35138EcrQTnpuWeUzy();
                if (zzetVar.m35138EcrQTnpuWeUzy() == 1684108385) {
                    int iM35138EcrQTnpuWeUzy4 = zzetVar.m35138EcrQTnpuWeUzy();
                    byte[] bArr = zzalj.f27294zyhKqkFVOX;
                    int i3 = iM35138EcrQTnpuWeUzy4 & 16777215;
                    if (i3 == 13) {
                        str = "image/jpeg";
                    } else if (i3 == 14) {
                        str = "image/png";
                        i3 = 14;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 30);
                        sb2.append("Unrecognized cover art flags: ");
                        sb2.append(i3);
                        zzeg.m34738ixm("MetadataUtil", sb2.toString());
                    } else {
                        zzetVar.m35152XoBRSAaYbLdHgw(4);
                        int i4 = iM35138EcrQTnpuWeUzy3 - 16;
                        byte[] bArr2 = new byte[i4];
                        zzetVar.m35160OXoBRSAa(bArr2, 0, i4);
                        zzajeVar = new zzaje(str, null, 3, bArr2);
                        zzaoVarM29660RSAaYb = zzajeVar;
                    }
                } else {
                    zzeg.m34738ixm("MetadataUtil", "Failed to parse cover art attribute");
                }
            } else if (iM35138EcrQTnpuWeUzy == 1631670868) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1631670868, "TPE2", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1936682605) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936682605, "TSOT", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1936679276) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936679276, "TSOA", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1936679282) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936679282, "TSOP", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1936679265) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936679265, "TSO2", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1936679791) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936679791, "TSOC", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1920233063) {
                zzaoVarM29660RSAaYb = m29665oBRSAaY(1920233063, "ITUNESADVISORY", zzetVar, false, false);
            } else if (iM35138EcrQTnpuWeUzy == 1885823344) {
                zzaoVarM29660RSAaYb = m29665oBRSAaY(1885823344, "ITUNESGAPLESS", zzetVar, false, true);
            } else if (iM35138EcrQTnpuWeUzy == 1936683886) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1936683886, "TVSHOWSORT", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 1953919848) {
                zzaoVarM29660RSAaYb = m29660RSAaYb(1953919848, "TVSHOW", zzetVar);
            } else if (iM35138EcrQTnpuWeUzy == 757935405) {
                int i5 = -1;
                int i6 = -1;
                String strM35139DjtfZs2 = null;
                String strM35139DjtfZs3 = null;
                while (zzetVar.m35140lCixm() < iM35140lCixm) {
                    int iM35140lCixm2 = zzetVar.m35140lCixm();
                    int iM35138EcrQTnpuWeUzy5 = zzetVar.m35138EcrQTnpuWeUzy();
                    int iM35138EcrQTnpuWeUzy6 = zzetVar.m35138EcrQTnpuWeUzy();
                    zzetVar.m35152XoBRSAaYbLdHgw(4);
                    if (iM35138EcrQTnpuWeUzy6 == 1835360622) {
                        strM35139DjtfZs2 = zzetVar.m35139DjtfZs(iM35138EcrQTnpuWeUzy5 - 12);
                    } else {
                        int i7 = iM35138EcrQTnpuWeUzy5 - 12;
                        if (iM35138EcrQTnpuWeUzy6 == 1851878757) {
                            strM35139DjtfZs3 = zzetVar.m35139DjtfZs(i7);
                        } else {
                            if (iM35138EcrQTnpuWeUzy6 == 1684108385) {
                                i6 = iM35138EcrQTnpuWeUzy5;
                            }
                            if (iM35138EcrQTnpuWeUzy6 == 1684108385) {
                                i5 = iM35140lCixm2;
                            }
                            zzetVar.m35152XoBRSAaYbLdHgw(i7);
                        }
                    }
                }
                if (strM35139DjtfZs2 != null && strM35139DjtfZs3 != null && i5 != -1) {
                    zzetVar.m35156ZsNJMlCixm(i5);
                    zzetVar.m35152XoBRSAaYbLdHgw(16);
                    zzaoVarM29660RSAaYb = new zzajq(strM35139DjtfZs2, strM35139DjtfZs3, zzetVar.m35139DjtfZs(i6 - 16));
                }
            } else {
                String strM36594zyhKqkFVOX2 = zzfz.m36594zyhKqkFVOX(iM35138EcrQTnpuWeUzy);
                StringBuilder sb3 = new StringBuilder(strM36594zyhKqkFVOX2.length() + 32);
                sb3.append("Skipped unknown metadata entry: ");
                sb3.append(strM36594zyhKqkFVOX2);
                zzeg.m34739zyhKqkFVOX("MetadataUtil", sb3.toString());
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            return zzaoVarM29660RSAaYb;
        } catch (Throwable th) {
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m29662zyhKqkFVOX(int i, zzap zzapVar, zzt zztVar, zzap zzapVar2, zzap... zzapVarArr) {
        if (zzapVar2 == null) {
            zzapVar2 = new zzap(-9223372036854775807L, new zzao[0]);
        }
        if (zzapVar != null) {
            zzgwm zzgwmVarM29915RSAaYb = zzapVar.m29915RSAaYb(zzfv.class);
            int size = zzgwmVarM29915RSAaYb.size();
            for (int i2 = 0; i2 < size; i2++) {
                zzfv zzfvVar = (zzfv) zzgwmVarM29915RSAaYb.get(i2);
                if (!zzfvVar.f40077zyhKqkFVOX.equals("com.android.capture.fps") || i == 2) {
                    zzapVar2 = zzapVar2.m29919qkFVOXoBRSAaY(zzfvVar);
                }
            }
        }
        for (zzap zzapVar3 : zzapVarArr) {
            zzapVar2 = zzapVar2.m29918jtfZsNJMlC(zzapVar3);
        }
        if (zzapVar2.m29917zyhKqkFVOX() > 0) {
            zztVar.m40832x30d4d93a(zzapVar2);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m29663jtfZsNJMlC(zzet zzetVar) {
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        if (zzetVar.m35138EcrQTnpuWeUzy() == 1684108385) {
            zzetVar.m35152XoBRSAaYbLdHgw(8);
            int i = iM35138EcrQTnpuWeUzy - 16;
            if (i == 1) {
                return zzetVar.m35147zyhKq();
            }
            if (i == 2) {
                return zzetVar.m35161YbLdHgwGPDjtfZsN();
            }
            if (i == 3) {
                return zzetVar.m35184Cixm();
            }
            if (i == 4 && (zzetVar.m35169YbLdHgw() & 128) == 0) {
                return zzetVar.m35170puWeUzyhK();
            }
        }
        zzeg.m34738ixm("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzajt m29664qkFVOXoBRSAaY(int i, String str, zzet zzetVar) {
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        if (zzetVar.m35138EcrQTnpuWeUzy() == 1684108385 && iM35138EcrQTnpuWeUzy >= 22) {
            zzetVar.m35152XoBRSAaYbLdHgw(10);
            int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
            if (iM35161YbLdHgwGPDjtfZsN > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(iM35161YbLdHgwGPDjtfZsN).length());
                sb.append(iM35161YbLdHgwGPDjtfZsN);
                String string = sb.toString();
                int iM35161YbLdHgwGPDjtfZsN2 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                if (iM35161YbLdHgwGPDjtfZsN2 > 0) {
                    StringBuilder sb2 = new StringBuilder(string.length() + 1 + String.valueOf(iM35161YbLdHgwGPDjtfZsN2).length());
                    sb2.append(string);
                    sb2.append("/");
                    sb2.append(iM35161YbLdHgwGPDjtfZsN2);
                    string = sb2.toString();
                }
                return new zzajt(str, null, zzgwm.m37563zyhKqkFVOX(string));
            }
        }
        zzeg.m34738ixm("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzfz.m36594zyhKqkFVOX(i)));
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzajo m29665oBRSAaY(int i, String str, zzet zzetVar, boolean z, boolean z2) {
        int iM29663jtfZsNJMlC = m29663jtfZsNJMlC(zzetVar);
        if (z2) {
            iM29663jtfZsNJMlC = Math.min(1, iM29663jtfZsNJMlC);
        }
        if (iM29663jtfZsNJMlC >= 0) {
            return z ? new zzajt(str, null, zzgwm.m37563zyhKqkFVOX(Integer.toString(iM29663jtfZsNJMlC))) : new zzaji("und", str, Integer.toString(iM29663jtfZsNJMlC));
        }
        zzeg.m34738ixm("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzfz.m36594zyhKqkFVOX(i)));
        return null;
    }
}
