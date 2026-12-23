package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzidk implements zzihi {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzidj f43374zyhKqkFVOX;

    public zzidk(zzidj zzidjVar) {
        zzidjVar.getClass();
        this.f43374zyhKqkFVOX = zzidjVar;
        zzidjVar.f43373zyhKqkFVOX = this;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static zzidk m39496YbLdHgwGPDjtfZsN(zzidj zzidjVar) {
        Object obj = zzidjVar.f43373zyhKqkFVOX;
        return obj != null ? (zzidk) obj : new zzidk(zzidjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo39497EcrQTnpuWeUzy(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzifd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39462VOXoBRSAa(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzifd zzifdVar = (zzifd) list;
        if (!z) {
            while (i2 < zzifdVar.size()) {
                this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, zzifdVar.m39670x6428a58a(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzifdVar.size(); i6++) {
            zzifdVar.m39670x6428a58a(i6);
            i5 += 8;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zzifdVar.size()) {
            zzidjVar2.mo39462VOXoBRSAa(zzifdVar.m39670x6428a58a(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo39498DjtfZs(int i) {
        this.f43374zyhKqkFVOX.mo39472puWeUzyhK(i, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void mo39499lCixm(int i, Object obj) {
        if (obj instanceof zzida) {
            this.f43374zyhKqkFVOX.mo39470ixm(i, (zzida) obj);
        } else {
            this.f43374zyhKqkFVOX.mo39467DjtfZsNJMl(i, (zzifp) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo39500RSAaYb(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzidl)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39462VOXoBRSAa(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzidl zzidlVar = (zzidl) list;
        if (!z) {
            while (i2 < zzidlVar.size()) {
                this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, Double.doubleToRawLongBits(zzidlVar.m39540jtfZsNJMlC(i2)));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzidlVar.size(); i6++) {
            zzidlVar.m39540jtfZsNJMlC(i6);
            i5 += 8;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zzidlVar.size()) {
            zzidjVar2.mo39462VOXoBRSAa(Double.doubleToRawLongBits(zzidlVar.m39540jtfZsNJMlC(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo39501fZsNJMl(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzifd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39462VOXoBRSAa(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzifd zzifdVar = (zzifd) list;
        if (!z) {
            while (i2 < zzifdVar.size()) {
                this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, zzifdVar.m39670x6428a58a(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzifdVar.size(); i6++) {
            zzifdVar.m39670x6428a58a(i6);
            i5 += 8;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zzifdVar.size()) {
            zzidjVar2.mo39462VOXoBRSAa(zzifdVar.m39670x6428a58a(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void mo39502OXoBRS(int i, Object obj, zzigh zzighVar) {
        zzidj zzidjVar = this.f43374zyhKqkFVOX;
        zzicj zzicjVar = (zzicj) obj;
        zzidjVar.mo39472puWeUzyhK(i, 2);
        zzidjVar.mo39476AaYbLdHgwGPDjtfZ(zzicjVar.mo39284qkFVOXoB(zzighVar));
        zzighVar.mo39706DjtfZs(zzicjVar, this);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo39503lCixm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39481hKqkFVOX(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, zziefVar.mo39642EcrQTnpuWeUz(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziefVar.size(); i6++) {
            zziefVar.mo39642EcrQTnpuWeUz(i6);
            i5 += 4;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zziefVar.size()) {
            zzidjVar2.mo39481hKqkFVOX(zziefVar.mo39642EcrQTnpuWeUz(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void mo39504EcrQTnpuWeU(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39461lCixm(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int iM39491RSAaYb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Integer) list.get(i3)).intValue());
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb);
            while (i2 < list.size()) {
                zzidjVar.mo39466sNJMlCixm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                this.f43374zyhKqkFVOX.mo39461lCixm(i, zziefVar.mo39642EcrQTnpuWeUz(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int iM39491RSAaYb2 = 0;
        for (int i4 = 0; i4 < zziefVar.size(); i4++) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zziefVar.mo39642EcrQTnpuWeUz(i4));
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb2);
        while (i2 < zziefVar.size()) {
            zzidjVar2.mo39466sNJMlCixm(zziefVar.mo39642EcrQTnpuWeUz(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo39505VOXoBRSAa(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39459fZsNJMl(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo39506RSAaY(int i, List list) {
        int i2 = 0;
        if (!(list instanceof zzifa)) {
            while (i2 < list.size()) {
                this.f43374zyhKqkFVOX.mo39468RSAaYbLdHgwGP(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzifa zzifaVar = (zzifa) list;
        while (i2 < list.size()) {
            Object objZzc = zzifaVar.zzc();
            if (objZzc instanceof String) {
                this.f43374zyhKqkFVOX.mo39468RSAaYbLdHgwGP(i, (String) objZzc);
            } else {
                this.f43374zyhKqkFVOX.mo39460EcrQTnpuWeU(i, (zzida) objZzc);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void mo39507XoBRSAaYbLdHgw(int i, float f) {
        this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo39508zyhKqkFVO(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39481hKqkFVOX(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, zziefVar.mo39642EcrQTnpuWeUz(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziefVar.size(); i6++) {
            zziefVar.mo39642EcrQTnpuWeUz(i6);
            i5 += 4;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zziefVar.size()) {
            zzidjVar2.mo39481hKqkFVOX(zziefVar.mo39642EcrQTnpuWeUz(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo39509lCixm(int i, long j) {
        this.f43374zyhKqkFVOX.mo39458DjtfZs(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void mo39510eUzyhK(int i, zzifh zzifhVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(zzifi.m39673ixm(zzifhVar, entry.getKey(), entry.getValue()));
            zzifi.m39672EcrQTnpuWeUzy(zzidjVar, zzifhVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void mo39511ZsNJMlCixm(int i, boolean z) {
        this.f43374zyhKqkFVOX.mo39475zyhKq(i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo39512sNJMlCixm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39459fZsNJMl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int iM39492ixm = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM39492ixm += zzidj.m39492ixm(((Integer) list.get(i3)).intValue());
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(iM39492ixm);
            while (i2 < list.size()) {
                zzidjVar.mo39476AaYbLdHgwGPDjtfZ(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                this.f43374zyhKqkFVOX.mo39459fZsNJMl(i, zziefVar.mo39642EcrQTnpuWeUz(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int iM39492ixm2 = 0;
        for (int i4 = 0; i4 < zziefVar.size(); i4++) {
            iM39492ixm2 += zzidj.m39492ixm(zziefVar.mo39642EcrQTnpuWeUz(i4));
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39492ixm2);
        while (i2 < zziefVar.size()) {
            zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(zziefVar.mo39642EcrQTnpuWeUz(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo39513DjtfZsNJMl(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void mo39514OXoBRSAa(int i, zzida zzidaVar) {
        this.f43374zyhKqkFVOX.mo39460EcrQTnpuWeU(i, zzidaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo39515RSAaYbLdHgwGP(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzidj zzidjVar = this.f43374zyhKqkFVOX;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzidjVar.mo39459fZsNJMl(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
            zzidjVar2.mo39472puWeUzyhK(i, 2);
            int iM39492ixm = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iM39492ixm += zzidj.m39492ixm((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39492ixm);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzidjVar2.mo39476AaYbLdHgwGPDjtfZ((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                zzidj zzidjVar3 = this.f43374zyhKqkFVOX;
                int iMo39642EcrQTnpuWeUz = zziefVar.mo39642EcrQTnpuWeUz(i2);
                zzidjVar3.mo39459fZsNJMl(i, (iMo39642EcrQTnpuWeUz >> 31) ^ (iMo39642EcrQTnpuWeUz + iMo39642EcrQTnpuWeUz));
                i2++;
            }
            return;
        }
        zzidj zzidjVar4 = this.f43374zyhKqkFVOX;
        zzidjVar4.mo39472puWeUzyhK(i, 2);
        int iM39492ixm2 = 0;
        for (int i4 = 0; i4 < zziefVar.size(); i4++) {
            int iMo39642EcrQTnpuWeUz2 = zziefVar.mo39642EcrQTnpuWeUz(i4);
            iM39492ixm2 += zzidj.m39492ixm((iMo39642EcrQTnpuWeUz2 >> 31) ^ (iMo39642EcrQTnpuWeUz2 + iMo39642EcrQTnpuWeUz2));
        }
        zzidjVar4.mo39476AaYbLdHgwGPDjtfZ(iM39492ixm2);
        while (i2 < zziefVar.size()) {
            int iMo39642EcrQTnpuWeUz3 = zziefVar.mo39642EcrQTnpuWeUz(i2);
            zzidjVar4.mo39476AaYbLdHgwGPDjtfZ((iMo39642EcrQTnpuWeUz3 >> 31) ^ (iMo39642EcrQTnpuWeUz3 + iMo39642EcrQTnpuWeUz3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo39516qkFVOXoB(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f43374zyhKqkFVOX.mo39460EcrQTnpuWeU(i, (zzida) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void mo39517Cixm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzief)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39461lCixm(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int iM39491RSAaYb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Integer) list.get(i3)).intValue());
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb);
            while (i2 < list.size()) {
                zzidjVar.mo39466sNJMlCixm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzief zziefVar = (zzief) list;
        if (!z) {
            while (i2 < zziefVar.size()) {
                this.f43374zyhKqkFVOX.mo39461lCixm(i, zziefVar.mo39642EcrQTnpuWeUz(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int iM39491RSAaYb2 = 0;
        for (int i4 = 0; i4 < zziefVar.size(); i4++) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zziefVar.mo39642EcrQTnpuWeUz(i4));
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb2);
        while (i2 < zziefVar.size()) {
            zzidjVar2.mo39466sNJMlCixm(zziefVar.mo39642EcrQTnpuWeUz(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo39518ixm(int i, long j) {
        this.f43374zyhKqkFVOX.mo39458DjtfZs(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo39519ixm(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39461lCixm(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo39520EcrQTnpuWeUz(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzidv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39481hKqkFVOX(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzidv zzidvVar = (zzidv) list;
        if (!z) {
            while (i2 < zzidvVar.size()) {
                this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, Float.floatToRawIntBits(zzidvVar.m39572jtfZsNJMlC(i2)));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzidvVar.size(); i6++) {
            zzidvVar.m39572jtfZsNJMlC(i6);
            i5 += 4;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zzidvVar.size()) {
            zzidjVar2.mo39481hKqkFVOX(Float.floatToRawIntBits(zzidvVar.m39572jtfZsNJMlC(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void mo39521YbLdHgw(int i, Object obj, zzigh zzighVar) {
        zzidj zzidjVar = this.f43374zyhKqkFVOX;
        zzidjVar.mo39472puWeUzyhK(i, 3);
        zzighVar.mo39706DjtfZs((zzicj) obj, this);
        zzidjVar.mo39472puWeUzyhK(i, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo39522puWeUzyhK(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39473YbLdHgwGPDjtfZsN(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo39523zyhKqkFVOX(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzifd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39458DjtfZs(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int iM39491RSAaYb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Long) list.get(i3)).longValue());
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb);
            while (i2 < list.size()) {
                zzidjVar.mo39471EcrQTnpuWeUz(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzifd zzifdVar = (zzifd) list;
        if (!z) {
            while (i2 < zzifdVar.size()) {
                this.f43374zyhKqkFVOX.mo39458DjtfZs(i, zzifdVar.m39670x6428a58a(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int iM39491RSAaYb2 = 0;
        for (int i4 = 0; i4 < zzifdVar.size(); i4++) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zzifdVar.m39670x6428a58a(i4));
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb2);
        while (i2 < zzifdVar.size()) {
            zzidjVar2.mo39471EcrQTnpuWeUz(zzifdVar.m39670x6428a58a(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo39524LdHgwGPDjtfZsNJM(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39461lCixm(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo39525zyhKq(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzifd)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzidj zzidjVar = this.f43374zyhKqkFVOX;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzidjVar.mo39458DjtfZs(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
            zzidjVar2.mo39472puWeUzyhK(i, 2);
            int iM39491RSAaYb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iM39491RSAaYb += zzidj.m39491RSAaYb((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzidjVar2.mo39471EcrQTnpuWeUz((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzifd zzifdVar = (zzifd) list;
        if (!z) {
            while (i2 < zzifdVar.size()) {
                zzidj zzidjVar3 = this.f43374zyhKqkFVOX;
                long jM39670x6428a58a = zzifdVar.m39670x6428a58a(i2);
                zzidjVar3.mo39458DjtfZs(i, (jM39670x6428a58a >> 63) ^ (jM39670x6428a58a + jM39670x6428a58a));
                i2++;
            }
            return;
        }
        zzidj zzidjVar4 = this.f43374zyhKqkFVOX;
        zzidjVar4.mo39472puWeUzyhK(i, 2);
        int iM39491RSAaYb2 = 0;
        for (int i4 = 0; i4 < zzifdVar.size(); i4++) {
            long jM39670x6428a58a2 = zzifdVar.m39670x6428a58a(i4);
            iM39491RSAaYb2 += zzidj.m39491RSAaYb((jM39670x6428a58a2 >> 63) ^ (jM39670x6428a58a2 + jM39670x6428a58a2));
        }
        zzidjVar4.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb2);
        while (i2 < zzifdVar.size()) {
            long jM39670x6428a58a3 = zzifdVar.m39670x6428a58a(i2);
            zzidjVar4.mo39471EcrQTnpuWeUz((jM39670x6428a58a3 >> 63) ^ (jM39670x6428a58a3 + jM39670x6428a58a3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo39526AaYbLdHgwGPDjtfZ(int i) {
        this.f43374zyhKqkFVOX.mo39472puWeUzyhK(i, 4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo39527jtfZsNJMlC(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzicq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39475zyhKq(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(i3);
            while (i2 < list.size()) {
                zzidjVar.mo39477xm(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzicq zzicqVar = (zzicq) list;
        if (!z) {
            while (i2 < zzicqVar.size()) {
                this.f43374zyhKqkFVOX.mo39475zyhKq(i, zzicqVar.m39317jtfZsNJMlC(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzicqVar.size(); i6++) {
            zzicqVar.m39317jtfZsNJMlC(i6);
            i5++;
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(i5);
        while (i2 < zzicqVar.size()) {
            zzidjVar2.mo39477xm(zzicqVar.m39317jtfZsNJMlC(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo39528xm(int i, long j) {
        this.f43374zyhKqkFVOX.mo39458DjtfZs(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo39529qkFVOXoBRSAaY(int i, long j) {
        this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo39530OXoBRSAaYbL(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzifd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f43374zyhKqkFVOX.mo39458DjtfZs(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzidj zzidjVar = this.f43374zyhKqkFVOX;
            zzidjVar.mo39472puWeUzyhK(i, 2);
            int iM39491RSAaYb = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM39491RSAaYb += zzidj.m39491RSAaYb(((Long) list.get(i3)).longValue());
            }
            zzidjVar.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb);
            while (i2 < list.size()) {
                zzidjVar.mo39471EcrQTnpuWeUz(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzifd zzifdVar = (zzifd) list;
        if (!z) {
            while (i2 < zzifdVar.size()) {
                this.f43374zyhKqkFVOX.mo39458DjtfZs(i, zzifdVar.m39670x6428a58a(i2));
                i2++;
            }
            return;
        }
        zzidj zzidjVar2 = this.f43374zyhKqkFVOX;
        zzidjVar2.mo39472puWeUzyhK(i, 2);
        int iM39491RSAaYb2 = 0;
        for (int i4 = 0; i4 < zzifdVar.size(); i4++) {
            iM39491RSAaYb2 += zzidj.m39491RSAaYb(zzifdVar.m39670x6428a58a(i4));
        }
        zzidjVar2.mo39476AaYbLdHgwGPDjtfZ(iM39491RSAaYb2);
        while (i2 < zzifdVar.size()) {
            zzidjVar2.mo39471EcrQTnpuWeUz(zzifdVar.m39670x6428a58a(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo39531zyhKqkFVOX(int i, long j) {
        this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo39532oBRSAaY(int i, double d) {
        this.f43374zyhKqkFVOX.mo39469qkFVOXoB(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo39533jtfZsNJMlC(int i, int i2) {
        this.f43374zyhKqkFVOX.mo39459fZsNJMl(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.ads.zzihi
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo39534hKqkFVOX(int i, String str) {
        this.f43374zyhKqkFVOX.mo39468RSAaYbLdHgwGP(i, str);
    }
}
