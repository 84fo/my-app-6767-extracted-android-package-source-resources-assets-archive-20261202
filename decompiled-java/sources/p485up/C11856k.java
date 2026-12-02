package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: up.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C11856k implements InterfaceC12697d<Set<JsonAdapterBinding<?>>> {

    /* JADX INFO: renamed from: up.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C11856k f43485a = new C11856k();
    }

    /* JADX INFO: renamed from: a */
    public static C11856k m45906a() {
        return a.f43485a;
    }

    /* JADX INFO: renamed from: c */
    public static Set<JsonAdapterBinding<?>> m45907c() {
        return (Set) C12701h.m48415e(C3267f.m17449g());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<JsonAdapterBinding<?>> get() {
        return m45907c();
    }
}
