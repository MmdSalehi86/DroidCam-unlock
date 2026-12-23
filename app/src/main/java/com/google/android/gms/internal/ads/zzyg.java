package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzyg extends zzago {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzzb f45126EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicReference f45127RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzafv f45128ixm;

    public zzyg(zzzb zzzbVar) {
        super(zzzbVar);
        this.f45126EcrQTnpuWeUzy = zzzbVar;
        this.f45128ixm = new zzafv();
        this.f45127RSAaYb = new AtomicReference(zzyf.PASS_THROUGH);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzahk m41268EcrQTnpuWeUzy() {
        return this.f45127RSAaYb.get() == zzyf.DISCARDING ? this.f45128ixm : this.f45126EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzago, com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo29387RSAaYb(zzet zzetVar, int i, int i2) {
        m41268EcrQTnpuWeUzy().mo29387RSAaYb(zzetVar, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzago, com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo29388lCixm(zzj zzjVar, int i, boolean z, int i2) {
        return m41268EcrQTnpuWeUzy().mo29388lCixm(zzjVar, i, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzago, com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo29389ixm(zzet zzetVar, int i) {
        m41268EcrQTnpuWeUzy().mo29389ixm(zzetVar, i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m41269zyhKqkFVOX() {
        return this.f45127RSAaYb.get() == zzyf.PASS_THROUGH;
    }

    @Override // com.google.android.gms.internal.ads.zzago, com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo29392qkFVOXoBRSAaY(zzj zzjVar, int i, boolean z) {
        return m41268EcrQTnpuWeUzy().mo29392qkFVOXoBRSAaY(zzjVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzago, com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo29393oBRSAaY(long j, int i, int i2, int i3, zzahj zzahjVar) {
        m41268EcrQTnpuWeUzy().mo29393oBRSAaY(j, i, i2, i3, zzahjVar);
        AtomicReference atomicReference = this.f45127RSAaYb;
        if (atomicReference.get() == zzyf.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
            this.f45126EcrQTnpuWeUzy.m41363xm(false);
            atomicReference.set(zzyf.DISCARDING);
        }
    }
}
