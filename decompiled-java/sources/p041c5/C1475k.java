package p041c5;

import org.jetbrains.annotations.NotNull;
import p164h5.InterfaceC6100d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c5.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lc5/k;", "Lh5/d$c;", "delegate", "Lc5/b;", "autoCloser", "<init>", "(Lh5/d$c;Lc5/b;)V", "Lh5/d$b;", "configuration", "Lc5/g;", "b", "(Lh5/d$b;)Lc5/g;", "a", "Lh5/d$c;", "Lc5/b;", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1475k implements InterfaceC6100d.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6100d.c delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C1466b autoCloser;

    public C1475k(@NotNull InterfaceC6100d.c delegate, @NotNull C1466b autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
    }

    @Override // p164h5.InterfaceC6100d.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1471g mo8108a(@NotNull InterfaceC6100d.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C1471g(this.delegate.mo8108a(configuration), this.autoCloser);
    }
}
