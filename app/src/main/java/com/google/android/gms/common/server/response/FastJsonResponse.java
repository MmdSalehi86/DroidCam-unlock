package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FastJsonResponse {

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = new zaj();

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final Class f25952lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public zan f25953EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final boolean f25954VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final int f25955RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final int f25956zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final String f25957ZsNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final FieldConverter f25958Cixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final int f25959EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final boolean f25960LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final String f25961jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f25962hKqkFVOX;

        public Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, com.google.android.gms.common.server.converter.zaa zaaVar) {
            this.f25962hKqkFVOX = i;
            this.f25959EcrQTnpuWeUz = i2;
            this.f25954VOXoBRSAa = z;
            this.f25955RSAaY = i3;
            this.f25960LdHgwGPDjtfZsNJM = z2;
            this.f25961jtfZsNJMlC = str;
            this.f25956zyhKqkFVO = i4;
            if (str2 == null) {
                this.f25952lCixm = null;
                this.f25957ZsNJMlCixm = null;
            } else {
                this.f25952lCixm = SafeParcelResponse.class;
                this.f25957ZsNJMlCixm = str2;
            }
            if (zaaVar == null) {
                this.f25958Cixm = null;
            } else {
                this.f25958Cixm = zaaVar.m28683AaYbLdH();
            }
        }

        public final String toString() {
            Objects.ToStringHelper toStringHelperM28474zyhKqkFVOX = Objects.m28472ixm(this).m28474zyhKqkFVOX("versionCode", Integer.valueOf(this.f25962hKqkFVOX)).m28474zyhKqkFVOX("typeIn", Integer.valueOf(this.f25959EcrQTnpuWeUz)).m28474zyhKqkFVOX("typeInArray", Boolean.valueOf(this.f25954VOXoBRSAa)).m28474zyhKqkFVOX("typeOut", Integer.valueOf(this.f25955RSAaY)).m28474zyhKqkFVOX("typeOutArray", Boolean.valueOf(this.f25960LdHgwGPDjtfZsNJM)).m28474zyhKqkFVOX("outputFieldName", this.f25961jtfZsNJMlC).m28474zyhKqkFVOX("safeParcelFieldId", Integer.valueOf(this.f25956zyhKqkFVO)).m28474zyhKqkFVOX("concreteTypeName", m28696qkFVOXoB());
            Class cls = this.f25952lCixm;
            if (cls != null) {
                toStringHelperM28474zyhKqkFVOX.m28474zyhKqkFVOX("concreteType.class", cls.getCanonicalName());
            }
            FieldConverter fieldConverter = this.f25958Cixm;
            if (fieldConverter != null) {
                toStringHelperM28474zyhKqkFVOX.m28474zyhKqkFVOX("converterName", fieldConverter.getClass().getCanonicalName());
            }
            return toStringHelperM28474zyhKqkFVOX.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int i2 = this.f25962hKqkFVOX;
            int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
            SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
            SafeParcelWriter.m28555DjtfZs(parcel, 2, this.f25959EcrQTnpuWeUz);
            SafeParcelWriter.m28568ixm(parcel, 3, this.f25954VOXoBRSAa);
            SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f25955RSAaY);
            SafeParcelWriter.m28568ixm(parcel, 5, this.f25960LdHgwGPDjtfZsNJM);
            SafeParcelWriter.m28562lCixm(parcel, 6, this.f25961jtfZsNJMlC, false);
            SafeParcelWriter.m28555DjtfZs(parcel, 7, m28692x30d4d93a());
            SafeParcelWriter.m28562lCixm(parcel, 8, m28696qkFVOXoB(), false);
            SafeParcelWriter.m28564DjtfZsNJMl(parcel, 9, m28693AaYbLdH(), i, false);
            SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public int m28692x30d4d93a() {
            return this.f25956zyhKqkFVO;
        }

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public final com.google.android.gms.common.server.converter.zaa m28693AaYbLdH() {
            FieldConverter fieldConverter = this.f25958Cixm;
            if (fieldConverter == null) {
                return null;
            }
            return com.google.android.gms.common.server.converter.zaa.m28682x30d4d93a(fieldConverter);
        }

        /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
        public final void m28694HgwGPDjtf(zan zanVar) {
            this.f25953EcrQTnpuWeU = zanVar;
        }

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public final Object m28695xm(Object obj) {
            Preconditions.m28484qkFVOXoB(this.f25958Cixm);
            return this.f25958Cixm.mo28681ixm(obj);
        }

        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
        public final String m28696qkFVOXoB() {
            String str = this.f25957ZsNJMlCixm;
            if (str == null) {
                return null;
            }
            return str;
        }

        /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
        public final Map m28697sNJMlC() {
            Preconditions.m28484qkFVOXoB(this.f25957ZsNJMlCixm);
            Preconditions.m28484qkFVOXoB(this.f25953EcrQTnpuWeU);
            return (Map) Preconditions.m28484qkFVOXoB(this.f25953EcrQTnpuWeU.m28704AaYbLdH(this.f25957ZsNJMlCixm));
        }

        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
        public final boolean m28698oBRSAaYbLdHgwGPD() {
            return this.f25958Cixm != null;
        }
    }

    public interface FieldConverter<I, O> {
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        Object mo28681ixm(Object obj);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final void m28684puWeUzyhK(StringBuilder sb, Field field, Object obj) {
        int i = field.f25959EcrQTnpuWeUz;
        if (i == 11) {
            Class cls = field.f25952lCixm;
            Preconditions.m28484qkFVOXoB(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(JsonUtils.m28765zyhKqkFVOX((String) obj));
            sb.append("\"");
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Object m28685qkFVOXoBRSAaY(Field field, Object obj) {
        return field.f25958Cixm != null ? field.m28695xm(obj) : obj;
    }

    public String toString() {
        Map mapMo28688zyhKqkFVOX = mo28688zyhKqkFVOX();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapMo28688zyhKqkFVOX.keySet()) {
            Field field = (Field) mapMo28688zyhKqkFVOX.get(str);
            if (m28690oBRSAaY(field)) {
                Object objM28685qkFVOXoBRSAaY = m28685qkFVOXoBRSAaY(field, m28686EcrQTnpuWeUzy(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objM28685qkFVOXoBRSAaY != null) {
                    switch (field.f25955RSAaY) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64Utils.m28733zyhKqkFVOX((byte[]) objM28685qkFVOXoBRSAaY));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(Base64Utils.m28731EcrQTnpuWeUzy((byte[]) objM28685qkFVOXoBRSAaY));
                            sb.append("\"");
                            break;
                        case 10:
                            MapUtils.m28766zyhKqkFVOX(sb, (HashMap) objM28685qkFVOXoBRSAaY);
                            break;
                        default:
                            if (field.f25954VOXoBRSAa) {
                                ArrayList arrayList = (ArrayList) objM28685qkFVOXoBRSAaY;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        m28684puWeUzyhK(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                m28684puWeUzyhK(sb, field, objM28685qkFVOXoBRSAaY);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append(com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object m28686EcrQTnpuWeUzy(Field field) {
        String str = field.f25961jtfZsNJMlC;
        if (field.f25952lCixm == null) {
            return mo28687ixm(str);
        }
        Preconditions.m28482DjtfZsNJMl(mo28687ixm(str) == null, "Concrete field shouldn't be value object: %s", field.f25961jtfZsNJMlC);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract Object mo28687ixm(String str);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract Map mo28688zyhKqkFVOX();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract boolean mo28689jtfZsNJMlC(String str);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m28690oBRSAaY(Field field) {
        if (field.f25955RSAaY != 11) {
            return mo28689jtfZsNJMlC(field.f25961jtfZsNJMlC);
        }
        if (field.f25960LdHgwGPDjtfZsNJM) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }
}
