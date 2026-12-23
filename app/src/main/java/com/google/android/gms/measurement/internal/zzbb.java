package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f47737EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f47738RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f47739ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f47740zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbe f47741jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f47742oBRSAaY;

    public zzbb(zzib zzibVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzbe zzbeVar;
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        Preconditions.m28491qkFVOXoBRSAaY(str3);
        this.f47740zyhKqkFVOX = str2;
        this.f47737EcrQTnpuWeUzy = str3;
        this.f47739ixm = true == TextUtils.isEmpty(str) ? null : str;
        this.f47738RSAaYb = j;
        this.f47742oBRSAaY = j2;
        if (j2 != 0 && j2 > j) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Event created with reverse previous/current timestamps. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbeVar = new zzbe(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Param name can't be null");
                    it.remove();
                } else {
                    Object objM45625DjtfZsNJMl = zzibVar.m45152LdHgwGPDjtfZsNJM().m45625DjtfZsNJMl(next, bundle2.get(next));
                    if (objM45625DjtfZsNJMl == null) {
                        zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Param value can't be null", zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(next));
                        it.remove();
                    } else {
                        zzibVar.m45152LdHgwGPDjtfZsNJM().m45614VOXoBRSAa(bundle2, next, objM45625DjtfZsNJMl);
                    }
                }
            }
            zzbeVar = new zzbe(bundle2);
        }
        this.f47741jtfZsNJMlC = zzbeVar;
    }

    public final String toString() {
        String string = this.f47741jtfZsNJMlC.toString();
        String str = this.f47740zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f47737EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbb m44810zyhKqkFVOX(zzib zzibVar, long j) {
        return new zzbb(zzibVar, this.f47739ixm, this.f47740zyhKqkFVOX, this.f47737EcrQTnpuWeUzy, this.f47738RSAaYb, j, this.f47741jtfZsNJMlC);
    }

    public zzbb(zzib zzibVar, String str, String str2, String str3, long j, long j2, zzbe zzbeVar) {
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        Preconditions.m28491qkFVOXoBRSAaY(str3);
        Preconditions.m28484qkFVOXoB(zzbeVar);
        this.f47740zyhKqkFVOX = str2;
        this.f47737EcrQTnpuWeUzy = str3;
        this.f47739ixm = true == TextUtils.isEmpty(str) ? null : str;
        this.f47738RSAaYb = j;
        this.f47742oBRSAaY = j2;
        if (j2 != 0 && j2 > j) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Event created with reverse previous/current timestamps. appId, name", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), zzgt.m44916AaYbLdHgwGPDjtfZ(str3));
        }
        this.f47741jtfZsNJMlC = zzbeVar;
    }
}
