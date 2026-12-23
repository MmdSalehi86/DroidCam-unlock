package com.google.android.gms.internal.ads;

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdwu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicBoolean f36621EcrQTnpuWeUzy = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AtomicBoolean f36622ixm = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgau f36623zyhKqkFVOX;

    public zzdwu(zzgau zzgauVar) {
        this.f36623zyhKqkFVOX = zzgauVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34322EcrQTnpuWeUzy(String str) {
        if (zzgua.m37410ixm(str) || !this.f36622ixm.get() || this.f36621EcrQTnpuWeUzy.getAndSet(true)) {
            return;
        }
        this.f36623zyhKqkFVOX.mo36706xm(str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34323RSAaYb() {
        if (this.f36621EcrQTnpuWeUzy.getAndSet(false)) {
            this.f36623zyhKqkFVOX.mo36704ixm();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34324ixm() {
        if (this.f36621EcrQTnpuWeUzy.get()) {
            this.f36623zyhKqkFVOX.mo36708oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34325zyhKqkFVOX(zzbfl zzbflVar) {
        this.f36622ixm.set(true);
        zzbflVar.m30989qkFVOXoBRSAaY(this);
        this.f36623zyhKqkFVOX.mo36705zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34326jtfZsNJMlC(Activity activity) {
        if (this.f36621EcrQTnpuWeUzy.get()) {
            this.f36623zyhKqkFVOX.zzc();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m34327qkFVOXoBRSAaY(Activity activity) {
        if (!this.f36621EcrQTnpuWeUzy.getAndSet(false)) {
            return false;
        }
        this.f36623zyhKqkFVOX.mo36703RSAaYb();
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m34328oBRSAaY(Activity activity) {
        if (this.f36621EcrQTnpuWeUzy.get()) {
            this.f36623zyhKqkFVOX.mo36707qkFVOXoBRSAaY();
        }
    }
}
