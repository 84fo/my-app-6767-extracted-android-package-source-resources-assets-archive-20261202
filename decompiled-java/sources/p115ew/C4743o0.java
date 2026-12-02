package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5460j;
import p142fw.C5465o;
import p142fw.C5470t;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.o0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 62\u00020\u0001:\u00017B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\"J\u001f\u0010&\u001a\u00020%2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010'J\u0017\u0010-\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00101R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, m29992d2 = {"Lew/o0;", "Lew/k;", "Lew/b0;", "zipPath", "fileSystem", BuildConfig.FLAVOR, "Lfw/o;", "entries", BuildConfig.FLAVOR, "comment", "<init>", "(Lew/b0;Lew/k;Ljava/util/Map;Ljava/lang/String;)V", "dir", BuildConfig.FLAVOR, "throwOnFailure", BuildConfig.FLAVOR, "z", "(Lew/b0;Z)Ljava/util/List;", "path", "Lew/j;", "p", "(Lew/b0;)Lew/j;", "file", "Lew/i;", "r", "(Lew/b0;)Lew/i;", "n", "(Lew/b0;)Ljava/util/List;", "Lew/l0;", "w", "(Lew/b0;)Lew/l0;", "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "mustExist", "b", BuildConfig.FLAVOR, "f", "(Lew/b0;Z)V", Payload.SOURCE, "target", "c", "(Lew/b0;Lew/b0;)V", "k", "y", "(Lew/b0;)Lew/b0;", "e", "Lew/b0;", "Lew/k;", "g", "Ljava/util/Map;", "h", "Ljava/lang/String;", "i", "a", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4743o0 extends AbstractC4734k {

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C4717b0 f19071j = C4717b0.Companion.m22320e(C4717b0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4717b0 zipPath;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<C4717b0, C5465o> entries;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final String comment;

    public C4743o0(@NotNull C4717b0 zipPath, @NotNull AbstractC4734k fileSystem, @NotNull Map<C4717b0, C5465o> entries, @Nullable String str) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.zipPath = zipPath;
        this.fileSystem = fileSystem;
        this.entries = entries;
        this.comment = str;
    }

    /* JADX INFO: renamed from: z */
    private final List<C4717b0> m22537z(C4717b0 dir, boolean throwOnFailure) throws IOException {
        C5465o c5465o = this.entries.get(m22538y(dir));
        if (c5465o != null) {
            return CollectionsKt.m30014M0(c5465o.m24918c());
        }
        if (!throwOnFailure) {
            return null;
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC4733j0 mo22505b(@NotNull C4717b0 file, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: c */
    public void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: f */
    public void mo22509f(@NotNull C4717b0 dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: k */
    public void mo22511k(@NotNull C4717b0 path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: n */
    public List<C4717b0> mo22513n(@NotNull C4717b0 dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<C4717b0> listM22537z = m22537z(dir, true);
        Intrinsics.checkNotNull(listM22537z);
        return listM22537z;
    }

    @Override // p115ew.AbstractC4734k
    @Nullable
    /* JADX INFO: renamed from: p */
    public C4732j mo22515p(@NotNull C4717b0 path) throws Throwable {
        Throwable th2;
        Throwable th3;
        Intrinsics.checkNotNullParameter(path, "path");
        C5465o c5465oM24943q = this.entries.get(m22538y(path));
        if (c5465oM24943q == null) {
            return null;
        }
        if (c5465oM24943q.getOffset() != -1) {
            AbstractC4730i abstractC4730iMo22516r = this.fileSystem.mo22516r(this.zipPath);
            try {
                InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(abstractC4730iMo22516r.m22493m(c5465oM24943q.getOffset()));
                try {
                    c5465oM24943q = C5470t.m24943q(interfaceC4726gM22556c, c5465oM24943q);
                    if (interfaceC4726gM22556c != null) {
                        try {
                            interfaceC4726gM22556c.close();
                        } catch (Throwable th4) {
                            th3 = th4;
                        }
                    }
                    th3 = null;
                } catch (Throwable th5) {
                    if (interfaceC4726gM22556c != null) {
                        try {
                            interfaceC4726gM22556c.close();
                        } catch (Throwable th6) {
                            C13927a.m52660a(th5, th6);
                        }
                    }
                    th3 = th5;
                    c5465oM24943q = null;
                }
                if (th3 != null) {
                    throw th3;
                }
                if (abstractC4730iMo22516r != null) {
                    try {
                        abstractC4730iMo22516r.close();
                    } catch (Throwable th7) {
                        th2 = th7;
                    }
                }
                th2 = null;
            } catch (Throwable th8) {
                if (abstractC4730iMo22516r != null) {
                    try {
                        abstractC4730iMo22516r.close();
                    } catch (Throwable th9) {
                        C13927a.m52660a(th8, th9);
                    }
                }
                th2 = th8;
                c5465oM24943q = null;
            }
            if (th2 != null) {
                throw th2;
            }
        }
        return new C4732j(!c5465oM24943q.getIsDirectory(), c5465oM24943q.getIsDirectory(), null, c5465oM24943q.getIsDirectory() ? null : Long.valueOf(c5465oM24943q.getSize()), c5465oM24943q.m24921f(), c5465oM24943q.m24923h(), c5465oM24943q.m24922g(), null, Barcode.FORMAT_ITF, null);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: r */
    public AbstractC4730i mo22516r(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: u */
    public InterfaceC4733j0 mo22518u(@NotNull C4717b0 file, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: w */
    public InterfaceC4737l0 mo22519w(@NotNull C4717b0 file) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(file, "file");
        C5465o c5465o = this.entries.get(m22538y(file));
        if (c5465o == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC4730i abstractC4730iMo22516r = this.fileSystem.mo22516r(this.zipPath);
        InterfaceC4726g th2 = null;
        try {
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(abstractC4730iMo22516r.m22493m(c5465o.getOffset()));
            if (abstractC4730iMo22516r != null) {
                try {
                    abstractC4730iMo22516r.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = interfaceC4726gM22556c;
        } catch (Throwable th4) {
            th = th4;
            if (abstractC4730iMo22516r != null) {
                try {
                    abstractC4730iMo22516r.close();
                } catch (Throwable th5) {
                    C13927a.m52660a(th, th5);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        C5470t.m24947u(th2);
        return c5465o.getCompressionMethod() == 0 ? new C5460j(th2, c5465o.getSize(), true) : new C5460j(new C4746q(new C5460j(th2, c5465o.getCompressedSize(), true), new Inflater(true)), c5465o.getSize(), false);
    }

    /* JADX INFO: renamed from: y */
    public final C4717b0 m22538y(C4717b0 path) {
        return f19071j.m22315o(path, true);
    }
}
