package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC1421xE;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzams implements zzafy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzamz f27509EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f27510ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzagb f27511zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    private final boolean m29745zyhKqkFVOX(zzafz zzafzVar) {
        zzamu zzamuVar = new zzamu();
        if (zzamuVar.m29753ixm(zzafzVar, true) && (zzamuVar.f27520zyhKqkFVOX & 2) == 2) {
            int iMin = Math.min(zzamuVar.f27523oBRSAaY, 8);
            zzet zzetVar = new zzet(iMin);
            zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, iMin);
            zzetVar.m35156ZsNJMlCixm(0);
            if (zzetVar.m35173LdHgwGPDjtfZsNJM() >= 5 && zzetVar.m35147zyhKq() == 127 && zzetVar.m35185tfZsNJMlCixm() == 1179402563) {
                this.f27509EcrQTnpuWeUzy = new zzamq();
            } else {
                zzetVar.m35156ZsNJMlCixm(0);
                try {
                    if (zzhe.m37902ixm(1, zzetVar, true)) {
                        this.f27509EcrQTnpuWeUzy = new zzanb();
                    } else {
                        zzetVar.m35156ZsNJMlCixm(0);
                        if (zzamw.m29755fZsNJMl(zzetVar)) {
                            this.f27509EcrQTnpuWeUzy = new zzamw();
                        }
                    }
                } catch (zzat unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ List mo29403EcrQTnpuWeUzy() {
        return AbstractC1421xE.m21875zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo29404RSAaYb() {
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo29405lCixm(zzafz zzafzVar, zzagy zzagyVar) throws zzat {
        this.f27511zyhKqkFVOX.getClass();
        if (this.f27509EcrQTnpuWeUzy == null) {
            if (!m29745zyhKqkFVOX(zzafzVar)) {
                throw zzat.m30124EcrQTnpuWeUzy("Failed to determine bitstream type", null);
            }
            zzafzVar.mo29367lCixm();
        }
        if (!this.f27510ixm) {
            zzahk zzahkVarMo29410EcrQTnpuWeUzy = this.f27511zyhKqkFVOX.mo29410EcrQTnpuWeUzy(0, 1);
            this.f27511zyhKqkFVOX.mo29411VOXoBRSAa();
            this.f27509EcrQTnpuWeUzy.m29757RSAaYb(this.f27511zyhKqkFVOX, zzahkVarMo29410EcrQTnpuWeUzy);
            this.f27510ixm = true;
        }
        return this.f27509EcrQTnpuWeUzy.m29760jtfZsNJMlC(zzafzVar, zzagyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29406puWeUzyhK(zzagb zzagbVar) {
        this.f27511zyhKqkFVOX = zzagbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo29407jtfZsNJMlC(long j, long j2) {
        zzamz zzamzVar = this.f27509EcrQTnpuWeUzy;
        if (zzamzVar != null) {
            zzamzVar.m29762oBRSAaY(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo29408qkFVOXoBRSAaY(zzafz zzafzVar) {
        try {
            return m29745zyhKqkFVOX(zzafzVar);
        } catch (zzat unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ zzafy mo29409oBRSAaY() {
        return AbstractC1421xE.m21874EcrQTnpuWeUzy(this);
    }
}
