package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Parcelable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwi implements NativeMediationAdRequest {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f31005EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f31006RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f31008lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Set f31009ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Date f31011zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f31012jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzblt f31013qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Location f31014oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final List f31010puWeUzyhK = new ArrayList();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Map f31007fZsNJMl = new HashMap();

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isTesting() {
        return this.f31006RSAaYb;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Map mo27497EcrQTnpuWeUzy() {
        return this.f31007fZsNJMl;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo27439RSAaYb() {
        return this.f31012jtfZsNJMlC;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final NativeAdOptions mo27498ixm() {
        return zzblt.m31506x30d4d93a(this.f31013qkFVOXoBRSAaY);
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final com.google.android.gms.ads.formats.NativeAdOptions mo27499puWeUzyhK() {
        Parcelable.Creator<zzblt> creator = zzblt.CREATOR;
        com.google.android.gms.ads.formats.NativeAdOptions.Builder builder = new com.google.android.gms.ads.formats.NativeAdOptions.Builder();
        zzblt zzbltVar = this.f31013qkFVOXoBRSAaY;
        if (zzbltVar == null) {
            return builder.m26490zyhKqkFVOX();
        }
        int i = zzbltVar.f30674hKqkFVOX;
        if (i == 2) {
            builder.m26481EcrQTnpuWeUzy(zzbltVar.f30672LdHgwGPDjtfZsNJM);
        } else {
            if (i != 3) {
                if (i == 4) {
                    builder.m26495oBRSAaY(zzbltVar.f30668zyhKqkFVO);
                    builder.m26483RSAaYb(zzbltVar.f30664lCixm);
                }
            }
            com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzbltVar.f30673jtfZsNJMlC;
            if (zzfwVar != null) {
                builder.m26489puWeUzyhK(new VideoOptions(zzfwVar));
            }
            builder.m26481EcrQTnpuWeUzy(zzbltVar.f30672LdHgwGPDjtfZsNJM);
        }
        builder.m26494qkFVOXoBRSAaY(zzbltVar.f30671EcrQTnpuWeUz);
        builder.m26488ixm(zzbltVar.f30666VOXoBRSAa);
        builder.m26493jtfZsNJMlC(zzbltVar.f30667RSAaY);
        return builder.m26490zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo27500zyhKqkFVOX() {
        return this.f31010puWeUzyhK.contains("3");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo27440jtfZsNJMlC() {
        return this.f31008lCixm;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Set mo27441qkFVOXoBRSAaY() {
        return this.f31009ixm;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo27501oBRSAaY() {
        return this.f31010puWeUzyhK.contains("6");
    }

    public zzbwi(Date date, int i, Set set, Location location, boolean z, int i2, zzblt zzbltVar, List list, boolean z2, int i3, String str) {
        this.f31011zyhKqkFVOX = date;
        this.f31005EcrQTnpuWeUzy = i;
        this.f31009ixm = set;
        this.f31014oBRSAaY = location;
        this.f31006RSAaYb = z;
        this.f31012jtfZsNJMlC = i2;
        this.f31013qkFVOXoBRSAaY = zzbltVar;
        this.f31008lCixm = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.startsWith("custom:")) {
                    String[] strArrSplit = str2.split(pMSxj.yIAiIGaq, 3);
                    if (strArrSplit.length == 3) {
                        String str3 = strArrSplit[2];
                        if ("true".equals(str3)) {
                            this.f31007fZsNJMl.put(strArrSplit[1], Boolean.TRUE);
                        } else if ("false".equals(str3)) {
                            this.f31007fZsNJMl.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.f31010puWeUzyhK.add(str2);
                }
            }
        }
    }
}
