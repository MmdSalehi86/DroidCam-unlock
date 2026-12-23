package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class zzlv {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzlv f46556RSAaYb = new zzlv(true);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f46557EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f46558ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzod f46559zyhKqkFVOX = new zznz();

    private zzlv() {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m43362DjtfZs(Object obj) {
        if (obj instanceof zznm) {
            return ((zznm) obj).mo43390RSAaYb();
        }
        if (obj instanceof zzmu) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m43363fZsNJMl(zzlu zzluVar, Object obj) {
        zzos zzosVarMo43358EcrQTnpuWeUzy = zzluVar.mo43358EcrQTnpuWeUzy();
        int iMo43360zyhKqkFVOX = zzluVar.mo43360zyhKqkFVOX();
        if (!zzluVar.mo43361qkFVOXoBRSAaY()) {
            return m43366puWeUzyhK(zzosVarMo43358EcrQTnpuWeUzy, iMo43360zyhKqkFVOX, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzluVar.mo43359ixm()) {
            int iM43366puWeUzyhK = 0;
            while (i < size) {
                iM43366puWeUzyhK += m43366puWeUzyhK(zzosVarMo43358EcrQTnpuWeUzy, iMo43360zyhKqkFVOX, list.get(i));
                i++;
            }
            return iM43366puWeUzyhK;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM43364lCixm = 0;
        while (i < size) {
            iM43364lCixm += m43364lCixm(zzosVarMo43358EcrQTnpuWeUzy, list.get(i));
            i++;
        }
        return zzll.m43301ZsNJMlCixm(iMo43360zyhKqkFVOX << 3) + iM43364lCixm + zzll.m43301ZsNJMlCixm(iM43364lCixm);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m43364lCixm(zzos zzosVar, Object obj) {
        int iMo43262jtfZsNJMlC;
        int iM43301ZsNJMlCixm;
        zzos zzosVar2 = zzos.f46726VOXoBRSAa;
        zzot zzotVar = zzot.INT;
        switch (zzosVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = zzll.f46543EcrQTnpuWeUzy;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = zzll.f46543EcrQTnpuWeUzy;
                return 4;
            case 2:
                return zzll.m43304zyhKqkFVOX(((Long) obj).longValue());
            case 3:
                return zzll.m43304zyhKqkFVOX(((Long) obj).longValue());
            case 4:
                return zzll.m43304zyhKqkFVOX(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = zzll.f46543EcrQTnpuWeUzy;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = zzll.f46543EcrQTnpuWeUzy;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = zzll.f46543EcrQTnpuWeUzy;
                return 1;
            case 8:
                if (!(obj instanceof zzlg)) {
                    return zzll.m43299EcrQTnpuWeUzy((String) obj);
                }
                Logger logger6 = zzll.f46543EcrQTnpuWeUzy;
                iMo43262jtfZsNJMlC = ((zzlg) obj).mo43262jtfZsNJMlC();
                iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC);
                break;
                break;
            case 9:
                return ((zznl) obj).mo43415zyhKqkFVOX();
            case 10:
                if (!(obj instanceof zzmu)) {
                    return zzll.m43302ixm((zznl) obj);
                }
                Logger logger7 = zzll.f46543EcrQTnpuWeUzy;
                iMo43262jtfZsNJMlC = ((zzmu) obj).m43437EcrQTnpuWeUzy();
                iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC);
                break;
                break;
            case 11:
                if (!(obj instanceof zzlg)) {
                    Logger logger8 = zzll.f46543EcrQTnpuWeUzy;
                    iMo43262jtfZsNJMlC = ((byte[]) obj).length;
                    iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC);
                } else {
                    Logger logger9 = zzll.f46543EcrQTnpuWeUzy;
                    iMo43262jtfZsNJMlC = ((zzlg) obj).mo43262jtfZsNJMlC();
                    iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC);
                }
                break;
            case 12:
                return zzll.m43301ZsNJMlCixm(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzmi ? zzll.m43304zyhKqkFVOX(((zzmi) obj).mo43115zyhKqkFVOX()) : zzll.m43304zyhKqkFVOX(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger10 = zzll.f46543EcrQTnpuWeUzy;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger11 = zzll.f46543EcrQTnpuWeUzy;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzll.m43301ZsNJMlCixm((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzll.m43304zyhKqkFVOX((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM43301ZsNJMlCixm + iMo43262jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final int m43365qkFVOXoB(Map.Entry entry) {
        int i;
        int iM43301ZsNJMlCixm;
        int iM43301ZsNJMlCixm2;
        zzlu zzluVar = (zzlu) entry.getKey();
        Object value = entry.getValue();
        if (zzluVar.zzc() != zzot.MESSAGE || zzluVar.mo43361qkFVOXoBRSAaY() || zzluVar.mo43359ixm()) {
            return m43363fZsNJMl(zzluVar, value);
        }
        if (value instanceof zzmu) {
            int iMo43360zyhKqkFVOX = ((zzlu) entry.getKey()).mo43360zyhKqkFVOX();
            int iM43301ZsNJMlCixm3 = zzll.m43301ZsNJMlCixm(8);
            i = iM43301ZsNJMlCixm3 + iM43301ZsNJMlCixm3;
            iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(16) + zzll.m43301ZsNJMlCixm(iMo43360zyhKqkFVOX);
            int iM43301ZsNJMlCixm4 = zzll.m43301ZsNJMlCixm(24);
            int iM43437EcrQTnpuWeUzy = ((zzmu) value).m43437EcrQTnpuWeUzy();
            iM43301ZsNJMlCixm2 = iM43301ZsNJMlCixm4 + zzll.m43301ZsNJMlCixm(iM43437EcrQTnpuWeUzy) + iM43437EcrQTnpuWeUzy;
        } else {
            int iMo43360zyhKqkFVOX2 = ((zzlu) entry.getKey()).mo43360zyhKqkFVOX();
            int iM43301ZsNJMlCixm5 = zzll.m43301ZsNJMlCixm(8);
            i = iM43301ZsNJMlCixm5 + iM43301ZsNJMlCixm5;
            iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(16) + zzll.m43301ZsNJMlCixm(iMo43360zyhKqkFVOX2);
            iM43301ZsNJMlCixm2 = zzll.m43301ZsNJMlCixm(24) + zzll.m43302ixm((zznl) value);
        }
        return i + iM43301ZsNJMlCixm + iM43301ZsNJMlCixm2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m43366puWeUzyhK(zzos zzosVar, int i, Object obj) {
        int iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(i << 3);
        if (zzosVar == zzos.f46728XoBRSAaYbLdHgw) {
            zzmo.m43432RSAaYb((zznl) obj);
            iM43301ZsNJMlCixm += iM43301ZsNJMlCixm;
        }
        return iM43301ZsNJMlCixm + m43364lCixm(zzosVar, obj);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzlv m43367zyhKqkFVOX() {
        return f46556RSAaYb;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m43368YbLdHgwGPDjtfZsN(Map.Entry entry) {
        zzlu zzluVar = (zzlu) entry.getKey();
        if (zzluVar.zzc() != zzot.MESSAGE) {
            return true;
        }
        if (!zzluVar.mo43361qkFVOXoBRSAaY()) {
            return m43362DjtfZs(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!m43362DjtfZs(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final void m43369zyhKq(zzlu zzluVar, Object obj) {
        boolean z;
        zzluVar.mo43358EcrQTnpuWeUzy();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        obj.getClass();
        zzos zzosVar = zzos.f46726VOXoBRSAa;
        zzot zzotVar = zzot.INT;
        switch (r0.m43637RSAaYb()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzlg) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzmi)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zznl) || (obj instanceof zzmu)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzluVar.mo43360zyhKqkFVOX()), zzluVar.mo43358EcrQTnpuWeUzy().m43637RSAaYb(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m43370jtfZsNJMlC(zzll zzllVar, zzos zzosVar, int i, Object obj) {
        if (zzosVar == zzos.f46728XoBRSAaYbLdHgw) {
            zznl zznlVar = (zznl) obj;
            zzmo.m43432RSAaYb(zznlVar);
            zzllVar.mo43278lCixm(i, 3);
            zznlVar.mo43230ixm(zzllVar);
            zzllVar.mo43278lCixm(i, 4);
            return;
        }
        zzllVar.mo43278lCixm(i, zzosVar.m43638oBRSAaY());
        zzot zzotVar = zzot.INT;
        switch (zzosVar.ordinal()) {
            case 0:
                zzllVar.mo43291LdHgwGPDjtfZsNJM(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                zzllVar.mo43280VOXoBRSAa(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                zzllVar.mo43281RSAaY(((Long) obj).longValue());
                break;
            case 3:
                zzllVar.mo43281RSAaY(((Long) obj).longValue());
                break;
            case 4:
                zzllVar.mo43298hKqkFVOX(((Integer) obj).intValue());
                break;
            case 5:
                zzllVar.mo43291LdHgwGPDjtfZsNJM(((Long) obj).longValue());
                break;
            case 6:
                zzllVar.mo43280VOXoBRSAa(((Integer) obj).intValue());
                break;
            case 7:
                zzllVar.mo43293AaYbLdHgwGPDjtfZ(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof zzlg)) {
                    zzllVar.mo43282zyhKqkFVO((String) obj);
                } else {
                    zzllVar.mo43295OXoBRSAaYbL((zzlg) obj);
                }
                break;
            case 9:
                ((zznl) obj).mo43230ixm(zzllVar);
                break;
            case 10:
                zzllVar.mo43284sNJMlCixm((zznl) obj);
                break;
            case 11:
                if (!(obj instanceof zzlg)) {
                    byte[] bArr = (byte[]) obj;
                    zzllVar.mo43285DjtfZsNJMl(bArr, 0, bArr.length);
                } else {
                    zzllVar.mo43295OXoBRSAaYbL((zzlg) obj);
                }
                break;
            case 12:
                zzllVar.mo43289EcrQTnpuWeUz(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof zzmi)) {
                    zzllVar.mo43298hKqkFVOX(((Integer) obj).intValue());
                } else {
                    zzllVar.mo43298hKqkFVOX(((zzmi) obj).mo43115zyhKqkFVOX());
                }
                break;
            case 14:
                zzllVar.mo43280VOXoBRSAa(((Integer) obj).intValue());
                break;
            case 15:
                zzllVar.mo43291LdHgwGPDjtfZsNJM(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                zzllVar.mo43289EcrQTnpuWeUz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                zzllVar.mo43281RSAaY((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzlv zzlvVar = new zzlv();
        zzod zzodVar = this.f46559zyhKqkFVOX;
        int iM43567ixm = zzodVar.m43567ixm();
        for (int i = 0; i < iM43567ixm; i++) {
            Map.Entry entryM43561RSAaYb = zzodVar.m43561RSAaYb(i);
            zzlvVar.m43372RSAaYb((zzlu) ((zzoa) entryM43561RSAaYb).m43558RSAaYb(), entryM43561RSAaYb.getValue());
        }
        for (Map.Entry entry : zzodVar.m43573oBRSAaY()) {
            zzlvVar.m43372RSAaYb((zzlu) entry.getKey(), entry.getValue());
        }
        zzlvVar.f46558ixm = this.f46558ixm;
        return zzlvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzlv) {
            return this.f46559zyhKqkFVOX.equals(((zzlv) obj).f46559zyhKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46559zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m43371EcrQTnpuWeUzy() {
        if (this.f46557EcrQTnpuWeUzy) {
            return;
        }
        zzod zzodVar = this.f46559zyhKqkFVOX;
        int iM43567ixm = zzodVar.m43567ixm();
        for (int i = 0; i < iM43567ixm; i++) {
            Object value = zzodVar.m43561RSAaYb(i).getValue();
            if (value instanceof zzme) {
                ((zzme) value).m43413RSAaYbLdHgwGP();
            }
        }
        Iterator it = zzodVar.m43573oBRSAaY().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzme) {
                ((zzme) value2).m43413RSAaYbLdHgwGP();
            }
        }
        zzodVar.mo43555zyhKqkFVOX();
        this.f46557EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m43372RSAaYb(zzlu zzluVar, Object obj) {
        if (!zzluVar.mo43361qkFVOXoBRSAaY()) {
            m43369zyhKq(zzluVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                m43369zyhKq(zzluVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzmu) {
            this.f46558ixm = true;
        }
        this.f46559zyhKqkFVOX.put(zzluVar, obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Iterator m43373ixm() {
        zzod zzodVar = this.f46559zyhKqkFVOX;
        if (zzodVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f46558ixm ? new zzmt(zzodVar.entrySet().iterator()) : zzodVar.entrySet().iterator();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m43374qkFVOXoBRSAaY() {
        zzod zzodVar = this.f46559zyhKqkFVOX;
        int iM43567ixm = zzodVar.m43567ixm();
        int iM43365qkFVOXoB = 0;
        for (int i = 0; i < iM43567ixm; i++) {
            iM43365qkFVOXoB += m43365qkFVOXoB(zzodVar.m43561RSAaYb(i));
        }
        Iterator it = zzodVar.m43573oBRSAaY().iterator();
        while (it.hasNext()) {
            iM43365qkFVOXoB += m43365qkFVOXoB((Map.Entry) it.next());
        }
        return iM43365qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m43375oBRSAaY() {
        zzod zzodVar = this.f46559zyhKqkFVOX;
        int iM43567ixm = zzodVar.m43567ixm();
        for (int i = 0; i < iM43567ixm; i++) {
            if (!m43368YbLdHgwGPDjtfZsN(zzodVar.m43561RSAaYb(i))) {
                return false;
            }
        }
        Iterator it = zzodVar.m43573oBRSAaY().iterator();
        while (it.hasNext()) {
            if (!m43368YbLdHgwGPDjtfZsN((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public zzlv(boolean z) {
        m43371EcrQTnpuWeUzy();
        m43371EcrQTnpuWeUzy();
    }
}
