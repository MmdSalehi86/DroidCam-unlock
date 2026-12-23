package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f4768zyhKqkFVOX = (IconCompat) versionedParcel.m15338xm(remoteActionCompat.f4768zyhKqkFVOX, 1);
        remoteActionCompat.f4765EcrQTnpuWeUzy = versionedParcel.m15306DjtfZs(remoteActionCompat.f4765EcrQTnpuWeUzy, 2);
        remoteActionCompat.f4767ixm = versionedParcel.m15306DjtfZs(remoteActionCompat.f4767ixm, 3);
        remoteActionCompat.f4766RSAaYb = (PendingIntent) versionedParcel.m15340OXoBRSAaYbL(remoteActionCompat.f4766RSAaYb, 4);
        remoteActionCompat.f4770oBRSAaY = versionedParcel.m15331puWeUzyhK(remoteActionCompat.f4770oBRSAaY, 5);
        remoteActionCompat.f4769jtfZsNJMlC = versionedParcel.m15331puWeUzyhK(remoteActionCompat.f4769jtfZsNJMlC, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo15336AaYbLdHgwGPDjtfZ(false, false);
        versionedParcel.m15330YbLdHgw(remoteActionCompat.f4768zyhKqkFVOX, 1);
        versionedParcel.m15343jtfZsNJMlC(remoteActionCompat.f4765EcrQTnpuWeUzy, 2);
        versionedParcel.m15343jtfZsNJMlC(remoteActionCompat.f4767ixm, 3);
        versionedParcel.m15313EcrQTnpuWeU(remoteActionCompat.f4766RSAaYb, 4);
        versionedParcel.m15329EcrQTnpuWeUz(remoteActionCompat.f4770oBRSAaY, 5);
        versionedParcel.m15329EcrQTnpuWeUz(remoteActionCompat.f4769jtfZsNJMlC, 6);
    }
}
