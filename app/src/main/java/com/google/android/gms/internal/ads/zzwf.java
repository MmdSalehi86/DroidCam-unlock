package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwf {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final HashMap f44994zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized List m41162EcrQTnpuWeUzy(String str, boolean z, boolean z2) {
        try {
            zzvw zzvwVar = new zzvw(str, z, z2);
            HashMap map = f44994zyhKqkFVOX;
            List list = (List) map.get(zzvwVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListM41167puWeUzyhK = m41167puWeUzyhK(zzvwVar, new zzwa(z, z2, str.equals("video/mv-hevc")));
            if (z && arrayListM41167puWeUzyhK.isEmpty() && Build.VERSION.SDK_INT == 23) {
                arrayListM41167puWeUzyhK = m41167puWeUzyhK(zzvwVar, new zzvz(null));
                if (!arrayListM41167puWeUzyhK.isEmpty()) {
                    String str2 = ((zzvm) arrayListM41167puWeUzyhK.get(0)).f44896zyhKqkFVOX;
                    StringBuilder sb = new StringBuilder(str.length() + 63 + str2.length());
                    sb.append("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(str2);
                    zzeg.m34738ixm("MediaCodecUtil", sb.toString());
                }
            }
            if ("audio/raw".equals(str)) {
                if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayListM41167puWeUzyhK.size() == 1 && ((zzvm) arrayListM41167puWeUzyhK.get(0)).f44896zyhKqkFVOX.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    arrayListM41167puWeUzyhK.add(zzvm.m41091zyhKqkFVOX("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
                }
                m41164fZsNJMl(arrayListM41167puWeUzyhK, new zzwe() { // from class: com.google.android.gms.internal.ads.zzwb
                    @Override // com.google.android.gms.internal.ads.zzwe
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                    public final /* synthetic */ int mo41161RSAaYb(Object obj) {
                        HashMap map2 = zzwf.f44994zyhKqkFVOX;
                        String str3 = ((zzvm) obj).f44896zyhKqkFVOX;
                        if (str3.startsWith("OMX.google") || str3.startsWith("c2.android")) {
                            return 1;
                        }
                        return (Build.VERSION.SDK_INT >= 26 || !str3.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
                    }
                });
            }
            if (Build.VERSION.SDK_INT < 32 && arrayListM41167puWeUzyhK.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzvm) arrayListM41167puWeUzyhK.get(0)).f44896zyhKqkFVOX)) {
                arrayListM41167puWeUzyhK.add((zzvm) arrayListM41167puWeUzyhK.remove(0));
            }
            zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(arrayListM41167puWeUzyhK);
            map.put(zzvwVar, zzgwmVarM37560AaYbLdHgwGPDjtfZ);
            return zzgwmVarM37560AaYbLdHgwGPDjtfZ;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static List m41163RSAaYb(zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) {
        String strM41170qkFVOXoBRSAaY = m41170qkFVOXoBRSAaY(zzvVar);
        return strM41170qkFVOXoBRSAaY == null ? zzgwm.m37552EcrQTnpuWeU() : zzvvVar.mo41155zyhKqkFVOX(strM41170qkFVOXoBRSAaY, z, z2);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m41164fZsNJMl(List list, final zzwe zzweVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwc
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                HashMap map = zzwf.f44994zyhKqkFVOX;
                zzwe zzweVar2 = zzweVar;
                return zzweVar2.mo41161RSAaYb(obj2) - zzweVar2.mo41161RSAaYb(obj);
            }
        });
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m41165lCixm(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzas.m30068zyhKqkFVOX(str)) {
            return true;
        }
        String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(mediaCodecInfo.getName());
        if (strM37360zyhKqkFVOX.startsWith("arc.")) {
            return false;
        }
        if (strM37360zyhKqkFVOX.startsWith("omx.google.") || strM37360zyhKqkFVOX.startsWith("omx.ffmpeg.") || ((strM37360zyhKqkFVOX.startsWith("omx.sec.") && strM37360zyhKqkFVOX.contains(".sw.")) || strM37360zyhKqkFVOX.equals("omx.qcom.video.decoder.hevcswvdec") || strM37360zyhKqkFVOX.startsWith("c2.android.") || strM37360zyhKqkFVOX.startsWith("c2.google."))) {
            return true;
        }
        return (strM37360zyhKqkFVOX.startsWith("omx.") || strM37360zyhKqkFVOX.startsWith("c2.")) ? false : true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m41166ixm(zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) {
        List listMo41155zyhKqkFVOX = zzvvVar.mo41155zyhKqkFVOX(zzvVar.f44838EcrQTnpuWeU, z, z2);
        List listM41163RSAaYb = m41163RSAaYb(zzvvVar, zzvVar, z, z2);
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        zzgwjVar.m37548lCixm(listMo41155zyhKqkFVOX);
        zzgwjVar.m37548lCixm(listM41163RSAaYb);
        return zzgwjVar.m37547fZsNJMl();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ca A[Catch: Exception -> 0x01c2, TryCatch #4 {Exception -> 0x01c2, blocks: (B:116:0x01bb, B:124:0x01d6, B:126:0x01e0, B:127:0x01e5, B:129:0x01f5, B:131:0x01fd, B:120:0x01ca), top: B:176:0x01bb }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e0 A[Catch: Exception -> 0x01c2, TryCatch #4 {Exception -> 0x01c2, blocks: (B:116:0x01bb, B:124:0x01d6, B:126:0x01e0, B:127:0x01e5, B:129:0x01f5, B:131:0x01fd, B:120:0x01ca), top: B:176:0x01bb }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5 A[Catch: Exception -> 0x01c2, TryCatch #4 {Exception -> 0x01c2, blocks: (B:116:0x01bb, B:124:0x01d6, B:126:0x01e0, B:127:0x01e5, B:129:0x01f5, B:131:0x01fd, B:120:0x01ca), top: B:176:0x01bb }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01f5 A[Catch: Exception -> 0x01c2, TryCatch #4 {Exception -> 0x01c2, blocks: (B:116:0x01bb, B:124:0x01d6, B:126:0x01e0, B:127:0x01e5, B:129:0x01f5, B:131:0x01fd, B:120:0x01ca), top: B:176:0x01bb }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0208  */
    /* JADX WARN: Code duplicated, block: B:136:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x0277 A[Catch: Exception -> 0x0041, TRY_ENTER, TryCatch #5 {Exception -> 0x0041, blocks: (B:3:0x0012, B:5:0x0027, B:7:0x0031, B:13:0x0044, B:17:0x0052, B:23:0x0067, B:25:0x0071, B:53:0x00dd, B:55:0x00e5, B:57:0x00ed, B:59:0x00f6, B:156:0x026f, B:159:0x0277, B:161:0x027d, B:162:0x029e, B:163:0x02cc, B:62:0x0103, B:63:0x0106, B:65:0x010e, B:68:0x0119, B:70:0x0121, B:75:0x012f, B:77:0x0137, B:79:0x013f, B:82:0x014a, B:84:0x0152, B:87:0x015d, B:89:0x0165, B:92:0x0170, B:94:0x0178, B:29:0x007d, B:31:0x0089, B:33:0x0093, B:35:0x009b, B:37:0x00a3, B:39:0x00ab, B:41:0x00b3, B:43:0x00bb, B:45:0x00c3), top: B:178:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x029e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[PHI: r18
  0x00cc: PHI (r18v0 int) = 
  (r18v1 int)
  (r18v1 int)
  (r18v1 int)
  (r18v1 int)
  (r18v1 int)
  (r18v1 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
  (r18v5 int)
 binds: [B:98:0x0184, B:106:0x019d, B:111:0x01af, B:109:0x01ab, B:103:0x0198, B:56:0x00eb, B:32:0x0091, B:34:0x0099, B:36:0x00a1, B:38:0x00a9, B:40:0x00b1, B:42:0x00b9, B:44:0x00c1, B:46:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x012a A[EDGE_INSN: B:73:0x012a->B:98:0x0184 BREAK  A[LOOP:1: B:58:0x00f4->B:62:0x0103]] */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ArrayList m41167puWeUzyhK(zzvw zzvwVar, zzvy zzvyVar) throws zzvx {
        String str;
        String str2;
        int i;
        int i2;
        int i3;
        String str3;
        String str4;
        String str5;
        boolean zMo41158ixm;
        boolean z;
        int i4;
        boolean zIsHardwareAccelerated;
        boolean zM41165lCixm;
        String strM37360zyhKqkFVOX;
        boolean zIsVendor;
        boolean z2;
        boolean z3;
        zzvw zzvwVar2 = zzvwVar;
        zzvy zzvyVar2 = zzvyVar;
        String str6 = "secure-playback";
        String str7 = ")";
        try {
            ArrayList arrayList = new ArrayList();
            String str8 = zzvwVar2.f44987zyhKqkFVOX;
            int iMo41159zyhKqkFVOX = zzvyVar2.mo41159zyhKqkFVOX();
            boolean zZzc = zzvyVar2.zzc();
            int i5 = 0;
            while (i5 < iMo41159zyhKqkFVOX) {
                MediaCodecInfo mediaCodecInfoMo41156EcrQTnpuWeUzy = zzvyVar2.mo41156EcrQTnpuWeUzy(i5);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 29 || !mediaCodecInfoMo41156EcrQTnpuWeUzy.isAlias()) {
                    int i7 = iMo41159zyhKqkFVOX;
                    String name = mediaCodecInfoMo41156EcrQTnpuWeUzy.getName();
                    if (mediaCodecInfoMo41156EcrQTnpuWeUzy.isEncoder() || (!zZzc && name.endsWith(".secure"))) {
                        str = str6;
                        str2 = str7;
                        i = i5;
                        i2 = i7;
                    } else {
                        String str9 = str7;
                        if (i6 >= 24 || !("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name))) {
                            i3 = i5;
                        } else {
                            i3 = i5;
                            if ("samsung".equals(Build.MANUFACTURER)) {
                                String str10 = Build.DEVICE;
                                if (str10.startsWith("zeroflte") || str10.startsWith("zerolte") || str10.startsWith("zenlte") || "SC-05G".equals(str10) || "marinelteatt".equals(str10) || "404SC".equals(str10) || "SC-04G".equals(str10) || "SCV31".equals(str10)) {
                                    str = str6;
                                    i2 = i7;
                                    i = i3;
                                }
                            }
                            str2 = str9;
                        }
                        if (i6 == 23 && "audio/eac3-joc".equals(str8) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name)) {
                            str = str6;
                            i2 = i7;
                            i = i3;
                        } else {
                            String[] supportedTypes = mediaCodecInfoMo41156EcrQTnpuWeUzy.getSupportedTypes();
                            int length = supportedTypes.length;
                            int i8 = 0;
                            while (true) {
                                if (i8 < length) {
                                    int i9 = i8;
                                    str3 = supportedTypes[i9];
                                    if (!str3.equalsIgnoreCase(str8)) {
                                        i8 = i9 + 1;
                                    }
                                } else if (str8.equals("video/dolby-vision")) {
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                            str4 = null;
                                            break;
                                        }
                                        str3 = "video/dv_hevc";
                                    } else {
                                        str3 = "video/hevcdv";
                                    }
                                } else if (str8.equals("video/mv-hevc")) {
                                    if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                        str4 = null;
                                        break;
                                    }
                                    str3 = "video/x-mvhevc";
                                } else if (str8.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                    str3 = "audio/x-lg-alac";
                                } else if (str8.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                    str3 = "audio/x-lg-flac";
                                } else {
                                    if (!str8.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                        str4 = null;
                                        break;
                                    }
                                    str3 = "audio/lg-ac3";
                                }
                                str4 = str3;
                                break;
                            }
                            if (str4 != null) {
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo41156EcrQTnpuWeUzy.getCapabilitiesForType(str4);
                                    boolean zMo41158ixm2 = zzvyVar2.mo41158ixm("tunneled-playback", str4, capabilitiesForType);
                                    boolean zMo41157RSAaYb = zzvyVar2.mo41157RSAaYb("tunneled-playback", str4, capabilitiesForType);
                                    try {
                                        if (zzvwVar2.f44986ixm) {
                                            if (zMo41158ixm2) {
                                                zMo41158ixm = zzvyVar2.mo41158ixm(str6, str4, capabilitiesForType);
                                                boolean zMo41157RSAaYb2 = zzvyVar2.mo41157RSAaYb(str6, str4, capabilitiesForType);
                                                z = zzvwVar2.f44985EcrQTnpuWeUzy;
                                                if (!z) {
                                                    if (z) {
                                                        if (zMo41158ixm) {
                                                            zMo41158ixm = true;
                                                        }
                                                    }
                                                    i4 = Build.VERSION.SDK_INT;
                                                    str = str6;
                                                    if (i4 >= 29) {
                                                        zIsHardwareAccelerated = mediaCodecInfoMo41156EcrQTnpuWeUzy.isHardwareAccelerated();
                                                    } else if (m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8)) {
                                                        zIsHardwareAccelerated = false;
                                                    } else {
                                                        zIsHardwareAccelerated = true;
                                                    }
                                                    zM41165lCixm = m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8);
                                                    if (i4 >= 29) {
                                                        zIsVendor = mediaCodecInfoMo41156EcrQTnpuWeUzy.isVendor();
                                                    } else {
                                                        strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(mediaCodecInfoMo41156EcrQTnpuWeUzy.getName());
                                                        if (strM37360zyhKqkFVOX.startsWith("omx.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = false;
                                                        }
                                                    }
                                                    if (zZzc) {
                                                        i2 = i7;
                                                        i = i3;
                                                        z2 = zIsVendor;
                                                        z3 = zIsHardwareAccelerated;
                                                        str5 = name;
                                                        if (!zZzc) {
                                                            StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 7);
                                                            sb.append(str5);
                                                            sb.append(".secure");
                                                            arrayList.add(zzvm.m41091zyhKqkFVOX(sb.toString(), str8, str4, capabilitiesForType, z3, zM41165lCixm, z2, false, true));
                                                            break;
                                                            break;
                                                        }
                                                    } else {
                                                        i2 = i7;
                                                        i = i3;
                                                        z2 = zIsVendor;
                                                        z3 = zIsHardwareAccelerated;
                                                        str5 = name;
                                                        if (!zZzc) {
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                            sb2.append(str5);
                                                            sb2.append(".secure");
                                                            arrayList.add(zzvm.m41091zyhKqkFVOX(sb2.toString(), str8, str4, capabilitiesForType, z3, zM41165lCixm, z2, false, true));
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    if (z) {
                                                        if (zMo41158ixm) {
                                                            zMo41158ixm = true;
                                                        }
                                                    }
                                                    i4 = Build.VERSION.SDK_INT;
                                                    str = str6;
                                                    if (i4 >= 29) {
                                                        zIsHardwareAccelerated = mediaCodecInfoMo41156EcrQTnpuWeUzy.isHardwareAccelerated();
                                                    } else if (m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8)) {
                                                        zIsHardwareAccelerated = true;
                                                    } else {
                                                        zIsHardwareAccelerated = false;
                                                    }
                                                    zM41165lCixm = m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8);
                                                    if (i4 >= 29) {
                                                        zIsVendor = mediaCodecInfoMo41156EcrQTnpuWeUzy.isVendor();
                                                    } else {
                                                        strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(mediaCodecInfoMo41156EcrQTnpuWeUzy.getName());
                                                        if (strM37360zyhKqkFVOX.startsWith("omx.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = false;
                                                        }
                                                    }
                                                    if (zZzc) {
                                                        i2 = i7;
                                                        i = i3;
                                                        z2 = zIsVendor;
                                                        z3 = zIsHardwareAccelerated;
                                                        str5 = name;
                                                        if (!zZzc) {
                                                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                            sb3.append(str5);
                                                            sb3.append(".secure");
                                                            arrayList.add(zzvm.m41091zyhKqkFVOX(sb3.toString(), str8, str4, capabilitiesForType, z3, zM41165lCixm, z2, false, true));
                                                            break;
                                                            break;
                                                        }
                                                    } else {
                                                        i2 = i7;
                                                        i = i3;
                                                        z2 = zIsVendor;
                                                        z3 = zIsHardwareAccelerated;
                                                        str5 = name;
                                                        if (!zZzc) {
                                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                            sb4.append(str5);
                                                            sb4.append(".secure");
                                                            arrayList.add(zzvm.m41091zyhKqkFVOX(sb4.toString(), str8, str4, capabilitiesForType, z3, zM41165lCixm, z2, false, true));
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (!zMo41157RSAaYb) {
                                            zMo41158ixm = zzvyVar2.mo41158ixm(str6, str4, capabilitiesForType);
                                            boolean zMo41157RSAaYb3 = zzvyVar2.mo41157RSAaYb(str6, str4, capabilitiesForType);
                                            z = zzvwVar2.f44985EcrQTnpuWeUzy;
                                            if (!z || !zMo41157RSAaYb3) {
                                                if (z) {
                                                    if (zMo41158ixm) {
                                                        zMo41158ixm = true;
                                                    }
                                                }
                                                i4 = Build.VERSION.SDK_INT;
                                                str = str6;
                                                if (i4 >= 29) {
                                                    try {
                                                        zIsHardwareAccelerated = mediaCodecInfoMo41156EcrQTnpuWeUzy.isHardwareAccelerated();
                                                    } catch (Exception e) {
                                                        e = e;
                                                        str5 = name;
                                                        i2 = i7;
                                                        i = i3;
                                                        if (Build.VERSION.SDK_INT == 23) {
                                                        }
                                                        StringBuilder sb5 = new StringBuilder(String.valueOf(str5).length() + 24 + str4.length() + 1);
                                                        sb5.append("Failed to query codec ");
                                                        sb5.append(str5);
                                                        sb5.append(" (");
                                                        sb5.append(str4);
                                                        sb5.append(str9);
                                                        zzeg.m34742oBRSAaY("MediaCodecUtil", sb5.toString());
                                                        throw e;
                                                    }
                                                } else if (m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zM41165lCixm = m41165lCixm(mediaCodecInfoMo41156EcrQTnpuWeUzy, str8);
                                                if (i4 >= 29) {
                                                    zIsVendor = mediaCodecInfoMo41156EcrQTnpuWeUzy.isVendor();
                                                } else {
                                                    strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(mediaCodecInfoMo41156EcrQTnpuWeUzy.getName());
                                                    if (strM37360zyhKqkFVOX.startsWith("omx.google.") || strM37360zyhKqkFVOX.startsWith("c2.android.") || strM37360zyhKqkFVOX.startsWith("c2.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = true;
                                                    }
                                                }
                                                if ((zZzc || z != zMo41158ixm) && (zZzc || z)) {
                                                    i2 = i7;
                                                    i = i3;
                                                    z2 = zIsVendor;
                                                    z3 = zIsHardwareAccelerated;
                                                    str5 = name;
                                                    if (!zZzc && zMo41158ixm) {
                                                        StringBuilder sb6 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                        sb6.append(str5);
                                                        sb6.append(".secure");
                                                        arrayList.add(zzvm.m41091zyhKqkFVOX(sb6.toString(), str8, str4, capabilitiesForType, z3, zM41165lCixm, z2, false, true));
                                                        break;
                                                    }
                                                } else {
                                                    i2 = i7;
                                                    i = i3;
                                                    try {
                                                        zzvm zzvmVarM41091zyhKqkFVOX = zzvm.m41091zyhKqkFVOX(name, str8, str4, capabilitiesForType, zIsHardwareAccelerated, zM41165lCixm, zIsVendor, false, false);
                                                        str5 = name;
                                                        try {
                                                            arrayList.add(zzvmVarM41091zyhKqkFVOX);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            if (Build.VERSION.SDK_INT == 23) {
                                                            }
                                                            StringBuilder sb7 = new StringBuilder(String.valueOf(str5).length() + 24 + str4.length() + 1);
                                                            sb7.append("Failed to query codec ");
                                                            sb7.append(str5);
                                                            sb7.append(" (");
                                                            sb7.append(str4);
                                                            sb7.append(str9);
                                                            zzeg.m34742oBRSAaY("MediaCodecUtil", sb7.toString());
                                                            throw e;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str5 = name;
                                                        if (Build.VERSION.SDK_INT == 23 || arrayList.isEmpty()) {
                                                            StringBuilder sb8 = new StringBuilder(String.valueOf(str5).length() + 24 + str4.length() + 1);
                                                            sb8.append("Failed to query codec ");
                                                            sb8.append(str5);
                                                            sb8.append(" (");
                                                            sb8.append(str4);
                                                            sb8.append(str9);
                                                            zzeg.m34742oBRSAaY("MediaCodecUtil", sb8.toString());
                                                            throw e;
                                                        }
                                                        StringBuilder sb9 = new StringBuilder(String.valueOf(str5).length() + 46);
                                                        sb9.append("Skipping codec ");
                                                        sb9.append(str5);
                                                        sb9.append(" (failed to query capabilities)");
                                                        zzeg.m34742oBRSAaY("MediaCodecUtil", sb9.toString());
                                                    }
                                                }
                                            }
                                        }
                                        str = str6;
                                        i2 = i7;
                                        i = i3;
                                    } catch (Exception e4) {
                                        e = e4;
                                        str = str6;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    str = str6;
                                    str5 = name;
                                    i2 = i7;
                                    i = i3;
                                }
                            } else {
                                str = str6;
                                i2 = i7;
                                i = i3;
                            }
                        }
                        str2 = str9;
                    }
                } else {
                    str = str6;
                    str2 = str7;
                    i2 = iMo41159zyhKqkFVOX;
                    i = i5;
                }
                i5 = i + 1;
                zzvyVar2 = zzvyVar;
                iMo41159zyhKqkFVOX = i2;
                str7 = str2;
                str6 = str;
                zzvwVar2 = zzvwVar;
            }
            return arrayList;
        } catch (Exception e6) {
            throw new zzvx(e6, null);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzvm m41168zyhKqkFVOX() {
        List listM41162EcrQTnpuWeUzy = m41162EcrQTnpuWeUzy("audio/raw", false, false);
        if (listM41162EcrQTnpuWeUzy.isEmpty()) {
            return null;
        }
        return (zzvm) listM41162EcrQTnpuWeUzy.get(0);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static MediaCodecInfo.CodecProfileLevel m41169jtfZsNJMlC(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m41170qkFVOXoBRSAaY(zzv zzvVar) {
        zzdp zzdpVarM34076jtfZsNJMlC;
        String str = zzvVar.f44838EcrQTnpuWeU;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (zzdpVarM34076jtfZsNJMlC = zzdq.m34076jtfZsNJMlC(zzvVar)) != null && zzdpVarM34076jtfZsNJMlC.m33936ixm()) {
            int iM33937zyhKqkFVOX = zzdpVarM34076jtfZsNJMlC.m33937zyhKqkFVOX();
            if (iM33937zyhKqkFVOX == 16 || iM33937zyhKqkFVOX == 256) {
                return "video/hevc";
            }
            if (iM33937zyhKqkFVOX == 512) {
                return "video/avc";
            }
            if (iM33937zyhKqkFVOX == 1024) {
                zzi zziVar = zzvVar.f44834lCixm;
                if (zziVar != null && zziVar.f43180ixm == 6 && zziVar.f43178EcrQTnpuWeUzy == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static List m41171oBRSAaY(final Context context, List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        m41164fZsNJMl(arrayList, new zzwe() { // from class: com.google.android.gms.internal.ads.zzwd
            @Override // com.google.android.gms.internal.ads.zzwe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ int mo41161RSAaYb(Object obj) {
                HashMap map = zzwf.f44994zyhKqkFVOX;
                return ((zzvm) obj).m41095RSAaYb(context, zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }
}
