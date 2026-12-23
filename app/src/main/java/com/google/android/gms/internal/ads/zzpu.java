package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpu implements zzqd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbd f44327EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzqc f44328RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final HashMap f44329ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbe f44330zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f44331jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f44332qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzbf f44333oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzgub f44326puWeUzyhK = new zzgub() { // from class: com.google.android.gms.internal.ads.zzps
        @Override // com.google.android.gms.internal.ads.zzgub
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo29184zyhKqkFVOX() {
            return zzpu.m40595EcrQTnpuWeU();
        }
    };

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Random f44325lCixm = new Random();

    public zzpu() {
        throw null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static String m40595EcrQTnpuWeU() {
        byte[] bArr = new byte[12];
        f44325lCixm.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void mo40597EcrQTnpuWeUzy(zznn zznnVar) {
        try {
            if (this.f44328RSAaYb == null) {
                throw null;
            }
            zzbf zzbfVar = this.f44333oBRSAaY;
            this.f44333oBRSAaY = zznnVar.f44247EcrQTnpuWeUzy;
            Iterator it = this.f44329ixm.values().iterator();
            while (it.hasNext()) {
                zzpt zzptVar = (zzpt) it.next();
                if (!zzptVar.m40590zyhKqkFVOX(zzbfVar, this.f44333oBRSAaY) || zzptVar.m40585RSAaYb(zznnVar)) {
                    it.remove();
                    if (zzptVar.m40594oBRSAaY().equals(this.f44331jtfZsNJMlC)) {
                        m40603qkFVOXoB(zzptVar);
                    }
                    if (zzptVar.m40587lCixm()) {
                        this.f44328RSAaYb.mo40618lCixm(zznnVar, zzptVar.m40594oBRSAaY(), false);
                    }
                }
            }
            m40598DjtfZs(zznnVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m40598DjtfZs(zznn zznnVar) {
        if (zznnVar.f44247EcrQTnpuWeUzy.m30953qkFVOXoBRSAaY()) {
            String str = this.f44331jtfZsNJMlC;
            if (str != null) {
                zzpt zzptVar = (zzpt) this.f44329ixm.get(str);
                zzptVar.getClass();
                m40603qkFVOXoB(zzptVar);
                return;
            }
            return;
        }
        zzpt zzptVar2 = (zzpt) this.f44329ixm.get(this.f44331jtfZsNJMlC);
        int i = zznnVar.f44251ixm;
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        this.f44331jtfZsNJMlC = m40602RSAaYbLdHgwGP(i, zzxkVar).m40594oBRSAaY();
        mo40608jtfZsNJMlC(zznnVar);
        if (zzxkVar == null || !zzxkVar.m41252EcrQTnpuWeUzy()) {
            return;
        }
        if (zzptVar2 != null) {
            if (zzptVar2.m40593qkFVOXoBRSAaY() == zzxkVar.f45071RSAaYb && zzptVar2.m40589puWeUzyhK() != null) {
                zzxk zzxkVarM40589puWeUzyhK = zzptVar2.m40589puWeUzyhK();
                if (zzxkVarM40589puWeUzyhK.f45070EcrQTnpuWeUzy == zzxkVar.f45070EcrQTnpuWeUzy) {
                    zzxk zzxkVarM40589puWeUzyhK2 = zzptVar2.m40589puWeUzyhK();
                    if (zzxkVarM40589puWeUzyhK2.f45072ixm == zzxkVar.f45072ixm) {
                        return;
                    }
                }
            }
        }
        m40602RSAaYbLdHgwGP(i, new zzxk(zzxkVar.f45073zyhKqkFVOX, zzxkVar.f45071RSAaYb));
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized String mo40599RSAaYb() {
        return this.f44331jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zzbe m40600fZsNJMl() {
        return this.f44330zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzpt m40602RSAaYbLdHgwGP(int i, zzxk zzxkVar) {
        HashMap map = this.f44329ixm;
        long j = Long.MAX_VALUE;
        zzpt zzptVar = null;
        for (zzpt zzptVar2 : map.values()) {
            zzptVar2.m40588ixm(i, zzxkVar);
            if (zzptVar2.m40583EcrQTnpuWeUzy(i, zzxkVar)) {
                long jM40593qkFVOXoBRSAaY = zzptVar2.m40593qkFVOXoBRSAaY();
                if (jM40593qkFVOXoBRSAaY == -1 || jM40593qkFVOXoBRSAaY < j) {
                    zzptVar = zzptVar2;
                    j = jM40593qkFVOXoBRSAaY;
                } else if (jM40593qkFVOXoBRSAaY == j) {
                    String str = zzfl.f39469zyhKqkFVOX;
                    if (zzptVar.m40589puWeUzyhK() != null && zzptVar2.m40589puWeUzyhK() != null) {
                        zzptVar = zzptVar2;
                    }
                }
            }
        }
        if (zzptVar != null) {
            return zzptVar;
        }
        String strM40595EcrQTnpuWeU = m40595EcrQTnpuWeU();
        zzpt zzptVar3 = new zzpt(this, strM40595EcrQTnpuWeU, i, zzxkVar);
        map.put(strM40595EcrQTnpuWeU, zzptVar3);
        return zzptVar3;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m40603qkFVOXoB(zzpt zzptVar) {
        if (zzptVar.m40593qkFVOXoBRSAaY() != -1 && zzptVar.m40587lCixm()) {
            this.f44332qkFVOXoBRSAaY = zzptVar.m40593qkFVOXoBRSAaY();
        }
        this.f44331jtfZsNJMlC = null;
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo40604ixm(zzqc zzqcVar) {
        this.f44328RSAaYb = zzqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void mo40605zyhKqkFVOX(zznn zznnVar, int i) {
        try {
            if (this.f44328RSAaYb == null) {
                throw null;
            }
            Iterator it = this.f44329ixm.values().iterator();
            while (it.hasNext()) {
                zzpt zzptVar = (zzpt) it.next();
                if (zzptVar.m40585RSAaYb(zznnVar)) {
                    it.remove();
                    boolean zEquals = zzptVar.m40594oBRSAaY().equals(this.f44331jtfZsNJMlC);
                    if (zEquals) {
                        m40603qkFVOXoB(zzptVar);
                    }
                    if (zzptVar.m40587lCixm()) {
                        boolean z = false;
                        if (i == 0 && zEquals && zzptVar.m40591YbLdHgwGPDjtfZsN()) {
                            z = true;
                        }
                        this.f44328RSAaYb.mo40618lCixm(zznnVar, zzptVar.m40594oBRSAaY(), z);
                    }
                }
            }
            m40598DjtfZs(zznnVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ zzbd m40606YbLdHgwGPDjtfZsN() {
        return this.f44327EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final long m40601lCixm() {
        zzpt zzptVar = (zzpt) this.f44329ixm.get(this.f44331jtfZsNJMlC);
        return (zzptVar == null || zzptVar.m40593qkFVOXoBRSAaY() == -1) ? this.f44332qkFVOXoBRSAaY + 1 : zzptVar.m40593qkFVOXoBRSAaY();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004d A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void mo40608jtfZsNJMlC(zznn zznnVar) {
        int i;
        zzpt zzptVarM40602RSAaYbLdHgwGP;
        Object obj;
        int i2;
        zzpt zzptVarM40602RSAaYbLdHgwGP2;
        try {
            if (this.f44328RSAaYb == null) {
                throw null;
            }
            zzbf zzbfVar = zznnVar.f44247EcrQTnpuWeUzy;
            if (!zzbfVar.m30953qkFVOXoBRSAaY()) {
                zzxk zzxkVar = zznnVar.f44248RSAaYb;
                if (zzxkVar != null) {
                    long j = zzxkVar.f45071RSAaYb;
                    if (j == -1 || j >= m40601lCixm()) {
                        zzpt zzptVar = (zzpt) this.f44329ixm.get(this.f44331jtfZsNJMlC);
                        if (zzptVar == null || zzptVar.m40593qkFVOXoBRSAaY() != -1 || zzptVar.m40592jtfZsNJMlC() == zznnVar.f44251ixm) {
                            i = zznnVar.f44251ixm;
                            zzptVarM40602RSAaYbLdHgwGP = m40602RSAaYbLdHgwGP(i, zzxkVar);
                            if (this.f44331jtfZsNJMlC == null) {
                                this.f44331jtfZsNJMlC = zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY();
                            }
                            if (zzxkVar != null && zzxkVar.m41252EcrQTnpuWeUzy()) {
                                obj = zzxkVar.f45073zyhKqkFVOX;
                                long j2 = zzxkVar.f45071RSAaYb;
                                i2 = zzxkVar.f45070EcrQTnpuWeUzy;
                                zzptVarM40602RSAaYbLdHgwGP2 = m40602RSAaYbLdHgwGP(i, new zzxk(obj, j2, i2));
                                if (!zzptVarM40602RSAaYbLdHgwGP2.m40587lCixm()) {
                                    zzptVarM40602RSAaYbLdHgwGP2.m40586fZsNJMl(true);
                                    zzbd zzbdVar = this.f44327EcrQTnpuWeUzy;
                                    zzbfVar.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
                                    zzbdVar.m30810ixm(i2);
                                    Math.max(0L, zzfl.m35696sNJMlCixm(0L) + zzfl.m35696sNJMlCixm(0L));
                                }
                            }
                            if (!zzptVarM40602RSAaYbLdHgwGP.m40587lCixm()) {
                                zzptVarM40602RSAaYbLdHgwGP.m40586fZsNJMl(true);
                            }
                            if (zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY().equals(this.f44331jtfZsNJMlC) && !zzptVarM40602RSAaYbLdHgwGP.m40591YbLdHgwGPDjtfZsN()) {
                                zzptVarM40602RSAaYbLdHgwGP.m40584DjtfZs(true);
                                this.f44328RSAaYb.mo40616RSAaYb(zznnVar, zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY());
                            }
                        }
                    }
                } else {
                    i = zznnVar.f44251ixm;
                    zzptVarM40602RSAaYbLdHgwGP = m40602RSAaYbLdHgwGP(i, zzxkVar);
                    if (this.f44331jtfZsNJMlC == null) {
                        this.f44331jtfZsNJMlC = zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY();
                    }
                    if (zzxkVar != null) {
                        obj = zzxkVar.f45073zyhKqkFVOX;
                        long j3 = zzxkVar.f45071RSAaYb;
                        i2 = zzxkVar.f45070EcrQTnpuWeUzy;
                        zzptVarM40602RSAaYbLdHgwGP2 = m40602RSAaYbLdHgwGP(i, new zzxk(obj, j3, i2));
                        if (!zzptVarM40602RSAaYbLdHgwGP2.m40587lCixm()) {
                            zzptVarM40602RSAaYbLdHgwGP2.m40586fZsNJMl(true);
                            zzbd zzbdVar2 = this.f44327EcrQTnpuWeUzy;
                            zzbfVar.mo30948RSAaYbLdHgwGP(obj, zzbdVar2);
                            zzbdVar2.m30810ixm(i2);
                            Math.max(0L, zzfl.m35696sNJMlCixm(0L) + zzfl.m35696sNJMlCixm(0L));
                        }
                    }
                    if (!zzptVarM40602RSAaYbLdHgwGP.m40587lCixm()) {
                        zzptVarM40602RSAaYbLdHgwGP.m40586fZsNJMl(true);
                    }
                    if (zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY().equals(this.f44331jtfZsNJMlC)) {
                        zzptVarM40602RSAaYbLdHgwGP.m40584DjtfZs(true);
                        this.f44328RSAaYb.mo40616RSAaYb(zznnVar, zzptVarM40602RSAaYbLdHgwGP.m40594oBRSAaY());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized String mo40609qkFVOXoBRSAaY(zzbf zzbfVar, zzxk zzxkVar) {
        return m40602RSAaYbLdHgwGP(zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar.f45073zyhKqkFVOX, this.f44327EcrQTnpuWeUzy).f29110ixm, zzxkVar).m40594oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzqd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void mo40610oBRSAaY(zznn zznnVar) {
        zzqc zzqcVar;
        try {
            String str = this.f44331jtfZsNJMlC;
            if (str != null) {
                zzpt zzptVar = (zzpt) this.f44329ixm.get(str);
                if (zzptVar == null) {
                    throw null;
                }
                m40603qkFVOXoB(zzptVar);
            }
            Iterator it = this.f44329ixm.values().iterator();
            while (it.hasNext()) {
                zzpt zzptVar2 = (zzpt) it.next();
                it.remove();
                if (zzptVar2.m40587lCixm() && (zzqcVar = this.f44328RSAaYb) != null) {
                    zzqcVar.mo40618lCixm(zznnVar, zzptVar2.m40594oBRSAaY(), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public zzpu(zzgub zzgubVar) {
        this.f44330zyhKqkFVOX = new zzbe();
        this.f44327EcrQTnpuWeUzy = new zzbd();
        this.f44329ixm = new HashMap();
        this.f44333oBRSAaY = zzbf.f29203zyhKqkFVOX;
        this.f44332qkFVOXoBRSAaY = -1L;
    }
}
