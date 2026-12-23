package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq implements Comparator<zzp>, Parcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzn();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f44344VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f44345RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f44346EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzp[] f44347hKqkFVOX;

    public zzq(Parcel parcel) {
        this.f44344VOXoBRSAa = parcel.readString();
        zzp[] zzpVarArr = (zzp[]) parcel.createTypedArray(zzp.CREATOR);
        String str = zzfl.f39469zyhKqkFVOX;
        this.f44347hKqkFVOX = zzpVarArr;
        this.f44345RSAaY = zzpVarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzp zzpVar, zzp zzpVar2) {
        zzp zzpVar3 = zzpVar2;
        UUID uuid = zzg.f40306zyhKqkFVOX;
        UUID uuid2 = zzpVar.f44284EcrQTnpuWeUz;
        if (uuid.equals(uuid2)) {
            return !uuid.equals(zzpVar3.f44284EcrQTnpuWeUz) ? 1 : 0;
        }
        return uuid2.compareTo(zzpVar3.f44284EcrQTnpuWeUz);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzq.class == obj.getClass()) {
            zzq zzqVar = (zzq) obj;
            if (Objects.equals(this.f44344VOXoBRSAa, zzqVar.f44344VOXoBRSAa) && Arrays.equals(this.f44347hKqkFVOX, zzqVar.f44347hKqkFVOX)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f44346EcrQTnpuWeUz;
        if (i != 0) {
            return i;
        }
        String str = this.f44344VOXoBRSAa;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f44347hKqkFVOX);
        this.f44346EcrQTnpuWeUz = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f44344VOXoBRSAa);
        parcel.writeTypedArray(this.f44347hKqkFVOX, 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzq m40611EcrQTnpuWeUzy(String str) {
        return Objects.equals(this.f44344VOXoBRSAa, str) ? this : new zzq(str, false, this.f44347hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzp m40612zyhKqkFVOX(int i) {
        return this.f44347hKqkFVOX[i];
    }

    public zzq(String str, boolean z, zzp... zzpVarArr) {
        this.f44344VOXoBRSAa = str;
        zzpVarArr = z ? (zzp[]) zzpVarArr.clone() : zzpVarArr;
        this.f44347hKqkFVOX = zzpVarArr;
        this.f44345RSAaY = zzpVarArr.length;
        Arrays.sort(zzpVarArr, this);
    }

    public zzq(String str, zzp... zzpVarArr) {
        this(null, true, zzpVarArr);
    }

    public zzq(List list) {
        this(null, false, (zzp[]) list.toArray(new zzp[0]));
    }
}
