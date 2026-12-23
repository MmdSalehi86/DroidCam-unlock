package com.dev47apps.obsdroidcam;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᆅÁㇼà㦯ZᦃèὉÙ㢂s㗊NቃJ㸎ÀᘐðᇃMキé, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public interface ZsNJM extends IInterface {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final String f20553qkFVOXoB = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᆅÁㇼà㦯ZᦃèὉÙ㢂s㗊NቃJ㸎ÀᘐðᇃMキé$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m22189RSAaYb(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Object m22190ixm(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ᓷÛ㵵f㝤Áቶà㟋Z㯢èᬳÙ㷑s〹N㴽J㨢Àᦖð㩜MᲶéცúᙙlㇰþ㬱ùℐò㕋ÿ㝒Cㄅµ㝁ñᐗåぜiᣂxⅎm㫂Ë㽘ë㿚ᣰᲨᒬᣳ */
    Bundle mo1814fZsNJMlCixm(Bundle bundle);

    /* JADX INFO: renamed from: អgጿw㥂áᅲG㴵P㳫D㝕jᱷÇ㩏tሖâᕓÛሹfᢇÁ㣈à */
    void mo1816gwGPDjtf(Bundle bundle);

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡 */
    Bundle mo1817xm();

    /* JADX INFO: renamed from: ᨌkἳF㥆V㘷ç㳓OᶇÕᒧØ㮮XᲕÞᳺöធÒᡉä㶎oᶐBᡩí㟳üᦡÎᠣÔチý㸄R㡵S㕨A */
    Bundle mo1818kFVOXoBRSA(Bundle bundle);

    /* JADX INFO: renamed from: Ⅶé㨤úᶴl㖿þἱùὟò㪸ÿⅱCⱪµクñ㯯åẵi㐬x㤯mᖕËᅱë㜓ᚑ㽒ᢍブᑻᝣⰩᦑⰋᓴᨠ㚡㵐㡘ᑣ㪕ㆺㄝ */
    Bundle mo1819lCixm();

    /* JADX INFO: renamed from: 㘳ãⴕæᚘYᓘÐ㙆b㨪Ó㖫L㳳dᣚHᓧì㖥g㸕wᐺá */
    Bundle mo1820YbLdHgw(String str, Bundle bundle, IBinder iBinder);

    /* JADX INFO: renamed from: 㙧Òᛎä㾥oⷉBᕺí㡹üㄢÎ㱍Ôⶁý㲄RⳡS㻃A㨘Ñᦗaこêᕻãᛂæ */
    int mo1821oBRSAa();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᆅÁㇼà㦯ZᦃèὉÙ㢂s㗊NቃJ㸎ÀᘐðᇃMキé$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements ZsNJM {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᆅÁㇼà㦯ZᦃèὉÙ㢂s㗊NቃJ㸎ÀᘐðᇃMキé$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0052zyhKqkFVOX implements ZsNJM {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f20554hKqkFVOX;

            public C0052zyhKqkFVOX(IBinder iBinder) {
                this.f20554hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f20554hKqkFVOX;
            }
        }

        public zyhKqkFVOX() {
            attachInterface(this, ZsNJM.f20553qkFVOXoB);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static ZsNJM m22192Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ZsNJM.f20553qkFVOXoB);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ZsNJM)) ? new C0052zyhKqkFVOX(iBinder) : (ZsNJM) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = ZsNJM.f20553qkFVOXoB;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    Bundle bundleMo1814fZsNJMlCixm = mo1814fZsNJMlCixm((Bundle) EcrQTnpuWeUzy.m22190ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22189RSAaYb(parcel2, bundleMo1814fZsNJMlCixm, 1);
                    return true;
                case 3:
                    mo1816gwGPDjtf((Bundle) EcrQTnpuWeUzy.m22190ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iMo1821oBRSAa = mo1821oBRSAa();
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo1821oBRSAa);
                    return true;
                case 5:
                    Bundle bundleMo1817xm = mo1817xm();
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22189RSAaYb(parcel2, bundleMo1817xm, 1);
                    return true;
                case 6:
                    Bundle bundleMo1818kFVOXoBRSA = mo1818kFVOXoBRSA((Bundle) EcrQTnpuWeUzy.m22190ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22189RSAaYb(parcel2, bundleMo1818kFVOXoBRSA, 1);
                    return true;
                case 7:
                    Bundle bundleMo1819lCixm = mo1819lCixm();
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22189RSAaYb(parcel2, bundleMo1819lCixm, 1);
                    return true;
                case 8:
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
                case 9:
                    Bundle bundleMo1820YbLdHgw = mo1820YbLdHgw(parcel.readString(), (Bundle) EcrQTnpuWeUzy.m22190ixm(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22189RSAaYb(parcel2, bundleMo1820YbLdHgw, 1);
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
