package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.dev47apps.obsdroidcam.A8;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.InterfaceC2579zyhK;
import com.dev47apps.obsdroidcam.QTnpuWeUzyhKqkFVO;

/* JADX INFO: renamed from: com.google.android.material.datepicker.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class jtfZsNJMlC extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ixm.qkFVOXoB f49425EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f49426ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.material.datepicker.zyhKqkFVOX f49427zyhKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MaterialCalendarGridView f49428EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TextView f49429zyhKqkFVOX;

        public EcrQTnpuWeUzy(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(AbstractC1024oe.month_title);
            this.f49429zyhKqkFVOX = textView;
            ViewCompat.m4992JMlC(textView, true);
            this.f49428EcrQTnpuWeUzy = (MaterialCalendarGridView) linearLayout.findViewById(AbstractC1024oe.month_grid);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ MaterialCalendarGridView f49431hKqkFVOX;

        public zyhKqkFVOX(MaterialCalendarGridView materialCalendarGridView) {
            this.f49431hKqkFVOX = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (this.f49431hKqkFVOX.getAdapter().m46280EcrQTnpuWeU(i)) {
                jtfZsNJMlC.this.f49425EcrQTnpuWeUzy.mo46253zyhKqkFVOX(this.f49431hKqkFVOX.getAdapter().getItem(i).longValue());
            }
        }
    }

    public jtfZsNJMlC(Context context, InterfaceC2579zyhK interfaceC2579zyhK, com.google.android.material.datepicker.zyhKqkFVOX zyhkqkfvox, QTnpuWeUzyhKqkFVO qTnpuWeUzyhKqkFVO, ixm.qkFVOXoB qkfvoxob) {
        A8 a8M46259DjtfZs = zyhkqkfvox.m46259DjtfZs();
        A8 a8M46263puWeUzyhK = zyhkqkfvox.m46263puWeUzyhK();
        A8 a8M46264YbLdHgwGPDjtfZsN = zyhkqkfvox.m46264YbLdHgwGPDjtfZsN();
        if (a8M46259DjtfZs.compareTo(a8M46264YbLdHgwGPDjtfZsN) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (a8M46264YbLdHgwGPDjtfZsN.compareTo(a8M46263puWeUzyhK) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f49426ixm = (oBRSAaY.f49432LdHgwGPDjtfZsNJM * ixm.m46236npuWeUzy(context)) + (RSAaYb.m46217NJMlCixm(context) ? ixm.m46236npuWeUzy(context) : 0);
        this.f49427zyhKqkFVOX = zyhkqkfvox;
        this.f49425EcrQTnpuWeUzy = qkfvoxob;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f49427zyhKqkFVOX.m46260fZsNJMl();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.f49427zyhKqkFVOX.m46259DjtfZs().m16933OXoBRSAaYbL(i).m16934zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public A8 m46271RSAaYb(int i) {
        return this.f49427zyhKqkFVOX.m46259DjtfZs().m16933OXoBRSAaYbL(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public EcrQTnpuWeUzy onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1114qe.mtrl_calendar_month_labeled, viewGroup, false);
        if (!RSAaYb.m46217NJMlCixm(viewGroup.getContext())) {
            return new EcrQTnpuWeUzy(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f49426ixm));
        return new EcrQTnpuWeUzy(linearLayout, true);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m46273jtfZsNJMlC(A8 a8) {
        return this.f49427zyhKqkFVOX.m46259DjtfZs().m16930DjtfZsNJMl(a8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(EcrQTnpuWeUzy ecrQTnpuWeUzy, int i) {
        A8 a8M16933OXoBRSAaYbL = this.f49427zyhKqkFVOX.m46259DjtfZs().m16933OXoBRSAaYbL(i);
        ecrQTnpuWeUzy.f49429zyhKqkFVOX.setText(a8M16933OXoBRSAaYbL.m16929EcrQTnpuWeU());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) ecrQTnpuWeUzy.f49428EcrQTnpuWeUzy.findViewById(AbstractC1024oe.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !a8M16933OXoBRSAaYbL.equals(materialCalendarGridView.getAdapter().f49437hKqkFVOX)) {
            oBRSAaY obrsaay = new oBRSAaY(a8M16933OXoBRSAaYbL, null, this.f49427zyhKqkFVOX, null);
            materialCalendarGridView.setNumColumns(a8M16933OXoBRSAaYbL.f16474RSAaY);
            materialCalendarGridView.setAdapter((ListAdapter) obrsaay);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m46282RSAaYbLdHgwGP(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new zyhKqkFVOX(materialCalendarGridView));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public CharSequence m46275oBRSAaY(int i) {
        return m46271RSAaYb(i).m16929EcrQTnpuWeU();
    }
}
