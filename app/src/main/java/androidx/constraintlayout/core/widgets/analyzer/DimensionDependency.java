package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes.dex */
class DimensionDependency extends DependencyNode {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f3411qkFVOXoB;

    public DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            this.f3401oBRSAaY = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f3401oBRSAaY = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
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
}
