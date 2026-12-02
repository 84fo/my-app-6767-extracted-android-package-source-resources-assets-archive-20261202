package ms;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ms.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u000b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lms/a;", "Lms/i;", "Lms/l;", "evaluator", "<init>", "(Lms/l;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "expression", "data", "Lms/k;", "a", "(Ljava/util/Map;Ljava/lang/Object;)Lms/k;", "b", "evaluatedValue", "c", "(Ljava/lang/Object;)Lms/k;", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lms/l;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8367a implements InterfaceC8375i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8378l evaluator;

    public C8367a(@NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        this.evaluator = evaluator;
    }

    @Override // ms.InterfaceC8375i
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC8377k mo34051a(@NotNull Map<String, ? extends Object> expression, @Nullable Object data) {
        AbstractC8377k abstractC8377kM34052b;
        Intrinsics.checkNotNullParameter(expression, "expression");
        return ((!expression.isEmpty() ? expression : null) == null || (abstractC8377kM34052b = m34052b(expression, data)) == null) ? AbstractC8377k.a.C14166a.f31660a : abstractC8377kM34052b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8377k m34052b(Map<String, ? extends Object> expression, Object data) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(this.evaluator.mo34073a(expression, data));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        return C13946n.m52694e(objM52691b) == null ? m34053c(objM52691b) : AbstractC8377k.a.b.f31661a;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC8377k m34053c(Object evaluatedValue) {
        return evaluatedValue != null ? new AbstractC8377k.Success(m34054d(evaluatedValue)) : AbstractC8377k.a.c.f31662a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m34054d(Object obj) {
        if (!(obj instanceof Double)) {
            return obj;
        }
        Number number = (Number) obj;
        double dDoubleValue = number.doubleValue() % 1.0d;
        if (dDoubleValue != 0.0d && Math.signum(dDoubleValue) != Math.signum(1.0d)) {
            dDoubleValue += 1.0d;
        }
        return dDoubleValue == 0.0d ? Long.valueOf((long) number.doubleValue()) : obj;
    }
}
