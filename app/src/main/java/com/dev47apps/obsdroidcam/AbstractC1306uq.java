package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1306uq extends CoordinatorLayout.Behavior {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f20126EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f20127ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public C1351vq f20128zyhKqkFVOX;

    public AbstractC1306uq() {
        this.f20126EcrQTnpuWeUzy = 0;
        this.f20127ixm = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
        mo21619lCixm(coordinatorLayout, view, i);
        if (this.f20128zyhKqkFVOX == null) {
            this.f20128zyhKqkFVOX = new C1351vq(view);
        }
        this.f20128zyhKqkFVOX.m21689ixm();
        this.f20128zyhKqkFVOX.m21690zyhKqkFVOX();
        int i2 = this.f20126EcrQTnpuWeUzy;
        if (i2 != 0) {
            this.f20128zyhKqkFVOX.m21691oBRSAaY(i2);
            this.f20126EcrQTnpuWeUzy = 0;
        }
        int i3 = this.f20127ixm;
        if (i3 == 0) {
            return true;
        }
        this.f20128zyhKqkFVOX.m21688RSAaYb(i3);
        this.f20127ixm = 0;
        return true;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void mo21619lCixm(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.m3426ZsNJMlCixm(view, i);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int mo21620zyhKqkFVO() {
        C1351vq c1351vq = this.f20128zyhKqkFVOX;
        if (c1351vq != null) {
            return c1351vq.m21687EcrQTnpuWeUzy();
        }
        return 0;
    }

    public AbstractC1306uq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20126EcrQTnpuWeUzy = 0;
        this.f20127ixm = 0;
    }
}
