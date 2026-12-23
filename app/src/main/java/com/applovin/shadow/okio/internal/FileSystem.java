package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.BufferedSink;
import com.applovin.shadow.okio.FileMetadata;
import com.applovin.shadow.okio.Okio;
import com.applovin.shadow.okio.Path;
import com.applovin.shadow.okio.Source;
import com.dev47apps.obsdroidcam.AbstractC0219Ff;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1432xh;
import com.dev47apps.obsdroidcam.AbstractC1477yh;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C1769NJMlCixm;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1342vh;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.core.JI.hMPwF;
import com.vungle.ads.internal.protos.Sdk;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aK\u0010 \u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/applovin/shadow/okio/FileSystem;", "Lcom/applovin/shadow/okio/Path;", "path", "Lcom/applovin/shadow/okio/FileMetadata;", "commonMetadata", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;)Lcom/applovin/shadow/okio/FileMetadata;", "", "commonExists", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;)Z", "dir", "mustCreate", "Lcom/dev47apps/obsdroidcam/Ho;", "commonCreateDirectories", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;Z)V", "source", "target", "commonCopy", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;Lcom/applovin/shadow/okio/Path;)V", "fileOrDirectory", "mustExist", "commonDeleteRecursively", "followSymlinks", "Lcom/dev47apps/obsdroidcam/vh;", "commonListRecursively", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;Z)Lcom/dev47apps/obsdroidcam/vh;", "symlinkTarget", "(Lcom/applovin/shadow/okio/FileSystem;Lcom/applovin/shadow/okio/Path;)Lcom/applovin/shadow/okio/Path;", "Lcom/dev47apps/obsdroidcam/xh;", "fileSystem", "Lcom/dev47apps/obsdroidcam/ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m;", "stack", "postorder", "collectRecursively", "(Lcom/dev47apps/obsdroidcam/xh;Ljava/lang/Object;Lcom/dev47apps/obsdroidcam/ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m;Ljava/lang/Object;ZZLcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FileSystem {

    /* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    @InterfaceC2153hKqkFVOXoB(c = "com.applovin.shadow.okio.internal.-FileSystem", f = "FileSystem.kt", l = {116, Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE, 145}, m = "collectRecursively")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1771ixm {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(vIEcrQTn viecrqtn) {
            super(viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC2153hKqkFVOXoB(c = "com.applovin.shadow.okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/dev47apps/obsdroidcam/xh;", "Lcom/applovin/shadow/okio/Path;", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Lcom/dev47apps/obsdroidcam/xh;)V"}, k = 3, mv = {1, 9, 0})
    public static final class C01711 extends AbstractC0219Ff implements InterfaceC1999vIEcrQ {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ com.applovin.shadow.okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01711(Path path, com.applovin.shadow.okio.FileSystem fileSystem, boolean z, vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            C01711 c01711 = new C01711(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, viecrqtn);
            c01711.L$0 = obj;
            return c01711;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        public final Object invoke(AbstractC1432xh abstractC1432xh, vIEcrQTn viecrqtn) {
            return ((C01711) create(abstractC1432xh, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC1432xh abstractC1432xh;
            C1769NJMlCixm c1769NJMlCixm;
            Iterator<Path> it;
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.label;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                AbstractC1432xh abstractC1432xh2 = (AbstractC1432xh) this.L$0;
                C1769NJMlCixm c1769NJMlCixm2 = new C1769NJMlCixm();
                c1769NJMlCixm2.addLast(this.$dir);
                abstractC1432xh = abstractC1432xh2;
                c1769NJMlCixm = c1769NJMlCixm2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                C1769NJMlCixm c1769NJMlCixm3 = (C1769NJMlCixm) this.L$1;
                abstractC1432xh = (AbstractC1432xh) this.L$0;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                c1769NJMlCixm = c1769NJMlCixm3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                com.applovin.shadow.okio.FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z = this.$followSymlinks;
                this.L$0 = abstractC1432xh;
                this.L$1 = c1769NJMlCixm;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively(abstractC1432xh, fileSystem, c1769NJMlCixm, next, z, false, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            return Ho.f16996zyhKqkFVOX;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #2 {all -> 0x0135, blocks: (B:48:0x00f2, B:50:0x00f8, B:47:0x00ea), top: B:77:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x012d -> B:19:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object collectRecursively(com.dev47apps.obsdroidcam.AbstractC1432xh r15, com.applovin.shadow.okio.FileSystem r16, com.dev47apps.obsdroidcam.C1769NJMlCixm r17, com.applovin.shadow.okio.Path r18, boolean r19, boolean r20, com.dev47apps.obsdroidcam.vIEcrQTn r21) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.shadow.okio.internal.FileSystem.collectRecursively(com.dev47apps.obsdroidcam.xh, com.applovin.shadow.okio.FileSystem, com.dev47apps.obsdroidcam.ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m, com.applovin.shadow.okio.Path, boolean, boolean, com.dev47apps.obsdroidcam.ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn):java.lang.Object");
    }

    public static final void commonCopy(com.applovin.shadow.okio.FileSystem fileSystem, Path path, Path path2) throws IOException {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "source");
        N.m18278jtfZsNJMlC(path2, "target");
        Source source = fileSystem.source(path);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        AbstractC2015x88314b18.m24459zyhKqkFVOX(th4, th5);
                    }
                }
                th = th4;
                lValueOf2 = null;
            }
            if (th != null) {
                throw th;
            }
            N.m18273ixm(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
            N.m18273ixm(lValueOf);
        } catch (Throwable th7) {
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th8) {
                    AbstractC2015x88314b18.m24459zyhKqkFVOX(th7, th8);
                }
            }
            th2 = th7;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(com.applovin.shadow.okio.FileSystem fileSystem, Path path, boolean z) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "dir");
        C1769NJMlCixm c1769NJMlCixm = new C1769NJMlCixm();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            c1769NJMlCixm.addFirst(pathParent);
        }
        if (z && c1769NJMlCixm.isEmpty()) {
            throw new IOException(path + " already exists.");
        }
        Iterator<E> it = c1769NJMlCixm.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(com.applovin.shadow.okio.FileSystem fileSystem, Path path, boolean z) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "fileOrDirectory");
        Iterator it = AbstractC1477yh.m21962EcrQTnpuWeUzy(new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, path, null)).iterator();
        while (it.hasNext()) {
            fileSystem.delete((Path) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean commonExists(com.applovin.shadow.okio.FileSystem fileSystem, Path path) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final InterfaceC1342vh commonListRecursively(com.applovin.shadow.okio.FileSystem fileSystem, Path path, boolean z) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "dir");
        return AbstractC1477yh.m21962EcrQTnpuWeUzy(new C01711(path, fileSystem, z, null));
    }

    public static final FileMetadata commonMetadata(com.applovin.shadow.okio.FileSystem fileSystem, Path path) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public static final Path symlinkTarget(com.applovin.shadow.okio.FileSystem fileSystem, Path path) throws IOException {
        N.m18278jtfZsNJMlC(fileSystem, "<this>");
        N.m18278jtfZsNJMlC(path, hMPwF.LEgvwYbrNO);
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        N.m18273ixm(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
