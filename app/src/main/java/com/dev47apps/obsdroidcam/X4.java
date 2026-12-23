package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X4 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m19320EcrQTnpuWeUzy(Context context, int i, boolean z) {
        TypedValue typedValueM19324zyhKqkFVOX = m19324zyhKqkFVOX(context, i);
        if (typedValueM19324zyhKqkFVOX == null || typedValueM19324zyhKqkFVOX.type != 18) {
            return z;
        }
        return typedValueM19324zyhKqkFVOX.data != 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m19321RSAaYb(Context context, int i, int i2) {
        TypedValue typedValueM19324zyhKqkFVOX = m19324zyhKqkFVOX(context, i);
        return (typedValueM19324zyhKqkFVOX == null || typedValueM19324zyhKqkFVOX.type != 16) ? i2 : typedValueM19324zyhKqkFVOX.data;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m19322ixm(Context context, int i, int i2) {
        TypedValue typedValueM19324zyhKqkFVOX = m19324zyhKqkFVOX(context, i);
        return (int) ((typedValueM19324zyhKqkFVOX == null || typedValueM19324zyhKqkFVOX.type != 5) ? context.getResources().getDimension(i2) : typedValueM19324zyhKqkFVOX.getDimension(context.getResources().getDisplayMetrics()));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static TypedValue m19323puWeUzyhK(View view, int i) {
        return m19326qkFVOXoBRSAaY(view.getContext(), i, view.getClass().getCanonicalName());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static TypedValue m19324zyhKqkFVOX(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m19325jtfZsNJMlC(Context context, int i, String str) {
        return m19326qkFVOXoBRSAaY(context, i, str).data;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static TypedValue m19326qkFVOXoBRSAaY(Context context, int i, String str) {
        TypedValue typedValueM19324zyhKqkFVOX = m19324zyhKqkFVOX(context, i);
        if (typedValueM19324zyhKqkFVOX != null) {
            return typedValueM19324zyhKqkFVOX;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m19327oBRSAaY(Context context) {
        return m19322ixm(context, AbstractC0844ke.minTouchTargetSize, AbstractC0934me.mtrl_min_touch_target_size);
    }
}
