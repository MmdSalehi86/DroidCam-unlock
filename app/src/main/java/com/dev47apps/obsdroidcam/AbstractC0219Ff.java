package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0219Ff extends AbstractC0211Ef implements KqkFVOXoBRS {
    public final int arity;

    public AbstractC0219Ff(int i, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.arity = i;
    }

    @Override // com.dev47apps.obsdroidcam.KqkFVOXoBRS
    public int getArity() {
        return this.arity;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM19660puWeUzyhK = AbstractC0399af.m19660puWeUzyhK(this);
        N.m18281oBRSAaY(strM19660puWeUzyhK, "renderLambdaToString(...)");
        return strM19660puWeUzyhK;
    }
}
