package com.dev47apps.obsdroidcam;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1142r5<S> extends AbstractC0619fc {

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public com.google.android.material.datepicker.zyhKqkFVOX f19938Cixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public int f19939HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.r5$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AbstractC0395ab {
        public zyhKqkFVOX() {
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public void mo6448yhKqkFVOX(Bundle bundle) {
        super.mo6448yhKqkFVOX(bundle);
        if (bundle == null) {
            bundle = m6573OXoBRSAaYbL();
        }
        this.f19939HgwGPDjtfZsNJMl = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC2092ixm.m24710zyhKqkFVOX(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f19938Cixm = (com.google.android.material.datepicker.zyhKqkFVOX) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
        super.mo6459RSAaYbLdHgwGPDjt(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f19939HgwGPDjtfZsNJMl);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f19938Cixm);
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public View mo6565Cixm(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(m6518lCixm(), this.f19939HgwGPDjtfZsNJMl));
        new zyhKqkFVOX();
        throw null;
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public static C1142r5 m21295xe272e21e(InterfaceC2579zyhK interfaceC2579zyhK, int i, com.google.android.material.datepicker.zyhKqkFVOX zyhkqkfvox) {
        C1142r5 c1142r5 = new C1142r5();
        Bundle bundle = new Bundle();
        bundle.putInt(NIUmUeJA.jEXQEcpxOfx, i);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC2579zyhK);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", zyhkqkfvox);
        c1142r5.m6489x6321fc81(bundle);
        return c1142r5;
    }
}
