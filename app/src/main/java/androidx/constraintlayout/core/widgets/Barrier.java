package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends HelperWidget {

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public int f3117 = 0;

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public boolean f3114GPDjtfZsNJMl = true;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public int f3115sNJMl = 0;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public boolean f3116NJMlC = false;

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m2594lCixm() + " {";
        for (int i = 0; i < this.f3346RSAaYbLdHgwGPDjt; i++) {
            ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.m2594lCixm();
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public int m2515GPDjtfZsNJ() {
        return this.f3115sNJMl;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean mo2516hKqkFVOXoB() {
        return this.f3116NJMlC;
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean m2517xa7fb02d5() {
        return this.f3114GPDjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public int m2518fZsNJMlCixm() {
        return this.f3117;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public void m2519sNJMlCixm(int i) {
        this.f3117 = i;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo2520qkFVOXoB(ConstraintWidget constraintWidget, HashMap map) {
        super.mo2520qkFVOXoB(constraintWidget, map);
        Barrier barrier = (Barrier) constraintWidget;
        this.f3117 = barrier.f3117;
        this.f3114GPDjtfZsNJMl = barrier.f3114GPDjtfZsNJMl;
        this.f3115sNJMl = barrier.f3115sNJMl;
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public void m2521MlCixm(int i) {
        this.f3115sNJMl = i;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean mo2522puWeUzyhK() {
        return true;
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m2523Cixm(boolean z) {
        this.f3114GPDjtfZsNJMl = z;
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public void m2524fZsNJMlCixm() {
        for (int i = 0; i < this.f3346RSAaYbLdHgwGPDjt; i++) {
            ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i];
            if (this.f3114GPDjtfZsNJMl || constraintWidget.mo2522puWeUzyhK()) {
                int i2 = this.f3117;
                if (i2 == 0 || i2 == 1) {
                    constraintWidget.m2657fZsNJMl(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    constraintWidget.m2657fZsNJMl(1, true);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo2525qkFVOXoBRSAaY(LinearSystem linearSystem, boolean z) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        ConstraintAnchor[] constraintAnchorArr2 = this.f3189LdHgwGPDjtfZ;
        constraintAnchorArr2[0] = this.f3246VOXoBRSAaYb;
        constraintAnchorArr2[2] = this.f3212sNJMlCixm;
        constraintAnchorArr2[1] = this.f3184zyhKq;
        constraintAnchorArr2[3] = this.f3207YbLdHgwGPDjtfZsN;
        int i4 = 0;
        while (true) {
            constraintAnchorArr = this.f3189LdHgwGPDjtfZ;
            if (i4 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i4];
            constraintAnchor.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor);
            i4++;
        }
        int i5 = this.f3117;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i5];
        if (!this.f3116NJMlC) {
            m2526oBRSAaYbLdHgwGPDj();
        }
        if (this.f3116NJMlC) {
            this.f3116NJMlC = false;
            int i6 = this.f3117;
            if (i6 == 0 || i6 == 1) {
                linearSystem.m2339jtfZsNJMlC(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3179Cixm);
                linearSystem.m2339jtfZsNJMlC(this.f3184zyhKq.f3142lCixm, this.f3179Cixm);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    linearSystem.m2339jtfZsNJMlC(this.f3212sNJMlCixm.f3142lCixm, this.f3164RSAaYbLdHg);
                    linearSystem.m2339jtfZsNJMlC(this.f3207YbLdHgwGPDjtfZsN.f3142lCixm, this.f3164RSAaYbLdHg);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.f3346RSAaYbLdHgwGPDjt) {
                z2 = false;
                break;
            }
            ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i7];
            if ((this.f3114GPDjtfZsNJMl || constraintWidget.mo2522puWeUzyhK()) && ((((i2 = this.f3117) == 0 || i2 == 1) && constraintWidget.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3246VOXoBRSAaYb.f3146jtfZsNJMlC != null && constraintWidget.f3184zyhKq.f3146jtfZsNJMlC != null) || (((i3 = this.f3117) == 2 || i3 == 3) && constraintWidget.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3212sNJMlCixm.f3146jtfZsNJMlC != null && constraintWidget.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = this.f3246VOXoBRSAaYb.m2535DjtfZs() || this.f3184zyhKq.m2535DjtfZs();
        boolean z4 = this.f3212sNJMlCixm.m2535DjtfZs() || this.f3207YbLdHgwGPDjtfZsN.m2535DjtfZs();
        int i8 = !(!z2 && (((i = this.f3117) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.f3346RSAaYbLdHgwGPDjt; i9++) {
            ConstraintWidget constraintWidget2 = this.f3347qkFVOXoBRSAaY[i9];
            if (this.f3114GPDjtfZsNJMl || constraintWidget2.mo2522puWeUzyhK()) {
                SolverVariable solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(constraintWidget2.f3189LdHgwGPDjtfZ[this.f3117]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.f3189LdHgwGPDjtfZ;
                int i10 = this.f3117;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i10];
                constraintAnchor3.f3142lCixm = solverVariableM2343zyhKqkFVOX;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
                int i11 = (constraintAnchor4 == null || constraintAnchor4.f3141RSAaYb != this) ? 0 : constraintAnchor3.f3147qkFVOXoBRSAaY;
                if (i10 == 0 || i10 == 2) {
                    linearSystem.m2324lCixm(constraintAnchor2.f3142lCixm, solverVariableM2343zyhKqkFVOX, this.f3115sNJMl - i11, z2);
                } else {
                    linearSystem.m2341qkFVOXoBRSAaY(constraintAnchor2.f3142lCixm, solverVariableM2343zyhKqkFVOX, this.f3115sNJMl + i11, z2);
                }
                linearSystem.m2344oBRSAaY(constraintAnchor2.f3142lCixm, solverVariableM2343zyhKqkFVOX, this.f3115sNJMl + i11, i8);
            }
        }
        int i12 = this.f3117;
        if (i12 == 0) {
            linearSystem.m2344oBRSAaY(this.f3184zyhKq.f3142lCixm, this.f3246VOXoBRSAaYb.f3142lCixm, 0, 8);
            linearSystem.m2344oBRSAaY(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3172.f3184zyhKq.f3142lCixm, 0, 4);
            linearSystem.m2344oBRSAaY(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3172.f3246VOXoBRSAaYb.f3142lCixm, 0, 0);
            return;
        }
        if (i12 == 1) {
            linearSystem.m2344oBRSAaY(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3184zyhKq.f3142lCixm, 0, 8);
            linearSystem.m2344oBRSAaY(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3172.f3246VOXoBRSAaYb.f3142lCixm, 0, 4);
            linearSystem.m2344oBRSAaY(this.f3246VOXoBRSAaYb.f3142lCixm, this.f3172.f3184zyhKq.f3142lCixm, 0, 0);
        } else if (i12 == 2) {
            linearSystem.m2344oBRSAaY(this.f3207YbLdHgwGPDjtfZsN.f3142lCixm, this.f3212sNJMlCixm.f3142lCixm, 0, 8);
            linearSystem.m2344oBRSAaY(this.f3212sNJMlCixm.f3142lCixm, this.f3172.f3207YbLdHgwGPDjtfZsN.f3142lCixm, 0, 4);
            linearSystem.m2344oBRSAaY(this.f3212sNJMlCixm.f3142lCixm, this.f3172.f3212sNJMlCixm.f3142lCixm, 0, 0);
        } else if (i12 == 3) {
            linearSystem.m2344oBRSAaY(this.f3212sNJMlCixm.f3142lCixm, this.f3207YbLdHgwGPDjtfZsN.f3142lCixm, 0, 8);
            linearSystem.m2344oBRSAaY(this.f3212sNJMlCixm.f3142lCixm, this.f3172.f3212sNJMlCixm.f3142lCixm, 0, 4);
            linearSystem.m2344oBRSAaY(this.f3212sNJMlCixm.f3142lCixm, this.f3172.f3207YbLdHgwGPDjtfZsN.f3142lCixm, 0, 0);
        }
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public boolean m2526oBRSAaYbLdHgwGPDj() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.f3346RSAaYbLdHgwGPDjt;
            if (i4 >= i) {
                break;
            }
            ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i4];
            if ((this.f3114GPDjtfZsNJMl || constraintWidget.mo2522puWeUzyhK()) && ((((i2 = this.f3117) == 0 || i2 == 1) && !constraintWidget.mo2516hKqkFVOXoB()) || (((i3 = this.f3117) == 2 || i3 == 3) && !constraintWidget.mo2528jtfZsNJMl()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.f3346RSAaYbLdHgwGPDjt; i5++) {
            ConstraintWidget constraintWidget2 = this.f3347qkFVOXoBRSAaY[i5];
            if (this.f3114GPDjtfZsNJMl || constraintWidget2.mo2522puWeUzyhK()) {
                if (!z2) {
                    int i6 = this.f3117;
                    if (i6 == 0) {
                        iMax = constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT).m2554oBRSAaY();
                    } else if (i6 == 1) {
                        iMax = constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT).m2554oBRSAaY();
                    } else if (i6 == 2) {
                        iMax = constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP).m2554oBRSAaY();
                    } else if (i6 == 3) {
                        iMax = constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2554oBRSAaY();
                    }
                    z2 = true;
                }
                int i7 = this.f3117;
                if (i7 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT).m2554oBRSAaY());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT).m2554oBRSAaY());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP).m2554oBRSAaY());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2554oBRSAaY());
                }
            }
        }
        int i8 = iMax + this.f3115sNJMl;
        int i9 = this.f3117;
        if (i9 == 0 || i9 == 1) {
            m2573LdHgwGPDj(i8, i8);
        } else {
            m2586puWeUzyh(i8, i8);
        }
        this.f3116NJMlC = true;
        return true;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public int m2527hKqkFVOX() {
        int i = this.f3117;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean mo2528jtfZsNJMl() {
        return this.f3116NJMlC;
    }
}
