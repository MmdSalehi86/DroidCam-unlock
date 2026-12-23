package com.applovin.impl;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {
    private static final SimpleDateFormat a;

    public static synchronized String a(long j) {
        return a.format(new Date(j));
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(QoFXof.PfyQCxDaZVdIaJy, Locale.US);
        a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }
}
