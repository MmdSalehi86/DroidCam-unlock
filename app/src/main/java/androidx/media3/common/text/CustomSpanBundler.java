package androidx.media3.common.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class CustomSpanBundler {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f8110zyhKqkFVOX = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String f8107EcrQTnpuWeUzy = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String f8109ixm = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f8108RSAaYb = Util.m8424oBRSAaYbLdHgwGPD(3);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f8111oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(4);

    private CustomSpanBundler() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Bundle m8047EcrQTnpuWeUzy(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f8110zyhKqkFVOX, spanned.getSpanStart(obj));
        bundle2.putInt(f8107EcrQTnpuWeUzy, spanned.getSpanEnd(obj));
        bundle2.putInt(f8109ixm, spanned.getSpanFlags(obj));
        bundle2.putInt(f8108RSAaYb, i);
        if (bundle != null) {
            bundle2.putBundle(f8111oBRSAaY, bundle);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m8048ixm(Bundle bundle, Spannable spannable) {
        int i = bundle.getInt(f8110zyhKqkFVOX);
        int i2 = bundle.getInt(f8107EcrQTnpuWeUzy);
        int i3 = bundle.getInt(f8109ixm);
        int i4 = bundle.getInt(f8108RSAaYb, -1);
        Bundle bundle2 = bundle.getBundle(f8111oBRSAaY);
        if (i4 == 1) {
            spannable.setSpan(RubySpan.m8050zyhKqkFVOX((Bundle) Assertions.m8066oBRSAaY(bundle2)), i, i2, i3);
        } else if (i4 == 2) {
            spannable.setSpan(TextEmphasisSpan.m8055zyhKqkFVOX((Bundle) Assertions.m8066oBRSAaY(bundle2)), i, i2, i3);
        } else {
            if (i4 != 3) {
                return;
            }
            spannable.setSpan(new HorizontalTextInVerticalContextSpan(), i, i2, i3);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ArrayList m8049zyhKqkFVOX(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (RubySpan rubySpan : (RubySpan[]) spanned.getSpans(0, spanned.length(), RubySpan.class)) {
            arrayList.add(m8047EcrQTnpuWeUzy(spanned, rubySpan, 1, rubySpan.m8051EcrQTnpuWeUzy()));
        }
        for (TextEmphasisSpan textEmphasisSpan : (TextEmphasisSpan[]) spanned.getSpans(0, spanned.length(), TextEmphasisSpan.class)) {
            arrayList.add(m8047EcrQTnpuWeUzy(spanned, textEmphasisSpan, 2, textEmphasisSpan.m8056EcrQTnpuWeUzy()));
        }
        for (HorizontalTextInVerticalContextSpan horizontalTextInVerticalContextSpan : (HorizontalTextInVerticalContextSpan[]) spanned.getSpans(0, spanned.length(), HorizontalTextInVerticalContextSpan.class)) {
            arrayList.add(m8047EcrQTnpuWeUzy(spanned, horizontalTextInVerticalContextSpan, 3, null));
        }
        return arrayList;
    }
}
