package p329o9;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p268l9.AbstractC7490k;
import p268l9.InterfaceC7495p;
import p457tb.C11292k;

/* JADX INFO: renamed from: o9.r */
/* JADX INFO: loaded from: classes.dex */
public class C9174r {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9172q0 f34933a = new C9163n0();

    /* JADX INFO: renamed from: o9.r$a */
    public interface a<R extends InterfaceC7495p, T> {
        /* JADX INFO: renamed from: a */
        T mo19106a(@NonNull R r10);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <R extends InterfaceC7495p, T> Task<T> m37494a(@NonNull AbstractC7490k<R> abstractC7490k, @NonNull a<R, T> aVar) {
        InterfaceC9172q0 interfaceC9172q0 = f34933a;
        C11292k c11292k = new C11292k();
        abstractC7490k.mo9753c(new C9166o0(abstractC7490k, c11292k, aVar, interfaceC9172q0));
        return c11292k.m44262a();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <R extends InterfaceC7495p> Task<Void> m37495b(@NonNull AbstractC7490k<R> abstractC7490k) {
        return m37494a(abstractC7490k, new C9169p0());
    }
}
