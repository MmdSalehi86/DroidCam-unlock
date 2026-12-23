package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
public final class zzps implements zzpr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzkl f46852EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzkl f46853ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzkl f46854zyhKqkFVOX;

    static {
        zzkf zzkfVarM43206EcrQTnpuWeUzy = new zzkf(zzka.m43204zyhKqkFVOX("com.google.android.gms.measurement")).m43209zyhKqkFVOX().m43206EcrQTnpuWeUzy();
        zzkfVarM43206EcrQTnpuWeUzy.m43207RSAaYb("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f46854zyhKqkFVOX = zzkfVarM43206EcrQTnpuWeUzy.m43207RSAaYb("measurement.audience.refresh_event_count_filters_timestamp", false);
        f46852EcrQTnpuWeUzy = zzkfVarM43206EcrQTnpuWeUzy.m43207RSAaYb("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f46853ixm = zzkfVarM43206EcrQTnpuWeUzy.m43207RSAaYb("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzpr
    public final boolean zzc() {
        return ((Boolean) f46852EcrQTnpuWeUzy.m43214RSAaYb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo43821EcrQTnpuWeUzy() {
        return ((Boolean) f46854zyhKqkFVOX.m43214RSAaYb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo43822zyhKqkFVOX() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzpr
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo43823qkFVOXoBRSAaY() {
        return ((Boolean) f46853ixm.m43214RSAaYb()).booleanValue();
    }
}
