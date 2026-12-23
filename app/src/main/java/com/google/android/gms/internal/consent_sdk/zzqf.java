package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class zzqf {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzqf f45779RSAaYb = new zzqf(true);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f45780EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f45781ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzsi f45782zyhKqkFVOX = new zzsd();

    private zzqf() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m41905EcrQTnpuWeUzy(zzsz zzszVar, Object obj) {
        int iMo41810jtfZsNJMlC;
        int iM41850RSAaYb;
        zzsz zzszVar2 = zzsz.f45945VOXoBRSAa;
        zzta zztaVar = zzta.INT;
        switch (zzszVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = zzpv.f45769EcrQTnpuWeUzy;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = zzpv.f45769EcrQTnpuWeUzy;
                return 4;
            case 2:
                return zzpv.m41853oBRSAaY(((Long) obj).longValue());
            case 3:
                return zzpv.m41853oBRSAaY(((Long) obj).longValue());
            case 4:
                return zzpv.m41853oBRSAaY(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = zzpv.f45769EcrQTnpuWeUzy;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = zzpv.f45769EcrQTnpuWeUzy;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = zzpv.f45769EcrQTnpuWeUzy;
                return 1;
            case 8:
                if (!(obj instanceof zzpm)) {
                    return zzpv.m41851ixm((String) obj);
                }
                Logger logger6 = zzpv.f45769EcrQTnpuWeUzy;
                iMo41810jtfZsNJMlC = ((zzpm) obj).mo41810jtfZsNJMlC();
                iM41850RSAaYb = zzpv.m41850RSAaYb(iMo41810jtfZsNJMlC);
                break;
                break;
            case 9:
                return ((zzrq) obj).mo41949zyhKq();
            case 10:
                if (!(obj instanceof zzqz)) {
                    return zzpv.m41849EcrQTnpuWeUzy((zzrq) obj);
                }
                iMo41810jtfZsNJMlC = ((zzqz) obj).m41967zyhKqkFVOX();
                iM41850RSAaYb = zzpv.m41850RSAaYb(iMo41810jtfZsNJMlC);
                break;
                break;
            case 11:
                if (!(obj instanceof zzpm)) {
                    Logger logger7 = zzpv.f45769EcrQTnpuWeUzy;
                    iMo41810jtfZsNJMlC = ((byte[]) obj).length;
                    iM41850RSAaYb = zzpv.m41850RSAaYb(iMo41810jtfZsNJMlC);
                } else {
                    Logger logger8 = zzpv.f45769EcrQTnpuWeUzy;
                    iMo41810jtfZsNJMlC = ((zzpm) obj).mo41810jtfZsNJMlC();
                    iM41850RSAaYb = zzpv.m41850RSAaYb(iMo41810jtfZsNJMlC);
                }
                break;
            case 12:
                return zzpv.m41850RSAaYb(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzqo ? zzpv.m41853oBRSAaY(((zzqo) obj).m41959zyhKqkFVOX()) : zzpv.m41853oBRSAaY(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = zzpv.f45769EcrQTnpuWeUzy;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = zzpv.f45769EcrQTnpuWeUzy;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzpv.m41850RSAaYb((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzpv.m41853oBRSAaY((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM41850RSAaYb + iMo41810jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m41906DjtfZs(Object obj) {
        if (obj instanceof zzrr) {
            return ((zzrr) obj).mo41929EcrQTnpuWeU();
        }
        if (obj instanceof zzqz) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m41907lCixm(zzpv zzpvVar, zzsz zzszVar, int i, Object obj) {
        if (zzszVar == zzsz.f45947XoBRSAaYbLdHgw) {
            zzpvVar.mo41835EcrQTnpuWeUz(i, 3);
            ((zzrq) obj).mo41948zyhKqkFVOX(zzpvVar);
            zzpvVar.mo41835EcrQTnpuWeUz(i, 4);
            return;
        }
        zzpvVar.mo41835EcrQTnpuWeUz(i, zzszVar.m42134zyhKqkFVOX());
        zzta zztaVar = zzta.INT;
        switch (zzszVar.ordinal()) {
            case 0:
                zzpvVar.mo41842OXoBRSAaYbL(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzpvVar.mo41824EcrQTnpuWeU(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzpvVar.mo41844jtfZsNJMlC(((Long) obj).longValue());
                break;
            case 3:
                zzpvVar.mo41844jtfZsNJMlC(((Long) obj).longValue());
                break;
            case 4:
                zzpvVar.mo41834ixm(((Integer) obj).intValue());
                break;
            case 5:
                zzpvVar.mo41842OXoBRSAaYbL(((Long) obj).longValue());
                break;
            case 6:
                zzpvVar.mo41824EcrQTnpuWeU(((Integer) obj).intValue());
                break;
            case 7:
                zzpvVar.mo41825lCixm(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzpm)) {
                    zzpvVar.mo41845hKqkFVOX((String) obj);
                } else {
                    zzpvVar.mo41839zyhKq((zzpm) obj);
                }
                break;
            case 9:
                ((zzrq) obj).mo41948zyhKqkFVOX(zzpvVar);
                break;
            case 10:
                zzpvVar.mo41829lCixm((zzrq) obj);
                break;
            case 11:
                if (!(obj instanceof zzpm)) {
                    byte[] bArr = (byte[]) obj;
                    zzpvVar.mo41837YbLdHgwGPDjtfZsN(bArr, 0, bArr.length);
                } else {
                    zzpvVar.mo41839zyhKq((zzpm) obj);
                }
                break;
            case 12:
                zzpvVar.mo41827RSAaY(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzqo)) {
                    zzpvVar.mo41834ixm(((Integer) obj).intValue());
                } else {
                    zzpvVar.mo41834ixm(((zzqo) obj).m41959zyhKqkFVOX());
                }
                break;
            case 14:
                zzpvVar.mo41824EcrQTnpuWeU(((Integer) obj).intValue());
                break;
            case 15:
                zzpvVar.mo41842OXoBRSAaYbL(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzpvVar.mo41827RSAaY((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzpvVar.mo41844jtfZsNJMlC((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final int m41908qkFVOXoB(Map.Entry entry) {
        int i;
        int iM41850RSAaYb;
        int iM41850RSAaYb2;
        zzqe zzqeVar = (zzqe) entry.getKey();
        Object value = entry.getValue();
        if (zzqeVar.zzc() != zzta.MESSAGE || zzqeVar.mo41902ixm() || zzqeVar.mo41904qkFVOXoBRSAaY()) {
            return m41909ixm(zzqeVar, value);
        }
        if (value instanceof zzqz) {
            int iMo41903zyhKqkFVOX = ((zzqe) entry.getKey()).mo41903zyhKqkFVOX();
            int iM41850RSAaYb3 = zzpv.m41850RSAaYb(8);
            i = iM41850RSAaYb3 + iM41850RSAaYb3;
            iM41850RSAaYb = zzpv.m41850RSAaYb(16) + zzpv.m41850RSAaYb(iMo41903zyhKqkFVOX);
            int iM41850RSAaYb4 = zzpv.m41850RSAaYb(24);
            int iM41967zyhKqkFVOX = ((zzqz) value).m41967zyhKqkFVOX();
            iM41850RSAaYb2 = iM41850RSAaYb4 + zzpv.m41850RSAaYb(iM41967zyhKqkFVOX) + iM41967zyhKqkFVOX;
        } else {
            int iMo41903zyhKqkFVOX2 = ((zzqe) entry.getKey()).mo41903zyhKqkFVOX();
            int iM41850RSAaYb5 = zzpv.m41850RSAaYb(8);
            i = iM41850RSAaYb5 + iM41850RSAaYb5;
            iM41850RSAaYb = zzpv.m41850RSAaYb(16) + zzpv.m41850RSAaYb(iMo41903zyhKqkFVOX2);
            iM41850RSAaYb2 = zzpv.m41850RSAaYb(24) + zzpv.m41849EcrQTnpuWeUzy((zzrq) value);
        }
        return i + iM41850RSAaYb + iM41850RSAaYb2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m41909ixm(zzqe zzqeVar, Object obj) {
        zzsz zzszVarMo41901EcrQTnpuWeUzy = zzqeVar.mo41901EcrQTnpuWeUzy();
        int iMo41903zyhKqkFVOX = zzqeVar.mo41903zyhKqkFVOX();
        if (!zzqeVar.mo41902ixm()) {
            return m41910zyhKqkFVOX(zzszVarMo41901EcrQTnpuWeUzy, iMo41903zyhKqkFVOX, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzqeVar.mo41904qkFVOXoBRSAaY()) {
            int iM41910zyhKqkFVOX = 0;
            while (i < size) {
                iM41910zyhKqkFVOX += m41910zyhKqkFVOX(zzszVarMo41901EcrQTnpuWeUzy, iMo41903zyhKqkFVOX, list.get(i));
                i++;
            }
            return iM41910zyhKqkFVOX;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM41905EcrQTnpuWeUzy = 0;
        while (i < size) {
            iM41905EcrQTnpuWeUzy += m41905EcrQTnpuWeUzy(zzszVarMo41901EcrQTnpuWeUzy, list.get(i));
            i++;
        }
        return zzpv.m41850RSAaYb(iMo41903zyhKqkFVOX << 3) + iM41905EcrQTnpuWeUzy + zzpv.m41850RSAaYb(iM41905EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m41910zyhKqkFVOX(zzsz zzszVar, int i, Object obj) {
        int iM41850RSAaYb = zzpv.m41850RSAaYb(i << 3);
        if (zzszVar == zzsz.f45947XoBRSAaYbLdHgw) {
            iM41850RSAaYb += iM41850RSAaYb;
        }
        return iM41850RSAaYb + m41905EcrQTnpuWeUzy(zzszVar, obj);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m41911YbLdHgwGPDjtfZsN(Map.Entry entry) {
        zzqe zzqeVar = (zzqe) entry.getKey();
        if (zzqeVar.zzc() != zzta.MESSAGE) {
            return true;
        }
        if (!zzqeVar.mo41902ixm()) {
            return m41906DjtfZs(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m41906DjtfZs(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final void m41912zyhKq(zzqe zzqeVar, Object obj) {
        boolean z;
        zzqeVar.mo41901EcrQTnpuWeUzy();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        obj.getClass();
        zzsz zzszVar = zzsz.f45945VOXoBRSAa;
        zzta zztaVar = zzta.INT;
        switch (r0.m42133RSAaYb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzpm) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzqo)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzrq) || (obj instanceof zzqz)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzqeVar.mo41903zyhKqkFVOX()), zzqeVar.mo41901EcrQTnpuWeUzy().m42133RSAaYb(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzqf m41913oBRSAaY() {
        return f45779RSAaYb;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzqf zzqfVar = new zzqf();
        zzsi zzsiVar = this.f45782zyhKqkFVOX;
        int iM42078ixm = zzsiVar.m42078ixm();
        for (int i = 0; i < iM42078ixm; i++) {
            Map.Entry entryM42081qkFVOXoBRSAaY = zzsiVar.m42081qkFVOXoBRSAaY(i);
            zzqfVar.m41916puWeUzyhK((zzqe) ((zzse) entryM42081qkFVOXoBRSAaY).m42066RSAaYb(), entryM42081qkFVOXoBRSAaY.getValue());
        }
        for (Map.Entry entry : zzsiVar.m42073RSAaYb()) {
            zzqfVar.m41916puWeUzyhK((zzqe) entry.getKey(), entry.getValue());
        }
        zzqfVar.f45781ixm = this.f45781ixm;
        return zzqfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzqf) {
            return this.f45782zyhKqkFVOX.equals(((zzqf) obj).f45782zyhKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45782zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m41914RSAaYb() {
        zzsi zzsiVar = this.f45782zyhKqkFVOX;
        int iM42078ixm = zzsiVar.m42078ixm();
        int iM41908qkFVOXoB = 0;
        for (int i = 0; i < iM42078ixm; i++) {
            iM41908qkFVOXoB += m41908qkFVOXoB(zzsiVar.m42081qkFVOXoBRSAaY(i));
        }
        Iterator it = zzsiVar.m42073RSAaYb().iterator();
        while (it.hasNext()) {
            iM41908qkFVOXoB += m41908qkFVOXoB((Map.Entry) it.next());
        }
        return iM41908qkFVOXoB;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m41915fZsNJMl() {
        zzsi zzsiVar = this.f45782zyhKqkFVOX;
        int iM42078ixm = zzsiVar.m42078ixm();
        for (int i = 0; i < iM42078ixm; i++) {
            if (!m41911YbLdHgwGPDjtfZsN(zzsiVar.m42081qkFVOXoBRSAaY(i))) {
                return false;
            }
        }
        Iterator it = zzsiVar.m42073RSAaYb().iterator();
        while (it.hasNext()) {
            if (!m41911YbLdHgwGPDjtfZsN((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m41916puWeUzyhK(zzqe zzqeVar, Object obj) {
        if (!zzqeVar.mo41902ixm()) {
            m41912zyhKq(zzqeVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                m41912zyhKq(zzqeVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzqz) {
            this.f45781ixm = true;
        }
        this.f45782zyhKqkFVOX.put(zzqeVar, obj);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Iterator m41917jtfZsNJMlC() {
        zzsi zzsiVar = this.f45782zyhKqkFVOX;
        if (zzsiVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f45781ixm ? new zzqx(zzsiVar.entrySet().iterator()) : zzsiVar.entrySet().iterator();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m41918qkFVOXoBRSAaY() {
        if (this.f45780EcrQTnpuWeUzy) {
            return;
        }
        zzsi zzsiVar = this.f45782zyhKqkFVOX;
        int iM42078ixm = zzsiVar.m42078ixm();
        for (int i = 0; i < iM42078ixm; i++) {
            Object value = zzsiVar.m42081qkFVOXoBRSAaY(i).getValue();
            if (value instanceof zzqm) {
                ((zzqm) value).m41945sNJMlCixm();
            }
        }
        Iterator it = zzsiVar.m42073RSAaYb().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzqm) {
                ((zzqm) value2).m41945sNJMlCixm();
            }
        }
        zzsiVar.mo42064zyhKqkFVOX();
        this.f45780EcrQTnpuWeUzy = true;
    }

    public zzqf(boolean z) {
        m41918qkFVOXoBRSAaY();
        m41918qkFVOXoBRSAaY();
    }
}
