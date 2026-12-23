package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new Parcelable.Creator<DrmInitData>() { // from class: androidx.media3.common.DrmInitData.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f7199VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f7200RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f7201EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SchemeData[] f7202hKqkFVOX;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Parcelable.Creator<SchemeData>() { // from class: androidx.media3.common.DrmInitData.SchemeData.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i) {
                return new SchemeData[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }
        };

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final String f7203VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final String f7204RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final UUID f7205EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final byte[] f7206LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f7207hKqkFVOX;

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return Util.m8380ixm(this.f7203VOXoBRSAa, schemeData.f7203VOXoBRSAa) && Util.m8380ixm(this.f7204RSAaY, schemeData.f7204RSAaY) && Util.m8380ixm(this.f7205EcrQTnpuWeUz, schemeData.f7205EcrQTnpuWeUz) && Arrays.equals(this.f7206LdHgwGPDjtfZsNJM, schemeData.f7206LdHgwGPDjtfZsNJM);
        }

        public int hashCode() {
            if (this.f7207hKqkFVOX == 0) {
                int iHashCode = this.f7205EcrQTnpuWeUz.hashCode() * 31;
                String str = this.f7203VOXoBRSAa;
                this.f7207hKqkFVOX = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7204RSAaY.hashCode()) * 31) + Arrays.hashCode(this.f7206LdHgwGPDjtfZsNJM);
            }
            return this.f7207hKqkFVOX;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f7205EcrQTnpuWeUz.getMostSignificantBits());
            parcel.writeLong(this.f7205EcrQTnpuWeUz.getLeastSignificantBits());
            parcel.writeString(this.f7203VOXoBRSAa);
            parcel.writeString(this.f7204RSAaY);
            parcel.writeByteArray(this.f7206LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m7380EcrQTnpuWeUzy() {
            return this.f7206LdHgwGPDjtfZsNJM != null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m7381ixm(UUID uuid) {
            return C.f7162zyhKqkFVOX.equals(this.f7205EcrQTnpuWeUz) || uuid.equals(this.f7205EcrQTnpuWeUz);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SchemeData m7382zyhKqkFVOX(byte[] bArr) {
            return new SchemeData(this.f7205EcrQTnpuWeUz, this.f7203VOXoBRSAa, this.f7204RSAaY, bArr);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f7205EcrQTnpuWeUz = (UUID) Assertions.m8066oBRSAaY(uuid);
            this.f7203VOXoBRSAa = str;
            this.f7204RSAaY = MimeTypes.m7649RSAaYbLdHgwGP((String) Assertions.m8066oBRSAaY(str2));
            this.f7206LdHgwGPDjtfZsNJM = bArr;
        }

        public SchemeData(Parcel parcel) {
            this.f7205EcrQTnpuWeUz = new UUID(parcel.readLong(), parcel.readLong());
            this.f7203VOXoBRSAa = parcel.readString();
            this.f7204RSAaY = (String) Util.m8338lCixm(parcel.readString());
            this.f7206LdHgwGPDjtfZsNJM = parcel.createByteArray();
        }
    }

    public DrmInitData(List list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m7373EcrQTnpuWeUzy(ArrayList arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (((SchemeData) arrayList.get(i2)).f7205EcrQTnpuWeUz.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static DrmInitData m7374oBRSAaY(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f7199VOXoBRSAa;
            for (SchemeData schemeData : drmInitData.f7202hKqkFVOX) {
                if (schemeData.m7380EcrQTnpuWeUzy()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f7199VOXoBRSAa;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f7202hKqkFVOX) {
                if (schemeData2.m7380EcrQTnpuWeUzy() && !m7373EcrQTnpuWeUzy(arrayList, size, schemeData2.f7205EcrQTnpuWeUz)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (Util.m8380ixm(this.f7199VOXoBRSAa, drmInitData.f7199VOXoBRSAa) && Arrays.equals(this.f7202hKqkFVOX, drmInitData.f7202hKqkFVOX)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f7201EcrQTnpuWeUz == 0) {
            String str = this.f7199VOXoBRSAa;
            this.f7201EcrQTnpuWeUz = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f7202hKqkFVOX);
        }
        return this.f7201EcrQTnpuWeUz;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f7199VOXoBRSAa);
        parcel.writeTypedArray(this.f7202hKqkFVOX, 0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public DrmInitData m7375ixm(String str) {
        return Util.m8380ixm(this.f7199VOXoBRSAa, str) ? this : new DrmInitData(str, false, this.f7202hKqkFVOX);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = C.f7162zyhKqkFVOX;
        if (uuid.equals(schemeData.f7205EcrQTnpuWeUz)) {
            return uuid.equals(schemeData2.f7205EcrQTnpuWeUz) ? 0 : 1;
        }
        return schemeData.f7205EcrQTnpuWeUz.compareTo(schemeData2.f7205EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SchemeData m7377jtfZsNJMlC(int i) {
        return this.f7202hKqkFVOX[i];
    }

    public DrmInitData(String str, List list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z, SchemeData... schemeDataArr) {
        this.f7199VOXoBRSAa = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f7202hKqkFVOX = schemeDataArr;
        this.f7200RSAaY = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(Parcel parcel) {
        this.f7199VOXoBRSAa = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) Util.m8338lCixm((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f7202hKqkFVOX = schemeDataArr;
        this.f7200RSAaY = schemeDataArr.length;
    }
}
