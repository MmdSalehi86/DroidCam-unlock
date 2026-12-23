package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;

/* JADX INFO: loaded from: classes2.dex */
final class zzama implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzamb[] f27395EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27396ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f27397zyhKqkFVOX;

    public zzama(long j, zzamb[] zzambVarArr, int i) {
        this.f27397zyhKqkFVOX = j;
        this.f27395EcrQTnpuWeUzy = zzambVarArr;
        this.f27396ixm = i;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        long jM29720zyhKqkFVOX;
        long jM29720zyhKqkFVOX2;
        zzaml zzamlVar;
        int iM29732EcrQTnpuWeUzy;
        zzamb[] zzambVarArr = this.f27395EcrQTnpuWeUzy;
        if (zzambVarArr.length == 0) {
            zzahc zzahcVar = zzahc.f26786ixm;
            return new zzagz(zzahcVar, zzahcVar);
        }
        int i2 = this.f27396ixm;
        if (i2 != -1) {
            zzaml zzamlVar2 = zzambVarArr[i2].f27398EcrQTnpuWeUzy;
            int iM29716DjtfZs = zzamc.m29716DjtfZs(zzamlVar2, j);
            if (iM29716DjtfZs == -1) {
                zzahc zzahcVar2 = zzahc.f26786ixm;
                return new zzagz(zzahcVar2, zzahcVar2);
            }
            long[] jArr = zzamlVar2.f27485jtfZsNJMlC;
            j3 = jArr[iM29716DjtfZs];
            long[] jArr2 = zzamlVar2.f27482ixm;
            j2 = jArr2[iM29716DjtfZs];
            if (j3 < j && iM29716DjtfZs < zzamlVar2.f27478EcrQTnpuWeUzy - 1 && (iM29732EcrQTnpuWeUzy = zzamlVar2.m29732EcrQTnpuWeUzy(j)) != -1 && iM29732EcrQTnpuWeUzy != iM29716DjtfZs) {
                j4 = jArr[iM29732EcrQTnpuWeUzy];
                j5 = jArr2[iM29732EcrQTnpuWeUzy];
            }
            jM29720zyhKqkFVOX = j2;
            jM29720zyhKqkFVOX2 = j5;
            for (i = 0; i < zzambVarArr.length; i++) {
                if (i != i2) {
                    zzamlVar = zzambVarArr[i].f27398EcrQTnpuWeUzy;
                    jM29720zyhKqkFVOX = zzamc.m29720zyhKqkFVOX(zzamlVar, j3, jM29720zyhKqkFVOX);
                    if (j4 != -9223372036854775807L) {
                        jM29720zyhKqkFVOX2 = zzamc.m29720zyhKqkFVOX(zzamlVar, j4, jM29720zyhKqkFVOX2);
                    }
                }
            }
            zzahc zzahcVar3 = new zzahc(j3, jM29720zyhKqkFVOX);
            return j4 == -9223372036854775807L ? new zzagz(zzahcVar3, zzahcVar3) : new zzagz(zzahcVar3, new zzahc(j4, jM29720zyhKqkFVOX2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = -9223372036854775807L;
        j5 = -1;
        jM29720zyhKqkFVOX = j2;
        jM29720zyhKqkFVOX2 = j5;
        while (i < zzambVarArr.length) {
            if (i != i2) {
                zzamlVar = zzambVarArr[i].f27398EcrQTnpuWeUzy;
                jM29720zyhKqkFVOX = zzamc.m29720zyhKqkFVOX(zzamlVar, j3, jM29720zyhKqkFVOX);
                if (j4 != -9223372036854775807L) {
                    jM29720zyhKqkFVOX2 = zzamc.m29720zyhKqkFVOX(zzamlVar, j4, jM29720zyhKqkFVOX2);
                }
            }
        }
        zzahc zzahcVar4 = new zzahc(j3, jM29720zyhKqkFVOX);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f27397zyhKqkFVOX;
    }
}
