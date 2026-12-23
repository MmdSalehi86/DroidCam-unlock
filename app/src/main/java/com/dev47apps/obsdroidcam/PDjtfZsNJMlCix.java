package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㗃P㒈D㘀j㰸Ç㷏t㨬âᲡÛきf㲹Á㸓àⰌZᓞè㰇ÙᏨsᶱN㛃J㕈À㠥ð㕣M㿙éᎯúᒺlᣪþ㿬ùᓝòᅞÿᣈCἒµၓñ㩶å㓋iᨼx, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class PDjtfZsNJMlCix extends AbstractC0292Og {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f22610EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f22611zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0292Og) {
            AbstractC0292Og abstractC0292Og = (AbstractC0292Og) obj;
            if (this.f22611zyhKqkFVOX.equals(abstractC0292Og.mo18369oBRSAaY()) && this.f22610EcrQTnpuWeUzy.equals(abstractC0292Og.mo18366puWeUzyhK())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f22611zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ this.f22610EcrQTnpuWeUzy.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f22611zyhKqkFVOX + ", values=" + this.f22610EcrQTnpuWeUzy + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0292Og
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public Map mo18366puWeUzyhK() {
        return this.f22610EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0292Og
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public InterfaceC2192KqkFVOXoB mo18369oBRSAaY() {
        return this.f22611zyhKqkFVOX;
    }

    public PDjtfZsNJMlCix(InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB, Map map) {
        if (interfaceC2192KqkFVOXoB != null) {
            this.f22611zyhKqkFVOX = interfaceC2192KqkFVOXoB;
            if (map != null) {
                this.f22610EcrQTnpuWeUzy = map;
                return;
            }
            throw new NullPointerException(IYMZFCeqcg.dlrXzi);
        }
        throw new NullPointerException("Null clock");
    }
}
