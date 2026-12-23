package com.google.android.gms.common.util;

import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static List m28737EcrQTnpuWeUzy(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Map m28738RSAaYb(Object[] objArr, Object[] objArr2) {
        int length = objArr.length;
        int length2 = objArr2.length;
        if (length != length2) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 44 + String.valueOf(length2).length());
            sb.append("Key and values array lengths not equal: ");
            sb.append(length);
            sb.append(" != ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(objArr[0], objArr2[0]);
        }
        Map mapM28740puWeUzyhK = m28740puWeUzyhK(length, false);
        for (int i = 0; i < objArr.length; i++) {
            mapM28740puWeUzyhK.put(objArr[i], objArr2[i]);
        }
        return Collections.unmodifiableMap(mapM28740puWeUzyhK);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Map m28739ixm(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Map mapM28740puWeUzyhK = m28740puWeUzyhK(3, false);
        mapM28740puWeUzyhK.put(obj, obj2);
        mapM28740puWeUzyhK.put(obj3, obj4);
        mapM28740puWeUzyhK.put(obj5, obj6);
        return Collections.unmodifiableMap(mapM28740puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Map m28740puWeUzyhK(int i, boolean z) {
        return i <= 256 ? new ArrayMap(i) : new HashMap(i, 1.0f);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static List m28741zyhKqkFVOX(Object obj) {
        return Collections.singletonList(obj);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Set m28742jtfZsNJMlC(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        if (length == 2) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Set setM28743qkFVOXoBRSAaY = m28743qkFVOXoBRSAaY(2, false);
            setM28743qkFVOXoBRSAaY.add(obj);
            setM28743qkFVOXoBRSAaY.add(obj2);
            return Collections.unmodifiableSet(setM28743qkFVOXoBRSAaY);
        }
        if (length == 3) {
            return m28744oBRSAaY(objArr[0], objArr[1], objArr[2]);
        }
        if (length != 4) {
            Set setM28743qkFVOXoBRSAaY2 = m28743qkFVOXoBRSAaY(length, false);
            Collections.addAll(setM28743qkFVOXoBRSAaY2, objArr);
            return Collections.unmodifiableSet(setM28743qkFVOXoBRSAaY2);
        }
        Object obj3 = objArr[0];
        Object obj4 = objArr[1];
        Object obj5 = objArr[2];
        Object obj6 = objArr[3];
        Set setM28743qkFVOXoBRSAaY3 = m28743qkFVOXoBRSAaY(4, false);
        setM28743qkFVOXoBRSAaY3.add(obj3);
        setM28743qkFVOXoBRSAaY3.add(obj4);
        setM28743qkFVOXoBRSAaY3.add(obj5);
        setM28743qkFVOXoBRSAaY3.add(obj6);
        return Collections.unmodifiableSet(setM28743qkFVOXoBRSAaY3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Set m28743qkFVOXoBRSAaY(int i, boolean z) {
        if (i <= (true != z ? 256 : 128)) {
            return new ArraySet(i);
        }
        return new HashSet(i, true != z ? 1.0f : 0.75f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Set m28744oBRSAaY(Object obj, Object obj2, Object obj3) {
        Set setM28743qkFVOXoBRSAaY = m28743qkFVOXoBRSAaY(3, false);
        setM28743qkFVOXoBRSAaY.add(obj);
        setM28743qkFVOXoBRSAaY.add(obj2);
        setM28743qkFVOXoBRSAaY.add(obj3);
        return Collections.unmodifiableSet(setM28743qkFVOXoBRSAaY);
    }
}
