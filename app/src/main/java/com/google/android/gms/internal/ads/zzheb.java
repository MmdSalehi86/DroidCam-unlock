package com.google.android.gms.internal.ads;

import androidx.fragment.app.zb.TmKfQlOa;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzheb implements zzhec {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42139EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzheb f42140ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f42141zyhKqkFVOX;

    public zzheb(List list, Map map, zzheb zzhebVar) {
        this.f42141zyhKqkFVOX = list;
        this.f42139EcrQTnpuWeUzy = map;
        this.f42140ixm = zzhebVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzheb m37904EcrQTnpuWeUzy(zzhsz zzhszVar) throws GeneralSecurityException {
        if (zzhszVar == null || zzhszVar.m38712Cixm() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new zzheb(m37906fZsNJMl(zzhszVar), new HashMap());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static zzhnm m37905DjtfZs(zzhsy zzhsyVar) {
        return zzhnm.m38301zyhKqkFVOX(zzhsyVar.m38704zyhK().m38669SAaYbLdH(), zzhsyVar.m38704zyhK().m38670zyhK(), zzhsyVar.m38704zyhK().m38668Cixm(), zzhsyVar.m38697RSAaYbLdHg(), zzhsyVar.m38697RSAaYbLdHg() == zzhtm.RAW ? null : Integer.valueOf(zzhsyVar.m38701Cixm()));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static List m37906fZsNJMl(zzhsz zzhszVar) throws GeneralSecurityException {
        zzhdq zzhlzVar;
        boolean z;
        ArrayList arrayList = new ArrayList(zzhszVar.m38712Cixm());
        for (zzhsy zzhsyVar : zzhszVar.m38714zyhK()) {
            int iM38701Cixm = zzhsyVar.m38701Cixm();
            try {
                zzhnm zzhnmVarM37905DjtfZs = m37905DjtfZs(zzhsyVar);
                zzhmr zzhmrVarM38263zyhKqkFVOX = zzhmr.m38263zyhKqkFVOX();
                zzhel zzhelVarM37923zyhKqkFVOX = zzhel.m37923zyhKqkFVOX();
                zzhlzVar = !zzhmrVarM38263zyhKqkFVOX.m38271jtfZsNJMlC(zzhnmVarM37905DjtfZs) ? new zzhlz(zzhnmVarM37905DjtfZs, zzhelVarM37923zyhKqkFVOX) : zzhmrVarM38263zyhKqkFVOX.m38272qkFVOXoBRSAaY(zzhnmVarM37905DjtfZs, zzhelVarM37923zyhKqkFVOX);
                z = false;
            } catch (GeneralSecurityException e) {
                if (zzhkp.f42498zyhKqkFVOX.mo38155zyhKqkFVOX()) {
                    throw e;
                }
                zzhlzVar = new zzhlz(m37905DjtfZs(zzhsyVar), zzhel.m37923zyhKqkFVOX());
                z = true;
            }
            if (zzhkp.f42498zyhKqkFVOX.mo38155zyhKqkFVOX() && !m37908qkFVOXoB(zzhsyVar.m38700x30d4d93a())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            boolean z2 = true;
            int iM38700x30d4d93a = zzhsyVar.m38700x30d4d93a();
            if (iM38701Cixm != zzhszVar.m38713SAaYbLdH()) {
                z2 = false;
            }
            arrayList.add(new zzhdz(zzhlzVar, iM38700x30d4d93a, iM38701Cixm, z2, z, zzhdz.f42129puWeUzyhK, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static /* synthetic */ zzheb m37907lCixm(final zzheb zzhebVar) {
        final zzhmc zzhmcVar = (zzhmc) zzhebVar.mo37913zyhKqkFVOX(zzhmc.class);
        if (zzhmcVar == null) {
            return zzhebVar;
        }
        zzhdx zzhdxVar = new zzhdx() { // from class: com.google.android.gms.internal.ads.zzhea
            @Override // com.google.android.gms.internal.ads.zzhdx
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo37890zyhKqkFVOX(zzhdz zzhdzVar) {
                zzhmm.m38252zyhKqkFVOX().m38253EcrQTnpuWeUzy().mo38244zyhKqkFVOX(this.f42138zyhKqkFVOX, zzhmcVar, "keyset_handle", "get_key");
            }
        };
        List<zzhdz> list = zzhebVar.f42141zyhKqkFVOX;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzhdz zzhdzVar : list) {
            arrayList.add(new zzhdz(zzhdzVar.m37899jtfZsNJMlC(), zzhdzVar.m37894fZsNJMl(), zzhdzVar.m37900qkFVOXoBRSAaY(), zzhdzVar.m37897puWeUzyhK(), zzhdzVar.m37895lCixm(), zzhdxVar, null));
        }
        return new zzheb(arrayList, zzhebVar.f42139EcrQTnpuWeUzy, zzhebVar);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m37908qkFVOXoB(int i) {
        int i2 = i - 2;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzheb m37909jtfZsNJMlC(zzheh zzhehVar) {
        zzhdw zzhdwVar = new zzhdw();
        zzhdu zzhduVar = new zzhdu(zzhehVar, null);
        zzhduVar.m37875EcrQTnpuWeUzy();
        zzhduVar.m37880zyhKqkFVOX();
        zzhdwVar.m37889zyhKqkFVOX(zzhduVar);
        return zzhdwVar.m37886EcrQTnpuWeUzy();
    }

    public final String toString() {
        zzhsz zzhszVarM37911ixm = m37911ixm();
        int i = zzheo.f42144zyhKqkFVOX;
        zzhta zzhtaVarM38731SAaYbLdH = zzhtd.m38731SAaYbLdH();
        zzhtaVarM38731SAaYbLdH.m38719Cixm(zzhszVarM37911ixm.m38713SAaYbLdH());
        for (zzhsy zzhsyVar : zzhszVarM37911ixm.m38714zyhK()) {
            zzhtb zzhtbVarM38725SAaYbLdH = zzhtc.m38725SAaYbLdH();
            zzhtbVarM38725SAaYbLdH.m38722Cixm(zzhsyVar.m38704zyhK().m38669SAaYbLdH());
            zzhtbVarM38725SAaYbLdH.m38723YbLdHgw(zzhsyVar.m38700x30d4d93a());
            zzhtbVarM38725SAaYbLdH.m38721eUzyhK(zzhsyVar.m38697RSAaYbLdHg());
            zzhtbVarM38725SAaYbLdH.m38720XoBRSAaYbLdHgw(zzhsyVar.m38701Cixm());
            zzhtaVarM38731SAaYbLdH.m38718XoBRSAaYbLdHgw((zzhtc) zzhtbVarM38725SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
        }
        return ((zzhtd) zzhtaVarM38731SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhdz m37910RSAaYb() {
        for (zzhdz zzhdzVar : this.f42141zyhKqkFVOX) {
            if (zzhdzVar != null && zzhdzVar.m37893RSAaYb()) {
                if (zzhdzVar.m37892EcrQTnpuWeUzy() == zzhds.f42115EcrQTnpuWeUzy) {
                    return zzhdzVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhsz m37911ixm() {
        try {
            zzhsw zzhswVarM38706EcrQTnpuW = zzhsz.m38706EcrQTnpuW();
            for (zzhdz zzhdzVar : this.f42141zyhKqkFVOX) {
                zzhdq zzhdqVarM37898zyhKqkFVOX = zzhdzVar.m37898zyhKqkFVOX();
                int iM37894fZsNJMl = zzhdzVar.m37894fZsNJMl();
                int iM37896ixm = zzhdzVar.m37896ixm();
                zzhnm zzhnmVar = (zzhnm) zzhmr.m38263zyhKqkFVOX().m38269puWeUzyhK(zzhdqVarM37898zyhKqkFVOX, zzhnm.class, zzhel.m37923zyhKqkFVOX());
                Integer numMo37868EcrQTnpuWeUzy = zzhdqVarM37898zyhKqkFVOX.mo37868EcrQTnpuWeUzy();
                if (numMo37868EcrQTnpuWeUzy != null && numMo37868EcrQTnpuWeUzy.intValue() != iM37896ixm) {
                    throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                }
                zzhsx zzhsxVarM38695kFVOXoBRSAaY = zzhsy.m38695kFVOXoBRSAaY();
                zzhso zzhsoVarM38663RSAaYbLdHg = zzhsq.m38663RSAaYbLdHg();
                zzhsoVarM38663RSAaYbLdHg.m38662Cixm(zzhnmVar.m38306qkFVOXoBRSAaY());
                zzhsoVarM38663RSAaYbLdHg.m38660XoBRSAaYbLdHgw(zzhnmVar.m38302EcrQTnpuWeUzy());
                zzhsoVarM38663RSAaYbLdHg.m38661eUzyhK(zzhnmVar.m38304ixm());
                zzhsxVarM38695kFVOXoBRSAaY.m38691XoBRSAaYbLdHgw(zzhsoVarM38663RSAaYbLdHg);
                zzhsxVarM38695kFVOXoBRSAaY.m38690OXoBRS(iM37894fZsNJMl);
                zzhsxVarM38695kFVOXoBRSAaY.m38692eUzyhK(iM37896ixm);
                zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhnmVar.m38307oBRSAaY());
                zzhswVarM38706EcrQTnpuW.m38688XoBRSAaYbLdHgw((zzhsy) zzhsxVarM38695kFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM());
                if (zzhdzVar.m37893RSAaYb()) {
                    zzhswVarM38706EcrQTnpuW.m38689Cixm(zzhdzVar.m37896ixm());
                }
            }
            return (zzhsz) zzhswVarM38706EcrQTnpuW.m39587LdHgwGPDjtfZsNJM();
        } catch (GeneralSecurityException e) {
            throw new zzhny(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhec
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhdj mo37913zyhKqkFVOX(Class cls) {
        return (zzhdj) this.f42139EcrQTnpuWeUzy.get(cls);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzheb m37914YbLdHgwGPDjtfZsN() {
        zzheb zzhebVar = this.f42140ixm;
        return zzhebVar == null ? this : zzhebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhec
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int mo37915qkFVOXoBRSAaY() {
        return this.f42141zyhKqkFVOX.size();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhdz m37916oBRSAaY(int i) {
        if (i < 0 || i >= mo37915qkFVOXoBRSAaY()) {
            int iMo37915qkFVOXoBRSAaY = mo37915qkFVOXoBRSAaY();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34 + String.valueOf(iMo37915qkFVOXoBRSAaY).length());
            sb.append("Invalid index ");
            sb.append(i);
            sb.append(" for keyset of size ");
            sb.append(iMo37915qkFVOXoBRSAaY);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        List list = this.f42141zyhKqkFVOX;
        zzhdz zzhdzVar = (zzhdz) list.get(i);
        if (!m37908qkFVOXoB(zzhdzVar.m37894fZsNJMl())) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 42);
            sb2.append("Keyset-Entry at position ");
            sb2.append(i);
            sb2.append(" has wrong status");
            throw new IllegalStateException(sb2.toString());
        }
        if (!zzhdzVar.m37895lCixm()) {
            return (zzhdz) list.get(i);
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 48);
        sb3.append("Keyset-Entry at position ");
        sb3.append(i);
        sb3.append(" didn't parse correctly");
        throw new IllegalStateException(sb3.toString());
    }

    public /* synthetic */ zzheb(List list, Map map, byte[] bArr) {
        this(list, map);
    }

    public zzheb(List list, Map map) throws GeneralSecurityException {
        this.f42141zyhKqkFVOX = list;
        this.f42139EcrQTnpuWeUzy = map;
        if (zzhkp.f42498zyhKqkFVOX.mo38155zyhKqkFVOX()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            boolean zM37893RSAaYb = false;
            while (it.hasNext()) {
                zzhdz zzhdzVar = (zzhdz) it.next();
                if (!hashSet.contains(Integer.valueOf(zzhdzVar.m37896ixm()))) {
                    hashSet.add(Integer.valueOf(zzhdzVar.m37896ixm()));
                    zM37893RSAaYb |= zzhdzVar.m37893RSAaYb();
                } else {
                    int iM37896ixm = zzhdzVar.m37896ixm();
                    StringBuilder sb = new StringBuilder(String.valueOf(iM37896ixm).length() + 121);
                    sb.append("KeyID ");
                    sb.append(iM37896ixm);
                    sb.append(" is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                    throw new GeneralSecurityException(sb.toString());
                }
            }
            if (!zM37893RSAaYb) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
        this.f42140ixm = null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Object m37912puWeUzyhK(zzhdn zzhdnVar, Class cls) throws GeneralSecurityException {
        boolean z;
        zzhsz zzhszVarM37911ixm = m37914YbLdHgwGPDjtfZsN().m37911ixm();
        int i = zzheo.f42144zyhKqkFVOX;
        int iM38713SAaYbLdH = zzhszVarM37911ixm.m38713SAaYbLdH();
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = true;
        for (zzhsy zzhsyVar : zzhszVarM37911ixm.m38714zyhK()) {
            if (zzhsyVar.m38700x30d4d93a() == 3) {
                if (zzhsyVar.m38703SAaYbLdH()) {
                    if (zzhsyVar.m38697RSAaYbLdHg() != zzhtm.UNKNOWN_PREFIX) {
                        if (zzhsyVar.m38700x30d4d93a() != 2) {
                            if (zzhsyVar.m38701Cixm() == iM38713SAaYbLdH) {
                                if (!z2) {
                                    z2 = true;
                                } else {
                                    throw new GeneralSecurityException("keyset contains multiple primary keys");
                                }
                            }
                            if (zzhsyVar.m38704zyhK().m38668Cixm() != zzhsp.ASYMMETRIC_PUBLIC) {
                                z = false;
                            } else {
                                z = true;
                            }
                            z3 &= z;
                            i2++;
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzhsyVar.m38701Cixm())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzhsyVar.m38701Cixm())));
                    }
                } else {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzhsyVar.m38701Cixm())));
                }
            }
        }
        if (i2 != 0) {
            if (!z2 && !z3) {
                throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
            }
            for (int i3 = 0; i3 < mo37915qkFVOXoBRSAaY(); i3++) {
                List list = this.f42141zyhKqkFVOX;
                if (((zzhdz) list.get(i3)).m37895lCixm() || !m37908qkFVOXoB(((zzhdz) list.get(i3)).m37894fZsNJMl())) {
                    String strM38669SAaYbLdH = zzhszVarM37911ixm.m38710RSAaYbLdHg(i3).m38704zyhK().m38669SAaYbLdH();
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 44 + String.valueOf(strM38669SAaYbLdH).length() + 32);
                    sb.append("Key parsing of key with index ");
                    sb.append(i3);
                    sb.append(" and type_url ");
                    sb.append(strM38669SAaYbLdH);
                    sb.append(TmKfQlOa.IxZ);
                    throw new GeneralSecurityException(sb.toString());
                }
            }
            return zzhdnVar.mo37864zyhKqkFVOX(m37914YbLdHgwGPDjtfZsN(), cls);
        }
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }
}
