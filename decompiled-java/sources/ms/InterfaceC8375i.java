package ms;

import bt.C1402b;
import bt.C1403c;
import bt.C1406f;
import bt.C1408h;
import bt.C1409i;
import bt.C1411k;
import bt.C1412l;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import et.C4677a;
import et.C4679c;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p060ct.C3449b;
import p060ct.C3451d;
import p060ct.C3453f;
import p060ct.C3455h;
import p462ts.C11557c;
import p462ts.C11558d;
import p462ts.C11559e;
import p462ts.C11561g;
import p513vs.C12353a;
import p513vs.C12354b;
import p513vs.C12355c;
import p573xs.C12961a;
import p573xs.C12962b;
import p573xs.C12963c;
import p573xs.C12964d;
import p573xs.C12965e;
import p604ys.C13401b;
import p604ys.C13405f;
import p633zs.C13923b;
import p633zs.C13925d;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import ps.C10105a;
import ps.LogicOperations;
import rs.InterfaceC10821a;
import rs.InterfaceC10822b;
import ss.C11113d;
import ss.C11114e;
import us.C11904a;
import us.C11905b;
import us.C11909f;

/* JADX INFO: renamed from: ms.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J/\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lms/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "expression", "data", "Lms/k;", "a", "(Ljava/util/Map;Ljava/lang/Object;)Lms/k;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8375i {

    /* JADX INFO: renamed from: ms.i$a */
    @Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R&\u0010\u001b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006 "}, m29992d2 = {"Lms/i$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "operationName", "Lrs/b;", "operation", "c", "(Ljava/lang/String;Lrs/b;)Lms/i$a;", BuildConfig.FLAVOR, "operations", "d", "(Ljava/util/Map;)Lms/i$a;", "Lrs/a;", "a", "(Ljava/lang/String;Lrs/a;)Lms/i$a;", "b", "Lms/i;", "e", "()Lms/i;", BuildConfig.FLAVOR, "f", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlin/jvm/functions/Function1;", "logger", BuildConfig.FLAVOR, "Ljava/util/Map;", "standardOperations", "functionalOperations", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Function1<Object, Unit> logger;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, InterfaceC10822b> standardOperations = C7211k0.m30122o(C13951s.m52708a("var", C12355c.f45497a), C13951s.m52708a("missing_some", C12354b.f45496a), C13951s.m52708a("missing", C12353a.f45495a), C13951s.m52708a(">", C3449b.f15042a), C13951s.m52708a(">=", C3451d.f15043a), C13951s.m52708a("<", C3453f.f15044a), C13951s.m52708a("<=", C3455h.f15045a), C13951s.m52708a("min", C1408h.f5912a), C13951s.m52708a("max", C1406f.f5911a), C13951s.m52708a("+", C1402b.f5909a), C13951s.m52708a("-", C1412l.f5915a), C13951s.m52708a("*", C1411k.f5914a), C13951s.m52708a("/", C1403c.f5910a), C13951s.m52708a("%", C1409i.f5913a), C13951s.m52708a("==", C13401b.f48940a), C13951s.m52708a("!=", C13405f.f48943a), C13951s.m52708a("===", C13925d.f50546a), C13951s.m52708a("!==", C13923b.f50545a), C13951s.m52708a("!", C12964d.f47594a), C13951s.m52708a("!!", C12962b.f47592a), C13951s.m52708a("and", C12961a.f47591a), C13951s.m52708a("or", C12965e.f47595a), C13951s.m52708a("if", C12963c.f47593a), C13951s.m52708a("cat", C4677a.f18879a), C13951s.m52708a("substr", C4679c.f18880a), C13951s.m52708a("merge", C11559e.f42327a), C13951s.m52708a("in", C11113d.f41176a));

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<String, InterfaceC10821a> functionalOperations = C7211k0.m30122o(C13951s.m52708a("map", C11558d.f42326a), C13951s.m52708a("filter", C11557c.f42325a), C13951s.m52708a("reduce", C11561g.f42328a), C13951s.m52708a("all", C11904a.f43641a), C13951s.m52708a(PayloadNotificationChannel.SOUND_NONE, C11905b.f43642a), C13951s.m52708a("some", C11909f.f43647a));

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m34066a(@NotNull String operationName, @NotNull InterfaceC10821a operation) {
            Intrinsics.checkNotNullParameter(operationName, "operationName");
            Intrinsics.checkNotNullParameter(operation, "operation");
            if (m34071f(operationName)) {
                this.functionalOperations.put(operationName, operation);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m34067b(@NotNull Map<String, ? extends InterfaceC10821a> operations) {
            Intrinsics.checkNotNullParameter(operations, "operations");
            for (Map.Entry<String, ? extends InterfaceC10821a> entry : operations.entrySet()) {
                m34066a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m34068c(@NotNull String operationName, @NotNull InterfaceC10822b operation) {
            Intrinsics.checkNotNullParameter(operationName, "operationName");
            Intrinsics.checkNotNullParameter(operation, "operation");
            if (m34071f(operationName)) {
                this.standardOperations.put(operationName, operation);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m34069d(@NotNull Map<String, ? extends InterfaceC10822b> operations) {
            Intrinsics.checkNotNullParameter(operations, "operations");
            for (Map.Entry<String, ? extends InterfaceC10822b> entry : operations.entrySet()) {
                m34068c(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final InterfaceC8375i m34070e() {
            this.standardOperations.put("log", new C11114e(this.logger));
            return new C8367a(new C10105a(new LogicOperations(this.standardOperations, this.functionalOperations)));
        }

        /* JADX INFO: renamed from: f */
        public final boolean m34071f(String operationName) {
            return (this.functionalOperations.containsKey(operationName) || this.standardOperations.containsKey(operationName)) ? false : true;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    AbstractC8377k mo34051a(@NotNull Map<String, ? extends Object> expression, @Nullable Object data);
}
