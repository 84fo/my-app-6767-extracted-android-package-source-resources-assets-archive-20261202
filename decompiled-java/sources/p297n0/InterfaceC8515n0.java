package p297n0;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.List;
import java.util.Set;
import p144g0.C5510g0;
import p144g0.C5557s;
import p144g0.C5569v;
import p159h0.InterfaceC6073a;
import p433s0.InterfaceC10865m;

/* JADX INFO: renamed from: n0.n0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8515n0 extends InterfaceC8535r0 {

    /* JADX INFO: renamed from: n0.n0$a */
    public interface a {
        @SuppressLint({"LambdaLast"})
        /* JADX INFO: renamed from: a */
        InterfaceC8515n0 mo35001a(Context context, AbstractC8483h1 abstractC8483h1, C5569v c5569v, long j10, C5510g0 c5510g0, InterfaceC10865m interfaceC10865m);
    }

    /* JADX INFO: renamed from: a */
    Object mo34996a();

    /* JADX INFO: renamed from: b */
    InterfaceC8525p0 mo34997b(String str);

    /* JADX INFO: renamed from: c */
    InterfaceC8443a3<List<C5557s>> mo34998c();

    /* JADX INFO: renamed from: d */
    Set<String> mo34999d();

    /* JADX INFO: renamed from: f */
    InterfaceC6073a mo35000f();

    default void shutdown() {
    }
}
