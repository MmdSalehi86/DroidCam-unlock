package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzoe {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final TnpuWeUzyhK f48726zyhKqkFVOX = TnpuWeUzyhK.m22162zyhKqkFVO("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", FVRkcAUBdBL.fVIWG, "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m45399EcrQTnpuWeUzy(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Map m45400RSAaYb(AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (((Boolean) zzfx.f47984sNJMlCi.m44837EcrQTnpuWeUzy(null)).booleanValue() && !z3) {
            return AbstractC1985TnpuWeUzyhK.m24367fZsNJMl();
        }
        com.google.android.gms.internal.measurement.zzko zzkoVar = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        com.google.android.gms.internal.measurement.zzkp zzkpVar = (com.google.android.gms.internal.measurement.zzkp) abstractC1985TnpuWeUzyhK2.get(zzkoVar);
        com.google.android.gms.internal.measurement.zzko zzkoVar2 = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        com.google.android.gms.internal.measurement.zzkp zzkpVar2 = (com.google.android.gms.internal.measurement.zzkp) abstractC1985TnpuWeUzyhK2.get(zzkoVar2);
        com.google.android.gms.internal.measurement.zzko zzkoVar3 = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        com.google.android.gms.internal.measurement.zzkp zzkpVar3 = (com.google.android.gms.internal.measurement.zzkp) abstractC1985TnpuWeUzyhK2.get(zzkoVar3);
        com.google.android.gms.internal.measurement.zzko zzkoVar4 = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        com.google.android.gms.internal.measurement.zzkp zzkpVar4 = (com.google.android.gms.internal.measurement.zzkp) abstractC1985TnpuWeUzyhK2.get(zzkoVar4);
        return AbstractC1985TnpuWeUzyhK.m24370zyhKqkFVOX().m24383jtfZsNJMlC("Version", "2").m24383jtfZsNJMlC("VendorConsent", true != z ? "0" : "1").m24383jtfZsNJMlC("VendorLegitimateInterest", true != z2 ? "0" : "1").m24383jtfZsNJMlC("gdprApplies", i3 != 1 ? "0" : "1").m24383jtfZsNJMlC("EnableAdvertiserConsentMode", i2 != 1 ? "0" : "1").m24383jtfZsNJMlC("PolicyVersion", String.valueOf(i4)).m24383jtfZsNJMlC("CmpSdkID", String.valueOf(i)).m24383jtfZsNJMlC("PurposeOneTreatment", i5 != 1 ? "0" : "1").m24383jtfZsNJMlC("PublisherCC", str).m24383jtfZsNJMlC("PublisherRestrictions1", String.valueOf(zzkpVar != null ? zzkpVar.mo43115zyhKqkFVOX() : com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED.mo43115zyhKqkFVOX())).m24383jtfZsNJMlC("PublisherRestrictions3", String.valueOf(zzkpVar2 != null ? zzkpVar2.mo43115zyhKqkFVOX() : com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED.mo43115zyhKqkFVOX())).m24383jtfZsNJMlC("PublisherRestrictions4", String.valueOf(zzkpVar3 != null ? zzkpVar3.mo43115zyhKqkFVOX() : com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED.mo43115zyhKqkFVOX())).m24383jtfZsNJMlC("PublisherRestrictions7", String.valueOf(zzkpVar4 != null ? zzkpVar4.mo43115zyhKqkFVOX() : com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED.mo43115zyhKqkFVOX())).m24379lCixm(AbstractC1985TnpuWeUzyhK.m24371YbLdHgwGPDjtfZsN("Purpose1", m45405jtfZsNJMlC(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3), "Purpose3", m45405jtfZsNJMlC(zzkoVar2, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3), "Purpose4", m45405jtfZsNJMlC(zzkoVar3, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3), "Purpose7", m45405jtfZsNJMlC(zzkoVar4, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3))).m24379lCixm(AbstractC1985TnpuWeUzyhK.m24368qkFVOXoB("AuthorizePurpose1", true != m45402ixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3) ? "0" : "1", "AuthorizePurpose3", true != m45402ixm(zzkoVar2, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3) ? "0" : "1", "AuthorizePurpose4", true != m45402ixm(zzkoVar3, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3) ? "0" : "1", "AuthorizePurpose7", true != m45402ixm(zzkoVar4, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).m24380ixm();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final com.google.android.gms.internal.measurement.zzkp m45401lCixm(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        return (com.google.android.gms.internal.measurement.zzkp) abstractC1985TnpuWeUzyhK2.getOrDefault(zzkoVar, com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:57:0x0166  */
    /* JADX WARN: Code duplicated, block: B:60:0x0183  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean m45402ixm(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        AbstractC1801Cixm abstractC1801Cixm2;
        String str4;
        zzod zzodVar;
        int iOrdinal;
        char c;
        int iM45407oBRSAaY = m45407oBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3);
        if (iM45407oBRSAaY > 0) {
            i7 = i3;
            if (i7 == 1) {
                i6 = i2;
                if (i6 != 1) {
                    i7 = 1;
                } else {
                    i9 = 1;
                    i8 = 1;
                }
                if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i5, str, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_NOT_ALLOWED) {
                    c = '3';
                } else {
                    i10 = i5;
                    if (zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                        abstractC1801Cixm2 = abstractC1801Cixm;
                        str4 = str;
                        if (i10 == 1) {
                            if (abstractC1801Cixm2.contains(str4)) {
                                if (iM45407oBRSAaY > 0 && cArr[iM45407oBRSAaY] != '2') {
                                    cArr[iM45407oBRSAaY] = '1';
                                }
                                return true;
                            }
                            i10 = 1;
                        }
                    } else {
                        abstractC1801Cixm2 = abstractC1801Cixm;
                        str4 = str;
                    }
                    if (abstractC1985TnpuWeUzyhK.containsKey(zzkoVar) || (zzodVar = (zzod) abstractC1985TnpuWeUzyhK.get(zzkoVar)) == null) {
                        c = '0';
                    } else {
                        iOrdinal = zzodVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                if (iOrdinal != 2) {
                                    return m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? m45403puWeUzyhK(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3) : m45406qkFVOXoBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                                }
                                if (iOrdinal == 3) {
                                    return m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? m45406qkFVOXoBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3) : m45403puWeUzyhK(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                                }
                                c = '0';
                            } else if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) != com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                return m45403puWeUzyhK(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                            }
                        } else if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) != com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            return m45406qkFVOXoBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                        }
                        c = '8';
                    }
                }
                if (iM45407oBRSAaY <= 0 && cArr[iM45407oBRSAaY] != '2') {
                    cArr[iM45407oBRSAaY] = c;
                    return false;
                }
            }
            i6 = i2;
            cArr[iM45407oBRSAaY] = '2';
        } else {
            i6 = i2;
            i7 = i3;
        }
        i8 = i7;
        i9 = i6;
        if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i5, str, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            i10 = i5;
            if (zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                abstractC1801Cixm2 = abstractC1801Cixm;
                str4 = str;
                if (i10 == 1) {
                    if (abstractC1801Cixm2.contains(str4)) {
                        if (iM45407oBRSAaY > 0) {
                            cArr[iM45407oBRSAaY] = '1';
                        }
                        return true;
                    }
                    i10 = 1;
                }
            } else {
                abstractC1801Cixm2 = abstractC1801Cixm;
                str4 = str;
            }
            if (abstractC1985TnpuWeUzyhK.containsKey(zzkoVar)) {
                c = '0';
            } else {
                iOrdinal = zzodVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            }
                        }
                        if (iOrdinal == 3) {
                            if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) == com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                            }
                        }
                        c = '0';
                    } else if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) != com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return m45403puWeUzyhK(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                    }
                } else if (m45401lCixm(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm2, cArr, i, i9, i8, i4, i10, str4, str2, str3, z, z2, z3) != com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return m45406qkFVOXoBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i9, i8, i4, i10, str, str2, str3, z, z2, z3);
                }
                c = '8';
            }
        }
        return iM45407oBRSAaY <= 0 ? false : false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean m45403puWeUzyhK(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int iM45407oBRSAaY = m45407oBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3);
        if (!z2) {
            c = '5';
        } else {
            if (str3.length() >= zzkoVar.mo43115zyhKqkFVOX()) {
                char cCharAt = str3.charAt(zzkoVar.mo43115zyhKqkFVOX() - 1);
                boolean z4 = cCharAt == '1';
                if (iM45407oBRSAaY > 0 && cArr[iM45407oBRSAaY] != '2') {
                    cArr[iM45407oBRSAaY] = cCharAt != '1' ? '7' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (iM45407oBRSAaY > 0 && cArr[iM45407oBRSAaY] != '2') {
            cArr[iM45407oBRSAaY] = c;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m45404zyhKqkFVOX(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String m45405jtfZsNJMlC(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < zzkoVar.mo43115zyhKqkFVOX()) ? "0" : String.valueOf(str2.charAt(zzkoVar.mo43115zyhKqkFVOX() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzkoVar.mo43115zyhKqkFVOX()) {
            strValueOf = String.valueOf(str3.charAt(zzkoVar.mo43115zyhKqkFVOX() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final boolean m45406qkFVOXoBRSAaY(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        char c;
        int iM45407oBRSAaY = m45407oBRSAaY(zzkoVar, abstractC1985TnpuWeUzyhK, abstractC1985TnpuWeUzyhK2, abstractC1801Cixm, cArr, i, i2, i3, i4, i5, str, str2, str3, z, z2, z3);
        if (!z) {
            c = '4';
        } else {
            if (str2.length() >= zzkoVar.mo43115zyhKqkFVOX()) {
                char cCharAt = str2.charAt(zzkoVar.mo43115zyhKqkFVOX() - 1);
                boolean z4 = cCharAt == '1';
                if (iM45407oBRSAaY > 0 && cArr[iM45407oBRSAaY] != '2') {
                    cArr[iM45407oBRSAaY] = cCharAt != '1' ? '6' : '1';
                }
                return z4;
            }
            c = '0';
        }
        if (iM45407oBRSAaY > 0 && cArr[iM45407oBRSAaY] != '2') {
            cArr[iM45407oBRSAaY] = c;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m45407oBRSAaY(com.google.android.gms.internal.measurement.zzko zzkoVar, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK2, AbstractC1801Cixm abstractC1801Cixm, char[] cArr, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzkoVar == com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }
}
