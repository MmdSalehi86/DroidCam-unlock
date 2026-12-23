package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IListenableWorkerImpl extends IInterface {

    public static class Default implements IListenableWorkerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IListenableWorkerImpl {

        public static class Proxy implements IListenableWorkerImpl {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f16190hKqkFVOX;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16190hKqkFVOX;
            }
        }

        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IListenableWorkerImpl");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("androidx.work.multiprocess.IListenableWorkerImpl");
                m16125vIEcrQTnpuWeUzy(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("androidx.work.multiprocess.IListenableWorkerImpl");
                m16124GPDjtfZs(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("androidx.work.multiprocess.IListenableWorkerImpl");
            return true;
        }
    }

    /* JADX INFO: renamed from: ᅂGᅪP㩦Dᑼj㝗Çᤌt㲠âᭉÛ㡛fℜÁ㪹àᣧZᓎè㐹Ù㡧s, reason: contains not printable characters */
    void m16124GPDjtfZs(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: 㶡vᚅIᲩó㞺ÊᇩÜⶩÆ㨌ª㾚º㝎E㵋cᾛrⰊî㕎Q㣌øᏬTᆃnṵÌⴶp㶯u㷊Wᗨõ㝧e㻋UᮟÈ㻫ÉᬧÚḪzḽûᴇyㇱÅᾢÃ㧫Ä, reason: contains not printable characters */
    void m16125vIEcrQTnpuWeUzy(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);
}
