package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.FileSystem;
import com.applovin.shadow.okio.Path;
import com.dev47apps.obsdroidcam.AbstractC0219Ff;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1432xh;
import com.dev47apps.obsdroidcam.C1769NJMlCixm;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "com.applovin.shadow.okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", l = {75}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/dev47apps/obsdroidcam/xh;", "Lcom/applovin/shadow/okio/Path;", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Lcom/dev47apps/obsdroidcam/xh;)V"}, k = 3, mv = {1, 9, 0})
public final class FileSystem$commonDeleteRecursively$sequence$1 extends AbstractC0219Ff implements InterfaceC1999vIEcrQ {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, viecrqtn);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(AbstractC1432xh abstractC1432xh, vIEcrQTn viecrqtn) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(abstractC1432xh, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.label;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AbstractC1432xh abstractC1432xh = (AbstractC1432xh) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            C1769NJMlCixm c1769NJMlCixm = new C1769NJMlCixm();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.collectRecursively(abstractC1432xh, fileSystem, c1769NJMlCixm, path, false, true, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
