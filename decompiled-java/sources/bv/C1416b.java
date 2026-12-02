package bv;

import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1008m0;
import p638kotlin.Metadata;
import p638kotlin.coroutines.AbstractC7238a;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: bv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lbv/b;", "Lkotlin/coroutines/a;", "Lav/m0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "Ljava/lang/reflect/Method;", "I", "()Ljava/lang/reflect/Method;", BuildConfig.FLAVOR, "_preHandler", "Ljava/lang/Object;", "kotlinx-coroutines-android"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1416b extends AbstractC7238a implements InterfaceC1008m0 {

    @Nullable
    private volatile Object _preHandler;

    public C1416b() {
        super(InterfaceC1008m0.INSTANCE);
        this._preHandler = this;
    }

    /* JADX INFO: renamed from: I */
    public final Method m7658I() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }

    @Override // p019av.InterfaceC1008m0
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        if (Build.VERSION.SDK_INT < 28) {
            Method methodM7658I = m7658I();
            Object objInvoke = methodM7658I != null ? methodM7658I.invoke(null, null) : null;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), exception);
            }
        }
    }
}
