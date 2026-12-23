package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzafk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzafj f26663EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f26664RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzafg f26665ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzafe f26666zyhKqkFVOX;

    public zzafk(zzafh zzafhVar, zzafj zzafjVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f26663EcrQTnpuWeUzy = zzafjVar;
        this.f26664RSAaYb = i;
        this.f26666zyhKqkFVOX = new zzafe(zzafhVar, j, 0L, j3, j4, j5, j6);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int m29346jtfZsNJMlC(zzafz zzafzVar, long j, zzagy zzagyVar) {
        if (j == zzafzVar.mo29377zyhKq()) {
            return 0;
        }
        zzagyVar.f26781zyhKqkFVOX = j;
        return 1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final boolean m29347qkFVOXoBRSAaY(zzafz zzafzVar, long j) {
        long jMo29377zyhKq = j - zzafzVar.mo29377zyhKq();
        if (jMo29377zyhKq < 0 || jMo29377zyhKq > 262144) {
            return false;
        }
        zzafzVar.mo29374EcrQTnpuWeUz((int) jMo29377zyhKq);
        return true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29348EcrQTnpuWeUzy(long j) {
        zzafg zzafgVar = this.f26665ixm;
        if (zzafgVar == null || zzafgVar.m29337oBRSAaY() != j) {
            zzafe zzafeVar = this.f26666zyhKqkFVOX;
            this.f26665ixm = new zzafg(j, zzafeVar.m29326qkFVOXoBRSAaY(j), 0L, zzafeVar.m29321lCixm(), zzafeVar.m29320fZsNJMl(), zzafeVar.m29327oBRSAaY(), zzafeVar.m29325YbLdHgwGPDjtfZsN());
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m29349RSAaYb(zzafz zzafzVar, zzagy zzagyVar) {
        while (true) {
            zzafg zzafgVar = this.f26665ixm;
            zzafgVar.getClass();
            long jM29330EcrQTnpuWeUzy = zzafgVar.m29330EcrQTnpuWeUzy();
            long jM29333ixm = zzafgVar.m29333ixm();
            long jM29334puWeUzyhK = zzafgVar.m29334puWeUzyhK();
            if (jM29333ixm - jM29330EcrQTnpuWeUzy <= this.f26664RSAaYb) {
                m29352oBRSAaY(false, jM29330EcrQTnpuWeUzy);
                return m29346jtfZsNJMlC(zzafzVar, jM29330EcrQTnpuWeUzy, zzagyVar);
            }
            if (!m29347qkFVOXoBRSAaY(zzafzVar, jM29334puWeUzyhK)) {
                return m29346jtfZsNJMlC(zzafzVar, jM29334puWeUzyhK, zzagyVar);
            }
            zzafzVar.mo29367lCixm();
            zzafi zzafiVarMo29345zyhKqkFVOX = this.f26663EcrQTnpuWeUzy.mo29345zyhKqkFVOX(zzafzVar, zzafgVar.m29331RSAaYb());
            int iM29341RSAaYb = zzafiVarMo29345zyhKqkFVOX.m29341RSAaYb();
            if (iM29341RSAaYb == -3) {
                m29352oBRSAaY(false, jM29334puWeUzyhK);
                return m29346jtfZsNJMlC(zzafzVar, jM29334puWeUzyhK, zzagyVar);
            }
            if (iM29341RSAaYb == -2) {
                zzafgVar.m29335jtfZsNJMlC(zzafiVarMo29345zyhKqkFVOX.m29343oBRSAaY(), zzafiVarMo29345zyhKqkFVOX.m29342jtfZsNJMlC());
            } else {
                if (iM29341RSAaYb != -1) {
                    m29347qkFVOXoBRSAaY(zzafzVar, zzafiVarMo29345zyhKqkFVOX.m29342jtfZsNJMlC());
                    m29352oBRSAaY(true, zzafiVarMo29345zyhKqkFVOX.m29342jtfZsNJMlC());
                    return m29346jtfZsNJMlC(zzafzVar, zzafiVarMo29345zyhKqkFVOX.m29342jtfZsNJMlC(), zzagyVar);
                }
                zzafgVar.m29336qkFVOXoBRSAaY(zzafiVarMo29345zyhKqkFVOX.m29343oBRSAaY(), zzafiVarMo29345zyhKqkFVOX.m29342jtfZsNJMlC());
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m29350ixm() {
        return this.f26665ixm != null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzahb m29351zyhKqkFVOX() {
        return this.f26666zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m29352oBRSAaY(boolean z, long j) {
        this.f26665ixm = null;
        this.f26663EcrQTnpuWeUzy.mo29344EcrQTnpuWeUzy();
    }
}
