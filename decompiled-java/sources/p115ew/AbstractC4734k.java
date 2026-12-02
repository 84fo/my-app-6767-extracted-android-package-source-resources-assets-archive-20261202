package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5454d;
import p142fw.C5463m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\b&\u0018\u0000 !2\u00060\u0001j\u0002`\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u000bH&¢\u0006\u0004\b \u0010\u001cJ\u0015\u0010!\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u001eJ!\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H&¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u000bH&¢\u0006\u0004\b,\u0010$J\u0015\u0010-\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b-\u0010'J\u000f\u0010.\u001a\u00020\"H\u0016¢\u0006\u0004\b.\u0010\u0004¨\u0006/"}, m29992d2 = {"Lew/k;", "Ljava/io/Closeable;", "Lokio/Closeable;", "<init>", "()V", "Lew/b0;", "path", "Lew/j;", "o", "(Lew/b0;)Lew/j;", "p", BuildConfig.FLAVOR, "m", "(Lew/b0;)Z", "dir", BuildConfig.FLAVOR, "n", "(Lew/b0;)Ljava/util/List;", "file", "Lew/i;", "r", "(Lew/b0;)Lew/i;", "Lew/l0;", "w", "(Lew/b0;)Lew/l0;", "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "s", "(Lew/b0;)Lew/j0;", "mustExist", "b", "a", BuildConfig.FLAVOR, "f", "(Lew/b0;Z)V", "e", "d", "(Lew/b0;)V", Payload.SOURCE, "target", "c", "(Lew/b0;Lew/b0;)V", "k", "h", "close", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC4734k implements Closeable {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final AbstractC4734k f19058b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C4717b0 f19059c;

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final AbstractC4734k f19060d;

    static {
        AbstractC4734k c4749t;
        try {
            Class.forName("java.nio.file.Files");
            c4749t = new C4750u();
        } catch (ClassNotFoundException unused) {
            c4749t = new C4749t();
        }
        f19058b = c4749t;
        C4717b0.Companion companion = C4717b0.INSTANCE;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        f19059c = C4717b0.Companion.m22320e(companion, property, false, 1, null);
        ClassLoader classLoader = C5463m.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        f19060d = new C5463m(classLoader, false, null, 4, null);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m22503g(AbstractC4734k abstractC4734k, C4717b0 c4717b0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        abstractC4734k.mo22509f(c4717b0, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC4733j0 m22504a(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return mo22505b(file, false);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract InterfaceC4733j0 mo22505b(@NotNull C4717b0 file, boolean mustExist);

    /* JADX INFO: renamed from: c */
    public abstract void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public final void m22507d(@NotNull C4717b0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        m22508e(dir, false);
    }

    /* JADX INFO: renamed from: e */
    public final void m22508e(@NotNull C4717b0 dir, boolean mustCreate) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        C5454d.m24866a(this, dir, mustCreate);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo22509f(@NotNull C4717b0 dir, boolean mustCreate);

    /* JADX INFO: renamed from: h */
    public final void m22510h(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        mo22511k(path, false);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo22511k(@NotNull C4717b0 path, boolean mustExist);

    /* JADX INFO: renamed from: m */
    public final boolean m22512m(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return C5454d.m24867b(this, path);
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public abstract List<C4717b0> mo22513n(@NotNull C4717b0 dir);

    @NotNull
    /* JADX INFO: renamed from: o */
    public final C4732j m22514o(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return C5454d.m24868c(this, path);
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public abstract C4732j mo22515p(@NotNull C4717b0 path);

    @NotNull
    /* JADX INFO: renamed from: r */
    public abstract AbstractC4730i mo22516r(@NotNull C4717b0 file);

    @NotNull
    /* JADX INFO: renamed from: s */
    public final InterfaceC4733j0 m22517s(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return mo22518u(file, false);
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public abstract InterfaceC4733j0 mo22518u(@NotNull C4717b0 file, boolean mustCreate);

    @NotNull
    /* JADX INFO: renamed from: w */
    public abstract InterfaceC4737l0 mo22519w(@NotNull C4717b0 file);
}
