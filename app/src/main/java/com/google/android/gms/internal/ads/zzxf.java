package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxf extends zzzp {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean f45058DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public zzxc f45059EcrQTnpuWeU;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f45060DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzxd f45061RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzbe f45062qkFVOXoB;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzbd f45063zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f45064OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f45065zyhKqkFVOX;

    public zzxf(zzxm zzxmVar, boolean z) {
        boolean z2;
        super(zzxmVar);
        if (z) {
            zzxmVar.mo41183sNJMlCixm();
            z2 = true;
        } else {
            z2 = false;
        }
        this.f45058DjtfZs = z2;
        this.f45062qkFVOXoB = new zzbe();
        this.f45063zyhKq = new zzbd();
        zzxmVar.mo41180OXoBRSAa();
        this.f45061RSAaYbLdHgwGP = zzxd.m41239EcrQTnpuWeU(zzxmVar.mo41254x6428a58a());
    }

    @Override // com.google.android.gms.internal.ads.zzzp
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzxk mo41243lCixm(zzxk zzxkVar) {
        Object objM41241DjtfZsNJMl = this.f45061RSAaYbLdHgwGP.m41241DjtfZsNJMl();
        Object obj = zzxkVar.f45073zyhKqkFVOX;
        if (objM41241DjtfZsNJMl != null && this.f45061RSAaYbLdHgwGP.m41241DjtfZsNJMl().equals(obj)) {
            obj = zzxd.f45054oBRSAaY;
        }
        return zzxkVar.m41253zyhKqkFVOX(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzws, com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo41175EcrQTnpuWeU() {
        this.f45064OXoBRSAaYbL = false;
        this.f45065zyhKqkFVOX = false;
        super.mo41175EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Object m41245EcrQTnpuWeU(Object obj) {
        return (this.f45061RSAaYbLdHgwGP.m41241DjtfZsNJMl() == null || !obj.equals(zzxd.f45054oBRSAaY)) ? obj : this.f45061RSAaYbLdHgwGP.m41241DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zzbf m41246XoBRSAaYbLdHgw() {
        return this.f45061RSAaYbLdHgwGP;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // com.google.android.gms.internal.ads.zzzp
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo41247zyhKqkFVO(zzbf zzbfVar) {
        long jM41232EcrQTnpuWeUzy;
        zzxk zzxkVarM41253zyhKqkFVOX = null;
        if (this.f45064OXoBRSAaYbL) {
            this.f45061RSAaYbLdHgwGP = this.f45061RSAaYbLdHgwGP.m41242OXoBRSAaYbL(zzbfVar);
            zzxc zzxcVar = this.f45059EcrQTnpuWeU;
            if (zzxcVar != null) {
                m41249Cixm(zzxcVar.m41238qkFVOXoB());
            }
        } else if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            this.f45061RSAaYbLdHgwGP = this.f45060DjtfZsNJMl ? this.f45061RSAaYbLdHgwGP.m41242OXoBRSAaYbL(zzbfVar) : zzxd.m41240zyhKqkFVOX(zzbfVar, zzbe.f29145RSAaYbLdHgwGP, zzxd.f45054oBRSAaY);
        } else {
            zzbe zzbeVar = this.f45062qkFVOXoB;
            zzbfVar.mo30788EcrQTnpuWeUzy(0, zzbeVar, 0L);
            Object obj = zzbeVar.f29154zyhKqkFVOX;
            zzxc zzxcVar2 = this.f45059EcrQTnpuWeU;
            if (zzxcVar2 != null) {
                jM41232EcrQTnpuWeUzy = zzxcVar2.m41232EcrQTnpuWeUzy();
                this.f45061RSAaYbLdHgwGP.mo30948RSAaYbLdHgwGP(zzxcVar2.f45053hKqkFVOX.f45073zyhKqkFVOX, this.f45063zyhKq);
                this.f45061RSAaYbLdHgwGP.mo30788EcrQTnpuWeUzy(0, zzbeVar, 0L);
                if (jM41232EcrQTnpuWeUzy == 0) {
                    jM41232EcrQTnpuWeUzy = 0;
                }
            } else {
                jM41232EcrQTnpuWeUzy = 0;
            }
            Pair pairM30949qkFVOXoB = zzbfVar.m30949qkFVOXoB(zzbeVar, this.f45063zyhKq, 0, jM41232EcrQTnpuWeUzy);
            Object obj2 = pairM30949qkFVOXoB.first;
            long jLongValue = ((Long) pairM30949qkFVOXoB.second).longValue();
            this.f45061RSAaYbLdHgwGP = this.f45060DjtfZsNJMl ? this.f45061RSAaYbLdHgwGP.m41242OXoBRSAaYbL(zzbfVar) : zzxd.m41240zyhKqkFVOX(zzbfVar, obj, obj2);
            zzxc zzxcVar3 = this.f45059EcrQTnpuWeU;
            if (zzxcVar3 != null && m41249Cixm(jLongValue)) {
                zzxk zzxkVar = zzxcVar3.f45053hKqkFVOX;
                zzxkVarM41253zyhKqkFVOX = zzxkVar.m41253zyhKqkFVOX(m41245EcrQTnpuWeU(zzxkVar.f45073zyhKqkFVOX));
            }
        }
        this.f45060DjtfZsNJMl = true;
        this.f45064OXoBRSAaYbL = true;
        m41192OXoBRSAaYbL(this.f45061RSAaYbLdHgwGP);
        if (zzxkVarM41253zyhKqkFVOX != null) {
            zzxc zzxcVar4 = this.f45059EcrQTnpuWeU;
            zzxcVar4.getClass();
            zzxcVar4.m41234EcrQTnpuWeU(zzxkVarM41253zyhKqkFVOX);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzp, com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzxc mo41244fZsNJMl(zzxk zzxkVar, zzabl zzablVar, long j) {
        zzxc zzxcVar = new zzxc(zzxkVar, zzablVar, j);
        zzxcVar.m41237RSAaYbLdHgwGP(this.f45292YbLdHgwGPDjtfZsN);
        if (this.f45064OXoBRSAaYbL) {
            zzxcVar.m41234EcrQTnpuWeU(zzxkVar.m41253zyhKqkFVOX(m41245EcrQTnpuWeU(zzxkVar.f45073zyhKqkFVOX)));
            return zzxcVar;
        }
        this.f45059EcrQTnpuWeU = zzxcVar;
        if (!this.f45065zyhKqkFVOX) {
            this.f45065zyhKqkFVOX = true;
            m41224EcrQTnpuWeUz(null, this.f45292YbLdHgwGPDjtfZsN);
        }
        return zzxcVar;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m41249Cixm(long j) {
        zzxc zzxcVar = this.f45059EcrQTnpuWeU;
        int iMo30793oBRSAaY = this.f45061RSAaYbLdHgwGP.mo30793oBRSAaY(zzxcVar.f45053hKqkFVOX.f45073zyhKqkFVOX);
        if (iMo30793oBRSAaY == -1) {
            return false;
        }
        zzxd zzxdVar = this.f45061RSAaYbLdHgwGP;
        zzbd zzbdVar = this.f45063zyhKq;
        zzxdVar.mo30789RSAaYb(iMo30793oBRSAaY, zzbdVar, false);
        long j2 = zzbdVar.f29109RSAaYb;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zzxcVar.m41233DjtfZs(j);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzzp, com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo41250ixm(zzxi zzxiVar) {
        ((zzxc) zzxiVar).m41236DjtfZsNJMl();
        if (zzxiVar == this.f45059EcrQTnpuWeU) {
            this.f45059EcrQTnpuWeU = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwj, com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo41189jtfZsNJMlC(zzak zzakVar) {
        if (this.f45060DjtfZsNJMl) {
            zzxd zzxdVar = this.f45061RSAaYbLdHgwGP;
            this.f45061RSAaYbLdHgwGP = zzxdVar.m41242OXoBRSAaYbL(zzzl.m41383EcrQTnpuWeU(zzxdVar.f45038EcrQTnpuWeUzy, zzakVar));
        } else {
            this.f45061RSAaYbLdHgwGP = zzxd.m41239EcrQTnpuWeU(zzakVar);
        }
        this.f45292YbLdHgwGPDjtfZsN.mo41189jtfZsNJMlC(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzp
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo41251jtfZsNJMlC() {
        if (this.f45058DjtfZs) {
            return;
        }
        this.f45065zyhKqkFVOX = true;
        m41224EcrQTnpuWeUz(null, this.f45292YbLdHgwGPDjtfZsN);
    }
}
