package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfvg implements zzfvj {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzfvg f40088oBRSAaY = new zzfvg(new zzfvk());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f40089EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f40090RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfvk f40091ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Date f40092zyhKqkFVOX;

    public zzfvg(zzfvk zzfvkVar) {
        this.f40091ixm = zzfvkVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzfvg m36348zyhKqkFVOX() {
        return f40088oBRSAaY;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Date m36349EcrQTnpuWeUzy() {
        Date date = this.f40092zyhKqkFVOX;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfvj
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void mo36350vIEcrQTnpuWeU(boolean z) {
        if (!this.f40090RSAaYb && z) {
            Date date = new Date();
            Date date2 = this.f40092zyhKqkFVOX;
            if (date2 == null || date.after(date2)) {
                this.f40092zyhKqkFVOX = date;
                if (this.f40089EcrQTnpuWeUzy) {
                    Iterator it = zzfvi.m36355zyhKqkFVOX().m36359jtfZsNJMlC().iterator();
                    while (it.hasNext()) {
                        ((zzfuo) it.next()).m36327qkFVOXoBRSAaY().m36418zyhKq(m36349EcrQTnpuWeUzy());
                    }
                }
            }
        }
        this.f40090RSAaYb = z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36351ixm(Context context) {
        if (this.f40089EcrQTnpuWeUzy) {
            return;
        }
        zzfvk zzfvkVar = this.f40091ixm;
        zzfvkVar.m36362RSAaYb(context);
        zzfvkVar.m36366qkFVOXoBRSAaY(this);
        zzfvkVar.m36367oBRSAaY();
        this.f40090RSAaYb = zzfvkVar.f40098EcrQTnpuWeUz;
        this.f40089EcrQTnpuWeUzy = true;
    }
}
