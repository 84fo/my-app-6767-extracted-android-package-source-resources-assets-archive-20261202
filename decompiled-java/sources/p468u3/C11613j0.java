package p468u3;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.j0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\nB\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m29992d2 = {"Lu3/j0;", "Lkotlin/coroutines/CoroutineContext$Element;", "parent", "Lu3/k;", "instance", "<init>", "(Lu3/j0;Lu3/k;)V", "Lu3/i;", "candidate", BuildConfig.FLAVOR, "a", "(Lu3/i;)V", "Lu3/j0;", "b", "Lu3/k;", "Lkotlin/coroutines/CoroutineContext$b;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "key", "c", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11613j0 implements CoroutineContext.Element {

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final String f42465d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C11613j0 parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11614k<?> instance;

    public C11613j0(@Nullable C11613j0 c11613j0, @NotNull C11614k<?> instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.parent = c11613j0;
        this.instance = instance;
    }

    /* JADX INFO: renamed from: a */
    public final void m45048a(@NotNull InterfaceC11610i<?> candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (this.instance == candidate) {
            throw new IllegalStateException(f42465d.toString());
        }
        C11613j0 c11613j0 = this.parent;
        if (c11613j0 != null) {
            c11613j0.m45048a(candidate);
        }
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.C7235a.m30270a(this, r10, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, p638kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
        return (E) CoroutineContext.Element.C7235a.m30271b(this, interfaceC7237b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.InterfaceC7237b<?> getKey() {
        return Companion.C14229a.f42468a;
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
        return CoroutineContext.Element.C7235a.m30272c(this, interfaceC7237b);
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7235a.m30273d(this, coroutineContext);
    }
}
