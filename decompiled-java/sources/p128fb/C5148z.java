package p128fb;

/* JADX INFO: renamed from: fb.z */
/* JADX INFO: loaded from: classes.dex */
public final class C5148z extends AbstractC5072m0 {

    /* JADX INFO: renamed from: a */
    public static final C5148z f20444a = new C5148z();

    @Override // p128fb.AbstractC5072m0
    /* JADX INFO: renamed from: a */
    public final Object mo23981a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p128fb.AbstractC5072m0
    /* JADX INFO: renamed from: b */
    public final boolean mo23982b() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
