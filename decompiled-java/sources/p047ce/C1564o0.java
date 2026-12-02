package p047ce;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import de.InterfaceC3769u0;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ce.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1564o0 implements InterfaceC1536b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3769u0 f6477a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3769u0 f6478b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3769u0 f6479c;

    public C1564o0(InterfaceC3769u0 interfaceC3769u0, InterfaceC3769u0 interfaceC3769u1, InterfaceC3769u0 interfaceC3769u2) {
        this.f6477a = interfaceC3769u0;
        this.f6478b = interfaceC3769u1;
        this.f6479c = interfaceC3769u2;
    }

    @Override // p047ce.InterfaceC1536b
    @NonNull
    /* JADX INFO: renamed from: a */
    public final Task<Void> mo8270a(List<String> list) {
        return m8319g().mo8270a(list);
    }

    @Override // p047ce.InterfaceC1536b
    @NonNull
    /* JADX INFO: renamed from: b */
    public final Set<String> mo8271b() {
        return m8319g().mo8271b();
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: c */
    public final void mo8272c(@NonNull InterfaceC1545f interfaceC1545f) {
        m8319g().mo8272c(interfaceC1545f);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: d */
    public final Task<Integer> mo8273d(@NonNull C1541d c1541d) {
        return m8319g().mo8273d(c1541d);
    }

    @Override // p047ce.InterfaceC1536b
    @NonNull
    /* JADX INFO: renamed from: e */
    public final Task<Void> mo8274e(List<String> list) {
        return m8319g().mo8274e(list);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: f */
    public final void mo8275f(@NonNull InterfaceC1545f interfaceC1545f) {
        m8319g().mo8275f(interfaceC1545f);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC1536b m8319g() {
        return this.f6479c.zza() != null ? (InterfaceC1536b) this.f6478b.zza() : (InterfaceC1536b) this.f6477a.zza();
    }
}
