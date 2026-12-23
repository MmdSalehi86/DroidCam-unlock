package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IMultiInstanceInvalidationService extends IInterface {

    public static abstract class Stub extends Binder implements IMultiInstanceInvalidationService {

        public static class Proxy implements IMultiInstanceInvalidationService {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f14542hKqkFVOX;

            public Proxy(IBinder iBinder) {
                this.f14542hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14542hKqkFVOX;
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* JADX INFO: renamed from: ọóⅩÊᘢÜẐÆ㞹ª㸊º㳎Eፁc㶸rḒîሏQ㩮øᣖT㥖nⱺÌ */
            public void mo14771EcrQTn(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeStrongBinder(iMultiInstanceInvalidationCallback != null ? iMultiInstanceInvalidationCallback.asBinder() : null);
                    parcelObtain.writeInt(i);
                    this.f14542hKqkFVOX.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* JADX INFO: renamed from: 㒌òዳÿᐬCᆦµ㶌ñ㞚åᢼiᏧx㴋m㤔Ë㺤ë㤍㩲ᐱⶅ㜏㰊㳃ᕼ㭤ᯖሗ */
            public void mo14772Cixm(int i, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStringArray(strArr);
                    this.f14542hKqkFVOX.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà */
            public int mo14773wGPDjtf(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    parcelObtain.writeStrongBinder(iMultiInstanceInvalidationCallback != null ? iMultiInstanceInvalidationCallback.asBinder() : null);
                    parcelObtain.writeString(str);
                    this.f14542hKqkFVOX.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static IMultiInstanceInvalidationService m14774Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationService)) ? new Proxy(iBinder) : (IMultiInstanceInvalidationService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                int iMo14773wGPDjtf = mo14773wGPDjtf(IMultiInstanceInvalidationCallback.Stub.m14770Cixm(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo14773wGPDjtf);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                mo14771EcrQTn(IMultiInstanceInvalidationCallback.Stub.m14770Cixm(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                mo14772Cixm(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
    }

    /* JADX INFO: renamed from: ọóⅩÊᘢÜẐÆ㞹ª㸊º㳎Eፁc㶸rḒîሏQ㩮øᣖT㥖nⱺÌ, reason: contains not printable characters */
    void mo14771EcrQTn(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i);

    /* JADX INFO: renamed from: 㒌òዳÿᐬCᆦµ㶌ñ㞚åᢼiᏧx㴋m㤔Ë㺤ë㤍㩲ᐱⶅ㜏㰊㳃ᕼ㭤ᯖሗ, reason: contains not printable characters */
    void mo14772Cixm(int i, String[] strArr);

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    int mo14773wGPDjtf(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str);
}
