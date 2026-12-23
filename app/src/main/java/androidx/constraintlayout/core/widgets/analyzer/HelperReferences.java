package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class HelperReferences extends WidgetRun {
    public HelperReferences(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private void m2841zyhKqkFVOX(DependencyNode dependencyNode) {
        this.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(dependencyNode);
        dependencyNode.f3391DjtfZs.add(this.f3448puWeUzyhK);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2801RSAaYb() {
        ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
        if (constraintWidget instanceof Barrier) {
            this.f3448puWeUzyhK.f3390EcrQTnpuWeUzy = true;
            Barrier barrier = (Barrier) constraintWidget;
            int iM2518fZsNJMlCixm = barrier.m2518fZsNJMlCixm();
            boolean zM2517xa7fb02d5 = barrier.m2517xa7fb02d5();
            int i = 0;
            if (iM2518fZsNJMlCixm == 0) {
                this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.LEFT;
                while (i < barrier.f3346RSAaYbLdHgwGPDjt) {
                    ConstraintWidget constraintWidget2 = barrier.f3347qkFVOXoBRSAaY[i];
                    if (zM2517xa7fb02d5 || constraintWidget2.m2653Cixm() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f3245oBRSAaY.f3448puWeUzyhK;
                        dependencyNode.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                        this.f3448puWeUzyhK.f3391DjtfZs.add(dependencyNode);
                    }
                    i++;
                }
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3448puWeUzyhK);
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3446lCixm);
                return;
            }
            if (iM2518fZsNJMlCixm == 1) {
                this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.RIGHT;
                while (i < barrier.f3346RSAaYbLdHgwGPDjt) {
                    ConstraintWidget constraintWidget3 = barrier.f3347qkFVOXoBRSAaY[i];
                    if (zM2517xa7fb02d5 || constraintWidget3.m2653Cixm() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f3245oBRSAaY.f3446lCixm;
                        dependencyNode2.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                        this.f3448puWeUzyhK.f3391DjtfZs.add(dependencyNode2);
                    }
                    i++;
                }
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3448puWeUzyhK);
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3446lCixm);
                return;
            }
            if (iM2518fZsNJMlCixm == 2) {
                this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.TOP;
                while (i < barrier.f3346RSAaYbLdHgwGPDjt) {
                    ConstraintWidget constraintWidget4 = barrier.f3347qkFVOXoBRSAaY[i];
                    if (zM2517xa7fb02d5 || constraintWidget4.m2653Cixm() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f3237jtfZsNJMlC.f3448puWeUzyhK;
                        dependencyNode3.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                        this.f3448puWeUzyhK.f3391DjtfZs.add(dependencyNode3);
                    }
                    i++;
                }
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3448puWeUzyhK);
                m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm);
                return;
            }
            if (iM2518fZsNJMlCixm != 3) {
                return;
            }
            this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.BOTTOM;
            while (i < barrier.f3346RSAaYbLdHgwGPDjt) {
                ConstraintWidget constraintWidget5 = barrier.f3347qkFVOXoBRSAaY[i];
                if (zM2517xa7fb02d5 || constraintWidget5.m2653Cixm() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f3237jtfZsNJMlC.f3446lCixm;
                    dependencyNode4.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                    this.f3448puWeUzyhK.f3391DjtfZs.add(dependencyNode4);
                }
                i++;
            }
            m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3448puWeUzyhK);
            m2841zyhKqkFVOX(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo2804qkFVOXoB() {
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        Barrier barrier = (Barrier) this.f3443EcrQTnpuWeUzy;
        int iM2518fZsNJMlCixm = barrier.m2518fZsNJMlCixm();
        Iterator it = this.f3448puWeUzyhK.f3391DjtfZs.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((DependencyNode) it.next()).f3400qkFVOXoBRSAaY;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iM2518fZsNJMlCixm == 0 || iM2518fZsNJMlCixm == 2) {
            this.f3448puWeUzyhK.mo2825RSAaYb(i2 + barrier.m2515GPDjtfZsNJ());
        } else {
            this.f3448puWeUzyhK.mo2825RSAaYb(i + barrier.m2515GPDjtfZsNJ());
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo2806jtfZsNJMlC() {
        this.f3447ixm = null;
        this.f3448puWeUzyhK.m2826ixm();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2809oBRSAaY() {
        ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
        if (constraintWidget instanceof Barrier) {
            int iM2518fZsNJMlCixm = ((Barrier) constraintWidget).m2518fZsNJMlCixm();
            if (iM2518fZsNJMlCixm == 0 || iM2518fZsNJMlCixm == 1) {
                this.f3443EcrQTnpuWeUzy.m2620hKqkFVOXoB(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY);
            } else {
                this.f3443EcrQTnpuWeUzy.m2575xb6ca75cb(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY);
            }
        }
    }
}
