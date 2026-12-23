package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzchr implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzchq f31707EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f31708RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f31709ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AudioManager f31710zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f31711jtfZsNJMlC = 1.0f;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f31712oBRSAaY;

    public zzchr(Context context, zzchq zzchqVar) {
        this.f31710zyhKqkFVOX = (AudioManager) context.getSystemService("audio");
        this.f31707EcrQTnpuWeUzy = zzchqVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f31709ixm = i > 0;
        this.f31707EcrQTnpuWeUzy.mo32342DjtfZs();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32513EcrQTnpuWeUzy(float f) {
        this.f31711jtfZsNJMlC = f;
        m32517jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32514RSAaYb() {
        this.f31708RSAaYb = true;
        m32517jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float m32515ixm() {
        float f = this.f31712oBRSAaY ? 0.0f : this.f31711jtfZsNJMlC;
        if (this.f31709ixm) {
            return f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32516zyhKqkFVOX(boolean z) {
        this.f31712oBRSAaY = z;
        m32517jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32517jtfZsNJMlC() {
        if (!this.f31708RSAaYb || this.f31712oBRSAaY || this.f31711jtfZsNJMlC <= 0.0f) {
            if (this.f31709ixm) {
                AudioManager audioManager = this.f31710zyhKqkFVOX;
                if (audioManager != null) {
                    this.f31709ixm = audioManager.abandonAudioFocus(this) == 0;
                }
                this.f31707EcrQTnpuWeUzy.mo32342DjtfZs();
                return;
            }
            return;
        }
        if (this.f31709ixm) {
            return;
        }
        AudioManager audioManager2 = this.f31710zyhKqkFVOX;
        if (audioManager2 != null) {
            this.f31709ixm = audioManager2.requestAudioFocus(this, 3, 2) == 1;
        }
        this.f31707EcrQTnpuWeUzy.mo32342DjtfZs();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32518oBRSAaY() {
        this.f31708RSAaYb = false;
        m32517jtfZsNJMlC();
    }
}
