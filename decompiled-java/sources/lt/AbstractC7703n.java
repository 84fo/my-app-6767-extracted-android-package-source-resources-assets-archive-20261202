package lt;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: lt.n */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7703n {

    /* JADX INFO: renamed from: lt.n$a */
    public class a extends AbstractC7703n {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC7702m.b f29328a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7696g f29329b;

        public a(InterfaceC7702m.b bVar, C7696g c7696g) {
            this.f29328a = bVar;
            this.f29329b = c7696g;
        }

        @Override // lt.AbstractC7703n
        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC7702m mo31822a() {
            return this.f29328a.mo31818a(this.f29329b, new C7708s());
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static AbstractC7703n m31821b(@NonNull InterfaceC7702m.b bVar, @NonNull C7696g c7696g) {
        return new a(bVar, c7696g);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract InterfaceC7702m mo31822a();
}
