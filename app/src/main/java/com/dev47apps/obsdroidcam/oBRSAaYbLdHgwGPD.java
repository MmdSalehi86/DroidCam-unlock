package com.dev47apps.obsdroidcam;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⲵöᲾÒ㑤äჃoთBሡí㳪üጨÎ㪾Ôⱽý㙻RፎS㝴A㩂Ñᬢa㵝ê㳼ãᴬæㅉYჄÐ㯻bᕍÓℂLᇺdㄛHᕰì㸩gለw㝶á㭨GᯉP㪻D, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class oBRSAaYbLdHgwGPD implements InterfaceC0284Ng {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Logger f22102jtfZsNJMlC = Logger.getLogger(C0853kn.class.getName());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f22103EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC1580xm f22104RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC2265EcrQTn f22105ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC0635fs f22106zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceC0762il f22107oBRSAaY;

    public oBRSAaYbLdHgwGPD(Executor executor, InterfaceC2265EcrQTn interfaceC2265EcrQTn, InterfaceC0635fs interfaceC0635fs, InterfaceC1580xm interfaceC1580xm, InterfaceC0762il interfaceC0762il) {
        this.f22103EcrQTnpuWeUzy = executor;
        this.f22105ixm = interfaceC2265EcrQTn;
        this.f22106zyhKqkFVOX = interfaceC0635fs;
        this.f22104RSAaYb = interfaceC1580xm;
        this.f22107oBRSAaY = interfaceC0762il;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ Object m24345EcrQTnpuWeUzy(oBRSAaYbLdHgwGPD obrsaaybldhgwgpd, AbstractC0585en abstractC0585en, AbstractC2131XoBRSA abstractC2131XoBRSA) {
        obrsaaybldhgwgpd.f22104RSAaYb.mo17104Cixm(abstractC0585en, abstractC2131XoBRSA);
        obrsaaybldhgwgpd.f22106zyhKqkFVOX.mo20312zyhKqkFVOX(abstractC0585en, 1);
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m24346ixm(final oBRSAaYbLdHgwGPD obrsaaybldhgwgpd, final AbstractC0585en abstractC0585en, InterfaceC0988nn interfaceC0988nn, AbstractC2131XoBRSA abstractC2131XoBRSA) {
        obrsaaybldhgwgpd.getClass();
        try {
            InterfaceC0541dn interfaceC0541dn = obrsaaybldhgwgpd.f22105ixm.get(abstractC0585en.mo20252EcrQTnpuWeUzy());
            if (interfaceC0541dn == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC0585en.mo20252EcrQTnpuWeUzy());
                f22102jtfZsNJMlC.warning(str);
                interfaceC0988nn.mo20437zyhKqkFVOX(new IllegalArgumentException(str));
            } else {
                final AbstractC2131XoBRSA abstractC2131XoBRSAMo20072zyhKqkFVOX = interfaceC0541dn.mo20072zyhKqkFVOX(abstractC2131XoBRSA);
                obrsaaybldhgwgpd.f22107oBRSAaY.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.㞔Ñ㠲aẦê㶫ãᮊæṲYᯛÐㆃb㧟ÓᑭLᄑdᗢHᘽìₖgⲇw㔗á㧯G㯋P㩣Dᥞj㜠Ç㣒tᇑâ㖌Û㼐fᔑÁᣑàᆚZᰉèỖÙ
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                    public final Object execute() {
                        return oBRSAaYbLdHgwGPD.m24345EcrQTnpuWeUzy(this.f22954zyhKqkFVOX, abstractC0585en, abstractC2131XoBRSAMo20072zyhKqkFVOX);
                    }
                });
                interfaceC0988nn.mo20437zyhKqkFVOX(null);
            }
        } catch (Exception e) {
            f22102jtfZsNJMlC.warning("Error scheduling event " + e.getMessage());
            interfaceC0988nn.mo20437zyhKqkFVOX(e);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0284Ng
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo18309zyhKqkFVOX(final AbstractC0585en abstractC0585en, final AbstractC2131XoBRSA abstractC2131XoBRSA, final InterfaceC0988nn interfaceC0988nn) {
        this.f22103EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ⵈî㰖Q㚒øⶴTᇙnᮌÌἁpⰅu㫯W㘳õⴕeᚘUᓘÈ㙆É㨪Ú㖫z㳳ûᣚyᓧÅ㖥Ã㸕Äᐺï㶜Ý㒂hᔢô
            @Override // java.lang.Runnable
            public final void run() {
                oBRSAaYbLdHgwGPD.m24346ixm(this.f22169hKqkFVOX, abstractC0585en, interfaceC0988nn, abstractC2131XoBRSA);
            }
        });
    }
}
