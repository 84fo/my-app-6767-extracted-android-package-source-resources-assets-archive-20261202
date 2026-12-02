package p499v6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.Map;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.C3973j0;
import p115ew.C4722e;
import p115ew.InterfaceC4724f;
import p140fu.C5447c;
import p326o6.InterfaceC9093a;
import p471u6.InterfaceC11668r;
import p471u6.NetworkHeaders;
import p471u6.NetworkResponse;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: v6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\tH\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\t*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u0006*\u00060\u0014j\u0002`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lu6/n$a;", BuildConfig.FLAVOR, "line", "b", "(Lu6/n$a;Ljava/lang/String;)Lu6/n$a;", "Lo6/a$b;", BuildConfig.FLAVOR, "a", "(Lo6/a$b;)V", "Lu6/r;", "Lew/e;", "e", "(Lu6/r;Leu/b;)Ljava/lang/Object;", "Lu6/n;", "other", "d", "(Lu6/n;Lu6/n;)Lu6/n;", "Lu6/q;", "f", "(Lu6/q;)Lu6/r;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "c", "(Ljava/lang/AutoCloseable;)V", "coil-network-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11992e {

    /* JADX INFO: renamed from: v6.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.internal.UtilsKt", m26366f = "utils.kt", m26367l = {31}, m26368m = "readBuffer")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f44000t;

        /* JADX INFO: renamed from: u */
        public Object f44001u;

        /* JADX INFO: renamed from: v */
        public Object f44002v;

        /* JADX INFO: renamed from: w */
        public Object f44003w;

        /* JADX INFO: renamed from: x */
        public int f44004x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f44005y;

        /* JADX INFO: renamed from: z */
        public int f44006z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44005y = obj;
            this.f44006z |= Integer.MIN_VALUE;
            return C11992e.m46522e(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m46518a(@NotNull InterfaceC9093a.b bVar) {
        try {
            bVar.mo37210a();
        } catch (Exception unused) {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final NetworkHeaders.a m46519b(@NotNull NetworkHeaders.a aVar, @NotNull String str) {
        int iM0 = StringsKt.m30506m0(str, ':', 0, false, 6, null);
        if (iM0 == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iM0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.m30509n1(strSubstring).toString();
        String strSubstring2 = str.substring(iM0 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        aVar.m45204a(string, strSubstring2);
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public static final void m46520c(@NotNull AutoCloseable autoCloseable) {
        try {
            C3973j0.m20140a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final NetworkHeaders m46521d(@NotNull NetworkHeaders networkHeaders, @NotNull NetworkHeaders networkHeaders2) {
        NetworkHeaders.a aVarM45203d = networkHeaders.m45203d();
        for (Map.Entry<String, List<String>> entry : networkHeaders2.m45201b().entrySet()) {
            aVarM45203d.m45207d(entry.getKey(), entry.getValue());
        }
        return aVarM45203d.m45205b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: e */
    public static final Object m46522e(@NotNull InterfaceC11668r interfaceC11668r, @NotNull InterfaceC4681b<? super C4722e> interfaceC4681b) throws Exception {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th2;
        AutoCloseable autoCloseable2;
        InterfaceC4724f interfaceC4724f;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f44006z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f44006z = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f44005y;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f44006z;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4724f = (C4722e) aVar.f44003w;
            autoCloseable = (AutoCloseable) aVar.f44001u;
            try {
                C13947o.m52701b(obj);
                autoCloseable2 = autoCloseable;
                C9042a.m36932a(autoCloseable2, null);
                return interfaceC4724f;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    C9042a.m36932a(autoCloseable, th2);
                    throw th4;
                }
            }
        }
        C13947o.m52701b(obj);
        try {
            InterfaceC4724f c4722e = new C4722e();
            aVar.f44000t = C6015l.m26378a(interfaceC11668r);
            aVar.f44001u = interfaceC11668r;
            aVar.f44002v = C6015l.m26378a(interfaceC11668r);
            aVar.f44003w = c4722e;
            aVar.f44004x = 0;
            aVar.f44006z = 1;
            if (interfaceC11668r.mo45220D(c4722e, aVar) == objM24843e) {
                return objM24843e;
            }
            autoCloseable2 = interfaceC11668r;
            interfaceC4724f = c4722e;
            C9042a.m36932a(autoCloseable2, null);
            return interfaceC4724f;
        } catch (Throwable th5) {
            autoCloseable = interfaceC11668r;
            th2 = th5;
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final InterfaceC11668r m46523f(@NotNull NetworkResponse networkResponse) {
        InterfaceC11668r body = networkResponse.getBody();
        if (body != null) {
            return body;
        }
        throw new IllegalStateException("body == null");
    }
}
