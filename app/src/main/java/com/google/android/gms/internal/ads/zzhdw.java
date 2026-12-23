package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhdw {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f42127zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42125EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f42126ixm = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzheb m37886EcrQTnpuWeUzy() throws GeneralSecurityException {
        int i;
        if (this.f42126ixm) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        this.f42126ixm = true;
        List<zzhdu> list = this.f42127zyhKqkFVOX;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        while (i2 < list.size() - 1) {
            int i3 = i2 + 1;
            if (((zzhdu) list.get(i2)).m37882qkFVOXoBRSAaY() == zzhdv.f42124zyhKqkFVOX && ((zzhdu) list.get(i3)).m37882qkFVOXoBRSAaY() != zzhdv.f42124zyhKqkFVOX) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
            i2 = i3;
        }
        HashSet hashSet = new HashSet();
        byte[] bArr = null;
        Integer num = null;
        for (zzhdu zzhduVar : list) {
            zzhduVar.m37883oBRSAaY();
            if (zzhduVar.m37882qkFVOXoBRSAaY() == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            int i4 = 3;
            if (zzhduVar.m37882qkFVOXoBRSAaY() == zzhdv.f42124zyhKqkFVOX) {
                int i5 = 0;
                while (true) {
                    if (i5 != 0 && !hashSet.contains(Integer.valueOf(i5))) {
                        break;
                    }
                    int i6 = zzhnz.f42643zyhKqkFVOX;
                    i5 = 0;
                    while (i5 == 0) {
                        byte[] bArrM38313zyhKqkFVOX = zzhnp.m38313zyhKqkFVOX(4);
                        i5 = (bArrM38313zyhKqkFVOX[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArrM38313zyhKqkFVOX[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArrM38313zyhKqkFVOX[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArrM38313zyhKqkFVOX[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
                    }
                }
                i = i5;
            } else {
                zzhduVar.m37882qkFVOXoBRSAaY();
                i = 0;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (hashSet.contains(numValueOf)) {
                int i7 = i;
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 31);
                sb.append("Id ");
                sb.append(i7);
                sb.append(" is used twice in the keyset");
                throw new GeneralSecurityException(sb.toString());
            }
            hashSet.add(numValueOf);
            zzhdq zzhdqVarM38248ixm = zzhmi.m38246zyhKqkFVOX().m38248ixm(zzhduVar.m37881jtfZsNJMlC(), true != zzhduVar.m37881jtfZsNJMlC().mo37920zyhKqkFVOX() ? null : numValueOf);
            zzhds zzhdsVarM37883oBRSAaY = zzhduVar.m37883oBRSAaY();
            zzhds zzhdsVar = zzhds.f42115EcrQTnpuWeUzy;
            if (!zzhdsVar.equals(zzhdsVarM37883oBRSAaY)) {
                if (zzhds.f42117ixm.equals(zzhdsVarM37883oBRSAaY)) {
                    i4 = 4;
                } else {
                    if (!zzhds.f42116RSAaYb.equals(zzhdsVarM37883oBRSAaY)) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    i4 = 5;
                }
            }
            zzhdz zzhdzVar = new zzhdz(zzhdqVarM38248ixm, i4, i, zzhduVar.m37878ixm(), false, zzhdz.f42129puWeUzyhK, null);
            if (zzhduVar.m37878ixm()) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                if (zzhduVar.m37883oBRSAaY() != zzhdsVar) {
                    throw new GeneralSecurityException("Primary key is not enabled");
                }
                num = numValueOf;
            }
            arrayList.add(zzhdzVar);
        }
        if (num != null) {
            return zzheb.m37907lCixm(new zzheb(arrayList, this.f42125EcrQTnpuWeUzy, bArr));
        }
        throw new GeneralSecurityException("No primary was set");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m37888ixm() {
        Iterator it = this.f42127zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            ((zzhdu) it.next()).m37876RSAaYb(false);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhdw m37889zyhKqkFVOX(zzhdu zzhduVar) {
        if (zzhduVar.m37879puWeUzyhK() != null) {
            throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
        }
        if (zzhduVar.m37878ixm()) {
            m37888ixm();
        }
        zzhduVar.m37877lCixm(this);
        this.f42127zyhKqkFVOX.add(zzhduVar);
        return this;
    }
}
