package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class OpReorderer {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Callback f14217zyhKqkFVOX;

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        AdapterHelper.UpdateOp mo13712EcrQTnpuWeUzy(int i, int i2, int i3, Object obj);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo13727zyhKqkFVOX(AdapterHelper.UpdateOp updateOp);
    }

    public OpReorderer(Callback callback) {
        this.f14217zyhKqkFVOX = callback;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m14186EcrQTnpuWeUzy(List list) {
        while (true) {
            int iM14189zyhKqkFVOX = m14189zyhKqkFVOX(list);
            if (iM14189zyhKqkFVOX == -1) {
                return;
            } else {
                m14187RSAaYb(list, iM14189zyhKqkFVOX, iM14189zyhKqkFVOX + 1);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m14187RSAaYb(List list, int i, int i2) {
        AdapterHelper.UpdateOp updateOp = (AdapterHelper.UpdateOp) list.get(i);
        AdapterHelper.UpdateOp updateOp2 = (AdapterHelper.UpdateOp) list.get(i2);
        int i3 = updateOp2.f13847zyhKqkFVOX;
        if (i3 == 1) {
            m14188ixm(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 2) {
            m14191oBRSAaY(list, i, updateOp, i2, updateOp2);
        } else {
            if (i3 != 4) {
                return;
            }
            m14190jtfZsNJMlC(list, i, updateOp, i2, updateOp2);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m14188ixm(List list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        int i3 = updateOp.f13845RSAaYb;
        int i4 = updateOp2.f13844EcrQTnpuWeUzy;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = updateOp.f13844EcrQTnpuWeUzy;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            updateOp.f13844EcrQTnpuWeUzy = i6 + updateOp2.f13845RSAaYb;
        }
        int i7 = updateOp2.f13844EcrQTnpuWeUzy;
        if (i7 <= i3) {
            updateOp.f13845RSAaYb = i3 + updateOp2.f13845RSAaYb;
        }
        updateOp2.f13844EcrQTnpuWeUzy = i7 + i5;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m14189zyhKqkFVOX(List list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((AdapterHelper.UpdateOp) list.get(size)).f13847zyhKqkFVOX != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m14190jtfZsNJMlC(List list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        AdapterHelper.UpdateOp updateOpMo13712EcrQTnpuWeUzy;
        int i3;
        int i4;
        int i5;
        int i6 = updateOp.f13845RSAaYb;
        int i7 = updateOp2.f13844EcrQTnpuWeUzy;
        AdapterHelper.UpdateOp updateOpMo13712EcrQTnpuWeUzy2 = null;
        if (i6 >= i7) {
            int i8 = updateOp2.f13845RSAaYb;
            if (i6 < i7 + i8) {
                updateOp2.f13845RSAaYb = i8 - 1;
                updateOpMo13712EcrQTnpuWeUzy = this.f14217zyhKqkFVOX.mo13712EcrQTnpuWeUzy(4, updateOp.f13844EcrQTnpuWeUzy, 1, updateOp2.f13846ixm);
            }
            i3 = updateOp.f13844EcrQTnpuWeUzy;
            i4 = updateOp2.f13844EcrQTnpuWeUzy;
            if (i3 <= i4) {
                updateOp2.f13844EcrQTnpuWeUzy = i4 + 1;
            } else {
                i5 = updateOp2.f13845RSAaYb;
                if (i3 < i4 + i5) {
                    int i9 = (i4 + i5) - i3;
                    updateOpMo13712EcrQTnpuWeUzy2 = this.f14217zyhKqkFVOX.mo13712EcrQTnpuWeUzy(4, i3 + 1, i9, updateOp2.f13846ixm);
                    updateOp2.f13845RSAaYb -= i9;
                }
            }
            list.set(i2, updateOp);
            if (updateOp2.f13845RSAaYb > 0) {
                list.set(i, updateOp2);
            } else {
                list.remove(i);
                this.f14217zyhKqkFVOX.mo13727zyhKqkFVOX(updateOp2);
            }
            if (updateOpMo13712EcrQTnpuWeUzy != null) {
                list.add(i, updateOpMo13712EcrQTnpuWeUzy);
            }
            if (updateOpMo13712EcrQTnpuWeUzy2 != null) {
                list.add(i, updateOpMo13712EcrQTnpuWeUzy2);
            }
        }
        updateOp2.f13844EcrQTnpuWeUzy = i7 - 1;
        updateOpMo13712EcrQTnpuWeUzy = null;
        i3 = updateOp.f13844EcrQTnpuWeUzy;
        i4 = updateOp2.f13844EcrQTnpuWeUzy;
        if (i3 <= i4) {
            updateOp2.f13844EcrQTnpuWeUzy = i4 + 1;
        } else {
            i5 = updateOp2.f13845RSAaYb;
            if (i3 < i4 + i5) {
                int i10 = (i4 + i5) - i3;
                updateOpMo13712EcrQTnpuWeUzy2 = this.f14217zyhKqkFVOX.mo13712EcrQTnpuWeUzy(4, i3 + 1, i10, updateOp2.f13846ixm);
                updateOp2.f13845RSAaYb -= i10;
            }
        }
        list.set(i2, updateOp);
        if (updateOp2.f13845RSAaYb > 0) {
            list.set(i, updateOp2);
        } else {
            list.remove(i);
            this.f14217zyhKqkFVOX.mo13727zyhKqkFVOX(updateOp2);
        }
        if (updateOpMo13712EcrQTnpuWeUzy != null) {
            list.add(i, updateOpMo13712EcrQTnpuWeUzy);
        }
        if (updateOpMo13712EcrQTnpuWeUzy2 != null) {
            list.add(i, updateOpMo13712EcrQTnpuWeUzy2);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m14191oBRSAaY(List list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        boolean z;
        int i3 = updateOp.f13844EcrQTnpuWeUzy;
        int i4 = updateOp.f13845RSAaYb;
        boolean z2 = false;
        if (i3 < i4) {
            if (updateOp2.f13844EcrQTnpuWeUzy == i3 && updateOp2.f13845RSAaYb == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (updateOp2.f13844EcrQTnpuWeUzy == i4 + 1 && updateOp2.f13845RSAaYb == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = updateOp2.f13844EcrQTnpuWeUzy;
        if (i4 < i5) {
            updateOp2.f13844EcrQTnpuWeUzy = i5 - 1;
        } else {
            int i6 = updateOp2.f13845RSAaYb;
            if (i4 < i5 + i6) {
                updateOp2.f13845RSAaYb = i6 - 1;
                updateOp.f13847zyhKqkFVOX = 2;
                updateOp.f13845RSAaYb = 1;
                if (updateOp2.f13845RSAaYb == 0) {
                    list.remove(i2);
                    this.f14217zyhKqkFVOX.mo13727zyhKqkFVOX(updateOp2);
                    return;
                }
                return;
            }
        }
        int i7 = updateOp.f13844EcrQTnpuWeUzy;
        int i8 = updateOp2.f13844EcrQTnpuWeUzy;
        AdapterHelper.UpdateOp updateOpMo13712EcrQTnpuWeUzy = null;
        if (i7 <= i8) {
            updateOp2.f13844EcrQTnpuWeUzy = i8 + 1;
        } else {
            int i9 = updateOp2.f13845RSAaYb;
            if (i7 < i8 + i9) {
                updateOpMo13712EcrQTnpuWeUzy = this.f14217zyhKqkFVOX.mo13712EcrQTnpuWeUzy(2, i7 + 1, (i8 + i9) - i7, null);
                updateOp2.f13845RSAaYb = updateOp.f13844EcrQTnpuWeUzy - updateOp2.f13844EcrQTnpuWeUzy;
            }
        }
        if (z2) {
            list.set(i, updateOp2);
            list.remove(i2);
            this.f14217zyhKqkFVOX.mo13727zyhKqkFVOX(updateOp);
            return;
        }
        if (z) {
            if (updateOpMo13712EcrQTnpuWeUzy != null) {
                int i10 = updateOp.f13844EcrQTnpuWeUzy;
                if (i10 > updateOpMo13712EcrQTnpuWeUzy.f13844EcrQTnpuWeUzy) {
                    updateOp.f13844EcrQTnpuWeUzy = i10 - updateOpMo13712EcrQTnpuWeUzy.f13845RSAaYb;
                }
                int i11 = updateOp.f13845RSAaYb;
                if (i11 > updateOpMo13712EcrQTnpuWeUzy.f13844EcrQTnpuWeUzy) {
                    updateOp.f13845RSAaYb = i11 - updateOpMo13712EcrQTnpuWeUzy.f13845RSAaYb;
                }
            }
            int i12 = updateOp.f13844EcrQTnpuWeUzy;
            if (i12 > updateOp2.f13844EcrQTnpuWeUzy) {
                updateOp.f13844EcrQTnpuWeUzy = i12 - updateOp2.f13845RSAaYb;
            }
            int i13 = updateOp.f13845RSAaYb;
            if (i13 > updateOp2.f13844EcrQTnpuWeUzy) {
                updateOp.f13845RSAaYb = i13 - updateOp2.f13845RSAaYb;
            }
        } else {
            if (updateOpMo13712EcrQTnpuWeUzy != null) {
                int i14 = updateOp.f13844EcrQTnpuWeUzy;
                if (i14 >= updateOpMo13712EcrQTnpuWeUzy.f13844EcrQTnpuWeUzy) {
                    updateOp.f13844EcrQTnpuWeUzy = i14 - updateOpMo13712EcrQTnpuWeUzy.f13845RSAaYb;
                }
                int i15 = updateOp.f13845RSAaYb;
                if (i15 >= updateOpMo13712EcrQTnpuWeUzy.f13844EcrQTnpuWeUzy) {
                    updateOp.f13845RSAaYb = i15 - updateOpMo13712EcrQTnpuWeUzy.f13845RSAaYb;
                }
            }
            int i16 = updateOp.f13844EcrQTnpuWeUzy;
            if (i16 >= updateOp2.f13844EcrQTnpuWeUzy) {
                updateOp.f13844EcrQTnpuWeUzy = i16 - updateOp2.f13845RSAaYb;
            }
            int i17 = updateOp.f13845RSAaYb;
            if (i17 >= updateOp2.f13844EcrQTnpuWeUzy) {
                updateOp.f13845RSAaYb = i17 - updateOp2.f13845RSAaYb;
            }
        }
        list.set(i, updateOp2);
        if (updateOp.f13844EcrQTnpuWeUzy != updateOp.f13845RSAaYb) {
            list.set(i2, updateOp);
        } else {
            list.remove(i2);
        }
        if (updateOpMo13712EcrQTnpuWeUzy != null) {
            list.add(i, updateOpMo13712EcrQTnpuWeUzy);
        }
    }
}
