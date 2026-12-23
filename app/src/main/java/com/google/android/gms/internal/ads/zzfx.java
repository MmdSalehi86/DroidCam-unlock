package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfx extends zzfz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f40176EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f40177RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f40178ixm;

    public zzfx(int i, long j) {
        super(i, null);
        this.f40176EcrQTnpuWeUzy = j;
        this.f40178ixm = new ArrayList();
        this.f40177RSAaYb = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzfz
    public final String toString() {
        List list = this.f40178ixm;
        String strM36594zyhKqkFVOX = zzfz.m36594zyhKqkFVOX(this.f40282zyhKqkFVOX);
        String string = Arrays.toString(list.toArray());
        String string2 = Arrays.toString(this.f40177RSAaYb.toArray());
        int length = strM36594zyhKqkFVOX.length();
        StringBuilder sb = new StringBuilder(length + 9 + String.valueOf(string).length() + 13 + String.valueOf(string2).length());
        sb.append(strM36594zyhKqkFVOX);
        sb.append(" leaves: ");
        sb.append(string);
        sb.append(" containers: ");
        sb.append(string2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36481EcrQTnpuWeUzy(zzfy zzfyVar) {
        this.f40178ixm.add(zzfyVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfy m36482RSAaYb(int i) {
        List list = this.f40178ixm;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzfy zzfyVar = (zzfy) list.get(i2);
            if (zzfyVar.f40282zyhKqkFVOX == i) {
                return zzfyVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36483ixm(zzfx zzfxVar) {
        this.f40177RSAaYb.add(zzfxVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfx m36484oBRSAaY(int i) {
        List list = this.f40177RSAaYb;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzfx zzfxVar = (zzfx) list.get(i2);
            if (zzfxVar.f40282zyhKqkFVOX == i) {
                return zzfxVar;
            }
        }
        return null;
    }
}
