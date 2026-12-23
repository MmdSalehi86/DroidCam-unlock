package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzigy extends zzigz {
    public zzigy(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo39843EcrQTnpuWeUzy(Object obj, long j) {
        return zziha.f43586puWeUzyhK ? zziha.m39860RSAaY(obj, j) : zziha.m39873LdHgwGPDjtfZsNJM(obj, j);
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final float mo39844RSAaYb(Object obj, long j) {
        return Float.intBitsToFloat(this.f43580zyhKqkFVOX.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo39845ixm(Object obj, long j, boolean z) {
        if (zziha.f43586puWeUzyhK) {
            zziha.m39881oBRSAaY(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zziha.m39876jtfZsNJMlC(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final byte mo39846puWeUzyhK(long j) {
        return Memory.peekByte(j);
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo39847zyhKqkFVOX(Object obj, long j, byte b) {
        if (zziha.f43586puWeUzyhK) {
            zziha.m39881oBRSAaY(obj, j, b);
        } else {
            zziha.m39876jtfZsNJMlC(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final double mo39848jtfZsNJMlC(Object obj, long j) {
        return Double.longBitsToDouble(this.f43580zyhKqkFVOX.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo39849qkFVOXoBRSAaY(Object obj, long j, double d) {
        this.f43580zyhKqkFVOX.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzigz
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo39850oBRSAaY(Object obj, long j, float f) {
        this.f43580zyhKqkFVOX.putInt(obj, j, Float.floatToIntBits(f));
    }
}
