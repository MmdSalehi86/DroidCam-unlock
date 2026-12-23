package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0751iH;
import com.dev47apps.obsdroidcam.ixm;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class zzub {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzgwm f44770zyhKqkFVOX = zzgwm.m37563zyhKqkFVOX(12);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzgwm m41011EcrQTnpuWeUzy(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new Function() { // from class: com.google.android.gms.internal.ads.zzua
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
            }
        }).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileM22063zyhKqkFVOX = ixm.m22063zyhKqkFVOX(it.next());
            if (audioProfileM22063zyhKqkFVOX.getEncapsulationType() != 1 && zzfl.m35673RSAaYb(audioProfileM22063zyhKqkFVOX.getFormat())) {
                for (int i : audioProfileM22063zyhKqkFVOX.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return zzgwm.m37560AaYbLdHgwGPDjtfZ(treeSet);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x019a A[RETURN] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgwm m41012zyhKqkFVOX(AudioDeviceInfo audioDeviceInfo) {
        int type;
        zzgwm zzgwmVarM41011EcrQTnpuWeUzy;
        zzgwm zzgwmVarM37552EcrQTnpuWeU;
        int speakerLayoutChannelMask;
        if (!zztu.m40985zyhKqkFVOX(audioDeviceInfo.getType())) {
            if (audioDeviceInfo.getType() == 1) {
                return zzgwm.m37563zyhKqkFVOX(4);
            }
            if (audioDeviceInfo.getType() == 2) {
                if (Build.VERSION.SDK_INT >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return zzgwm.m37563zyhKqkFVOX(Integer.valueOf(speakerLayoutChannelMask));
                }
                zzeg.m34738ixm("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return f44770zyhKqkFVOX;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 31 && audioDeviceInfo.getType() == 10) {
                zzgwm zzgwmVarM41011EcrQTnpuWeUzy2 = m41011EcrQTnpuWeUzy(audioDeviceInfo);
                if (!zzgwmVarM41011EcrQTnpuWeUzy2.isEmpty()) {
                    return zzgwmVarM41011EcrQTnpuWeUzy2;
                }
                zzgwm zzgwmVarM40660zyhKqkFVOX = zzqq.m40660zyhKqkFVOX(audioDeviceInfo.getAudioDescriptors());
                if (!zzgwmVarM40660zyhKqkFVOX.isEmpty()) {
                    return zzgwmVarM40660zyhKqkFVOX;
                }
            } else if (i >= 31) {
                int type2 = audioDeviceInfo.getType();
                if (i >= 31 && type2 == 29) {
                    zzgwm zzgwmVarM41011EcrQTnpuWeUzy3 = m41011EcrQTnpuWeUzy(audioDeviceInfo);
                    if (!zzgwmVarM41011EcrQTnpuWeUzy3.isEmpty()) {
                        return zzgwmVarM41011EcrQTnpuWeUzy3;
                    }
                    List audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                    if (i >= 34) {
                        if (i < 34 || audioDescriptors == null) {
                            zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = audioDescriptors.iterator();
                            while (it.hasNext()) {
                                AudioDescriptor audioDescriptorM20465zyhKqkFVOX = AbstractC0751iH.m20465zyhKqkFVOX(it.next());
                                if (audioDescriptorM20465zyhKqkFVOX.getStandard() == 2) {
                                    byte[] descriptor = audioDescriptorM20465zyhKqkFVOX.getDescriptor();
                                    int length = descriptor.length;
                                    if (length != 3) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 21);
                                        sb.append("Invalid SADB length: ");
                                        sb.append(length);
                                        zzeg.m34738ixm("AudioDescriptorUtil", sb.toString());
                                    } else {
                                        int i2 = 0;
                                        if (Build.VERSION.SDK_INT >= 34) {
                                            byte b = descriptor[0];
                                            i2 = 1 == (b & 1) ? 12 : 0;
                                            if ((b & 2) != 0) {
                                                i2 |= 32;
                                            }
                                            if ((b & 4) != 0) {
                                                i2 |= 16;
                                            }
                                            if ((b & 8) != 0) {
                                                i2 |= 192;
                                            }
                                            if ((b & 16) != 0) {
                                                i2 |= Segment.SHARE_MINIMUM;
                                            }
                                            if ((b & 32) != 0) {
                                                i2 |= 768;
                                            }
                                            if ((b & 128) != 0) {
                                                i2 |= 201326592;
                                            }
                                            byte b2 = descriptor[1];
                                            if ((b2 & 1) != 0) {
                                                i2 |= 81920;
                                            }
                                            if ((b2 & 2) != 0) {
                                                i2 |= Segment.SIZE;
                                            }
                                            if ((b2 & 4) != 0) {
                                                i2 |= 32768;
                                            }
                                            if ((b2 & 8) != 0) {
                                                i2 |= 6144;
                                            }
                                            if ((b2 & 16) != 0) {
                                                i2 |= 33554432;
                                            }
                                            if ((b2 & 32) != 0) {
                                                i2 |= 262144;
                                            }
                                            if ((b2 & 64) != 0) {
                                                i2 |= 6144;
                                            }
                                            if ((b2 & 128) != 0) {
                                                i2 |= 3145728;
                                            }
                                            byte b3 = descriptor[2];
                                            if ((b3 & 1) != 0) {
                                                i2 |= 655360;
                                            }
                                            if ((b3 & 2) != 0) {
                                                i2 = 8388608 | i2;
                                            }
                                            if ((b3 & 4) != 0) {
                                                i2 |= 20971520;
                                            }
                                        }
                                        arrayList.add(Integer.valueOf(i2));
                                    }
                                }
                            }
                            arrayList.sort(new Comparator() { // from class: com.google.android.gms.internal.ads.zzqo
                                @Override // java.util.Comparator
                                public final /* synthetic */ int compare(Object obj, Object obj2) {
                                    return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
                                }
                            });
                            zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37560AaYbLdHgwGPDjtfZ(arrayList);
                        }
                        if (!zzgwmVarM37552EcrQTnpuWeU.isEmpty()) {
                            return zzgwmVarM37552EcrQTnpuWeU;
                        }
                    }
                    zzgwm zzgwmVarM40660zyhKqkFVOX2 = zzqq.m40660zyhKqkFVOX(audioDescriptors);
                    if (!zzgwmVarM40660zyhKqkFVOX2.isEmpty()) {
                        return zzgwmVarM40660zyhKqkFVOX2;
                    }
                } else if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                    zzgwmVarM41011EcrQTnpuWeUzy = m41011EcrQTnpuWeUzy(audioDeviceInfo);
                    if (!zzgwmVarM41011EcrQTnpuWeUzy.isEmpty()) {
                        return zzgwmVarM41011EcrQTnpuWeUzy;
                    }
                }
            } else if (i >= 31) {
                zzgwmVarM41011EcrQTnpuWeUzy = m41011EcrQTnpuWeUzy(audioDeviceInfo);
                if (!zzgwmVarM41011EcrQTnpuWeUzy.isEmpty()) {
                    return zzgwmVarM41011EcrQTnpuWeUzy;
                }
            }
        }
        return f44770zyhKqkFVOX;
    }
}
