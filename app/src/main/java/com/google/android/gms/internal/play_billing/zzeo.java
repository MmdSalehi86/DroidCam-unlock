package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzeo implements zzhs {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzen f47071zyhKqkFVOX;

    public zzeo(zzen zzenVar) {
        Charset charset = zzfm.f47150zyhKqkFVOX;
        this.f47071zyhKqkFVOX = zzenVar;
        zzenVar.f47070zyhKqkFVOX = this;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static zzeo m44141eUzyhK(zzen zzenVar) {
        Object obj = zzenVar.f47070zyhKqkFVOX;
        return obj != null ? (zzeo) obj : new zzeo(zzenVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo44142EcrQTnpuWeUzy(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44111DjtfZs(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, zzfyVar.m44271RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfyVar.size(); i6++) {
            zzfyVar.m44271RSAaYb(i6);
            i5 += 8;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzfyVar.size()) {
            zzenVar2.mo44111DjtfZs(zzfyVar.m44271RSAaYb(i2));
            i2++;
        }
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
    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo44143DjtfZs(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzdw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44129qkFVOXoBRSAaY(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44127jtfZsNJMlC(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzdw zzdwVar = (zzdw) list;
        if (!z) {
            while (i2 < zzdwVar.size()) {
                this.f47071zyhKqkFVOX.mo44129qkFVOXoBRSAaY(i, zzdwVar.m44092jtfZsNJMlC(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdwVar.size(); i6++) {
            zzdwVar.m44092jtfZsNJMlC(i6);
            i5++;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzdwVar.size()) {
            zzenVar2.mo44127jtfZsNJMlC(zzdwVar.m44092jtfZsNJMlC(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void mo44144lCixm(int i, long j) {
        this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo44145RSAaYb(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzen zzenVar = this.f47071zyhKqkFVOX;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzenVar.mo44122ixm(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzen zzenVar2 = this.f47071zyhKqkFVOX;
            zzenVar2.mo44119DjtfZsNJMl(i, 2);
            int iM44135EcrQTnpuWeUz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iM44135EcrQTnpuWeUz += zzen.m44135EcrQTnpuWeUz((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzenVar2.mo44117lCixm(iM44135EcrQTnpuWeUz);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzenVar2.mo44117lCixm((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                zzen zzenVar3 = this.f47071zyhKqkFVOX;
                int iM44253RSAaYb = zzfhVar.m44253RSAaYb(i2);
                zzenVar3.mo44122ixm(i, (iM44253RSAaYb >> 31) ^ (iM44253RSAaYb + iM44253RSAaYb));
                i2++;
            }
            return;
        }
        zzen zzenVar4 = this.f47071zyhKqkFVOX;
        zzenVar4.mo44119DjtfZsNJMl(i, 2);
        int iM44135EcrQTnpuWeUz2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            int iM44253RSAaYb2 = zzfhVar.m44253RSAaYb(i4);
            iM44135EcrQTnpuWeUz2 += zzen.m44135EcrQTnpuWeUz((iM44253RSAaYb2 >> 31) ^ (iM44253RSAaYb2 + iM44253RSAaYb2));
        }
        zzenVar4.mo44117lCixm(iM44135EcrQTnpuWeUz2);
        while (i2 < zzfhVar.size()) {
            int iM44253RSAaYb3 = zzfhVar.m44253RSAaYb(i2);
            zzenVar4.mo44117lCixm((iM44253RSAaYb3 >> 31) ^ (iM44253RSAaYb3 + iM44253RSAaYb3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo44146fZsNJMl(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44122ixm(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int iM44135EcrQTnpuWeUz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM44135EcrQTnpuWeUz += zzen.m44135EcrQTnpuWeUz(((Integer) list.get(i3)).intValue());
            }
            zzenVar.mo44117lCixm(iM44135EcrQTnpuWeUz);
            while (i2 < list.size()) {
                zzenVar.mo44117lCixm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.f47071zyhKqkFVOX.mo44122ixm(i, zzfhVar.m44253RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int iM44135EcrQTnpuWeUz2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iM44135EcrQTnpuWeUz2 += zzen.m44135EcrQTnpuWeUz(zzfhVar.m44253RSAaYb(i4));
        }
        zzenVar2.mo44117lCixm(iM44135EcrQTnpuWeUz2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.mo44117lCixm(zzfhVar.m44253RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo44147EcrQTnpuWeU(int i, long j) {
        this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo44148lCixm(int i, String str) {
        this.f47071zyhKqkFVOX.mo44130OXoBRSAaYbL(i, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void mo44149EcrQTnpuWeU(int i, long j) {
        this.f47071zyhKqkFVOX.mo44128xm(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo44150VOXoBRSAa(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44111DjtfZs(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, zzfyVar.m44271RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfyVar.size(); i6++) {
            zzfyVar.m44271RSAaYb(i6);
            i5 += 8;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzfyVar.size()) {
            zzenVar2.mo44111DjtfZs(zzfyVar.m44271RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo44151RSAaY(int i, float f) {
        this.f47071zyhKqkFVOX.mo44114lCixm(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void mo44152XoBRSAaYbLdHgw(int i) {
        this.f47071zyhKqkFVOX.mo44119DjtfZsNJMl(i, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo44153zyhKqkFVO(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzez)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44114lCixm(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44112fZsNJMl(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzez zzezVar = (zzez) list;
        if (!z) {
            while (i2 < zzezVar.size()) {
                this.f47071zyhKqkFVOX.mo44114lCixm(i, Float.floatToRawIntBits(zzezVar.m44210RSAaYb(i2)));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzezVar.size(); i6++) {
            zzezVar.m44210RSAaYb(i6);
            i5 += 4;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzezVar.size()) {
            zzenVar2.mo44112fZsNJMl(Float.floatToRawIntBits(zzezVar.m44210RSAaYb(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo44154lCixm(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44122ixm(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void mo44155ZsNJMlCixm(int i, List list) {
        int i2 = 0;
        if (!(list instanceof zzfv)) {
            while (i2 < list.size()) {
                this.f47071zyhKqkFVOX.mo44130OXoBRSAaYbL(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        while (i2 < list.size()) {
            Object objM44266zyhKqkFVOX = zzfvVar.m44266zyhKqkFVOX();
            if (objM44266zyhKqkFVOX instanceof String) {
                this.f47071zyhKqkFVOX.mo44130OXoBRSAaYbL(i, (String) objM44266zyhKqkFVOX);
            } else {
                this.f47071zyhKqkFVOX.mo44123puWeUzyhK(i, (zzeg) objM44266zyhKqkFVOX);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo44156sNJMlCixm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44114lCixm(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44112fZsNJMl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.f47071zyhKqkFVOX.mo44114lCixm(i, zzfhVar.m44253RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfhVar.size(); i6++) {
            zzfhVar.m44253RSAaYb(i6);
            i5 += 4;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzfhVar.size()) {
            zzenVar2.mo44112fZsNJMl(zzfhVar.m44253RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo44157DjtfZsNJMl(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44114lCixm(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo44158RSAaYbLdHgwGP(int i, long j) {
        this.f47071zyhKqkFVOX.mo44128xm(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo44159qkFVOXoB(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44122ixm(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void mo44160Cixm(int i, zzeg zzegVar) {
        this.f47071zyhKqkFVOX.mo44123puWeUzyhK(i, zzegVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo44161ixm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzep)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44111DjtfZs(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzep zzepVar = (zzep) list;
        if (!z) {
            while (i2 < zzepVar.size()) {
                this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, Double.doubleToRawLongBits(zzepVar.m44180RSAaYb(i2)));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzepVar.size(); i6++) {
            zzepVar.m44180RSAaYb(i6);
            i5 += 8;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzepVar.size()) {
            zzenVar2.mo44111DjtfZs(Double.doubleToRawLongBits(zzepVar.m44180RSAaYb(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo44162ixm(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo44163EcrQTnpuWeUz(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void mo44164YbLdHgw(int i) {
        this.f47071zyhKqkFVOX.mo44119DjtfZsNJMl(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo44165puWeUzyhK(int i, int i2) {
        this.f47071zyhKqkFVOX.mo44114lCixm(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo44166zyhKqkFVOX(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44114lCixm(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzenVar.mo44117lCixm(i3);
            while (i2 < list.size()) {
                zzenVar.mo44112fZsNJMl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.f47071zyhKqkFVOX.mo44114lCixm(i, zzfhVar.m44253RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfhVar.size(); i6++) {
            zzfhVar.m44253RSAaYb(i6);
            i5 += 4;
        }
        zzenVar2.mo44117lCixm(i5);
        while (i2 < zzfhVar.size()) {
            zzenVar2.mo44112fZsNJMl(zzfhVar.m44253RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo44167YbLdHgwGPDjtfZsN(int i, boolean z) {
        this.f47071zyhKqkFVOX.mo44129qkFVOXoBRSAaY(i, z);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo44168LdHgwGPDjtfZsNJM(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44128xm(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int iM44136zyhKqkFVOX = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Long) list.get(i3)).longValue());
            }
            zzenVar.mo44117lCixm(iM44136zyhKqkFVOX);
            while (i2 < list.size()) {
                zzenVar.mo44118sNJMlCixm(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.f47071zyhKqkFVOX.mo44128xm(i, zzfyVar.m44271RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int iM44136zyhKqkFVOX2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfyVar.m44271RSAaYb(i4));
        }
        zzenVar2.mo44117lCixm(iM44136zyhKqkFVOX2);
        while (i2 < zzfyVar.size()) {
            zzenVar2.mo44118sNJMlCixm(zzfyVar.m44271RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo44169zyhKq(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44128xm(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int iM44136zyhKqkFVOX = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Long) list.get(i3)).longValue());
            }
            zzenVar.mo44117lCixm(iM44136zyhKqkFVOX);
            while (i2 < list.size()) {
                zzenVar.mo44118sNJMlCixm(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.f47071zyhKqkFVOX.mo44128xm(i, zzfyVar.m44271RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int iM44136zyhKqkFVOX2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfyVar.m44271RSAaYb(i4));
        }
        zzenVar2.mo44117lCixm(iM44136zyhKqkFVOX2);
        while (i2 < zzfyVar.size()) {
            zzenVar2.mo44118sNJMlCixm(zzfyVar.m44271RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo44170AaYbLdHgwGPDjtfZ(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int iM44136zyhKqkFVOX = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Integer) list.get(i3)).intValue());
            }
            zzenVar.mo44117lCixm(iM44136zyhKqkFVOX);
            while (i2 < list.size()) {
                zzenVar.mo44126zyhKq(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, zzfhVar.m44253RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int iM44136zyhKqkFVOX2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfhVar.m44253RSAaYb(i4));
        }
        zzenVar2.mo44117lCixm(iM44136zyhKqkFVOX2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.mo44126zyhKq(zzfhVar.m44253RSAaYb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo44171jtfZsNJMlC(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzen zzenVar = this.f47071zyhKqkFVOX;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzenVar.mo44128xm(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzen zzenVar2 = this.f47071zyhKqkFVOX;
            zzenVar2.mo44119DjtfZsNJMl(i, 2);
            int iM44136zyhKqkFVOX = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzenVar2.mo44117lCixm(iM44136zyhKqkFVOX);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzenVar2.mo44118sNJMlCixm((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                zzen zzenVar3 = this.f47071zyhKqkFVOX;
                long jM44271RSAaYb = zzfyVar.m44271RSAaYb(i2);
                zzenVar3.mo44128xm(i, (jM44271RSAaYb >> 63) ^ (jM44271RSAaYb + jM44271RSAaYb));
                i2++;
            }
            return;
        }
        zzen zzenVar4 = this.f47071zyhKqkFVOX;
        zzenVar4.mo44119DjtfZsNJMl(i, 2);
        int iM44136zyhKqkFVOX2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            long jM44271RSAaYb2 = zzfyVar.m44271RSAaYb(i4);
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX((jM44271RSAaYb2 >> 63) ^ (jM44271RSAaYb2 + jM44271RSAaYb2));
        }
        zzenVar4.mo44117lCixm(iM44136zyhKqkFVOX2);
        while (i2 < zzfyVar.size()) {
            long jM44271RSAaYb3 = zzfyVar.m44271RSAaYb(i2);
            zzenVar4.mo44118sNJMlCixm((jM44271RSAaYb3 >> 63) ^ (jM44271RSAaYb3 + jM44271RSAaYb3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo44172xm(int i, Object obj, zzgt zzgtVar) {
        zzen zzenVar = this.f47071zyhKqkFVOX;
        zzdr zzdrVar = (zzdr) obj;
        zzenVar.mo44119DjtfZsNJMl(i, 2);
        zzenVar.mo44117lCixm(zzdrVar.mo44067ixm(zzgtVar));
        zzgtVar.mo44320puWeUzyhK(zzdrVar, this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo44173qkFVOXoBRSAaY(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f47071zyhKqkFVOX.mo44123puWeUzyhK(i, (zzeg) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo44174OXoBRSAaYbL(int i, Object obj) {
        if (obj instanceof zzeg) {
            this.f47071zyhKqkFVOX.mo44131zyhKqkFVOX(i, (zzeg) obj);
        } else {
            this.f47071zyhKqkFVOX.mo44113EcrQTnpuWeU(i, (zzgj) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo44175zyhKqkFVOX(int i, long j) {
        this.f47071zyhKqkFVOX.mo44128xm(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo44176oBRSAaY(int i, double d) {
        this.f47071zyhKqkFVOX.mo44124YbLdHgwGPDjtfZsN(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo44177jtfZsNJMlC(int i, Object obj, zzgt zzgtVar) {
        zzen zzenVar = this.f47071zyhKqkFVOX;
        zzenVar.mo44119DjtfZsNJMl(i, 3);
        zzgtVar.mo44320puWeUzyhK((zzdr) obj, this);
        zzenVar.mo44119DjtfZsNJMl(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo44178hKqkFVOX(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.f47071zyhKqkFVOX;
            zzenVar.mo44119DjtfZsNJMl(i, 2);
            int iM44136zyhKqkFVOX = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM44136zyhKqkFVOX += zzen.m44136zyhKqkFVOX(((Integer) list.get(i3)).intValue());
            }
            zzenVar.mo44117lCixm(iM44136zyhKqkFVOX);
            while (i2 < list.size()) {
                zzenVar.mo44126zyhKq(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.f47071zyhKqkFVOX.mo44121qkFVOXoB(i, zzfhVar.m44253RSAaYb(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.f47071zyhKqkFVOX;
        zzenVar2.mo44119DjtfZsNJMl(i, 2);
        int iM44136zyhKqkFVOX2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iM44136zyhKqkFVOX2 += zzen.m44136zyhKqkFVOX(zzfhVar.m44253RSAaYb(i4));
        }
        zzenVar2.mo44117lCixm(iM44136zyhKqkFVOX2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.mo44126zyhKq(zzfhVar.m44253RSAaYb(i2));
            i2++;
        }
    }
}
