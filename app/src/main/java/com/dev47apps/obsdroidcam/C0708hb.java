package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0708hb extends AbstractC1745zyhKqkFVO implements RandomAccess {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final zyhKqkFVOX f19117VOXoBRSAa = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int[] f19118EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C0100[] f19119hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.hb$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m20418EcrQTnpuWeUzy(zyhKqkFVOX zyhkqkfvox, long j, oBRSAaYbLdH obrsaaybldh, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j = 0;
            }
            zyhkqkfvox.m20421zyhKqkFVOX(j, obrsaaybldh, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final C0708hb m20419RSAaYb(C0100... c0100Arr) {
            N.m18278jtfZsNJMlC(c0100Arr, "byteStrings");
            AbstractC2384x95afd76d abstractC2384x95afd76d = null;
            int i = 0;
            if (c0100Arr.length == 0) {
                return new C0708hb(new C0100[0], new int[]{0, -1}, abstractC2384x95afd76d);
            }
            List listM23634Cixm = AbstractC1803YbLdHgwGPDjtf.m23634Cixm(c0100Arr);
            AbstractC1738EcrQTnpuWeUzy.m23275xm(listM23634Cixm);
            ArrayList arrayList = new ArrayList(c0100Arr.length);
            for (C0100 c0100 : c0100Arr) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listM24805RSAaYbLdHgwGP = AbstractC2104HgwGPDjtfZsNJMl.m24805RSAaYbLdHgwGP(Arrays.copyOf(numArr, numArr.length));
            int length = c0100Arr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                listM24805RSAaYbLdHgwGP.set(AbstractC2104HgwGPDjtfZsNJMl.m24803lCixm(listM23634Cixm, c0100Arr[i2], 0, 0, 6, null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((C0100) listM23634Cixm.get(0)).m25763EcrQTnpuWeUz() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i4 = 0;
            while (i4 < listM23634Cixm.size()) {
                C0100 c0101 = (C0100) listM23634Cixm.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < listM23634Cixm.size()) {
                    C0100 c0102 = (C0100) listM23634Cixm.get(i6);
                    if (!c0102.m25759VOXoBRSAa(c0101)) {
                        break;
                    }
                    if (c0102.m25763EcrQTnpuWeUz() == c0101.m25763EcrQTnpuWeUz()) {
                        throw new IllegalArgumentException(("duplicate option: " + c0102).toString());
                    }
                    if (((Number) listM24805RSAaYbLdHgwGP.get(i6)).intValue() > ((Number) listM24805RSAaYbLdHgwGP.get(i4)).intValue()) {
                        listM23634Cixm.remove(i6);
                        listM24805RSAaYbLdHgwGP.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
            m20418EcrQTnpuWeUzy(this, 0L, obrsaaybldh, 0, listM23634Cixm, 0, 0, listM24805RSAaYbLdHgwGP, 53, null);
            int[] iArr = new int[(int) m20420ixm(obrsaaybldh)];
            while (!obrsaaybldh.exhausted()) {
                iArr[i] = obrsaaybldh.readInt();
                i++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(c0100Arr, c0100Arr.length);
            N.m18281oBRSAaY(objArrCopyOf, "copyOf(...)");
            return new C0708hb((C0100[]) objArrCopyOf, iArr, abstractC2384x95afd76d);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long m20420ixm(oBRSAaYbLdH obrsaaybldh) {
            return obrsaaybldh.size() / ((long) 4);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m20421zyhKqkFVOX(long j, oBRSAaYbLdH obrsaaybldh, int i, List list, int i2, int i3, List list2) {
            int i4;
            int i5;
            int i6;
            long j2;
            int i7 = i;
            if (i2 >= i3) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i8 = i2; i8 < i3; i8++) {
                if (((C0100) list.get(i8)).m25763EcrQTnpuWeUz() < i7) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C0100 c0100 = (C0100) list.get(i2);
            C0100 c0101 = (C0100) list.get(i3 - 1);
            if (i7 == c0100.m25763EcrQTnpuWeUz()) {
                int iIntValue = ((Number) list2.get(i2)).intValue();
                int i9 = i2 + 1;
                C0100 c0102 = (C0100) list.get(i9);
                i4 = i9;
                i5 = iIntValue;
                c0100 = c0102;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (c0100.m25757fZsNJMl(i7) == c0101.m25757fZsNJMl(i7)) {
                int iMin = Math.min(c0100.m25763EcrQTnpuWeUz(), c0101.m25763EcrQTnpuWeUz());
                int i10 = 0;
                for (int i11 = i7; i11 < iMin && c0100.m25757fZsNJMl(i11) == c0101.m25757fZsNJMl(i11); i11++) {
                    i10++;
                }
                long jM20420ixm = j + m20420ixm(obrsaaybldh) + ((long) 2) + ((long) i10) + 1;
                obrsaaybldh.writeInt(-i10);
                obrsaaybldh.writeInt(i5);
                int i12 = i7 + i10;
                while (i7 < i12) {
                    obrsaaybldh.writeInt(c0100.m25757fZsNJMl(i7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i12 != ((C0100) list.get(i4)).m25763EcrQTnpuWeUz()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    obrsaaybldh.writeInt(((Number) list2.get(i4)).intValue());
                    return;
                } else {
                    oBRSAaYbLdH obrsaaybldh2 = new oBRSAaYbLdH();
                    obrsaaybldh.writeInt(((int) (m20420ixm(obrsaaybldh2) + jM20420ixm)) * (-1));
                    m20421zyhKqkFVOX(jM20420ixm, obrsaaybldh2, i12, list, i4, i3, list2);
                    obrsaaybldh.mo18305hKqkFVOXoB(obrsaaybldh2);
                    return;
                }
            }
            int i13 = 1;
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (((C0100) list.get(i14 - 1)).m25757fZsNJMl(i7) != ((C0100) list.get(i14)).m25757fZsNJMl(i7)) {
                    i13++;
                }
            }
            long jM20420ixm2 = j + m20420ixm(obrsaaybldh) + ((long) 2) + ((long) (i13 * 2));
            obrsaaybldh.writeInt(i13);
            obrsaaybldh.writeInt(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                byte bM25757fZsNJMl = ((C0100) list.get(i15)).m25757fZsNJMl(i7);
                if (i15 == i4 || bM25757fZsNJMl != ((C0100) list.get(i15 - 1)).m25757fZsNJMl(i7)) {
                    obrsaaybldh.writeInt(bM25757fZsNJMl & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
            }
            oBRSAaYbLdH obrsaaybldh3 = new oBRSAaYbLdH();
            while (i4 < i3) {
                byte bM25757fZsNJMl2 = ((C0100) list.get(i4)).m25757fZsNJMl(i7);
                int i16 = i4 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bM25757fZsNJMl2 != ((C0100) list.get(i17)).m25757fZsNJMl(i7)) {
                            i6 = i17;
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == i6 && i7 + 1 == ((C0100) list.get(i4)).m25763EcrQTnpuWeUz()) {
                    obrsaaybldh.writeInt(((Number) list2.get(i4)).intValue());
                    j2 = jM20420ixm2;
                } else {
                    obrsaaybldh.writeInt(((int) (m20420ixm(obrsaaybldh3) + jM20420ixm2)) * (-1));
                    j2 = jM20420ixm2;
                    m20421zyhKqkFVOX(j2, obrsaaybldh3, i7 + 1, list, i4, i6, list2);
                }
                jM20420ixm2 = j2;
                i4 = i6;
            }
            obrsaaybldh.mo18305hKqkFVOXoB(obrsaaybldh3);
        }

        public zyhKqkFVOX() {
        }
    }

    public /* synthetic */ C0708hb(C0100[] c0100Arr, int[] iArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(c0100Arr, iArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1612fZsNJMl, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0100) {
            return m20416jtfZsNJMlC((C0100) obj);
        }
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1612fZsNJMl
    public int getSize() {
        return this.f19119hKqkFVOX.length;
    }

    public final int[] getTrie$okio() {
        return this.f19118EcrQTnpuWeUz;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0100) {
            return m20415zyhKq((C0100) obj);
        }
        return -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0100) {
            return m20413RSAaYbLdHgwGP((C0100) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public /* bridge */ int m20413RSAaYbLdHgwGP(C0100 c0100) {
        return super.lastIndexOf(c0100);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final C0100[] m20414qkFVOXoB() {
        return this.f19119hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public /* bridge */ int m20415zyhKq(C0100 c0100) {
        return super.indexOf(c0100);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public /* bridge */ boolean m20416jtfZsNJMlC(C0100 c0100) {
        return super.contains(c0100);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0100 get(int i) {
        return this.f19119hKqkFVOX[i];
    }

    public C0708hb(C0100[] c0100Arr, int[] iArr) {
        this.f19119hKqkFVOX = c0100Arr;
        this.f19118EcrQTnpuWeUz = iArr;
    }
}
