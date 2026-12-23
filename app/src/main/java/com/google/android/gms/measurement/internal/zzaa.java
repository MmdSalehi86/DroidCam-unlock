package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzpq;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaa extends zzab {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzad f47641puWeUzyhK;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzff f47642qkFVOXoBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzad zzadVar, String str, int i, com.google.android.gms.internal.measurement.zzff zzffVar) {
        super(str, i);
        Objects.requireNonNull(zzadVar);
        this.f47641puWeUzyhK = zzadVar;
        this.f47642qkFVOXoBRSAaY = zzffVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzab
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo44643EcrQTnpuWeUzy() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzab
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo44644ixm() {
        return this.f47642qkFVOXoBRSAaY.m42419OXoBRS();
    }

    @Override // com.google.android.gms.measurement.internal.zzab
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo44645zyhKqkFVOX() {
        return this.f47642qkFVOXoBRSAaY.m42421EcrQTnpuWeU();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0285  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
    /* JADX WARN: Code duplicated, block: B:107:0x0299  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x030a A[EDGE_INSN: B:121:0x030a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121]] */
    /* JADX WARN: Code duplicated, block: B:122:0x032a A[EDGE_INSN: B:122:0x032a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x034a A[EDGE_INSN: B:176:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x034a A[EDGE_INSN: B:178:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x034a A[EDGE_INSN: B:187:0x034a->B:124:0x034a BREAK  A[LOOP:0: B:40:0x00f4->B:45:0x0121], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121 A[LOOP:0: B:40:0x00f4->B:45:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0201  */
    /* JADX WARN: Code duplicated, block: B:86:0x022e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0240  */
    /* JADX WARN: Code duplicated, block: B:97:0x0273  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m44646YbLdHgwGPDjtfZsN(Long l, Long l2, com.google.android.gms.internal.measurement.zzhs zzhsVar, long j, zzbc zzbcVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        ArrayMap arrayMap;
        Iterator it2;
        Iterator it3;
        com.google.android.gms.internal.measurement.zzfh zzfhVar;
        boolean z2;
        String strM42435xb13f1487;
        V v;
        Boolean boolM44652qkFVOXoBRSAaY;
        Boolean boolM44650puWeUzyhK;
        String str;
        Boolean boolM44649lCixm;
        com.google.android.gms.internal.measurement.zzhw zzhwVar;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.zzfh zzfhVar2;
        zzpq.m43819zyhKqkFVOX();
        zzad zzadVar = this.f47641puWeUzyhK;
        zzib zzibVar = zzadVar.f48345zyhKqkFVOX;
        zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
        String str2 = this.f47646zyhKqkFVOX;
        boolean zM44673EcrQTnpuWeU = zzalVarM45141sNJMlCixm.m44673EcrQTnpuWeU(str2, zzfx.f47964EcrQTnpuWeUzyhK);
        com.google.android.gms.internal.measurement.zzff zzffVar = this.f47642qkFVOXoBRSAaY;
        long j2 = zzffVar.m42425YbLdHgwGPDjtfZsN() ? zzbcVar.f47753oBRSAaY : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(zzibVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44909RSAaYb("Evaluating filter. audience, filter, event", Integer.valueOf(this.f47643EcrQTnpuWeUzy), zzffVar.m42417lCixm() ? Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()) : null, zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(zzffVar.m42427Cixm()));
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Filter definition", zzadVar.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45577OXoBRSAa(zzffVar));
        }
        if (!zzffVar.m42417lCixm() || zzffVar.m42421EcrQTnpuWeU() > 256) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Invalid event filter ID. appId, id", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), String.valueOf(zzffVar.m42417lCixm() ? Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()) : null));
            return false;
        }
        Object[] objArr = zzffVar.m42430VOXoBRSAaYb() || zzffVar.m42426sNJMlCixm() || zzffVar.m42425YbLdHgwGPDjtfZsN();
        if (z && objArr != true) {
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f47643EcrQTnpuWeUzy), zzffVar.m42417lCixm() ? Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()) : null);
            return true;
        }
        String strM42729XoBRSAaYbLdHgw = zzhsVar.m42729XoBRSAaYbLdHgw();
        if (!zzffVar.m42419OXoBRS()) {
            hashSet = new HashSet();
            it = zzffVar.m42422XoBRSAaYbLdHgw().iterator();
            while (true) {
                if (it.hasNext()) {
                    arrayMap = new ArrayMap();
                    it2 = zzhsVar.m42724lCixm().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = zzffVar.m42422XoBRSAaYbLdHgw().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                zzfhVar = (com.google.android.gms.internal.measurement.zzfh) it3.next();
                                if (zzfhVar.m42439eUzyhK() || !zzfhVar.m42442YbLdHgw()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strM42435xb13f1487 = zzfhVar.m42435xb13f1487();
                                if (strM42435xb13f1487.isEmpty()) {
                                    v = arrayMap.get(strM42435xb13f1487);
                                    if (v instanceof Long) {
                                        if (v instanceof Double) {
                                            if (v instanceof String) {
                                                if (v == 0) {
                                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unknown param type. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                    break;
                                                }
                                                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Missing param for filter. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (zzfhVar.m42434lCixm()) {
                                                if (zzfhVar.m42441Cixm()) {
                                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No filter for String param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                    break;
                                                }
                                                str = (String) v;
                                                if (zzpj.m45548xb13f1487(str)) {
                                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Invalid param value for number filter. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                    break;
                                                }
                                                boolM44649lCixm = zzab.m44649lCixm(str, zzfhVar.m42438XoBRSAaYbLdHgw());
                                            } else {
                                                boolM44649lCixm = zzab.m44651jtfZsNJMlC((String) v, zzfhVar.m42437EcrQTnpuWeU(), zzibVar.mo45150zyhKqkFVOX());
                                            }
                                            if (boolM44649lCixm != null) {
                                                break;
                                            }
                                            if (boolM44649lCixm.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        } else {
                                            if (zzfhVar.m42441Cixm()) {
                                                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No number filter for double param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                break;
                                            }
                                            boolM44650puWeUzyhK = zzab.m44650puWeUzyhK(((Double) v).doubleValue(), zzfhVar.m42438XoBRSAaYbLdHgw());
                                            if (boolM44650puWeUzyhK != null) {
                                                break;
                                            }
                                            if (boolM44650puWeUzyhK.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (zzfhVar.m42441Cixm()) {
                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No number filter for long param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                            break;
                                        }
                                        boolM44652qkFVOXoBRSAaY = zzab.m44652qkFVOXoBRSAaY(((Long) v).longValue(), zzfhVar.m42438XoBRSAaYbLdHgw());
                                        if (boolM44652qkFVOXoBRSAaY != null) {
                                            break;
                                        }
                                        if (boolM44652qkFVOXoBRSAaY.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Event has empty param name. event", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw));
                                    break;
                                }
                            }
                        } else {
                            zzhwVar = (com.google.android.gms.internal.measurement.zzhw) it2.next();
                            if (!hashSet.contains(zzhwVar.m42769EcrQTnpuWeU())) {
                                if (zzhwVar.m42772eUzyhK()) {
                                    if (zzhwVar.m42783VOXoBRSAaYb()) {
                                        if (zzhwVar.m42777Cixm()) {
                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unknown value for param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(zzhwVar.m42769EcrQTnpuWeU()));
                                            break;
                                        }
                                        arrayMap.put(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42771XoBRSAaYbLdHgw());
                                    } else {
                                        String strM42769EcrQTnpuWeU = zzhwVar.m42769EcrQTnpuWeU();
                                        if (zzhwVar.m42783VOXoBRSAaYb()) {
                                            dValueOf = Double.valueOf(zzhwVar.m42776sNJMlCixm());
                                        } else {
                                            dValueOf = null;
                                        }
                                        arrayMap.put(strM42769EcrQTnpuWeU, dValueOf);
                                    }
                                } else {
                                    String strM42769EcrQTnpuWeU2 = zzhwVar.m42769EcrQTnpuWeU();
                                    if (zzhwVar.m42772eUzyhK()) {
                                        lValueOf = Long.valueOf(zzhwVar.m42779YbLdHgw());
                                    } else {
                                        lValueOf = null;
                                    }
                                    arrayMap.put(strM42769EcrQTnpuWeU2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    zzfhVar2 = (com.google.android.gms.internal.measurement.zzfh) it.next();
                    if (zzfhVar2.m42435xb13f1487().isEmpty()) {
                        zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("null or empty param name in filter. event", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw));
                        break;
                    }
                    hashSet.add(zzfhVar2.m42435xb13f1487());
                }
            }
        } else {
            Boolean boolM44652qkFVOXoBRSAaY2 = zzab.m44652qkFVOXoBRSAaY(j2, zzffVar.m42418xb13f1487());
            if (boolM44652qkFVOXoBRSAaY2 != null) {
                if (boolM44652qkFVOXoBRSAaY2.booleanValue()) {
                    hashSet = new HashSet();
                    it = zzffVar.m42422XoBRSAaYbLdHgw().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            arrayMap = new ArrayMap();
                            it2 = zzhsVar.m42724lCixm().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = zzffVar.m42422XoBRSAaYbLdHgw().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        zzfhVar = (com.google.android.gms.internal.measurement.zzfh) it3.next();
                                        if (zzfhVar.m42439eUzyhK()) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        strM42435xb13f1487 = zzfhVar.m42435xb13f1487();
                                        if (strM42435xb13f1487.isEmpty()) {
                                            v = arrayMap.get(strM42435xb13f1487);
                                            if (v instanceof Long) {
                                                if (v instanceof Double) {
                                                    if (v instanceof String) {
                                                        if (v == 0) {
                                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unknown param type. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                            break;
                                                        }
                                                        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Missing param for filter. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    if (zzfhVar.m42434lCixm()) {
                                                        if (zzfhVar.m42441Cixm()) {
                                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No filter for String param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                            break;
                                                        }
                                                        str = (String) v;
                                                        if (zzpj.m45548xb13f1487(str)) {
                                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Invalid param value for number filter. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                            break;
                                                        }
                                                        boolM44649lCixm = zzab.m44649lCixm(str, zzfhVar.m42438XoBRSAaYbLdHgw());
                                                    } else {
                                                        boolM44649lCixm = zzab.m44651jtfZsNJMlC((String) v, zzfhVar.m42437EcrQTnpuWeU(), zzibVar.mo45150zyhKqkFVOX());
                                                    }
                                                    if (boolM44649lCixm != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolM44649lCixm.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else if (zzfhVar.m42441Cixm()) {
                                                    boolM44650puWeUzyhK = zzab.m44650puWeUzyhK(((Double) v).doubleValue(), zzfhVar.m42438XoBRSAaYbLdHgw());
                                                    if (boolM44650puWeUzyhK != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolM44650puWeUzyhK.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                } else {
                                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No number filter for double param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                    break;
                                                }
                                            } else if (zzfhVar.m42441Cixm()) {
                                                boolM44652qkFVOXoBRSAaY = zzab.m44652qkFVOXoBRSAaY(((Long) v).longValue(), zzfhVar.m42438XoBRSAaYbLdHgw());
                                                if (boolM44652qkFVOXoBRSAaY != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolM44652qkFVOXoBRSAaY.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("No number filter for long param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(strM42435xb13f1487));
                                                break;
                                            }
                                        } else {
                                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Event has empty param name. event", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw));
                                            break;
                                        }
                                    }
                                } else {
                                    zzhwVar = (com.google.android.gms.internal.measurement.zzhw) it2.next();
                                    if (!hashSet.contains(zzhwVar.m42769EcrQTnpuWeU())) {
                                        if (zzhwVar.m42772eUzyhK()) {
                                            if (zzhwVar.m42783VOXoBRSAaYb()) {
                                                if (zzhwVar.m42777Cixm()) {
                                                    zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unknown value for param. event, param", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw), zzibVar.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(zzhwVar.m42769EcrQTnpuWeU()));
                                                    break;
                                                }
                                                arrayMap.put(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42771XoBRSAaYbLdHgw());
                                            } else {
                                                String strM42769EcrQTnpuWeU3 = zzhwVar.m42769EcrQTnpuWeU();
                                                if (zzhwVar.m42783VOXoBRSAaYb()) {
                                                    dValueOf = Double.valueOf(zzhwVar.m42776sNJMlCixm());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                arrayMap.put(strM42769EcrQTnpuWeU3, dValueOf);
                                            }
                                        } else {
                                            String strM42769EcrQTnpuWeU4 = zzhwVar.m42769EcrQTnpuWeU();
                                            if (zzhwVar.m42772eUzyhK()) {
                                                lValueOf = Long.valueOf(zzhwVar.m42779YbLdHgw());
                                            } else {
                                                lValueOf = null;
                                            }
                                            arrayMap.put(strM42769EcrQTnpuWeU4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            zzfhVar2 = (com.google.android.gms.internal.measurement.zzfh) it.next();
                            if (zzfhVar2.m42435xb13f1487().isEmpty()) {
                                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("null or empty param name in filter. event", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(strM42729XoBRSAaYbLdHgw));
                                break;
                            }
                            hashSet.add(zzfhVar2.m42435xb13f1487());
                        }
                    }
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f47645ixm = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f47644RSAaYb = bool2;
        if (objArr != false && zzhsVar.m42730eUzyhK()) {
            Long lValueOf2 = Long.valueOf(zzhsVar.m42736YbLdHgw());
            if (zzffVar.m42426sNJMlCixm()) {
                if (zM44673EcrQTnpuWeU && zzffVar.m42419OXoBRS()) {
                    lValueOf2 = l;
                }
                this.f47647jtfZsNJMlC = lValueOf2;
            } else {
                if (zM44673EcrQTnpuWeU && zzffVar.m42419OXoBRS()) {
                    lValueOf2 = l2;
                }
                this.f47648oBRSAaY = lValueOf2;
            }
        }
        return true;
    }
}
