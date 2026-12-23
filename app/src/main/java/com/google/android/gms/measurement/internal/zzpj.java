package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC0616fH;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzql;
import com.google.android.gms.internal.measurement.zzqu;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpj extends zzor {
    public zzpj(zzpf zzpfVar) {
        super(zzpfVar);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final void m45547lCixm(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.zzfl zzflVar) {
        String str2;
        if (zzflVar == null) {
            return;
        }
        m45568hKqkFVOX(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzflVar.m42447lCixm()) {
            int iM42453YbLdHgwGPDjtfZsN = zzflVar.m42453YbLdHgwGPDjtfZsN();
            if (iM42453YbLdHgwGPDjtfZsN == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iM42453YbLdHgwGPDjtfZsN == 2) {
                str2 = "LESS_THAN";
            } else if (iM42453YbLdHgwGPDjtfZsN != 3) {
                str2 = iM42453YbLdHgwGPDjtfZsN != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            m45553zyhKqkFVO(sb, i, "comparison_type", str2);
        }
        if (zzflVar.m42450EcrQTnpuWeU()) {
            m45553zyhKqkFVO(sb, i, "match_as_float", Boolean.valueOf(zzflVar.m42454Cixm()));
        }
        if (zzflVar.m42451XoBRSAaYbLdHgw()) {
            m45553zyhKqkFVO(sb, i, "comparison_value", zzflVar.m42452eUzyhK());
        }
        if (zzflVar.m42455YbLdHgw()) {
            m45553zyhKqkFVO(sb, i, "min_comparison_value", zzflVar.m42449OXoBRS());
        }
        if (zzflVar.m42448xb13f1487()) {
            m45553zyhKqkFVO(sb, i, "max_comparison_value", zzflVar.m42456VOXoBRSAaYb());
        }
        m45568hKqkFVOX(sb, i);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static boolean m45548xb13f1487(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final boolean m45549EcrQTnpuWeU(zzbg zzbgVar, zzr zzrVar) {
        Preconditions.m28484qkFVOXoB(zzbgVar);
        Preconditions.m28484qkFVOXoB(zzrVar);
        return !TextUtils.isEmpty(zzrVar.f48878EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String m45550VOXoBRSAa(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static int m45551LdHgwGPDjtfZ(com.google.android.gms.internal.measurement.zzic zzicVar, String str) {
        for (int i = 0; i < zzicVar.m42904OXoBRSAaYbLdHg(); i++) {
            if (str.equals(zzicVar.m42823lCixm(i).m43148Cixm())) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object m45552RSAaY(com.google.android.gms.internal.measurement.zzhw zzhwVar) {
        if (zzhwVar.m42777Cixm()) {
            return zzhwVar.m42771XoBRSAaYbLdHgw();
        }
        if (zzhwVar.m42772eUzyhK()) {
            return Long.valueOf(zzhwVar.m42779YbLdHgw());
        }
        if (zzhwVar.m42783VOXoBRSAaYb()) {
            return Double.valueOf(zzhwVar.m42776sNJMlCixm());
        }
        if (zzhwVar.m42774YbLdHgwGPDjtfZsN() > 0) {
            return m45567tfZsNJMlCixm(zzhwVar.m42768zyhKq());
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final void m45553zyhKqkFVO(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        m45568hKqkFVOX(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final Object m45554lCixm(com.google.android.gms.internal.measurement.zzhs zzhsVar, String str) {
        com.google.android.gms.internal.measurement.zzhw zzhwVarM45562OXoBRSAaYbL = m45562OXoBRSAaYbL(zzhsVar, str);
        if (zzhwVarM45562OXoBRSAaYbL == null) {
            return null;
        }
        return m45552RSAaY(zzhwVarM45562OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final Map m45555DjtfZsNJMl(com.google.android.gms.internal.measurement.zzhs zzhsVar, String... strArr) {
        Object objM45552RSAaY;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.zzhw zzhwVar : zzhsVar.m42724lCixm()) {
            if (Arrays.asList(strArr).contains(zzhwVar.m42769EcrQTnpuWeU()) && (objM45552RSAaY = m45552RSAaY(zzhwVar)) != null) {
                map.put(zzhwVar.m42769EcrQTnpuWeU(), objM45552RSAaY);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final void m45556RSAaYbLdHgwGP(com.google.android.gms.internal.measurement.zzhr zzhrVar, String str, Object obj) {
        List listM42712sNJMlCixm = zzhrVar.m42712sNJMlCixm();
        int i = 0;
        while (true) {
            if (i >= listM42712sNJMlCixm.size()) {
                i = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.zzhw) listM42712sNJMlCixm.get(i)).m42769EcrQTnpuWeU())) {
                break;
            } else {
                i++;
            }
        }
        com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
        zzhvVarM42762Cixm.m42758AaYbLdHgwGPDjtfZ(str);
        zzhvVarM42762Cixm.m42759jtfZsNJMlC(((Long) obj).longValue());
        if (i >= 0) {
            zzhrVar.m42716LdHgwGPDjtfZsNJM(i, zzhvVarM42762Cixm);
        } else {
            zzhrVar.m42710zyhKqkFVO(zzhvVarM42762Cixm);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static List m45557sNJMlCixm(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final Map m45558ixm(com.google.android.gms.internal.measurement.zzhs zzhsVar, String str) {
        Object objM45552RSAaY;
        HashMap map = new HashMap();
        for (com.google.android.gms.internal.measurement.zzhw zzhwVar : zzhsVar.m42724lCixm()) {
            if (zzhwVar.m42769EcrQTnpuWeU().startsWith("gad_") && (objM45552RSAaY = m45552RSAaY(zzhwVar)) != null) {
                map.put(zzhwVar.m42769EcrQTnpuWeU(), objM45552RSAaY);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final void m45559EcrQTnpuWeUz(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final void m45560LdHgwGPDjtfZsNJM(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m45559EcrQTnpuWeUz(builder, str3, string, set);
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final Object m45561xm(com.google.android.gms.internal.measurement.zzhs zzhsVar, String str, Object obj) {
        Object objM45554lCixm = m45554lCixm(zzhsVar, str);
        return objM45554lCixm == null ? obj : objM45554lCixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final com.google.android.gms.internal.measurement.zzhw m45562OXoBRSAaYbL(com.google.android.gms.internal.measurement.zzhs zzhsVar, String str) {
        for (com.google.android.gms.internal.measurement.zzhw zzhwVar : zzhsVar.m42724lCixm()) {
            if (zzhwVar.m42769EcrQTnpuWeU().equals(str)) {
                return zzhwVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final Bundle m45563zyhKqkFVOX(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) it.next();
            String strM42769EcrQTnpuWeU = zzhwVar.m42769EcrQTnpuWeU();
            if (zzhwVar.m42783VOXoBRSAaYb()) {
                bundle.putDouble(strM42769EcrQTnpuWeU, zzhwVar.m42776sNJMlCixm());
            } else if (zzhwVar.m42767OXoBRS()) {
                bundle.putFloat(strM42769EcrQTnpuWeU, zzhwVar.m42766xb13f1487());
            } else if (zzhwVar.m42777Cixm()) {
                bundle.putString(strM42769EcrQTnpuWeU, zzhwVar.m42771XoBRSAaYbLdHgw());
            } else if (zzhwVar.m42772eUzyhK()) {
                bundle.putLong(strM42769EcrQTnpuWeU, zzhwVar.m42779YbLdHgw());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static boolean m45564VOXoBRSAaYb(List list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static com.google.android.gms.internal.measurement.zznk m45566Cixm(com.google.android.gms.internal.measurement.zznk zznkVar, byte[] bArr) {
        com.google.android.gms.internal.measurement.zzlq zzlqVarM43354zyhKqkFVOX = com.google.android.gms.internal.measurement.zzlq.m43354zyhKqkFVOX();
        return zzlqVarM43354zyhKqkFVOX != null ? zznkVar.mo43223OXoBRSAa(bArr, zzlqVarM43354zyhKqkFVOX) : zznkVar.mo43222ZsNJMlCixm(bArr);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static Bundle[] m45567tfZsNJMlCixm(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) it.next();
            if (zzhwVar != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.zzhw zzhwVar2 : zzhwVar.m42768zyhKq()) {
                    if (zzhwVar2.m42777Cixm()) {
                        bundle.putString(zzhwVar2.m42769EcrQTnpuWeU(), zzhwVar2.m42771XoBRSAaYbLdHgw());
                    } else if (zzhwVar2.m42772eUzyhK()) {
                        bundle.putLong(zzhwVar2.m42769EcrQTnpuWeU(), zzhwVar2.m42779YbLdHgw());
                    } else if (zzhwVar2.m42783VOXoBRSAaYb()) {
                        bundle.putDouble(zzhwVar2.m42769EcrQTnpuWeU(), zzhwVar2.m42776sNJMlCixm());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final void m45568hKqkFVOX(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final Parcelable m45569OXoBRS(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final List m45570zyhKq(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m45571EcrQTnpuWeU(com.google.android.gms.internal.measurement.zzhv zzhvVar, Object obj) {
        Preconditions.m28484qkFVOXoB(obj);
        zzhvVar.m42757LdHgwGPDjtfZsNJM();
        zzhvVar.m42752zyhKqkFVO();
        zzhvVar.m42749EcrQTnpuWeU();
        zzhvVar.m42756YbLdHgw();
        if (obj instanceof String) {
            zzhvVar.m42750VOXoBRSAa((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzhvVar.m42759jtfZsNJMlC(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzhvVar.m42748lCixm(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm2 = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
                    zzhvVarM42762Cixm2.m42758AaYbLdHgwGPDjtfZ(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        zzhvVarM42762Cixm2.m42759jtfZsNJMlC(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        zzhvVarM42762Cixm2.m42750VOXoBRSAa((String) obj2);
                    } else if (obj2 instanceof Double) {
                        zzhvVarM42762Cixm2.m42748lCixm(((Double) obj2).doubleValue());
                    }
                    zzhvVarM42762Cixm.m42751XoBRSAaYbLdHgw(zzhvVarM42762Cixm2);
                }
                if (zzhvVarM42762Cixm.m42755Cixm() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.zzhw) zzhvVarM42762Cixm.m43395ixm());
                }
            }
        }
        zzhvVar.m42753eUzyhK(arrayList);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzhs m45572XoBRSAaYbLdHgw(zzbb zzbbVar) {
        com.google.android.gms.internal.measurement.zzhr zzhrVarM42723zyhKq = com.google.android.gms.internal.measurement.zzhs.m42723zyhKq();
        zzhrVarM42723zyhKq.m42713sNJMlCixm(zzbbVar.f47742oBRSAaY);
        zzbe zzbeVar = zzbbVar.f47741jtfZsNJMlC;
        zzbd zzbdVar = new zzbd(zzbeVar);
        while (zzbdVar.hasNext()) {
            String next = zzbdVar.next();
            com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
            zzhvVarM42762Cixm.m42758AaYbLdHgwGPDjtfZ(next);
            Object objM44815x30d4d93a = zzbeVar.m44815x30d4d93a(next);
            Preconditions.m28484qkFVOXoB(objM44815x30d4d93a);
            m45571EcrQTnpuWeU(zzhvVarM42762Cixm, objM44815x30d4d93a);
            zzhrVarM42723zyhKq.m42710zyhKqkFVO(zzhvVarM42762Cixm);
        }
        String str = zzbbVar.f47739ixm;
        if (!TextUtils.isEmpty(str) && zzbeVar.m44815x30d4d93a("_o") == null) {
            com.google.android.gms.internal.measurement.zzhv zzhvVarM42762Cixm2 = com.google.android.gms.internal.measurement.zzhw.m42762Cixm();
            zzhvVarM42762Cixm2.m42758AaYbLdHgwGPDjtfZ("_o");
            zzhvVarM42762Cixm2.m42750VOXoBRSAa(str);
            zzhrVarM42723zyhKq.m42719jtfZsNJMlC((com.google.android.gms.internal.measurement.zzhw) zzhvVarM42762Cixm2.m43395ixm());
        }
        return (com.google.android.gms.internal.measurement.zzhs) zzhrVarM42723zyhKq.m43395ixm();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m45574ZsNJMlCixm(com.google.android.gms.internal.measurement.zzit zzitVar, Object obj) {
        Preconditions.m28484qkFVOXoB(obj);
        zzitVar.m43128VOXoBRSAa();
        zzitVar.m43133jtfZsNJMlC();
        zzitVar.m43127lCixm();
        if (obj instanceof String) {
            zzitVar.m43134hKqkFVOX((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzitVar.m43131LdHgwGPDjtfZsNJM(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzitVar.m43129zyhKqkFVO(((Double) obj).doubleValue());
        } else {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45575sNJMlCixm(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) it.next();
            if (zzhwVar != null) {
                m45568hKqkFVOX(sb, i2);
                sb.append("param {\n");
                m45553zyhKqkFVO(sb, i2, "name", zzhwVar.m42764lCixm() ? this.f48345zyhKqkFVOX.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(zzhwVar.m42769EcrQTnpuWeU()) : null);
                m45553zyhKqkFVO(sb, i2, "string_value", zzhwVar.m42777Cixm() ? zzhwVar.m42771XoBRSAaYbLdHgw() : null);
                m45553zyhKqkFVO(sb, i2, "int_value", zzhwVar.m42772eUzyhK() ? Long.valueOf(zzhwVar.m42779YbLdHgw()) : null);
                m45553zyhKqkFVO(sb, i2, "double_value", zzhwVar.m42783VOXoBRSAaYb() ? Double.valueOf(zzhwVar.m42776sNJMlCixm()) : null);
                if (zzhwVar.m42774YbLdHgwGPDjtfZsN() > 0) {
                    m45575sNJMlCixm(sb, i2, zzhwVar.m42768zyhKq());
                }
                m45568hKqkFVOX(sb, i2);
                sb.append("}\n");
            }
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final long m45576x6428a58a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m45586Cixm(str.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final String m45577OXoBRSAa(com.google.android.gms.internal.measurement.zzff zzffVar) {
        if (zzffVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (zzffVar.m42417lCixm()) {
            m45553zyhKqkFVO(sb, 0, "filter_id", Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()));
        }
        m45553zyhKqkFVO(sb, 0, "event_name", this.f48345zyhKqkFVOX.m45160jtfZsNJMlC().m44902zyhKqkFVOX(zzffVar.m42427Cixm()));
        String strM45550VOXoBRSAa = m45550VOXoBRSAa(zzffVar.m42430VOXoBRSAaYb(), zzffVar.m42426sNJMlCixm(), zzffVar.m42425YbLdHgwGPDjtfZsN());
        if (!strM45550VOXoBRSAa.isEmpty()) {
            m45553zyhKqkFVO(sb, 0, "filter_type", strM45550VOXoBRSAa);
        }
        if (zzffVar.m42419OXoBRS()) {
            m45547lCixm(sb, 1, "event_count_filter", zzffVar.m42418xb13f1487());
        }
        if (zzffVar.m42423eUzyhK() > 0) {
            sb.append("  filters {\n");
            Iterator it = zzffVar.m42422XoBRSAaYbLdHgw().iterator();
            while (it.hasNext()) {
                m45585AaYbLdHgwGPDjtfZ(sb, 2, (com.google.android.gms.internal.measurement.zzfh) it.next());
            }
        }
        m45568hKqkFVOX(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m45578YbLdHgwGPDjtfZsN(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() - j) > j2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzbg m45579qkFVOXoB(com.google.android.gms.internal.measurement.zzaa zzaaVar) {
        Object obj;
        Bundle bundleM45584zyhKq = m45584zyhKq(zzaaVar.m42259jtfZsNJMlC(), true);
        String string = (!bundleM45584zyhKq.containsKey("_o") || (obj = bundleM45584zyhKq.get("_o")) == null) ? "app" : obj.toString();
        String strM45205EcrQTnpuWeUzy = zzjl.m45205EcrQTnpuWeUzy(zzaaVar.m42255EcrQTnpuWeUzy());
        if (strM45205EcrQTnpuWeUzy == null) {
            strM45205EcrQTnpuWeUzy = zzaaVar.m42255EcrQTnpuWeUzy();
        }
        return new zzbg(strM45205EcrQTnpuWeUzy, new zzbe(bundleM45584zyhKq), string, zzaaVar.m42258zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzog m45580Cixm(String str, com.google.android.gms.internal.measurement.zzic zzicVar, com.google.android.gms.internal.measurement.zzhr zzhrVar, String str2) {
        int iIndexOf;
        zzql.m43856zyhKqkFVOX();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(str, zzfx.f47936TnpuWeUzyhK)) {
            return null;
        }
        long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        Set setM20295zyhKqkFVOX = AbstractC0616fH.m20295zyhKqkFVOX(zzibVar.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f48001oBRSAaYbLdHgwGPD).split(","));
        zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
        zzot zzotVarM45512Cixm = zzpfVar.m45512Cixm();
        String strM45087AaYbLdHgwGPDjtfZ = zzotVarM45512Cixm.f48736EcrQTnpuWeUzy.m45471puWeUzyh().m45087AaYbLdHgwGPDjtfZ(str);
        Uri.Builder builder = new Uri.Builder();
        zzib zzibVar2 = zzotVarM45512Cixm.f48345zyhKqkFVOX;
        builder.scheme(zzibVar2.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f47917AaYbLdH));
        if (TextUtils.isEmpty(strM45087AaYbLdHgwGPDjtfZ)) {
            builder.authority(zzibVar2.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f48002oBRSAaYb));
        } else {
            String strM44691LdHgwGPDjtfZsNJM = zzibVar2.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f48002oBRSAaYb);
            StringBuilder sb = new StringBuilder(String.valueOf(strM45087AaYbLdHgwGPDjtfZ).length() + 1 + String.valueOf(strM44691LdHgwGPDjtfZsNJM).length());
            sb.append(strM45087AaYbLdHgwGPDjtfZ);
            sb.append(".");
            sb.append(strM44691LdHgwGPDjtfZsNJM);
            builder.authority(sb.toString());
        }
        builder.path(zzibVar2.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f47955xm));
        m45559EcrQTnpuWeUz(builder, "gmp_app_id", zzicVar.m42866HgwGPDjtf(), setM20295zyhKqkFVOX);
        zzibVar.m45141sNJMlCixm().m44674VOXoBRSAa();
        m45559EcrQTnpuWeUz(builder, "gmp_version", String.valueOf(130000L), setM20295zyhKqkFVOX);
        String strM42884ixm = zzicVar.m42884ixm();
        zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
        zzfw zzfwVar = zzfx.f47957qkFVOXoBRSAaY;
        if (zzalVarM45141sNJMlCixm.m44673EcrQTnpuWeU(str, zzfwVar) && zzpfVar.m45471puWeUzyh().m45065OXoBRS(str)) {
            strM42884ixm = "";
        }
        m45559EcrQTnpuWeUz(builder, "app_instance_id", strM42884ixm, setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "rdid", zzicVar.m42896VOXoBRSAaYb(), setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "bundle_id", zzicVar.m42845XoBRSAaYbLdHgw(), setM20295zyhKqkFVOX);
        String strM42709XoBRSAaYbLdHgw = zzhrVar.m42709XoBRSAaYbLdHgw();
        String strM45206zyhKqkFVOX = zzjl.m45206zyhKqkFVOX(strM42709XoBRSAaYbLdHgw);
        if (true != TextUtils.isEmpty(strM45206zyhKqkFVOX)) {
            strM42709XoBRSAaYbLdHgw = strM45206zyhKqkFVOX;
        }
        m45559EcrQTnpuWeUz(builder, "app_event_name", strM42709XoBRSAaYbLdHgw, setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "app_version", String.valueOf(zzicVar.m42831LdHgwGPDj()), setM20295zyhKqkFVOX);
        String strM42840VOXoBRSAa = zzicVar.m42840VOXoBRSAa();
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(str, zzfwVar) && zzpfVar.m45471puWeUzyh().m45072eUzyhK(str) && !TextUtils.isEmpty(strM42840VOXoBRSAa) && (iIndexOf = strM42840VOXoBRSAa.indexOf(".")) != -1) {
            strM42840VOXoBRSAa = strM42840VOXoBRSAa.substring(0, iIndexOf);
        }
        m45559EcrQTnpuWeUz(builder, "os_version", strM42840VOXoBRSAa, setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "timestamp", String.valueOf(zzhrVar.m42706OXoBRS()), setM20295zyhKqkFVOX);
        if (zzicVar.m42863YbLdHgwGPDjtfZsN()) {
            m45559EcrQTnpuWeUz(builder, "lat", "1", setM20295zyhKqkFVOX);
        }
        m45559EcrQTnpuWeUz(builder, "privacy_sandbox_version", String.valueOf(zzicVar.m42819RSAaYbLdHg()), setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "trigger_uri_source", "1", setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "trigger_uri_timestamp", String.valueOf(jMo28736zyhKqkFVOX), setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "request_uuid", str2, setM20295zyhKqkFVOX);
        List<com.google.android.gms.internal.measurement.zzhw> listM42712sNJMlCixm = zzhrVar.m42712sNJMlCixm();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.zzhw zzhwVar : listM42712sNJMlCixm) {
            String strM42769EcrQTnpuWeU = zzhwVar.m42769EcrQTnpuWeU();
            if (zzhwVar.m42783VOXoBRSAaYb()) {
                bundle.putString(strM42769EcrQTnpuWeU, String.valueOf(zzhwVar.m42776sNJMlCixm()));
            } else if (zzhwVar.m42767OXoBRS()) {
                bundle.putString(strM42769EcrQTnpuWeU, String.valueOf(zzhwVar.m42766xb13f1487()));
            } else if (zzhwVar.m42777Cixm()) {
                bundle.putString(strM42769EcrQTnpuWeU, zzhwVar.m42771XoBRSAaYbLdHgw());
            } else if (zzhwVar.m42772eUzyhK()) {
                bundle.putString(strM42769EcrQTnpuWeU, String.valueOf(zzhwVar.m42779YbLdHgw()));
            }
        }
        m45560LdHgwGPDjtfZsNJM(builder, zzibVar.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f47952HgwGPDjtf).split("\\|"), bundle, setM20295zyhKqkFVOX);
        List<com.google.android.gms.internal.measurement.zziu> listM42890sNJMlCi = zzicVar.m42890sNJMlCi();
        Bundle bundle2 = new Bundle();
        for (com.google.android.gms.internal.measurement.zziu zziuVar : listM42890sNJMlCi) {
            String strM43148Cixm = zziuVar.m43148Cixm();
            if (zziuVar.m43147sNJMlCixm()) {
                bundle2.putString(strM43148Cixm, String.valueOf(zziuVar.m43141zyhKq()));
            } else if (zziuVar.m43139xb13f1487()) {
                bundle2.putString(strM43148Cixm, String.valueOf(zziuVar.m43152VOXoBRSAaYb()));
            } else if (zziuVar.m43144XoBRSAaYbLdHgw()) {
                bundle2.putString(strM43148Cixm, zziuVar.m43145eUzyhK());
            } else if (zziuVar.m43150YbLdHgw()) {
                bundle2.putString(strM43148Cixm, String.valueOf(zziuVar.m43140OXoBRS()));
            }
        }
        m45560LdHgwGPDjtfZsNJM(builder, zzibVar.m45141sNJMlCixm().m44691LdHgwGPDjtfZsNJM(str, zzfx.f47972sNJMlC).split("\\|"), bundle2, setM20295zyhKqkFVOX);
        m45559EcrQTnpuWeUz(builder, "dma", true != zzicVar.m42883MlCixm() ? "0" : "1", setM20295zyhKqkFVOX);
        if (!zzicVar.m42877zyhK().isEmpty()) {
            m45559EcrQTnpuWeUz(builder, "dma_cps", zzicVar.m42877zyhK(), setM20295zyhKqkFVOX);
        }
        if (zzicVar.m42822hKqkFVOXoB()) {
            com.google.android.gms.internal.measurement.zzha zzhaVarM42907jtfZsNJMl = zzicVar.m42907jtfZsNJMl();
            if (!zzhaVarM42907jtfZsNJMl.m42621YbLdHgwGPDjtfZsN().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "dl_gclid", zzhaVarM42907jtfZsNJMl.m42621YbLdHgwGPDjtfZsN(), setM20295zyhKqkFVOX);
            }
            if (!zzhaVarM42907jtfZsNJMl.m42620x6428a58a().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "dl_gbraid", zzhaVarM42907jtfZsNJMl.m42620x6428a58a(), setM20295zyhKqkFVOX);
            }
            if (!zzhaVarM42907jtfZsNJMl.m42632Cixm().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "dl_gs", zzhaVarM42907jtfZsNJMl.m42632Cixm(), setM20295zyhKqkFVOX);
            }
            if (zzhaVarM42907jtfZsNJMl.m42633tfZsNJMlCixm() > 0) {
                m45559EcrQTnpuWeUz(builder, "dl_ss_ts", String.valueOf(zzhaVarM42907jtfZsNJMl.m42633tfZsNJMlCixm()), setM20295zyhKqkFVOX);
            }
            if (!zzhaVarM42907jtfZsNJMl.m42604vIEcrQTnpuWeU().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "mr_gclid", zzhaVarM42907jtfZsNJMl.m42604vIEcrQTnpuWeU(), setM20295zyhKqkFVOX);
            }
            if (!zzhaVarM42907jtfZsNJMl.m42622Cixm().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "mr_gbraid", zzhaVarM42907jtfZsNJMl.m42622Cixm(), setM20295zyhKqkFVOX);
            }
            if (!zzhaVarM42907jtfZsNJMl.m42619SAaYbLdH().isEmpty()) {
                m45559EcrQTnpuWeUz(builder, "mr_gs", zzhaVarM42907jtfZsNJMl.m42619SAaYbLdH(), setM20295zyhKqkFVOX);
            }
            if (zzhaVarM42907jtfZsNJMl.m42611Cixm() > 0) {
                m45559EcrQTnpuWeUz(builder, "mr_click_ts", String.valueOf(zzhaVarM42907jtfZsNJMl.m42611Cixm()), setM20295zyhKqkFVOX);
            }
        }
        return new zzog(builder.build().toString(), jMo28736zyhKqkFVOX, 1);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final Map m45581YbLdHgwG(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m45581YbLdHgwG((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m45581YbLdHgwG((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m45581YbLdHgwG((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final String m45582YbLdHgw(com.google.android.gms.internal.measurement.zzfn zzfnVar) {
        if (zzfnVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (zzfnVar.m42460lCixm()) {
            m45553zyhKqkFVO(sb, 0, "filter_id", Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU()));
        }
        m45553zyhKqkFVO(sb, 0, "property_name", this.f48345zyhKqkFVOX.m45160jtfZsNJMlC().m44901ixm(zzfnVar.m42467Cixm()));
        String strM45550VOXoBRSAa = m45550VOXoBRSAa(zzfnVar.m42465eUzyhK(), zzfnVar.m42468YbLdHgw(), zzfnVar.m42461xb13f1487());
        if (!strM45550VOXoBRSAa.isEmpty()) {
            m45553zyhKqkFVO(sb, 0, "filter_type", strM45550VOXoBRSAa);
        }
        m45585AaYbLdHgwGPDjtfZ(sb, 1, zzfnVar.m42464XoBRSAaYbLdHgw());
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final byte[] m45583ixm(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to gzip content", e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Bundle m45584zyhKq(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(m45584zyhKq((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m45585AaYbLdHgwGPDjtfZ(StringBuilder sb, int i, com.google.android.gms.internal.measurement.zzfh zzfhVar) {
        String str;
        if (zzfhVar == null) {
            return;
        }
        m45568hKqkFVOX(sb, i);
        sb.append("filter {\n");
        if (zzfhVar.m42439eUzyhK()) {
            m45553zyhKqkFVO(sb, i, "complement", Boolean.valueOf(zzfhVar.m42442YbLdHgw()));
        }
        if (zzfhVar.m42436OXoBRS()) {
            m45553zyhKqkFVO(sb, i, "param_name", this.f48345zyhKqkFVOX.m45160jtfZsNJMlC().m44899EcrQTnpuWeUzy(zzfhVar.m42435xb13f1487()));
        }
        if (zzfhVar.m42434lCixm()) {
            int i2 = i + 1;
            com.google.android.gms.internal.measurement.zzfr zzfrVarM42437EcrQTnpuWeU = zzfhVar.m42437EcrQTnpuWeU();
            if (zzfrVarM42437EcrQTnpuWeU != null) {
                m45568hKqkFVOX(sb, i2);
                sb.append("string_filter {\n");
                if (zzfrVarM42437EcrQTnpuWeU.m42472lCixm()) {
                    switch (zzfrVarM42437EcrQTnpuWeU.m42477sNJMlCixm()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    m45553zyhKqkFVO(sb, i2, "match_type", str);
                }
                if (zzfrVarM42437EcrQTnpuWeU.m42474EcrQTnpuWeU()) {
                    m45553zyhKqkFVO(sb, i2, "expression", zzfrVarM42437EcrQTnpuWeU.m42478Cixm());
                }
                if (zzfrVarM42437EcrQTnpuWeU.m42475XoBRSAaYbLdHgw()) {
                    m45553zyhKqkFVO(sb, i2, "case_sensitive", Boolean.valueOf(zzfrVarM42437EcrQTnpuWeU.m42476eUzyhK()));
                }
                if (zzfrVarM42437EcrQTnpuWeU.m42473OXoBRS() > 0) {
                    m45568hKqkFVOX(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : zzfrVarM42437EcrQTnpuWeU.m42479YbLdHgw()) {
                        m45568hKqkFVOX(sb, i + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                m45568hKqkFVOX(sb, i2);
                sb.append("}\n");
            }
        }
        if (zzfhVar.m42441Cixm()) {
            m45547lCixm(sb, i + 1, "number_filter", zzfhVar.m42438XoBRSAaYbLdHgw());
        }
        m45568hKqkFVOX(sb, i);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final long m45586Cixm(byte[] bArr) {
        Preconditions.m28484qkFVOXoB(bArr);
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.m45152LdHgwGPDjtfZsNJM().mo44836puWeUzyhK();
        MessageDigest messageDigestM45597LdHgwGPDjtfZsNJM = zzpo.m45597LdHgwGPDjtfZsNJM();
        if (messageDigestM45597LdHgwGPDjtfZsNJM != null) {
            return zzpo.m45599jtfZsNJMlC(messageDigestM45597LdHgwGPDjtfZsNJM.digest(bArr));
        }
        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final void m45565jtfZsNJMlC(StringBuilder sb, int i, String str, com.google.android.gms.internal.measurement.zzii zziiVar) {
        if (zziiVar == null) {
            return;
        }
        m45568hKqkFVOX(sb, 3);
        sb.append(str);
        sb.append(RUOsaeAVubb.AfZ);
        if (zziiVar.m43090XoBRSAaYbLdHgw() != 0) {
            m45568hKqkFVOX(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : zziiVar.m43094Cixm()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (zziiVar.m43088EcrQTnpuWeU() != 0) {
            m45568hKqkFVOX(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : zziiVar.m43084lCixm()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (zziiVar.m43095YbLdHgw() != 0) {
            m45568hKqkFVOX(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (com.google.android.gms.internal.measurement.zzhq zzhqVar : zziiVar.m43091eUzyhK()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(zzhqVar.m42698lCixm() ? Integer.valueOf(zzhqVar.m42700EcrQTnpuWeU()) : null);
                sb.append(":");
                sb.append(zzhqVar.m42702Cixm() ? Long.valueOf(zzhqVar.m42701XoBRSAaYbLdHgw()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (zziiVar.m43085xb13f1487() != 0) {
            m45568hKqkFVOX(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (com.google.android.gms.internal.measurement.zzik zzikVar : zziiVar.m43086OXoBRS()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(zzikVar.m43104lCixm() ? Integer.valueOf(zzikVar.m43107EcrQTnpuWeU()) : null);
                sb.append(": [");
                Iterator it = zzikVar.m43110Cixm().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        m45568hKqkFVOX(sb, 3);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final String m45573eUzyhK(com.google.android.gms.internal.measurement.zzib zzibVar) {
        String str;
        String str2;
        String str3;
        com.google.android.gms.internal.measurement.zzhe zzheVarM43032sNJMlCi;
        if (zzibVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (zzibVar.m42813YbLdHgw()) {
            m45553zyhKqkFVO(sb, 0, "upload_subdomain", zzibVar.m42803OXoBRS());
        }
        if (zzibVar.m42807XoBRSAaYbLdHgw()) {
            m45553zyhKqkFVO(sb, 0, "sgtm_join_id", zzibVar.m42808eUzyhK());
        }
        for (com.google.android.gms.internal.measurement.zzid zzidVar : zzibVar.m42802lCixm()) {
            if (zzidVar != null) {
                m45568hKqkFVOX(sb, 1);
                sb.append("bundle {\n");
                if (zzidVar.m42921RSAaYbLdHg()) {
                    m45553zyhKqkFVO(sb, 1, "protocol_version", Integer.valueOf(zzidVar.m42947xb6ca75cb()));
                }
                zzqu.m43876zyhKqkFVOX();
                zzib zzibVar2 = this.f48345zyhKqkFVOX;
                if (zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(zzidVar.m42933lCixm(), zzfx.f47999fZsNJMl) && zzidVar.m43008EcrQTnpuWeUzy()) {
                    m45553zyhKqkFVO(sb, 1, "session_stitching_token", zzidVar.m42951kFVOXoB());
                }
                m45553zyhKqkFVO(sb, 1, "platform", zzidVar.m43024m());
                if (zzidVar.m42995Cixm()) {
                    m45553zyhKqkFVO(sb, 1, "gmp_version", Long.valueOf(zzidVar.m42963XoBRSAaYbLdHgw()));
                }
                if (zzidVar.m42969eUzyhK()) {
                    m45553zyhKqkFVO(sb, 1, "uploading_gmp_version", Long.valueOf(zzidVar.m43004YbLdHgw()));
                }
                if (zzidVar.m43012qkFVOXoBRSAaY()) {
                    m45553zyhKqkFVO(sb, 1, "dynamite_version", Long.valueOf(zzidVar.m42965tfZsNJ()));
                }
                if (zzidVar.m43021MlCixm()) {
                    m45553zyhKqkFVO(sb, 1, "config_version", Long.valueOf(zzidVar.m42971SAaYbLdH()));
                }
                m45553zyhKqkFVO(sb, 1, "gmp_app_id", zzidVar.m43046Cixm());
                m45553zyhKqkFVO(sb, 1, "app_id", zzidVar.m42933lCixm());
                m45553zyhKqkFVO(sb, 1, "app_version", zzidVar.m42954EcrQTnpuWeU());
                if (zzidVar.m42936()) {
                    m45553zyhKqkFVO(sb, 1, "app_version_major", Integer.valueOf(zzidVar.m42991Cixm()));
                }
                m45553zyhKqkFVO(sb, 1, SqRlGGiSd.UNc, zzidVar.m42916vIEcrQTnpuWeU());
                if (zzidVar.m42953zyhKq()) {
                    m45553zyhKqkFVO(sb, 1, "dev_cert_hash", Long.valueOf(zzidVar.m42987YbLdHgwGPDjtfZsN()));
                }
                m45553zyhKqkFVO(sb, 1, "app_store", zzidVar.m42976zyhKqkFV());
                if (zzidVar.m43010GPDjtfZsNJ()) {
                    m45553zyhKqkFVO(sb, 1, "upload_timestamp_millis", Long.valueOf(zzidVar.m43045Cixm()));
                }
                if (zzidVar.m43049NJMlCixm()) {
                    m45553zyhKqkFVO(sb, 1, "start_timestamp_millis", Long.valueOf(zzidVar.m43064x6fab2f24()));
                }
                if (zzidVar.m43022xd714511d()) {
                    m45553zyhKqkFVO(sb, 1, "end_timestamp_millis", Long.valueOf(zzidVar.m43011XoB()));
                }
                if (zzidVar.m43039()) {
                    m45553zyhKqkFVO(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzidVar.m42932VOXoBRSAa()));
                }
                if (zzidVar.m43016puWeUzyhKqkFV()) {
                    m45553zyhKqkFVO(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzidVar.m42920x2c73e2ee()));
                }
                m45553zyhKqkFVO(sb, 1, "app_instance_id", zzidVar.m42993sNJMlCixm());
                m45553zyhKqkFVO(sb, 1, "resettable_device_id", zzidVar.m42950OXoBRS());
                m45553zyhKqkFVO(sb, 1, "ds_id", zzidVar.m42946Cixm());
                if (zzidVar.m42940xb13f1487()) {
                    m45553zyhKqkFVO(sb, 1, "limited_ad_tracking", Boolean.valueOf(zzidVar.m43041VOXoBRSAaYb()));
                }
                m45553zyhKqkFVO(sb, 1, "os_version", zzidVar.m42918Cixm());
                m45553zyhKqkFVO(sb, 1, "device_model", zzidVar.m43048YbLdHgwGPDjtfZsN());
                m45553zyhKqkFVO(sb, 1, "user_default_language", zzidVar.m43029fZsNJMl());
                if (zzidVar.m43042XoBRS()) {
                    m45553zyhKqkFVO(sb, 1, "time_zone_offset_minutes", Integer.valueOf(zzidVar.m42935hKqkFV()));
                }
                if (zzidVar.m43044Cixm()) {
                    m45553zyhKqkFVO(sb, 1, "bundle_sequential_index", Integer.valueOf(zzidVar.m42983x6428a58a()));
                }
                if (zzidVar.m43060OXoBRSAaYbLdHg()) {
                    m45553zyhKqkFVO(sb, 1, "delivery_index", Integer.valueOf(zzidVar.m42929lCixm()));
                }
                if (zzidVar.m42958LdHgwGPDjtfZ()) {
                    m45553zyhKqkFVO(sb, 1, "service_upload", Boolean.valueOf(zzidVar.m43053tfZsNJMlCixm()));
                }
                m45553zyhKqkFVO(sb, 1, "health_monitor", zzidVar.m43023ixm());
                if (zzidVar.m42982zyhKq()) {
                    m45553zyhKqkFVO(sb, 1, "retry_counter", Integer.valueOf(zzidVar.m42957JMlC()));
                }
                if (zzidVar.m42938lCixm()) {
                    m45553zyhKqkFVO(sb, 1, "consent_signals", zzidVar.m43057fZsNJMl());
                }
                if (zzidVar.m43028()) {
                    m45553zyhKqkFVO(sb, 1, "is_dma_region", Boolean.valueOf(zzidVar.m42915GPDjtfZsNJMl()));
                }
                if (zzidVar.m42923sNJMl()) {
                    m45553zyhKqkFVO(sb, 1, "core_platform_services", zzidVar.m42964NJMlC());
                }
                if (zzidVar.m42997qkFVOXoBRSAaY()) {
                    m45553zyhKqkFVO(sb, 1, "consent_diagnostics", zzidVar.m42990RSAaYbLdHgwGPDjt());
                }
                if (zzidVar.m42974TnpuWeUzyhK()) {
                    m45553zyhKqkFVO(sb, 1, "target_os_version", Long.valueOf(zzidVar.m43009npuWeUzy()));
                }
                zzql.m43856zyhKqkFVOX();
                if (zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(zzidVar.m42933lCixm(), zzfx.f47936TnpuWeUzyhK)) {
                    m45553zyhKqkFVO(sb, 1, "ad_services_version", Integer.valueOf(zzidVar.m43031sNJMlCixm()));
                    if (zzidVar.m43038DjtfZsNJ() && (zzheVarM43032sNJMlCi = zzidVar.m43032sNJMlCi()) != null) {
                        m45568hKqkFVOX(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        m45553zyhKqkFVO(sb, 2, "eligible", Boolean.valueOf(zzheVarM43032sNJMlCi.m42647lCixm()));
                        m45553zyhKqkFVO(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzheVarM43032sNJMlCi.m42650EcrQTnpuWeU()));
                        m45553zyhKqkFVO(sb, 2, "pre_r", Boolean.valueOf(zzheVarM43032sNJMlCi.m42656Cixm()));
                        m45553zyhKqkFVO(sb, 2, "r_extensions_too_old", Boolean.valueOf(zzheVarM43032sNJMlCi.m42651XoBRSAaYbLdHgw()));
                        m45553zyhKqkFVO(sb, 2, "adservices_extension_too_old", Boolean.valueOf(zzheVarM43032sNJMlCi.m42652eUzyhK()));
                        m45553zyhKqkFVO(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(zzheVarM43032sNJMlCi.m42657YbLdHgw()));
                        m45553zyhKqkFVO(sb, 2, "measurement_manager_disabled", Boolean.valueOf(zzheVarM43032sNJMlCi.m42648OXoBRS()));
                        m45568hKqkFVOX(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (zzidVar.m42981xad4fce11()) {
                    com.google.android.gms.internal.measurement.zzha zzhaVarM42984xb182ba07 = zzidVar.m42984xb182ba07();
                    m45568hKqkFVOX(sb, 2);
                    sb.append("ad_campaign_info {\n");
                    if (zzhaVarM42984xb182ba07.m42614zyhKq()) {
                        m45553zyhKqkFVO(sb, 2, "deep_link_gclid", zzhaVarM42984xb182ba07.m42621YbLdHgwGPDjtfZsN());
                    }
                    if (zzhaVarM42984xb182ba07.m42631Cixm()) {
                        m45553zyhKqkFVO(sb, 2, "deep_link_gbraid", zzhaVarM42984xb182ba07.m42620x6428a58a());
                    }
                    if (zzhaVarM42984xb182ba07.m42628ixm()) {
                        m45553zyhKqkFVO(sb, 2, "deep_link_gad_source", zzhaVarM42984xb182ba07.m42632Cixm());
                    }
                    if (zzhaVarM42984xb182ba07.m42616LdHgwGPDjtfZ()) {
                        m45553zyhKqkFVO(sb, 2, "deep_link_session_millis", Long.valueOf(zzhaVarM42984xb182ba07.m42633tfZsNJMlCixm()));
                    }
                    if (zzhaVarM42984xb182ba07.m42624YbLdHgwG()) {
                        m45553zyhKqkFVO(sb, 2, "market_referrer_gclid", zzhaVarM42984xb182ba07.m42604vIEcrQTnpuWeU());
                    }
                    if (zzhaVarM42984xb182ba07.m42608()) {
                        m45553zyhKqkFVO(sb, 2, "market_referrer_gbraid", zzhaVarM42984xb182ba07.m42622Cixm());
                    }
                    if (zzhaVarM42984xb182ba07.m42627MlCixm()) {
                        m45553zyhKqkFVO(sb, 2, "market_referrer_gad_source", zzhaVarM42984xb182ba07.m42619SAaYbLdH());
                    }
                    if (zzhaVarM42984xb182ba07.m42626zyhK()) {
                        m45553zyhKqkFVO(sb, 2, "market_referrer_click_millis", Long.valueOf(zzhaVarM42984xb182ba07.m42611Cixm()));
                    }
                    m45568hKqkFVOX(sb, 2);
                    sb.append("}\n");
                }
                if (zzidVar.m42966kFVOXoBRSAaY()) {
                    m45553zyhKqkFVO(sb, 1, "batching_timestamp_millis", Long.valueOf(zzidVar.m43035JMlC()));
                }
                if (zzidVar.m42968vIEcrQTnpuWeUz()) {
                    com.google.android.gms.internal.measurement.zzis zzisVarM42998hKqkFVOXoB = zzidVar.m42998hKqkFVOXoB();
                    m45568hKqkFVOX(sb, 2);
                    sb.append("sgtm_diagnostics {\n");
                    int iM43125YbLdHgw = zzisVarM42998hKqkFVOXoB.m43125YbLdHgw();
                    if (iM43125YbLdHgw == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iM43125YbLdHgw == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iM43125YbLdHgw != 3) {
                        str2 = iM43125YbLdHgw != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    m45553zyhKqkFVO(sb, 2, "upload_type", str2);
                    m45553zyhKqkFVO(sb, 2, "client_upload_eligibility", zzisVarM42998hKqkFVOXoB.m43121lCixm().name());
                    int iM43123OXoBRS = zzisVarM42998hKqkFVOXoB.m43123OXoBRS();
                    if (iM43123OXoBRS == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iM43123OXoBRS == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iM43123OXoBRS == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iM43123OXoBRS != 4) {
                        str3 = iM43123OXoBRS != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    m45553zyhKqkFVO(sb, 2, "service_upload_eligibility", str3);
                    m45568hKqkFVOX(sb, 2);
                    sb.append("}\n");
                }
                if (zzidVar.m42934EcrQTnpuW()) {
                    com.google.android.gms.internal.measurement.zzho zzhoVarM42928hKqkFVOXoB = zzidVar.m42928hKqkFVOXoB();
                    m45568hKqkFVOX(sb, 2);
                    sb.append("consent_info_extra {\n");
                    for (com.google.android.gms.internal.measurement.zzhl zzhlVar : zzhoVarM42928hKqkFVOXoB.m42692lCixm()) {
                        m45568hKqkFVOX(sb, 3);
                        sb.append("limited_data_modes {\n");
                        int iM42686Cixm = zzhlVar.m42686Cixm();
                        if (iM42686Cixm == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iM42686Cixm == 2) {
                            str = "AD_STORAGE";
                        } else if (iM42686Cixm != 3) {
                            str = iM42686Cixm != 4 ? TmKfQlOa.sPzy : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        m45553zyhKqkFVO(sb, 3, "type", str);
                        int iM42684XoBRSAaYbLdHgw = zzhlVar.m42684XoBRSAaYbLdHgw();
                        m45553zyhKqkFVO(sb, 3, "mode", iM42684XoBRSAaYbLdHgw != 1 ? iM42684XoBRSAaYbLdHgw != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        m45568hKqkFVOX(sb, 3);
                        sb.append("}\n");
                    }
                    m45568hKqkFVOX(sb, 2);
                    sb.append("}\n");
                }
                List<com.google.android.gms.internal.measurement.zziu> listM43017ixm = zzidVar.m43017ixm();
                if (listM43017ixm != null) {
                    for (com.google.android.gms.internal.measurement.zziu zziuVar : listM43017ixm) {
                        if (zziuVar != null) {
                            m45568hKqkFVOX(sb, 2);
                            sb.append("user_property {\n");
                            m45553zyhKqkFVO(sb, 2, "set_timestamp_millis", zziuVar.m43138lCixm() ? Long.valueOf(zziuVar.m43142EcrQTnpuWeU()) : null);
                            m45553zyhKqkFVO(sb, 2, "name", zzibVar2.m45160jtfZsNJMlC().m44901ixm(zziuVar.m43148Cixm()));
                            m45553zyhKqkFVO(sb, 2, "string_value", zziuVar.m43145eUzyhK());
                            m45553zyhKqkFVO(sb, 2, "int_value", zziuVar.m43150YbLdHgw() ? Long.valueOf(zziuVar.m43140OXoBRS()) : null);
                            m45553zyhKqkFVO(sb, 2, "double_value", zziuVar.m43147sNJMlCixm() ? Double.valueOf(zziuVar.m43141zyhKq()) : null);
                            m45568hKqkFVOX(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.zzhg> listM43000YbLdHgwG = zzidVar.m43000YbLdHgwG();
                if (listM43000YbLdHgwG != null) {
                    for (com.google.android.gms.internal.measurement.zzhg zzhgVar : listM43000YbLdHgwG) {
                        if (zzhgVar != null) {
                            m45568hKqkFVOX(sb, 2);
                            sb.append("audience_membership {\n");
                            if (zzhgVar.m42667lCixm()) {
                                m45553zyhKqkFVO(sb, 2, "audience_id", Integer.valueOf(zzhgVar.m42670EcrQTnpuWeU()));
                            }
                            if (zzhgVar.m42676YbLdHgw()) {
                                m45553zyhKqkFVO(sb, 2, "new_audience", Boolean.valueOf(zzhgVar.m42668OXoBRS()));
                            }
                            m45565jtfZsNJMlC(sb, 2, "current_data", zzhgVar.m42675Cixm());
                            if (zzhgVar.m42671XoBRSAaYbLdHgw()) {
                                m45565jtfZsNJMlC(sb, 2, "previous_data", zzhgVar.m42672eUzyhK());
                            }
                            m45568hKqkFVOX(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.zzhs> listM43006oBRS = zzidVar.m43006oBRS();
                if (listM43006oBRS != null) {
                    for (com.google.android.gms.internal.measurement.zzhs zzhsVar : listM43006oBRS) {
                        if (zzhsVar != null) {
                            m45568hKqkFVOX(sb, 2);
                            sb.append("event {\n");
                            m45553zyhKqkFVO(sb, 2, "name", zzibVar2.m45160jtfZsNJMlC().m44902zyhKqkFVOX(zzhsVar.m42729XoBRSAaYbLdHgw()));
                            if (zzhsVar.m42730eUzyhK()) {
                                m45553zyhKqkFVO(sb, 2, "timestamp_millis", Long.valueOf(zzhsVar.m42736YbLdHgw()));
                            }
                            if (zzhsVar.m42726OXoBRS()) {
                                m45553zyhKqkFVO(sb, 2, "previous_timestamp_millis", Long.valueOf(zzhsVar.m42725xb13f1487()));
                            }
                            if (zzhsVar.m42738VOXoBRSAaYb()) {
                                m45553zyhKqkFVO(sb, 2, "count", Integer.valueOf(zzhsVar.m42733sNJMlCixm()));
                            }
                            if (zzhsVar.m42727EcrQTnpuWeU() != 0) {
                                m45575sNJMlCixm(sb, 2, zzhsVar.m42724lCixm());
                            }
                            m45568hKqkFVOX(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                m45568hKqkFVOX(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }
}
