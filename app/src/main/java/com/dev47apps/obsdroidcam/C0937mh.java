package com.dev47apps.obsdroidcam;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0937mh extends C0100 {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final transient int[] f19540zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final transient byte[][] f19541jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0937mh(byte[][] bArr, int[] iArr) {
        super(C0100.f23352LdHgwGPDjtfZsNJM.m25764YbLdHgwGPDjtfZsN());
        N.m18278jtfZsNJMlC(bArr, "segments");
        N.m18278jtfZsNJMlC(iArr, "directory");
        this.f19541jtfZsNJMlC = bArr;
        this.f19540zyhKqkFVO = iArr;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0100) {
            C0100 c0100 = (C0100) obj;
            if (c0100.m25763EcrQTnpuWeUz() == m25763EcrQTnpuWeUz() && mo20791lCixm(0, c0100, 0, m25763EcrQTnpuWeUz())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    public int hashCode() {
        int iM25756DjtfZs = m25756DjtfZs();
        if (iM25756DjtfZs != 0) {
            return iM25756DjtfZs;
        }
        int length = m20789EcrQTnpuWeU().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = m20792ZsNJMlCixm()[length + i];
            int i5 = m20792ZsNJMlCixm()[i];
            byte[] bArr = m20789EcrQTnpuWeU()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        m25761sNJMlCixm(i2);
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    public String toString() {
        return m20795Cixm().toString();
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void mo20787lCixm(oBRSAaYbLdH obrsaaybldh, int i, int i2) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "buffer");
        int i3 = i + i2;
        int iM22587EcrQTnpuWeUzy = RSAaYb.m22587EcrQTnpuWeUzy(this, i);
        while (i < i3) {
            int i4 = iM22587EcrQTnpuWeUzy == 0 ? 0 : m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy - 1];
            int i5 = m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy] - i4;
            int i6 = m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length + iM22587EcrQTnpuWeUzy];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            C0758ih c0758ih = new C0758ih(m20789EcrQTnpuWeU()[iM22587EcrQTnpuWeUzy], i7, i7 + iMin, true, false);
            C0758ih c0758ih2 = obrsaaybldh.f22092hKqkFVOX;
            if (c0758ih2 == null) {
                c0758ih.f19220qkFVOXoBRSAaY = c0758ih;
                c0758ih.f19219jtfZsNJMlC = c0758ih;
                obrsaaybldh.f22092hKqkFVOX = c0758ih;
            } else {
                N.m18273ixm(c0758ih2);
                C0758ih c0758ih3 = c0758ih2.f19220qkFVOXoBRSAaY;
                N.m18273ixm(c0758ih3);
                c0758ih3.m20473ixm(c0758ih);
            }
            i += iMin;
            iM22587EcrQTnpuWeUzy++;
        }
        obrsaaybldh.m24312vIEcrQTnpuWeU(obrsaaybldh.size() + ((long) i2));
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String mo20788RSAaYb() {
        return m20795Cixm().mo20788RSAaYb();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final byte[][] m20789EcrQTnpuWeU() {
        return this.f19541jtfZsNJMlC;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public String mo20790RSAaY(Charset charset) {
        N.m18278jtfZsNJMlC(charset, "charset");
        return m20795Cixm().mo20790RSAaY(charset);
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean mo20791lCixm(int i, C0100 c0100, int i2, int i3) {
        N.m18278jtfZsNJMlC(c0100, "other");
        if (i < 0 || i > m25763EcrQTnpuWeUz() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iM22587EcrQTnpuWeUzy = RSAaYb.m22587EcrQTnpuWeUzy(this, i);
        while (i < i4) {
            int i5 = iM22587EcrQTnpuWeUzy == 0 ? 0 : m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy - 1];
            int i6 = m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy] - i5;
            int i7 = m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length + iM22587EcrQTnpuWeUzy];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!c0100.mo20798xm(i2, m20789EcrQTnpuWeU()[iM22587EcrQTnpuWeUzy], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iM22587EcrQTnpuWeUzy++;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int[] m20792ZsNJMlCixm() {
        return this.f19540zyhKqkFVO;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public byte mo20793DjtfZsNJMl(int i) {
        AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length - 1], i, 1L);
        int iM22587EcrQTnpuWeUzy = RSAaYb.m22587EcrQTnpuWeUzy(this, i);
        return m20789EcrQTnpuWeU()[iM22587EcrQTnpuWeUzy][(i - (iM22587EcrQTnpuWeUzy == 0 ? 0 : m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy - 1])) + m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length + iM22587EcrQTnpuWeUzy]];
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int mo20794qkFVOXoB() {
        return m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length - 1];
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final C0100 m20795Cixm() {
        return new C0100(mo20801jtfZsNJMlC());
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public C0100 mo20796puWeUzyhK(String str) throws NoSuchAlgorithmException {
        N.m18278jtfZsNJMlC(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = m20789EcrQTnpuWeU().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = m20792ZsNJMlCixm()[length + i];
            int i4 = m20792ZsNJMlCixm()[i];
            messageDigest.update(m20789EcrQTnpuWeU()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        N.m18273ixm(bArrDigest);
        return new C0100(bArrDigest);
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public C0100 mo20797LdHgwGPDjtfZsNJM() {
        return m20795Cixm().mo20797LdHgwGPDjtfZsNJM();
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean mo20798xm(int i, byte[] bArr, int i2, int i3) {
        N.m18278jtfZsNJMlC(bArr, "other");
        if (i < 0 || i > m25763EcrQTnpuWeUz() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iM22587EcrQTnpuWeUzy = RSAaYb.m22587EcrQTnpuWeUzy(this, i);
        while (i < i4) {
            int i5 = iM22587EcrQTnpuWeUzy == 0 ? 0 : m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy - 1];
            int i6 = m20792ZsNJMlCixm()[iM22587EcrQTnpuWeUzy] - i5;
            int i7 = m20792ZsNJMlCixm()[m20789EcrQTnpuWeU().length + iM22587EcrQTnpuWeUzy];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!AbstractC2416oBRSAaY.m25738zyhKqkFVOX(m20789EcrQTnpuWeU()[iM22587EcrQTnpuWeUzy], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iM22587EcrQTnpuWeUzy++;
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public byte[] mo20799OXoBRSAaYbL() {
        return mo20801jtfZsNJMlC();
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public String mo20800zyhKqkFVOX() {
        return m20795Cixm().mo20800zyhKqkFVOX();
    }

    @Override // com.dev47apps.obsdroidcam.C0100
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public byte[] mo20801jtfZsNJMlC() {
        byte[] bArr = new byte[m25763EcrQTnpuWeUz()];
        int length = m20789EcrQTnpuWeU().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = m20792ZsNJMlCixm()[length + i];
            int i5 = m20792ZsNJMlCixm()[i];
            int i6 = i5 - i2;
            AbstractC2188Cixm.m25226RSAaYb(m20789EcrQTnpuWeU()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }
}
