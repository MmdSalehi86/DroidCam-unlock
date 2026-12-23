package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.KeyEventDispatcher;
import androidx.p000activity.C0143ViewTreeOnBackPressedDispatcherOwner;
import androidx.p000activity.ComponentDialog;
import androidx.p002lifecycle.View;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatDialog extends ComponentDialog implements AppCompatCallback {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AppCompatDelegate f432RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final KeyEventDispatcher.Component f433LdHgwGPDjtfZsNJM;

    public AppCompatDialog(Context context, int i) {
        super(context, m465fZsNJMl(context, i));
        this.f433LdHgwGPDjtfZsNJM = new KeyEventDispatcher.Component() { // from class: com.dev47apps.obsdroidcam.㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ
            @Override // androidx.core.view.KeyEventDispatcher.Component
            /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
            public final boolean mo3586ixm(KeyEvent keyEvent) {
                return this.f23080hKqkFVOX.m467DjtfZs(keyEvent);
            }
        };
        AppCompatDelegate appCompatDelegateM468lCixm = m468lCixm();
        appCompatDelegateM468lCixm.mo331eUzyhK(m465fZsNJMl(context, i));
        appCompatDelegateM468lCixm.mo333sNJMlCixm(null);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m465fZsNJMl(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    private void m466YbLdHgwGPDjtfZsN() {
        View.m7230zyhKqkFVOX(getWindow().getDecorView(), this);
        androidx.p003savedstate.View.m14921zyhKqkFVOX(getWindow().getDecorView(), this);
        C0143ViewTreeOnBackPressedDispatcherOwner.m111zyhKqkFVOX(getWindow().getDecorView(), this);
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void addContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        m468lCixm().mo346oBRSAaY(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m468lCixm().mo341AaYbLdHgwGPDjtfZ();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m4841oBRSAaY(this.f433LdHgwGPDjtfZsNJM, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public android.view.View findViewById(int i) {
        return m468lCixm().mo325fZsNJMl(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m468lCixm().mo337ixm();
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m468lCixm().mo334DjtfZsNJMl();
        super.onCreate(bundle);
        m468lCixm().mo333sNJMlCixm(bundle);
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        m468lCixm().mo339LdHgwGPDjtfZsNJM();
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void setContentView(int i) {
        m466YbLdHgwGPDjtfZsN();
        m468lCixm().mo332ZsNJMlCixm(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m468lCixm().mo335OXoBRSAa(charSequence);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m467DjtfZs(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AppCompatDelegate m468lCixm() {
        if (this.f432RSAaY == null) {
            this.f432RSAaY = AppCompatDelegate.m312lCixm(this, this);
        }
        return this.f432RSAaY;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m469qkFVOXoB(int i) {
        return m468lCixm().mo324lCixm(i);
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo304jtfZsNJMlC(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo305qkFVOXoBRSAaY(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public ActionMode mo307zyhKqkFVOX(ActionMode.Callback callback) {
        return null;
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void setContentView(android.view.View view) {
        m466YbLdHgwGPDjtfZsN();
        m468lCixm().mo327EcrQTnpuWeU(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m468lCixm().mo335OXoBRSAa(getContext().getString(i));
    }

    @Override // androidx.p000activity.ComponentDialog, android.app.Dialog
    public void setContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        m466YbLdHgwGPDjtfZsN();
        m468lCixm().mo336Cixm(view, layoutParams);
    }
}
