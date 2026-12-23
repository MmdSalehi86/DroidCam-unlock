package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzxy implements zzxi, zzxh {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzzn f45104zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean[] f45106EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzxh f45108jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzxi[] f45109hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ArrayList f45103RSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final HashMap f45107LdHgwGPDjtfZsNJM = new HashMap();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzze f45105ZsNJMlCixm = new zzwu(zzgwm.m37552EcrQTnpuWeU(), zzgwm.m37552EcrQTnpuWeU());

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final IdentityHashMap f45102VOXoBRSAa = new IdentityHashMap();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzxi[] f45101lCixm = new zzxi[0];

    public zzxy(zzwv zzwvVar, long[] jArr, zzxi... zzxiVarArr) {
        this.f45109hKqkFVOX = zzxiVarArr;
        this.f45106EcrQTnpuWeUz = new boolean[zzxiVarArr.length];
        for (int i = 0; i < zzxiVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.f45106EcrQTnpuWeUz[i] = true;
                this.f45109hKqkFVOX[i] = new zzzk(zzxiVarArr[i], j);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    public final void zzc() {
        int i = 0;
        while (true) {
            zzxi[] zzxiVarArr = this.f45109hKqkFVOX;
            if (i >= zzxiVarArr.length) {
                return;
            }
            zzxiVarArr[i].zzc();
            i++;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzxi m41264EcrQTnpuWeUzy(int i) {
        return this.f45106EcrQTnpuWeUz[i] ? ((zzzk) this.f45109hKqkFVOX[i]).m41382EcrQTnpuWeUzy() : this.f45109hKqkFVOX[i];
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo40279RSAaYb(zzxi zzxiVar) {
        ArrayList arrayList = this.f45103RSAaY;
        arrayList.remove(zzxiVar);
        if (arrayList.isEmpty()) {
            zzxi[] zzxiVarArr = this.f45109hKqkFVOX;
            int i = 0;
            for (zzxi zzxiVar2 : zzxiVarArr) {
                i += zzxiVar2.mo41216qkFVOXoBRSAaY().f45290zyhKqkFVOX;
            }
            zzbg[] zzbgVarArr = new zzbg[i];
            int i2 = 0;
            for (int i3 = 0; i3 < zzxiVarArr.length; i3++) {
                zzzn zzznVarMo41216qkFVOXoBRSAaY = zzxiVarArr[i3].mo41216qkFVOXoBRSAaY();
                int i4 = zzznVarMo41216qkFVOXoBRSAaY.f45290zyhKqkFVOX;
                int i5 = 0;
                while (i5 < i4) {
                    zzbg zzbgVarM41386zyhKqkFVOX = zzznVarMo41216qkFVOXoBRSAaY.m41386zyhKqkFVOX(i5);
                    int i6 = zzbgVarM41386zyhKqkFVOX.f29292zyhKqkFVOX;
                    zzv[] zzvVarArr = new zzv[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        zzv zzvVarM31014zyhKqkFVOX = zzbgVarM41386zyhKqkFVOX.m31014zyhKqkFVOX(i7);
                        zzt zztVarM41078zyhKqkFVOX = zzvVarM31014zyhKqkFVOX.m41078zyhKqkFVOX();
                        String str = zzvVarM31014zyhKqkFVOX.f44860zyhKqkFVOX;
                        if (str == null) {
                            str = "";
                        }
                        zzxi[] zzxiVarArr2 = zzxiVarArr;
                        int i8 = i2;
                        StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 1 + str.length());
                        sb.append(i3);
                        sb.append(":");
                        sb.append(str);
                        zztVarM41078zyhKqkFVOX.m40843VOXoBRSAa(sb.toString());
                        String str2 = zzvVarM31014zyhKqkFVOX.f44863zyhKq;
                        if (str2 != null) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 1 + str2.length());
                            sb2.append(i3);
                            sb2.append(":");
                            sb2.append(str2);
                            zztVarM41078zyhKqkFVOX.m40840AaYbLdH(sb2.toString());
                        }
                        zzvVarArr[i7] = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
                        i7++;
                        zzxiVarArr = zzxiVarArr2;
                        i2 = i8;
                    }
                    zzxi[] zzxiVarArr3 = zzxiVarArr;
                    int i9 = i2;
                    String str3 = zzbgVarM41386zyhKqkFVOX.f29289EcrQTnpuWeUzy;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i3).length() + 1 + String.valueOf(str3).length());
                    sb3.append(i3);
                    sb3.append(":");
                    sb3.append(str3);
                    zzbg zzbgVar = new zzbg(sb3.toString(), zzvVarArr);
                    this.f45107LdHgwGPDjtfZsNJM.put(zzbgVar, zzbgVarM41386zyhKqkFVOX);
                    i2 = i9 + 1;
                    zzbgVarArr[i9] = zzbgVar;
                    i5++;
                    zzxiVarArr = zzxiVarArr3;
                }
            }
            this.f45104zyhKqkFVO = new zzzn(zzbgVarArr);
            zzxh zzxhVar = this.f45108jtfZsNJMlC;
            zzxhVar.getClass();
            zzxhVar.mo40279RSAaYb(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo41206fZsNJMl(long j, boolean z) {
        for (zzxi zzxiVar : this.f45101lCixm) {
            zzxiVar.mo41206fZsNJMl(j, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final long mo41207lCixm() {
        return this.f45105ZsNJMlCixm.mo41207lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final long mo41210ixm(zzaba[] zzabaVarArr, boolean[] zArr, zzzc[] zzzcVarArr, boolean[] zArr2, long j) {
        int length;
        int length2 = zzabaVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i = 0;
        int i2 = 0;
        while (true) {
            length = zzabaVarArr.length;
            if (i2 >= length) {
                break;
            }
            zzzc zzzcVar = zzzcVarArr[i2];
            Integer num = zzzcVar == null ? null : (Integer) this.f45102VOXoBRSAa.get(zzzcVar);
            iArr[i2] = num == null ? -1 : num.intValue();
            zzaba zzabaVar = zzabaVarArr[i2];
            if (zzabaVar != null) {
                String str = zzabaVar.mo28950zyhKqkFVOX().f29289EcrQTnpuWeUzy;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        IdentityHashMap identityHashMap = this.f45102VOXoBRSAa;
        identityHashMap.clear();
        zzxi[] zzxiVarArr = this.f45109hKqkFVOX;
        zzzc[] zzzcVarArr2 = new zzzc[length];
        zzzc[] zzzcVarArr3 = new zzzc[length];
        zzaba[] zzabaVarArr2 = new zzaba[length];
        ArrayList arrayList = new ArrayList(zzxiVarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < zzxiVarArr.length) {
            int i4 = i;
            while (i4 < zzabaVarArr.length) {
                zzzcVarArr3[i4] = iArr[i4] == i3 ? zzzcVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    zzaba zzabaVar2 = zzabaVarArr[i4];
                    zzabaVar2.getClass();
                    zzbg zzbgVar = (zzbg) this.f45107LdHgwGPDjtfZsNJM.get(zzabaVar2.mo28950zyhKqkFVOX());
                    zzbgVar.getClass();
                    zzabaVarArr2[i4] = new zzxx(zzabaVar2, zzbgVar);
                } else {
                    zzabaVarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr2;
            }
            int[] iArr3 = iArr2;
            ArrayList arrayList2 = arrayList;
            int i5 = i3;
            long jMo41210ixm = zzxiVarArr[i3].mo41210ixm(zzabaVarArr2, zArr, zzzcVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jMo41210ixm;
            } else if (jMo41210ixm != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < zzabaVarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    zzzc zzzcVar2 = zzzcVarArr3[i6];
                    zzzcVar2.getClass();
                    zzzcVarArr2[i6] = zzzcVar2;
                    identityHashMap.put(zzzcVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    zzgtj.m37382lCixm(zzzcVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList2.add(zzxiVarArr[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            iArr2 = iArr3;
            i = 0;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(zzzcVarArr2, i7, zzzcVarArr, i7, length);
        this.f45101lCixm = (zzxi[]) arrayList3.toArray(new zzxi[i7]);
        this.f45105ZsNJMlCixm = new zzwu(arrayList3, zzgxm.m37615ixm(arrayList3, new zzgta() { // from class: com.google.android.gms.internal.ads.zzxw
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return ((zzxi) obj).mo41216qkFVOXoBRSAaY().m41385ixm();
            }
        }));
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo41211ixm(long j) {
        this.f45105ZsNJMlCixm.mo41211ixm(j);
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final /* bridge */ /* synthetic */ void mo40315puWeUzyhK(zzze zzzeVar) {
        zzxh zzxhVar = this.f45108jtfZsNJMlC;
        zzxhVar.getClass();
        zzxhVar.mo40315puWeUzyhK(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo41212zyhKqkFVOX(zzma zzmaVar) {
        ArrayList arrayList = this.f45103RSAaY;
        if (arrayList.isEmpty()) {
            return this.f45105ZsNJMlCixm.mo41212zyhKqkFVOX(zzmaVar);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzxi) arrayList.get(i)).mo41212zyhKqkFVOX(zzmaVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final long mo41213YbLdHgwGPDjtfZsN() {
        return this.f45105ZsNJMlCixm.mo41213YbLdHgwGPDjtfZsN();
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo41214zyhKq() {
        return this.f45105ZsNJMlCixm.mo41214zyhKq();
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final long mo41215jtfZsNJMlC() {
        long j = -9223372036854775807L;
        for (zzxi zzxiVar : this.f45101lCixm) {
            long jMo41215jtfZsNJMlC = zzxiVar.mo41215jtfZsNJMlC();
            if (jMo41215jtfZsNJMlC == -9223372036854775807L) {
                if (j != -9223372036854775807L && zzxiVar.mo41217OXoBRSAaYbL(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (zzxi zzxiVar2 : this.f45101lCixm) {
                    if (zzxiVar2 == zzxiVar) {
                        break;
                    }
                    if (zzxiVar2.mo41217OXoBRSAaYbL(jMo41215jtfZsNJMlC) != jMo41215jtfZsNJMlC) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jMo41215jtfZsNJMlC;
            } else if (jMo41215jtfZsNJMlC != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final zzzn mo41216qkFVOXoBRSAaY() {
        zzzn zzznVar = this.f45104zyhKqkFVO;
        zzznVar.getClass();
        return zzznVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final long mo41217OXoBRSAaYbL(long j) {
        long jMo41217OXoBRSAaYbL = this.f45101lCixm[0].mo41217OXoBRSAaYbL(j);
        int i = 1;
        while (true) {
            zzxi[] zzxiVarArr = this.f45101lCixm;
            if (i >= zzxiVarArr.length) {
                return jMo41217OXoBRSAaYbL;
            }
            if (zzxiVarArr[i].mo41217OXoBRSAaYbL(jMo41217OXoBRSAaYbL) != jMo41217OXoBRSAaYbL) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final long mo41218zyhKqkFVOX(long j, zzni zzniVar) {
        zzxi[] zzxiVarArr = this.f45101lCixm;
        return (zzxiVarArr.length > 0 ? zzxiVarArr[0] : this.f45109hKqkFVOX[0]).mo41218zyhKqkFVOX(j, zzniVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo41219oBRSAaY(zzxh zzxhVar, long j) {
        this.f45108jtfZsNJMlC = zzxhVar;
        ArrayList arrayList = this.f45103RSAaY;
        zzxi[] zzxiVarArr = this.f45109hKqkFVOX;
        Collections.addAll(arrayList, zzxiVarArr);
        for (zzxi zzxiVar : zzxiVarArr) {
            zzxiVar.mo41219oBRSAaY(this, j);
        }
    }
}
