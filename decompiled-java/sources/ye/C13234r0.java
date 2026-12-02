package ye;

/* JADX INFO: renamed from: ye.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13234r0 extends RuntimeException {

    /* JADX INFO: renamed from: ye.r0$a */
    public interface a<T> {
        T get();
    }

    public C13234r0(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m50622a(a<T> aVar) {
        try {
            return aVar.get();
        } catch (Exception e10) {
            throw new C13234r0(e10);
        }
    }

    public C13234r0(String str, Throwable th2) {
        super(str, th2);
    }

    public C13234r0(Throwable th2) {
        super(th2);
    }
}
