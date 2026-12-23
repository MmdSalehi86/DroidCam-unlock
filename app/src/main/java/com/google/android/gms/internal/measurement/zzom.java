package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzom extends zzon {
    public zzom(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo43590EcrQTnpuWeUzy(Object obj, long j) {
        return zzoo.f46715puWeUzyhK ? zzoo.m43613EcrQTnpuWeUz(obj, j) : zzoo.m43603VOXoBRSAa(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final float mo43591RSAaYb(Object obj, long j) {
        return Float.intBitsToFloat(this.f46711zyhKqkFVOX.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo43592ixm(Object obj, long j, boolean z) {
        if (zzoo.f46715puWeUzyhK) {
            zzoo.m43599RSAaYb(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzoo.m43625oBRSAaY(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo43593zyhKqkFVOX(Object obj, long j, byte b) {
        if (zzoo.f46715puWeUzyhK) {
            zzoo.m43599RSAaYb(obj, j, b);
        } else {
            zzoo.m43625oBRSAaY(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final double mo43594jtfZsNJMlC(Object obj, long j) {
        return Double.longBitsToDouble(this.f46711zyhKqkFVOX.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo43595qkFVOXoBRSAaY(Object obj, long j, double d) {
        this.f46711zyhKqkFVOX.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo43596oBRSAaY(Object obj, long j, float f) {
        this.f46711zyhKqkFVOX.putInt(obj, j, Float.floatToIntBits(f));
    }
}
