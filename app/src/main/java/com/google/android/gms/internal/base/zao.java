package com.google.android.gms.internal.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class zao extends ContextCompat {
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Intent m41431RSAaYbLdHgwGP(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (zan.m41430zyhKqkFVOX()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, true != zan.m41430zyhKqkFVOX() ? 0 : 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
