package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfvq implements zzfvj {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzfvq f40111RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzfve f40112EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzfvi f40113ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float f40114zyhKqkFVOX = 0.0f;

    public zzfvq(zzfvf zzfvfVar, zzfvb zzfvbVar) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzfvq m36389zyhKqkFVOX() {
        if (f40111RSAaYb == null) {
            f40111RSAaYb = new zzfvq(new zzfvf(), new zzfvb());
        }
        return f40111RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36390EcrQTnpuWeUzy(Context context) {
        this.f40112EcrQTnpuWeUzy = new zzfve(new Handler(), context, new zzfva(), this);
    }

    @Override // com.google.android.gms.internal.ads.zzfvj
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public final void mo36350vIEcrQTnpuWeU(boolean z) {
        if (z) {
            zzfws.m36464EcrQTnpuWeUzy().m36470ixm();
        } else {
            zzfws.m36464EcrQTnpuWeUzy().m36474oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36391RSAaYb() {
        zzfws.m36464EcrQTnpuWeUzy().m36469RSAaYb();
        zzfvh.m36352lCixm().m36365jtfZsNJMlC();
        this.f40112EcrQTnpuWeUzy.m36340EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36392ixm() {
        zzfvh.m36352lCixm().m36366qkFVOXoBRSAaY(this);
        zzfvh.m36352lCixm().m36367oBRSAaY();
        zzfws.m36464EcrQTnpuWeUzy().m36470ixm();
        this.f40112EcrQTnpuWeUzy.m36344zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float m36393jtfZsNJMlC() {
        return this.f40114zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m36394oBRSAaY(float f) {
        this.f40114zyhKqkFVOX = f;
        if (this.f40113ixm == null) {
            this.f40113ixm = zzfvi.m36355zyhKqkFVOX();
        }
        Iterator it = this.f40113ixm.m36359jtfZsNJMlC().iterator();
        while (it.hasNext()) {
            ((zzfuo) it.next()).m36327qkFVOXoBRSAaY().m36412RSAaYbLdHgwGP(f);
        }
    }
}
