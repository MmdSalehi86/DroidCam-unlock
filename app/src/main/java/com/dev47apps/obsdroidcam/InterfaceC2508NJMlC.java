package com.dev47apps.obsdroidcam;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸅NᶉJᰔÀダðᗽMᶎé㒚ú㟈lᓵþᇗùᠲò㳸ÿ㛖Cᑮµ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2508NJMlC extends IInterface {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String f23491puWeUzyhK = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸅NᶉJᰔÀダðᗽMᶎé㒚ú㟈lᓵþᇗùᠲò㳸ÿ㛖Cᑮµ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Object m25927RSAaYb(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static void m25930jtfZsNJMlC(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static void m25931oBRSAaY(Parcel parcel, List list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                m25930jtfZsNJMlC(parcel, (Parcelable) list.get(i2), i);
            }
        }
    }

    /* JADX INFO: renamed from: ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮TⴝnᩔÌ㔃p㝟u㭉WឨõᩈeフU㽧ÈべÉᎪÚⲬz㖤ûὝy */
    boolean mo1738vIEcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: ᑯî㣧QᔼøᝂTᾩn㔟Ìᰍp㑈uဎWᐮõ㺀e㶋U㣶È㱑É㐄ÚάzᶊûᎱy㢶Å㪋Ã㘔ÄὺïⳔÝጞhၡô㱴KὢÏ */
    boolean mo1739QTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle);

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y */
    boolean mo1741EcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri);

    /* JADX INFO: renamed from: ᣣZ㤼è㘪Ù㴪sᅑN㸒J㽟ÀጲðⅪM㕌éᒢúᣅlᛋþ㐺ùᐎò㙋ÿᔴC㓳µ㽴ñᩑåⴳi㩌x */
    boolean mo1742ZsNJMlCix(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, int i, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: ᵗªᇪºṕEῡc㖧r㲸îⴘQ㩹ø㫹T㡓nᒋÌếpᦾuỷWὼõ㹐e㺻U㐨ÈẢÉဏÚ㯖zἨûᏫy㿧ÅㇲÃ㾄Ä㫴ïᜟÝⷔh㤹ôၵK */
    boolean mo1743EcrQTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, int i, Bundle bundle);

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ */
    boolean mo1744MlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, IBinder iBinder, Bundle bundle);

    /* JADX INFO: renamed from: ⷖu㙠W㶐õᵻeᦢUⴂÈᘏÉ〣Ú㥾zᨤû㙰yṌÅ㒖ÃㆇÄ㲁ïㄼÝὐh㖞ôᎻKⶈÏ㔩ÂዚqၸÍ㵕k㟫F */
    boolean mo1745uWeUzyhKqkF(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle);

    /* JADX INFO: renamed from: ㅸÍ㬟kₙFቘVḸçᅉOከÕⴽØ㣕X㠠Þ㵆öሁÒᖣäᲱoᥢBᚗí㡋üⷓÎ㥫Ô㕬ý㻻R㺗SくAᇮÑとa㣤ê㞄ã㟵æⱀYᮉÐ㑩b㞍Ó */
    int mo1746kFVOXoBRSAaYb(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle);

    /* JADX INFO: renamed from: 㡴hᄙô㘝KⳝÏ㼷Â㿂q㱖ÍヺkᙧF㫞V㽤çⁱO㠮ÕⴝØᩔX㔃Þ㝟ö㭉ÒឨäᩈoフB㽧íべüᎪÎⲬÔ㖤ýὝRᾍSⴣA㶑Ñ */
    boolean mo1747hKqkFVOXoBRSA(long j);

    /* JADX INFO: renamed from: 㧛µᢠñㆌå㱡iᄤxሶm㶄ËỐë㒫ᎆᦅῚᐠㆸἠἥᤜሮ㐓ᝎⴸ㴠ⷒᲽᮐ㶆ឆẬ */
    boolean mo1748ixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm);

    /* JADX INFO: renamed from: 㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ */
    Bundle mo1749EcrQTnpuWeU(String str, Bundle bundle);

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅 */
    boolean mo1751NJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle);

    /* JADX INFO: renamed from: 㻷Z㡝èዖÙ㔖sᚠNၾJ㺟À㔴ð㵣M㘧éㄴú㸖lⷕþჱù㨽ò */
    boolean mo1752ZsNJMl(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸅NᶉJᰔÀダðᗽMᶎé㒚ú㟈lᓵþᇗùᠲò㳸ÿ㛖Cᑮµ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends Binder implements InterfaceC2508NJMlC {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㸅NᶉJᰔÀダðᗽMᶎé㒚ú㟈lᓵþᇗùᠲò㳸ÿ㛖Cᑮµ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static class C0105zyhKqkFVOX implements InterfaceC2508NJMlC {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public IBinder f23492hKqkFVOX;

            public C0105zyhKqkFVOX(IBinder iBinder) {
                this.f23492hKqkFVOX = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23492hKqkFVOX;
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮TⴝnᩔÌ㔃p㝟u㭉WឨõᩈeフU㽧ÈべÉᎪÚⲬz㖤ûὝy */
            public boolean mo1738vIEcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, uri, 0);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y */
            public boolean mo1741EcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, uri, 0);
                    this.f23492hKqkFVOX.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ᣣZ㤼è㘪Ù㴪sᅑN㸒J㽟ÀጲðⅪM㕌éᒢúᣅlᛋþ㐺ùᐎò㙋ÿᔴC㓳µ㽴ñᩑåⴳi㩌x */
            public boolean mo1742ZsNJMlCix(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, int i, Uri uri, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    parcelObtain.writeInt(i);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, uri, 0);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ */
            public boolean mo1744MlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, IBinder iBinder, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    parcelObtain.writeStrongBinder(iBinder);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ⷖu㙠W㶐õᵻeᦢUⴂÈᘏÉ〣Ú㥾zᨤû㙰yṌÅ㒖ÃㆇÄ㲁ïㄼÝὐh㖞ôᎻKⶈÏ㔩ÂዚqၸÍ㵕k㟫F */
            public boolean mo1745uWeUzyhKqkF(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: ㅸÍ㬟kₙFቘVḸçᅉOከÕⴽØ㣕X㠠Þ㵆öሁÒᖣäᲱoᥢBᚗí㡋üⷓÎ㥫Ô㕬ý㻻R㺗SくAᇮÑとa㣤ê㞄ã㟵æⱀYᮉÐ㑩b㞍Ó */
            public int mo1746kFVOXoBRSAaYb(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    parcelObtain.writeString(str);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: 㡴hᄙô㘝KⳝÏ㼷Â㿂q㱖ÍヺkᙧF㫞V㽤çⁱO㠮ÕⴝØᩔX㔃Þ㝟ö㭉ÒឨäᩈoフB㽧íべüᎪÎⲬÔ㖤ýὝRᾍSⴣA㶑Ñ */
            public boolean mo1747hKqkFVOXoBRSA(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeLong(j);
                    this.f23492hKqkFVOX.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: 㧛µᢠñㆌå㱡iᄤxሶm㶄ËỐë㒫ᎆᦅῚᐠㆸἠἥᤜሮ㐓ᝎⴸ㴠ⷒᲽᮐ㶆ឆẬ */
            public boolean mo1748ixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    this.f23492hKqkFVOX.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅 */
            public boolean mo1751NJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    this.f23492hKqkFVOX.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
            /* JADX INFO: renamed from: 㻷Z㡝èዖÙ㔖sᚠNၾJ㺟À㔴ð㵣M㘧éㄴú㸖lⷕþჱù㨽ò */
            public boolean mo1752ZsNJMl(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle, List list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2508NJMlC.f23491puWeUzyhK);
                    parcelObtain.writeStrongInterface(interfaceC1661sNJMlCixm);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, uri, 0);
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcelObtain, bundle, 0);
                    EcrQTnpuWeUzy.m25931oBRSAaY(parcelObtain, list, 0);
                    this.f23492hKqkFVOX.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public zyhKqkFVOX() {
            attachInterface(this, InterfaceC2508NJMlC.f23491puWeUzyhK);
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public static InterfaceC2508NJMlC m25932Cixm(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2508NJMlC.f23491puWeUzyhK);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2508NJMlC)) ? new C0105zyhKqkFVOX(iBinder) : (InterfaceC2508NJMlC) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = InterfaceC2508NJMlC.f23491puWeUzyhK;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    boolean zMo1747hKqkFVOXoBRSA = mo1747hKqkFVOXoBRSA(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1747hKqkFVOXoBRSA ? 1 : 0);
                    return true;
                case 3:
                    boolean zMo1748ixm = mo1748ixm(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1748ixm ? 1 : 0);
                    return true;
                case 4:
                    InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixmM22795Cixm = InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder());
                    Uri uri = (Uri) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zMo1752ZsNJMl = mo1752ZsNJMl(interfaceC1661sNJMlCixmM22795Cixm, uri, (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1752ZsNJMl ? 1 : 0);
                    return true;
                case 5:
                    Bundle bundleMo1749EcrQTnpuWeU = mo1749EcrQTnpuWeU(parcel.readString(), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    EcrQTnpuWeUzy.m25930jtfZsNJMlC(parcel2, bundleMo1749EcrQTnpuWeU, 1);
                    return true;
                case 6:
                    boolean zMo1739QTnpuWeUzyhK = mo1739QTnpuWeUzyhK(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1739QTnpuWeUzyhK ? 1 : 0);
                    return true;
                case 7:
                    boolean zMo1741EcrQTnpuWeUzy = mo1741EcrQTnpuWeUzy(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Uri) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1741EcrQTnpuWeUzy ? 1 : 0);
                    return true;
                case 8:
                    int iMo1746kFVOXoBRSAaYb = mo1746kFVOXoBRSAaYb(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), parcel.readString(), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iMo1746kFVOXoBRSAaYb);
                    return true;
                case 9:
                    boolean zMo1742ZsNJMlCix = mo1742ZsNJMlCix(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), parcel.readInt(), (Uri) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Uri.CREATOR), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1742ZsNJMlCix ? 1 : 0);
                    return true;
                case 10:
                    boolean zMo1745uWeUzyhKqkF = mo1745uWeUzyhKqkF(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1745uWeUzyhKqkF ? 1 : 0);
                    return true;
                case 11:
                    boolean zMo1738vIEcrQTnpuWeUzy = mo1738vIEcrQTnpuWeUzy(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Uri) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Uri.CREATOR), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1738vIEcrQTnpuWeUzy ? 1 : 0);
                    return true;
                case 12:
                    boolean zMo1743EcrQTnpuWeUzyhK = mo1743EcrQTnpuWeUzyhK(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Uri) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1743EcrQTnpuWeUzyhK ? 1 : 0);
                    return true;
                case 13:
                    boolean zMo1751NJMlCixm = mo1751NJMlCixm(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1751NJMlCixm ? 1 : 0);
                    return true;
                case 14:
                    boolean zMo1744MlCixm = mo1744MlCixm(InterfaceC1661sNJMlCixm.zyhKqkFVOX.m22795Cixm(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) EcrQTnpuWeUzy.m25927RSAaYb(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo1744MlCixm ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
