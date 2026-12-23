package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzatx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f28394EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f28395RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f28396ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final List f28397puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f28398zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f28399jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long f28400qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f28401oBRSAaY;

    public zzatx(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.f28394EcrQTnpuWeUzy = str;
        this.f28396ixm = true == "".equals(str2) ? null : str2;
        this.f28395RSAaYb = j;
        this.f28401oBRSAaY = j2;
        this.f28399jtfZsNJMlC = j3;
        this.f28400qkFVOXoBRSAaY = j4;
        this.f28397puWeUzyhK = list;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzatx m30173zyhKqkFVOX(zzaty zzatyVar) throws IOException {
        if (zzaua.m30180puWeUzyhK(zzatyVar) != 538247942) {
            throw new IOException();
        }
        String strM30175DjtfZs = zzaua.m30175DjtfZs(zzatyVar);
        String strM30175DjtfZs2 = zzaua.m30175DjtfZs(zzatyVar);
        long jM30176fZsNJMl = zzaua.m30176fZsNJMl(zzatyVar);
        long jM30176fZsNJMl2 = zzaua.m30176fZsNJMl(zzatyVar);
        long jM30176fZsNJMl3 = zzaua.m30176fZsNJMl(zzatyVar);
        long jM30176fZsNJMl4 = zzaua.m30176fZsNJMl(zzatyVar);
        int iM30180puWeUzyhK = zzaua.m30180puWeUzyhK(zzatyVar);
        if (iM30180puWeUzyhK < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(iM30180puWeUzyhK).length() + 20);
            sb.append("readHeaderList size=");
            sb.append(iM30180puWeUzyhK);
            throw new IOException(sb.toString());
        }
        List arrayList = iM30180puWeUzyhK == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i = 0; i < iM30180puWeUzyhK; i++) {
            arrayList.add(new zzasw(zzaua.m30175DjtfZs(zzatyVar).intern(), zzaua.m30175DjtfZs(zzatyVar).intern()));
        }
        return new zzatx(strM30175DjtfZs, strM30175DjtfZs2, jM30176fZsNJMl, jM30176fZsNJMl2, jM30176fZsNJMl3, jM30176fZsNJMl4, arrayList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzatx(String str, zzasn zzasnVar) {
        String str2 = zzasnVar.f28306EcrQTnpuWeUzy;
        long j = zzasnVar.f28308ixm;
        long j2 = zzasnVar.f28307RSAaYb;
        long j3 = zzasnVar.f28313oBRSAaY;
        long j4 = zzasnVar.f28311jtfZsNJMlC;
        List arrayList = zzasnVar.f28309puWeUzyhK;
        if (arrayList == null) {
            Map map = zzasnVar.f28312qkFVOXoBRSAaY;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new zzasw((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }
}
