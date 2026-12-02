package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7228t;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010%J\u000f\u0010+\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u0002\u00101¨\u00062"}, m29992d2 = {"Lew/l;", "Lew/k;", "delegate", "<init>", "(Lew/k;)V", "Lew/b0;", "path", BuildConfig.FLAVOR, "functionName", "parameterName", "y", "(Lew/b0;Ljava/lang/String;Ljava/lang/String;)Lew/b0;", "z", "(Lew/b0;Ljava/lang/String;)Lew/b0;", "Lew/j;", "p", "(Lew/b0;)Lew/j;", "dir", BuildConfig.FLAVOR, "n", "(Lew/b0;)Ljava/util/List;", "file", "Lew/i;", "r", "(Lew/b0;)Lew/i;", "Lew/l0;", "w", "(Lew/b0;)Lew/l0;", BuildConfig.FLAVOR, "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "mustExist", "b", BuildConfig.FLAVOR, "f", "(Lew/b0;Z)V", Payload.SOURCE, "target", "c", "(Lew/b0;Lew/b0;)V", "k", "close", "()V", "toString", "()Ljava/lang/String;", "e", "Lew/k;", "()Lew/k;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC4736l extends AbstractC4734k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k delegate;

    public AbstractC4736l(@NotNull AbstractC4734k delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC4733j0 mo22505b(@NotNull C4717b0 file, boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.delegate.mo22505b(m22522y(file, "appendingSink", "file"), mustExist);
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: c */
    public void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.delegate.mo22506c(m22522y(source, "atomicMove", Payload.SOURCE), m22522y(target, "atomicMove", "target"));
    }

    @Override // p115ew.AbstractC4734k, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: f */
    public void mo22509f(@NotNull C4717b0 dir, boolean mustCreate) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.delegate.mo22509f(m22522y(dir, "createDirectory", "dir"), mustCreate);
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: k */
    public void mo22511k(@NotNull C4717b0 path, boolean mustExist) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.delegate.mo22511k(m22522y(path, "delete", "path"), mustExist);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: n */
    public List<C4717b0> mo22513n(@NotNull C4717b0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<C4717b0> listMo22513n = this.delegate.mo22513n(m22522y(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo22513n.iterator();
        while (it.hasNext()) {
            arrayList.add(m22523z((C4717b0) it.next(), "list"));
        }
        C7228t.m30241x(arrayList);
        return arrayList;
    }

    @Override // p115ew.AbstractC4734k
    @Nullable
    /* JADX INFO: renamed from: p */
    public C4732j mo22515p(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C4732j c4732jMo22515p = this.delegate.mo22515p(m22522y(path, "metadataOrNull", "path"));
        if (c4732jMo22515p == null) {
            return null;
        }
        return c4732jMo22515p.getSymlinkTarget() == null ? c4732jMo22515p : C4732j.m22497b(c4732jMo22515p, false, false, m22523z(c4732jMo22515p.getSymlinkTarget(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: r */
    public AbstractC4730i mo22516r(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.delegate.mo22516r(m22522y(file, "openReadOnly", "file"));
    }

    @NotNull
    public String toString() {
        return C7252d0.m30323b(getClass()).mo30348h() + '(' + this.delegate + ')';
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: u */
    public InterfaceC4733j0 mo22518u(@NotNull C4717b0 file, boolean mustCreate) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.delegate.mo22518u(m22522y(file, "sink", "file"), mustCreate);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: w */
    public InterfaceC4737l0 mo22519w(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.delegate.mo22519w(m22522y(file, Payload.SOURCE, "file"));
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public C4717b0 m22522y(@NotNull C4717b0 path, @NotNull String functionName, @NotNull String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        return path;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public C4717b0 m22523z(@NotNull C4717b0 path, @NotNull String functionName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        return path;
    }
}
