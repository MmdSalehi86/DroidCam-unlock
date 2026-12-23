package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.dev47apps.obsdroidcam.C0799je;
import com.dev47apps.obsdroidcam.C1550yhKqkFVOXoB;
import com.dev47apps.obsdroidcam.C2543fZsNJMlCixm;
import com.dev47apps.obsdroidcam.InterfaceC0443be;
import com.dev47apps.obsdroidcam.InterfaceC0487ce;
import com.dev47apps.obsdroidcam.InterfaceC1248td;
import com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2389Cixm;
import com.dev47apps.obsdroidcam.KqkFVOXoBR;
import com.dev47apps.obsdroidcam.NH;
import com.google.android.gms.internal.play_billing.zzc;

/* JADX INFO: loaded from: classes.dex */
public abstract class BillingClient {

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Context f16193EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public volatile boolean f16194RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public volatile InterfaceC0487ce f16195ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile RSAaYb f16196zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public volatile boolean f16197jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public volatile boolean f16198oBRSAaY;

        public /* synthetic */ Builder(Context context, NH nh) {
            this.f16193EcrQTnpuWeUzy = context;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m16146EcrQTnpuWeUzy() {
            this.f16197jtfZsNJMlC = true;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m16147RSAaYb(InterfaceC0487ce interfaceC0487ce) {
            this.f16195ixm = interfaceC0487ce;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m16148ixm(RSAaYb rSAaYb) {
            this.f16196zyhKqkFVOX = rSAaYb;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public BillingClient m16149zyhKqkFVOX() {
            Context context = this.f16193EcrQTnpuWeUzy;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f16195ixm == null) {
                if (this.f16194RSAaYb || this.f16198oBRSAaY) {
                    return m16150oBRSAaY() ? new qkFVOXoBRSAaY(null, context, null, null, this) : new zyhKqkFVOX(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f16196zyhKqkFVOX == null || !this.f16196zyhKqkFVOX.m16214zyhKqkFVOX()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f16195ixm == null) {
                RSAaYb rSAaYb = this.f16196zyhKqkFVOX;
                return m16150oBRSAaY() ? new qkFVOXoBRSAaY(null, rSAaYb, context, null, null, null, this) : new zyhKqkFVOX(null, rSAaYb, context, null, null, null, this);
            }
            RSAaYb rSAaYb2 = this.f16196zyhKqkFVOX;
            InterfaceC0487ce interfaceC0487ce = this.f16195ixm;
            return m16150oBRSAaY() ? new qkFVOXoBRSAaY(null, rSAaYb2, context, interfaceC0487ce, null, null, null, this) : new zyhKqkFVOX(null, rSAaYb2, context, interfaceC0487ce, null, null, null, this);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final boolean m16150oBRSAaY() {
            try {
                Context context = this.f16193EcrQTnpuWeUzy;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e) {
                zzc.m44000zyhKq("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Builder m16137jtfZsNJMlC(Context context) {
        return new Builder(context, null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract void mo16138EcrQTnpuWeUzy(C2543fZsNJMlCixm c2543fZsNJMlCixm, KqkFVOXoBR kqkFVOXoBR);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract boolean mo16139RSAaYb();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract void mo16140lCixm(InterfaceC1920RSAaYbLdHgwGPDjt interfaceC1920RSAaYbLdHgwGPDjt);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract void mo16141ixm();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract void mo16142puWeUzyhK(C0799je c0799je, InterfaceC0443be interfaceC0443be);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract void mo16143zyhKqkFVOX(C1550yhKqkFVOXoB c1550yhKqkFVOXoB, InterfaceC2389Cixm interfaceC2389Cixm);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract void mo16144qkFVOXoBRSAaY(jtfZsNJMlC jtfzsnjmlc, InterfaceC1248td interfaceC1248td);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract ixm mo16145oBRSAaY(Activity activity, EcrQTnpuWeUzy ecrQTnpuWeUzy);
}
