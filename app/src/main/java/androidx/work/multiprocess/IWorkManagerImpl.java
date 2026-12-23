package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IWorkManagerImpl extends IInterface {

    public static class Default implements IWorkManagerImpl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IWorkManagerImpl {

        public static class Proxy implements IWorkManagerImpl {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f16191hKqkFVOX;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16191hKqkFVOX;
            }
        }

        public Stub() {
            attachInterface(this, "androidx.work.multiprocess.IWorkManagerImpl");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("androidx.work.multiprocess.IWorkManagerImpl");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16131xd142c30e(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 2:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16129TnpuWeUzy(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 3:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16126XoBRSAaYbLdHgw(parcel.readString(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 4:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16127x3c94de76(parcel.readString(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 5:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16133gwGPDjtfZ(parcel.readString(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 6:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16128tfZsNJM(IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 7:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16130YbLdHgwGPDj(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                case 8:
                    parcel.enforceInterface("androidx.work.multiprocess.IWorkManagerImpl");
                    m16132crQTnpuWeUz(parcel.createByteArray(), IWorkManagerImplCallback.Stub.m16136Cixm(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    /* JADX INFO: renamed from: ᇙXᮌÞἁöⰅÒ㫯ä㘳oⴕBᚘíᓘü㙆Î㨪Ô㖫ý㳳RᣚSᓧA㖥Ñ㸕aᐺê㶜ã㒂æᔢY㱝Ð㯟bᚋÓㆆL㩙dᑃH㞴ì㐂gⳋwᲑá, reason: contains not printable characters */
    void m16126XoBRSAaYbLdHgw(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: ᏏqᙊÍ㥇k㲲FㄯV㮢ç㞫OᆗÕᴹØᆑX㸶ÞዺöᒨÒ㶠äᵦoᵎBᐧí㳤ü㪖ÎᡮÔ㐞ýせR㾼SⷈAᬐÑ㓙a㯡êᯑã㲒æーYᴃÐᥟb㫩Ó㳧L, reason: contains not printable characters */
    void m16127x3c94de76(String str, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    void m16128tfZsNJM(IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: ᛌøぇT㞇n㮫Ì㾒pᶋu㢲W㔺õ㳯eᓊUᙞÈ㾋ÉⱋÚ㿷z㜊û㬩yኚÅማÃ㪍Äᖃï㔨Ý, reason: contains not printable characters */
    void m16129TnpuWeUzy(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: ᤚãᗬæሪYፓÐ㔑b㞈ÓችLタdᡥH㨲ìリg㻠wᓤáႥG㬜PᘸDኳj㻯Ç, reason: contains not printable characters */
    void m16130YbLdHgwGPDj(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    void m16131xd142c30e(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: 㩿cₑr㤲î㖉Q㜮øᳳTᥰnネÌኔpፄuჂW㵸õᖽe㟷UᔟÈⲠÉᑲÚᅙz㹠û, reason: contains not printable characters */
    void m16132crQTnpuWeUz(byte[] bArr, IWorkManagerImplCallback iWorkManagerImplCallback);

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    void m16133gwGPDjtfZ(String str, IWorkManagerImplCallback iWorkManagerImplCallback);
}
