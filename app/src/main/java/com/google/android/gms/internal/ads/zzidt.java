package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzidt {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzidt f43385RSAaYb = new zzidt(true);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f43386EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f43387ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzign f43388zyhKqkFVOX = new zzigj();

    private zzidt() {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m39552DjtfZs(Object obj) {
        if (obj instanceof zzifq) {
            return ((zzifq) obj).mo39586ixm();
        }
        if (obj instanceof zziey) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m39553fZsNJMl(zzids zzidsVar, Object obj) {
        zzihg zzihgVarMo39548EcrQTnpuWeUzy = zzidsVar.mo39548EcrQTnpuWeUzy();
        int iMo39550zyhKqkFVOX = zzidsVar.mo39550zyhKqkFVOX();
        if (!zzidsVar.mo39551qkFVOXoBRSAaY()) {
            return m39556puWeUzyhK(zzihgVarMo39548EcrQTnpuWeUzy, iMo39550zyhKqkFVOX, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzidsVar.mo39549ixm()) {
            int iM39556puWeUzyhK = 0;
            while (i < size) {
                iM39556puWeUzyhK += m39556puWeUzyhK(zzihgVarMo39548EcrQTnpuWeUzy, iMo39550zyhKqkFVOX, list.get(i));
                i++;
            }
            return iM39556puWeUzyhK;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM39554lCixm = 0;
        while (i < size) {
            iM39554lCixm += m39554lCixm(zzihgVarMo39548EcrQTnpuWeUzy, list.get(i));
            i++;
        }
        return zzidj.m39492ixm(iMo39550zyhKqkFVOX << 3) + iM39554lCixm + zzidj.m39492ixm(iM39554lCixm);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m39554lCixm(zzihg zzihgVar, Object obj) {
        int iM39891EcrQTnpuWeUzy;
        int iM39492ixm;
        zzihg zzihgVar2 = zzihg.f43597VOXoBRSAa;
        zzihh zzihhVar = zzihh.INT;
        switch (zzihgVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                boolean z = zzidj.f43372EcrQTnpuWeUzy;
                return 8;
            case 1:
                ((Float) obj).getClass();
                boolean z2 = zzidj.f43372EcrQTnpuWeUzy;
                return 4;
            case 2:
                return zzidj.m39491RSAaYb(((Long) obj).longValue());
            case 3:
                return zzidj.m39491RSAaYb(((Long) obj).longValue());
            case 4:
                return zzidj.m39491RSAaYb(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                boolean z3 = zzidj.f43372EcrQTnpuWeUzy;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                boolean z4 = zzidj.f43372EcrQTnpuWeUzy;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                boolean z5 = zzidj.f43372EcrQTnpuWeUzy;
                return 1;
            case 8:
                if (!(obj instanceof zzida)) {
                    boolean z6 = zzidj.f43372EcrQTnpuWeUzy;
                    iM39891EcrQTnpuWeUzy = zzihf.m39891EcrQTnpuWeUzy((String) obj);
                    iM39492ixm = zzidj.m39492ixm(iM39891EcrQTnpuWeUzy);
                } else {
                    boolean z7 = zzidj.f43372EcrQTnpuWeUzy;
                    iM39891EcrQTnpuWeUzy = ((zzida) obj).mo39329qkFVOXoB();
                    iM39492ixm = zzidj.m39492ixm(iM39891EcrQTnpuWeUzy);
                }
                break;
            case 9:
                return ((zzifp) obj).mo39617EcrQTnpuWeUzy();
            case 10:
                if (!(obj instanceof zziey)) {
                    return zzidj.m39494oBRSAaY((zzifp) obj);
                }
                iM39891EcrQTnpuWeUzy = ((zziey) obj).m39656EcrQTnpuWeUzy();
                iM39492ixm = zzidj.m39492ixm(iM39891EcrQTnpuWeUzy);
                break;
                break;
            case 11:
                if (!(obj instanceof zzida)) {
                    boolean z8 = zzidj.f43372EcrQTnpuWeUzy;
                    iM39891EcrQTnpuWeUzy = ((byte[]) obj).length;
                    iM39492ixm = zzidj.m39492ixm(iM39891EcrQTnpuWeUzy);
                } else {
                    boolean z9 = zzidj.f43372EcrQTnpuWeUzy;
                    iM39891EcrQTnpuWeUzy = ((zzida) obj).mo39329qkFVOXoB();
                    iM39492ixm = zzidj.m39492ixm(iM39891EcrQTnpuWeUzy);
                }
                break;
            case 12:
                return zzidj.m39492ixm(((Integer) obj).intValue());
            case 13:
                return obj instanceof zziei ? zzidj.m39491RSAaYb(((zziei) obj).mo30856zyhKqkFVOX()) : zzidj.m39491RSAaYb(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                boolean z10 = zzidj.f43372EcrQTnpuWeUzy;
                return 4;
            case 15:
                ((Long) obj).getClass();
                boolean z11 = zzidj.f43372EcrQTnpuWeUzy;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzidj.m39492ixm((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzidj.m39491RSAaYb((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM39492ixm + iM39891EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final int m39555qkFVOXoB(Map.Entry entry) {
        int i;
        int iM39492ixm;
        int iM39492ixm2;
        zzids zzidsVar = (zzids) entry.getKey();
        Object value = entry.getValue();
        if (zzidsVar.zzc() != zzihh.MESSAGE || zzidsVar.mo39551qkFVOXoBRSAaY() || zzidsVar.mo39549ixm()) {
            return m39553fZsNJMl(zzidsVar, value);
        }
        if (value instanceof zziey) {
            int iMo39550zyhKqkFVOX = ((zzids) entry.getKey()).mo39550zyhKqkFVOX();
            int iM39492ixm3 = zzidj.m39492ixm(8);
            i = iM39492ixm3 + iM39492ixm3;
            iM39492ixm = zzidj.m39492ixm(16) + zzidj.m39492ixm(iMo39550zyhKqkFVOX);
            int iM39492ixm4 = zzidj.m39492ixm(24);
            int iM39656EcrQTnpuWeUzy = ((zziey) value).m39656EcrQTnpuWeUzy();
            iM39492ixm2 = iM39492ixm4 + zzidj.m39492ixm(iM39656EcrQTnpuWeUzy) + iM39656EcrQTnpuWeUzy;
        } else {
            int iMo39550zyhKqkFVOX2 = ((zzids) entry.getKey()).mo39550zyhKqkFVOX();
            int iM39492ixm5 = zzidj.m39492ixm(8);
            i = iM39492ixm5 + iM39492ixm5;
            iM39492ixm = zzidj.m39492ixm(16) + zzidj.m39492ixm(iMo39550zyhKqkFVOX2);
            iM39492ixm2 = zzidj.m39492ixm(24) + zzidj.m39494oBRSAaY((zzifp) value);
        }
        return i + iM39492ixm + iM39492ixm2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m39556puWeUzyhK(zzihg zzihgVar, int i, Object obj) {
        int iM39492ixm = zzidj.m39492ixm(i << 3);
        if (zzihgVar == zzihg.f43599XoBRSAaYbLdHgw) {
            iM39492ixm += iM39492ixm;
        }
        return iM39492ixm + m39554lCixm(zzihgVar, obj);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzidt m39557zyhKqkFVOX() {
        return f43385RSAaYb;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m39558YbLdHgwGPDjtfZsN(Map.Entry entry) {
        zzids zzidsVar = (zzids) entry.getKey();
        if (zzidsVar.zzc() != zzihh.MESSAGE) {
            return true;
        }
        if (!zzidsVar.mo39551qkFVOXoBRSAaY()) {
            return m39552DjtfZs(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m39552DjtfZs(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0045 A[RETURN] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final void m39559zyhKq(zzids zzidsVar, Object obj) {
        boolean z;
        zzidsVar.mo39548EcrQTnpuWeUzy();
        obj.getClass();
        zzihg zzihgVar = zzihg.f43597VOXoBRSAa;
        zzihh zzihhVar = zzihh.INT;
        switch (r0.m39895RSAaYb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzida) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zziei)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzifp) || (obj instanceof zziey)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzidsVar.mo39550zyhKqkFVOX()), zzidsVar.mo39548EcrQTnpuWeUzy().m39895RSAaYb(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m39560jtfZsNJMlC(zzidj zzidjVar, zzihg zzihgVar, int i, Object obj) {
        if (zzihgVar == zzihg.f43599XoBRSAaYbLdHgw) {
            zzidjVar.mo39472puWeUzyhK(i, 3);
            ((zzifp) obj).mo39290jtfZsNJMlC(zzidjVar);
            zzidjVar.mo39472puWeUzyhK(i, 4);
            return;
        }
        zzidjVar.mo39472puWeUzyhK(i, zzihgVar.m39896oBRSAaY());
        zzihh zzihhVar = zzihh.INT;
        switch (zzihgVar.ordinal()) {
            case 0:
                zzidjVar.mo39462VOXoBRSAa(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzidjVar.mo39481hKqkFVOX(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzidjVar.mo39471EcrQTnpuWeUz(((Long) obj).longValue());
                break;
            case 3:
                zzidjVar.mo39471EcrQTnpuWeUz(((Long) obj).longValue());
                break;
            case 4:
                zzidjVar.mo39466sNJMlCixm(((Integer) obj).intValue());
                break;
            case 5:
                zzidjVar.mo39462VOXoBRSAa(((Long) obj).longValue());
                break;
            case 6:
                zzidjVar.mo39481hKqkFVOX(((Integer) obj).intValue());
                break;
            case 7:
                zzidjVar.mo39477xm(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzida)) {
                    zzidjVar.mo39463RSAaY((String) obj);
                } else {
                    zzidjVar.mo39479zyhKqkFVOX((zzida) obj);
                }
                break;
            case 9:
                ((zzifp) obj).mo39290jtfZsNJMlC(zzidjVar);
                break;
            case 10:
                zzidjVar.mo39465lCixm((zzifp) obj);
                break;
            case 11:
                if (!(obj instanceof zzida)) {
                    byte[] bArr = (byte[]) obj;
                    zzidjVar.mo39478OXoBRSAaYbL(bArr, 0, bArr.length);
                } else {
                    zzidjVar.mo39479zyhKqkFVOX((zzida) obj);
                }
                break;
            case 12:
                zzidjVar.mo39476AaYbLdHgwGPDjtfZ(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zziei)) {
                    zzidjVar.mo39466sNJMlCixm(((Integer) obj).intValue());
                } else {
                    zzidjVar.mo39466sNJMlCixm(((zziei) obj).mo30856zyhKqkFVOX());
                }
                break;
            case 14:
                zzidjVar.mo39481hKqkFVOX(((Integer) obj).intValue());
                break;
            case 15:
                zzidjVar.mo39462VOXoBRSAa(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzidjVar.mo39476AaYbLdHgwGPDjtfZ((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzidjVar.mo39471EcrQTnpuWeUz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzidt zzidtVar = new zzidt();
        zzign zzignVar = this.f43388zyhKqkFVOX;
        int iM39809ixm = zzignVar.m39809ixm();
        for (int i = 0; i < iM39809ixm; i++) {
            Map.Entry entryM39803RSAaYb = zzignVar.m39803RSAaYb(i);
            zzidtVar.m39562RSAaYb((zzids) ((zzigk) entryM39803RSAaYb).m39800RSAaYb(), entryM39803RSAaYb.getValue());
        }
        for (Map.Entry entry : zzignVar.m39815oBRSAaY()) {
            zzidtVar.m39562RSAaYb((zzids) entry.getKey(), entry.getValue());
        }
        zzidtVar.f43387ixm = this.f43387ixm;
        return zzidtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzidt) {
            return this.f43388zyhKqkFVOX.equals(((zzidt) obj).f43388zyhKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f43388zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m39561EcrQTnpuWeUzy() {
        if (this.f43386EcrQTnpuWeUzy) {
            return;
        }
        zzign zzignVar = this.f43388zyhKqkFVOX;
        int iM39809ixm = zzignVar.m39809ixm();
        for (int i = 0; i < iM39809ixm; i++) {
            Object value = zzignVar.m39803RSAaYb(i).getValue();
            if (value instanceof zziee) {
                ((zziee) value).m39619xb13f1487();
            }
        }
        Iterator it = zzignVar.m39815oBRSAaY().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zziee) {
                ((zziee) value2).m39619xb13f1487();
            }
        }
        zzignVar.mo39798zyhKqkFVOX();
        this.f43386EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39562RSAaYb(zzids zzidsVar, Object obj) {
        if (!zzidsVar.mo39551qkFVOXoBRSAaY()) {
            m39559zyhKq(zzidsVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                m39559zyhKq(zzidsVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zziey) {
            this.f43387ixm = true;
        }
        this.f43388zyhKqkFVOX.put(zzidsVar, obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Iterator m39563ixm() {
        zzign zzignVar = this.f43388zyhKqkFVOX;
        if (zzignVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f43387ixm ? new zziex(zzignVar.entrySet().iterator()) : zzignVar.entrySet().iterator();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m39564qkFVOXoBRSAaY() {
        zzign zzignVar = this.f43388zyhKqkFVOX;
        int iM39809ixm = zzignVar.m39809ixm();
        int iM39555qkFVOXoB = 0;
        for (int i = 0; i < iM39809ixm; i++) {
            iM39555qkFVOXoB += m39555qkFVOXoB(zzignVar.m39803RSAaYb(i));
        }
        Iterator it = zzignVar.m39815oBRSAaY().iterator();
        while (it.hasNext()) {
            iM39555qkFVOXoB += m39555qkFVOXoB((Map.Entry) it.next());
        }
        return iM39555qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m39565oBRSAaY() {
        zzign zzignVar = this.f43388zyhKqkFVOX;
        int iM39809ixm = zzignVar.m39809ixm();
        for (int i = 0; i < iM39809ixm; i++) {
            if (!m39558YbLdHgwGPDjtfZsN(zzignVar.m39803RSAaYb(i))) {
                return false;
            }
        }
        Iterator it = zzignVar.m39815oBRSAaY().iterator();
        while (it.hasNext()) {
            if (!m39558YbLdHgwGPDjtfZsN((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public zzidt(boolean z) {
        m39561EcrQTnpuWeUzy();
        m39561EcrQTnpuWeUzy();
    }
}
