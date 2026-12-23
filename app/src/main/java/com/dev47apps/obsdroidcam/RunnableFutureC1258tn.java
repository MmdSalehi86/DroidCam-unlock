package com.dev47apps.obsdroidcam;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableFutureC1258tn extends AbstractC2128RSAaYbLdHg.zyhKqkFVOX implements RunnableFuture {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public volatile M f20081lCixm;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.tn$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public final class zyhKqkFVOX extends M {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final Callable f20082VOXoBRSAa;

        public zyhKqkFVOX(Callable callable) {
            this.f20082VOXoBRSAa = (Callable) AbstractC0342Vc.m19211fZsNJMl(callable);
        }

        @Override // com.dev47apps.obsdroidcam.M
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo18095EcrQTnpuWeUzy(Object obj) {
            RunnableFutureC1258tn.this.m25654hKqkFVOX(obj);
        }

        @Override // com.dev47apps.obsdroidcam.M
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public final boolean mo18096RSAaYb() {
            return RunnableFutureC1258tn.this.isDone();
        }

        @Override // com.dev47apps.obsdroidcam.M
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo18098zyhKqkFVOX(Throwable th) {
            RunnableFutureC1258tn.this.m25652EcrQTnpuWeUz(th);
        }

        @Override // com.dev47apps.obsdroidcam.M
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public String mo18099jtfZsNJMlC() {
            return this.f20082VOXoBRSAa.toString();
        }

        @Override // com.dev47apps.obsdroidcam.M
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public Object mo18101oBRSAaY() {
            return this.f20082VOXoBRSAa.call();
        }
    }

    public RunnableFutureC1258tn(Callable callable) {
        this.f20081lCixm = new zyhKqkFVOX(callable);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static RunnableFutureC1258tn m21543RSAaY(Runnable runnable, Object obj) {
        return new RunnableFutureC1258tn(Executors.callable(runnable, obj));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static RunnableFutureC1258tn m21544LdHgwGPDjtfZsNJM(Callable callable) {
        return new RunnableFutureC1258tn(callable);
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        M m = this.f20081lCixm;
        if (m != null) {
            m.run();
        }
        this.f20081lCixm = null;
    }

    @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo21545YbLdHgwGPDjtfZsN() {
        M m;
        super.mo21545YbLdHgwGPDjtfZsN();
        if (m25647VOXoBRSAa() && (m = this.f20081lCixm) != null) {
            m.m18097ixm();
        }
        this.f20081lCixm = null;
    }

    @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbL
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public String mo16993xm() {
        M m = this.f20081lCixm;
        if (m == null) {
            return super.mo16993xm();
        }
        return "task=[" + m + "]";
    }
}
