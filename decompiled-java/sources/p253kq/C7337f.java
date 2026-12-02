package p253kq;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.Set;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8387a0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p115ew.C4722e;
import p313nn.InterfaceC8784b0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kq.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Lkq/f;", BuildConfig.FLAVOR, "<init>", "()V", "Lkq/c;", "flags", "Lmv/a0;", "b", "(Lkq/c;)Lmv/a0;", "a", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7337f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: kq.f$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lkq/f$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lnn/b0;", "a", "()Ljava/util/Set;", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<InterfaceC8784b0<?>> m30768a() {
            return C7221p0.m30227c(C7347p.INSTANCE);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final C8401h0 m30765c(C7334c c7334c, InterfaceC8387a0.a chain) throws JSONException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C8397f0 c8397f0Mo34178h = chain.mo34178h();
        AbstractC8399g0 body = c8397f0Mo34178h.getBody();
        if ((!Intrinsics.m30301c(CollectionsKt.m30044o0(c8397f0Mo34178h.getUrl().m34601l()), "transition") && !Intrinsics.m30301c(CollectionsKt.m30044o0(c8397f0Mo34178h.getUrl().m34601l()), "government-id-classification")) || body == null || !c7334c.getIsSandboxModeEnabled()) {
            return chain.mo34176a(c8397f0Mo34178h);
        }
        String strM30759a = C7334c.INSTANCE.m30759a(c7334c.getDebugForcedStatus());
        C8389b0 contentType = body.getContentType();
        String str = null;
        Object[] objArr = 0;
        String subtype = contentType != null ? contentType.getSubtype() : null;
        if (Intrinsics.m30301c(subtype, "form-data")) {
            C8391c0 c8391c0 = (C8391c0) body;
            C8391c0.a aVarM34236e = new C8391c0.a(str, 1, objArr == true ? 1 : 0).m34236e(c8391c0.getType());
            Iterator<T> it = c8391c0.m34230j().iterator();
            while (it.hasNext()) {
                aVarM34236e.m34234c((C8391c0.c) it.next());
            }
            return chain.mo34176a(c8397f0Mo34178h.m34379j().m34397o(c8397f0Mo34178h.getMethod(), aVarM34236e.m34232a("meta[workflowInitialVariables][debugForcedStatus]", strM30759a).m34235d()).m34384b());
        }
        if (!Intrinsics.m30301c(subtype, "json")) {
            return chain.mo34176a(c8397f0Mo34178h);
        }
        C4722e c4722e = new C4722e();
        body.mo34228h(c4722e);
        JSONObject jSONObject = new JSONObject(c4722e.mo22381V2());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("meta");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("workflowInitialVariables", new JSONObject().put("debugForcedStatus", strM30759a));
        jSONObject.put("meta", jSONObjectOptJSONObject);
        AbstractC8399g0.Companion companion = AbstractC8399g0.INSTANCE;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return chain.mo34176a(c8397f0Mo34178h.m34379j().m34397o(c8397f0Mo34178h.getMethod(), companion.m34415c(string, body.getContentType())).m34384b());
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final Set<InterfaceC8784b0<?>> m30766d() {
        return INSTANCE.m30768a();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC8387a0 m30767b(@NotNull final C7334c flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new InterfaceC8387a0() { // from class: kq.e
            @Override // mv.InterfaceC8387a0
            public final C8401h0 intercept(InterfaceC8387a0.a aVar) {
                return C7337f.m30765c(flags, aVar);
            }
        };
    }
}
