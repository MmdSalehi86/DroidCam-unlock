package com.google.android.gms.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AbstractAdRequestBuilder;
import com.google.android.gms.ads.internal.client.zzeg;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAdRequestBuilder<T extends AbstractAdRequestBuilder<T>> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzeg f23842zyhKqkFVOX;

    public AbstractAdRequestBuilder() {
        zzeg zzegVar = new zzeg();
        this.f23842zyhKqkFVOX = zzegVar;
        zzegVar.m26741fZsNJMl("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26351EcrQTnpuWeUzy(String str) {
        this.f23842zyhKqkFVOX.m26762qkFVOXoBRSAaY(str);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final AbstractAdRequestBuilder m26352DjtfZs(boolean z) {
        this.f23842zyhKqkFVOX.m26748DjtfZsNJMl(z);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract AbstractAdRequestBuilder mo26353RSAaYb();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final AbstractAdRequestBuilder m26354fZsNJMl(String str) {
        this.f23842zyhKqkFVOX.m26741fZsNJMl(str);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AbstractAdRequestBuilder m26355lCixm(Bundle bundle) {
        this.f23842zyhKqkFVOX.m26754puWeUzyhK(bundle);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26356ixm(Class cls, Bundle bundle) {
        zzeg zzegVar = this.f23842zyhKqkFVOX;
        zzegVar.m26743lCixm(cls, bundle);
        if (cls.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            zzegVar.m26756YbLdHgwGPDjtfZsN("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26357puWeUzyhK(String str) {
        this.f23842zyhKqkFVOX.m26749RSAaYbLdHgwGP(str);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26358zyhKqkFVOX(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.contains(",")) {
            StringBuilder sb = new StringBuilder(str2.length() + 108);
            sb.append("Value ");
            sb.append(str2);
            sb.append(" contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
            zzo.m27058jtfZsNJMlC(sb.toString());
        }
        this.f23842zyhKqkFVOX.m26764zyhKqkFVOX(str, str2);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final AbstractAdRequestBuilder m26359YbLdHgwGPDjtfZsN(boolean z) {
        this.f23842zyhKqkFVOX.m26742EcrQTnpuWeU(z);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26360jtfZsNJMlC(String str) {
        Preconditions.m28489zyhKq(str, "Content URL must be non-null.");
        Preconditions.m28486puWeUzyhK(str, "Content URL must be non-empty.");
        int length = str.length();
        Preconditions.m28485ixm(length <= 512, "Content URL must not exceed %d in length.  Provided length was %d.", 512, Integer.valueOf(str.length()));
        this.f23842zyhKqkFVOX.m26739DjtfZs(str);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26361qkFVOXoBRSAaY(List list) {
        if (list == null) {
            zzo.m27058jtfZsNJMlC("neighboring content URLs list should not be null");
            return mo26353RSAaYb();
        }
        this.f23842zyhKqkFVOX.m26750qkFVOXoB(list);
        return mo26353RSAaYb();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AbstractAdRequestBuilder m26362oBRSAaY(String str) {
        this.f23842zyhKqkFVOX.m26751ixm(str);
        return mo26353RSAaYb();
    }
}
