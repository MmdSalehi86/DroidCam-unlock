package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzsu extends zzsv {
    public zzsu(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final float mo42093EcrQTnpuWeUzy(Object obj, long j) {
        return Float.intBitsToFloat(this.f45931zyhKqkFVOX.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo42094RSAaYb(Object obj, long j, byte b) {
        if (zzsw.f45935puWeUzyhK) {
            zzsw.m42102RSAaYb(obj, j, b);
        } else {
            zzsw.m42128oBRSAaY(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo42095ixm(Object obj, long j, boolean z) {
        if (zzsw.f45935puWeUzyhK) {
            zzsw.m42102RSAaYb(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzsw.m42128oBRSAaY(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final double mo42096zyhKqkFVOX(Object obj, long j) {
        return Double.longBitsToDouble(this.f45931zyhKqkFVOX.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo42097jtfZsNJMlC(Object obj, long j, float f) {
        this.f45931zyhKqkFVOX.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo42098qkFVOXoBRSAaY(Object obj, long j) {
        return zzsw.f45935puWeUzyhK ? zzsw.m42130hKqkFVOX(obj, j) : zzsw.m42116EcrQTnpuWeUz(obj, j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo42099oBRSAaY(Object obj, long j, double d) {
        this.f45931zyhKqkFVOX.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
