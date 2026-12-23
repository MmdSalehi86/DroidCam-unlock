package com.dev47apps.obsdroidcam;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㳶IṊóㆰÊᴷÜむÆⲭª㗛º㰾Eᲆc㝵rἓîἚQ㽝øᣢT㭓n㮃Ìᑛp㝷u㛜W㲎õ㼚e㠃U㫧È㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public interface IEcrQTnpuWeUzy extends IInterface {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final String f23356YbLdHgwGPDjtfZsN = "android$support$customtabs$IPostMessageService".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㳶IṊóㆰÊᴷÜむÆⲭª㗛º㰾Eᲆc㝵rἓîἚQ㽝øᣢT㭓n㮃Ìᑛp㝷u㛜W㲎õ㼚e㠃U㫧È㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m25775RSAaYb(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Object m25776ixm(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ᘄà㢦Z㺷èኍÙồsㇻN㗺JᵸÀᦇðⲷMᵫéᏮú㸧l㭎þㆩùΉò㛑ÿყCᢄµᵡñ㦕åᑑi㓨xᑂmᯏË㮐ëᓋⵌぽᯜⱢᆽ */
    void mo1778ZsNJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle);

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á */
    void mo1779oBRSAaYbLdHgw(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㳶IṊóㆰÊᴷÜむÆⲭª㗛º㰾Eᲆc㝵rἓîἚQ㽝øᣢT㭓n㮃Ìᑛp㝷u㛜W㲎õ㼚e㠃U㫧È㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements IEcrQTnpuWeUzy {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㳶IṊóㆰÊᴷÜむÆⲭª㗛º㰾Eᲆc㝵rἓîἚQ㽝øᣢT㭓n㮃Ìᑛp㝷u㛜W㲎õ㼚e㠃U㫧È㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0101zyhKqkFVOX implements IEcrQTnpuWeUzy {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f23357hKqkFVOX;

            public C0101zyhKqkFVOX(IBinder iBinder) {
                this.f23357hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23357hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.IEcrQTnpuWeUzy
            /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á */
            public void mo1779oBRSAaYbLdHgw(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IEcrQTnpuWeUzy.f23356YbLdHgwGPDjtfZsN);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25775RSAaYb(parcelObtain, bundle, 0);
                    this.f23357hKqkFVOX.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public zyhKqkFVOX() {
            attachInterface(this, IEcrQTnpuWeUzy.f23356YbLdHgwGPDjtfZsN);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static IEcrQTnpuWeUzy m25778Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEcrQTnpuWeUzy.f23356YbLdHgwGPDjtfZsN);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IEcrQTnpuWeUzy)) ? new C0101zyhKqkFVOX(iBinder) : (IEcrQTnpuWeUzy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = IEcrQTnpuWeUzy.f23356YbLdHgwGPDjtfZsN;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 2) {
                mo1779oBRSAaYbLdHgw(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Bundle) EcrQTnpuWeUzy.m25776ixm(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                mo1778ZsNJMlCixm(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), parcel.readString(), (Bundle) EcrQTnpuWeUzy.m25776ixm(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
