package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzibw extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final Comparator f43268ZsNJMlCixm = new zzibp();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzibt f43269lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzibv f43270VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f43271RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzibr f43272zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f43273EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f43274LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzibv f43275jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparator f43276hKqkFVOX;

    public zzibw() {
        this(f43268ZsNJMlCixm, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f43270VOXoBRSAa = null;
        this.f43271RSAaY = 0;
        this.f43274LdHgwGPDjtfZsNJM++;
        zzibv zzibvVar = this.f43275jtfZsNJMlC;
        zzibvVar.f43265LdHgwGPDjtfZsNJM = zzibvVar;
        zzibvVar.f43261RSAaY = zzibvVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return m39213EcrQTnpuWeUzy(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzibr zzibrVar = this.f43272zyhKqkFVO;
        if (zzibrVar != null) {
            return zzibrVar;
        }
        zzibr zzibrVar2 = new zzibr(this);
        this.f43272zyhKqkFVO = zzibrVar2;
        return zzibrVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzibv zzibvVarM39213EcrQTnpuWeUzy = m39213EcrQTnpuWeUzy(obj);
        if (zzibvVarM39213EcrQTnpuWeUzy != null) {
            return zzibvVarM39213EcrQTnpuWeUzy.f43259lCixm;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzibt zzibtVar = this.f43269lCixm;
        if (zzibtVar != null) {
            return zzibtVar;
        }
        zzibt zzibtVar2 = new zzibt(this);
        this.f43269lCixm = zzibtVar2;
        return zzibtVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f43273EcrQTnpuWeUz) {
            throw new NullPointerException("value == null");
        }
        zzibv zzibvVarM39218zyhKqkFVOX = m39218zyhKqkFVOX(obj, true);
        Object obj3 = zzibvVarM39218zyhKqkFVOX.f43259lCixm;
        zzibvVarM39218zyhKqkFVOX.f43259lCixm = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzibv zzibvVarM39221oBRSAaY = m39221oBRSAaY(obj);
        if (zzibvVarM39221oBRSAaY != null) {
            return zzibvVarM39221oBRSAaY.f43259lCixm;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f43271RSAaY;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzibv m39213EcrQTnpuWeUzy(Object obj) {
        if (obj != null) {
            try {
                return m39218zyhKqkFVOX(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39214RSAaYb(zzibv zzibvVar, boolean z) {
        zzibv zzibvVar2;
        zzibv zzibvVar3;
        int i;
        if (z) {
            zzibv zzibvVar4 = zzibvVar.f43265LdHgwGPDjtfZsNJM;
            zzibvVar4.f43261RSAaY = zzibvVar.f43261RSAaY;
            zzibvVar.f43261RSAaY.f43265LdHgwGPDjtfZsNJM = zzibvVar4;
        }
        zzibv zzibvVar5 = zzibvVar.f43264EcrQTnpuWeUz;
        zzibv zzibvVar6 = zzibvVar.f43260VOXoBRSAa;
        zzibv zzibvVar7 = zzibvVar.f43267hKqkFVOX;
        int i2 = 0;
        if (zzibvVar5 == null || zzibvVar6 == null) {
            if (zzibvVar5 != null) {
                m39219jtfZsNJMlC(zzibvVar, zzibvVar5);
                zzibvVar.f43264EcrQTnpuWeUz = null;
            } else if (zzibvVar6 != null) {
                m39219jtfZsNJMlC(zzibvVar, zzibvVar6);
                zzibvVar.f43260VOXoBRSAa = null;
            } else {
                m39219jtfZsNJMlC(zzibvVar, null);
            }
            m39220qkFVOXoBRSAaY(zzibvVar7, false);
            this.f43271RSAaY--;
            this.f43274LdHgwGPDjtfZsNJM++;
            return;
        }
        if (zzibvVar5.f43263ZsNJMlCixm > zzibvVar6.f43263ZsNJMlCixm) {
            do {
                zzibvVar3 = zzibvVar5;
                zzibvVar5 = zzibvVar5.f43260VOXoBRSAa;
            } while (zzibvVar5 != null);
        } else {
            do {
                zzibvVar2 = zzibvVar6;
                zzibvVar6 = zzibvVar6.f43264EcrQTnpuWeUz;
            } while (zzibvVar6 != null);
            zzibvVar3 = zzibvVar2;
        }
        m39214RSAaYb(zzibvVar3, false);
        zzibv zzibvVar8 = zzibvVar.f43264EcrQTnpuWeUz;
        if (zzibvVar8 != null) {
            i = zzibvVar8.f43263ZsNJMlCixm;
            zzibvVar3.f43264EcrQTnpuWeUz = zzibvVar8;
            zzibvVar8.f43267hKqkFVOX = zzibvVar3;
            zzibvVar.f43264EcrQTnpuWeUz = null;
        } else {
            i = 0;
        }
        zzibv zzibvVar9 = zzibvVar.f43260VOXoBRSAa;
        if (zzibvVar9 != null) {
            i2 = zzibvVar9.f43263ZsNJMlCixm;
            zzibvVar3.f43260VOXoBRSAa = zzibvVar9;
            zzibvVar9.f43267hKqkFVOX = zzibvVar3;
            zzibvVar.f43260VOXoBRSAa = null;
        }
        zzibvVar3.f43263ZsNJMlCixm = Math.max(i, i2) + 1;
        m39219jtfZsNJMlC(zzibvVar, zzibvVar3);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m39215lCixm(zzibv zzibvVar) {
        zzibv zzibvVar2 = zzibvVar.f43264EcrQTnpuWeUz;
        zzibv zzibvVar3 = zzibvVar.f43260VOXoBRSAa;
        zzibv zzibvVar4 = zzibvVar2.f43264EcrQTnpuWeUz;
        zzibv zzibvVar5 = zzibvVar2.f43260VOXoBRSAa;
        zzibvVar.f43264EcrQTnpuWeUz = zzibvVar5;
        if (zzibvVar5 != null) {
            zzibvVar5.f43267hKqkFVOX = zzibvVar;
        }
        m39219jtfZsNJMlC(zzibvVar, zzibvVar2);
        zzibvVar2.f43260VOXoBRSAa = zzibvVar;
        zzibvVar.f43267hKqkFVOX = zzibvVar2;
        int iMax = Math.max(zzibvVar3 != null ? zzibvVar3.f43263ZsNJMlCixm : 0, zzibvVar5 != null ? zzibvVar5.f43263ZsNJMlCixm : 0) + 1;
        zzibvVar.f43263ZsNJMlCixm = iMax;
        zzibvVar2.f43263ZsNJMlCixm = Math.max(iMax, zzibvVar4 != null ? zzibvVar4.f43263ZsNJMlCixm : 0) + 1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzibv m39216ixm(Map.Entry entry) {
        zzibv zzibvVarM39213EcrQTnpuWeUzy = m39213EcrQTnpuWeUzy(entry.getKey());
        if (zzibvVarM39213EcrQTnpuWeUzy == null || !Objects.equals(zzibvVarM39213EcrQTnpuWeUzy.f43259lCixm, entry.getValue())) {
            return null;
        }
        return zzibvVarM39213EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m39217puWeUzyhK(zzibv zzibvVar) {
        zzibv zzibvVar2 = zzibvVar.f43264EcrQTnpuWeUz;
        zzibv zzibvVar3 = zzibvVar.f43260VOXoBRSAa;
        zzibv zzibvVar4 = zzibvVar3.f43264EcrQTnpuWeUz;
        zzibv zzibvVar5 = zzibvVar3.f43260VOXoBRSAa;
        zzibvVar.f43260VOXoBRSAa = zzibvVar4;
        if (zzibvVar4 != null) {
            zzibvVar4.f43267hKqkFVOX = zzibvVar;
        }
        m39219jtfZsNJMlC(zzibvVar, zzibvVar3);
        zzibvVar3.f43264EcrQTnpuWeUz = zzibvVar;
        zzibvVar.f43267hKqkFVOX = zzibvVar3;
        int iMax = Math.max(zzibvVar2 != null ? zzibvVar2.f43263ZsNJMlCixm : 0, zzibvVar4 != null ? zzibvVar4.f43263ZsNJMlCixm : 0) + 1;
        zzibvVar.f43263ZsNJMlCixm = iMax;
        zzibvVar3.f43263ZsNJMlCixm = Math.max(iMax, zzibvVar5 != null ? zzibvVar5.f43263ZsNJMlCixm : 0) + 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzibv m39218zyhKqkFVOX(Object obj, boolean z) {
        int iCompareTo;
        zzibv zzibvVar;
        Comparator comparator = this.f43276hKqkFVOX;
        zzibv zzibvVar2 = this.f43270VOXoBRSAa;
        if (zzibvVar2 != null) {
            Comparable comparable = comparator == f43268ZsNJMlCixm ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(zzibvVar2.f43266jtfZsNJMlC) : comparator.compare(obj, zzibvVar2.f43266jtfZsNJMlC);
                if (iCompareTo == 0) {
                    return zzibvVar2;
                }
                zzibv zzibvVar3 = iCompareTo < 0 ? zzibvVar2.f43264EcrQTnpuWeUz : zzibvVar2.f43260VOXoBRSAa;
                if (zzibvVar3 == null) {
                    break;
                }
                zzibvVar2 = zzibvVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        zzibv zzibvVar4 = this.f43275jtfZsNJMlC;
        if (zzibvVar2 != null) {
            zzibv zzibvVar5 = zzibvVar2;
            zzibvVar = new zzibv(this.f43273EcrQTnpuWeUz, zzibvVar5, obj, zzibvVar4, zzibvVar4.f43265LdHgwGPDjtfZsNJM);
            if (i < 0) {
                zzibvVar5.f43264EcrQTnpuWeUz = zzibvVar;
            } else {
                zzibvVar5.f43260VOXoBRSAa = zzibvVar;
            }
            m39220qkFVOXoBRSAaY(zzibvVar5, true);
        } else {
            if (comparator == f43268ZsNJMlCixm && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            zzibvVar = new zzibv(this.f43273EcrQTnpuWeUz, null, obj, zzibvVar4, zzibvVar4.f43265LdHgwGPDjtfZsNJM);
            this.f43270VOXoBRSAa = zzibvVar;
        }
        this.f43271RSAaY++;
        this.f43274LdHgwGPDjtfZsNJM++;
        return zzibvVar;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m39219jtfZsNJMlC(zzibv zzibvVar, zzibv zzibvVar2) {
        zzibv zzibvVar3 = zzibvVar.f43267hKqkFVOX;
        zzibvVar.f43267hKqkFVOX = null;
        if (zzibvVar2 != null) {
            zzibvVar2.f43267hKqkFVOX = zzibvVar3;
        }
        if (zzibvVar3 == null) {
            this.f43270VOXoBRSAa = zzibvVar2;
        } else if (zzibvVar3.f43264EcrQTnpuWeUz == zzibvVar) {
            zzibvVar3.f43264EcrQTnpuWeUz = zzibvVar2;
        } else {
            zzibvVar3.f43260VOXoBRSAa = zzibvVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0080 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39220qkFVOXoBRSAaY(zzibv zzibvVar, boolean z) {
        while (zzibvVar != null) {
            zzibv zzibvVar2 = zzibvVar.f43264EcrQTnpuWeUz;
            zzibv zzibvVar3 = zzibvVar.f43260VOXoBRSAa;
            boolean z2 = false;
            int i = zzibvVar2 != null ? zzibvVar2.f43263ZsNJMlCixm : 0;
            int i2 = zzibvVar3 != null ? zzibvVar3.f43263ZsNJMlCixm : 0;
            int i3 = i - i2;
            boolean z3 = true;
            if (i3 == -2) {
                zzibv zzibvVar4 = zzibvVar3.f43264EcrQTnpuWeUz;
                zzibv zzibvVar5 = zzibvVar3.f43260VOXoBRSAa;
                int i4 = (zzibvVar4 != null ? zzibvVar4.f43263ZsNJMlCixm : 0) - (zzibvVar5 != null ? zzibvVar5.f43263ZsNJMlCixm : 0);
                if (i4 != -1) {
                    if (i4 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    m39215lCixm(zzibvVar3);
                    m39217puWeUzyhK(zzibvVar);
                    if (z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                m39217puWeUzyhK(zzibvVar);
                z3 = z2;
                if (z3) {
                    return;
                }
            } else if (i3 == 2) {
                zzibv zzibvVar6 = zzibvVar2.f43264EcrQTnpuWeUz;
                zzibv zzibvVar7 = zzibvVar2.f43260VOXoBRSAa;
                int i5 = (zzibvVar6 != null ? zzibvVar6.f43263ZsNJMlCixm : 0) - (zzibvVar7 != null ? zzibvVar7.f43263ZsNJMlCixm : 0);
                if (i5 != 1) {
                    if (i5 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    m39217puWeUzyhK(zzibvVar2);
                    m39215lCixm(zzibvVar);
                    if (z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                m39215lCixm(zzibvVar);
                z3 = z2;
                if (z3) {
                    return;
                }
            } else if (i3 == 0) {
                zzibvVar.f43263ZsNJMlCixm = i + 1;
                if (z) {
                    return;
                }
            } else {
                zzibvVar.f43263ZsNJMlCixm = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            zzibvVar = zzibvVar.f43267hKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzibv m39221oBRSAaY(Object obj) {
        zzibv zzibvVarM39213EcrQTnpuWeUzy = m39213EcrQTnpuWeUzy(obj);
        if (zzibvVarM39213EcrQTnpuWeUzy != null) {
            m39214RSAaYb(zzibvVarM39213EcrQTnpuWeUzy, true);
        }
        return zzibvVarM39213EcrQTnpuWeUzy;
    }

    public zzibw(Comparator comparator, boolean z) {
        this.f43271RSAaY = 0;
        this.f43274LdHgwGPDjtfZsNJM = 0;
        this.f43276hKqkFVOX = comparator;
        this.f43273EcrQTnpuWeUz = z;
        this.f43275jtfZsNJMlC = new zzibv(z);
    }

    public zzibw(boolean z) {
        this(f43268ZsNJMlCixm, false);
    }
}
