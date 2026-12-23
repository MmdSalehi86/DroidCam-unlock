package com.dev47apps.obsdroidcam;

import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.CuesWithTimingSubtitle;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class Yk {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Subtitle m19417zyhKqkFVOX(SubtitleParser subtitleParser, byte[] bArr, int i, int i2) {
        final TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        SubtitleParser.OutputOptions outputOptions = SubtitleParser.OutputOptions.f12667ixm;
        Objects.requireNonNull(zyhkqkfvoxM22160EcrQTnpuWeU);
        subtitleParser.mo12794zyhKqkFVOX(bArr, i, i2, outputOptions, new Consumer() { // from class: com.dev47apps.obsdroidcam.Xk
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX((CuesWithTiming) obj);
            }
        });
        return new CuesWithTimingSubtitle(zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m19416EcrQTnpuWeUzy(SubtitleParser subtitleParser) {
    }
}
