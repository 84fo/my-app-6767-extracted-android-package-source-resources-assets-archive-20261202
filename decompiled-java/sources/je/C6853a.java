package je;

/* JADX INFO: renamed from: je.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6853a<T> extends AbstractC6863k<T> {

    /* JADX INFO: renamed from: a */
    public static final C6853a<Object> f27033a = new C6853a<>();

    /* JADX INFO: renamed from: e */
    public static <T> AbstractC6863k<T> m28820e() {
        return f27033a;
    }

    @Override // je.AbstractC6863k
    /* JADX INFO: renamed from: b */
    public T mo28821b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // je.AbstractC6863k
    /* JADX INFO: renamed from: c */
    public boolean mo28822c() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
