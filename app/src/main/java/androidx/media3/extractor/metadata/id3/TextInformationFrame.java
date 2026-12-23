package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new Parcelable.Creator<TextInformationFrame>() { // from class: androidx.media3.extractor.metadata.id3.TextInformationFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f12142VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final TnpuWeUzyhK f12143RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12144EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static List m12399zyhKqkFVOX(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TextInformationFrame.class == obj.getClass()) {
            TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
            if (Util.m8380ixm(this.f12130hKqkFVOX, textInformationFrame.f12130hKqkFVOX) && Util.m8380ixm(this.f12144EcrQTnpuWeUz, textInformationFrame.f12144EcrQTnpuWeUz) && this.f12143RSAaY.equals(textInformationFrame.f12143RSAaY)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f12130hKqkFVOX.hashCode()) * 31;
        String str = this.f12144EcrQTnpuWeUz;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f12143RSAaY.hashCode();
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f12130hKqkFVOX + ": description=" + this.f12144EcrQTnpuWeUz + ": values=" + this.f12143RSAaY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12130hKqkFVOX);
        parcel.writeString(this.f12144EcrQTnpuWeUz);
        parcel.writeStringArray((String[]) this.f12143RSAaY.toArray(new String[0]));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo7643VOXoBRSAa(MediaMetadata.Builder builder) {
        String str = this.f12130hKqkFVOX;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b = 22;
                }
                break;
        }
        try {
            switch (b) {
                case 0:
                case 10:
                    builder.m7603xb13f1487((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 1:
                case 11:
                    builder.m7629Cixm((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f12143RSAaY.get(0);
                    builder.m7597RSAaYbLdHg(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m7604Cixm(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    builder.m7628VOXoBRSAaYb((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 4:
                case 19:
                    builder.m7605OXoBRS((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 5:
                case 20:
                    builder.m7613x6428a58a((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ((String) this.f12143RSAaY.get(0), "/");
                    builder.m7621qkFVOXoB(Integer.valueOf(Integer.parseInt(strArrM8412DjtfZsNJ[0]))).m7619xm(strArrM8412DjtfZsNJ.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM8412DjtfZsNJ[1])) : null);
                    break;
                case 7:
                case 17:
                    builder.m7606AaYbLdH((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 8:
                case 16:
                    builder.m7624sNJMlC((CharSequence) this.f12143RSAaY.get(0));
                    break;
                case 9:
                case 22:
                    builder.m7610kFVOXoBRSAaY(Integer.valueOf(Integer.parseInt((String) this.f12143RSAaY.get(0))));
                    break;
                case 12:
                    Integer numM18601zyhKq = Q.m18601zyhKq((String) this.f12143RSAaY.get(0));
                    if (numM18601zyhKq != null) {
                        String strM12392zyhKqkFVOX = Id3Util.m12392zyhKqkFVOX(numM18601zyhKq.intValue());
                        if (strM12392zyhKqkFVOX != null) {
                            builder.m7601(strM12392zyhKqkFVOX);
                        }
                    } else {
                        builder.m7601((CharSequence) this.f12143RSAaY.get(0));
                    }
                    break;
                case 14:
                    List listM12399zyhKqkFVOX = m12399zyhKqkFVOX((String) this.f12143RSAaY.get(0));
                    int size = listM12399zyhKqkFVOX.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.m7604Cixm((Integer) listM12399zyhKqkFVOX.get(2));
                            }
                        }
                        builder.m7597RSAaYbLdHg((Integer) listM12399zyhKqkFVOX.get(1));
                    }
                    builder.m7610kFVOXoBRSAaY((Integer) listM12399zyhKqkFVOX.get(0));
                    break;
                case 15:
                    List listM12399zyhKqkFVOX2 = m12399zyhKqkFVOX((String) this.f12143RSAaY.get(0));
                    int size2 = listM12399zyhKqkFVOX2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.m7627JMlC((Integer) listM12399zyhKqkFVOX2.get(2));
                            }
                        }
                        builder.m7600EcrQTnpuW((Integer) listM12399zyhKqkFVOX2.get(1));
                    }
                    builder.m7598hKqkFVOXoB((Integer) listM12399zyhKqkFVOX2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public TextInformationFrame(String str, String str2, List list) {
        super(str);
        Assertions.m8063zyhKqkFVOX(!list.isEmpty());
        this.f12144EcrQTnpuWeUz = str2;
        TnpuWeUzyhK tnpuWeUzyhKM22163DjtfZsNJMl = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
        this.f12143RSAaY = tnpuWeUzyhKM22163DjtfZsNJMl;
        this.f12142VOXoBRSAa = (String) tnpuWeUzyhKM22163DjtfZsNJMl.get(0);
    }

    public TextInformationFrame(Parcel parcel) {
        this((String) Assertions.m8066oBRSAaY(parcel.readString()), parcel.readString(), TnpuWeUzyhK.m22165ixm((String[]) Assertions.m8066oBRSAaY(parcel.createStringArray())));
    }
}
