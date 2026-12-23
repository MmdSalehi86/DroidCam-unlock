package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzchc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzchn f31626EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdzl f31627RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ViewGroup f31628ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f31629zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzchb f31630oBRSAaY;

    public zzchc(Context context, ViewGroup viewGroup, zzcku zzckuVar, zzdzl zzdzlVar) {
        this.f31629zyhKqkFVOX = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f31628ixm = viewGroup;
        this.f31626EcrQTnpuWeUzy = zzckuVar;
        this.f31630oBRSAaY = null;
        this.f31627RSAaYb = zzdzlVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32415EcrQTnpuWeUzy(int i, int i2, int i3, int i4) {
        Preconditions.m28490jtfZsNJMlC("The underlay may only be modified from the UI thread.");
        zzchb zzchbVar = this.f31630oBRSAaY;
        if (zzchbVar != null) {
            zzchbVar.m32414hKqkFVOX(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzchb m32416RSAaYb() {
        return this.f31630oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32417ixm(int i, int i2, int i3, int i4, int i5, boolean z, zzchm zzchmVar) {
        if (this.f31630oBRSAaY != null) {
            return;
        }
        zzchn zzchnVar = this.f31626EcrQTnpuWeUzy;
        zzbix.m31400zyhKqkFVOX(zzchnVar.mo32481DjtfZs().m31407ixm(), zzchnVar.mo32495YbLdHgwGPDjtfZsN(), "vpr2");
        zzchb zzchbVar = new zzchb(this.f31629zyhKqkFVOX, zzchnVar, i5, z, zzchnVar.mo32481DjtfZs().m31407ixm(), zzchmVar, this.f31627RSAaYb);
        this.f31630oBRSAaY = zzchbVar;
        this.f31628ixm.addView(zzchbVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f31630oBRSAaY.m32414hKqkFVOX(i, i2, i3, i4);
        zzchnVar.mo32488XoBRSAaYbLdHgw(false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Integer m32418zyhKqkFVOX() {
        zzchb zzchbVar = this.f31630oBRSAaY;
        if (zzchbVar != null) {
            return zzchbVar.m32399sNJMlCixm();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32419jtfZsNJMlC() {
        Preconditions.m28490jtfZsNJMlC("onDestroy must be called from the UI thread.");
        zzchb zzchbVar = this.f31630oBRSAaY;
        if (zzchbVar != null) {
            zzchbVar.m32401RSAaYbLdHgwGP();
            this.f31628ixm.removeView(this.f31630oBRSAaY);
            this.f31630oBRSAaY = null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32420qkFVOXoBRSAaY(int i) {
        zzchb zzchbVar = this.f31630oBRSAaY;
        if (zzchbVar != null) {
            zzchbVar.m32408AaYbLdHgwGPDjtfZ(i);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32421oBRSAaY() {
        Preconditions.m28490jtfZsNJMlC("onPause must be called from the UI thread.");
        zzchb zzchbVar = this.f31630oBRSAaY;
        if (zzchbVar != null) {
            zzchbVar.m32406LdHgwGPDjtfZsNJM();
        }
    }
}
