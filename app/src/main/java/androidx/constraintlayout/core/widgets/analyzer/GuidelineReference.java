package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Guideline;

/* JADX INFO: loaded from: classes.dex */
class GuidelineReference extends WidgetRun {
    public GuidelineReference(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f3245oBRSAaY.mo2806jtfZsNJMlC();
        constraintWidget.f3237jtfZsNJMlC.mo2806jtfZsNJMlC();
        this.f3450jtfZsNJMlC = ((Guideline) constraintWidget).m2761ixm();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2801RSAaYb() {
        Guideline guideline = (Guideline) this.f3443EcrQTnpuWeUzy;
        int iM2758oBRSAaYbLdHgwGPDj = guideline.m2758oBRSAaYbLdHgwGPDj();
        int iM2753xa7fb02d5 = guideline.m2753xa7fb02d5();
        guideline.m2754fZsNJMlCixm();
        if (guideline.m2761ixm() == 1) {
            if (iM2758oBRSAaYbLdHgwGPDj != -1) {
                this.f3448puWeUzyhK.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3448puWeUzyhK);
                this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                this.f3448puWeUzyhK.f3399jtfZsNJMlC = iM2758oBRSAaYbLdHgwGPDj;
            } else if (iM2753xa7fb02d5 != -1) {
                this.f3448puWeUzyhK.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3446lCixm);
                this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                this.f3448puWeUzyhK.f3399jtfZsNJMlC = -iM2753xa7fb02d5;
            } else {
                DependencyNode dependencyNode = this.f3448puWeUzyhK;
                dependencyNode.f3390EcrQTnpuWeUzy = true;
                dependencyNode.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3446lCixm);
                this.f3443EcrQTnpuWeUzy.f3172.f3245oBRSAaY.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
            }
            m2840zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3448puWeUzyhK);
            m2840zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3446lCixm);
            return;
        }
        if (iM2758oBRSAaYbLdHgwGPDj != -1) {
            this.f3448puWeUzyhK.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3448puWeUzyhK);
            this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
            this.f3448puWeUzyhK.f3399jtfZsNJMlC = iM2758oBRSAaYbLdHgwGPDj;
        } else if (iM2753xa7fb02d5 != -1) {
            this.f3448puWeUzyhK.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3446lCixm);
            this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
            this.f3448puWeUzyhK.f3399jtfZsNJMlC = -iM2753xa7fb02d5;
        } else {
            DependencyNode dependencyNode2 = this.f3448puWeUzyhK;
            dependencyNode2.f3390EcrQTnpuWeUzy = true;
            dependencyNode2.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3446lCixm);
            this.f3443EcrQTnpuWeUzy.f3172.f3237jtfZsNJMlC.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
        }
        m2840zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3448puWeUzyhK);
        m2840zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo2804qkFVOXoB() {
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        DependencyNode dependencyNode = this.f3448puWeUzyhK;
        if (dependencyNode.f3395ixm && !dependencyNode.f3393fZsNJMl) {
            this.f3448puWeUzyhK.mo2825RSAaYb((int) ((((DependencyNode) dependencyNode.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY * ((Guideline) this.f3443EcrQTnpuWeUzy).m2754fZsNJMlCixm()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo2806jtfZsNJMlC() {
        this.f3448puWeUzyhK.m2826ixm();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m2840zyhKqkFVOX(DependencyNode dependencyNode) {
        this.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(dependencyNode);
        dependencyNode.f3391DjtfZs.add(this.f3448puWeUzyhK);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2809oBRSAaY() {
        if (((Guideline) this.f3443EcrQTnpuWeUzy).m2761ixm() == 1) {
            this.f3443EcrQTnpuWeUzy.m2620hKqkFVOXoB(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY);
        } else {
            this.f3443EcrQTnpuWeUzy.m2575xb6ca75cb(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY);
        }
    }
}
