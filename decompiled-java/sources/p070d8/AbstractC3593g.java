package p070d8;

/* JADX INFO: renamed from: d8.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3593g {

    /* JADX INFO: renamed from: d8.g$a */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC3593g m19086a() {
        return new C3588b(a.FATAL_ERROR, -1L);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC3593g m19087d() {
        return new C3588b(a.INVALID_PAYLOAD, -1L);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC3593g m19088e(long j10) {
        return new C3588b(a.OK, j10);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC3593g m19089f() {
        return new C3588b(a.TRANSIENT_ERROR, -1L);
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo19078b();

    /* JADX INFO: renamed from: c */
    public abstract a mo19079c();
}
