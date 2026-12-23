package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Chain {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m2529EcrQTnpuWeUzy(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList arrayList, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        if (i == 0) {
            i2 = constraintWidgetContainer.f3276xb182ba07;
            chainHeadArr = constraintWidgetContainer.f3269xb6ca75cb;
            i3 = 0;
        } else {
            i2 = constraintWidgetContainer.f3272vIEcrQTnpuWeUz;
            chainHeadArr = constraintWidgetContainer.f3280hKqkFVOXoB;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            ChainHead chainHead = chainHeadArr[i4];
            chainHead.m2533zyhKqkFVOX();
            if (arrayList == null || arrayList.contains(chainHead.f3131zyhKqkFVOX)) {
                m2530zyhKqkFVOX(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [androidx.constraintlayout.core.SolverVariable] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m2530zyhKqkFVOX(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        ?? r0;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i3;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        int i4;
        ConstraintAnchor[] constraintAnchorArr;
        int i5;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable4;
        ConstraintAnchor constraintAnchor5;
        Object obj;
        int size;
        ConstraintAnchor constraintAnchor6;
        int i6;
        int i7 = i;
        ConstraintWidget constraintWidget = chainHead.f3131zyhKqkFVOX;
        ConstraintWidget constraintWidget2 = chainHead.f3129ixm;
        ConstraintWidget constraintWidget3 = chainHead.f3118EcrQTnpuWeUzy;
        ConstraintWidget constraintWidget4 = chainHead.f3120RSAaYb;
        ConstraintWidget constraintWidget5 = chainHead.f3139oBRSAaY;
        float f2 = chainHead.f3132YbLdHgwGPDjtfZsN;
        boolean z4 = constraintWidgetContainer.f3162vIEcrQTnpuWeU[i7] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i7 == 0) {
            int i8 = constraintWidget5.f3255x9b5a29ab;
            z = i8 == 0;
            z2 = i8 == 1;
            if (i8 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i9 = constraintWidget5.f3203zyhKq;
            z = i9 == 0;
            z2 = i9 == 1;
            if (i9 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        ?? r14 = constraintWidget;
        boolean z5 = false;
        while (true) {
            f = f2;
            Object obj2 = null;
            if (z5) {
                break;
            }
            ConstraintAnchor constraintAnchor7 = r14.f3189LdHgwGPDjtfZ[i2];
            int i10 = z3 ? 1 : 4;
            int iM2550jtfZsNJMlC = constraintAnchor7.m2550jtfZsNJMlC();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r14.f3162vIEcrQTnpuWeU[i7];
            boolean z6 = z4;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z7 = dimensionBehaviour == dimensionBehaviour2 && r14.f3235AaYbLdHgwGPDjtfZ[i7] == 0;
            boolean z8 = z3;
            ConstraintAnchor constraintAnchor8 = constraintAnchor7.f3146jtfZsNJMlC;
            if (constraintAnchor8 != null && r14 != constraintWidget) {
                iM2550jtfZsNJMlC += constraintAnchor8.m2550jtfZsNJMlC();
            }
            int i11 = iM2550jtfZsNJMlC;
            if (z8 && r14 != constraintWidget && r14 != constraintWidget3) {
                i10 = 8;
            }
            boolean z9 = z7;
            ConstraintAnchor constraintAnchor9 = constraintAnchor7.f3146jtfZsNJMlC;
            if (constraintAnchor9 != null) {
                if (r14 == constraintWidget3) {
                    linearSystem.m2333puWeUzyhK(constraintAnchor7.f3142lCixm, constraintAnchor9.f3142lCixm, i11, 6);
                } else {
                    linearSystem.m2333puWeUzyhK(constraintAnchor7.f3142lCixm, constraintAnchor9.f3142lCixm, i11, 8);
                }
                if (z9 && !z8) {
                    i10 = 5;
                }
                linearSystem.m2344oBRSAaY(constraintAnchor7.f3142lCixm, constraintAnchor7.f3146jtfZsNJMlC.f3142lCixm, i11, (r14 == constraintWidget3 && z8 && r14.m2626zyhK(i7)) ? 5 : i10);
            } else {
                z5 = z5;
                z = z;
            }
            if (z6) {
                if (r14.m2653Cixm() == 8 || r14.f3162vIEcrQTnpuWeU[i7] != dimensionBehaviour2) {
                    i6 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr2 = r14.f3189LdHgwGPDjtfZ;
                    i6 = 0;
                    linearSystem.m2333puWeUzyhK(constraintAnchorArr2[i2 + 1].f3142lCixm, constraintAnchorArr2[i2].f3142lCixm, 0, 5);
                }
                linearSystem.m2333puWeUzyhK(r14.f3189LdHgwGPDjtfZ[i2].f3142lCixm, constraintWidgetContainer.f3189LdHgwGPDjtfZ[i2].f3142lCixm, i6, 8);
            }
            ConstraintAnchor constraintAnchor10 = r14.f3189LdHgwGPDjtfZ[i2 + 1].f3146jtfZsNJMlC;
            if (constraintAnchor10 != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor10.f3141RSAaYb;
                ConstraintAnchor constraintAnchor11 = constraintWidget6.f3189LdHgwGPDjtfZ[i2].f3146jtfZsNJMlC;
                if (constraintAnchor11 != null && constraintAnchor11.f3141RSAaYb == r14) {
                    obj2 = constraintWidget6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z5 = z5;
            } else {
                z5 = true;
            }
            f2 = f;
            z4 = z6;
            z3 = z8;
            z = z;
            r14 = r14;
        }
        boolean z10 = z4;
        boolean z11 = z3;
        boolean z12 = z;
        if (constraintWidget4 != null) {
            int i12 = i2 + 1;
            if (constraintWidget2.f3189LdHgwGPDjtfZ[i12].f3146jtfZsNJMlC != null) {
                ConstraintAnchor constraintAnchor12 = constraintWidget4.f3189LdHgwGPDjtfZ[i12];
                if (constraintWidget4.f3162vIEcrQTnpuWeU[i7] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget4.f3235AaYbLdHgwGPDjtfZ[i7] == 0 && !z11) {
                    ConstraintAnchor constraintAnchor13 = constraintAnchor12.f3146jtfZsNJMlC;
                    if (constraintAnchor13.f3141RSAaYb == constraintWidgetContainer) {
                        linearSystem.m2344oBRSAaY(constraintAnchor12.f3142lCixm, constraintAnchor13.f3142lCixm, -constraintAnchor12.m2550jtfZsNJMlC(), 5);
                    } else if (z11) {
                        constraintAnchor6 = constraintAnchor12.f3146jtfZsNJMlC;
                        if (constraintAnchor6.f3141RSAaYb == constraintWidgetContainer) {
                            linearSystem.m2344oBRSAaY(constraintAnchor12.f3142lCixm, constraintAnchor6.f3142lCixm, -constraintAnchor12.m2550jtfZsNJMlC(), 4);
                        }
                    }
                } else if (z11) {
                    constraintAnchor6 = constraintAnchor12.f3146jtfZsNJMlC;
                    if (constraintAnchor6.f3141RSAaYb == constraintWidgetContainer) {
                        linearSystem.m2344oBRSAaY(constraintAnchor12.f3142lCixm, constraintAnchor6.f3142lCixm, -constraintAnchor12.m2550jtfZsNJMlC(), 4);
                    }
                }
                linearSystem.m2322fZsNJMl(constraintAnchor12.f3142lCixm, constraintWidget2.f3189LdHgwGPDjtfZ[i12].f3146jtfZsNJMlC.f3142lCixm, -constraintAnchor12.m2550jtfZsNJMlC(), 6);
            }
        }
        if (z10) {
            int i13 = i2 + 1;
            SolverVariable solverVariable5 = constraintWidgetContainer.f3189LdHgwGPDjtfZ[i13].f3142lCixm;
            ConstraintAnchor constraintAnchor14 = constraintWidget2.f3189LdHgwGPDjtfZ[i13];
            linearSystem.m2333puWeUzyhK(solverVariable5, constraintAnchor14.f3142lCixm, constraintAnchor14.m2550jtfZsNJMlC(), 8);
        }
        ArrayList arrayList = chainHead.f3130puWeUzyhK;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f3 = (!chainHead.f3137OXoBRSAaYbL || chainHead.f3128ixm) ? f : chainHead.f3121fZsNJMl;
            float f4 = 0.0f;
            float f5 = 0.0f;
            ConstraintWidget constraintWidget7 = null;
            int i14 = 0;
            while (i14 < size) {
                ConstraintWidget constraintWidget8 = (ConstraintWidget) arrayList.get(i14);
                float f6 = constraintWidget8.f3194tfZsNJ[i7];
                if (f6 < f4) {
                    if (chainHead.f3128ixm) {
                        ConstraintAnchor[] constraintAnchorArr3 = constraintWidget8.f3189LdHgwGPDjtfZ;
                        f4 = f4;
                        linearSystem.m2344oBRSAaY(constraintAnchorArr3[i2 + 1].f3142lCixm, constraintAnchorArr3[i2].f3142lCixm, 0, 4);
                    } else {
                        f6 = 1.0f;
                    }
                    arrayList = arrayList;
                    i14++;
                    f4 = f4;
                    arrayList = arrayList;
                }
                float f7 = f6;
                if (f7 == f4) {
                    ConstraintAnchor[] constraintAnchorArr4 = constraintWidget8.f3189LdHgwGPDjtfZ;
                    linearSystem.m2344oBRSAaY(constraintAnchorArr4[i2 + 1].f3142lCixm, constraintAnchorArr4[i2].f3142lCixm, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (constraintWidget7 != null) {
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget7.f3189LdHgwGPDjtfZ;
                        SolverVariable solverVariable6 = constraintAnchorArr5[i2].f3142lCixm;
                        int i15 = i2 + 1;
                        SolverVariable solverVariable7 = constraintAnchorArr5[i15].f3142lCixm;
                        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget8.f3189LdHgwGPDjtfZ;
                        SolverVariable solverVariable8 = constraintAnchorArr6[i2].f3142lCixm;
                        SolverVariable solverVariable9 = constraintAnchorArr6[i15].f3142lCixm;
                        ArrayRow arrayRowM2342OXoBRSAaYbL = linearSystem.m2342OXoBRSAaYbL();
                        arrayRowM2342OXoBRSAaYbL.m2288DjtfZs(f5, f3, f7, solverVariable6, solverVariable7, solverVariable8, solverVariable9);
                        linearSystem.m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
                    }
                    constraintWidget7 = constraintWidget8;
                    f5 = f7;
                }
                i14++;
                f4 = f4;
                arrayList = arrayList;
            }
        }
        if (constraintWidget3 != null && (constraintWidget3 == constraintWidget4 || z11)) {
            ConstraintAnchor constraintAnchor15 = constraintWidget.f3189LdHgwGPDjtfZ[i2];
            int i16 = i2 + 1;
            ConstraintAnchor constraintAnchor16 = constraintWidget2.f3189LdHgwGPDjtfZ[i16];
            ConstraintAnchor constraintAnchor17 = constraintAnchor15.f3146jtfZsNJMlC;
            SolverVariable solverVariable10 = constraintAnchor17 != null ? constraintAnchor17.f3142lCixm : null;
            ConstraintAnchor constraintAnchor18 = constraintAnchor16.f3146jtfZsNJMlC;
            SolverVariable solverVariable11 = constraintAnchor18 != null ? constraintAnchor18.f3142lCixm : null;
            ConstraintAnchor constraintAnchor19 = constraintWidget3.f3189LdHgwGPDjtfZ[i2];
            if (constraintWidget4 != null) {
                constraintAnchor16 = constraintWidget4.f3189LdHgwGPDjtfZ[i16];
            }
            if (solverVariable10 != null && solverVariable11 != null) {
                linearSystem.m2331ixm(constraintAnchor19.f3142lCixm, solverVariable10, constraintAnchor19.m2550jtfZsNJMlC(), i7 == 0 ? constraintWidget5.f3253oBRSAaYb : constraintWidget5.f3214xm, solverVariable11, constraintAnchor16.f3142lCixm, constraintAnchor16.m2550jtfZsNJMlC(), 7);
            }
        } else {
            if (!z12 || constraintWidget3 == null) {
                if (z2 && constraintWidget3 != null) {
                    int i17 = chainHead.f3121fZsNJMl;
                    boolean z13 = i17 > 0 && chainHead.f3123lCixm == i17;
                    ConstraintWidget constraintWidget9 = constraintWidget3;
                    ConstraintWidget constraintWidget10 = constraintWidget9;
                    while (constraintWidget9 != null) {
                        ConstraintWidget constraintWidget11 = constraintWidget9.f3251fZsNJMl[i];
                        while (constraintWidget11 != null && constraintWidget11.m2653Cixm() == 8) {
                            constraintWidget11 = constraintWidget11.f3251fZsNJMl[i];
                        }
                        if (constraintWidget9 != constraintWidget3 && constraintWidget9 != constraintWidget4 && constraintWidget11 != null) {
                            if (constraintWidget11 == constraintWidget4) {
                                constraintWidget11 = null;
                            }
                            ConstraintAnchor constraintAnchor20 = constraintWidget9.f3189LdHgwGPDjtfZ[i2];
                            SolverVariable solverVariable12 = constraintAnchor20.f3142lCixm;
                            ConstraintAnchor constraintAnchor21 = constraintAnchor20.f3146jtfZsNJMlC;
                            if (constraintAnchor21 != null) {
                                SolverVariable solverVariable13 = constraintAnchor21.f3142lCixm;
                            }
                            int i18 = i2 + 1;
                            SolverVariable solverVariable14 = constraintWidget10.f3189LdHgwGPDjtfZ[i18].f3142lCixm;
                            int iM2550jtfZsNJMlC2 = constraintAnchor20.m2550jtfZsNJMlC();
                            int iM2550jtfZsNJMlC3 = constraintWidget9.f3189LdHgwGPDjtfZ[i18].m2550jtfZsNJMlC();
                            if (constraintWidget11 != null) {
                                constraintAnchor = constraintWidget11.f3189LdHgwGPDjtfZ[i2];
                                solverVariable = constraintAnchor.f3142lCixm;
                                ConstraintAnchor constraintAnchor22 = constraintAnchor.f3146jtfZsNJMlC;
                                solverVariable2 = constraintAnchor22 != null ? constraintAnchor22.f3142lCixm : null;
                            } else {
                                constraintAnchor = constraintWidget4.f3189LdHgwGPDjtfZ[i2];
                                solverVariable = constraintAnchor != null ? constraintAnchor.f3142lCixm : null;
                                solverVariable2 = constraintWidget9.f3189LdHgwGPDjtfZ[i18].f3142lCixm;
                            }
                            if (constraintAnchor != null) {
                                iM2550jtfZsNJMlC3 += constraintAnchor.m2550jtfZsNJMlC();
                            }
                            int iM2550jtfZsNJMlC4 = iM2550jtfZsNJMlC2 + constraintWidget10.f3189LdHgwGPDjtfZ[i18].m2550jtfZsNJMlC();
                            int i19 = z13 ? 8 : 4;
                            if (solverVariable12 != null && solverVariable14 != null && solverVariable != null && solverVariable2 != null) {
                                linearSystem.m2331ixm(solverVariable12, solverVariable14, iM2550jtfZsNJMlC4, 0.5f, solverVariable, solverVariable2, iM2550jtfZsNJMlC3, i19);
                            }
                            constraintWidget11 = constraintWidget11;
                        }
                        if (constraintWidget9.m2653Cixm() != 8) {
                            constraintWidget10 = constraintWidget9;
                        }
                        constraintWidget9 = constraintWidget11;
                    }
                    ConstraintAnchor constraintAnchor23 = constraintWidget3.f3189LdHgwGPDjtfZ[i2];
                    ConstraintAnchor constraintAnchor24 = constraintWidget.f3189LdHgwGPDjtfZ[i2].f3146jtfZsNJMlC;
                    int i20 = i2 + 1;
                    ConstraintAnchor constraintAnchor25 = constraintWidget4.f3189LdHgwGPDjtfZ[i20];
                    ConstraintAnchor constraintAnchor26 = constraintWidget2.f3189LdHgwGPDjtfZ[i20].f3146jtfZsNJMlC;
                    if (constraintAnchor24 == null) {
                        r0 = linearSystem;
                    } else {
                        if (constraintWidget3 != constraintWidget4) {
                            linearSystem.m2344oBRSAaY(constraintAnchor23.f3142lCixm, constraintAnchor24.f3142lCixm, constraintAnchor23.m2550jtfZsNJMlC(), 5);
                        } else if (constraintAnchor26 != null) {
                            LinearSystem linearSystem2 = linearSystem;
                            linearSystem2.m2331ixm(constraintAnchor23.f3142lCixm, constraintAnchor24.f3142lCixm, constraintAnchor23.m2550jtfZsNJMlC(), 0.5f, constraintAnchor25.f3142lCixm, constraintAnchor26.f3142lCixm, constraintAnchor25.m2550jtfZsNJMlC(), 5);
                            r0 = linearSystem2;
                        }
                        r0 = linearSystem;
                    }
                    if (constraintAnchor26 != null && constraintWidget3 != constraintWidget4) {
                        r0.m2344oBRSAaY(constraintAnchor25.f3142lCixm, constraintAnchor26.f3142lCixm, -constraintAnchor25.m2550jtfZsNJMlC(), 5);
                    }
                }
                if ((z12 && !z2) || constraintWidget3 == null || constraintWidget3 == constraintWidget4) {
                    return;
                }
                constraintAnchorArr = constraintWidget3.f3189LdHgwGPDjtfZ;
                ConstraintAnchor constraintAnchor27 = constraintAnchorArr[i2];
                if (constraintWidget4 == null) {
                    constraintWidget4 = constraintWidget3;
                }
                i5 = i2 + 1;
                constraintAnchor3 = constraintWidget4.f3189LdHgwGPDjtfZ[i5];
                constraintAnchor4 = constraintAnchor27.f3146jtfZsNJMlC;
                if (constraintAnchor4 != null) {
                    solverVariable4 = constraintAnchor4.f3142lCixm;
                } else {
                    solverVariable4 = null;
                }
                constraintAnchor5 = constraintAnchor3.f3146jtfZsNJMlC;
                if (constraintAnchor5 != null) {
                    obj = constraintAnchor5.f3142lCixm;
                } else {
                    obj = null;
                }
                if (constraintWidget2 != constraintWidget4) {
                    ConstraintAnchor constraintAnchor28 = constraintWidget2.f3189LdHgwGPDjtfZ[i5].f3146jtfZsNJMlC;
                    obj = constraintAnchor28 != null ? constraintAnchor28.f3142lCixm : null;
                }
                if (constraintWidget3 == constraintWidget4) {
                    constraintAnchor3 = constraintAnchorArr[i5];
                }
                if (solverVariable4 != null || obj == null) {
                }
                r0.m2331ixm(constraintAnchor27.f3142lCixm, solverVariable4, constraintAnchor27.m2550jtfZsNJMlC(), 0.5f, obj, constraintAnchor3.f3142lCixm, constraintWidget4.f3189LdHgwGPDjtfZ[i5].m2550jtfZsNJMlC(), 5);
                return;
            }
            int i21 = chainHead.f3121fZsNJMl;
            boolean z14 = i21 > 0 && chainHead.f3123lCixm == i21;
            ConstraintWidget constraintWidget12 = constraintWidget3;
            ConstraintWidget constraintWidget13 = constraintWidget12;
            while (constraintWidget12 != null) {
                ConstraintWidget constraintWidget14 = constraintWidget12.f3251fZsNJMl[i7];
                while (true) {
                    if (constraintWidget14 == null) {
                        i3 = 8;
                        break;
                    }
                    i3 = 8;
                    if (constraintWidget14.m2653Cixm() != 8) {
                        break;
                    } else {
                        constraintWidget14 = constraintWidget14.f3251fZsNJMl[i7];
                    }
                }
                if (constraintWidget14 != null || constraintWidget12 == constraintWidget4) {
                    ConstraintAnchor constraintAnchor29 = constraintWidget12.f3189LdHgwGPDjtfZ[i2];
                    SolverVariable solverVariable15 = constraintAnchor29.f3142lCixm;
                    ConstraintAnchor constraintAnchor30 = constraintAnchor29.f3146jtfZsNJMlC;
                    SolverVariable solverVariable16 = constraintAnchor30 != null ? constraintAnchor30.f3142lCixm : null;
                    if (constraintWidget13 != constraintWidget12) {
                        solverVariable16 = constraintWidget13.f3189LdHgwGPDjtfZ[i2 + 1].f3142lCixm;
                    } else if (constraintWidget12 == constraintWidget3) {
                        ConstraintAnchor constraintAnchor31 = constraintWidget.f3189LdHgwGPDjtfZ[i2].f3146jtfZsNJMlC;
                        solverVariable16 = constraintAnchor31 != null ? constraintAnchor31.f3142lCixm : null;
                    }
                    int iM2550jtfZsNJMlC5 = constraintAnchor29.m2550jtfZsNJMlC();
                    int i22 = i2 + 1;
                    int iM2550jtfZsNJMlC6 = constraintWidget12.f3189LdHgwGPDjtfZ[i22].m2550jtfZsNJMlC();
                    if (constraintWidget14 != null) {
                        constraintAnchor2 = constraintWidget14.f3189LdHgwGPDjtfZ[i2];
                        solverVariable3 = constraintAnchor2.f3142lCixm;
                    } else {
                        constraintAnchor2 = constraintWidget2.f3189LdHgwGPDjtfZ[i22].f3146jtfZsNJMlC;
                        solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.f3142lCixm : null;
                    }
                    SolverVariable solverVariable17 = constraintWidget12.f3189LdHgwGPDjtfZ[i22].f3142lCixm;
                    if (constraintAnchor2 != null) {
                        iM2550jtfZsNJMlC6 += constraintAnchor2.m2550jtfZsNJMlC();
                    }
                    int iM2550jtfZsNJMlC7 = iM2550jtfZsNJMlC5 + constraintWidget13.f3189LdHgwGPDjtfZ[i22].m2550jtfZsNJMlC();
                    if (solverVariable15 == null || solverVariable16 == null || solverVariable3 == null || solverVariable17 == null) {
                        i4 = 8;
                    } else {
                        if (constraintWidget12 == constraintWidget3) {
                            iM2550jtfZsNJMlC7 = constraintWidget3.f3189LdHgwGPDjtfZ[i2].m2550jtfZsNJMlC();
                        }
                        if (constraintWidget12 == constraintWidget4) {
                            iM2550jtfZsNJMlC6 = constraintWidget4.f3189LdHgwGPDjtfZ[i22].m2550jtfZsNJMlC();
                        }
                        constraintWidget14 = constraintWidget14;
                        i4 = 8;
                        linearSystem.m2331ixm(solverVariable15, solverVariable16, iM2550jtfZsNJMlC7, 0.5f, solverVariable3, solverVariable17, iM2550jtfZsNJMlC6, z14 ? 8 : 5);
                    }
                    if (constraintWidget12.m2653Cixm() != i4) {
                        constraintWidget13 = constraintWidget12;
                    }
                    i7 = i;
                    constraintWidget12 = constraintWidget14;
                } else {
                    i4 = i3;
                }
                if (constraintWidget12.m2653Cixm() != i4) {
                    constraintWidget13 = constraintWidget12;
                }
                i7 = i;
                constraintWidget12 = constraintWidget14;
            }
        }
        r0 = linearSystem;
        if (z12) {
        }
        constraintAnchorArr = constraintWidget3.f3189LdHgwGPDjtfZ;
        ConstraintAnchor constraintAnchor210 = constraintAnchorArr[i2];
        if (constraintWidget4 == null) {
            constraintWidget4 = constraintWidget3;
        }
        i5 = i2 + 1;
        constraintAnchor3 = constraintWidget4.f3189LdHgwGPDjtfZ[i5];
        constraintAnchor4 = constraintAnchor210.f3146jtfZsNJMlC;
        if (constraintAnchor4 != null) {
            solverVariable4 = constraintAnchor4.f3142lCixm;
        } else {
            solverVariable4 = null;
        }
        constraintAnchor5 = constraintAnchor3.f3146jtfZsNJMlC;
        if (constraintAnchor5 != null) {
            obj = constraintAnchor5.f3142lCixm;
        } else {
            obj = null;
        }
        if (constraintWidget2 != constraintWidget4) {
            ConstraintAnchor constraintAnchor211 = constraintWidget2.f3189LdHgwGPDjtfZ[i5].f3146jtfZsNJMlC;
            obj = constraintAnchor211 != null ? constraintAnchor211.f3142lCixm : null;
        }
        if (constraintWidget3 == constraintWidget4) {
            constraintAnchor3 = constraintAnchorArr[i5];
        }
        if (solverVariable4 != null) {
        }
    }
}
