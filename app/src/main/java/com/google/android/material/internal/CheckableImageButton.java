package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes2.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final int[] f49449zyhKqkFVO = {R.attr.state_checked};

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f49450RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f49451LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f49452jtfZsNJMlC;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends AbsSavedState {
        public static final Parcelable.Creator<EcrQTnpuWeUzy> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f49453VOXoBRSAa;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new EcrQTnpuWeUzy(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy[] newArray(int i) {
                return new EcrQTnpuWeUzy[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy createFromParcel(Parcel parcel) {
                return new EcrQTnpuWeUzy(parcel, null);
            }
        }

        public EcrQTnpuWeUzy(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        private void m46306EcrQTnpuWeUzy(Parcel parcel) {
            this.f49453VOXoBRSAa = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f49453VOXoBRSAa ? 1 : 0);
        }

        public EcrQTnpuWeUzy(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m46306EcrQTnpuWeUzy(parcel);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AccessibilityDelegateCompat {
        public zyhKqkFVOX() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
            super.mo4777jtfZsNJMlC(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5328hKqkFVOXoB(CheckableImageButton.this.m46305zyhKqkFVOX());
            accessibilityNodeInfoCompat.m5409jtfZsNJMl(CheckableImageButton.this.isChecked());
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.imageButtonStyle);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f49450RSAaY;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.f49450RSAaY) {
            return super.onCreateDrawableState(i);
        }
        int[] iArr = f49449zyhKqkFVO;
        return View.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof EcrQTnpuWeUzy)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        EcrQTnpuWeUzy ecrQTnpuWeUzy = (EcrQTnpuWeUzy) parcelable;
        super.onRestoreInstanceState(ecrQTnpuWeUzy.m5711zyhKqkFVOX());
        setChecked(ecrQTnpuWeUzy.f49453VOXoBRSAa);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy(super.onSaveInstanceState());
        ecrQTnpuWeUzy.f49453VOXoBRSAa = this.f49450RSAaY;
        return ecrQTnpuWeUzy;
    }

    public void setCheckable(boolean z) {
        if (this.f49451LdHgwGPDjtfZsNJM != z) {
            this.f49451LdHgwGPDjtfZsNJM = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f49451LdHgwGPDjtfZsNJM || this.f49450RSAaY == z) {
            return;
        }
        this.f49450RSAaY = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.f49452jtfZsNJMlC = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f49452jtfZsNJMlC) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f49450RSAaY);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m46305zyhKqkFVOX() {
        return this.f49451LdHgwGPDjtfZsNJM;
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f49451LdHgwGPDjtfZsNJM = true;
        this.f49452jtfZsNJMlC = true;
        ViewCompat.m4955kFVOXoBRSAaY(this, new zyhKqkFVOX());
    }
}
