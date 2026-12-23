package com.iab.omid.library.vungle.adsession;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;

/* JADX INFO: loaded from: classes2.dex */
public enum DeviceCategory {
    CTV("ctv"),
    MOBILE(SqRlGGiSd.wgVSRkFZgBAgNii),
    OTHER("other");

    private final String deviceCategory;

    DeviceCategory(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
