package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f4966zyhKqkFVOX = versionedParcel.m15310EcrQTnpuWeU(iconCompat.f4966zyhKqkFVOX, 1);
        iconCompat.f4964ixm = versionedParcel.m15309fZsNJMl(iconCompat.f4964ixm, 2);
        iconCompat.f4961RSAaYb = versionedParcel.m15340OXoBRSAaYbL(iconCompat.f4961RSAaYb, 3);
        iconCompat.f4969oBRSAaY = versionedParcel.m15310EcrQTnpuWeU(iconCompat.f4969oBRSAaY, 4);
        iconCompat.f4967jtfZsNJMlC = versionedParcel.m15310EcrQTnpuWeU(iconCompat.f4967jtfZsNJMlC, 5);
        iconCompat.f4968qkFVOXoBRSAaY = (ColorStateList) versionedParcel.m15340OXoBRSAaYbL(iconCompat.f4968qkFVOXoBRSAaY, 6);
        iconCompat.f4963lCixm = versionedParcel.m15327ixm(iconCompat.f4963lCixm, 7);
        iconCompat.f4962fZsNJMl = versionedParcel.m15327ixm(iconCompat.f4962fZsNJMl, 8);
        iconCompat.m4377ixm();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo15336AaYbLdHgwGPDjtfZ(true, true);
        iconCompat.m4373lCixm(versionedParcel.mo15337jtfZsNJMlC());
        int i = iconCompat.f4966zyhKqkFVOX;
        if (-1 != i) {
            versionedParcel.m15307lCixm(i, 1);
        }
        byte[] bArr = iconCompat.f4964ixm;
        if (bArr != null) {
            versionedParcel.m15315RSAaY(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f4961RSAaYb;
        if (parcelable != null) {
            versionedParcel.m15313EcrQTnpuWeU(parcelable, 3);
        }
        int i2 = iconCompat.f4969oBRSAaY;
        if (i2 != 0) {
            versionedParcel.m15307lCixm(i2, 4);
        }
        int i3 = iconCompat.f4967jtfZsNJMlC;
        if (i3 != 0) {
            versionedParcel.m15307lCixm(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f4968qkFVOXoBRSAaY;
        if (colorStateList != null) {
            versionedParcel.m15313EcrQTnpuWeU(colorStateList, 6);
        }
        String str = iconCompat.f4963lCixm;
        if (str != null) {
            versionedParcel.m15316XoBRSAaYbLdHgw(str, 7);
        }
        String str2 = iconCompat.f4962fZsNJMl;
        if (str2 != null) {
            versionedParcel.m15316XoBRSAaYbLdHgw(str2, 8);
        }
    }
}
