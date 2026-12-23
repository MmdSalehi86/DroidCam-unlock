package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbmh;
import com.google.android.gms.internal.ads.zzbmi;
import com.google.android.gms.internal.ads.zzbqq;
import com.google.android.gms.internal.ads.zzbqs;
import com.google.android.gms.internal.ads.zzbqt;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzb;
import com.google.android.gms.internal.ads.zzcch;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzcel;
import com.google.android.gms.internal.ads.zzcem;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcm extends zzbee implements zzco {
    public zzcm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: ᓊûᙞy㾋ÅⱋÃ㿷Ä㜊ï㬩Ýኚhማô㪍KᖃÏ㔨Â */
    public final zzbqt mo26513yhK(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i, zzbqq zzbqqVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbqqVar);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(16, parcelM30905Cixm);
        zzbqt zzbqtVarM31678hKqkFVOXoBRS = zzbqs.m31678hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbqtVarM31678hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: ᚗÞ㡋öⷓÒ㥫ä㕬o㻻B㺗íくüᇮÎとÔ㣤ý㞄R㟵SⱀAᮉÑ㑩a㞍ê */
    public final zzcci mo26514oBRSAa(IObjectWrapper iObjectWrapper, String str, zzbvc zzbvcVar, int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(12, parcelM30905Cixm);
        zzcci zzcciVarM32133hKqkFVOXoBRS = zzcch.m32133hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzcciVarM32133hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: ᛸA㹛Ñ㾓a㗕êᦸãቫæ㖪Y㗽ÐᅽbⳇÓၜLᰙd㭥Hᡠì */
    public final zzcy mo26515AaYbLdH(IObjectWrapper iObjectWrapper, int i) {
        zzcy zzcwVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(9, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzcwVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            zzcwVar = iInterfaceQueryLocalInterface instanceof zzcy ? (zzcy) iInterfaceQueryLocalInterface : new zzcw(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzcwVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: ទEュc㵺r㿸îㆀQ㝢øⴱT㢹n㻙Ìᐏp㶖u㳈W㖐õ㫜eῩUᖿÈᖔÉᬪÚ */
    public final zzcem mo26516EcrQTnpuWeU(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(14, parcelM30905Cixm);
        zzcem zzcemVarM32229hKqkFVOXoBRS = zzcel.m32229hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzcemVarM32229hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public final zzdt mo26517NJMlC(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i) {
        zzdt zzdrVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(17, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzdrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            zzdrVar = iInterfaceQueryLocalInterface instanceof zzdt ? (zzdt) iInterfaceQueryLocalInterface : new zzdr(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzdrVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô */
    public final zzbq mo26520zyh(IObjectWrapper iObjectWrapper, String str, zzbvc zzbvcVar, int i) {
        zzbq zzboVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzboVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            zzboVar = iInterfaceQueryLocalInterface instanceof zzbq ? (zzbq) iInterfaceQueryLocalInterface : new zzbo(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzboVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㜠ë㣒ᇑ㖌㼐ᔑᣑᆚᰉỖ㓠㫤ỹẋᠬጚᐁᗤ㠯ᝏ㐐ዷ㘱ᛟ㥽ㅏ㷳ᄻⴥኤ㓗㰓ᔔ */
    public final zzbu mo26521(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbvc zzbvcVar, int i) {
        zzbu zzbsVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzrVar);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㡿ÊሳÜဥÆ㐭ª㰁ºᇻE㩎c㕁r㼬î㣜QႦøទTュn㵺Ì */
    public final zzbu mo26522EcrQTn(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbvc zzbvcVar, int i) {
        zzbu zzbsVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzrVar);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㣬ïጇÝስhᇉô㢈KだÏ㤪Â㿠qỜÍṝkᛣF㣟V㱹çṺOⲈÕᅧØ㔠XⴏÞ㯤ö㻈Ò㸞äⳛo㑯B㢕íḆü㸍Î */
    public final zzbu mo26523hKqkFVOXoB(IObjectWrapper iObjectWrapper, zzr zzrVar, String str, zzbvc zzbvcVar, int i) {
        zzbu zzbsVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30908ixm(parcelM30905Cixm, zzrVar);
        parcelM30905Cixm.writeString(str);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(13, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbsVar = iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i */
    public final zzbmi mo26524sNJMlCi(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper2);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(5, parcelM30905Cixm);
        zzbmi zzbmiVarM31521hKqkFVOXoBRS = zzbmh.m31521hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbmiVarM31521hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ */
    public final zzch mo26526(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i) {
        zzch zzcfVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(18, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzcfVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            zzcfVar = iInterfaceQueryLocalInterface instanceof zzch ? (zzch) iInterfaceQueryLocalInterface : new zzcf(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzcfVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
    public final zzbzb mo26527x9b5a29ab(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(8, parcelM30905Cixm);
        zzbzb zzbzbVarM32013hKqkFVOXoBRS = zzbza.m32013hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbzbVarM32013hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    /* JADX INFO: renamed from: 㾓ñ㗕åᦸiቫx㖪m㗽Ëᅽëⳇၜᰙ㭥ᡠ㤥ᬘㄻ㗠ዣᲯいᑹ㞃Ẉ㯆ⴁ */
    public final zzbyu mo26528ixm(IObjectWrapper iObjectWrapper, zzbvc zzbvcVar, int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbvcVar);
        parcelM30905Cixm.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(15, parcelM30905Cixm);
        zzbyu zzbyuVarM32008hKqkFVOXoBRS = zzbyt.m32008hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbyuVarM32008hKqkFVOXoBRS;
    }
}
