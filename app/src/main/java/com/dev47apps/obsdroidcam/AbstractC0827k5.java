package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0827k5 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m20603EcrQTnpuWeUzy(Context context, int i, int i2) {
        Integer numM20612jtfZsNJMlC = m20612jtfZsNJMlC(context, i);
        return numM20612jtfZsNJMlC != null ? numM20612jtfZsNJMlC.intValue() : i2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m20604DjtfZs(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? ContextCompat.m4029ixm(context, i) : typedValue.data;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m20605RSAaYb(View view, int i) {
        return m20604DjtfZs(view.getContext(), X4.m19323puWeUzyhK(view, i));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m20606fZsNJMl(int i, int i2, float f) {
        return m20607lCixm(i, ColorUtils.m4234YbLdHgwGPDjtfZsN(i2, Math.round(Color.alpha(i2) * f)));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m20607lCixm(int i, int i2) {
        return ColorUtils.m4236qkFVOXoBRSAaY(i2, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m20608ixm(Context context, int i, String str) {
        return m20604DjtfZs(context, X4.m19326qkFVOXoBRSAaY(context, i, str));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m20609puWeUzyhK(int i) {
        return i != 0 && ColorUtils.m4228RSAaYb(i) > 0.5d;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m20610zyhKqkFVOX(int i, int i2) {
        return ColorUtils.m4234YbLdHgwGPDjtfZsN(i, (Color.alpha(i) * i2) / 255);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m20611YbLdHgwGPDjtfZsN(View view, int i, int i2, float f) {
        return m20606fZsNJMl(m20605RSAaYb(view, i), m20605RSAaYb(view, i2), f);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Integer m20612jtfZsNJMlC(Context context, int i) {
        TypedValue typedValueM19324zyhKqkFVOX = X4.m19324zyhKqkFVOX(context, i);
        if (typedValueM19324zyhKqkFVOX != null) {
            return Integer.valueOf(m20604DjtfZs(context, typedValueM19324zyhKqkFVOX));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static ColorStateList m20613qkFVOXoBRSAaY(Context context, int i) {
        TypedValue typedValueM19324zyhKqkFVOX = X4.m19324zyhKqkFVOX(context, i);
        if (typedValueM19324zyhKqkFVOX == null) {
            return null;
        }
        int i2 = typedValueM19324zyhKqkFVOX.resourceId;
        if (i2 != 0) {
            return ContextCompat.m4025RSAaYb(context, i2);
        }
        int i3 = typedValueM19324zyhKqkFVOX.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m20614oBRSAaY(View view, int i, int i2) {
        return m20603EcrQTnpuWeUzy(view.getContext(), i, i2);
    }
}
