package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.dev47apps.obsdroidcam.AE;

/* JADX INFO: loaded from: classes2.dex */
final class zzakm implements zzakt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f27209EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f27210ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long[] f27211zyhKqkFVOX;

    public zzakm(long[] jArr, long[] jArr2, long j) {
        this.f27211zyhKqkFVOX = jArr;
        this.f27209EcrQTnpuWeUzy = jArr2;
        this.f27210ixm = j == -9223372036854775807L ? zzfl.m35679zyhKq(jArr2[jArr2.length - 1]) : j;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Pair m29582lCixm(long j, long[] jArr, long[] jArr2) {
        int iM35677OXoBRS = zzfl.m35677OXoBRS(jArr, j, true, true);
        long j2 = jArr[iM35677OXoBRS];
        long j3 = jArr2[iM35677OXoBRS];
        int i = iM35677OXoBRS + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzakm m29583qkFVOXoBRSAaY(long j, zzajr zzajrVar, long j2) {
        int[] iArr = zzajrVar.f27039oBRSAaY;
        int length = iArr.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (zzajrVar.f27037ixm + iArr[i3]);
            j3 += (long) (zzajrVar.f27036RSAaYb + zzajrVar.f27038jtfZsNJMlC[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new zzakm(jArr, jArr2, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final long mo29578RSAaYb(long j) {
        return zzfl.m35679zyhKq(((Long) m29582lCixm(j, this.f27211zyhKqkFVOX, this.f27209EcrQTnpuWeUzy).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        String str = zzfl.f39469zyhKqkFVOX;
        Pair pairM29582lCixm = m29582lCixm(zzfl.m35696sNJMlCixm(Math.max(0L, Math.min(j, this.f27210ixm))), this.f27209EcrQTnpuWeUzy, this.f27211zyhKqkFVOX);
        zzahc zzahcVar = new zzahc(zzfl.m35679zyhKq(((Long) pairM29582lCixm.first).longValue()), ((Long) pairM29582lCixm.second).longValue());
        return new zzagz(zzahcVar, zzahcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f27210ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo29580jtfZsNJMlC() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final long mo29581oBRSAaY() {
        return -1L;
    }
}
