package p242k9;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: k9.o0 */
/* JADX INFO: loaded from: classes.dex */
public class C7065o0 {

    /* JADX INFO: renamed from: e */
    public static final C7065o0 f27775e = new C7065o0(true, 3, 1, null, null, -1);

    /* JADX INFO: renamed from: a */
    public final boolean f27776a;

    /* JADX INFO: renamed from: b */
    public final String f27777b;

    /* JADX INFO: renamed from: c */
    public final Throwable f27778c;

    /* JADX INFO: renamed from: d */
    public final int f27779d;

    public C7065o0(boolean z10, int i10, int i11, String str, Throwable th2, long j10) {
        this.f27776a = z10;
        this.f27779d = i10;
        this.f27777b = str;
        this.f27778c = th2;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static C7065o0 m29593b() {
        return f27775e;
    }

    /* JADX INFO: renamed from: c */
    public static C7065o0 m29594c(@NonNull String str) {
        return new C7065o0(false, 1, 5, str, null, -1L);
    }

    /* JADX INFO: renamed from: d */
    public static C7065o0 m29595d(@NonNull String str, @NonNull Throwable th2) {
        return new C7065o0(false, 1, 5, str, th2, -1L);
    }

    /* JADX INFO: renamed from: f */
    public static C7065o0 m29596f(int i10, long j10) {
        return new C7065o0(true, i10, 1, null, null, j10);
    }

    /* JADX INFO: renamed from: g */
    public static C7065o0 m29597g(int i10, int i11, @NonNull String str, Throwable th2) {
        return new C7065o0(false, i10, i11, str, th2, -1L);
    }

    /* JADX INFO: renamed from: a */
    public String mo29592a() {
        return this.f27777b;
    }

    /* JADX INFO: renamed from: e */
    public final void m29598e() {
        if (this.f27776a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th2 = this.f27778c;
        if (th2 != null) {
            Log.d("GoogleCertificatesRslt", mo29592a(), th2);
        } else {
            Log.d("GoogleCertificatesRslt", mo29592a());
        }
    }

    public /* synthetic */ C7065o0(boolean z10, int i10, int i11, String str, Throwable th2, long j10, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
