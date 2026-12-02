package p167h8;

/* JADX INFO: renamed from: h8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6140b {
    /* JADX INFO: renamed from: a */
    public static <TInput, TResult, TException extends Throwable> TResult m26709a(int i10, TInput tinput, InterfaceC6139a<TInput, TResult, TException> interfaceC6139a, InterfaceC6141c<TInput, TResult> interfaceC6141c) {
        TResult tresultApply;
        if (i10 < 1) {
            return interfaceC6139a.apply(tinput);
        }
        do {
            tresultApply = interfaceC6139a.apply(tinput);
            tinput = interfaceC6141c.mo319a(tinput, tresultApply);
            if (tinput == null) {
                break;
            }
            i10--;
        } while (i10 >= 1);
        return tresultApply;
    }
}
