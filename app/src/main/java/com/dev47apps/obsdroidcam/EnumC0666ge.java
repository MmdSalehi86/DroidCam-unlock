package com.dev47apps.obsdroidcam;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0666ge {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final SparseArray f19056lCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f19064hKqkFVOX;

    static {
        EnumC0666ge enumC0666ge = DEFAULT;
        EnumC0666ge enumC0666ge2 = UNMETERED_ONLY;
        EnumC0666ge enumC0666ge3 = UNMETERED_OR_DAILY;
        EnumC0666ge enumC0666ge4 = FAST_IF_RADIO_AWAKE;
        EnumC0666ge enumC0666ge5 = NEVER;
        EnumC0666ge enumC0666ge6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        f19056lCixm = sparseArray;
        sparseArray.put(0, enumC0666ge);
        sparseArray.put(1, enumC0666ge2);
        sparseArray.put(2, enumC0666ge3);
        sparseArray.put(3, enumC0666ge4);
        sparseArray.put(4, enumC0666ge5);
        sparseArray.put(-1, enumC0666ge6);
    }

    EnumC0666ge(int i) {
        this.f19064hKqkFVOX = i;
    }
}
