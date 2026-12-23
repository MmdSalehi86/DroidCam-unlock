package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgm {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgl f48032zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final AtomicReference f48029EcrQTnpuWeUzy = new AtomicReference();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final AtomicReference f48031ixm = new AtomicReference();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final AtomicReference f48030RSAaYb = new AtomicReference();

    public zzgm(zzgl zzglVar) {
        this.f48032zyhKqkFVOX = zzglVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final String m44898qkFVOXoBRSAaY(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        Preconditions.m28484qkFVOXoB(strArr);
        Preconditions.m28484qkFVOXoB(strArr2);
        Preconditions.m28484qkFVOXoB(atomicReference);
        Preconditions.m28487zyhKqkFVOX(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i];
                        if (str2 == null) {
                            str2 = strArr2[i] + "(" + strArr[i] + ")";
                            strArr3[i] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m44899EcrQTnpuWeUzy(String str) {
        if (str == null) {
            return null;
        }
        return !this.f48032zyhKqkFVOX.mo44897zyhKqkFVOX() ? str : m44898qkFVOXoBRSAaY(str, zzjm.f48370EcrQTnpuWeUzy, zzjm.f48373zyhKqkFVOX, f48031ixm);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m44900RSAaYb(zzbg zzbgVar) {
        String string;
        zzgl zzglVar = this.f48032zyhKqkFVOX;
        if (!zzglVar.mo44897zyhKqkFVOX()) {
            return zzbgVar.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(zzbgVar.f47757VOXoBRSAa);
        sb.append(",name=");
        sb.append(m44902zyhKqkFVOX(zzbgVar.f47760hKqkFVOX));
        sb.append(",params=");
        zzbe zzbeVar = zzbgVar.f47759EcrQTnpuWeUz;
        if (zzbeVar == null) {
            string = null;
        } else {
            string = !zzglVar.mo44897zyhKqkFVOX() ? zzbeVar.toString() : m44904oBRSAaY(zzbeVar.m44820sNJMlC());
        }
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m44901ixm(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f48032zyhKqkFVOX.mo44897zyhKqkFVOX()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m44898qkFVOXoBRSAaY(str, zzjn.f48374EcrQTnpuWeUzy, zzjn.f48375zyhKqkFVOX, f48030RSAaYb);
        }
        return "experiment_id(" + str + ")";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m44902zyhKqkFVOX(String str) {
        if (str == null) {
            return null;
        }
        return !this.f48032zyhKqkFVOX.mo44897zyhKqkFVOX() ? str : m44898qkFVOXoBRSAaY(str, zzjl.f48368ixm, zzjl.f48369zyhKqkFVOX, f48029EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m44903jtfZsNJMlC(Object[] objArr) {
        if (objArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strM44904oBRSAaY = obj instanceof Bundle ? m44904oBRSAaY((Bundle) obj) : String.valueOf(obj);
            if (strM44904oBRSAaY != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strM44904oBRSAaY);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m44904oBRSAaY(Bundle bundle) {
        String strM44903jtfZsNJMlC;
        if (bundle == null) {
            return null;
        }
        if (!this.f48032zyhKqkFVOX.mo44897zyhKqkFVOX()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(m44899EcrQTnpuWeUzy(str));
            sb.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strM44903jtfZsNJMlC = m44903jtfZsNJMlC(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strM44903jtfZsNJMlC = m44903jtfZsNJMlC((Object[]) obj);
            } else {
                strM44903jtfZsNJMlC = obj instanceof ArrayList ? m44903jtfZsNJMlC(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb.append(strM44903jtfZsNJMlC);
        }
        sb.append("}]");
        return sb.toString();
    }
}
