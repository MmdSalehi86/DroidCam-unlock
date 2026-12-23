package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㆅÙㄜsⳄNሉJḎÀᘩð㶤Mḛéኴúᬱlጰþ㚗ùᮺòㄭÿ㷞Cᜡµ㷋ñ㹲åᆕiᛸx㹛m㾓Ë, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2059sNJMlCixm {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SharedPreferences f22426zyhKqkFVOX;

    public C2059sNJMlCixm(Context context, String str) {
        this.f22426zyhKqkFVOX = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized void m24648EcrQTnpuWeUzy() {
        try {
            SharedPreferences.Editor editorEdit = this.f22426zyhKqkFVOX.edit();
            int i = 0;
            for (Map.Entry<String, ?> entry : this.f22426zyhKqkFVOX.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM24649RSAaYb = m24649RSAaYb(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM24649RSAaYb)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM24649RSAaYb);
                        i++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized String m24649RSAaYb(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized void m24650lCixm(String str, String str2) {
        m24654jtfZsNJMlC(str2);
        HashSet hashSet = new HashSet(this.f22426zyhKqkFVOX.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f22426zyhKqkFVOX.edit().putStringSet(str, hashSet).commit();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized List m24651ixm() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f22426zyhKqkFVOX.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m24649RSAaYb(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC1820vIEcrQ.m23667zyhKqkFVOX(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            m24652puWeUzyhK(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public synchronized void m24652puWeUzyhK(long j) {
        this.f22426zyhKqkFVOX.edit().putLong("fire-global", j).commit();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m24653zyhKqkFVOX() {
        try {
            long j = this.f22426zyhKqkFVOX.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f22426zyhKqkFVOX.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f22426zyhKqkFVOX.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f22426zyhKqkFVOX.edit().putStringSet(key, hashSet).putLong("fire-count", j - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m24654jtfZsNJMlC(String str) {
        try {
            String strM24656oBRSAaY = m24656oBRSAaY(str);
            if (strM24656oBRSAaY == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f22426zyhKqkFVOX.getStringSet(strM24656oBRSAaY, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f22426zyhKqkFVOX.edit().remove(strM24656oBRSAaY).commit();
            } else {
                this.f22426zyhKqkFVOX.edit().putStringSet(strM24656oBRSAaY, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized void m24655qkFVOXoBRSAaY(long j, String str) {
        String strM24649RSAaYb = m24649RSAaYb(j);
        if (this.f22426zyhKqkFVOX.getString("last-used-date", "").equals(strM24649RSAaYb)) {
            String strM24656oBRSAaY = m24656oBRSAaY(strM24649RSAaYb);
            if (strM24656oBRSAaY == null) {
                return;
            }
            if (strM24656oBRSAaY.equals(str)) {
                return;
            }
            m24650lCixm(str, strM24649RSAaYb);
            return;
        }
        long j2 = this.f22426zyhKqkFVOX.getLong("fire-count", 0L);
        if (j2 + 1 == 30) {
            m24653zyhKqkFVOX();
            j2 = this.f22426zyhKqkFVOX.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f22426zyhKqkFVOX.getStringSet(str, new HashSet()));
        hashSet.add(strM24649RSAaYb);
        this.f22426zyhKqkFVOX.edit().putStringSet(str, hashSet).putLong("fire-count", j2 + 1).putString("last-used-date", strM24649RSAaYb).commit();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized String m24656oBRSAaY(String str) {
        for (Map.Entry<String, ?> entry : this.f22426zyhKqkFVOX.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }
}
