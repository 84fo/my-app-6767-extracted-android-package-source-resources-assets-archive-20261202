package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13131u0;
import p583y5.InterfaceC13105h0;
import p583y5.InterfaceC13112l;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    public UUID f3816a;

    /* JADX INFO: renamed from: b */
    public C0838b f3817b;

    /* JADX INFO: renamed from: c */
    public Set<String> f3818c;

    /* JADX INFO: renamed from: d */
    public C0836a f3819d;

    /* JADX INFO: renamed from: e */
    public int f3820e;

    /* JADX INFO: renamed from: f */
    public Executor f3821f;

    /* JADX INFO: renamed from: g */
    public CoroutineContext f3822g;

    /* JADX INFO: renamed from: h */
    public InterfaceC6426b f3823h;

    /* JADX INFO: renamed from: i */
    public AbstractC13131u0 f3824i;

    /* JADX INFO: renamed from: j */
    public InterfaceC13105h0 f3825j;

    /* JADX INFO: renamed from: k */
    public InterfaceC13112l f3826k;

    /* JADX INFO: renamed from: l */
    public int f3827l;

    /* JADX INFO: renamed from: androidx.work.WorkerParameters$a */
    public static class C0836a {

        /* JADX INFO: renamed from: a */
        public List<String> f3828a;

        /* JADX INFO: renamed from: b */
        public List<Uri> f3829b;

        /* JADX INFO: renamed from: c */
        public Network f3830c;

        public C0836a() {
            List list = Collections.EMPTY_LIST;
            this.f3828a = list;
            this.f3829b = list;
        }
    }

    public WorkerParameters(UUID uuid, C0838b c0838b, Collection<String> collection, C0836a c0836a, int i10, int i11, Executor executor, CoroutineContext coroutineContext, InterfaceC6426b interfaceC6426b, AbstractC13131u0 abstractC13131u0, InterfaceC13105h0 interfaceC13105h0, InterfaceC13112l interfaceC13112l) {
        this.f3816a = uuid;
        this.f3817b = c0838b;
        this.f3818c = new HashSet(collection);
        this.f3819d = c0836a;
        this.f3820e = i10;
        this.f3827l = i11;
        this.f3821f = executor;
        this.f3822g = coroutineContext;
        this.f3823h = interfaceC6426b;
        this.f3824i = abstractC13131u0;
        this.f3825j = interfaceC13105h0;
        this.f3826k = interfaceC13112l;
    }

    /* JADX INFO: renamed from: a */
    public Executor m4973a() {
        return this.f3821f;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC13112l m4974b() {
        return this.f3826k;
    }

    /* JADX INFO: renamed from: c */
    public UUID m4975c() {
        return this.f3816a;
    }

    /* JADX INFO: renamed from: d */
    public C0838b m4976d() {
        return this.f3817b;
    }

    /* JADX INFO: renamed from: e */
    public Network m4977e() {
        return this.f3819d.f3830c;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC13105h0 m4978f() {
        return this.f3825j;
    }

    /* JADX INFO: renamed from: g */
    public int m4979g() {
        return this.f3820e;
    }

    /* JADX INFO: renamed from: h */
    public Set<String> m4980h() {
        return this.f3818c;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC6426b m4981i() {
        return this.f3823h;
    }

    /* JADX INFO: renamed from: j */
    public List<String> m4982j() {
        return this.f3819d.f3828a;
    }

    /* JADX INFO: renamed from: k */
    public List<Uri> m4983k() {
        return this.f3819d.f3829b;
    }

    /* JADX INFO: renamed from: l */
    public CoroutineContext m4984l() {
        return this.f3822g;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC13131u0 m4985m() {
        return this.f3824i;
    }
}
