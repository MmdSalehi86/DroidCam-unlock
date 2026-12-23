package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfyl> CREATOR = new zzfym();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public byte[] f40242VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzaym f40243EcrQTnpuWeUz = null;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f40244hKqkFVOX;

    public zzfyl(int i, byte[] bArr) {
        this.f40244hKqkFVOX = i;
        this.f40242VOXoBRSAa = bArr;
        m36551EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    private final void m36551EcrQTnpuWeUzy() {
        zzaym zzaymVar = this.f40243EcrQTnpuWeUz;
        if (zzaymVar != null || this.f40242VOXoBRSAa == null) {
            if (zzaymVar == null || this.f40242VOXoBRSAa != null) {
                if (zzaymVar != null && this.f40242VOXoBRSAa != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (zzaymVar != null || this.f40242VOXoBRSAa != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f40244hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        byte[] bArrM39282fZsNJMl = this.f40242VOXoBRSAa;
        if (bArrM39282fZsNJMl == null) {
            bArrM39282fZsNJMl = this.f40243EcrQTnpuWeUz.m39282fZsNJMl();
        }
        SafeParcelWriter.m28576jtfZsNJMlC(parcel, 2, bArrM39282fZsNJMl, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final zzaym m36552x30d4d93a() {
        if (this.f40243EcrQTnpuWeUz == null) {
            try {
                this.f40243EcrQTnpuWeUz = zzaym.m30492vIEcrQTnpuWeUz(this.f40242VOXoBRSAa, zzido.m39543zyhKqkFVOX());
                this.f40242VOXoBRSAa = null;
            } catch (zziet | NullPointerException e) {
                throw new IllegalStateException(e);
            }
        }
        m36551EcrQTnpuWeUzy();
        return this.f40243EcrQTnpuWeUz;
    }
}
