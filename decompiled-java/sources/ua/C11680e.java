package ua;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.Task;
import org.jetbrains.annotations.NotNull;
import p170hb.C6176d;
import p170hb.C6179g;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.C7969v;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p291m9.InterfaceC7954q;
import p329o9.C9138f;
import p456ta.C11237e0;
import p456ta.C11244i;
import p456ta.C11248k;
import p456ta.C11257o0;
import p456ta.C11261q0;
import p456ta.InterfaceC11229a0;
import p457tb.C11292k;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ua.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001$B%\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\r\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\r\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e2\u0006\u0010\r\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010\r\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\r\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\u0006\u0010\r\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010\u001d¨\u0006%"}, m29992d2 = {"Lua/e;", "Ll9/g;", "Ll9/a$d$c;", "Lta/a0;", "Landroid/content/Context;", "context", "Ll9/a$a;", "Lua/d;", "clientBuilder", "<init>", "(Landroid/content/Context;Ll9/a$a;)V", "(Landroid/content/Context;)V", "Lcom/google/android/gms/identitycredentials/GetCredentialRequest;", "request", "Lcom/google/android/gms/tasks/Task;", "Lta/e0;", "k", "(Lcom/google/android/gms/identitycredentials/GetCredentialRequest;)Lcom/google/android/gms/tasks/Task;", "Lta/k;", "Lta/i;", "i", "(Lta/k;)Lcom/google/android/gms/tasks/Task;", "Lta/o0;", "Lta/q0;", "f", "(Lta/o0;)Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lta/e;", "clearExport", "(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;", "Lta/u;", "exportCredentialsToDeviceSetup", "Lta/c0;", "importCredentialsForDeviceSetup", "Lta/s;", "getCredentialTransferCapabilities", "b", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C11680e extends AbstractC7486g<C7480a.d.c> implements InterfaceC11229a0 {

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final C7480a.g<C11679d> f42808l;

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final a f42809m;

    /* JADX INFO: renamed from: n */
    @NotNull
    public static final C7480a<C7480a.d.c> f42810n;

    /* JADX INFO: renamed from: ua.e$a */
    @Metadata(m29991d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J?\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"ua/e$a", "Ll9/a$a;", "Lua/d;", "Ll9/a$d$c;", "Landroid/content/Context;", "context", "Landroid/os/Looper;", "looper", "Lo9/f;", "commonSettings", "apiOptions", "Lm9/e;", "connectedListener", "Lm9/n;", "connectionFailedListener", "c", "(Landroid/content/Context;Landroid/os/Looper;Lo9/f;Ll9/a$d$c;Lm9/e;Lm9/n;)Lua/d;", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends C7480a.a<C11679d, C7480a.d.c> {
        @Override // p268l9.C7480a.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C11679d mo6421b(Context context, Looper looper, C9138f commonSettings, C7480a.d.c apiOptions, InterfaceC7918e connectedListener, InterfaceC7945n connectionFailedListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(looper, "looper");
            Intrinsics.checkNotNullParameter(commonSettings, "commonSettings");
            Intrinsics.checkNotNullParameter(apiOptions, "apiOptions");
            Intrinsics.checkNotNullParameter(connectedListener, "connectedListener");
            Intrinsics.checkNotNullParameter(connectionFailedListener, "connectionFailedListener");
            return new C11679d(context, looper, commonSettings, connectedListener, connectionFailedListener);
        }
    }

    /* JADX INFO: renamed from: ua.e$c */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ua/e$c", "Lua/c;", "Lcom/google/android/gms/common/api/Status;", "status", "Lta/i;", "result", BuildConfig.FLAVOR, "I1", "(Lcom/google/android/gms/common/api/Status;Lta/i;)V", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c extends AbstractBinderC11678c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11292k<C11244i> f42811a;

        public c(C11292k<C11244i> c11292k) {
            this.f42811a = c11292k;
        }

        @Override // ua.AbstractBinderC11678c, ua.InterfaceC11676a
        /* JADX INFO: renamed from: I1 */
        public void mo45264I1(Status status, C11244i result) {
            Intrinsics.checkNotNullParameter(status, "status");
            C7969v.m32602a(status, result, this.f42811a);
        }
    }

    /* JADX INFO: renamed from: ua.e$d */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ua/e$d", "Lua/c;", "Lcom/google/android/gms/common/api/Status;", "status", "Lta/e0;", "result", BuildConfig.FLAVOR, "K0", "(Lcom/google/android/gms/common/api/Status;Lta/e0;)V", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d extends AbstractBinderC11678c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11292k<C11237e0> f42812a;

        public d(C11292k<C11237e0> c11292k) {
            this.f42812a = c11292k;
        }

        @Override // ua.AbstractBinderC11678c, ua.InterfaceC11676a
        /* JADX INFO: renamed from: K0 */
        public void mo45265K0(Status status, C11237e0 result) {
            Intrinsics.checkNotNullParameter(status, "status");
            C7969v.m32602a(status, result, this.f42812a);
        }
    }

    /* JADX INFO: renamed from: ua.e$e */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ua/e$e", "Lua/c;", "Lcom/google/android/gms/common/api/Status;", "status", "Lta/q0;", "result", BuildConfig.FLAVOR, "e0", "(Lcom/google/android/gms/common/api/Status;Lta/q0;)V", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class e extends AbstractBinderC11678c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11292k<C11261q0> f42813a;

        public e(C11292k<C11261q0> c11292k) {
            this.f42813a = c11292k;
        }

        @Override // ua.AbstractBinderC11678c, ua.InterfaceC11676a
        /* JADX INFO: renamed from: e0 */
        public void mo45273e0(Status status, C11261q0 result) {
            Intrinsics.checkNotNullParameter(status, "status");
            C7969v.m32602a(status, result, this.f42813a);
        }
    }

    static {
        C7480a.g<C11679d> gVar = new C7480a.g<>();
        f42808l = gVar;
        a aVar = new a();
        f42809m = aVar;
        f42810n = new C7480a<>("IdentityCredentials.API", aVar, gVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11680e(@NonNull Context context) {
        super(context, f42810n, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: P */
    public static final void m45282P(C11248k c11248k, C11679d c11679d, C11292k c11292k) {
        ((InterfaceC11677b) c11679d.getService()).mo45278q1(new c(c11292k), c11248k, C6179g.m26793a(c11679d.getContext()));
    }

    /* JADX INFO: renamed from: Q */
    public static final void m45283Q(GetCredentialRequest getCredentialRequest, C11679d c11679d, C11292k c11292k) {
        ((InterfaceC11677b) c11679d.getService()).mo45279v0(new d(c11292k), getCredentialRequest, C6179g.m26793a(c11679d.getContext()));
    }

    /* JADX INFO: renamed from: R */
    public static final void m45284R(C11257o0 c11257o0, C11679d c11679d, C11292k c11292k) {
        ((InterfaceC11677b) c11679d.getService()).mo45277I(new e(c11292k), c11257o0, C6179g.m26793a(c11679d.getContext()));
    }

    @Override // p456ta.InterfaceC11229a0
    @NotNull
    /* JADX INFO: renamed from: f */
    public Task<C11261q0> mo44147f(@NonNull final C11257o0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskM31207D = m31207D(AbstractC7966u.m32592c().m32600d(C6176d.f23546j).m32598b(new InterfaceC7954q() { // from class: ua.g
            @Override // p291m9.InterfaceC7954q
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                C11680e.m45284R(request, (C11679d) obj, (C11292k) obj2);
            }
        }).m32601e(32709).m32597a());
        Intrinsics.checkNotNullExpressionValue(taskM31207D, "doWrite(...)");
        return taskM31207D;
    }

    @Override // p456ta.InterfaceC11229a0
    @NotNull
    /* JADX INFO: renamed from: i */
    public Task<C11244i> mo44148i(@NonNull final C11248k request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskM31207D = m31207D(AbstractC7966u.m32592c().m32600d(C6176d.f23542f).m32598b(new InterfaceC7954q() { // from class: ua.f
            @Override // p291m9.InterfaceC7954q
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                C11680e.m45282P(request, (C11679d) obj, (C11292k) obj2);
            }
        }).m32601e(32704).m32597a());
        Intrinsics.checkNotNullExpressionValue(taskM31207D, "doWrite(...)");
        return taskM31207D;
    }

    @Override // p456ta.InterfaceC11229a0
    @NotNull
    /* JADX INFO: renamed from: k */
    public Task<C11237e0> mo44149k(@NonNull final GetCredentialRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskM31222z = m31222z(AbstractC7966u.m32592c().m32600d(C6176d.f23537a).m32598b(new InterfaceC7954q() { // from class: ua.h
            @Override // p291m9.InterfaceC7954q
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                C11680e.m45283Q(request, (C11679d) obj, (C11292k) obj2);
            }
        }).m32601e(32701).m32597a());
        Intrinsics.checkNotNullExpressionValue(taskM31222z, "doRead(...)");
        return taskM31222z;
    }
}
