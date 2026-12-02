package je;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: je.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6872t {

    /* JADX INFO: renamed from: je.t$a */
    public static class a<T> implements InterfaceC6871s<T>, Serializable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC6871s<T> f27102a;

        /* JADX INFO: renamed from: b */
        public volatile transient boolean f27103b;

        /* JADX INFO: renamed from: c */
        public transient T f27104c;

        public a(InterfaceC6871s<T> interfaceC6871s) {
            this.f27102a = (InterfaceC6871s) C6866n.m28866l(interfaceC6871s);
        }

        @Override // je.InterfaceC6871s
        public T get() {
            if (!this.f27103b) {
                synchronized (this) {
                    try {
                        if (!this.f27103b) {
                            T t8 = this.f27102a.get();
                            this.f27104c = t8;
                            this.f27103b = true;
                            return t8;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (T) C6861i.m28847a(this.f27104c);
        }

        public String toString() {
            Object string;
            if (this.f27103b) {
                String strValueOf = String.valueOf(this.f27104c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            } else {
                string = this.f27102a;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: renamed from: je.t$b */
    public static class b<T> implements InterfaceC6871s<T> {

        /* JADX INFO: renamed from: a */
        public volatile InterfaceC6871s<T> f27105a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f27106b;

        /* JADX INFO: renamed from: c */
        public T f27107c;

        public b(InterfaceC6871s<T> interfaceC6871s) {
            this.f27105a = (InterfaceC6871s) C6866n.m28866l(interfaceC6871s);
        }

        @Override // je.InterfaceC6871s
        public T get() {
            if (!this.f27106b) {
                synchronized (this) {
                    try {
                        if (!this.f27106b) {
                            InterfaceC6871s<T> interfaceC6871s = this.f27105a;
                            Objects.requireNonNull(interfaceC6871s);
                            T t8 = interfaceC6871s.get();
                            this.f27107c = t8;
                            this.f27106b = true;
                            this.f27105a = null;
                            return t8;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (T) C6861i.m28847a(this.f27107c);
        }

        public String toString() {
            Object string = this.f27105a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f27107c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: renamed from: je.t$c */
    public static class c<T> implements InterfaceC6871s<T>, Serializable {

        /* JADX INFO: renamed from: a */
        public final T f27108a;

        public c(T t8) {
            this.f27108a = t8;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return C6862j.m28848a(this.f27108a, ((c) obj).f27108a);
            }
            return false;
        }

        @Override // je.InterfaceC6871s
        public T get() {
            return this.f27108a;
        }

        public int hashCode() {
            return C6862j.m28849b(this.f27108a);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f27108a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Suppliers.ofInstance(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC6871s<T> m28897a(InterfaceC6871s<T> interfaceC6871s) {
        if ((interfaceC6871s instanceof b) || (interfaceC6871s instanceof a)) {
            return interfaceC6871s;
        }
        return interfaceC6871s instanceof Serializable ? new a(interfaceC6871s) : new b(interfaceC6871s);
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC6871s<T> m28898b(T t8) {
        return new c(t8);
    }
}
