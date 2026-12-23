package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzhj extends zzhl {
    public zzhj(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float mo44409EcrQTnpuWeUzy(Object obj, long j) {
        return Float.intBitsToFloat(this.f47234zyhKqkFVOX.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo44410RSAaYb(Object obj, long j, byte b) {
        if (zzhm.f47238puWeUzyhK) {
            zzhm.m44418RSAaYb(obj, j, b);
        } else {
            zzhm.m44444oBRSAaY(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo44411ixm(Object obj, long j, boolean z) {
        if (zzhm.f47238puWeUzyhK) {
            zzhm.m44418RSAaYb(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzhm.m44444oBRSAaY(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final double mo44412zyhKqkFVOX(Object obj, long j) {
        return Double.longBitsToDouble(this.f47234zyhKqkFVOX.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo44413jtfZsNJMlC(Object obj, long j, float f) {
        this.f47234zyhKqkFVOX.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean mo44414qkFVOXoBRSAaY(Object obj, long j) {
        return zzhm.f47238puWeUzyhK ? zzhm.m44446hKqkFVOX(obj, j) : zzhm.m44432EcrQTnpuWeUz(obj, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo44415oBRSAaY(Object obj, long j, double d) {
        this.f47234zyhKqkFVOX.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
