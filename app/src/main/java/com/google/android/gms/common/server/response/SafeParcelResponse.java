package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.coordinatorlayout.vvWU.tyUi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f25983VOXoBRSAa = 2;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zan f25984RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f25985zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Parcel f25986EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String f25987LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f25988jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f25989hKqkFVOX;

    public SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.f25989hKqkFVOX = i;
        this.f25986EcrQTnpuWeUz = (Parcel) Preconditions.m28484qkFVOXoB(parcel);
        this.f25984RSAaY = zanVar;
        this.f25987LdHgwGPDjtfZsNJM = zanVar == null ? null : zanVar.m28703x30d4d93a();
        this.f25988jtfZsNJMlC = 2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final void m28699DjtfZs(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.f25954VOXoBRSAa) {
            m28700YbLdHgwGPDjtfZsN(sb, field.f25959EcrQTnpuWeUz, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            m28700YbLdHgwGPDjtfZsN(sb, field.f25959EcrQTnpuWeUz, arrayList.get(i));
        }
        sb.append("]");
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final void m28700YbLdHgwGPDjtfZsN(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(JsonUtils.m28765zyhKqkFVOX(Preconditions.m28484qkFVOXoB(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(Base64Utils.m28733zyhKqkFVOX((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(Base64Utils.m28731EcrQTnpuWeUzy((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                MapUtils.m28766zyhKqkFVOX(sb, (HashMap) Preconditions.m28484qkFVOXoB(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zan zanVar;
        int i2 = this.f25989hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        SafeParcelWriter.m28579OXoBRSAaYbL(parcel, 2, m28702lCixm(), false);
        int i3 = this.f25983VOXoBRSAa;
        if (i3 != 0) {
            zanVar = i3 != 1 ? this.f25984RSAaY : this.f25984RSAaY;
        } else {
            zanVar = null;
        }
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 3, zanVar, i, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Parcel m28702lCixm() {
        int i = this.f25988jtfZsNJMlC;
        if (i == 0) {
            int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(this.f25986EcrQTnpuWeUz);
            this.f25985zyhKqkFVO = iM28571zyhKqkFVOX;
            SafeParcelWriter.m28554EcrQTnpuWeUzy(this.f25986EcrQTnpuWeUz, iM28571zyhKqkFVOX);
            this.f25988jtfZsNJMlC = 2;
        } else if (i == 1) {
            SafeParcelWriter.m28554EcrQTnpuWeUzy(this.f25986EcrQTnpuWeUz, this.f25985zyhKqkFVO);
            this.f25988jtfZsNJMlC = 2;
        }
        return this.f25986EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Object mo28687ixm(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Map mo28688zyhKqkFVOX() {
        zan zanVar = this.f25984RSAaY;
        if (zanVar == null) {
            return null;
        }
        return zanVar.m28704AaYbLdH((String) Preconditions.m28484qkFVOXoB(this.f25987LdHgwGPDjtfZsNJM));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo28689jtfZsNJMlC(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        Preconditions.m28489zyhKq(this.f25984RSAaY, wOsbJFEvz.TtyUqRFt);
        Parcel parcelM28702lCixm = m28702lCixm();
        parcelM28702lCixm.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        m28701fZsNJMl(sb, (Map) Preconditions.m28484qkFVOXoB(this.f25984RSAaY.m28704AaYbLdH((String) Preconditions.m28484qkFVOXoB(this.f25987LdHgwGPDjtfZsNJM))), parcelM28702lCixm);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28701fZsNJMl(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).m28692x30d4d93a(), entry);
        }
        sb.append('{');
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.m28698oBRSAaYbLdHgwGPD()) {
                    int i = field.f25955RSAaY;
                    switch (i) {
                        case 0:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, Integer.valueOf(SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM))));
                            break;
                        case 1:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, SafeParcelReader.m28537ixm(parcel, iM28543LdHgwGPDjtfZsNJM)));
                            break;
                        case 2:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, Long.valueOf(SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM))));
                            break;
                        case 3:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, Float.valueOf(SafeParcelReader.m28523VOXoBRSAa(parcel, iM28543LdHgwGPDjtfZsNJM))));
                            break;
                        case 4:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, Double.valueOf(SafeParcelReader.m28553hKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM))));
                            break;
                        case 5:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, SafeParcelReader.m28541zyhKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM)));
                            break;
                        case 6:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, Boolean.valueOf(SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM))));
                            break;
                        case 7:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM)));
                            break;
                        case 8:
                        case 9:
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, SafeParcelReader.m28548qkFVOXoBRSAaY(parcel, iM28543LdHgwGPDjtfZsNJM)));
                            break;
                        case 10:
                            Bundle bundleM28546jtfZsNJMlC = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleM28546jtfZsNJMlC.keySet()) {
                                map2.put(str2, (String) Preconditions.m28484qkFVOXoB(bundleM28546jtfZsNJMlC.getString(str2)));
                            }
                            m28699DjtfZs(sb, field, FastJsonResponse.m28685qkFVOXoBRSAaY(field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException("Unknown field out type = " + i);
                    }
                } else if (field.f25960LdHgwGPDjtfZsNJM) {
                    sb.append("[");
                    switch (field.f25955RSAaY) {
                        case 0:
                            ArrayUtils.m28730oBRSAaY(sb, SafeParcelReader.m28518fZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 1:
                            ArrayUtils.m28729qkFVOXoBRSAaY(sb, SafeParcelReader.m28517RSAaYb(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 2:
                            ArrayUtils.m28728jtfZsNJMlC(sb, SafeParcelReader.m28515DjtfZs(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 3:
                            ArrayUtils.m28723RSAaYb(sb, SafeParcelReader.m28521lCixm(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 4:
                            ArrayUtils.m28725ixm(sb, SafeParcelReader.m28540puWeUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 5:
                            ArrayUtils.m28729qkFVOXoBRSAaY(sb, SafeParcelReader.m28514EcrQTnpuWeUzy(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 6:
                            ArrayUtils.m28726puWeUzyhK(sb, SafeParcelReader.m28551oBRSAaY(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 7:
                            ArrayUtils.m28724lCixm(sb, SafeParcelReader.m28550zyhKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] parcelArrM28544zyhKq = SafeParcelReader.m28544zyhKq(parcel, iM28543LdHgwGPDjtfZsNJM);
                            int length = parcelArrM28544zyhKq.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                parcelArrM28544zyhKq[i2].setDataPosition(0);
                                m28701fZsNJMl(sb, field.m28697sNJMlC(), parcelArrM28544zyhKq[i2]);
                            }
                            break;
                        default:
                            throw new IllegalStateException(tyUi.wVXoTNBNNngRkXD);
                    }
                    sb.append("]");
                } else {
                    switch (field.f25955RSAaY) {
                        case 0:
                            sb.append(SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.m28537ixm(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.m28523VOXoBRSAa(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.m28553hKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.m28541zyhKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM));
                            break;
                        case 7:
                            String strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                            sb.append("\"");
                            sb.append(JsonUtils.m28765zyhKqkFVOX(strM28519EcrQTnpuWeU));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrM28548qkFVOXoBRSAaY = SafeParcelReader.m28548qkFVOXoBRSAaY(parcel, iM28543LdHgwGPDjtfZsNJM);
                            sb.append("\"");
                            sb.append(Base64Utils.m28733zyhKqkFVOX(bArrM28548qkFVOXoBRSAaY));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrM28548qkFVOXoBRSAaY2 = SafeParcelReader.m28548qkFVOXoBRSAaY(parcel, iM28543LdHgwGPDjtfZsNJM);
                            sb.append("\"");
                            sb.append(Base64Utils.m28731EcrQTnpuWeUzy(bArrM28548qkFVOXoBRSAaY2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleM28546jtfZsNJMlC2 = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                            Set<String> setKeySet = bundleM28546jtfZsNJMlC2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str3 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(JsonUtils.m28765zyhKqkFVOX(bundleM28546jtfZsNJMlC2.getString(str3)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel parcelM28534qkFVOXoB = SafeParcelReader.m28534qkFVOXoB(parcel, iM28543LdHgwGPDjtfZsNJM);
                            parcelM28534qkFVOXoB.setDataPosition(0);
                            m28701fZsNJMl(sb, field.m28697sNJMlC(), parcelM28534qkFVOXoB);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == iM28532OXoBRSAa) {
            sb.append('}');
            return;
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iM28532OXoBRSAa, parcel);
    }
}
