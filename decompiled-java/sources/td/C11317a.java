package td;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p417rd.AbstractC10666e;
import p417rd.C10662a;
import p417rd.C10665d;
import p417rd.InterfaceC10663b;
import p457tb.C11296m;

/* JADX INFO: renamed from: td.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11317a implements InterfaceC10663b {

    /* JADX INFO: renamed from: a */
    public C10662a f41700a;

    /* JADX INFO: renamed from: b */
    public AbstractC10666e f41701b;

    @Override // p417rd.InterfaceC10663b
    @NonNull
    /* JADX INFO: renamed from: a */
    public Task<AbstractC10666e> mo42064a(@NonNull C10665d c10665d) {
        C10662a c10662a = this.f41700a;
        if (c10662a != null) {
            return C11296m.m44271e(c10662a);
        }
        AbstractC10666e abstractC10666e = this.f41701b;
        return abstractC10666e != null ? C11296m.m44272f(abstractC10666e) : C11296m.m44271e(new IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    /* JADX INFO: renamed from: b */
    public void m44308b(@NonNull AbstractC10666e abstractC10666e) {
        this.f41700a = null;
        this.f41701b = abstractC10666e;
    }
}
