package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.CG;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhh implements zzhp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f42306EcrQTnpuWeUzy = new ArrayList(1);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzht f42307RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f42308ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f42309zyhKqkFVOX;

    public zzhh(boolean z) {
        this.f42309zyhKqkFVOX = z;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32545EcrQTnpuWeUzy(zzin zzinVar) {
        zzinVar.getClass();
        ArrayList arrayList = this.f42306EcrQTnpuWeUzy;
        if (arrayList.contains(zzinVar)) {
            return;
        }
        arrayList.add(zzinVar);
        this.f42308ixm++;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m38024RSAaYb(zzht zzhtVar) {
        this.f42307RSAaYb = zzhtVar;
        for (int i = 0; i < this.f42308ixm; i++) {
            ((zzin) this.f42306EcrQTnpuWeUzy.get(i)).mo28992fZsNJMl(this, zzhtVar, this.f42309zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m38025ixm(zzht zzhtVar) {
        for (int i = 0; i < this.f42308ixm; i++) {
            ((zzin) this.f42306EcrQTnpuWeUzy.get(i)).mo28990DjtfZs(this, zzhtVar, this.f42309zyhKqkFVOX);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ Map mo32547puWeUzyhK() {
        return CG.m17172zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m38026jtfZsNJMlC() {
        zzht zzhtVar = this.f42307RSAaYb;
        String str = zzfl.f39469zyhKqkFVOX;
        for (int i = 0; i < this.f42308ixm; i++) {
            ((zzin) this.f42306EcrQTnpuWeUzy.get(i)).mo28991RSAaYb(this, zzhtVar, this.f42309zyhKqkFVOX);
        }
        this.f42307RSAaYb = null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m38027oBRSAaY(int i) {
        zzht zzhtVar = this.f42307RSAaYb;
        String str = zzfl.f39469zyhKqkFVOX;
        for (int i2 = 0; i2 < this.f42308ixm; i2++) {
            ((zzin) this.f42306EcrQTnpuWeUzy.get(i2)).mo28993lCixm(this, zzhtVar, this.f42309zyhKqkFVOX, i);
        }
    }
}
