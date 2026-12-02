package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o */
/* JADX INFO: loaded from: classes.dex */
public class C0634o {

    /* JADX INFO: renamed from: b */
    public static volatile C0634o f2644b;

    /* JADX INFO: renamed from: c */
    public static final C0634o f2645c = new C0634o(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC0658x.e<?, ?>> f2646a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f2647a;

        /* JADX INFO: renamed from: b */
        public final int f2648b;

        public a(Object obj, int i10) {
            this.f2647a = obj;
            this.f2648b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2647a == aVar.f2647a && this.f2648b == aVar.f2648b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f2647a) * 65535) + this.f2648b;
        }
    }

    public C0634o() {
        this.f2646a = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public static C0634o m3150b() {
        C0634o c0634oM3125a;
        if (C0600c1.f2524d) {
            return f2645c;
        }
        C0634o c0634o = f2644b;
        if (c0634o != null) {
            return c0634o;
        }
        synchronized (C0634o.class) {
            try {
                c0634oM3125a = f2644b;
                if (c0634oM3125a == null) {
                    c0634oM3125a = C0631n.m3125a();
                    f2644b = c0634oM3125a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0634oM3125a;
    }

    /* JADX INFO: renamed from: a */
    public <ContainingType extends InterfaceC0644r0> AbstractC0658x.e<ContainingType, ?> m3151a(ContainingType containingtype, int i10) {
        return (AbstractC0658x.e) this.f2646a.get(new a(containingtype, i10));
    }

    public C0634o(boolean z10) {
        this.f2646a = Collections.EMPTY_MAP;
    }
}
