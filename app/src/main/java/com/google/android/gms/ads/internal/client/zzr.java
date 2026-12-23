package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean f24190lCixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f24191OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f24192EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f24193VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f24194RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f24195XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzr[] f24196zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f24197eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean f24198ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f24199OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f24200Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f24201EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f24202YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f24203LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f24204jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f24205hKqkFVOX;

    public zzr() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static int m26887x30d4d93a(DisplayMetrics displayMetrics) {
        return (int) (m26890qkFVOXoB(displayMetrics) * displayMetrics.density);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static zzr m26888AaYbLdH() {
        return new zzr("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false, false);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static zzr m26889xm() {
        return new zzr("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false, false);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static int m26890qkFVOXoB(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static zzr m26891oBRSAaYb() {
        return new zzr("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f24205hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 2, str, false);
        SafeParcelWriter.m28555DjtfZs(parcel, 3, this.f24201EcrQTnpuWeUz);
        SafeParcelWriter.m28555DjtfZs(parcel, 4, this.f24193VOXoBRSAa);
        SafeParcelWriter.m28568ixm(parcel, 5, this.f24194RSAaY);
        SafeParcelWriter.m28555DjtfZs(parcel, 6, this.f24203LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28555DjtfZs(parcel, 7, this.f24204jtfZsNJMlC);
        SafeParcelWriter.m28575AaYbLdHgwGPDjtfZ(parcel, 8, this.f24196zyhKqkFVO, i, false);
        SafeParcelWriter.m28568ixm(parcel, 9, this.f24190lCixm);
        SafeParcelWriter.m28568ixm(parcel, 10, this.f24198ZsNJMlCixm);
        SafeParcelWriter.m28568ixm(parcel, 11, this.f24192EcrQTnpuWeU);
        SafeParcelWriter.m28568ixm(parcel, 12, this.f24200Cixm);
        SafeParcelWriter.m28568ixm(parcel, 13, this.f24195XoBRSAaYbLdHgw);
        SafeParcelWriter.m28568ixm(parcel, 14, this.f24197eUzyhK);
        SafeParcelWriter.m28568ixm(parcel, 15, this.f24199OXoBRSAa);
        SafeParcelWriter.m28568ixm(parcel, 16, this.f24202YbLdHgw);
        SafeParcelWriter.m28568ixm(parcel, 17, this.f24191OXoBRS);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    public zzr(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    public zzr(Context context, AdSize[] adSizeArr) {
        int iM26395zyhKqkFVOX;
        int i;
        int iM26890qkFVOXoB;
        String string;
        int dimensionPixelSize;
        AdSize adSize = adSizeArr[0];
        this.f24194RSAaY = false;
        boolean zM26398jtfZsNJMlC = adSize.m26398jtfZsNJMlC();
        this.f24198ZsNJMlCixm = zM26398jtfZsNJMlC;
        this.f24197eUzyhK = com.google.android.gms.ads.zzc.m27780jtfZsNJMlC(adSize);
        this.f24199OXoBRSAa = com.google.android.gms.ads.zzc.m27781qkFVOXoBRSAaY(adSize);
        this.f24202YbLdHgw = com.google.android.gms.ads.zzc.m27775RSAaYb(adSize);
        this.f24191OXoBRS = com.google.android.gms.ads.zzc.m27776lCixm(adSize);
        if (zM26398jtfZsNJMlC) {
            AdSize adSize2 = AdSize.f23863fZsNJMl;
            this.f24203LdHgwGPDjtfZsNJM = adSize2.m26388RSAaYb();
            iM26395zyhKqkFVOX = adSize2.m26395zyhKqkFVOX();
            this.f24201EcrQTnpuWeUz = iM26395zyhKqkFVOX;
        } else if (this.f24199OXoBRSAa) {
            this.f24203LdHgwGPDjtfZsNJM = adSize.m26388RSAaYb();
            iM26395zyhKqkFVOX = com.google.android.gms.ads.zzc.m27778puWeUzyhK(adSize);
            this.f24201EcrQTnpuWeUz = iM26395zyhKqkFVOX;
        } else if (this.f24202YbLdHgw) {
            this.f24203LdHgwGPDjtfZsNJM = adSize.m26388RSAaYb();
            iM26395zyhKqkFVOX = com.google.android.gms.ads.zzc.m27782oBRSAaY(adSize);
            this.f24201EcrQTnpuWeUz = iM26395zyhKqkFVOX;
        } else {
            this.f24203LdHgwGPDjtfZsNJM = adSize.m26388RSAaYb();
            iM26395zyhKqkFVOX = adSize.m26395zyhKqkFVOX();
            this.f24201EcrQTnpuWeUz = iM26395zyhKqkFVOX;
        }
        boolean z = this.f24203LdHgwGPDjtfZsNJM == -1;
        boolean z2 = iM26395zyhKqkFVOX == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            zzay.m26560zyhKqkFVOX();
            if (context.getResources().getConfiguration().orientation == 2) {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    zzay.m26560zyhKqkFVOX();
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i2 = displayMetrics3.heightPixels;
                        int i3 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i4 = displayMetrics3.heightPixels;
                        int i5 = displayMetrics3.widthPixels;
                        if (i4 == i2 && i5 == i3) {
                            int i6 = displayMetrics.widthPixels;
                            zzay.m26560zyhKqkFVOX();
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i6 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.f24204jtfZsNJMlC = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.f24204jtfZsNJMlC = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.f24204jtfZsNJMlC = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.f24204jtfZsNJMlC = dimensionPixelSize;
                }
            } else {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.f24204jtfZsNJMlC = dimensionPixelSize;
            }
            double d = dimensionPixelSize / displayMetrics.density;
            i = (int) d;
            if (d - ((double) i) >= 0.01d) {
                i++;
            }
        } else {
            i = this.f24203LdHgwGPDjtfZsNJM;
            zzay.m26560zyhKqkFVOX();
            this.f24204jtfZsNJMlC = com.google.android.gms.ads.internal.util.client.zzf.m27013jtfZsNJMlC(displayMetrics, this.f24203LdHgwGPDjtfZsNJM);
        }
        if (z2) {
            iM26890qkFVOXoB = m26890qkFVOXoB(displayMetrics);
        } else {
            iM26890qkFVOXoB = this.f24201EcrQTnpuWeUz;
        }
        zzay.m26560zyhKqkFVOX();
        this.f24193VOXoBRSAa = com.google.android.gms.ads.internal.util.client.zzf.m27013jtfZsNJMlC(displayMetrics, iM26890qkFVOXoB);
        if (!z && !z2) {
            if (this.f24199OXoBRSAa || this.f24202YbLdHgw) {
                int i7 = this.f24203LdHgwGPDjtfZsNJM;
                int i8 = this.f24201EcrQTnpuWeUz;
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 1 + String.valueOf(i8).length() + 3);
                sb.append(i7);
                sb.append("x");
                sb.append(i8);
                sb.append("_as");
                string = sb.toString();
            } else if (zM26398jtfZsNJMlC) {
                string = "320x50_mb";
            } else {
                this.f24205hKqkFVOX = adSize.toString();
            }
            this.f24205hKqkFVOX = string;
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(iM26890qkFVOXoB).length() + 3);
            sb2.append(i);
            sb2.append("x");
            sb2.append(iM26890qkFVOXoB);
            sb2.append("_as");
            this.f24205hKqkFVOX = sb2.toString();
        }
        int length = adSizeArr.length;
        if (length > 1) {
            this.f24196zyhKqkFVO = new zzr[length];
            for (int i9 = 0; i9 < adSizeArr.length; i9++) {
                this.f24196zyhKqkFVO[i9] = new zzr(context, adSizeArr[i9]);
            }
        } else {
            this.f24196zyhKqkFVO = null;
        }
        this.f24190lCixm = false;
        this.f24192EcrQTnpuWeU = false;
    }

    public zzr(String str, int i, int i2, boolean z, int i3, int i4, zzr[] zzrVarArr, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f24205hKqkFVOX = str;
        this.f24201EcrQTnpuWeUz = i;
        this.f24193VOXoBRSAa = i2;
        this.f24194RSAaY = z;
        this.f24203LdHgwGPDjtfZsNJM = i3;
        this.f24204jtfZsNJMlC = i4;
        this.f24196zyhKqkFVO = zzrVarArr;
        this.f24190lCixm = z2;
        this.f24198ZsNJMlCixm = z3;
        this.f24192EcrQTnpuWeU = z4;
        this.f24200Cixm = z5;
        this.f24195XoBRSAaYbLdHgw = z6;
        this.f24197eUzyhK = z7;
        this.f24199OXoBRSAa = z8;
        this.f24202YbLdHgw = z9;
        this.f24191OXoBRS = z10;
    }
}
