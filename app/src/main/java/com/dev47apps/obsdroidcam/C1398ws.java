package com.dev47apps.obsdroidcam;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.ixm;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1398ws extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ixm f20248zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ws$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TextView f20249zyhKqkFVOX;

        public zyhKqkFVOX(TextView textView) {
            super(textView);
            this.f20249zyhKqkFVOX = textView;
        }
    }

    public C1398ws(ixm ixmVar) {
        this.f20248zyhKqkFVOX = ixmVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20248zyhKqkFVOX.m46242oBRSAaYb().m46262qkFVOXoB();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m21796RSAaYb(int i) {
        return this.f20248zyhKqkFVOX.m46242oBRSAaYb().m46259DjtfZs().f16473VOXoBRSAa + i;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m21797ixm(int i) {
        return i - this.f20248zyhKqkFVOX.m46242oBRSAaYb().m46259DjtfZs().f16473VOXoBRSAa;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public zyhKqkFVOX onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new zyhKqkFVOX((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1114qe.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(zyhKqkFVOX zyhkqkfvox, int i) {
        int iM21796RSAaYb = m21796RSAaYb(i);
        zyhkqkfvox.f20249zyhKqkFVOX.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM21796RSAaYb)));
        TextView textView = zyhkqkfvox.f20249zyhKqkFVOX;
        textView.setContentDescription(eUzyhKqkFVOX.m22746oBRSAaY(textView.getContext(), iM21796RSAaYb));
        C1554ixm c1554ixmM46239TnpuWeUzyh = this.f20248zyhKqkFVOX.m46239TnpuWeUzyh();
        if (AbstractC1350vp.m21677lCixm().get(1) == iM21796RSAaYb) {
            C2122zyhKqkFVO c2122zyhKqkFVO = c1554ixmM46239TnpuWeUzyh.f20548jtfZsNJMlC;
        } else {
            C2122zyhKqkFVO c2122zyhKqkFVO2 = c1554ixmM46239TnpuWeUzyh.f20544RSAaYb;
        }
        this.f20248zyhKqkFVOX.m46251Cixm();
        throw null;
    }
}
