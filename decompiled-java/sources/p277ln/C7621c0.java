package p277ln;

import com.appsflyer.sdk_base.referrer.Payload;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.InterfaceC12979m;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"!\u0010\b\u001a\u00020\u0002*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m29992d2 = {"Lxu/m;", Payload.TYPE, "Lln/s;", "b", "(Lxu/m;)Lln/s;", "Lln/q;", "a", "(Lln/q;)Lln/s;", "identifier", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7621c0 {

    /* JADX INFO: renamed from: ln.c0$a */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public /* synthetic */ class a extends C7265k implements Function0<String> {
        public a(Object obj) {
            super(0, obj, InterfaceC7620c.class, "describeRealIdentifier", "describeRealIdentifier()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((InterfaceC7620c) this.receiver).mo31536a();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C7637s m31538a(@NotNull InterfaceC7635q<?, ?, ?> interfaceC7635q) {
        Intrinsics.checkNotNullParameter(interfaceC7635q, "<this>");
        InterfaceC7620c interfaceC7620c = interfaceC7635q instanceof InterfaceC7620c ? (InterfaceC7620c) interfaceC7635q : null;
        return new C7637s(C7252d0.m30323b(interfaceC7635q.getClass()), interfaceC7620c == null ? null : interfaceC7620c.getRealIdentifier(), interfaceC7620c != null ? new a(interfaceC7620c) : null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C7637s m31539b(@NotNull InterfaceC12979m type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new C7637s(type, null, null, 6, null);
    }
}
