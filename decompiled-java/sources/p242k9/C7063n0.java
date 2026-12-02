package p242k9;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: k9.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7063n0 extends C7065o0 {

    /* JADX INFO: renamed from: f */
    public final Callable f27773f;

    public /* synthetic */ C7063n0(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f27773f = callable;
    }

    @Override // p242k9.C7065o0
    /* JADX INFO: renamed from: a */
    public final String mo29592a() {
        try {
            return (String) this.f27773f.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
