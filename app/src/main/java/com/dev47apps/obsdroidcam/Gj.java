package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Gj extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Gj$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends LinearSmoothScroller {
        public zyhKqkFVOX(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public float mo14157xm(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public Gj(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ */
    public void mo14124hKqkFVOX(RecyclerView recyclerView, RecyclerView.State state, int i) {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(recyclerView.getContext());
        zyhkqkfvox.m14559EcrQTnpuWeU(i);
        m14477ZsNJMlCi(zyhkqkfvox);
    }
}
