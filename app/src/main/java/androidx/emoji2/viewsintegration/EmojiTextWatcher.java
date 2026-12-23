package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class EmojiTextWatcher implements TextWatcher {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public EmojiCompat.InitCallback f6213VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f6215EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final EditText f6218hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f6214RSAaY = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f6216LdHgwGPDjtfZsNJM = 0;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f6217jtfZsNJMlC = true;

    public static class InitCallbackImpl extends EmojiCompat.InitCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Reference f6219zyhKqkFVOX;

        public InitCallbackImpl(EditText editText) {
            this.f6219zyhKqkFVOX = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo1507EcrQTnpuWeUzy() {
            super.mo1507EcrQTnpuWeUzy();
            EmojiTextWatcher.m6323EcrQTnpuWeUzy((EditText) this.f6219zyhKqkFVOX.get(), 1);
        }
    }

    public EmojiTextWatcher(EditText editText, boolean z) {
        this.f6218hKqkFVOX = editText;
        this.f6215EcrQTnpuWeUz = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m6323EcrQTnpuWeUzy(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.m6067ixm().m6075EcrQTnpuWeU(editableText);
            EmojiInputFilter.m6300EcrQTnpuWeUzy(editableText, selectionStart, selectionEnd);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.f6218hKqkFVOX.isInEditMode() || m6324RSAaYb() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM6086oBRSAaY = EmojiCompat.m6067ixm().m6086oBRSAaY();
        if (iM6086oBRSAaY != 0) {
            if (iM6086oBRSAaY == 1) {
                EmojiCompat.m6067ixm().m6077DjtfZsNJMl((Spannable) charSequence, i, i + i3, this.f6214RSAaY, this.f6216LdHgwGPDjtfZsNJM);
                return;
            } else if (iM6086oBRSAaY != 3) {
                return;
            }
        }
        EmojiCompat.m6067ixm().m6080ixm(m6326zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m6324RSAaYb() {
        if (this.f6217jtfZsNJMlC) {
            return (this.f6215EcrQTnpuWeUz || EmojiCompat.m6066lCixm()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m6325ixm(boolean z) {
        if (this.f6217jtfZsNJMlC != z) {
            if (this.f6213VOXoBRSAa != null) {
                EmojiCompat.m6067ixm().m6076lCixm(this.f6213VOXoBRSAa);
            }
            this.f6217jtfZsNJMlC = z;
            if (z) {
                m6323EcrQTnpuWeUzy(this.f6218hKqkFVOX, EmojiCompat.m6067ixm().m6086oBRSAaY());
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final EmojiCompat.InitCallback m6326zyhKqkFVOX() {
        if (this.f6213VOXoBRSAa == null) {
            this.f6213VOXoBRSAa = new InitCallbackImpl(this.f6218hKqkFVOX);
        }
        return this.f6213VOXoBRSAa;
    }
}
