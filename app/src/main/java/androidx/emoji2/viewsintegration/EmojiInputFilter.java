package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class EmojiInputFilter implements InputFilter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public EmojiCompat.InitCallback f6202EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TextView f6203zyhKqkFVOX;

    public static class InitCallbackImpl extends EmojiCompat.InitCallback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Reference f6204EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Reference f6205zyhKqkFVOX;

        public InitCallbackImpl(TextView textView, EmojiInputFilter emojiInputFilter) {
            this.f6205zyhKqkFVOX = new WeakReference(textView);
            this.f6204EcrQTnpuWeUzy = new WeakReference(emojiInputFilter);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo1507EcrQTnpuWeUzy() {
            CharSequence text;
            CharSequence charSequenceM6075EcrQTnpuWeU;
            super.mo1507EcrQTnpuWeUzy();
            TextView textView = (TextView) this.f6205zyhKqkFVOX.get();
            if (m6302ixm(textView, (InputFilter) this.f6204EcrQTnpuWeUzy.get()) && textView.isAttachedToWindow() && text != (charSequenceM6075EcrQTnpuWeU = EmojiCompat.m6067ixm().m6075EcrQTnpuWeU((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM6075EcrQTnpuWeU);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM6075EcrQTnpuWeU);
                textView.setText(charSequenceM6075EcrQTnpuWeU);
                if (charSequenceM6075EcrQTnpuWeU instanceof Spannable) {
                    EmojiInputFilter.m6300EcrQTnpuWeUzy((Spannable) charSequenceM6075EcrQTnpuWeU, selectionStart, selectionEnd);
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m6302ixm(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public EmojiInputFilter(TextView textView) {
        this.f6203zyhKqkFVOX = textView;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m6300EcrQTnpuWeUzy(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.f6203zyhKqkFVOX.isInEditMode()) {
            return charSequence;
        }
        int iM6086oBRSAaY = EmojiCompat.m6067ixm().m6086oBRSAaY();
        if (iM6086oBRSAaY != 0) {
            if (iM6086oBRSAaY == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.f6203zyhKqkFVOX.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return EmojiCompat.m6067ixm().m6085zyhKqkFVOX(charSequence, 0, charSequence.length());
            }
            if (iM6086oBRSAaY != 3) {
                return charSequence;
            }
        }
        EmojiCompat.m6067ixm().m6080ixm(m6301zyhKqkFVOX());
        return charSequence;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final EmojiCompat.InitCallback m6301zyhKqkFVOX() {
        if (this.f6202EcrQTnpuWeUzy == null) {
            this.f6202EcrQTnpuWeUzy = new InitCallbackImpl(this.f6203zyhKqkFVOX, this);
        }
        return this.f6202EcrQTnpuWeUzy;
    }
}
