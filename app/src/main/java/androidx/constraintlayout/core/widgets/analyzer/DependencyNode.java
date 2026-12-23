package androidx.constraintlayout.core.widgets.analyzer;

import androidx.fragment.app.zb.TmKfQlOa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements Dependency {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public WidgetRun f3392RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f3399jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f3400qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Dependency f3397zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f3390EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f3395ixm = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Type f3401oBRSAaY = Type.UNKNOWN;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f3396puWeUzyhK = 1;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DimensionDependency f3394lCixm = null;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f3393fZsNJMl = false;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public List f3398YbLdHgwGPDjtfZsN = new ArrayList();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public List f3391DjtfZs = new ArrayList();

    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f3392RSAaYb = widgetRun;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2824EcrQTnpuWeUzy(Dependency dependency) {
        this.f3398YbLdHgwGPDjtfZsN.add(dependency);
        if (this.f3393fZsNJMl) {
            dependency.mo2805zyhKqkFVOX(dependency);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo2825RSAaYb(int i) {
        if (this.f3393fZsNJMl) {
            return;
        }
        this.f3393fZsNJMl = true;
        this.f3400qkFVOXoBRSAaY = i;
        for (Dependency dependency : this.f3398YbLdHgwGPDjtfZsN) {
            dependency.mo2805zyhKqkFVOX(dependency);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m2826ixm() {
        this.f3391DjtfZs.clear();
        this.f3398YbLdHgwGPDjtfZsN.clear();
        this.f3393fZsNJMl = false;
        this.f3400qkFVOXoBRSAaY = 0;
        this.f3395ixm = false;
        this.f3390EcrQTnpuWeUzy = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        Iterator it = this.f3391DjtfZs.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f3393fZsNJMl) {
                return;
            }
        }
        this.f3395ixm = true;
        Dependency dependency2 = this.f3397zyhKqkFVOX;
        if (dependency2 != null) {
            dependency2.mo2805zyhKqkFVOX(this);
        }
        if (this.f3390EcrQTnpuWeUzy) {
            this.f3392RSAaYb.mo2805zyhKqkFVOX(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i = 0;
        for (DependencyNode dependencyNode2 : this.f3391DjtfZs) {
            if (!(dependencyNode2 instanceof DimensionDependency)) {
                i++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i == 1 && dependencyNode.f3393fZsNJMl) {
            DimensionDependency dimensionDependency = this.f3394lCixm;
            if (dimensionDependency != null) {
                if (!dimensionDependency.f3393fZsNJMl) {
                    return;
                } else {
                    this.f3399jtfZsNJMlC = this.f3396puWeUzyhK * dimensionDependency.f3400qkFVOXoBRSAaY;
                }
            }
            mo2825RSAaYb(dependencyNode.f3400qkFVOXoBRSAaY + this.f3399jtfZsNJMlC);
        }
        Dependency dependency3 = this.f3397zyhKqkFVOX;
        if (dependency3 != null) {
            dependency3.mo2805zyhKqkFVOX(this);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3392RSAaYb.f3443EcrQTnpuWeUzy.m2594lCixm());
        sb.append(":");
        sb.append(this.f3401oBRSAaY);
        sb.append("(");
        sb.append(this.f3393fZsNJMl ? Integer.valueOf(this.f3400qkFVOXoBRSAaY) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f3391DjtfZs.size());
        sb.append(TmKfQlOa.ihGzdMRWxMQc);
        sb.append(this.f3398YbLdHgwGPDjtfZsN.size());
        sb.append(">");
        return sb.toString();
    }
}
