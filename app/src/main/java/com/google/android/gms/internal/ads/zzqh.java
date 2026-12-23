package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.dev47apps.obsdroidcam.ixm;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqh {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zzgwp f44386lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzgwm f44387puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzgwm f44388jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final zzqh f44389qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzgwm f44390oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f44391EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgwm f44392RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwm f44393ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseArray f44394zyhKqkFVOX = new SparseArray();

    static {
        zzgwm zzgwmVarM37563zyhKqkFVOX = zzgwm.m37563zyhKqkFVOX(12);
        f44390oBRSAaY = zzgwmVarM37563zyhKqkFVOX;
        zzgwm zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
        f44388jtfZsNJMlC = zzgwmVarM37552EcrQTnpuWeU;
        f44389qkFVOXoBRSAaY = new zzqh(zzgwm.m37563zyhKqkFVOX(zzqg.f44382RSAaYb), zzgwmVarM37563zyhKqkFVOX, zzgwmVarM37552EcrQTnpuWeU);
        f44387puWeUzyhK = zzgwm.m37557DjtfZsNJMl(2, 5, 6);
        zzgwo zzgwoVar = new zzgwo();
        zzgwoVar.m37570zyhKqkFVOX(5, 6);
        zzgwoVar.m37570zyhKqkFVOX(17, 6);
        zzgwoVar.m37570zyhKqkFVOX(7, 6);
        zzgwoVar.m37570zyhKqkFVOX(30, 10);
        zzgwoVar.m37570zyhKqkFVOX(18, 6);
        zzgwoVar.m37570zyhKqkFVOX(6, 8);
        zzgwoVar.m37570zyhKqkFVOX(8, 8);
        zzgwoVar.m37570zyhKqkFVOX(14, 8);
        f44386lCixm = zzgwoVar.m37569ixm();
    }

    public zzqh(List list, List list2, List list3) {
        for (int i = 0; i < list.size(); i++) {
            zzqg zzqgVar = (zzqg) list.get(i);
            this.f44394zyhKqkFVOX.put(zzqgVar.f44385zyhKqkFVOX, zzqgVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.f44394zyhKqkFVOX.size(); i2++) {
            iMax = Math.max(iMax, ((zzqg) this.f44394zyhKqkFVOX.valueAt(i2)).f44383EcrQTnpuWeUzy);
        }
        this.f44391EcrQTnpuWeUzy = iMax;
        this.f44393ixm = zzgwm.m37560AaYbLdHgwGPDjtfZ(list2);
        this.f44392RSAaYb = zzgwm.m37560AaYbLdHgwGPDjtfZ(list3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzqh m40634EcrQTnpuWeUzy(Context context, Intent intent, zzd zzdVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerM32565zyhKqkFVOX = zzcj.m32565zyhKqkFVOX(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List audioDevicesForAttributes = audioManagerM32565zyhKqkFVOX.getAudioDevicesForAttributes(zzdVar.m33497zyhKqkFVOX());
                if (audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo = null;
                } else {
                    audioDeviceInfo = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
                }
            } else {
                audioDeviceInfo = null;
            }
        }
        zzgwm zzgwmVarM41012zyhKqkFVOX = audioDeviceInfo != null ? zzub.m41012zyhKqkFVOX(audioDeviceInfo) : f44390oBRSAaY;
        if (Build.VERSION.SDK_INT >= 33 && (zzfl.m35676EcrQTnpuWeU(context) || zzfl.m35713zyhKqkFVOX(context))) {
            List directProfilesForAttributes = audioManagerM32565zyhKqkFVOX.getDirectProfilesForAttributes(zzdVar.m33497zyhKqkFVOX());
            HashMap map = new HashMap();
            map.put(2, new HashSet(zzhah.m37725qkFVOXoBRSAaY(12)));
            for (int i = 0; i < directProfilesForAttributes.size(); i++) {
                AudioProfile audioProfileM22063zyhKqkFVOX = ixm.m22063zyhKqkFVOX(directProfilesForAttributes.get(i));
                if (audioProfileM22063zyhKqkFVOX.getEncapsulationType() != 1) {
                    int format = audioProfileM22063zyhKqkFVOX.getFormat();
                    if (zzfl.m35673RSAaYb(format) || f44386lCixm.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(zzhah.m37725qkFVOXoBRSAaY(audioProfileM22063zyhKqkFVOX.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(zzhah.m37725qkFVOXoBRSAaY(audioProfileM22063zyhKqkFVOX.getChannelMasks())));
                        }
                    }
                }
            }
            zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
            zzgwj zzgwjVar = new zzgwj();
            for (Map.Entry entry : map.entrySet()) {
                zzgwjVar.m37550qkFVOXoBRSAaY(new zzqg(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new zzqh(zzgwjVar.m37547fZsNJMl(), zzgwmVarM41012zyhKqkFVOX, list);
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? audioManagerM32565zyhKqkFVOX.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (zztu.m40985zyhKqkFVOX(audioDeviceInfo2.getType())) {
                return new zzqh(zzgwm.m37563zyhKqkFVOX(zzqg.f44382RSAaYb), zzgwmVarM41012zyhKqkFVOX, list);
            }
        }
        zzgwv zzgwvVar = new zzgwv();
        zzgwvVar.m37586qkFVOXoBRSAaY(2);
        if (Build.VERSION.SDK_INT >= 29 && (zzfl.m35676EcrQTnpuWeU(context) || zzfl.m35713zyhKqkFVOX(context))) {
            zzgzb zzgzbVar2 = zzgwm.f41865EcrQTnpuWeUz;
            zzgwj zzgwjVar2 = new zzgwj();
            zzgza it = f44386lCixm.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= zzfl.m35709jtfZsNJMlC(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), zzdVar.m33497zyhKqkFVOX())) {
                    zzgwjVar2.m37550qkFVOXoBRSAaY(num);
                }
            }
            zzgwjVar2.m37550qkFVOXoBRSAaY(2);
            zzgwvVar.m37585puWeUzyhK(zzgwjVar2.m37547fZsNJMl());
            return new zzqh(m40636puWeUzyhK(zzhah.m37724jtfZsNJMlC(zzgwvVar.m37584lCixm()), 10), zzgwmVarM41012zyhKqkFVOX, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || m40638qkFVOXoBRSAaY()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzgwvVar.m37585puWeUzyhK(f44387puWeUzyhK);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new zzqh(m40636puWeUzyhK(zzhah.m37724jtfZsNJMlC(zzgwvVar.m37584lCixm()), 10), zzgwmVarM41012zyhKqkFVOX, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zzgwvVar.m37585puWeUzyhK(zzhah.m37725qkFVOXoBRSAaY(intArrayExtra));
        }
        return new zzqh(m40636puWeUzyhK(zzhah.m37724jtfZsNJMlC(zzgwvVar.m37584lCixm()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), zzgwmVarM41012zyhKqkFVOX, list);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Uri m40635ixm() {
        if (m40638qkFVOXoBRSAaY()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static zzgwm m40636puWeUzyhK(int[] iArr, int i) {
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            zzgwjVar.m37550qkFVOXoBRSAaY(new zzqg(i2, i));
        }
        return zzgwjVar.m37547fZsNJMl();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzqh m40637zyhKqkFVOX(Context context, zzd zzdVar, AudioDeviceInfo audioDeviceInfo, List list) {
        return m40634EcrQTnpuWeUzy(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzdVar, audioDeviceInfo, list);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m40638qkFVOXoBRSAaY() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqh)) {
            return false;
        }
        zzqh zzqhVar = (zzqh) obj;
        SparseArray sparseArray = this.f44394zyhKqkFVOX;
        SparseArray sparseArray2 = zzqhVar.f44394zyhKqkFVOX;
        String str = zzfl.f39469zyhKqkFVOX;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (Objects.equals(sparseArray.valueAt(i), sparseArray2.get(sparseArray.keyAt(i)))) {
                    }
                }
                if (this.f44391EcrQTnpuWeUzy != zzqhVar.f44391EcrQTnpuWeUzy) {
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.f44391EcrQTnpuWeUzy != zzqhVar.f44391EcrQTnpuWeUzy && Objects.equals(this.f44393ixm, zzqhVar.f44393ixm) && Objects.equals(this.f44392RSAaYb, zzqhVar.f44392RSAaYb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        String str = zzfl.f39469zyhKqkFVOX;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.f44394zyhKqkFVOX;
        if (i >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iKeyAt = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
            }
            iContentHashCode = iKeyAt;
        }
        return (((((this.f44391EcrQTnpuWeUzy * 31) + iContentHashCode) * 31) + Objects.hashCode(this.f44393ixm)) * 31) + Objects.hashCode(this.f44392RSAaYb);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgwm m40639RSAaYb() {
        return this.f44393ixm;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[PHI: r1
  0x003a: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:11:0x002c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Pair m40640jtfZsNJMlC(zzv zzvVar, zzd zzdVar) {
        String str = zzvVar.f44838EcrQTnpuWeU;
        str.getClass();
        int iM30070qkFVOXoBRSAaY = zzas.m30070qkFVOXoBRSAaY(str, zzvVar.f44861YbLdHgwGPDjtfZsN);
        if (!f44386lCixm.containsKey(Integer.valueOf(iM30070qkFVOXoBRSAaY))) {
            return null;
        }
        int i = 8;
        if (iM30070qkFVOXoBRSAaY != 18) {
            if (iM30070qkFVOXoBRSAaY != 8) {
                if (iM30070qkFVOXoBRSAaY == 30 && !zzfl.m35700EcrQTnpuWeUz(this.f44394zyhKqkFVOX, 30)) {
                    iM30070qkFVOXoBRSAaY = 7;
                }
            } else if (zzfl.m35700EcrQTnpuWeUz(this.f44394zyhKqkFVOX, 8)) {
                iM30070qkFVOXoBRSAaY = 8;
                if (iM30070qkFVOXoBRSAaY == 30) {
                    iM30070qkFVOXoBRSAaY = 7;
                }
            } else {
                iM30070qkFVOXoBRSAaY = 7;
            }
        } else if (zzfl.m35700EcrQTnpuWeUz(this.f44394zyhKqkFVOX, 18)) {
            iM30070qkFVOXoBRSAaY = 18;
            if (iM30070qkFVOXoBRSAaY != 8) {
                if (iM30070qkFVOXoBRSAaY == 30) {
                    iM30070qkFVOXoBRSAaY = 7;
                }
            } else if (zzfl.m35700EcrQTnpuWeUz(this.f44394zyhKqkFVOX, 8)) {
                iM30070qkFVOXoBRSAaY = 8;
                if (iM30070qkFVOXoBRSAaY == 30) {
                    iM30070qkFVOXoBRSAaY = 7;
                }
            } else {
                iM30070qkFVOXoBRSAaY = 7;
            }
        } else {
            iM30070qkFVOXoBRSAaY = 6;
        }
        SparseArray sparseArray = this.f44394zyhKqkFVOX;
        if (!zzfl.m35700EcrQTnpuWeUz(sparseArray, iM30070qkFVOXoBRSAaY)) {
            return null;
        }
        zzqg zzqgVar = (zzqg) sparseArray.get(iM30070qkFVOXoBRSAaY);
        zzqgVar.getClass();
        int iM40632EcrQTnpuWeUzy = zzvVar.f44841EcrQTnpuWeU;
        if (iM40632EcrQTnpuWeUzy == -1 || iM30070qkFVOXoBRSAaY == 18) {
            int i2 = zzvVar.f44854Cixm;
            if (i2 == -1) {
                i2 = 48000;
            }
            iM40632EcrQTnpuWeUzy = zzqgVar.m40632EcrQTnpuWeUzy(i2, zzdVar);
        } else if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!zzqgVar.m40633zyhKqkFVOX(iM40632EcrQTnpuWeUzy)) {
                return null;
            }
        } else if (iM40632EcrQTnpuWeUzy > 10) {
            return null;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 28) {
            i = iM40632EcrQTnpuWeUzy;
        } else if (iM40632EcrQTnpuWeUzy != 7) {
            if (iM40632EcrQTnpuWeUzy == 3 || iM40632EcrQTnpuWeUzy == 4 || iM40632EcrQTnpuWeUzy == 5) {
                i = 6;
            } else {
                i = iM40632EcrQTnpuWeUzy;
            }
        }
        if (i3 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iM35714oBRSAaY = zzfl.m35714oBRSAaY(i);
        if (iM35714oBRSAaY != 0) {
            return Pair.create(Integer.valueOf(iM30070qkFVOXoBRSAaY), Integer.valueOf(iM35714oBRSAaY));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgwm m40641oBRSAaY() {
        return this.f44392RSAaYb;
    }

    public final String toString() {
        zzgwm zzgwmVar = this.f44392RSAaYb;
        zzgwm zzgwmVar2 = this.f44393ixm;
        String string = this.f44394zyhKqkFVOX.toString();
        String strValueOf = String.valueOf(zzgwmVar2);
        String strValueOf2 = String.valueOf(zzgwmVar);
        int i = this.f44391EcrQTnpuWeUzy;
        int length = String.valueOf(i).length();
        int length2 = string.length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + strValueOf.length() + 26 + strValueOf2.length() + 1);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", audioProfiles=");
        sb.append(string);
        sb.append(", speakerLayoutChannelMasks=");
        sb.append(strValueOf);
        sb.append(", spatializerChannelMasks=");
        sb.append(strValueOf2);
        sb.append(IYMZFCeqcg.XgwDnMbYXHzwEyt);
        return sb.toString();
    }
}
