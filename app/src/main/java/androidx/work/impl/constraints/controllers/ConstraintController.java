package androidx.work.impl.constraints.controllers;

import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintController<T> implements ConstraintListener<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object f15890EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public OnConstraintUpdatedCallback f15891RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ConstraintTracker f15892ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f15893zyhKqkFVOX = new ArrayList();

    public interface OnConstraintUpdatedCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo15893EcrQTnpuWeUzy(List list);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo15896zyhKqkFVOX(List list);
    }

    public ConstraintController(ConstraintTracker constraintTracker) {
        this.f15892ixm = constraintTracker;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract boolean mo15898EcrQTnpuWeUzy(WorkSpec workSpec);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m15902RSAaYb(String str) {
        Object obj = this.f15890EcrQTnpuWeUzy;
        return obj != null && mo15900ixm(obj) && this.f15893zyhKqkFVOX.contains(str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract boolean mo15900ixm(Object obj);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15903puWeUzyhK(OnConstraintUpdatedCallback onConstraintUpdatedCallback, Object obj) {
        if (this.f15893zyhKqkFVOX.isEmpty() || onConstraintUpdatedCallback == null) {
            return;
        }
        if (obj == null || mo15900ixm(obj)) {
            onConstraintUpdatedCallback.mo15893EcrQTnpuWeUzy(this.f15893zyhKqkFVOX);
        } else {
            onConstraintUpdatedCallback.mo15896zyhKqkFVOX(this.f15893zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.constraints.ConstraintListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15888zyhKqkFVOX(Object obj) {
        this.f15890EcrQTnpuWeUzy = obj;
        m15903puWeUzyhK(this.f15891RSAaYb, obj);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m15904jtfZsNJMlC() {
        if (this.f15893zyhKqkFVOX.isEmpty()) {
            return;
        }
        this.f15893zyhKqkFVOX.clear();
        this.f15892ixm.m15922ixm(this);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m15905qkFVOXoBRSAaY(OnConstraintUpdatedCallback onConstraintUpdatedCallback) {
        if (this.f15891RSAaYb != onConstraintUpdatedCallback) {
            this.f15891RSAaYb = onConstraintUpdatedCallback;
            m15903puWeUzyhK(onConstraintUpdatedCallback, this.f15890EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m15906oBRSAaY(Iterable iterable) {
        this.f15893zyhKqkFVOX.clear();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            WorkSpec workSpec = (WorkSpec) it.next();
            if (mo15898EcrQTnpuWeUzy(workSpec)) {
                this.f15893zyhKqkFVOX.add(workSpec.f15999zyhKqkFVOX);
            }
        }
        if (this.f15893zyhKqkFVOX.isEmpty()) {
            this.f15892ixm.m15922ixm(this);
        } else {
            this.f15892ixm.m15923zyhKqkFVOX(this);
        }
        m15903puWeUzyhK(this.f15891RSAaYb, this.f15890EcrQTnpuWeUzy);
    }
}
