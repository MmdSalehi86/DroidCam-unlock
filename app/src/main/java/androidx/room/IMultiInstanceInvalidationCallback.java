package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IMultiInstanceInvalidationCallback extends IInterface {

    public static abstract class Stub extends Binder implements IMultiInstanceInvalidationCallback {

        public static class Proxy implements IMultiInstanceInvalidationCallback {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f14541hKqkFVOX;

            public Proxy(IBinder iBinder) {
                this.f14541hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14541hKqkFVOX;
            }

            @Override // androidx.room.IMultiInstanceInvalidationCallback
            /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N */
            public void mo14769x28790d1(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    parcelObtain.writeStringArray(strArr);
                    this.f14541hKqkFVOX.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationCallback");
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static IMultiInstanceInvalidationCallback m14770Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationCallback)) ? new Proxy(iBinder) : (IMultiInstanceInvalidationCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationCallback");
                mo14769x28790d1(parcel.createStringArray());
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationCallback");
            return true;
        }
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    void mo14769x28790d1(String[] strArr);
}
