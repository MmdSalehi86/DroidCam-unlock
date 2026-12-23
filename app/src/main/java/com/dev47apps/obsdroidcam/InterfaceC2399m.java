package com.dev47apps.obsdroidcam;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㰂m㧩Ë㽠ëᠡዋⳟᔇⱣᤏᰕᵖ㻥, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2399m extends IInterface {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String f23295lCixm = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㰂m㧩Ë㽠ëᠡዋⳟᔇⱣᤏᰕᵖ㻥$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m25723RSAaYb(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Object m25724ixm(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void onGreatestScrollPercentageIncreased(int i, Bundle bundle);

    void onSessionEnded(boolean z, Bundle bundle);

    void onVerticalScrollEvent(boolean z, Bundle bundle);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㰂m㧩Ë㽠ëᠡዋⳟᔇⱣᤏᰕᵖ㻥$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements InterfaceC2399m {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㰂m㧩Ë㽠ëᠡዋⳟᔇⱣᤏᰕᵖ㻥$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0097zyhKqkFVOX implements InterfaceC2399m {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f23296hKqkFVOX;

            public C0097zyhKqkFVOX(IBinder iBinder) {
                this.f23296hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23296hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
            public void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2399m.f23295lCixm);
                    parcelObtain.writeInt(i);
                    EcrQTnpuWeUzy.m25723RSAaYb(parcelObtain, bundle, 0);
                    this.f23296hKqkFVOX.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
            public void onSessionEnded(boolean z, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2399m.f23295lCixm);
                    parcelObtain.writeInt(z ? 1 : 0);
                    EcrQTnpuWeUzy.m25723RSAaYb(parcelObtain, bundle, 0);
                    this.f23296hKqkFVOX.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
            public void onVerticalScrollEvent(boolean z, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2399m.f23295lCixm);
                    parcelObtain.writeInt(z ? 1 : 0);
                    EcrQTnpuWeUzy.m25723RSAaYb(parcelObtain, bundle, 0);
                    this.f23296hKqkFVOX.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public zyhKqkFVOX() {
            attachInterface(this, InterfaceC2399m.f23295lCixm);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static InterfaceC2399m m25726Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2399m.f23295lCixm);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2399m)) ? new C0097zyhKqkFVOX(iBinder) : (InterfaceC2399m) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = InterfaceC2399m.f23295lCixm;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 2) {
                onVerticalScrollEvent(parcel.readInt() != 0, (Bundle) EcrQTnpuWeUzy.m25724ixm(parcel, Bundle.CREATOR));
            } else if (i == 3) {
                onGreatestScrollPercentageIncreased(parcel.readInt(), (Bundle) EcrQTnpuWeUzy.m25724ixm(parcel, Bundle.CREATOR));
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onSessionEnded(parcel.readInt() != 0, (Bundle) EcrQTnpuWeUzy.m25724ixm(parcel, Bundle.CREATOR));
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
