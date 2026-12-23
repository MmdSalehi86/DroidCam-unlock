package com.dev47apps.obsdroidcam;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗠsᾯN㿈J㛆À㵀ðᜣM㛪éᔅúᴲlすþᅰùᕭòᅌÿᣮCᦱµ㮗ñᜠå㱿i㘈x㺒m㮖Ëᙕë㵷ẽ㦊㽆㧌㟑㮧, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1661sNJMlCixm extends IInterface {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final String f20944qkFVOXoBRSAaY = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗠsᾯN㿈J㛆À㵀ðᜣM㛪éᔅúᴲlすþᅰùᕭòᅌÿᣮCᦱµ㮗ñᜠå㱿i㘈x㺒m㮖Ëᙕë㵷ẽ㦊㽆㧌㟑㮧$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m22792RSAaYb(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Object m22793ixm(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ᆭÑスaᒘêῧãℏæㄠYⳂÐⰷbሢÓドLᗱdᔫH㧘ì㢩gጦw㥩áᵔG㲧PⲺDⱧjₐÇⷛt㥊â㚌ÛᤐfⶣÁ */
    void mo1686aYbLdHgwGPDjtf(int i, int i2, Bundle bundle);

    /* JADX INFO: renamed from: ᓦÃႻÄ㳖ï㘇Ýᝬhᄂô㠐KᵺÏ㑟Âᄛq㧗ÍᢔkⵆFらV㱄çႮOᔆÕᚬØ㴣XᝢÞ㱩ö㾭ÒᒦäᭌoᘴB㣐íⶵüቺÎႫÔᙷýⴙR〧S㱪A㷡Ñᧃa */
    void mo1687x4e5c2aa8(Bundle bundle);

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä */
    void mo1688xe272e21e(int i, int i2, int i3, int i4, int i5, Bundle bundle);

    /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N */
    Bundle mo1689x1ca0eae6(String str, Bundle bundle);

    /* JADX INFO: renamed from: ᩎKᔱÏ㡲Â㦛qₒÍᯅkዠFጟV㺖ç㧅OᡅÕạØ㬲X㼩ÞⱄöⲊÒᓆä㒷oⶭBᚔíᒣüጂÎ㣓Ô㠗ý */
    void mo1690KqkFVOXoB(String str, Bundle bundle);

    /* JADX INFO: renamed from: ΌÎᙢÔ㡃ý㚧R㧷SᠺA㕲Ñᡓaᙏêᡈã㰉æℿYἋÐⳒb㥨ÓᙓLᗀd㐜H㻹ì㙥gᘺw㣀á㒆G㻶PᱰDⲼj㹀Ç㜡t㨍â */
    void mo1691RSAaYbLdHgwGPDjt(int i, Bundle bundle);

    /* JADX INFO: renamed from: ⶄæᔂYᬆÐうbゕÓᵃL㘒d㾈H㘋ì㷷g㚮w㗞á㼯G㗱PကDⴄj㾘Ç㙄t㩃â㨚ÛᥣfሽÁᚯà㙓ZᇡèᚦÙჹsፋN㐧J㹾À㓽ð㺏M */
    void mo1692YbLdHgwGPDjtfZsNJM(String str, Bundle bundle);

    /* JADX INFO: renamed from: んqῴÍᏻkᶤFᯈVℯçↄO㳄ÕᕟØᒸXᜨÞ㮛öᢁÒ㤾äⵏo㐛Bᖅí㷴ü */
    void mo1693qkFVOXoB(Bundle bundle);

    /* JADX INFO: renamed from: 㒻ÈげÉᔃÚ㳛z㛺ûἉy㦇ÅᖴÃኲÄ㦣ï㶊Ýᑐhᒞô */
    void mo1694zyh(Bundle bundle);

    /* JADX INFO: renamed from: 㜚âⰗÛ㙢f㾡Áᝥà㛭Z㦘è㬸Ù㮺s㧸N㛾JᐓÀዩð㥿M㳂é㥐ú㡞lᛕþ㔣ù㸢òṒÿ㚀Cჲµ㸁ñ㸥å */
    void mo1695fZsNJMlC(int i, Uri uri, boolean z, Bundle bundle);

    /* JADX INFO: renamed from: 㹄âᕿÛᅃfᝇÁኂà㠿ZℰèᙻÙ㷲s㤓NΏJ㓇ÀគðᣃMỨéⲒú㿥l㚘þベùႱò㸷ÿ㴿Cᬮµ */
    void mo1696fZsNJMlC(Bundle bundle);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗠsᾯN㿈J㛆À㵀ðᜣM㛪éᔅúᴲlすþᅰùᕭòᅌÿᣮCᦱµ㮗ñᜠå㱿i㘈x㺒m㮖Ëᙕë㵷ẽ㦊㽆㧌㟑㮧$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements InterfaceC1661sNJMlCixm {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗠsᾯN㿈J㛆À㵀ðᜣM㛪éᔅúᴲlすþᅰùᕭòᅌÿᣮCᦱµ㮗ñᜠå㱿i㘈x㺒m㮖Ëᙕë㵷ẽ㦊㽆㧌㟑㮧$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0059zyhKqkFVOX implements InterfaceC1661sNJMlCixm {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f20945hKqkFVOX;

            public C0059zyhKqkFVOX(IBinder iBinder) {
                this.f20945hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f20945hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᆭÑスaᒘêῧãℏæㄠYⳂÐⰷbሢÓドLᗱdᔫH㧘ì㢩gጦw㥩áᵔG㲧PⲺDⱧjₐÇⷛt㥊â㚌ÛᤐfⶣÁ */
            public void mo1686aYbLdHgwGPDjtf(int i, int i2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᓦÃႻÄ㳖ï㘇Ýᝬhᄂô㠐KᵺÏ㑟Âᄛq㧗ÍᢔkⵆFらV㱄çႮOᔆÕᚬØ㴣XᝢÞ㱩ö㾭ÒᒦäᭌoᘴB㣐íⶵüቺÎႫÔᙷýⴙR〧S㱪A㷡Ñᧃa */
            public void mo1687x4e5c2aa8(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä */
            public void mo1688xe272e21e(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N */
            public Bundle mo1689x1ca0eae6(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeString(str);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) EcrQTnpuWeUzy.m22793ixm(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᩎKᔱÏ㡲Â㦛qₒÍᯅkዠFጟV㺖ç㧅OᡅÕạØ㬲X㼩ÞⱄöⲊÒᓆä㒷oⶭBᚔíᒣüጂÎ㣓Ô㠗ý */
            public void mo1690KqkFVOXoB(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeString(str);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ΌÎᙢÔ㡃ý㚧R㧷SᠺA㕲Ñᡓaᙏêᡈã㰉æℿYἋÐⳒb㥨ÓᙓLᗀd㐜H㻹ì㙥gᘺw㣀á㒆G㻶PᱰDⲼj㹀Ç㜡t㨍â */
            public void mo1691RSAaYbLdHgwGPDjt(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeInt(i);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ⶄæᔂYᬆÐうbゕÓᵃL㘒d㾈H㘋ì㷷g㚮w㗞á㼯G㗱PကDⴄj㾘Ç㙄t㩃â㨚ÛᥣfሽÁᚯà㙓ZᇡèᚦÙჹsፋN㐧J㹾À㓽ð㺏M */
            public void mo1692YbLdHgwGPDjtfZsNJM(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeString(str);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: んqῴÍᏻkᶤFᯈVℯçↄO㳄ÕᕟØᒸXᜨÞ㮛öᢁÒ㤾äⵏo㐛Bᖅí㷴ü */
            public void mo1693qkFVOXoB(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㒻ÈげÉᔃÚ㳛z㛺ûἉy㦇ÅᖴÃኲÄ㦣ï㶊Ýᑐhᒞô */
            public void mo1694zyh(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㜚âⰗÛ㙢f㾡Áᝥà㛭Z㦘è㬸Ù㮺s㧸N㛾JᐓÀዩð㥿M㳂é㥐ú㡞lᛕþ㔣ù㸢òṒÿ㚀Cჲµ㸁ñ㸥å */
            public void mo1695fZsNJMlC(int i, Uri uri, boolean z, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    parcelObtain.writeInt(i);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, uri, 0);
                    parcelObtain.writeInt(z ? 1 : 0);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㹄âᕿÛᅃfᝇÁኂà㠿ZℰèᙻÙ㷲s㤓NΏJ㓇ÀគðᣃMỨéⲒú㿥l㚘þベùႱò㸷ÿ㴿Cᬮµ */
            public void mo1696fZsNJMlC(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
                    EcrQTnpuWeUzy.m22792RSAaYb(parcelObtain, bundle, 0);
                    this.f20945hKqkFVOX.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public zyhKqkFVOX() {
            attachInterface(this, InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static InterfaceC1661sNJMlCixm m22795Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1661sNJMlCixm)) ? new C0059zyhKqkFVOX(iBinder) : (InterfaceC1661sNJMlCixm) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = InterfaceC1661sNJMlCixm.f20944qkFVOXoBRSAaY;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    mo1691RSAaYbLdHgwGPDjt(parcel.readInt(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo1692YbLdHgwGPDjtfZsNJM(parcel.readString(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo1696fZsNJMlC((Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo1690KqkFVOXoB(parcel.readString(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo1695fZsNJMlC(parcel.readInt(), (Uri) EcrQTnpuWeUzy.m22793ixm(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo1689x1ca0eae6 = mo1689x1ca0eae6(parcel.readString(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m22792RSAaYb(parcel2, bundleMo1689x1ca0eae6, 1);
                    return true;
                case 8:
                    mo1686aYbLdHgwGPDjtf(parcel.readInt(), parcel.readInt(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 9:
                    mo1693qkFVOXoB((Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 10:
                    mo1688xe272e21e(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 11:
                    mo1694zyh((Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                case 12:
                    mo1687x4e5c2aa8((Bundle) EcrQTnpuWeUzy.m22793ixm(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        public IBinder asBinder() {
            return this;
        }
    }
}
