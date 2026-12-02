package ua;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.Status;
import org.jetbrains.annotations.Nullable;
import p456ta.C11228a;
import p456ta.C11232c;
import p456ta.C11233c0;
import p456ta.C11236e;
import p456ta.C11237e0;
import p456ta.C11240g;
import p456ta.C11241g0;
import p456ta.C11244i;
import p456ta.C11245i0;
import p456ta.C11249k0;
import p456ta.C11252m;
import p456ta.C11253m0;
import p456ta.C11261q0;
import p456ta.C11264s;
import p456ta.C11266u;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ua.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104¨\u00065"}, m29992d2 = {"Lua/c;", "Lua/a$a;", "<init>", "()V", "Lcom/google/android/gms/common/api/Status;", "status", "Lta/m0;", "result", BuildConfig.FLAVOR, "f0", "(Lcom/google/android/gms/common/api/Status;Lta/m0;)V", "Lta/e0;", "K0", "(Lcom/google/android/gms/common/api/Status;Lta/e0;)V", "Lta/m;", "b1", "(Lcom/google/android/gms/common/api/Status;Lta/m;)V", "Lta/i;", "I1", "(Lcom/google/android/gms/common/api/Status;Lta/i;)V", "Lta/g;", "c2", "(Lcom/google/android/gms/common/api/Status;Lta/g;)V", "Lta/g0;", "R0", "(Lcom/google/android/gms/common/api/Status;Lta/g0;)V", "Lta/k0;", "Q0", "(Lcom/google/android/gms/common/api/Status;Lta/k0;)V", "Lta/i0;", "b0", "(Lcom/google/android/gms/common/api/Status;Lta/i0;)V", "Lta/c;", "B", "(Lcom/google/android/gms/common/api/Status;Lta/c;)V", "Lta/q0;", "e0", "(Lcom/google/android/gms/common/api/Status;Lta/q0;)V", "Lta/e;", "M1", "(Lcom/google/android/gms/common/api/Status;Lta/e;)V", "Lta/c0;", "e2", "(Lcom/google/android/gms/common/api/Status;Lta/c0;)V", "Lta/u;", "f1", "(Lcom/google/android/gms/common/api/Status;Lta/u;)V", "Lta/s;", "C0", "(Lcom/google/android/gms/common/api/Status;Lta/s;)V", "Lta/a;", "Q", "(Lcom/google/android/gms/common/api/Status;Lta/a;)V", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractBinderC11678c extends InterfaceC11676a.a {
    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: B */
    public void mo45262B(@NonNull Status status, @Nullable C11232c result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: C0 */
    public void mo45263C0(@NonNull Status status, @Nullable C11264s result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: I1 */
    public void mo45264I1(@NonNull Status status, @Nullable C11244i result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: K0 */
    public void mo45265K0(@NonNull Status status, @Nullable C11237e0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: M1 */
    public void mo45266M1(@NonNull Status status, @Nullable C11236e result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: Q */
    public void mo45267Q(@NonNull Status status, @Nullable C11228a result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: Q0 */
    public void mo45268Q0(@NonNull Status status, @Nullable C11249k0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: R0 */
    public void mo45269R0(@NonNull Status status, @Nullable C11241g0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: b0 */
    public void mo45270b0(@NonNull Status status, @Nullable C11245i0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: b1 */
    public void mo45271b1(@NonNull Status status, @Nullable C11252m result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: c2 */
    public void mo45272c2(@NonNull Status status, @Nullable C11240g result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: e0 */
    public void mo45273e0(@NonNull Status status, @Nullable C11261q0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: e2 */
    public void mo45274e2(@NonNull Status status, @Nullable C11233c0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: f0 */
    public void mo45275f0(@NonNull Status status, @Nullable C11253m0 result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // ua.InterfaceC11676a
    /* JADX INFO: renamed from: f1 */
    public void mo45276f1(@NonNull Status status, @Nullable C11266u result) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new UnsupportedOperationException();
    }
}
