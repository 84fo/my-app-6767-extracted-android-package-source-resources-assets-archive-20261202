package p242k9;

/* JADX INFO: renamed from: k9.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7059l0 {

    /* JADX INFO: renamed from: a */
    public String f27763a = null;

    /* JADX INFO: renamed from: b */
    public Boolean f27764b = null;

    /* JADX INFO: renamed from: c */
    public Boolean f27765c = null;

    public /* synthetic */ C7059l0(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final C7059l0 m29585a(String str) {
        this.f27763a = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C7059l0 m29586b(boolean z10) {
        this.f27764b = Boolean.valueOf(z10);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C7059l0 m29587c(boolean z10) {
        this.f27765c = Boolean.valueOf(z10);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C7061m0 m29588d() {
        Boolean bool = this.f27764b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f27765c != null) {
            return new C7061m0(this.f27763a, bool.booleanValue(), false, false, this.f27765c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
