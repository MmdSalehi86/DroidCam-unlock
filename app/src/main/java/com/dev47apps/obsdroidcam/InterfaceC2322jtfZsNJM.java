package com.dev47apps.obsdroidcam;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㧓jᵆÇ㷮t㬧â㞲Û㱦fⰍÁ㘤à㺸ZᯂèỒÙᤖsᲔNᙱJㅜÀណð㴒M, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2322jtfZsNJM extends IInterface {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String f23073fZsNJMl = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㧓jᵆÇ㷮t㬧â㞲Û㱦fⰍÁ㘤à㺸ZᯂèỒÙᤖsᲔNᙱJㅜÀណð㴒M$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m25526RSAaYb(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Object m25527ixm(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: 㦌pᖘuᬖWᧂõᰂe㿔UᔊÈᘓÉᒎÚ㒥zἜûⴢyⅅÅれÃᑙÄ㲥ïᓢÝ㧜hⴓô㲓KᮘÏⱤÂᅢqᭆÍⴵkᝨFጹV㡬ç */
    void mo3909puWeUzyhKqkFV(String str, int i, String str2);

    /* JADX INFO: renamed from: 㭪âᒅÛⲫfጁÁᰟà㼟Z㼽è〱Ùᝪs㖍NⶃJᴦÀᧁð㦲Mᇴé㴼ú㰍lቚþᴨù㞘ò */
    void mo3910fZsNJMl(String str, int i, String str2, Notification notification);

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N */
    void mo3911YbLdHgwGPDjtfZsN(String str);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㧓jᵆÇ㷮t㬧â㞲Û㱦fⰍÁ㘤à㺸ZᯂèỒÙᤖsᲔNᙱJㅜÀណð㴒M$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements InterfaceC2322jtfZsNJM {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㧓jᵆÇ㷮t㬧â㞲Û㱦fⰍÁ㘤à㺸ZᯂèỒÙᤖsᲔNᙱJㅜÀណð㴒M$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0095zyhKqkFVOX implements InterfaceC2322jtfZsNJM {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f23074hKqkFVOX;

            public C0095zyhKqkFVOX(IBinder iBinder) {
                this.f23074hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23074hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
            /* JADX INFO: renamed from: 㦌pᖘuᬖWᧂõᰂe㿔UᔊÈᘓÉᒎÚ㒥zἜûⴢyⅅÅれÃᑙÄ㲥ïᓢÝ㧜hⴓô㲓KᮘÏⱤÂᅢqᭆÍⴵkᝨFጹV㡬ç */
            public void mo3909puWeUzyhKqkFV(String str, int i, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2322jtfZsNJM.f23073fZsNJMl);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    this.f23074hKqkFVOX.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
            /* JADX INFO: renamed from: 㭪âᒅÛⲫfጁÁᰟà㼟Z㼽è〱Ùᝪs㖍NⶃJᴦÀᧁð㦲Mᇴé㴼ú㰍lቚþᴨù㞘ò */
            public void mo3910fZsNJMl(String str, int i, String str2, Notification notification) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2322jtfZsNJM.f23073fZsNJMl);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    EcrQTnpuWeUzy.m25526RSAaYb(parcelObtain, notification, 0);
                    this.f23074hKqkFVOX.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
            /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N */
            public void mo3911YbLdHgwGPDjtfZsN(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2322jtfZsNJM.f23073fZsNJMl);
                    parcelObtain.writeString(str);
                    this.f23074hKqkFVOX.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static InterfaceC2322jtfZsNJM m25529Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2322jtfZsNJM.f23073fZsNJMl);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2322jtfZsNJM)) ? new C0095zyhKqkFVOX(iBinder) : (InterfaceC2322jtfZsNJM) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = InterfaceC2322jtfZsNJM.f23073fZsNJMl;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 1) {
                mo3910fZsNJMl(parcel.readString(), parcel.readInt(), parcel.readString(), (Notification) EcrQTnpuWeUzy.m25527ixm(parcel, Notification.CREATOR));
            } else if (i == 2) {
                mo3909puWeUzyhKqkFV(parcel.readString(), parcel.readInt(), parcel.readString());
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                mo3911YbLdHgwGPDjtfZsN(parcel.readString());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
