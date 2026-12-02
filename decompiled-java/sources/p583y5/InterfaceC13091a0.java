package p583y5;

/* JADX INFO: renamed from: y5.a0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13091a0 {

    /* JADX INFO: renamed from: a */
    public static final b.c f48036a;

    /* JADX INFO: renamed from: b */
    public static final b.C14279b f48037b;

    /* JADX INFO: renamed from: y5.a0$b */
    public static abstract class b {

        /* JADX INFO: renamed from: y5.a0$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final Throwable f48038a;

            public a(Throwable th2) {
                this.f48038a = th2;
            }

            public String toString() {
                return "FAILURE (" + this.f48038a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: y5.a0$b$b, reason: collision with other inner class name */
        public static final class C14279b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            public C14279b() {
            }
        }

        /* JADX INFO: renamed from: y5.a0$b$c */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            public c() {
            }
        }
    }

    static {
        f48036a = new b.c();
        f48037b = new b.C14279b();
    }
}
