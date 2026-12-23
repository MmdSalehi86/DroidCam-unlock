package androidx.media3.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
public final class BundleListRetriever extends Binder {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final int f7157EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TnpuWeUzyhK f7158hKqkFVOX;

    static {
        f7157EcrQTnpuWeUz = Util.f8239zyhKqkFVOX >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f7158hKqkFVOX.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < f7157EcrQTnpuWeUz) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f7158hKqkFVOX.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
