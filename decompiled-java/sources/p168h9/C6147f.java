package p168h9;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import bb.C1163c;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import org.jetbrains.annotations.NotNull;
import p153g9.C5769a;
import p153g9.C5771c;
import p153g9.C5773e;
import p153g9.C5775g;
import p153g9.InterfaceC5778j;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.C7969v;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p291m9.InterfaceC7954q;
import p329o9.C9138f;
import p457tb.C11292k;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h9.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\t\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m29992d2 = {"Lh9/f;", "Ll9/g;", "Ll9/a$d$c;", "Lg9/j;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lg9/a;", "request", "Lcom/google/android/gms/tasks/Task;", "Lg9/c;", "m", "(Lg9/a;)Lcom/google/android/gms/tasks/Task;", "Lg9/e;", "Lg9/g;", "c", "(Lg9/e;)Lcom/google/android/gms/tasks/Task;", "k", "b", "java.com.google.android.gmscore.integ.client.auth_blockstore_client_auth_blockstore"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C6147f extends AbstractC7486g<C7480a.d.c> implements InterfaceC5778j {

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final C7480a.g<C6148g> f23491l;

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final a f23492m;

    /* JADX INFO: renamed from: n */
    @NotNull
    public static final C7480a<C7480a.d.c> f23493n;

    /* JADX INFO: renamed from: h9.f$a */
    @Metadata(m29991d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J?\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"h9/f$a", "Ll9/a$a;", "Lh9/g;", "Ll9/a$d$c;", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "Lo9/f;", "commonSettings", "apiOptions", "Lm9/e;", "connectedListener", "Lm9/n;", "connectionFailedListener", "c", "(Landroid/content/Context;Landroid/os/Looper;Lo9/f;Ll9/a$d$c;Lm9/e;Lm9/n;)Lh9/g;", "java.com.google.android.gmscore.integ.client.auth_blockstore_client_auth_blockstore"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a extends C7480a.a<C6148g, C7480a.d.c> {
        @Override // p268l9.C7480a.a
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C6148g mo6421b(@NonNull Context context, @NonNull Looper looper, @NonNull C9138f commonSettings, @NonNull C7480a.d.c apiOptions, @NonNull InterfaceC7918e connectedListener, @NonNull InterfaceC7945n connectionFailedListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(looper, "looper");
            Intrinsics.checkNotNullParameter(commonSettings, "commonSettings");
            Intrinsics.checkNotNullParameter(apiOptions, "apiOptions");
            Intrinsics.checkNotNullParameter(connectedListener, "connectedListener");
            Intrinsics.checkNotNullParameter(connectionFailedListener, "connectionFailedListener");
            return new C6148g(context, looper, commonSettings, connectedListener, connectionFailedListener);
        }
    }

    /* JADX INFO: renamed from: h9.f$c */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"h9/f$c", "Lh9/a$a;", "Lcom/google/android/gms/common/api/Status;", "status", "Lg9/c;", Payload.RESPONSE, BuildConfig.FLAVOR, "N0", "(Lcom/google/android/gms/common/api/Status;Lg9/c;)V", "java.com.google.android.gmscore.integ.client.auth_blockstore_client_auth_blockstore"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c extends InterfaceC6142a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11292k<C5771c> f23494a;

        public c(C11292k<C5771c> c11292k) {
            this.f23494a = c11292k;
        }

        @Override // p168h9.InterfaceC6142a
        /* JADX INFO: renamed from: N0 */
        public void mo26710N0(@NonNull Status status, @NonNull C5771c response) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(response, "response");
            C7969v.m32602a(status, response, this.f23494a);
        }
    }

    /* JADX INFO: renamed from: h9.f$d */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"h9/f$d", "Lh9/b$a;", "Lcom/google/android/gms/common/api/Status;", "status", "Lg9/g;", Payload.RESPONSE, BuildConfig.FLAVOR, "y0", "(Lcom/google/android/gms/common/api/Status;Lg9/g;)V", "java.com.google.android.gmscore.integ.client.auth_blockstore_client_auth_blockstore"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class d extends InterfaceC6143b.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11292k<C5775g> f23495a;

        public d(C11292k<C5775g> c11292k) {
            this.f23495a = c11292k;
        }

        @Override // p168h9.InterfaceC6143b
        /* JADX INFO: renamed from: y0 */
        public void mo26711y0(@NonNull Status status, @NonNull C5775g response) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(response, "response");
            C7969v.m32602a(status, response, this.f23495a);
        }
    }

    static {
        C7480a.g<C6148g> gVar = new C7480a.g<>();
        f23491l = gVar;
        a aVar = new a();
        f23492m = aVar;
        f23493n = new C7480a<>("RestoreCredential.API", aVar, gVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6147f(@NonNull Context context) {
        super(context, f23493n, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: R */
    public static final void m26717R(C5769a request, C6148g c6148g, C11292k c11292k) {
        Intrinsics.checkNotNullParameter(request, "$request");
        ((InterfaceC6144c) c6148g.getService()).mo26712h0(request, new c(c11292k));
    }

    /* JADX INFO: renamed from: S */
    public static final void m26718S(C5773e request, C6148g c6148g, C11292k c11292k) {
        Intrinsics.checkNotNullParameter(request, "$request");
        ((InterfaceC6144c) c6148g.getService()).mo26713r(request, new d(c11292k));
    }

    @Override // p153g9.InterfaceC5778j
    @NotNull
    /* JADX INFO: renamed from: c */
    public Task<C5775g> mo25972c(@NonNull final C5773e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskM31222z = m31222z(AbstractC7966u.m32592c().m32600d(C1163c.f4886k).m32598b(new InterfaceC7954q() { // from class: h9.e
            @Override // p291m9.InterfaceC7954q
            public final void accept(@NonNull Object obj, @NonNull Object obj2) {
                C6147f.m26718S(request, (C6148g) obj, (C11292k) obj2);
            }
        }).m32601e(1695).m32597a());
        Intrinsics.checkNotNullExpressionValue(taskM31222z, "doRead(...)");
        return taskM31222z;
    }

    @Override // p153g9.InterfaceC5778j
    @NotNull
    /* JADX INFO: renamed from: m */
    public Task<C5771c> mo25973m(@NonNull final C5769a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskM31222z = m31222z(AbstractC7966u.m32592c().m32600d(C1163c.f4885j).m32598b(new InterfaceC7954q() { // from class: h9.d
            @Override // p291m9.InterfaceC7954q
            public final void accept(@NonNull Object obj, @NonNull Object obj2) {
                C6147f.m26717R(request, (C6148g) obj, (C11292k) obj2);
            }
        }).m32601e(1693).m32597a());
        Intrinsics.checkNotNullExpressionValue(taskM31222z, "doRead(...)");
        return taskM31222z;
    }
}
