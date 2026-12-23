package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new Parcelable.Creator<StreamKey>() { // from class: androidx.media3.common.StreamKey.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i) {
            return new StreamKey[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }
    };

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f7771RSAaY = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final String f7772LdHgwGPDjtfZsNJM = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final String f7773jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f7774VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f7775EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f7776hKqkFVOX;

    public StreamKey(int i, int i2, int i3) {
        this.f7776hKqkFVOX = i;
        this.f7775EcrQTnpuWeUz = i2;
        this.f7774VOXoBRSAa = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f7776hKqkFVOX == streamKey.f7776hKqkFVOX && this.f7775EcrQTnpuWeUz == streamKey.f7775EcrQTnpuWeUz && this.f7774VOXoBRSAa == streamKey.f7774VOXoBRSAa) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7776hKqkFVOX * 31) + this.f7775EcrQTnpuWeUz) * 31) + this.f7774VOXoBRSAa;
    }

    public String toString() {
        return this.f7776hKqkFVOX + "." + this.f7775EcrQTnpuWeUz + "." + this.f7774VOXoBRSAa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f7776hKqkFVOX);
        parcel.writeInt(this.f7775EcrQTnpuWeUz);
        parcel.writeInt(this.f7774VOXoBRSAa);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i = this.f7776hKqkFVOX - streamKey.f7776hKqkFVOX;
        if (i != 0) {
            return i;
        }
        int i2 = this.f7775EcrQTnpuWeUz - streamKey.f7775EcrQTnpuWeUz;
        return i2 == 0 ? this.f7774VOXoBRSAa - streamKey.f7774VOXoBRSAa : i2;
    }

    public StreamKey(Parcel parcel) {
        this.f7776hKqkFVOX = parcel.readInt();
        this.f7775EcrQTnpuWeUz = parcel.readInt();
        this.f7774VOXoBRSAa = parcel.readInt();
    }
}
