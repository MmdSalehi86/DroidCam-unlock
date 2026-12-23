package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final AlertController f307jtfZsNJMlC;

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f308EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AlertController.AlertParams f309zyhKqkFVOX;

        public Builder(Context context) {
            this(context, AlertDialog.m282RSAaYbLdHgwGP(context, 0));
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Context m284EcrQTnpuWeUzy() {
            return this.f309zyhKqkFVOX.f278zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m285RSAaYb(View view) {
            this.f309zyhKqkFVOX.f285qkFVOXoBRSAaY = view;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m286ixm(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f309zyhKqkFVOX;
            alertParams.f267sNJMlCixm = listAdapter;
            alertParams.f282AaYbLdHgwGPDjtfZ = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Builder m287puWeUzyhK(CharSequence charSequence) {
            this.f309zyhKqkFVOX.f283jtfZsNJMlC = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public AlertDialog m288zyhKqkFVOX() {
            AlertDialog alertDialog = new AlertDialog(this.f309zyhKqkFVOX.f278zyhKqkFVOX, this.f308EcrQTnpuWeUzy);
            this.f309zyhKqkFVOX.m279zyhKqkFVOX(alertDialog.f307jtfZsNJMlC);
            alertDialog.setCancelable(this.f309zyhKqkFVOX.f286OXoBRSAaYbL);
            if (this.f309zyhKqkFVOX.f286OXoBRSAaYbL) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            alertDialog.setOnCancelListener(this.f309zyhKqkFVOX.f268DjtfZsNJMl);
            alertDialog.setOnDismissListener(this.f309zyhKqkFVOX.f273ixm);
            DialogInterface.OnKeyListener onKeyListener = this.f309zyhKqkFVOX.f264lCixm;
            if (onKeyListener != null) {
                alertDialog.setOnKeyListener(onKeyListener);
            }
            return alertDialog;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m289jtfZsNJMlC(DialogInterface.OnKeyListener onKeyListener) {
            this.f309zyhKqkFVOX.f264lCixm = onKeyListener;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Builder m290qkFVOXoBRSAaY(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f309zyhKqkFVOX;
            alertParams.f267sNJMlCixm = listAdapter;
            alertParams.f282AaYbLdHgwGPDjtfZ = onClickListener;
            alertParams.f272Cixm = i;
            alertParams.f259EcrQTnpuWeU = true;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m291oBRSAaY(Drawable drawable) {
            this.f309zyhKqkFVOX.f253RSAaYb = drawable;
            return this;
        }

        public Builder(Context context, int i) {
            this.f309zyhKqkFVOX = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.m282RSAaYbLdHgwGP(context, i)));
            this.f308EcrQTnpuWeUzy = i;
        }
    }

    public AlertDialog(Context context, int i) {
        super(context, m282RSAaYbLdHgwGP(context, i));
        this.f307jtfZsNJMlC = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m282RSAaYbLdHgwGP(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.p000activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f307jtfZsNJMlC.m275oBRSAaY();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f307jtfZsNJMlC.m272qkFVOXoBRSAaY(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f307jtfZsNJMlC.m267puWeUzyhK(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f307jtfZsNJMlC.m274zyhKqkFVOX(charSequence);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ListView m283zyhKq() {
        return this.f307jtfZsNJMlC.m256RSAaYb();
    }
}
