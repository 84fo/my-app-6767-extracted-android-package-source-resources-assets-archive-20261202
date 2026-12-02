package p096e6;

import android.content.Context;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p042c6.NetworkState;
import p190i6.InterfaceC6426b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e6.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BU\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m29992d2 = {"Le6/n;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Li6/b;", "taskExecutor", "Le6/h;", BuildConfig.FLAVOR, "batteryChargingTracker", "Le6/c;", "batteryNotLowTracker", "Lc6/h;", "networkStateTracker", "storageNotLowTracker", "<init>", "(Landroid/content/Context;Li6/b;Le6/h;Le6/c;Le6/h;Le6/h;)V", "a", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Le6/h;", "()Le6/h;", "Le6/c;", "()Le6/c;", "d", "e", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4090n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4084h<Boolean> batteryChargingTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4079c batteryNotLowTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final AbstractC4084h<NetworkState> networkStateTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4084h<Boolean> storageNotLowTracker;

    public C4090n(@NotNull Context context, @NotNull InterfaceC6426b taskExecutor, @NotNull AbstractC4084h<Boolean> batteryChargingTracker, @NotNull C4079c batteryNotLowTracker, @Nullable AbstractC4084h<NetworkState> abstractC4084h, @NotNull AbstractC4084h<Boolean> storageNotLowTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        this.context = context;
        this.batteryChargingTracker = batteryChargingTracker;
        this.batteryNotLowTracker = batteryNotLowTracker;
        this.networkStateTracker = abstractC4084h;
        this.storageNotLowTracker = storageNotLowTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC4084h<Boolean> m20450a() {
        return this.batteryChargingTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C4079c getBatteryNotLowTracker() {
        return this.batteryNotLowTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final AbstractC4084h<NetworkState> m20453d() {
        return this.networkStateTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final AbstractC4084h<Boolean> m20454e() {
        return this.storageNotLowTracker;
    }

    public /* synthetic */ C4090n(Context context, InterfaceC6426b interfaceC6426b, AbstractC4084h abstractC4084h, C4079c c4079c, AbstractC4084h abstractC4084h2, AbstractC4084h abstractC4084h3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        AbstractC4084h c4077a;
        C4079c c4079c2;
        AbstractC4084h abstractC4084h4;
        AbstractC4084h c4088l;
        AbstractC4084h<NetworkState> abstractC4084hM20439a;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            c4077a = new C4077a(applicationContext, interfaceC6426b);
        } else {
            c4077a = abstractC4084h;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            c4079c2 = new C4079c(applicationContext2, interfaceC6426b);
        } else {
            c4079c2 = c4079c;
        }
        if ((i10 & 16) != 0) {
            if (Build.VERSION.SDK_INT < 28) {
                Context applicationContext3 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                abstractC4084hM20439a = C4086j.m20439a(applicationContext3, interfaceC6426b);
            } else {
                abstractC4084hM20439a = null;
            }
            abstractC4084h4 = abstractC4084hM20439a;
        } else {
            abstractC4084h4 = abstractC4084h2;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            c4088l = new C4088l(applicationContext4, interfaceC6426b);
        } else {
            c4088l = abstractC4084h3;
        }
        this(context, interfaceC6426b, c4077a, c4079c2, abstractC4084h4, c4088l);
    }
}
